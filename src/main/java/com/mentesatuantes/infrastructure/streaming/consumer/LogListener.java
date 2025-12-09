package com.mentesatuantes.infrastructure.streaming.consumer;

import com.mentesatuantes.application.command.LogCommand;
import com.mentesatuantes.application.usecase.CreateLogUseCase;
import com.mentesatuantes.infrastructure.streaming.message.LogMessage;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.support.Acknowledgment;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.stereotype.Component;

/**
 * Kafka listener for consuming log messages and creating log entries.
 *
 * @author Juliano Cezar Carnieletto
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class LogListener {

    private final CreateLogUseCase createLogUseCase;

    @KafkaListener(
            topics = "${spring.kafka.topics.log-creation}",
            groupId = "${spring.kafka.consumer.group-id}"
    )
    public void reportRequestConsumer(ConsumerRecord<String, String> message, Acknowledgment ack) {
        try {
            log.debug("teste");
//            createLogUseCase.execute(LogCommand.builder()
//                    .action(logMessage.getAction())
//                    .transactionId(logMessage.getTransactionId())
//                    .domainId(logMessage.getDomainId())
//                    .userId(logMessage.getUserId())
//                    .serviceOwner(logMessage.getServiceOwnerId())
//                    .domainType(logMessage.getDomainType())
//                    .description(logMessage.getDescription())
//                    .exception(logMessage.getException())
//                    .errorCode(logMessage.getErrorCode())
//                    .errorMessage(logMessage.getErrorMessage())
//                    .errorDetails(logMessage.getErrorDetails())
//                    .build());

            ack.acknowledge();

        } catch (Exception e) {
            ack.acknowledge();

        }
    }
}