package io.github.piotr_janczukowicz.gitlab.api.namespaces;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.LocalDate;

@Generated
public final class GitLabNamespacesUpdatePayloadBuilder {

    private Integer sharedRunnersMinutesLimit;
    private Integer extraSharedRunnersMinutesLimit;
    private Long additionalPurchasedStorageSize;
    private LocalDate additionalPurchasedStorageEndsOn;
    private GitLabNamespacesUpdateGitlabSubscriptionAttributes gitlabSubscriptionAttributes;

    private GitLabNamespacesUpdatePayloadBuilder() {}

    public static GitLabNamespacesUpdatePayloadBuilder builder() {
        return new GitLabNamespacesUpdatePayloadBuilder();
    }

    public static GitLabNamespacesUpdatePayloadBuilder builder(final GitLabNamespacesUpdatePayload from) {
        return new GitLabNamespacesUpdatePayloadBuilder()
                .sharedRunnersMinutesLimit(from.sharedRunnersMinutesLimit())
                .extraSharedRunnersMinutesLimit(from.extraSharedRunnersMinutesLimit())
                .additionalPurchasedStorageSize(from.additionalPurchasedStorageSize())
                .additionalPurchasedStorageEndsOn(from.additionalPurchasedStorageEndsOn())
                .gitlabSubscriptionAttributes(from.gitlabSubscriptionAttributes());
    }

    public GitLabNamespacesUpdatePayloadBuilder sharedRunnersMinutesLimit(final Integer sharedRunnersMinutesLimit) {
        this.sharedRunnersMinutesLimit = sharedRunnersMinutesLimit;
        return this;
    }

    public GitLabNamespacesUpdatePayloadBuilder extraSharedRunnersMinutesLimit(final Integer extraSharedRunnersMinutesLimit) {
        this.extraSharedRunnersMinutesLimit = extraSharedRunnersMinutesLimit;
        return this;
    }

    public GitLabNamespacesUpdatePayloadBuilder additionalPurchasedStorageSize(final Long additionalPurchasedStorageSize) {
        this.additionalPurchasedStorageSize = additionalPurchasedStorageSize;
        return this;
    }

    public GitLabNamespacesUpdatePayloadBuilder additionalPurchasedStorageEndsOn(final LocalDate additionalPurchasedStorageEndsOn) {
        this.additionalPurchasedStorageEndsOn = additionalPurchasedStorageEndsOn;
        return this;
    }

    public GitLabNamespacesUpdatePayloadBuilder gitlabSubscriptionAttributes(final GitLabNamespacesUpdateGitlabSubscriptionAttributes gitlabSubscriptionAttributes) {
        this.gitlabSubscriptionAttributes = gitlabSubscriptionAttributes;
        return this;
    }

    public GitLabNamespacesUpdatePayload build() {
        return new GitLabNamespacesUpdatePayload(sharedRunnersMinutesLimit, extraSharedRunnersMinutesLimit, additionalPurchasedStorageSize, additionalPurchasedStorageEndsOn, gitlabSubscriptionAttributes);
    }
}
