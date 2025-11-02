package com.erp.biz.secondhand.bo;

import com.diboot.core.binding.annotation.BindQuery;
// 正确的应该是 import com.diboot.core.binding.query.BindQuery;
import com.diboot.core.vo.Pagination;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.Date;

/**
 * 二手物品信息查询BO
 *
 * @author erp
 * @date 2025-11-02
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class BizSecondhandItemQueryBo extends Pagination {
    
    /**
     * 物品名称
     */
    @BindQuery(comparison = "LIKE")
    private String name;
    
    /**
     * 标签
     */
    @BindQuery(comparison = "LIKE")
    private String tags;
    
    /**
     * 发布人ID
     */
    @BindQuery
    private Long userId;
    
    /**
     * 状态（0正常 1下架）
     */
    @BindQuery
    private String status;
    
    /**
     * 创建时间开始
     */
    @BindQuery(comparison = ">=", field = "createTime")
    private Date createTimeStart;
    
    /**
     * 创建时间结束
     */
    @BindQuery(comparison = "<=", field = "createTime")
    private Date createTimeEnd;
}
