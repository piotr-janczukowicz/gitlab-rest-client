package io.github.piotr_janczukowicz.gitlab.api.namespaces;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.LocalDate;

@Generated
public final class GitLabNamespacesUpdateGitlabSubscriptionAttributesBuilder {

    private LocalDate startDate;
    private Integer seats;
    private Integer maxSeatsUsed;
    private String planCode;
    private LocalDate endDate;
    private Boolean autoRenew;
    private Boolean trial;
    private LocalDate trialEndsOn;
    private LocalDate trialStartsOn;
    private Integer trialExtensionType;

    private GitLabNamespacesUpdateGitlabSubscriptionAttributesBuilder() {}

    public static GitLabNamespacesUpdateGitlabSubscriptionAttributesBuilder builder() {
        return new GitLabNamespacesUpdateGitlabSubscriptionAttributesBuilder();
    }

    public static GitLabNamespacesUpdateGitlabSubscriptionAttributesBuilder builder(final GitLabNamespacesUpdateGitlabSubscriptionAttributes from) {
        return new GitLabNamespacesUpdateGitlabSubscriptionAttributesBuilder()
                .startDate(from.startDate())
                .seats(from.seats())
                .maxSeatsUsed(from.maxSeatsUsed())
                .planCode(from.planCode())
                .endDate(from.endDate())
                .autoRenew(from.autoRenew())
                .trial(from.trial())
                .trialEndsOn(from.trialEndsOn())
                .trialStartsOn(from.trialStartsOn())
                .trialExtensionType(from.trialExtensionType());
    }

    public GitLabNamespacesUpdateGitlabSubscriptionAttributesBuilder startDate(final LocalDate startDate) {
        this.startDate = startDate;
        return this;
    }

    public GitLabNamespacesUpdateGitlabSubscriptionAttributesBuilder seats(final Integer seats) {
        this.seats = seats;
        return this;
    }

    public GitLabNamespacesUpdateGitlabSubscriptionAttributesBuilder maxSeatsUsed(final Integer maxSeatsUsed) {
        this.maxSeatsUsed = maxSeatsUsed;
        return this;
    }

    public GitLabNamespacesUpdateGitlabSubscriptionAttributesBuilder planCode(final String planCode) {
        this.planCode = planCode;
        return this;
    }

    public GitLabNamespacesUpdateGitlabSubscriptionAttributesBuilder endDate(final LocalDate endDate) {
        this.endDate = endDate;
        return this;
    }

    public GitLabNamespacesUpdateGitlabSubscriptionAttributesBuilder autoRenew(final Boolean autoRenew) {
        this.autoRenew = autoRenew;
        return this;
    }

    public GitLabNamespacesUpdateGitlabSubscriptionAttributesBuilder trial(final Boolean trial) {
        this.trial = trial;
        return this;
    }

    public GitLabNamespacesUpdateGitlabSubscriptionAttributesBuilder trialEndsOn(final LocalDate trialEndsOn) {
        this.trialEndsOn = trialEndsOn;
        return this;
    }

    public GitLabNamespacesUpdateGitlabSubscriptionAttributesBuilder trialStartsOn(final LocalDate trialStartsOn) {
        this.trialStartsOn = trialStartsOn;
        return this;
    }

    public GitLabNamespacesUpdateGitlabSubscriptionAttributesBuilder trialExtensionType(final Integer trialExtensionType) {
        this.trialExtensionType = trialExtensionType;
        return this;
    }

    public GitLabNamespacesUpdateGitlabSubscriptionAttributes build() {
        return new GitLabNamespacesUpdateGitlabSubscriptionAttributes(startDate, seats, maxSeatsUsed, planCode, endDate, autoRenew, trial, trialEndsOn, trialStartsOn, trialExtensionType);
    }
}
