package io.github.piotr_janczukowicz.gitlab.api.vulnerabilities;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabVulnerabilitiesRevertPayloadBuilder {

    private String comment;

    private GitLabVulnerabilitiesRevertPayloadBuilder() {}

    public static GitLabVulnerabilitiesRevertPayloadBuilder builder() {
        return new GitLabVulnerabilitiesRevertPayloadBuilder();
    }

    public static GitLabVulnerabilitiesRevertPayloadBuilder builder(final GitLabVulnerabilitiesRevertPayload from) {
        return new GitLabVulnerabilitiesRevertPayloadBuilder()
                .comment(from.comment());
    }

    public GitLabVulnerabilitiesRevertPayloadBuilder comment(final String comment) {
        this.comment = comment;
        return this;
    }

    public GitLabVulnerabilitiesRevertPayload build() {
        return new GitLabVulnerabilitiesRevertPayload(comment);
    }
}
