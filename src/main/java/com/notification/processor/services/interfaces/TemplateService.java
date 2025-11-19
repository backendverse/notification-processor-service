package com.notification.processor.services.interfaces;


import com.notification.processor.models.request.TemplateFilterRequest;
import com.notification.processor.models.response.FilterTemplateResponse;

public interface TemplateService {

    FilterTemplateResponse filterTemplate(TemplateFilterRequest request);

}
