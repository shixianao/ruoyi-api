package com.erp.biz.collection.domain;

import com.baomidou.mybatisplus.annotation.*;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.erp.common.annotation.Excel;
import com.erp.common.core.domain.BaseEntity;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.util.Date;

/**
 * 收集表属性表对象 collection_form_property
 * 
 * @author erp
 * @date 2025-11-02
 */
@Data
@NoArgsConstructor
@Accessors(chain = true)
@TableName("collection_form_property")
public class CollectionFormProperty extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 编号 */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /** 收集表ID */
    @Excel(name = "收集表ID")
    private Long formId;

    /** 属性类型（1-填空，2-单选，3-多选，4-简答，5-图片，6-视频） */
    @Excel(name = "属性类型", readConverterExp = "1=填空,2=单选,3=多选,4=简答,5=图片,6=视频")
    private Integer type;

    /** 属性标题 */
    @Excel(name = "属性标题")
    private String title;

    /** 属性描述 */
    @Excel(name = "属性描述")
    private String description;

    /** 选项（单选/多选时使用，JSON格式） */
    @Excel(name = "选项")
    private String options;

    /** 是否必填（0-否，1-是） */
    @Excel(name = "是否必填", readConverterExp = "0=否,1=是")
    private Integer required;

    /** 排序顺序 */
    @Excel(name = "排序顺序")
    private Integer sortOrder;

    /** 删除标志（0代表存在 2代表删除） */
    @Excel(name = "删除标志", readConverterExp = "0=存在,2=删除")
    @TableLogic
    private String delFlag;

    /** 租户编号 */
    private Long tenantId;
}
