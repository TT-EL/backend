package com.tongyin.domain.personnel.service;

import com.tongyin.domain.personnel.model.Personnel;
import com.tongyin.domain.personnel.repository.PersonnelRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

/**
 * 人员领域服务
 * <p>
 * 封装人员创建、状态管理、公司调动和查询等核心业务规则。
 * 负责协调人员聚合根与仓储之间的交互，处理跨聚合的业务逻辑，
 * 如业务主键生成、唯一性校验、状态流转约束等。
 * </p>
 *
 * <p>DDD角色：领域服务（Domain Service）</p>
 */
@Service
public class PersonnelDomainService {

    private final PersonnelRepository personnelRepository;

    /**
     * 构造函数，注入人员仓储
     *
     * @param personnelRepository 人员仓储接口
     */
    public PersonnelDomainService(PersonnelRepository personnelRepository) {
        this.personnelRepository = personnelRepository;
    }

    /**
     * 创建新人员
     * <p>
     * 自动生成全局唯一标识UUID和业务主键（姓名拼音+数字后缀），
     * 并确保业务主键的唯一性。若未指定状态则默认为在职。
     * </p>
     *
     * @param companyId  所属公司ID
     * @param realName   真实姓名
     * @param idCardNo   身份证号
     * @param mobile     手机号
     * @param entryDate  入职日期
     * @param status     在职状态，为空则默认为在职
     * @param createdBy  创建人
     * @return 创建成功后的人员聚合根
     */
    public Personnel createPersonnel(Long companyId, String realName, String idCardNo,
                                      String mobile, java.time.LocalDate entryDate, String status,
                                      String createdBy) {
        String globalUserId = UUID.randomUUID().toString();
        String businessKey = generateBusinessKey(realName);

        while (personnelRepository.existsByBusinessKey(businessKey)) {
            businessKey = generateBusinessKey(realName);
        }

        Personnel personnel = Personnel.builder()
                .globalUserId(globalUserId)
                .businessKey(businessKey)
                .companyId(companyId)
                .realName(realName)
                .idCardNo(idCardNo)
                .mobile(mobile)
                .entryDate(entryDate)
                .status(status != null ? status : Personnel.STATUS_ACTIVE)
                .createdBy(createdBy)
                .createDateTime(LocalDateTime.now())
                .lastUpdateBy(createdBy)
                .lastUpdateDateTime(LocalDateTime.now())
                .deleteFlag("N")
                .build();

        return personnelRepository.save(personnel);
    }

    /**
     * 生成业务主键
     * <p>
     * 将姓名转换为拼音并附加两位随机数字后缀，如 zhang_san_05。
     * </p>
     *
     * @param realName 真实姓名
     * @return 生成的业务主键
     */
    private String generateBusinessKey(String realName) {
        String pinyin = convertToPinyin(realName);
        int suffix = (int) (Math.random() * 100);
        return pinyin + "_" + String.format("%02d", suffix);
    }

    /**
     * 将中文字符串转换为拼音
     * <p>
     * 遍历字符串中的每个字符，英文字母直接保留，
     * 中文字符（Unicode范围 0x4E00~0x9FFF）转换为拼音。
     * </p>
     *
     * @param chinese 中文字符串
     * @return 拼音字符串
     */
    private String convertToPinyin(String chinese) {
        if (chinese == null || chinese.isEmpty()) {
            return "user";
        }
        StringBuilder pinyin = new StringBuilder();
        for (char c : chinese.toCharArray()) {
            if (Character.isLetter(c) && c < 128) {
                pinyin.append(Character.toLowerCase(c));
            } else if (c >= 0x4E00 && c <= 0x9FFF) {
                pinyin.append(convertChineseCharToPinyin(c));
            }
        }
        return pinyin.toString().replaceAll("_+$", "");
    }

    /**
     * 将单个中文字符转换为拼音
     *
     * @param c 中文字符
     * @return 拼音字符串（带下划线分隔）
     */
    private String convertChineseCharToPinyin(char c) {
        String[] pinyinArray = getPinyinForChinese(c);
        if (pinyinArray != null && pinyinArray.length > 0) {
            return pinyinArray[0].toLowerCase() + "_";
        }
        return "x_";
    }

    /**
     * 获取中文字符对应的拼音映射
     * <p>
     * 内置常见姓氏和名字用字的拼音映射表。
     * </p>
     *
     * @param c 中文字符
     * @return 拼音数组，未匹配则返回默认值 ["x"]
     */
    private String[] getPinyinForChinese(char c) {
        String[][] pinyinMap = {
            {"张", "zhang"}, {"李", "li"}, {"王", "wang"}, {"刘", "liu"}, {"陈", "chen"},
            {"杨", "yang"}, {"赵", "zhao"}, {"黄", "huang"}, {"周", "zhou"}, {"吴", "wu"},
            {"徐", "xu"}, {"孙", "sun"}, {"胡", "hu"}, {"朱", "zhu"}, {"高", "gao"},
            {"林", "lin"}, {"何", "he"}, {"郭", "guo"}, {"马", "ma"}, {"罗", "luo"},
            {"三", "san"}, {"四", "si"}, {"五", "wu"}, {"六", "liu"}, {"七", "qi"},
            {"八", "ba"}, {"九", "jiu"}, {"十", "shi"}, {"一", "yi"}, {"二", "er"},
            {"明", "ming"}, {"华", "hua"}, {"建", "jian"}, {"文", "wen"}, {"强", "qiang"},
            {"伟", "wei"}, {"芳", "fang"}, {"敏", "min"}, {"静", "jing"}, {"丽", "li"},
            {"磊", "lei"}, {"军", "jun"}, {"洋", "yang"}, {"勇", "yong"}, {"艳", "yan"},
            {"杰", "jie"}, {"娟", "juan"}, {"涛", "tao"}, {"明", "ming"}, {"超", "chao"}
        };
        for (String[] mapping : pinyinMap) {
            if (mapping[0].charAt(0) == c) {
                return new String[]{mapping[1]};
            }
        }
        return new String[]{"x"};
    }

    /**
     * 根据技术主键查询人员
     *
     * @param personnelId 技术主键
     * @return 人员聚合根
     * @throws IllegalArgumentException 如果人员不存在
     */
    public Personnel getPersonnelById(Long personnelId) {
        return personnelRepository.findById(personnelId)
                .orElseThrow(() -> new IllegalArgumentException("人员不存在"));
    }

    /**
     * 根据全局唯一标识UUID查询人员
     *
     * @param globalUserId 全局唯一标识UUID
     * @return 人员聚合根
     * @throws IllegalArgumentException 如果人员不存在
     */
    public Personnel getPersonnelByGlobalUserId(String globalUserId) {
        return personnelRepository.findByGlobalUserId(globalUserId)
                .orElseThrow(() -> new IllegalArgumentException("人员不存在"));
    }

    /**
     * 根据业务主键查询人员
     *
     * @param businessKey 业务主键
     * @return 人员聚合根
     * @throws IllegalArgumentException 如果人员不存在
     */
    public Personnel getPersonnelByBusinessKey(String businessKey) {
        return personnelRepository.findByBusinessKey(businessKey)
                .orElseThrow(() -> new IllegalArgumentException("人员不存在"));
    }

    /**
     * 更新人员基本信息
     * <p>
     * 仅更新非空字段，已逻辑删除的人员不允许更新。
     * </p>
     *
     * @param personnelId  技术主键
     * @param realName     真实姓名，为空则不更新
     * @param mobile       手机号，为空则不更新
     * @param idCardNo     身份证号，为空则不更新
     * @param entryDate    入职日期，为空则不更新
     * @param lastUpdateBy 最后更新人
     * @return 更新后的人员聚合根
     * @throws IllegalArgumentException 如果人员不存在或已删除
     */
    public Personnel updatePersonnelInfo(Long personnelId, String realName, String mobile,
                                          String idCardNo, java.time.LocalDate entryDate,
                                          String lastUpdateBy) {
        Personnel personnel = personnelRepository.findById(personnelId)
                .orElseThrow(() -> new IllegalArgumentException("人员不存在"));

        if ("Y".equals(personnel.getDeleteFlag())) {
            throw new IllegalArgumentException("人员已删除");
        }

        personnel.updateBasicInfo(realName, mobile, idCardNo, entryDate);
        personnel.setLastUpdateBy(lastUpdateBy);
        return personnelRepository.save(personnel);
    }

    /**
     * 变更人员在职状态
     *
     * @param personnelId  技术主键
     * @param newStatus    新状态值，必须为合法状态常量之一
     * @param lastUpdateBy 最后更新人
     * @return 更新后的人员聚合根
     * @throws IllegalArgumentException 如果人员不存在或状态值无效
     */
    public Personnel changePersonnelStatus(Long personnelId, String newStatus, String lastUpdateBy) {
        Personnel personnel = personnelRepository.findById(personnelId)
                .orElseThrow(() -> new IllegalArgumentException("人员不存在"));

        personnel.changeStatus(newStatus);
        personnel.setLastUpdateBy(lastUpdateBy);
        return personnelRepository.save(personnel);
    }

    /**
     * 办理人员离职
     *
     * @param personnelId  技术主键
     * @param lastUpdateBy 最后更新人
     * @throws IllegalArgumentException 如果人员不存在
     * @throws IllegalStateException    如果人员已处于离职状态
     */
    public void resignPersonnel(Long personnelId, String lastUpdateBy) {
        Personnel personnel = personnelRepository.findById(personnelId)
                .orElseThrow(() -> new IllegalArgumentException("人员不存在"));

        personnel.resign();
        personnel.setLastUpdateBy(lastUpdateBy);
        personnelRepository.save(personnel);
    }

    /**
     * 激活人员，将状态设置为在职
     *
     * @param personnelId  技术主键
     * @param lastUpdateBy 最后更新人
     * @throws IllegalArgumentException 如果人员不存在
     */
    public void activatePersonnel(Long personnelId, String lastUpdateBy) {
        Personnel personnel = personnelRepository.findById(personnelId)
                .orElseThrow(() -> new IllegalArgumentException("人员不存在"));

        personnel.activate();
        personnel.setLastUpdateBy(lastUpdateBy);
        personnelRepository.save(personnel);
    }

    /**
     * 将人员调动到指定公司
     *
     * @param personnelId  技术主键
     * @param newCompanyId 目标公司ID
     * @param lastUpdateBy 最后更新人
     * @return 调动后的人员聚合根
     * @throws IllegalArgumentException 如果人员不存在或公司ID为空
     */
    public Personnel transferPersonnel(Long personnelId, Long newCompanyId, String lastUpdateBy) {
        Personnel personnel = personnelRepository.findById(personnelId)
                .orElseThrow(() -> new IllegalArgumentException("人员不存在"));

        personnel.transferToCompany(newCompanyId);
        personnel.setLastUpdateBy(lastUpdateBy);
        return personnelRepository.save(personnel);
    }

    /**
     * 逻辑删除人员
     *
     * @param personnelId 技术主键
     * @throws IllegalArgumentException 如果人员不存在
     */
    public void deletePersonnel(Long personnelId) {
        Personnel personnel = personnelRepository.findById(personnelId)
                .orElseThrow(() -> new IllegalArgumentException("人员不存在"));
        personnel.markAsDeleted();
        personnelRepository.save(personnel);
    }

    /**
     * 查询全部人员列表
     *
     * @return 人员聚合根列表
     */
    public List<Personnel> listAllPersonnel() {
        return personnelRepository.findAll();
    }

    /**
     * 根据公司ID查询该公司下的全部人员
     *
     * @param companyId 公司ID
     * @return 该公司下的人员聚合根列表
     */
    public List<Personnel> listPersonnelByCompanyId(Long companyId) {
        return personnelRepository.findByCompanyId(companyId);
    }

    /**
     * 根据在职状态查询人员列表
     *
     * @param status 在职状态
     * @return 符合条件的人员聚合根列表
     */
    public List<Personnel> listPersonnelByStatus(String status) {
        return personnelRepository.findByStatus(status);
    }

    /**
     * 根据公司ID和在职状态联合查询人员列表
     *
     * @param companyId 公司ID
     * @param status    在职状态
     * @return 符合条件的人员聚合根列表
     */
    public List<Personnel> listPersonnelByCompanyIdAndStatus(Long companyId, String status) {
        return personnelRepository.findByCompanyIdAndStatus(companyId, status);
    }

    /**
     * 按姓名或手机号模糊搜索人员
     *
     * @param keyword 搜索关键词
     * @return 匹配的人员聚合根列表
     */
    public List<Personnel> searchPersonnel(String keyword) {
        return personnelRepository.findByNameOrMobile(keyword);
    }

    /**
     * 查询全部在职人员列表
     *
     * @return 在职人员聚合根列表
     */
    public List<Personnel> listActivePersonnel() {
        return personnelRepository.findByStatus(Personnel.STATUS_ACTIVE);
    }
}
