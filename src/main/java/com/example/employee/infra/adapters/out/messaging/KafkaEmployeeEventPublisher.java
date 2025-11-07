package com.example.employee.infra.adapters.out.messaging;

import com.example.employee.domain.model.Employee;
import com.example.employee.domain.ports.out.EmployeeEventPublisher;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.support.SendResult;
import org.springframework.stereotype.Component;

import java.util.concurrent.CompletableFuture;


@Component
public class KafkaEmployeeEventPublisher implements EmployeeEventPublisher {

    private static final Logger logger = LoggerFactory.getLogger(KafkaEmployeeEventPublisher.class);

    private KafkaTemplate<String,Object> kafkaTemplate;

    public KafkaEmployeeEventPublisher(KafkaTemplate<String,Object> kafkaTemplate){
        this.kafkaTemplate = kafkaTemplate;
    }

    @Value("${spring.kafka.topic.order-events}")
    private String kafkaTopic;


    @Override
    public void publishEmployeeCreated(Employee employee) {

        logger.info("Publishing employee created event: {}", employee.getName());
        publishEvent(employee.getName().toString(),employee);

    }

    private void publishEvent(String id, Employee employee) {
        CompletableFuture<SendResult<String, Object>> send = kafkaTemplate.send(kafkaTopic, id, employee);
        send.whenComplete((result,ex)->{
if(ex == null){
            logger.info("Employee event published successfully: {} to partition {} with offset {}",
            employee.getName(),
            result.getRecordMetadata().partition(),
            result.getRecordMetadata().offset());
}else{
    logger.error("Failed to publish employee event: {}", employee.getName(), ex);
    throw new EmployeeEventPublishException("Failed to publish employee event",ex);
}
        });

    }

    public static class EmployeeEventPublishException extends RuntimeException{
        public EmployeeEventPublishException(String message,Throwable cause){
            super(message,cause);
        }
    }
}
