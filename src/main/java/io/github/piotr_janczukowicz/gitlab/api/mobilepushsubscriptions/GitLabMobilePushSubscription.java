package io.github.piotr_janczukowicz.gitlab.api.mobilepushsubscriptions;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabMobilePushSubscription(
        @Nullable Long id,
        @Nullable Instant createdAt,
        @Nullable GitLabMobilePushSubscriptionContentKey contentKey) {}
