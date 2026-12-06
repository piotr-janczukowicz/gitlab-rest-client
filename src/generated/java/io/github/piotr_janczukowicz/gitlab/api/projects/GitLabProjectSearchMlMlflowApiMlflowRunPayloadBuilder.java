package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabProjectSearchMlMlflowApiMlflowRunPayloadBuilder {

    private List<String> experimentIds;
    private Integer maxResults;
    private GitLabProjectSearchMlMlflowApiMlflowRunOrderBy orderBy;
    private String pageToken;

    private GitLabProjectSearchMlMlflowApiMlflowRunPayloadBuilder() {}

    public static GitLabProjectSearchMlMlflowApiMlflowRunPayloadBuilder builder() {
        return new GitLabProjectSearchMlMlflowApiMlflowRunPayloadBuilder();
    }

    public static GitLabProjectSearchMlMlflowApiMlflowRunPayloadBuilder builder(final GitLabProjectSearchMlMlflowApiMlflowRunPayload from) {
        return new GitLabProjectSearchMlMlflowApiMlflowRunPayloadBuilder()
                .experimentIds(from.experimentIds())
                .maxResults(from.maxResults())
                .orderBy(from.orderBy())
                .pageToken(from.pageToken());
    }

    public GitLabProjectSearchMlMlflowApiMlflowRunPayloadBuilder experimentIds(final List<String> experimentIds) {
        this.experimentIds = experimentIds;
        return this;
    }

    public GitLabProjectSearchMlMlflowApiMlflowRunPayloadBuilder maxResults(final Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }

    public GitLabProjectSearchMlMlflowApiMlflowRunPayloadBuilder orderBy(final GitLabProjectSearchMlMlflowApiMlflowRunOrderBy orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitLabProjectSearchMlMlflowApiMlflowRunPayloadBuilder pageToken(final String pageToken) {
        this.pageToken = pageToken;
        return this;
    }

    public GitLabProjectSearchMlMlflowApiMlflowRunPayload build() {
        return new GitLabProjectSearchMlMlflowApiMlflowRunPayload(experimentIds, maxResults, orderBy, pageToken);
    }
}
