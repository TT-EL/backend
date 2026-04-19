package com.tongyin.application.safetylicense.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

/**
 * 创建安全许可证请求DTO
 * <p>
 * 用于接收前端创建安全许可证的请求参数，包含必填字段校验。
 * 属于应用层（Application Layer）的数据传输对象。
 * </p>
 *
 * @author tongyin
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "创建安全许可证请求")
public class CreateSafetyLicenseRequest {

    /**
     * 公司ID，必填，关联建筑施工企业
     */
    @NotNull(message = "公司ID不能为空")
    @Schema(description = "公司ID", example = "1", required = true)
    private Long companyId;

    /**
     * 许可证编号，必填，业务唯一标识
     */
    @NotBlank(message = "许可证编号不能为空")
    @Schema(description = "许可证编号", example = "(浙)安许证字〔2023〕000001", required = true)
    private String licenseNo;

    /**
     * 发证机关
     */
    @Schema(description = "发证机关", example = "浙江省住房和城乡建设厅")
    private String issueAuthority;

    /**
     * 有效期起始日期
     */
    @Schema(description = "有效期起始日期", example = "2023-01-01")
    private LocalDate validFrom;

    /**
     * 有效期截止日期
     */
    @Schema(description = "有效期截止日期", example = "2026-01-01")
    private LocalDate validTo;

    /**
     * 许可范围，默认为"建筑施工"
     */
    @Schema(description = "许可范围", example = "建筑施工")
    private String permitScope;

    /**
     * 描述信息
     */
    @Schema(description = "描述")
    private String description;
}
