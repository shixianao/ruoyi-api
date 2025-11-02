package com.erp.biz.collection.controller;

import java.util.List;
import java.io.IOException;
import javax.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.erp.common.log.annotation.Log;
import com.erp.common.log.enums.BusinessType;
import com.erp.common.security.annotation.RequiresPermissions;
import com.erp.biz.collection.domain.CollectionFormReplyContent;
import com.erp.biz.collection.service.ICollectionFormReplyContentService;
import com.erp.common.core.web.controller.BaseController;
import com.erp.common.core.web.domain.AjaxResult;
import com.erp.common.core.utils.poi.ExcelUtil;
import com.erp.common.core.web.page.TableDataInfo;
import com.erp.common.core.domain.PageQuery;

/**
 * 收集表回复内容表Controller
 * 
 * @author erp
 * @date 2025-11-02
 */
@RestController
@RequestMapping("/collection/reply/content")
public class CollectionFormReplyContentController extends BaseController
{
    @Autowired
    private ICollectionFormReplyContentService collectionFormReplyContentService;

    /**
     * 查询收集表回复内容表列表
     */
    @RequiresPermissions("collection:reply:content:list")
    @GetMapping("/list")
    public TableDataInfo<CollectionFormReplyContent> list(CollectionFormReplyContent collectionFormReplyContent, PageQuery pageQuery)
    {
        return collectionFormReplyContentService.selectCollectionFormReplyContentList(collectionFormReplyContent, pageQuery);
    }

    /**
     * 导出收集表回复内容表列表
     */
    @RequiresPermissions("collection:reply:content:export")
    @Log(title = "收集表回复内容表", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, CollectionFormReplyContent collectionFormReplyContent)
    {
        List<CollectionFormReplyContent> list = collectionFormReplyContentService.selectCollectionFormReplyContentList(collectionFormReplyContent);
        ExcelUtil.exportExcel(list, "收集表回复内容表数据", CollectionFormReplyContent.class, response);
    }

    /**
     * 获取收集表回复内容表详细信息
     */
    @RequiresPermissions("collection:reply:content:query")
    @GetMapping("/{id}")
    public AjaxResult<CollectionFormReplyContent> getInfo(@PathVariable("id") Long id)
    {
        return success(collectionFormReplyContentService.selectCollectionFormReplyContentById(id));
    }

    /**
     * 新增收集表回复内容表
     */
    @Log(title = "收集表回复内容表", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult<Void> add(@RequestBody CollectionFormReplyContent collectionFormReplyContent)
    {
        return toAjax(collectionFormReplyContentService.insertCollectionFormReplyContent(collectionFormReplyContent));
    }

    /**
     * 修改收集表回复内容表
     */
    @RequiresPermissions("collection:reply:content:edit")
    @Log(title = "收集表回复内容表", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult<Void> edit(@RequestBody CollectionFormReplyContent collectionFormReplyContent)
    {
        return toAjax(collectionFormReplyContentService.updateCollectionFormReplyContent(collectionFormReplyContent));
    }

    /**
     * 删除收集表回复内容表
     */
    @RequiresPermissions("collection:reply:content:remove")
    @Log(title = "收集表回复内容表", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult<Void> remove(@PathVariable Long[] ids)
    {
        return toAjax(collectionFormReplyContentService.deleteCollectionFormReplyContentByIds(ids));
    }
    
    /**
     * 根据回复ID查询回复内容列表
     */
    @GetMapping("/reply/{replyId}")
    public AjaxResult<List<CollectionFormReplyContent>> getByReplyId(@PathVariable Long replyId)
    {
        List<CollectionFormReplyContent> list = collectionFormReplyContentService.selectCollectionFormReplyContentByReplyId(replyId);
        return success(list);
    }
    
    /**
     * 根据收集表ID查询回复内容列表
     */
    @GetMapping("/form/{formId}")
    public AjaxResult<List<CollectionFormReplyContent>> getByFormId(@PathVariable Long formId)
    {
        List<CollectionFormReplyContent> list = collectionFormReplyContentService.selectCollectionFormReplyContentByFormId(formId);
        return success(list);
    }
}
