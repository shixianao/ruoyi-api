package com.erp.biz.collection.service;

import com.erp.biz.collection.domain.CollectionFormReplyContent;
import com.erp.common.core.domain.PageQuery;
import com.erp.common.core.page.TableDataInfo;

import java.util.List;

/**
 * 收集表回复内容表Service接口
 * 
 * @author erp
 * @date 2025-11-02
 */
public interface ICollectionFormReplyContentService
{
    /**
     * 查询收集表回复内容表
     * 
     * @param id 收集表回复内容表主键
     * @return 收集表回复内容表
     */
    public CollectionFormReplyContent selectCollectionFormReplyContentById(Long id);

    /**
     * 查询收集表回复内容表列表
     * 
     * @param collectionFormReplyContent 收集表回复内容表
     * @param pageQuery 分页查询参数
     * @return 收集表回复内容表集合
     */
    public TableDataInfo<CollectionFormReplyContent> selectCollectionFormReplyContentList(CollectionFormReplyContent collectionFormReplyContent, PageQuery pageQuery);
    
    /**
     * 根据回复ID查询回复内容列表
     * 
     * @param replyId 回复ID
     * @return 收集表回复内容表集合
     */
    public List<CollectionFormReplyContent> selectCollectionFormReplyContentByReplyId(Long replyId);
    
    /**
     * 根据收集表ID查询回复内容列表
     * 
     * @param formId 收集表ID
     * @return 收集表回复内容表集合
     */
    public List<CollectionFormReplyContent> selectCollectionFormReplyContentByFormId(Long formId);

    /**
     * 新增收集表回复内容表
     * 
     * @param collectionFormReplyContent 收集表回复内容表
     * @return 结果
     */
    public int insertCollectionFormReplyContent(CollectionFormReplyContent collectionFormReplyContent);
    
    /**
     * 批量新增收集表回复内容表
     * 
     * @param collectionFormReplyContents 收集表回复内容表列表
     * @return 结果
     */
    public int batchInsertCollectionFormReplyContent(List<CollectionFormReplyContent> collectionFormReplyContents);

    /**
     * 修改收集表回复内容表
     * 
     * @param collectionFormReplyContent 收集表回复内容表
     * @return 结果
     */
    public int updateCollectionFormReplyContent(CollectionFormReplyContent collectionFormReplyContent);

    /**
     * 批量删除收集表回复内容表
     * 
     * @param ids 需要删除的收集表回复内容表主键集合
     * @return 结果
     */
    public int deleteCollectionFormReplyContentByIds(Long[] ids);

    /**
     * 删除收集表回复内容表信息
     * 
     * @param id 收集表回复内容表主键
     * @return 结果
     */
    public int deleteCollectionFormReplyContentById(Long id);
}
