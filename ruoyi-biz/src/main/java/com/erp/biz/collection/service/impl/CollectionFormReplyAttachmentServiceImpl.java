package com.erp.biz.collection.service.impl;

import java.util.List;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;
import com.erp.biz.collection.mapper.CollectionFormReplyAttachmentMapper;
import com.erp.biz.collection.domain.CollectionFormReplyAttachment;
import com.erp.biz.collection.service.ICollectionFormReplyAttachmentService;
import com.erp.common.core.page.TableDataInfo;
import com.erp.common.core.domain.PageQuery;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;

/**
 * 收集表回复附件表Service业务层处理
 * 
 * @author erp
 * @date 2025-11-02
 */
@Service
public class CollectionFormReplyAttachmentServiceImpl extends ServiceImpl<CollectionFormReplyAttachmentMapper, CollectionFormReplyAttachment> implements ICollectionFormReplyAttachmentService
{
    /**
     * 查询收集表回复附件表
     * 
     * @param id 收集表回复附件表主键
     * @return 收集表回复附件表
     */
    @Override
    public CollectionFormReplyAttachment selectCollectionFormReplyAttachmentById(Long id)
    {
        return baseMapper.selectById(id);
    }

    /**
     * 查询收集表回复附件表列表
     * 
     * @param collectionFormReplyAttachment 收集表回复附件表
     * @param pageQuery 分页查询参数
     * @return 收集表回复附件表集合
     */
    @Override
    public TableDataInfo<CollectionFormReplyAttachment> selectCollectionFormReplyAttachmentList(CollectionFormReplyAttachment collectionFormReplyAttachment, PageQuery pageQuery)
    {
        LambdaQueryWrapper<CollectionFormReplyAttachment> lqw = Wrappers.lambdaQuery();
        lqw.eq(collectionFormReplyAttachment.getReplyId() != null, CollectionFormReplyAttachment::getReplyId, collectionFormReplyAttachment.getReplyId());
        lqw.eq(collectionFormReplyAttachment.getPropertyId() != null, CollectionFormReplyAttachment::getPropertyId, collectionFormReplyAttachment.getPropertyId());
        lqw.eq(collectionFormReplyAttachment.getFileId() != null, CollectionFormReplyAttachment::getFileId, collectionFormReplyAttachment.getFileId());
        Page<CollectionFormReplyAttachment> result = baseMapper.selectPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }
    
    /**
     * 根据回复ID查询回复附件列表
     * 
     * @param replyId 回复ID
     * @return 收集表回复附件表集合
     */
    @Override
    public List<CollectionFormReplyAttachment> selectCollectionFormReplyAttachmentByReplyId(Long replyId) {
        LambdaQueryWrapper<CollectionFormReplyAttachment> lqw = Wrappers.lambdaQuery();
        lqw.eq(CollectionFormReplyAttachment::getReplyId, replyId);
        return baseMapper.selectList(lqw);
    }
    
    /**
     * 根据收集表ID查询回复附件列表
     * 
     * @param formId 收集表ID
     * @return 收集表回复附件表集合
     */
    @Override
    public List<CollectionFormReplyAttachment> selectCollectionFormReplyAttachmentByFormId(Long formId) {
        LambdaQueryWrapper<CollectionFormReplyAttachment> lqw = Wrappers.lambdaQuery();
        lqw.eq(CollectionFormReplyAttachment::getFormId, formId);
        return baseMapper.selectList(lqw);
    }
    
    /**
     * 根据属性ID查询回复附件列表
     * 
     * @param propertyId 属性ID
     * @return 收集表回复附件表集合
     */
    @Override
    public List<CollectionFormReplyAttachment> selectCollectionFormReplyAttachmentByPropertyId(Long propertyId) {
        LambdaQueryWrapper<CollectionFormReplyAttachment> lqw = Wrappers.lambdaQuery();
        lqw.eq(CollectionFormReplyAttachment::getPropertyId, propertyId);
        return baseMapper.selectList(lqw);
    }

    /**
     * 新增收集表回复附件表
     * 
     * @param collectionFormReplyAttachment 收集表回复附件表
     * @return 结果
     */
    @Override
    public int insertCollectionFormReplyAttachment(CollectionFormReplyAttachment collectionFormReplyAttachment)
    {
        return baseMapper.insert(collectionFormReplyAttachment);
    }
    
    /**
     * 批量新增收集表回复附件表
     * 
     * @param collectionFormReplyAttachments 收集表回复附件表列表
     * @return 结果
     */
    @Override
    public int batchInsertCollectionFormReplyAttachment(List<CollectionFormReplyAttachment> collectionFormReplyAttachments) {
        return baseMapper.insertBatchSomeColumn(collectionFormReplyAttachments);
    }

    /**
     * 修改收集表回复附件表
     * 
     * @param collectionFormReplyAttachment 收集表回复附件表
     * @return 结果
     */
    @Override
    public int updateCollectionFormReplyAttachment(CollectionFormReplyAttachment collectionFormReplyAttachment)
    {
        return baseMapper.updateById(collectionFormReplyAttachment);
    }

    /**
     * 批量删除收集表回复附件表
     * 
     * @param ids 需要删除的收集表回复附件表主键集合
     * @return 结果
     */
    @Override
    public int deleteCollectionFormReplyAttachmentByIds(Long[] ids)
    {
        return baseMapper.deleteBatchIds(List.of(ids));
    }

    /**
     * 删除收集表回复附件表信息
     * 
     * @param id 收集表回复附件表主键
     * @return 结果
     */
    @Override
    public int deleteCollectionFormReplyAttachmentById(Long id)
    {
        return baseMapper.deleteById(id);
    }
}
