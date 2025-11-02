package com.erp.biz.collection.service;

import com.erp.biz.collection.domain.CollectionFormReplyAttachment;
import com.erp.common.core.domain.PageQuery;
import com.erp.common.core.page.TableDataInfo;

import java.util.List;

/**
 * 收集表回复附件表Service接口
 * 
 * @author erp
 * @date 2025-11-02
 */
public interface ICollectionFormReplyAttachmentService
{
    /**
     * 查询收集表回复附件表
     * 
     * @param id 收集表回复附件表主键
     * @return 收集表回复附件表
     */
    public CollectionFormReplyAttachment selectCollectionFormReplyAttachmentById(Long id);

    /**
     * 查询收集表回复附件表列表
     * 
     * @param collectionFormReplyAttachment 收集表回复附件表
     * @param pageQuery 分页查询参数
     * @return 收集表回复附件表集合
     */
    public TableDataInfo<CollectionFormReplyAttachment> selectCollectionFormReplyAttachmentList(CollectionFormReplyAttachment collectionFormReplyAttachment, PageQuery pageQuery);
    
    /**
     * 根据回复ID查询回复附件列表
     * 
     * @param replyId 回复ID
     * @return 收集表回复附件表集合
     */
    public List<CollectionFormReplyAttachment> selectCollectionFormReplyAttachmentByReplyId(Long replyId);
    
    /**
     * 根据收集表ID查询回复附件列表
     * 
     * @param formId 收集表ID
     * @return 收集表回复附件表集合
     */
    public List<CollectionFormReplyAttachment> selectCollectionFormReplyAttachmentByFormId(Long formId);
    
    /**
     * 根据属性ID查询回复附件列表
     * 
     * @param propertyId 属性ID
     * @return 收集表回复附件表集合
     */
    public List<CollectionFormReplyAttachment> selectCollectionFormReplyAttachmentByPropertyId(Long propertyId);

    /**
     * 新增收集表回复附件表
     * 
     * @param collectionFormReplyAttachment 收集表回复附件表
     * @return 结果
     */
    public int insertCollectionFormReplyAttachment(CollectionFormReplyAttachment collectionFormReplyAttachment);
    
    /**
     * 批量新增收集表回复附件表
     * 
     * @param collectionFormReplyAttachments 收集表回复附件表列表
     * @return 结果
     */
    public int batchInsertCollectionFormReplyAttachment(List<CollectionFormReplyAttachment> collectionFormReplyAttachments);

    /**
     * 修改收集表回复附件表
     * 
     * @param collectionFormReplyAttachment 收集表回复附件表
     * @return 结果
     */
    public int updateCollectionFormReplyAttachment(CollectionFormReplyAttachment collectionFormReplyAttachment);

    /**
     * 批量删除收集表回复附件表
     * 
     * @param ids 需要删除的收集表回复附件表主键集合
     * @return 结果
     */
    public int deleteCollectionFormReplyAttachmentByIds(Long[] ids);

    /**
     * 删除收集表回复附件表信息
     * 
     * @param id 收集表回复附件表主键
     * @return 结果
     */
    public int deleteCollectionFormReplyAttachmentById(Long id);
}
