package com.notification.processor.dao.impl;

import com.notification.processor.dao.interfaces.CacheService;
import com.notification.processor.dao.interfaces.TemplateDao;
import com.notification.processor.dao.repostiories.TemplateRepository;
import com.notification.processor.models.entity.Template;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Example;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.util.Optional;


@Service
@Slf4j
@RequiredArgsConstructor
class TemplateDaoImpl implements TemplateDao {

    private final TemplateRepository templateRepository;
    private final CacheService cacheService;

    @Override
    public Optional<Template> findByTenantIdAndName(final String tenantId, final String templateName) {
        return cacheService.getByName(tenantId, templateName, Template.class)
                .or(() -> templateRepository.findByNameIgnoreCaseAndTenantId(templateName, tenantId)
                        .map(template -> {
                            cacheService.putByName(tenantId, templateName, template);
                            return template;
                        }));
    }

    @Override
    public Optional<Template> findByTenantIdAndId(final String tenantId, final String id) {
        return cacheService.getById(tenantId, id, Template.class).or(() -> {
            return templateRepository.findByIdAndTenantId(id, tenantId).map(template -> {
                cacheService.putById(tenantId, id, template);
                return template;
            });
        });
    }

    @Override
    public Page<Template> filterTemplate(final Example<Template> example,
                                         final PageRequest pageRequest) {
        return templateRepository.findAll(example, pageRequest);
    }
}
