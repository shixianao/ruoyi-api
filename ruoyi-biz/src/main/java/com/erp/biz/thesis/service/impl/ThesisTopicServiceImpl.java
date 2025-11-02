package com.erp.biz.thesis.service.impl;

import com.erp.biz.thesis.domain.ThesisTopic;
import com.erp.biz.thesis.mapper.ThesisTopicMapper;
import com.erp.biz.thesis.service.IThesisTopicService;
import com.erp.common.core.service.impl.DiBaseServiceImpl;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Collection;

/**
 * 论文题目Service业务层处理
 *
 * @author erp
 * @date 2023-10-05
 */
@Service
public class ThesisTopicServiceImpl extends DiBaseServiceImpl<ThesisTopicMapper, ThesisTopic> implements IThesisTopicService {

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid) {
        if(isValid){
            //TODO 做一些业务上的校验,判断是否需要校验
        }
        return removeByIds(ids);
    }
}