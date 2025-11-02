package com.erp.biz.collection.service.impl;

import java.util.List;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;
import com.erp.biz.collection.mapper.CollectionFormReplyContentMapper;
import com.erp.biz.collection.domain.CollectionFormReplyContent;
import com.erp.biz.collection.service.ICollectionFormReplyContentService;
import com.erp.common.core.page.TableDataInfo;
import com.erp.common.core.domain.PageQuery;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;

/**
 * 收集表回复内容表Service业务层处理
 * 
 * @author erp
 * @date 2025-11-02
 */
@Service
public class CollectionFormReplyContentServiceImpl extends ServiceImpl<CollectionFormReplyContentMapper, CollectionFormReplyContent> implements ICollectionFormReplyContentService
{
    /**
     * 查询收集表回复内容表
     * 
     * @param id 收集表回复内容表主键
     * @return 收集表回复内容表
     */
    @Override
    public CollectionFormReplyContent selectCollectionFormReplyContentById(Long id)
    {
        return baseMapper.selectById(id);
    }

    /**
     * 查询收集表回复内容表列表
     * 
     * @param collectionFormReplyContent 收集表回复内容表
     * @param pageQuery 分页查询参数
     * @return 收集表回复内容表集合
     */
    @Override
    public TableDataInfo<CollectionFormReplyContent> selectCollectionFormReplyContentList(CollectionFormReplyContent collectionFormReplyContent, PageQuery pageQuery)
    {
        LambdaQueryWrapper<CollectionFormReplyContent> lqw = Wrappers.lambdaQuery();
        lqw.eq(collectionFormReplyContent.getReplyId() != null, CollectionFormReplyContent::getReplyId, collectionFormReplyContent.getReplyId());
        lqw.eq(collectionFormReplyContent.getPropertyId() != null, CollectionFormReplyContent::getPropertyId, collectionFormReplyContent.getPropertyId());
        lqw.like(collectionFormReplyContent.getContent() != null, CollectionFormReplyContent::getContent, collectionFormReplyContent.getContent());
        Page<CollectionFormReplyContent> result = baseMapper.selectPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }
    
    /**
     * 根据回复ID查询回复内容列表
     * 
     * @param replyId 回复ID
     * @return 收集表回复内容表集合
     */
    @Override
    public List<CollectionFormReplyContent> selectCollectionFormReplyContentByReplyId(Long replyId) {
        LambdaQueryWrapper<CollectionFormReplyContent> lqw = Wrappers.lambdaQuery();
        lqw.eq(CollectionFormReplyContent::getReplyId, replyId);
        return baseMapper.selectList(lqw);
    }
    
    /**
     * 根据收集表ID查询回复内容列表
     * 
     * @param formId 收集表ID
     * @return 收集表回复内容表集合
     */
    @Override
    public List<CollectionFormReplyContent> selectCollectionFormReplyContentByFormId(Long formId) {
        LambdaQueryWrapper<CollectionFormReplyContent> lqw = Wrappers.lambdaQuery();
        lqw.eq(CollectionFormReplyContent::getFormId, formId);
        return baseMapper.selectList(lqw);
    }

    /**
     * 新增收集表回复内容表
     * 
     * @param collectionFormReplyContent 收集表回复内容表
     * @return 结果
     */
    @Override
    public int insertCollectionFormReplyContent(CollectionFormReplyContent collectionFormReplyContent)
    {
        return baseMapper.insert(collectionFormReplyContent);
    }
    
    /**
     * 批量新增收集表回复内容表
     * 
     * @param collectionFormReplyContents 收集表回复内容表列表
     * @return 结果
     */
    @Override
    public int batchInsertCollectionFormReplyContent(List<CollectionFormReplyContent> collectionFormReplyContents) {
        return baseMapper.insertBatchSomeColumn(collectionFormReplyContents);
    }

    /**
     * 修改收集表回复内容表
     * 
     * @param collectionFormReplyContent 收集表回复内容表
     * @return 结果
     */
    @Override
    public int updateCollectionFormReplyContent(CollectionFormReplyContent collectionFormReplyContent)
    {
        return baseMapper.updateById(collectionFormReplyContent);
    }

    /**
     * 批量删除收集表回复内容表
     * 
     * @param ids 需要删除的收集表回复内容表主键集合
     * @return 结果
     */
    @Override
    public int deleteCollectionFormReplyContentByIds(Long[] ids)
    {
        return baseMapper.deleteBatchIds(List.of(ids));
    }

    /**
     * 删除收集表回复内容表信息
     * 
     * @param id 收集表回复内容表主键
     * @return 结果
     */
    @Override
    public int deleteCollectionFormReplyContentById(Long id)
    {
        return baseMapper.deleteById(id);
    }
}
