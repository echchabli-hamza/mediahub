package com.mediahub.subscription.client;

import com.mediahub.subscription.dto.UserInfoResponse;
import com.mediahub.subscription.exception.DownstreamServiceUnavailableException;
import org.springframework.cloud.openfeign.FallbackFactory;
import org.springframework.stereotype.Component;

import java.util.Map;

@Component
public class UserServiceClientFallbackFactory implements FallbackFactory<UserServiceClient> {

    @Override
    public UserServiceClient create(Throwable cause) {
        return new UserServiceClient() {
            @Override
            public Map<String, Boolean> userExists(Long userId) {
                throw new DownstreamServiceUnavailableException("USER-SERVICE unavailable", cause);
            }

            @Override
            public UserInfoResponse getUserInfo(Long userId) {
                throw new DownstreamServiceUnavailableException("USER-SERVICE unavailable", cause);
            }
        };
    }
}
