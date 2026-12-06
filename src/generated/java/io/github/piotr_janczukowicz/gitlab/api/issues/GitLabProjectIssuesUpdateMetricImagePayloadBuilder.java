package io.github.piotr_janczukowicz.gitlab.api.issues;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectIssuesUpdateMetricImagePayloadBuilder {

    private String url;
    private String urlText;

    private GitLabProjectIssuesUpdateMetricImagePayloadBuilder() {}

    public static GitLabProjectIssuesUpdateMetricImagePayloadBuilder builder() {
        return new GitLabProjectIssuesUpdateMetricImagePayloadBuilder();
    }

    public static GitLabProjectIssuesUpdateMetricImagePayloadBuilder builder(final GitLabProjectIssuesUpdateMetricImagePayload from) {
        return new GitLabProjectIssuesUpdateMetricImagePayloadBuilder()
                .url(from.url())
                .urlText(from.urlText());
    }

    public GitLabProjectIssuesUpdateMetricImagePayloadBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitLabProjectIssuesUpdateMetricImagePayloadBuilder urlText(final String urlText) {
        this.urlText = urlText;
        return this;
    }

    public GitLabProjectIssuesUpdateMetricImagePayload build() {
        return new GitLabProjectIssuesUpdateMetricImagePayload(url, urlText);
    }
}
