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
 * 收集表回复表对象 collection_form_reply
 * 
 * @author erp
 * @date 2025-11-02
 */
@Data
@NoArgsConstructor
@Accessors(chain = true)
@TableName("collection_form_reply")
public class CollectionFormReply extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 编号 */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /** 收集表ID */
    @Excel(name = "收集表ID")
    private Long formId;

    /** 回复用户ID */
    @Excel(name = "回复用户ID")
    private Long userId;

    /** 回复用户名 */
    @Excel(name = "回复用户名")
    private String userName;

    /** 回复时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "回复时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date replyTime;

    /** 删除标志（0代表存在 2代表删除） */
    @Excel(name = "删除标志", readConverterExp = "0=存在,2=删除")
    @TableLogic
    private String delFlag;

    /** 租户编号 */
    private Long tenantId;
}
