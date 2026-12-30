package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectUpdateContainerExpirationPolicyAttributesBuilder {

    private String cadence;
    private Integer keepN;
    private String olderThan;
    private String nameRegex;
    private String nameRegexKeep;
    private Boolean enabled;

    private GitLabProjectUpdateContainerExpirationPolicyAttributesBuilder() {}

    public static GitLabProjectUpdateContainerExpirationPolicyAttributesBuilder builder() {
        return new GitLabProjectUpdateContainerExpirationPolicyAttributesBuilder();
    }

    public static GitLabProjectUpdateContainerExpirationPolicyAttributesBuilder builder(final GitLabProjectUpdateContainerExpirationPolicyAttributes from) {
        return new GitLabProjectUpdateContainerExpirationPolicyAttributesBuilder()
                .cadence(from.cadence())
                .keepN(from.keepN())
                .olderThan(from.olderThan())
                .nameRegex(from.nameRegex())
                .nameRegexKeep(from.nameRegexKeep())
                .enabled(from.enabled());
    }

    public GitLabProjectUpdateContainerExpirationPolicyAttributesBuilder cadence(final String cadence) {
        this.cadence = cadence;
        return this;
    }

    public GitLabProjectUpdateContainerExpirationPolicyAttributesBuilder keepN(final Integer keepN) {
        this.keepN = keepN;
        return this;
    }

    public GitLabProjectUpdateContainerExpirationPolicyAttributesBuilder olderThan(final String olderThan) {
        this.olderThan = olderThan;
        return this;
    }

    public GitLabProjectUpdateContainerExpirationPolicyAttributesBuilder nameRegex(final String nameRegex) {
        this.nameRegex = nameRegex;
        return this;
    }

    public GitLabProjectUpdateContainerExpirationPolicyAttributesBuilder nameRegexKeep(final String nameRegexKeep) {
        this.nameRegexKeep = nameRegexKeep;
        return this;
    }

    public GitLabProjectUpdateContainerExpirationPolicyAttributesBuilder enabled(final Boolean enabled) {
        this.enabled = enabled;
        return this;
    }

    public GitLabProjectUpdateContainerExpirationPolicyAttributes build() {
        return new GitLabProjectUpdateContainerExpirationPolicyAttributes(cadence, keepN, olderThan, nameRegex, nameRegexKeep, enabled);
    }
}
