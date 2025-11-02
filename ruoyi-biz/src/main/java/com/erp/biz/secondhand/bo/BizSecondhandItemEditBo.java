package com.erp.biz.secondhand.bo;

import lombok.Data;
import org.hibernate.validator.constraints.Length;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

/**
 * 二手物品信息编辑BO
 *
 * @author erp
 * @date 2025-11-02
 */
@Data
public class BizSecondhandItemEditBo {
    
    /**
     * 主键
     */
    @NotNull(message = "主键不能为空")
    private Long id;
    
    /**
     * 物品名称
     */
    @NotBlank(message = "物品名称不能为空")
    @Length(max = 100, message = "物品名称不能超过100个字符")
    private String name;
    
    /**
     * 标签（多个标签用逗号分隔）
     */
    @Length(max = 200, message = "标签不能超过200个字符")
    private String tags;
    
    /**
     * 图片URL（多个图片用逗号分隔）
     */
    @Length(max = 1000, message = "图片URL不能超过1000个字符")
    private String images;
    
    /**
     * 视频URL
     */
    @Length(max = 500, message = "视频URL不能超过500个字符")
    private String video;
    
    /**
     * 描述（富文本）
     */
    @Length(max = 2000, message = "描述不能超过2000个字符")
    private String description;
    
    /**
     * 状态（0正常 1下架）
     */
    private String status;
    
    /**
     * 备注
     */
    @Length(max = 500, message = "备注不能超过500个字符")
    private String remark;
}
