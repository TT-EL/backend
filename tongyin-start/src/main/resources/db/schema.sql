-- =====================================================
-- 数据库建模文档
-- 建筑行业企业管理系统
-- 创建日期: 2026-03-28
-- 数据库: PostgreSQL
-- =====================================================

-- =====================================================
-- 一、表结构设计说明
-- =====================================================

/*
审计字段说明（所有表通用）：
- created_by: 创建人，VARCHAR(64)
- create_date_time: 创建时间，TIMESTAMP
- last_update_by: 更新人，VARCHAR(64)
- last_update_date_time: 更新时间，TIMESTAMP
- description: 描述，VARCHAR(500)
- delete_flag: 删除标识，CHAR(1)，Y为删除，N为有效数据

表命名规范：
- 格式：ty_{业务名称}_t
- 示例：ty_company_t, ty_personnel_t

主键命名规范：
- 格式：{业务名称}_id
- 示例：company_id, personnel_id
*/

-- =====================================================
-- 二、建表语句
-- =====================================================

-- 启用UUID扩展
CREATE EXTENSION IF NOT EXISTS "uuid-ossp";

-- ---------------------------------------------------
-- 0. 用户表 (t_user)
-- ---------------------------------------------------
DROP TABLE IF EXISTS t_user CASCADE;
CREATE TABLE t_user (
    id BIGSERIAL PRIMARY KEY,
    username VARCHAR(50) NOT NULL,
    password VARCHAR(255) NOT NULL,
    email VARCHAR(100),
    phone VARCHAR(20),
    nickname VARCHAR(50),
    avatar VARCHAR(500),
    status VARCHAR(20) DEFAULT 'ACTIVE',
    created_by VARCHAR(64),
    create_date_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    last_update_by VARCHAR(64),
    last_update_date_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    delete_flag CHAR(1) DEFAULT 'N',
    CONSTRAINT uk_username UNIQUE (username),
    CONSTRAINT uk_email UNIQUE (email),
    CONSTRAINT uk_phone UNIQUE (phone)
);

COMMENT ON TABLE t_user IS '系统用户表';
COMMENT ON COLUMN t_user.id IS '用户ID，自增主键';
COMMENT ON COLUMN t_user.username IS '用户名，用于登录';
COMMENT ON COLUMN t_user.password IS '加密密码';
COMMENT ON COLUMN t_user.email IS '邮箱地址';
COMMENT ON COLUMN t_user.phone IS '手机号码';
COMMENT ON COLUMN t_user.nickname IS '昵称';
COMMENT ON COLUMN t_user.avatar IS '头像URL';
COMMENT ON COLUMN t_user.status IS '用户状态：ACTIVE-活跃，INACTIVE-停用，LOCKED-锁定';
COMMENT ON COLUMN t_user.created_by IS '创建人';
COMMENT ON COLUMN t_user.create_date_time IS '创建时间';
COMMENT ON COLUMN t_user.last_update_by IS '最后更新人';
COMMENT ON COLUMN t_user.last_update_date_time IS '最后更新时间';
COMMENT ON COLUMN t_user.delete_flag IS '删除标识：Y-已删除，N-未删除';

CREATE INDEX idx_user_email ON t_user(email);
CREATE INDEX idx_user_phone ON t_user(phone);
CREATE INDEX idx_user_status ON t_user(status);

CREATE TRIGGER trg_user_update_time
    BEFORE UPDATE ON t_user
    FOR EACH ROW
    EXECUTE FUNCTION update_timestamp_func();

-- ---------------------------------------------------
-- 1. 公司表 (ty_company_t)
-- ---------------------------------------------------
DROP TABLE IF EXISTS ty_company_t CASCADE;
CREATE TABLE ty_company_t (
    company_id BIGSERIAL PRIMARY KEY,
    company_code VARCHAR(20) NOT NULL,
    company_name VARCHAR(200) NOT NULL,
    short_name VARCHAR(100),
    unified_credit_code VARCHAR(50),
    landline_phone VARCHAR(30),
    established_date DATE,
    entity_type VARCHAR(50),
    industry VARCHAR(100),
    employee_range VARCHAR(50),
    annual_revenue VARCHAR(50),
    company_rank VARCHAR(50),
    address VARCHAR(500),
    province VARCHAR(50),
    city VARCHAR(50),
    district VARCHAR(50),
    effective_flag CHAR(1) DEFAULT 'Y',
    created_by VARCHAR(64),
    create_date_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    last_update_by VARCHAR(64),
    last_update_date_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    description VARCHAR(500),
    delete_flag CHAR(1) DEFAULT 'N',
    CONSTRAINT uk_company_code UNIQUE (company_code),
    CONSTRAINT uk_unified_credit_code UNIQUE (unified_credit_code)
);

COMMENT ON TABLE ty_company_t IS '公司表';
COMMENT ON COLUMN ty_company_t.company_id IS '技术主键';
COMMENT ON COLUMN ty_company_t.company_code IS '公司编码，唯一业务主键，C开头+6位数字';
COMMENT ON COLUMN ty_company_t.company_name IS '公司全称';
COMMENT ON COLUMN ty_company_t.short_name IS '公司简称/品牌名';
COMMENT ON COLUMN ty_company_t.unified_credit_code IS '统一信用代码';
COMMENT ON COLUMN ty_company_t.landline_phone IS '座机';
COMMENT ON COLUMN ty_company_t.established_date IS '成立日期';
COMMENT ON COLUMN ty_company_t.entity_type IS '公司类型：有限责任、股份有限公司、合伙企业等';
COMMENT ON COLUMN ty_company_t.industry IS '所属行业';
COMMENT ON COLUMN ty_company_t.employee_range IS '人员规模：0-50人、50-200人、200-500人、500-1000人、1000人以上';
COMMENT ON COLUMN ty_company_t.annual_revenue IS '营收规模区间';
COMMENT ON COLUMN ty_company_t.company_rank IS '公司级别：世界500强、中国500强、独角兽等';
COMMENT ON COLUMN ty_company_t.address IS '详细地址';
COMMENT ON COLUMN ty_company_t.province IS '省';
COMMENT ON COLUMN ty_company_t.city IS '市';
COMMENT ON COLUMN ty_company_t.district IS '区';
COMMENT ON COLUMN ty_company_t.effective_flag IS '生效标识：Y生效，N失效';
COMMENT ON COLUMN ty_company_t.created_by IS '创建人';
COMMENT ON COLUMN ty_company_t.create_date_time IS '创建时间';
COMMENT ON COLUMN ty_company_t.last_update_by IS '更新人';
COMMENT ON COLUMN ty_company_t.last_update_date_time IS '更新时间';
COMMENT ON COLUMN ty_company_t.description IS '描述';
COMMENT ON COLUMN ty_company_t.delete_flag IS '删除标识：Y删除，N有效';

CREATE INDEX idx_company_name ON ty_company_t(company_name);
CREATE INDEX idx_province_city ON ty_company_t(province, city);

-- 公司表更新时间触发器
CREATE OR REPLACE FUNCTION update_timestamp_func()
RETURNS TRIGGER AS $$
BEGIN
    NEW.last_update_date_time = CURRENT_TIMESTAMP;
    RETURN NEW;
END;
$$ LANGUAGE plpgsql;

CREATE TRIGGER trg_company_update_time
    BEFORE UPDATE ON ty_company_t
    FOR EACH ROW
    EXECUTE FUNCTION update_timestamp_func();


-- ---------------------------------------------------
-- 2. 资质表 (ty_qualification_t)
-- ---------------------------------------------------
DROP TABLE IF EXISTS ty_qualification_t CASCADE;
CREATE TABLE ty_qualification_t (
    qualification_id BIGSERIAL PRIMARY KEY,
    company_id BIGINT NOT NULL,
    cert_no VARCHAR(50) NOT NULL,
    cert_scope VARCHAR(1000),
    issue_authority VARCHAR(100),
    valid_from DATE,
    valid_to DATE,
    cert_status VARCHAR(20) DEFAULT '正常',
    created_by VARCHAR(64),
    create_date_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    last_update_by VARCHAR(64),
    last_update_date_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    description VARCHAR(500),
    delete_flag CHAR(1) DEFAULT 'N',
    CONSTRAINT uk_cert_no UNIQUE (cert_no)
);

COMMENT ON TABLE ty_qualification_t IS '资质表';
COMMENT ON COLUMN ty_qualification_t.qualification_id IS '技术主键';
COMMENT ON COLUMN ty_qualification_t.company_id IS '关联公司ID';
COMMENT ON COLUMN ty_qualification_t.cert_no IS '证书编号，如D2310XXXXX';
COMMENT ON COLUMN ty_qualification_t.cert_scope IS '资质范围，证书上涵盖的业务领域汇总';
COMMENT ON COLUMN ty_qualification_t.issue_authority IS '发证机关：住建部、省住建厅或市局';
COMMENT ON COLUMN ty_qualification_t.valid_from IS '有效期起始日期';
COMMENT ON COLUMN ty_qualification_t.valid_to IS '有效期截止日期';
COMMENT ON COLUMN ty_qualification_t.cert_status IS '证书状态：正常、已逾期、变更中、注销';
COMMENT ON COLUMN ty_qualification_t.created_by IS '创建人';
COMMENT ON COLUMN ty_qualification_t.create_date_time IS '创建时间';
COMMENT ON COLUMN ty_qualification_t.last_update_by IS '更新人';
COMMENT ON COLUMN ty_qualification_t.last_update_date_time IS '更新时间';
COMMENT ON COLUMN ty_qualification_t.description IS '描述';
COMMENT ON COLUMN ty_qualification_t.delete_flag IS '删除标识：Y删除，N有效';

CREATE INDEX idx_qual_company_id ON ty_qualification_t(company_id);
CREATE INDEX idx_qual_valid_to ON ty_qualification_t(valid_to);
CREATE INDEX idx_qual_cert_status ON ty_qualification_t(cert_status);

CREATE TRIGGER trg_qualification_update_time
    BEFORE UPDATE ON ty_qualification_t
    FOR EACH ROW
    EXECUTE FUNCTION update_timestamp_func();

-- ---------------------------------------------------
-- 3. 资质明细表 (ty_qualification_detail_t)
-- ---------------------------------------------------
DROP TABLE IF EXISTS ty_qualification_detail_t CASCADE;
CREATE TABLE ty_qualification_detail_t (
    qualification_detail_id BIGSERIAL PRIMARY KEY,
    qualification_id BIGINT NOT NULL,
    seq_code CHAR(1) NOT NULL,
    level_code CHAR(1),
    spec_code VARCHAR(100),
    is_primary CHAR(1) DEFAULT 'N',
    created_by VARCHAR(64),
    create_date_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    last_update_by VARCHAR(64),
    last_update_date_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    description VARCHAR(500),
    delete_flag CHAR(1) DEFAULT 'N'
);

COMMENT ON TABLE ty_qualification_detail_t IS '资质明细表';
COMMENT ON COLUMN ty_qualification_detail_t.qualification_detail_id IS '技术主键';
COMMENT ON COLUMN ty_qualification_detail_t.qualification_id IS '关联资质ID';
COMMENT ON COLUMN ty_qualification_detail_t.seq_code IS '资质序列：A-施工总承包、B-专业承包、C-施工劳务';
COMMENT ON COLUMN ty_qualification_detail_t.level_code IS '资质级别：0-特级、1-一级、2-二级、3-三级';
COMMENT ON COLUMN ty_qualification_detail_t.spec_code IS '资质类别/专业：建筑工程、市政公用、钢结构等';
COMMENT ON COLUMN ty_qualification_detail_t.is_primary IS '是否为主项：Y是，N否';
COMMENT ON COLUMN ty_qualification_detail_t.created_by IS '创建人';
COMMENT ON COLUMN ty_qualification_detail_t.create_date_time IS '创建时间';
COMMENT ON COLUMN ty_qualification_detail_t.last_update_by IS '更新人';
COMMENT ON COLUMN ty_qualification_detail_t.last_update_date_time IS '更新时间';
COMMENT ON COLUMN ty_qualification_detail_t.description IS '描述';
COMMENT ON COLUMN ty_qualification_detail_t.delete_flag IS '删除标识：Y删除，N有效';

CREATE INDEX idx_qual_detail_qual_id ON ty_qualification_detail_t(qualification_id);
CREATE INDEX idx_qual_detail_seq_code ON ty_qualification_detail_t(seq_code);
CREATE INDEX idx_qual_detail_level_code ON ty_qualification_detail_t(level_code);

CREATE TRIGGER trg_qual_detail_update_time
    BEFORE UPDATE ON ty_qualification_detail_t
    FOR EACH ROW
    EXECUTE FUNCTION update_timestamp_func();

-- ---------------------------------------------------
-- 4. 安全许可证表 (ty_safety_license_t)
-- ---------------------------------------------------
DROP TABLE IF EXISTS ty_safety_license_t CASCADE;
CREATE TABLE ty_safety_license_t (
    safety_license_id BIGSERIAL PRIMARY KEY,
    company_id BIGINT NOT NULL,
    license_no VARCHAR(100) NOT NULL,
    issue_authority VARCHAR(100),
    license_status VARCHAR(20) DEFAULT '正常',
    valid_from DATE,
    valid_to DATE,
    permit_scope VARCHAR(500) DEFAULT '建筑施工',
    created_by VARCHAR(64),
    create_date_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    last_update_by VARCHAR(64),
    last_update_date_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    description VARCHAR(500),
    delete_flag CHAR(1) DEFAULT 'N',
    CONSTRAINT uk_license_no UNIQUE (license_no)
);

COMMENT ON TABLE ty_safety_license_t IS '安全许可证表';
COMMENT ON COLUMN ty_safety_license_t.safety_license_id IS '技术主键';
COMMENT ON COLUMN ty_safety_license_t.company_id IS '关联公司ID';
COMMENT ON COLUMN ty_safety_license_t.license_no IS '许可证编号，如(X)安许证字〔202X〕XXXXXX';
COMMENT ON COLUMN ty_safety_license_t.issue_authority IS '发证机关，通常为省/市级住房和城乡建设厅';
COMMENT ON COLUMN ty_safety_license_t.license_status IS '证书状态：正常、延期中、被吊销、已过期';
COMMENT ON COLUMN ty_safety_license_t.valid_from IS '有效期起始日期';
COMMENT ON COLUMN ty_safety_license_t.valid_to IS '有效期截止日期，通常为3年';
COMMENT ON COLUMN ty_safety_license_t.permit_scope IS '许可范围';
COMMENT ON COLUMN ty_safety_license_t.created_by IS '创建人';
COMMENT ON COLUMN ty_safety_license_t.create_date_time IS '创建时间';
COMMENT ON COLUMN ty_safety_license_t.last_update_by IS '更新人';
COMMENT ON COLUMN ty_safety_license_t.last_update_date_time IS '更新时间';
COMMENT ON COLUMN ty_safety_license_t.description IS '描述';
COMMENT ON COLUMN ty_safety_license_t.delete_flag IS '删除标识：Y删除，N有效';

CREATE INDEX idx_safety_license_company_id ON ty_safety_license_t(company_id);
CREATE INDEX idx_safety_license_valid_to ON ty_safety_license_t(valid_to);
CREATE INDEX idx_safety_license_status ON ty_safety_license_t(license_status);

CREATE TRIGGER trg_safety_license_update_time
    BEFORE UPDATE ON ty_safety_license_t
    FOR EACH ROW
    EXECUTE FUNCTION update_timestamp_func();

-- ---------------------------------------------------
-- 5. 人员表 (ty_personnel_t)
-- ---------------------------------------------------
DROP TABLE IF EXISTS ty_personnel_t CASCADE;
CREATE TABLE ty_personnel_t (
    personnel_id BIGSERIAL PRIMARY KEY,
    global_user_id VARCHAR(64) NOT NULL,
    business_key VARCHAR(50) NOT NULL,
    company_id BIGINT,
    real_name VARCHAR(50) NOT NULL,
    id_card_no VARCHAR(100),
    mobile VARCHAR(20),
    entry_date DATE,
    status VARCHAR(20) DEFAULT '在职',
    created_by VARCHAR(64),
    create_date_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    last_update_by VARCHAR(64),
    last_update_date_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    description VARCHAR(500),
    delete_flag CHAR(1) DEFAULT 'N',
    CONSTRAINT uk_global_user_id UNIQUE (global_user_id),
    CONSTRAINT uk_business_key UNIQUE (business_key)
);

COMMENT ON TABLE ty_personnel_t IS '人员表';
COMMENT ON COLUMN ty_personnel_t.personnel_id IS '技术主键';
COMMENT ON COLUMN ty_personnel_t.global_user_id IS '全局唯一标识UUID';
COMMENT ON COLUMN ty_personnel_t.business_key IS '业务主键，拼音+数字，如li_si_01';
COMMENT ON COLUMN ty_personnel_t.company_id IS '所属公司ID';
COMMENT ON COLUMN ty_personnel_t.real_name IS '真实姓名';
COMMENT ON COLUMN ty_personnel_t.id_card_no IS '身份证号，加密存储';
COMMENT ON COLUMN ty_personnel_t.mobile IS '手机号';
COMMENT ON COLUMN ty_personnel_t.entry_date IS '入职日期';
COMMENT ON COLUMN ty_personnel_t.status IS '状态：在职、离职、兼职、挂证';
COMMENT ON COLUMN ty_personnel_t.created_by IS '创建人';
COMMENT ON COLUMN ty_personnel_t.create_date_time IS '创建时间';
COMMENT ON COLUMN ty_personnel_t.last_update_by IS '更新人';
COMMENT ON COLUMN ty_personnel_t.last_update_date_time IS '更新时间';
COMMENT ON COLUMN ty_personnel_t.description IS '描述';
COMMENT ON COLUMN ty_personnel_t.delete_flag IS '删除标识：Y删除，N有效';

CREATE INDEX idx_personnel_company_id ON ty_personnel_t(company_id);
CREATE INDEX idx_personnel_real_name ON ty_personnel_t(real_name);
CREATE INDEX idx_personnel_mobile ON ty_personnel_t(mobile);

CREATE TRIGGER trg_personnel_update_time
    BEFORE UPDATE ON ty_personnel_t
    FOR EACH ROW
    EXECUTE FUNCTION update_timestamp_func();

-- ---------------------------------------------------
-- 6. 证书表 (ty_certificate_t)
-- ---------------------------------------------------
DROP TABLE IF EXISTS ty_certificate_t CASCADE;
CREATE TABLE ty_certificate_t (
    certificate_id BIGSERIAL PRIMARY KEY,
    cert_id VARCHAR(64) NOT NULL,
    global_user_id VARCHAR(64) NOT NULL,
    cert_type VARCHAR(30) NOT NULL,
    cert_name VARCHAR(100) NOT NULL,
    cert_no VARCHAR(100),
    major VARCHAR(100),
    issue_authority VARCHAR(100),
    issue_date DATE,
    expire_date DATE,
    status VARCHAR(20) DEFAULT '正常',
    created_by VARCHAR(64),
    create_date_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    last_update_by VARCHAR(64),
    last_update_date_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    description VARCHAR(500),
    delete_flag CHAR(1) DEFAULT 'N',
    CONSTRAINT uk_cert_id UNIQUE (cert_id)
);

COMMENT ON TABLE ty_certificate_t IS '证书表';
COMMENT ON COLUMN ty_certificate_t.certificate_id IS '技术主键';
COMMENT ON COLUMN ty_certificate_t.cert_id IS '证书唯一标识UUID';
COMMENT ON COLUMN ty_certificate_t.global_user_id IS '关联人员ID';
COMMENT ON COLUMN ty_certificate_t.cert_type IS '证书大类：注册类、职称类、岗位类、特种作业类';
COMMENT ON COLUMN ty_certificate_t.cert_name IS '证书名称：一级建造师、高级工程师、安全员B证等';
COMMENT ON COLUMN ty_certificate_t.cert_no IS '证书编号/注册号';
COMMENT ON COLUMN ty_certificate_t.major IS '注册专业：建筑工程、市政公用、机电工程等';
COMMENT ON COLUMN ty_certificate_t.issue_authority IS '发证机关：住建部、人社厅等';
COMMENT ON COLUMN ty_certificate_t.issue_date IS '发证日期';
COMMENT ON COLUMN ty_certificate_t.expire_date IS '有效期至，监控核心字段';
COMMENT ON COLUMN ty_certificate_t.status IS '状态：正常、延续中、注销、被扣证';
COMMENT ON COLUMN ty_certificate_t.created_by IS '创建人';
COMMENT ON COLUMN ty_certificate_t.create_date_time IS '创建时间';
COMMENT ON COLUMN ty_certificate_t.last_update_by IS '更新人';
COMMENT ON COLUMN ty_certificate_t.last_update_date_time IS '更新时间';
COMMENT ON COLUMN ty_certificate_t.description IS '描述';
COMMENT ON COLUMN ty_certificate_t.delete_flag IS '删除标识：Y删除，N有效';

CREATE INDEX idx_cert_global_user_id ON ty_certificate_t(global_user_id);
CREATE INDEX idx_cert_type ON ty_certificate_t(cert_type);
CREATE INDEX idx_cert_expire_date ON ty_certificate_t(expire_date);
CREATE INDEX idx_cert_status ON ty_certificate_t(status);

CREATE TRIGGER trg_certificate_update_time
    BEFORE UPDATE ON ty_certificate_t
    FOR EACH ROW
    EXECUTE FUNCTION update_timestamp_func();

DROP TABLE IF EXISTS ty_articles_t CASCADE;
CREATE TABLE IF NOT EXISTS ty_articles_t (
    article_id BIGSERIAL PRIMARY KEY,
    title VARCHAR(500) NOT NULL,
    url VARCHAR(1000) NOT NULL UNIQUE,
    summary TEXT,
    publish_date TIMESTAMP,
    source VARCHAR(100) NOT NULL,
    category VARCHAR(100),
    author VARCHAR(100),
    content TEXT,
    is_crawled BOOLEAN DEFAULT FALSE,
    created_by VARCHAR(64),
    create_date_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    last_update_by VARCHAR(64),
    last_update_date_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    delete_flag CHAR(1) DEFAULT 'N'
);

COMMENT ON TABLE ty_articles_t IS '资讯文章表';
COMMENT ON COLUMN ty_articles_t.article_id IS '资讯ID';
COMMENT ON COLUMN ty_articles_t.title IS '文章标题';
COMMENT ON COLUMN ty_articles_t.url IS '文章URL';
COMMENT ON COLUMN ty_articles_t.summary IS '文章摘要';
COMMENT ON COLUMN ty_articles_t.publish_date IS '发布时间';
COMMENT ON COLUMN ty_articles_t.source IS '来源';
COMMENT ON COLUMN ty_articles_t.category IS '分类';
COMMENT ON COLUMN ty_articles_t.author IS '作者';
COMMENT ON COLUMN ty_articles_t.content IS '文章内容';
COMMENT ON COLUMN ty_articles_t.is_crawled IS '是否已爬取';
COMMENT ON COLUMN ty_articles_t.created_by IS '创建人';
COMMENT ON COLUMN ty_articles_t.create_date_time IS '创建时间';
COMMENT ON COLUMN ty_articles_t.last_update_by IS '最后更新人';
COMMENT ON COLUMN ty_articles_t.last_update_date_time IS '最后更新时间';
COMMENT ON COLUMN ty_articles_t.delete_flag IS '删除标识：Y-已删除，N-未删除';

CREATE INDEX IF NOT EXISTS idx_article_source ON ty_articles_t(source);
CREATE INDEX IF NOT EXISTS idx_article_publish_date ON ty_articles_t(publish_date);
CREATE INDEX IF NOT EXISTS idx_article_category ON ty_articles_t(category);

CREATE TRIGGER trg_article_update_time
    BEFORE UPDATE ON ty_articles_t
    FOR EACH ROW
    EXECUTE FUNCTION update_timestamp_func();

-- =====================================================
-- 三、ER关系说明
-- =====================================================
/*
实体关系图：

┌─────────────┐
│   公司      │
│ty_company_t │
└──────┬──────┘
       │
       │ 1:N
       ├────────────────────────┬────────────────────────┐
       │                        │                        │
       ▼                        ▼                        ▼
┌─────────────┐         ┌─────────────┐         ┌─────────────┐
│    资质     │         │ 安全许可证  │         │    人员     │
│ty_qualification_t│     │ty_safety_license_t│   │ty_personnel_t│
└──────┬──────┘         └─────────────┘         └──────┬──────┘
       │                                               │
       │ 1:N                                           │ 1:N
       ▼                                               ▼
┌─────────────┐                                 ┌─────────────┐
│  资质明细   │                                 │    证书     │
│ty_qualification_detail_t│                      │ty_certificate_t│
└─────────────┘                                 └─────────────┘

关系说明：
1. 公司 1:N 资质 - 一个公司可拥有多个资质证书
2. 资质 1:N 资质明细 - 一个资质证书可包含多个资质类别
3. 公司 1:N 安全许可证 - 一个公司可拥有多个安全许可证
4. 公司 1:N 人员 - 一个公司可有多个员工
5. 人员 1:N 证书 - 一个人可持有多个证书
*/

-- =====================================================
-- 四、索引设计说明
-- =====================================================
/*
索引策略：
1. 主键索引：所有表使用BIGSERIAL作为技术主键
2. 唯一索引：业务主键（如company_code、cert_no、license_no等）
3. 外键索引：关联字段建立普通索引
4. 查询索引：常用查询条件字段（如状态、日期、名称等）
5. 组合索引：地域查询（province, city）
*/

-- =====================================================
-- 五、枚举值说明
-- =====================================================
/*
1. 公司类型 (entity_type):
   - 有限责任公司
   - 股份有限公司
   - 合伙企业
   - 个人独资企业
   - 其他

2.人员规模 (employee_range):
   - 0-50人
   - 50-200人
   - 200-500人
   - 500-1000人
   - 1000人以上

3. 资质序列 (seq_code):
   - A: 施工总承包
   - B: 专业承包
   - C: 施工劳务

4. 资质级别 (level_code):
   - 0: 特级
   - 1: 一级
   - 2: 二级
   - 3: 三级

5. 证书大类 (cert_type):
   - 注册类
   - 职称类
   - 岗位类
   - 特种作业类

6. 人员状态 (status):
   - 在职
   - 离职
   - 兼职
   - 挂证

7. 证书状态 (cert_status/license_status):
   - 正常
   - 已逾期/已过期
   - 变更中/延期中
   - 注销/被吊销
*/

-- =====================================================
-- 三、建表语句（续）
-- =====================================================

-- ---------------------------------------------------
-- 11. 公告表 (ty_announcement_t)
-- ---------------------------------------------------
DROP TABLE IF EXISTS ty_announcement_t CASCADE;
CREATE TABLE ty_announcement_t (
    id BIGSERIAL PRIMARY KEY,
    title VARCHAR(200) NOT NULL,
    content TEXT,
    type VARCHAR(20) DEFAULT 'info',
    publisher VARCHAR(50),
    publish_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    is_top BOOLEAN DEFAULT FALSE,
    status VARCHAR(20) DEFAULT 'published',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    deleted BOOLEAN DEFAULT FALSE
);

COMMENT ON TABLE ty_announcement_t IS '系统公告表';
COMMENT ON COLUMN ty_announcement_t.id IS '公告ID';
COMMENT ON COLUMN ty_announcement_t.title IS '公告标题';
COMMENT ON COLUMN ty_announcement_t.content IS '公告内容';
COMMENT ON COLUMN ty_announcement_t.type IS '公告类型：info-普通，warning-警告，success-成功，danger-紧急';
COMMENT ON COLUMN ty_announcement_t.publisher IS '发布人';
COMMENT ON COLUMN ty_announcement_t.publish_time IS '发布时间';
COMMENT ON COLUMN ty_announcement_t.is_top IS '是否置顶';
COMMENT ON COLUMN ty_announcement_t.status IS '状态：published-已发布，draft-草稿';
COMMENT ON COLUMN ty_announcement_t.deleted IS '软删除标识';

CREATE INDEX idx_announcement_publish_time ON ty_announcement_t(publish_time);
CREATE INDEX idx_announcement_is_top ON ty_announcement_t(is_top);
CREATE INDEX idx_announcement_status ON ty_announcement_t(status);

CREATE TRIGGER trg_announcement_update_time
    BEFORE UPDATE ON ty_announcement_t
    FOR EACH ROW
    EXECUTE FUNCTION update_timestamp_func();

-- ---------------------------------------------------
-- 12. 待办事项表 (ty_todo_t)
-- ---------------------------------------------------
DROP TABLE IF EXISTS ty_todo_t CASCADE;
CREATE TABLE ty_todo_t (
    id BIGSERIAL PRIMARY KEY,
    user_id BIGINT NOT NULL,
    title VARCHAR(200) NOT NULL,
    description TEXT,
    category VARCHAR(30) DEFAULT 'system',
    priority VARCHAR(20) DEFAULT 'medium',
    due_date TIMESTAMP,
    link VARCHAR(500),
    is_completed BOOLEAN DEFAULT FALSE,
    completed_at TIMESTAMP,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    deleted BOOLEAN DEFAULT FALSE
);

COMMENT ON TABLE ty_todo_t IS '待办事项表';
COMMENT ON COLUMN ty_todo_t.id IS '待办ID';
COMMENT ON COLUMN ty_todo_t.user_id IS '用户ID';
COMMENT ON COLUMN ty_todo_t.title IS '待办标题';
COMMENT ON COLUMN ty_todo_t.description IS '待办描述';
COMMENT ON COLUMN ty_todo_t.category IS '分类：certificate-证书，qualification-资质，safetyLicense-安全许可，personnel-人员，system-系统';
COMMENT ON COLUMN ty_todo_t.priority IS '优先级：urgent-紧急，high-高，medium-中，low-低';
COMMENT ON COLUMN ty_todo_t.due_date IS '截止日期';
COMMENT ON COLUMN ty_todo_t.link IS '跳转链接';
COMMENT ON COLUMN ty_todo_t.is_completed IS '是否已完成';
COMMENT ON COLUMN ty_todo_t.completed_at IS '完成时间';
COMMENT ON COLUMN ty_todo_t.deleted IS '软删除标识';

CREATE INDEX idx_todo_user_id ON ty_todo_t(user_id);
CREATE INDEX idx_todo_is_completed ON ty_todo_t(is_completed);
CREATE INDEX idx_todo_due_date ON ty_todo_t(due_date);
CREATE INDEX idx_todo_priority ON ty_todo_t(priority);

CREATE TRIGGER trg_todo_update_time
    BEFORE UPDATE ON ty_todo_t
    FOR EACH ROW
    EXECUTE FUNCTION update_timestamp_func();

-- =====================================================
-- 四、索引设计说明
-- =====================================================
-- 六、示例数据插入
-- =====================================================

-- 插入测试用户（密码：Test1234，使用BCrypt加密）
-- BCrypt密码可以通过在线工具或代码生成，这里提供一个预生成的密码
INSERT INTO t_user (username, password, email, phone, nickname, status)
VALUES 
('admin', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iAt6Z5EHsM8lE9lBOsl7iAt6Z5E', 
 'admin@example.com', '13800000000', '管理员', 'ACTIVE'),
('test', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iAt6Z5EHsM8lE9lBOsl7iAt6Z5E', 
 'test@example.com', '13900000000', '测试用户', 'ACTIVE');

INSERT INTO ty_company_t (company_code, company_name, short_name, unified_credit_code, landline_phone, 
    established_date, entity_type, industry, employee_range, annual_revenue, company_rank, 
    address, province, city, district, effective_flag, created_by)
VALUES 
('C000001', '浙江建设集团有限公司', '浙江建设', '91330000XXXXXXXXXX', '0571-88888888',
    '2010-05-18', '有限责任公司', '建筑业', '500-1000人', '5-10亿', '中国500强',
    '浙江省杭州市西湖区文三路100号', '浙江省', '杭州市', '西湖区', 'Y', 'admin');

INSERT INTO ty_personnel_t (global_user_id, business_key, company_id, real_name, id_card_no, 
    mobile, entry_date, status, created_by)
VALUES 
(uuid_generate_v4(), 'zhang_san_01', 1, '张三', 'encrypted_id_card_no', '13800138000',
    '2020-03-15', '在职', 'admin');

INSERT INTO ty_certificate_t (cert_id, global_user_id, cert_type, cert_name, cert_no, 
    major, issue_authority, issue_date, expire_date, status, created_by)
SELECT 
    uuid_generate_v4(), 
    p.global_user_id, 
    '注册类', 
    '一级建造师', 
    'ZJ2020001234',
    '建筑工程', 
    '浙江省住房和城乡建设厅', 
    '2020-06-01', 
    '2025-06-01', 
    '正常', 
    'admin'
FROM ty_personnel_t p WHERE p.business_key = 'zhang_san_01';
