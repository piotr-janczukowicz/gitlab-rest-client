package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectSearchMlMlflowApiMlflowExperimentPayloadBuilder {

    private Integer maxResults;
    private GitLabProjectSearchMlMlflowApiMlflowExperimentOrderBy orderBy;
    private String pageToken;
    private String filter;

    private GitLabProjectSearchMlMlflowApiMlflowExperimentPayloadBuilder() {}

    public static GitLabProjectSearchMlMlflowApiMlflowExperimentPayloadBuilder builder() {
        return new GitLabProjectSearchMlMlflowApiMlflowExperimentPayloadBuilder();
    }

    public static GitLabProjectSearchMlMlflowApiMlflowExperimentPayloadBuilder builder(final GitLabProjectSearchMlMlflowApiMlflowExperimentPayload from) {
        return new GitLabProjectSearchMlMlflowApiMlflowExperimentPayloadBuilder()
                .maxResults(from.maxResults())
                .orderBy(from.orderBy())
                .pageToken(from.pageToken())
                .filter(from.filter());
    }

    public GitLabProjectSearchMlMlflowApiMlflowExperimentPayloadBuilder maxResults(final Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }

    public GitLabProjectSearchMlMlflowApiMlflowExperimentPayloadBuilder orderBy(final GitLabProjectSearchMlMlflowApiMlflowExperimentOrderBy orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitLabProjectSearchMlMlflowApiMlflowExperimentPayloadBuilder pageToken(final String pageToken) {
        this.pageToken = pageToken;
        return this;
    }

    public GitLabProjectSearchMlMlflowApiMlflowExperimentPayloadBuilder filter(final String filter) {
        this.filter = filter;
        return this;
    }

    public GitLabProjectSearchMlMlflowApiMlflowExperimentPayload build() {
        return new GitLabProjectSearchMlMlflowApiMlflowExperimentPayload(maxResults, orderBy, pageToken, filter);
    }
}
