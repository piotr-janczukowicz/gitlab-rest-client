package io.github.piotr_janczukowicz.gitlab.api.projectvulnerabilities;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectVulnerabilitiesCreatePayloadBuilder {

    private long findingId;

    private GitLabProjectVulnerabilitiesCreatePayloadBuilder() {}

    public static GitLabProjectVulnerabilitiesCreatePayloadBuilder builder() {
        return new GitLabProjectVulnerabilitiesCreatePayloadBuilder();
    }

    public static GitLabProjectVulnerabilitiesCreatePayloadBuilder builder(final GitLabProjectVulnerabilitiesCreatePayload from) {
        return new GitLabProjectVulnerabilitiesCreatePayloadBuilder()
                .findingId(from.findingId());
    }

    public GitLabProjectVulnerabilitiesCreatePayloadBuilder findingId(final long findingId) {
        this.findingId = findingId;
        return this;
    }

    public GitLabProjectVulnerabilitiesCreatePayload build() {
        return new GitLabProjectVulnerabilitiesCreatePayload(findingId);
    }
}
