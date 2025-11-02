package com.erp.biz.collection.service.impl;

import java.util.List;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;
import com.erp.biz.collection.mapper.CollectionFormReplyMapper;
import com.erp.biz.collection.domain.CollectionFormReply;
import com.erp.biz.collection.service.ICollectionFormReplyService;
import com.erp.common.core.page.TableDataInfo;
import com.erp.common.core.domain.PageQuery;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;

/**
 * 收集表回复表Service业务层处理
 * 
 * @author erp
 * @date 2025-11-02
 */
@Service
public class CollectionFormReplyServiceImpl extends ServiceImpl<CollectionFormReplyMapper, CollectionFormReply> implements ICollectionFormReplyService
{
    /**
     * 查询收集表回复表
     * 
     * @param id 收集表回复表主键
     * @return 收集表回复表
     */
    @Override
    public CollectionFormReply selectCollectionFormReplyById(Long id)
    {
        return baseMapper.selectById(id);
    }

    /**
     * 查询收集表回复表列表
     * 
     * @param collectionFormReply 收集表回复表
     * @param pageQuery 分页查询参数
     * @return 收集表回复表集合
     */
    @Override
    public TableDataInfo<CollectionFormReply> selectCollectionFormReplyList(CollectionFormReply collectionFormReply, PageQuery pageQuery)
    {
        LambdaQueryWrapper<CollectionFormReply> lqw = Wrappers.lambdaQuery();
        lqw.eq(collectionFormReply.getFormId() != null, CollectionFormReply::getFormId, collectionFormReply.getFormId());
        lqw.eq(collectionFormReply.getUserId() != null, CollectionFormReply::getUserId, collectionFormReply.getUserId());
        lqw.like(collectionFormReply.getUserName() != null, CollectionFormReply::getUserName, collectionFormReply.getUserName());
        lqw.orderByDesc(CollectionFormReply::getReplyTime);
        Page<CollectionFormReply> result = baseMapper.selectPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }
    
    /**
     * 根据收集表ID查询回复列表
     * 
     * @param formId 收集表ID
     * @return 收集表回复表集合
     */
    @Override
    public List<CollectionFormReply> selectCollectionFormReplyByFormId(Long formId) {
        LambdaQueryWrapper<CollectionFormReply> lqw = Wrappers.lambdaQuery();
        lqw.eq(CollectionFormReply::getFormId, formId);
        lqw.orderByDesc(CollectionFormReply::getReplyTime);
        return baseMapper.selectList(lqw);
    }

    /**
     * 新增收集表回复表
     * 
     * @param collectionFormReply 收集表回复表
     * @return 结果
     */
    @Override
    public int insertCollectionFormReply(CollectionFormReply collectionFormReply)
    {
        return baseMapper.insert(collectionFormReply);
    }

    /**
     * 修改收集表回复表
     * 
     * @param collectionFormReply 收集表回复表
     * @return 结果
     */
    @Override
    public int updateCollectionFormReply(CollectionFormReply collectionFormReply)
    {
        return baseMapper.updateById(collectionFormReply);
    }

    /**
     * 批量删除收集表回复表
     * 
     * @param ids 需要删除的收集表回复表主键集合
     * @return 结果
     */
    @Override
    public int deleteCollectionFormReplyByIds(Long[] ids)
    {
        return baseMapper.deleteBatchIds(List.of(ids));
    }

    /**
     * 删除收集表回复表信息
     * 
     * @param id 收集表回复表主键
     * @return 结果
     */
    @Override
    public int deleteCollectionFormReplyById(Long id)
    {
        return baseMapper.deleteById(id);
    }
}
