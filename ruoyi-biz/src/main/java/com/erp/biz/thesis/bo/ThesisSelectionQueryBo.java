package com.erp.biz.thesis.bo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import com.diboot.core.binding.query.BindQuery;
import com.diboot.core.binding.query.Comparison;

/**
 * 学生选题分页查询对象 thesis_selection
 *
 * @author erp
 * @date 2023-10-05
 */
@Data
@ApiModel("学生选题分页查询对象")
public class ThesisSelectionQueryBo {

    /** 分页大小 */
    @ApiModelProperty("分页大小")
    @BindQuery(ignore = true)
    private Integer pageSize;
    /** 当前页数 */
    @ApiModelProperty("当前页数")
    @BindQuery(ignore = true)
    private Integer pageNum;

    /** 题目ID */
    @ApiModelProperty("题目ID")
    @BindQuery(comparison = Comparison.EQ)
    private Long topicId;
    /** 学生ID */
    @ApiModelProperty("学生ID")
    @BindQuery(comparison = Comparison.EQ)
    private Long studentId;
    /** 状态（0申请中 1已通过 2已拒绝） */
    @ApiModelProperty("状态（0申请中 1已通过 2已拒绝）")
    @BindQuery(comparison = Comparison.EQ)
    private String status;
}