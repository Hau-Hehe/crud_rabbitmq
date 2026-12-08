package com.example.crud_rabbitmq.messaging;

import com.example.crud_rabbitmq.dtos.StudentEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class StudentProducer {

    private final RabbitTemplate rabbitTemplate;

    @Value("${rabbitmq.exchange.name}")
    private String exchangeName;

    @Value("${rabbitmq.routing.key}")
    private String routingKey;

    public void sendStudentEvent(StudentEvent event) {
        log.info("Đẩy message vào RabbitMQ: {}", event);
        rabbitTemplate.convertAndSend(exchangeName, routingKey, event);
    }
}
