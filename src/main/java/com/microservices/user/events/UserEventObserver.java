package com.microservices.user.events;

import com.microservices.user.models.User;
import com.microservices.user.produces.UserProducer;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.event.Observes;
import jakarta.enterprise.event.TransactionPhase;
import jakarta.inject.Inject;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@ApplicationScoped
public class UserEventObserver {

    @Inject
    UserProducer userProducer;

    /**
     * Observa eventos de criação de usuário e envia email APÓS o commit da transação
     */
    public void onUserCreated(@Observes(during = TransactionPhase.AFTER_SUCCESS) User user) {
        log.info("Transação commitada com sucesso. Enviando email para o usuário: {}", user.getEmail());
        userProducer.publishMessageEmail(user);
    }
}

