package com.tongyin.application.safetylicense.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

/**
 * 更新安全许可证请求DTO
 * <p>
 * 用于接收前端更新安全许可证基本信息的请求参数，所有字段均为可选。
 * 属于应用层（Application Layer）的数据传输对象。
 * </p>
 *
 * @author tongyin
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "更新安全许可证请求")
public class UpdateSafetyLicenseRequest {

    /**
     * 许可证编号
     */
    @Schema(description = "许可证编号", example = "(浙)安许证字〔2023〕000001")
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
     * 许可范围
     */
    @Schema(description = "许可范围", example = "建筑施工")
    private String permitScope;

    /**
     * 描述信息
     */
    @Schema(description = "描述")
    private String description;
}
