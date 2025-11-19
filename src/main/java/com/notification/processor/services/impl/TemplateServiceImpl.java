package com.notification.processor.services.impl;

import com.notification.processor.dao.interfaces.TemplateDao;
import com.notification.processor.exception.ValidationException;
import com.notification.processor.models.entity.Template;
import com.notification.processor.models.request.TemplateFilterRequest;
import com.notification.processor.models.response.FilterTemplateResponse;
import com.notification.processor.models.response.TemplateResponseDTO;
import com.notification.processor.services.interfaces.TemplateService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.util.List;

import static com.notification.processor.constants.ErrorConstants.TEMPLATE_NOT_EXISTS_WITH_ID_ERROR;
import static com.notification.processor.utils.CommonUtils.getCurrentTenantId;

@Service
@Slf4j
@RequiredArgsConstructor
class TemplateServiceImpl implements TemplateService {

    private final TemplateDao templateDao;

    @Override
    public FilterTemplateResponse filterTemplate(TemplateFilterRequest request) {
//        NotificationContextHolder.ignoreTenantIdInjection();
        Page<Template> templates = templateDao.filterTemplate(request.buildSearch(), request.buildPageRequest());
        List<TemplateResponseDTO> data = templates.stream().map(TemplateResponseDTO::new).toList();
        return new FilterTemplateResponse(data, templates.hasNext(), templates.getTotalElements());
    }

    private Template getTemplateForCurrentTenant(final String id) {
       return templateDao.findByTenantIdAndId(getCurrentTenantId(), id)
                .orElseThrow(() -> new ValidationException(TEMPLATE_NOT_EXISTS_WITH_ID_ERROR,
                        HttpStatus.BAD_REQUEST.value()));
    }
}
