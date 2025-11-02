package com.erp.biz.collection.service;

import com.erp.biz.collection.domain.CollectionFormReply;
import com.erp.common.core.domain.PageQuery;
import com.erp.common.core.page.TableDataInfo;

import java.util.List;

/**
 * 收集表回复表Service接口
 * 
 * @author erp
 * @date 2025-11-02
 */
public interface ICollectionFormReplyService
{
    /**
     * 查询收集表回复表
     * 
     * @param id 收集表回复表主键
     * @return 收集表回复表
     */
    public CollectionFormReply selectCollectionFormReplyById(Long id);

    /**
     * 查询收集表回复表列表
     * 
     * @param collectionFormReply 收集表回复表
     * @param pageQuery 分页查询参数
     * @return 收集表回复表集合
     */
    public TableDataInfo<CollectionFormReply> selectCollectionFormReplyList(CollectionFormReply collectionFormReply, PageQuery pageQuery);
    
    /**
     * 根据收集表ID查询回复列表
     * 
     * @param formId 收集表ID
     * @return 收集表回复表集合
     */
    public List<CollectionFormReply> selectCollectionFormReplyByFormId(Long formId);

    /**
     * 新增收集表回复表
     * 
     * @param collectionFormReply 收集表回复表
     * @return 结果
     */
    public int insertCollectionFormReply(CollectionFormReply collectionFormReply);

    /**
     * 修改收集表回复表
     * 
     * @param collectionFormReply 收集表回复表
     * @return 结果
     */
    public int updateCollectionFormReply(CollectionFormReply collectionFormReply);

    /**
     * 批量删除收集表回复表
     * 
     * @param ids 需要删除的收集表回复表主键集合
     * @return 结果
     */
    public int deleteCollectionFormReplyByIds(Long[] ids);

    /**
     * 删除收集表回复表信息
     * 
     * @param id 收集表回复表主键
     * @return 结果
     */
    public int deleteCollectionFormReplyById(Long id);
}
