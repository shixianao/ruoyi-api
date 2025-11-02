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
import com.erp.biz.collection.domain.CollectionFormReply;
import com.erp.biz.collection.service.ICollectionFormReplyService;
import com.erp.common.core.web.controller.BaseController;
import com.erp.common.core.web.domain.AjaxResult;
import com.erp.common.core.utils.poi.ExcelUtil;
import com.erp.common.core.web.page.TableDataInfo;
import com.erp.common.core.domain.PageQuery;

/**
 * 收集表回复表Controller
 * 
 * @author erp
 * @date 2025-11-02
 */
@RestController
@RequestMapping("/collection/reply")
public class CollectionFormReplyController extends BaseController
{
    @Autowired
    private ICollectionFormReplyService collectionFormReplyService;

    /**
     * 查询收集表回复表列表
     */
    @RequiresPermissions("collection:reply:list")
    @GetMapping("/list")
    public TableDataInfo<CollectionFormReply> list(CollectionFormReply collectionFormReply, PageQuery pageQuery)
    {
        return collectionFormReplyService.selectCollectionFormReplyList(collectionFormReply, pageQuery);
    }

    /**
     * 导出收集表回复表列表
     */
    @RequiresPermissions("collection:reply:export")
    @Log(title = "收集表回复表", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, CollectionFormReply collectionFormReply)
    {
        List<CollectionFormReply> list = collectionFormReplyService.selectCollectionFormReplyList(collectionFormReply);
        ExcelUtil.exportExcel(list, "收集表回复表数据", CollectionFormReply.class, response);
    }

    /**
     * 获取收集表回复表详细信息
     */
    @RequiresPermissions("collection:reply:query")
    @GetMapping("/{id}")
    public AjaxResult<CollectionFormReply> getInfo(@PathVariable("id") Long id)
    {
        return success(collectionFormReplyService.selectCollectionFormReplyById(id));
    }

    /**
     * 新增收集表回复表
     */
    @Log(title = "收集表回复表", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult<Void> add(@RequestBody CollectionFormReply collectionFormReply)
    {
        return toAjax(collectionFormReplyService.insertCollectionFormReply(collectionFormReply));
    }

    /**
     * 修改收集表回复表
     */
    @RequiresPermissions("collection:reply:edit")
    @Log(title = "收集表回复表", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult<Void> edit(@RequestBody CollectionFormReply collectionFormReply)
    {
        return toAjax(collectionFormReplyService.updateCollectionFormReply(collectionFormReply));
    }

    /**
     * 删除收集表回复表
     */
    @RequiresPermissions("collection:reply:remove")
    @Log(title = "收集表回复表", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult<Void> remove(@PathVariable Long[] ids)
    {
        return toAjax(collectionFormReplyService.deleteCollectionFormReplyByIds(ids));
    }
    
    /**
     * 根据收集表ID查询回复列表
     */
    @GetMapping("/form/{formId}")
    public AjaxResult<List<CollectionFormReply>> getByFormId(@PathVariable Long formId)
    {
        List<CollectionFormReply> list = collectionFormReplyService.selectCollectionFormReplyByFormId(formId);
        return success(list);
    }
}
