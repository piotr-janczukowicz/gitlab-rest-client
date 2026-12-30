package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectCreateUserContainerExpirationPolicyAttributesBuilder {

    private String cadence;
    private Integer keepN;
    private String olderThan;
    private String nameRegex;
    private String nameRegexKeep;
    private Boolean enabled;

    private GitLabProjectCreateUserContainerExpirationPolicyAttributesBuilder() {}

    public static GitLabProjectCreateUserContainerExpirationPolicyAttributesBuilder builder() {
        return new GitLabProjectCreateUserContainerExpirationPolicyAttributesBuilder();
    }

    public static GitLabProjectCreateUserContainerExpirationPolicyAttributesBuilder builder(final GitLabProjectCreateUserContainerExpirationPolicyAttributes from) {
        return new GitLabProjectCreateUserContainerExpirationPolicyAttributesBuilder()
                .cadence(from.cadence())
                .keepN(from.keepN())
                .olderThan(from.olderThan())
                .nameRegex(from.nameRegex())
                .nameRegexKeep(from.nameRegexKeep())
                .enabled(from.enabled());
    }

    public GitLabProjectCreateUserContainerExpirationPolicyAttributesBuilder cadence(final String cadence) {
        this.cadence = cadence;
        return this;
    }

    public GitLabProjectCreateUserContainerExpirationPolicyAttributesBuilder keepN(final Integer keepN) {
        this.keepN = keepN;
        return this;
    }

    public GitLabProjectCreateUserContainerExpirationPolicyAttributesBuilder olderThan(final String olderThan) {
        this.olderThan = olderThan;
        return this;
    }

    public GitLabProjectCreateUserContainerExpirationPolicyAttributesBuilder nameRegex(final String nameRegex) {
        this.nameRegex = nameRegex;
        return this;
    }

    public GitLabProjectCreateUserContainerExpirationPolicyAttributesBuilder nameRegexKeep(final String nameRegexKeep) {
        this.nameRegexKeep = nameRegexKeep;
        return this;
    }

    public GitLabProjectCreateUserContainerExpirationPolicyAttributesBuilder enabled(final Boolean enabled) {
        this.enabled = enabled;
        return this;
    }

    public GitLabProjectCreateUserContainerExpirationPolicyAttributes build() {
        return new GitLabProjectCreateUserContainerExpirationPolicyAttributes(cadence, keepN, olderThan, nameRegex, nameRegexKeep, enabled);
    }
}
