package com.notification.processor.services.impl;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.notification.processor.dao.interfaces.TemplateDao;
import com.notification.processor.exception.ValidationException;
import com.notification.processor.models.request.IngestTopicDTO;
import com.notification.processor.pubsub.pub.publisher.GenericPublisher;
import com.notification.processor.services.interfaces.IngestService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.MDC;
import org.springframework.stereotype.Service;

import static com.notification.processor.constants.ApplicationConstants.X_REQUEST_ID;
import static com.notification.processor.constants.ErrorConstants.KAFKA_EVENT_PARSER_ERROR;

@Slf4j
@Service
@RequiredArgsConstructor
public class IngestServiceImpl implements IngestService {

    private final TemplateDao templateDao;
    private final ObjectMapper mapper;
    private final GenericPublisher genericPublisher;

    @Override
    public void processPacket(final String packet) {
        try {
            IngestTopicDTO ingestTopicDTO = parseDTO(packet, IngestTopicDTO.class);
            MDC.put(X_REQUEST_ID, ingestTopicDTO.getRequestId());
        } catch (Exception e) {
            // publish to audit
//            genericPublisher.sendDataToAudit();
        } finally {
            MDC.clear();
        }
    }

    public <T> T parseDTO(final String packet, Class<T> clazz) {
        try {
            return mapper.readValue(packet, clazz);
        } catch (JsonProcessingException e) {
            throw new ValidationException(KAFKA_EVENT_PARSER_ERROR);
        }
    }

}
