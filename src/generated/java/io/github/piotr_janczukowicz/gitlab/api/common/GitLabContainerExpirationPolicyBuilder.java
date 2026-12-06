package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabContainerExpirationPolicyBuilder {

    private String cadence;
    private Boolean enabled;
    private Integer keepN;
    private String olderThan;
    private String nameRegex;
    private String nameRegexKeep;
    private Instant nextRunAt;

    private GitLabContainerExpirationPolicyBuilder() {}

    public static GitLabContainerExpirationPolicyBuilder builder() {
        return new GitLabContainerExpirationPolicyBuilder();
    }

    public static GitLabContainerExpirationPolicyBuilder builder(final GitLabContainerExpirationPolicy from) {
        return new GitLabContainerExpirationPolicyBuilder()
                .cadence(from.cadence())
                .enabled(from.enabled())
                .keepN(from.keepN())
                .olderThan(from.olderThan())
                .nameRegex(from.nameRegex())
                .nameRegexKeep(from.nameRegexKeep())
                .nextRunAt(from.nextRunAt());
    }

    public GitLabContainerExpirationPolicyBuilder cadence(final String cadence) {
        this.cadence = cadence;
        return this;
    }

    public GitLabContainerExpirationPolicyBuilder enabled(final Boolean enabled) {
        this.enabled = enabled;
        return this;
    }

    public GitLabContainerExpirationPolicyBuilder keepN(final Integer keepN) {
        this.keepN = keepN;
        return this;
    }

    public GitLabContainerExpirationPolicyBuilder olderThan(final String olderThan) {
        this.olderThan = olderThan;
        return this;
    }

    public GitLabContainerExpirationPolicyBuilder nameRegex(final String nameRegex) {
        this.nameRegex = nameRegex;
        return this;
    }

    public GitLabContainerExpirationPolicyBuilder nameRegexKeep(final String nameRegexKeep) {
        this.nameRegexKeep = nameRegexKeep;
        return this;
    }

    public GitLabContainerExpirationPolicyBuilder nextRunAt(final Instant nextRunAt) {
        this.nextRunAt = nextRunAt;
        return this;
    }

    public GitLabContainerExpirationPolicy build() {
        return new GitLabContainerExpirationPolicy(cadence, enabled, keepN, olderThan, nameRegex, nameRegexKeep, nextRunAt);
    }
}
