package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectCreateContainerExpirationPolicyAttributesBuilder {

    private String cadence;
    private Integer keepN;
    private String olderThan;
    private String nameRegex;
    private String nameRegexKeep;
    private Boolean enabled;

    private GitLabProjectCreateContainerExpirationPolicyAttributesBuilder() {}

    public static GitLabProjectCreateContainerExpirationPolicyAttributesBuilder builder() {
        return new GitLabProjectCreateContainerExpirationPolicyAttributesBuilder();
    }

    public static GitLabProjectCreateContainerExpirationPolicyAttributesBuilder builder(final GitLabProjectCreateContainerExpirationPolicyAttributes from) {
        return new GitLabProjectCreateContainerExpirationPolicyAttributesBuilder()
                .cadence(from.cadence())
                .keepN(from.keepN())
                .olderThan(from.olderThan())
                .nameRegex(from.nameRegex())
                .nameRegexKeep(from.nameRegexKeep())
                .enabled(from.enabled());
    }

    public GitLabProjectCreateContainerExpirationPolicyAttributesBuilder cadence(final String cadence) {
        this.cadence = cadence;
        return this;
    }

    public GitLabProjectCreateContainerExpirationPolicyAttributesBuilder keepN(final Integer keepN) {
        this.keepN = keepN;
        return this;
    }

    public GitLabProjectCreateContainerExpirationPolicyAttributesBuilder olderThan(final String olderThan) {
        this.olderThan = olderThan;
        return this;
    }

    public GitLabProjectCreateContainerExpirationPolicyAttributesBuilder nameRegex(final String nameRegex) {
        this.nameRegex = nameRegex;
        return this;
    }

    public GitLabProjectCreateContainerExpirationPolicyAttributesBuilder nameRegexKeep(final String nameRegexKeep) {
        this.nameRegexKeep = nameRegexKeep;
        return this;
    }

    public GitLabProjectCreateContainerExpirationPolicyAttributesBuilder enabled(final Boolean enabled) {
        this.enabled = enabled;
        return this;
    }

    public GitLabProjectCreateContainerExpirationPolicyAttributes build() {
        return new GitLabProjectCreateContainerExpirationPolicyAttributes(cadence, keepN, olderThan, nameRegex, nameRegexKeep, enabled);
    }
}
