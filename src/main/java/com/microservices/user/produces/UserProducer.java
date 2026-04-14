package com.microservices.user.produces;

import com.microservices.user.dtos.EmailDto;
import com.microservices.user.models.User;
import io.smallrye.reactive.messaging.rabbitmq.OutgoingRabbitMQMetadata;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import lombok.extern.slf4j.Slf4j;
import org.eclipse.microprofile.config.inject.ConfigProperty;
import org.eclipse.microprofile.reactive.messaging.Channel;
import org.eclipse.microprofile.reactive.messaging.Emitter;
import org.eclipse.microprofile.reactive.messaging.Message;

@Slf4j
@ApplicationScoped
public class UserProducer {

    @Inject
    @Channel("email-out")
    Emitter<EmailDto> emailEmitter;

    @ConfigProperty(name = "broker.queue.email.name")
    String routingKey;

    public void publishMessageEmail(User user) {
        var emailDto = new EmailDto();
        emailDto.setUserId(user.getId());
        emailDto.setEmailTo(user.getEmail());
        emailDto.setSubject("Cadastro realizado com sucesso!");
        emailDto.setText(user.getName() + ", seja bem-vindo!\n " +
                "Seu cadastro foi realizado com sucesso!");

        OutgoingRabbitMQMetadata metadata = new OutgoingRabbitMQMetadata.Builder()
                .withRoutingKey(routingKey)
                .build();

        emailEmitter.send(Message.of(emailDto).addMetadata(metadata));
        log.info("Mensagem enviada para a fila SENT_USER_EMAIL_QUEUE: userId={}, emailTo={}",
                 user.getId(), user.getEmail());
    }
}
