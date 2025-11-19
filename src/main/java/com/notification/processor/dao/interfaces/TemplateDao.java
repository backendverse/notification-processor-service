package com.notification.processor.dao.interfaces;

import com.notification.processor.models.entity.Template;
import org.springframework.data.domain.Example;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;

import java.util.Optional;

public interface TemplateDao {

    Optional<Template> findByTenantIdAndName(String tenantId, String templateName);

    Optional<Template> findByTenantIdAndId(String tenantId, String id);

    Page<Template> filterTemplate(Example<Template> templateExample, PageRequest pageRequest);
}
