package io.github.piotr_janczukowicz.gitlab.api.jobs;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabInstanceJobsRequestPayloadBuilder {

    private String token;
    private String systemId;
    private String lastUpdate;
    private GitLabInstanceJobsRequestInfo info;
    private GitLabInstanceJobsRequestSession session;

    private GitLabInstanceJobsRequestPayloadBuilder() {}

    public static GitLabInstanceJobsRequestPayloadBuilder builder() {
        return new GitLabInstanceJobsRequestPayloadBuilder();
    }

    public static GitLabInstanceJobsRequestPayloadBuilder builder(final GitLabInstanceJobsRequestPayload from) {
        return new GitLabInstanceJobsRequestPayloadBuilder()
                .token(from.token())
                .systemId(from.systemId())
                .lastUpdate(from.lastUpdate())
                .info(from.info())
                .session(from.session());
    }

    public GitLabInstanceJobsRequestPayloadBuilder token(final String token) {
        this.token = token;
        return this;
    }

    public GitLabInstanceJobsRequestPayloadBuilder systemId(final String systemId) {
        this.systemId = systemId;
        return this;
    }

    public GitLabInstanceJobsRequestPayloadBuilder lastUpdate(final String lastUpdate) {
        this.lastUpdate = lastUpdate;
        return this;
    }

    public GitLabInstanceJobsRequestPayloadBuilder info(final GitLabInstanceJobsRequestInfo info) {
        this.info = info;
        return this;
    }

    public GitLabInstanceJobsRequestPayloadBuilder session(final GitLabInstanceJobsRequestSession session) {
        this.session = session;
        return this;
    }

    public GitLabInstanceJobsRequestPayload build() {
        return new GitLabInstanceJobsRequestPayload(token, systemId, lastUpdate, info, session);
    }
}
