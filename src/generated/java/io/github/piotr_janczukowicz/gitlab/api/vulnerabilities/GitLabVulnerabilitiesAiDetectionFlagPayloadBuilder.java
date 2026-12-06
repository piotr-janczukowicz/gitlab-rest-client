package io.github.piotr_janczukowicz.gitlab.api.vulnerabilities;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabVulnerabilitiesAiDetectionFlagPayloadBuilder {

    private int confidenceScore;
    private String description;
    private String origin;

    private GitLabVulnerabilitiesAiDetectionFlagPayloadBuilder() {}

    public static GitLabVulnerabilitiesAiDetectionFlagPayloadBuilder builder() {
        return new GitLabVulnerabilitiesAiDetectionFlagPayloadBuilder();
    }

    public static GitLabVulnerabilitiesAiDetectionFlagPayloadBuilder builder(final GitLabVulnerabilitiesAiDetectionFlagPayload from) {
        return new GitLabVulnerabilitiesAiDetectionFlagPayloadBuilder()
                .confidenceScore(from.confidenceScore())
                .description(from.description())
                .origin(from.origin());
    }

    public GitLabVulnerabilitiesAiDetectionFlagPayloadBuilder confidenceScore(final int confidenceScore) {
        this.confidenceScore = confidenceScore;
        return this;
    }

    public GitLabVulnerabilitiesAiDetectionFlagPayloadBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabVulnerabilitiesAiDetectionFlagPayloadBuilder origin(final String origin) {
        this.origin = origin;
        return this;
    }

    public GitLabVulnerabilitiesAiDetectionFlagPayload build() {
        return new GitLabVulnerabilitiesAiDetectionFlagPayload(confidenceScore, description, origin);
    }
}
