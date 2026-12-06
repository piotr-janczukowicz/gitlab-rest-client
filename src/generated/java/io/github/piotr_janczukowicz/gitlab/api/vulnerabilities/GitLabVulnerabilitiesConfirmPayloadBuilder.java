package io.github.piotr_janczukowicz.gitlab.api.vulnerabilities;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabVulnerabilitiesConfirmPayloadBuilder {

    private String comment;

    private GitLabVulnerabilitiesConfirmPayloadBuilder() {}

    public static GitLabVulnerabilitiesConfirmPayloadBuilder builder() {
        return new GitLabVulnerabilitiesConfirmPayloadBuilder();
    }

    public static GitLabVulnerabilitiesConfirmPayloadBuilder builder(final GitLabVulnerabilitiesConfirmPayload from) {
        return new GitLabVulnerabilitiesConfirmPayloadBuilder()
                .comment(from.comment());
    }

    public GitLabVulnerabilitiesConfirmPayloadBuilder comment(final String comment) {
        this.comment = comment;
        return this;
    }

    public GitLabVulnerabilitiesConfirmPayload build() {
        return new GitLabVulnerabilitiesConfirmPayload(comment);
    }
}
