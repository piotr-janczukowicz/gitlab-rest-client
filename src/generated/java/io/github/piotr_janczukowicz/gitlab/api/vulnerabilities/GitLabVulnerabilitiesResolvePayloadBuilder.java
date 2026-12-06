package io.github.piotr_janczukowicz.gitlab.api.vulnerabilities;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabVulnerabilitiesResolvePayloadBuilder {

    private String comment;

    private GitLabVulnerabilitiesResolvePayloadBuilder() {}

    public static GitLabVulnerabilitiesResolvePayloadBuilder builder() {
        return new GitLabVulnerabilitiesResolvePayloadBuilder();
    }

    public static GitLabVulnerabilitiesResolvePayloadBuilder builder(final GitLabVulnerabilitiesResolvePayload from) {
        return new GitLabVulnerabilitiesResolvePayloadBuilder()
                .comment(from.comment());
    }

    public GitLabVulnerabilitiesResolvePayloadBuilder comment(final String comment) {
        this.comment = comment;
        return this;
    }

    public GitLabVulnerabilitiesResolvePayload build() {
        return new GitLabVulnerabilitiesResolvePayload(comment);
    }
}
