package com.erp.biz.collection.service.impl;

import java.util.List;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;
import com.erp.biz.collection.mapper.CollectionFormMapper;
import com.erp.biz.collection.domain.CollectionForm;
import com.erp.biz.collection.service.ICollectionFormService;
import com.erp.common.core.page.TableDataInfo;
import com.erp.common.core.domain.PageQuery;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;

/**
 * 收集表主表Service业务层处理
 * 
 * @author erp
 * @date 2025-11-02
 */
@Service
public class CollectionFormServiceImpl extends ServiceImpl<CollectionFormMapper, CollectionForm> implements ICollectionFormService
{
    /**
     * 查询收集表主表
     * 
     * @param id 收集表主表主键
     * @return 收集表主表
     */
    @Override
    public CollectionForm selectCollectionFormById(Long id)
    {
        return baseMapper.selectById(id);
    }

    /**
     * 查询收集表主表列表
     * 
     * @param collectionForm 收集表主表
     * @param pageQuery 分页查询参数
     * @return 收集表主表集合
     */
    @Override
    public TableDataInfo<CollectionForm> selectCollectionFormList(CollectionForm collectionForm, PageQuery pageQuery)
    {
        LambdaQueryWrapper<CollectionForm> lqw = Wrappers.lambdaQuery();
        lqw.like(collectionForm.getName() != null, CollectionForm::getName, collectionForm.getName());
        lqw.eq(collectionForm.getStatus() != null, CollectionForm::getStatus, collectionForm.getStatus());
        lqw.orderByDesc(CollectionForm::getCreateTime);
        Page<CollectionForm> result = baseMapper.selectPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 新增收集表主表
     * 
     * @param collectionForm 收集表主表
     * @return 结果
     */
    @Override
    public int insertCollectionForm(CollectionForm collectionForm)
    {
        return baseMapper.insert(collectionForm);
    }

    /**
     * 修改收集表主表
     * 
     * @param collectionForm 收集表主表
     * @return 结果
     */
    @Override
    public int updateCollectionForm(CollectionForm collectionForm)
    {
        return baseMapper.updateById(collectionForm);
    }

    /**
     * 批量删除收集表主表
     * 
     * @param ids 需要删除的收集表主表主键集合
     * @return 结果
     */
    @Override
    public int deleteCollectionFormByIds(Long[] ids)
    {
        return baseMapper.deleteBatchIds(List.of(ids));
    }

    /**
     * 删除收集表主表信息
     * 
     * @param id 收集表主表主键
     * @return 结果
     */
    @Override
    public int deleteCollectionFormById(Long id)
    {
        return baseMapper.deleteById(id);
    }
    
    /**
     * 发布收集表
     * 
     * @param id 收集表主表主键
     * @return 结果
     */
    @Override
    public int publishCollectionForm(Long id)
    {
        CollectionForm collectionForm = baseMapper.selectById(id);
        if (collectionForm == null) {
            throw new RuntimeException("收集表不存在");
        }
        collectionForm.setStatus(1); // 设置为已发布状态
        // 生成分享链接
        String shareUrl = generateShareUrl(id);
        collectionForm.setShareUrl(shareUrl);
        return baseMapper.updateById(collectionForm);
    }
    
    /**
     * 结束收集表
     * 
     * @param id 收集表主表主键
     * @return 结果
     */
    @Override
    public int closeCollectionForm(Long id)
    {
        CollectionForm collectionForm = baseMapper.selectById(id);
        if (collectionForm == null) {
            throw new RuntimeException("收集表不存在");
        }
        collectionForm.setStatus(2); // 设置为已结束状态
        return baseMapper.updateById(collectionForm);
    }
    
    /**
     * 生成分享链接
     * 
     * @param id 收集表主表主键
     * @return 分享链接
     */
    private String generateShareUrl(Long id) {
        // 这里可以根据实际需求生成分享链接
        // 示例：return "http://localhost:8080/collection/form/" + id;
        return "http://localhost:8080/collection/form/" + id;
    }
}
