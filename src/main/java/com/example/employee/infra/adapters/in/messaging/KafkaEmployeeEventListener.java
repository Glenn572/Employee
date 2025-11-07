package com.example.employee.infra.adapters.in.messaging;

import com.example.employee.domain.model.Employee;
import com.example.employee.domain.ports.out.EmployeeRepository;
import com.example.employee.domain.service.EmployeeService;
import com.example.employee.infra.adapters.out.EmployeeRepositoryImpl;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class KafkaEmployeeEventListener {

    private EmployeeService employeeService;

    public KafkaEmployeeEventListener(EmployeeService employeeService){
        this.employeeService=employeeService;
    }

    private static final Logger logger = LoggerFactory.getLogger(KafkaEmployeeEventListener.class);

//     @KafkaListener(topics = "${spring.kafka.topic.order-events}",groupId = "${spring.kafka.consumer.group-id}")
    public void listenEmployeeCreation(Employee employee){
         try{
             if (employee == null) {
                 logger.error("Received a message that could not be deserialized into an Employee object. Skipping.");
                 return;
             }
             logger.info("Successfully listened the messages from kafka" + employee);
             employeeService.saveEmployee(employee);
         }catch(Exception ex){
             logger.error("Failed to process employee message: {}", employee, ex);
             // Re-throw the exception so Kafka's error handler can manage retries
             throw new RuntimeException("Failed to process employee from Kafka", ex);
         }

     }

}
