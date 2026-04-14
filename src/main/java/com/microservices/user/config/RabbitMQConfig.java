package com.microservices.user.config;

import com.rabbitmq.client.BuiltinExchangeType;
import com.rabbitmq.client.Channel;
import com.rabbitmq.client.Connection;
import com.rabbitmq.client.ConnectionFactory;
import io.quarkus.runtime.StartupEvent;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.event.Observes;
import lombok.extern.slf4j.Slf4j;
import org.eclipse.microprofile.config.inject.ConfigProperty;

@Slf4j
@ApplicationScoped
public class RabbitMQConfig {

    @ConfigProperty(name = "rabbitmq-host")
    String host;

    @ConfigProperty(name = "rabbitmq-port")
    int port;

    @ConfigProperty(name = "rabbitmq-username")
    String username;

    @ConfigProperty(name = "rabbitmq-password")
    String password;

    @ConfigProperty(name = "broker.queue.email.name")
    String queueName;

    @ConfigProperty(name = "mp.messaging.outgoing.email-out.exchange.name")
    String exchangeName;

    void onStart(@Observes StartupEvent ev) {
        ConnectionFactory factory = new ConnectionFactory();
        factory.setHost(host);
        factory.setPort(port);
        factory.setUsername(username);
        factory.setPassword(password);

        try (Connection connection = factory.newConnection();
             Channel channel = connection.createChannel()) {

            // Declare exchange
            channel.exchangeDeclare(exchangeName, BuiltinExchangeType.TOPIC, true);
            log.info("Exchange '{}' declarada com sucesso", exchangeName);

            // Declare queue
            channel.queueDeclare(queueName, true, false, false, null);
            log.info("Fila '{}' declarada com sucesso", queueName);

            // Bind queue to exchange with routing key
            channel.queueBind(queueName, exchangeName, queueName);
            log.info("Fila '{}' vinculada à exchange '{}' com routing key '{}'",
                     queueName, exchangeName, queueName);

        } catch (Exception e) {
            log.error("Erro ao configurar RabbitMQ: {}", e.getMessage(), e);
        }
    }
}

