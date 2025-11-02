package com.erp.biz.thesis.bo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import com.diboot.core.binding.query.BindQuery;
import com.diboot.core.binding.query.Comparison;

/**
 * 论文题目分页查询对象 thesis_topic
 *
 * @author erp
 * @date 2023-10-05
 */
@Data
@ApiModel("论文题目分页查询对象")
public class ThesisTopicQueryBo {

    /** 分页大小 */
    @ApiModelProperty("分页大小")
    @BindQuery(ignore = true)
    private Integer pageSize;
    /** 当前页数 */
    @ApiModelProperty("当前页数")
    @BindQuery(ignore = true)
    private Integer pageNum;

    /** 题目名称 */
    @ApiModelProperty("题目名称")
    @BindQuery(comparison = Comparison.LIKE)
    private String topicName;
    /** 指导老师ID */
    @ApiModelProperty("指导老师ID")
    @BindQuery(comparison = Comparison.EQ)
    private Long teacherId;
    /** 状态（0待选 1已选满 2已结束） */
    @ApiModelProperty("状态（0待选 1已选满 2已结束）")
    @BindQuery(comparison = Comparison.EQ)
    private String status;
}