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
 * 收集表回复附件表对象 collection_form_reply_attachment
 * 
 * @author erp
 * @date 2025-11-02
 */
@Data
@NoArgsConstructor
@Accessors(chain = true)
@TableName("collection_form_reply_attachment")
public class CollectionFormReplyAttachment extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 编号 */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /** 回复ID */
    @Excel(name = "回复ID")
    private Long replyId;

    /** 属性ID */
    @Excel(name = "属性ID")
    private Long propertyId;

    /** 文件ID（关联sys_file表） */
    @Excel(name = "文件ID")
    private Long fileId;

    /** 删除标志（0代表存在 2代表删除） */
    @Excel(name = "删除标志", readConverterExp = "0=存在,2=删除")
    @TableLogic
    private String delFlag;

    /** 租户编号 */
    private Long tenantId;
}
