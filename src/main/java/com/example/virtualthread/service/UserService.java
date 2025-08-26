package com.example.virtualthread.service;

import com.example.virtualthread.repository.OrderRepository;
import com.example.virtualthread.repository.UserRepository;
import java.util.concurrent.StructuredTaskScope;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.stereotype.Service;


@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class UserService {

    UserRepository userRepository;

    OrderRepository orderRepository;

    public String getUserDetail(final Long userId) throws Exception {
        try (var scope = new StructuredTaskScope.ShutdownOnFailure()) {
            final StructuredTaskScope.Subtask<String> userFuture =
                    scope.fork(() -> userRepository.findUserById(userId));
            final StructuredTaskScope.Subtask<Integer> ordersFuture =
                    scope.fork(() -> orderRepository.countOrdersForUser(userId));
            scope.join();
            scope.throwIfFailed();
            return userFuture.get() + " has " + ordersFuture.get() + " orders.";
        }
    }

}
