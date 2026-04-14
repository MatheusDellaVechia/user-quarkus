package com.microservices.user.services;

import com.microservices.user.models.User;
import com.microservices.user.repository.UserRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.event.Event;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
public class UserService {

    @Inject
    UserRepository userRepository;

    @Inject
    Event<User> userEvent;

    @Transactional
    public User save(User user) {
        userRepository.persist(user);

        userEvent.fire(user);

        return user;
    }
}
