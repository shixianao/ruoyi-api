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
 * 收集表主表对象 collection_form
 * 
 * @author erp
 * @date 2025-11-02
 */
@Data
@NoArgsConstructor
@Accessors(chain = true)
@TableName("collection_form")
public class CollectionForm extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 编号 */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /** 收集表名称 */
    @Excel(name = "收集表名称")
    private String name;

    /** 收集表描述 */
    @Excel(name = "收集表描述")
    private String description;

    /** 状态（0-草稿，1-已发布，2-已结束） */
    @Excel(name = "状态", readConverterExp = "0=草稿,1=已发布,2=已结束")
    private Integer status;

    /** 分享链接 */
    @Excel(name = "分享链接")
    private String shareUrl;

    /** 删除标志（0代表存在 2代表删除） */
    @Excel(name = "删除标志", readConverterExp = "0=存在,2=删除")
    @TableLogic
    private String delFlag;

    /** 租户编号 */
    private Long tenantId;
}
