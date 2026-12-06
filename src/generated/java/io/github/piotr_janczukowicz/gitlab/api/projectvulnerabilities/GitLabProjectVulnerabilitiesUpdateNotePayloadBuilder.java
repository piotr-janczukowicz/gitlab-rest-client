package io.github.piotr_janczukowicz.gitlab.api.projectvulnerabilities;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectVulnerabilitiesUpdateNotePayloadBuilder {

    private String body;
    private Boolean confidential;

    private GitLabProjectVulnerabilitiesUpdateNotePayloadBuilder() {}

    public static GitLabProjectVulnerabilitiesUpdateNotePayloadBuilder builder() {
        return new GitLabProjectVulnerabilitiesUpdateNotePayloadBuilder();
    }

    public static GitLabProjectVulnerabilitiesUpdateNotePayloadBuilder builder(final GitLabProjectVulnerabilitiesUpdateNotePayload from) {
        return new GitLabProjectVulnerabilitiesUpdateNotePayloadBuilder()
                .body(from.body())
                .confidential(from.confidential());
    }

    public GitLabProjectVulnerabilitiesUpdateNotePayloadBuilder body(final String body) {
        this.body = body;
        return this;
    }

    public GitLabProjectVulnerabilitiesUpdateNotePayloadBuilder confidential(final Boolean confidential) {
        this.confidential = confidential;
        return this;
    }

    public GitLabProjectVulnerabilitiesUpdateNotePayload build() {
        return new GitLabProjectVulnerabilitiesUpdateNotePayload(body, confidential);
    }
}
