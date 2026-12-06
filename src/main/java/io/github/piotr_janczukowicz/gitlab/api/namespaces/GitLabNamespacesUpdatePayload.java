package io.github.piotr_janczukowicz.gitlab.api.namespaces;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.time.LocalDate;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabNamespacesUpdatePayload(
        @Nullable Integer sharedRunnersMinutesLimit,
        @Nullable Integer extraSharedRunnersMinutesLimit,
        @Nullable Long additionalPurchasedStorageSize,
        @Nullable LocalDate additionalPurchasedStorageEndsOn,
        @Nullable GitLabNamespacesUpdateGitlabSubscriptionAttributes gitlabSubscriptionAttributes) {}
