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
import com.erp.biz.collection.domain.CollectionFormReplyAttachment;
import com.erp.biz.collection.service.ICollectionFormReplyAttachmentService;
import com.erp.common.core.web.controller.BaseController;
import com.erp.common.core.web.domain.AjaxResult;
import com.erp.common.core.utils.poi.ExcelUtil;
import com.erp.common.core.web.page.TableDataInfo;
import com.erp.common.core.domain.PageQuery;

/**
 * 收集表回复附件表Controller
 * 
 * @author erp
 * @date 2025-11-02
 */
@RestController
@RequestMapping("/collection/reply/attachment")
public class CollectionFormReplyAttachmentController extends BaseController
{
    @Autowired
    private ICollectionFormReplyAttachmentService collectionFormReplyAttachmentService;

    /**
     * 查询收集表回复附件表列表
     */
    @RequiresPermissions("collection:reply:attachment:list")
    @GetMapping("/list")
    public TableDataInfo<CollectionFormReplyAttachment> list(CollectionFormReplyAttachment collectionFormReplyAttachment, PageQuery pageQuery)
    {
        return collectionFormReplyAttachmentService.selectCollectionFormReplyAttachmentList(collectionFormReplyAttachment, pageQuery);
    }

    /**
     * 导出收集表回复附件表列表
     */
    @RequiresPermissions("collection:reply:attachment:export")
    @Log(title = "收集表回复附件表", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, CollectionFormReplyAttachment collectionFormReplyAttachment)
    {
        List<CollectionFormReplyAttachment> list = collectionFormReplyAttachmentService.selectCollectionFormReplyAttachmentList(collectionFormReplyAttachment);
        ExcelUtil.exportExcel(list, "收集表回复附件表数据", CollectionFormReplyAttachment.class, response);
    }

    /**
     * 获取收集表回复附件表详细信息
     */
    @RequiresPermissions("collection:reply:attachment:query")
    @GetMapping("/{id}")
    public AjaxResult<CollectionFormReplyAttachment> getInfo(@PathVariable("id") Long id)
    {
        return success(collectionFormReplyAttachmentService.selectCollectionFormReplyAttachmentById(id));
    }

    /**
     * 新增收集表回复附件表
     */
    @Log(title = "收集表回复附件表", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult<Void> add(@RequestBody CollectionFormReplyAttachment collectionFormReplyAttachment)
    {
        return toAjax(collectionFormReplyAttachmentService.insertCollectionFormReplyAttachment(collectionFormReplyAttachment));
    }

    /**
     * 修改收集表回复附件表
     */
    @RequiresPermissions("collection:reply:attachment:edit")
    @Log(title = "收集表回复附件表", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult<Void> edit(@RequestBody CollectionFormReplyAttachment collectionFormReplyAttachment)
    {
        return toAjax(collectionFormReplyAttachmentService.updateCollectionFormReplyAttachment(collectionFormReplyAttachment));
    }

    /**
     * 删除收集表回复附件表
     */
    @RequiresPermissions("collection:reply:attachment:remove")
    @Log(title = "收集表回复附件表", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult<Void> remove(@PathVariable Long[] ids)
    {
        return toAjax(collectionFormReplyAttachmentService.deleteCollectionFormReplyAttachmentByIds(ids));
    }
    
    /**
     * 根据回复ID查询回复附件列表
     */
    @GetMapping("/reply/{replyId}")
    public AjaxResult<List<CollectionFormReplyAttachment>> getByReplyId(@PathVariable Long replyId)
    {
        List<CollectionFormReplyAttachment> list = collectionFormReplyAttachmentService.selectCollectionFormReplyAttachmentByReplyId(replyId);
        return success(list);
    }
    
    /**
     * 根据收集表ID查询回复附件列表
     */
    @GetMapping("/form/{formId}")
    public AjaxResult<List<CollectionFormReplyAttachment>> getByFormId(@PathVariable Long formId)
    {
        List<CollectionFormReplyAttachment> list = collectionFormReplyAttachmentService.selectCollectionFormReplyAttachmentByFormId(formId);
        return success(list);
    }
    
    /**
     * 根据属性ID查询回复附件列表
     */
    @GetMapping("/property/{propertyId}")
    public AjaxResult<List<CollectionFormReplyAttachment>> getByPropertyId(@PathVariable Long propertyId)
    {
        List<CollectionFormReplyAttachment> list = collectionFormReplyAttachmentService.selectCollectionFormReplyAttachmentByPropertyId(propertyId);
        return success(list);
    }
}
