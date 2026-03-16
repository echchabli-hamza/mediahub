package com.mediahub.subscription.client;

import com.mediahub.subscription.exception.DownstreamServiceUnavailableException;
import org.springframework.cloud.openfeign.FallbackFactory;
import org.springframework.stereotype.Component;

import java.util.Map;

@Component
public class MediaServiceClientFallbackFactory implements FallbackFactory<MediaServiceClient> {

    @Override
    public MediaServiceClient create(Throwable cause) {
        return mediaId -> {
            throw new DownstreamServiceUnavailableException("MEDIA-SERVICE unavailable", cause);
        };
    }
}
