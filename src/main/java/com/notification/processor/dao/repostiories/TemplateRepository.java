package com.notification.processor.dao.repostiories;

import com.notification.processor.models.entity.Template;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.Optional;

public interface TemplateRepository extends MongoRepository<Template, String> {

    Optional<Template> findByNameIgnoreCaseAndTenantId(String name, String tenantId);

    Optional<Template> findByIdAndTenantId(String id, String tenantId);

}
