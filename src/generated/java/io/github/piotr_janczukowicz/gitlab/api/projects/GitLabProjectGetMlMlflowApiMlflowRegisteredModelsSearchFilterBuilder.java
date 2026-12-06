package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabProjectGetMlMlflowApiMlflowRegisteredModelsSearchFilterBuilder {

    private String filter;
    private Integer maxResults;
    private List<String> orderBy;
    private String pageToken;

    private GitLabProjectGetMlMlflowApiMlflowRegisteredModelsSearchFilterBuilder() {}

    public static GitLabProjectGetMlMlflowApiMlflowRegisteredModelsSearchFilterBuilder builder() {
        return new GitLabProjectGetMlMlflowApiMlflowRegisteredModelsSearchFilterBuilder();
    }

    public static GitLabProjectGetMlMlflowApiMlflowRegisteredModelsSearchFilterBuilder builder(final GitLabProjectGetMlMlflowApiMlflowRegisteredModelsSearchFilter from) {
        return new GitLabProjectGetMlMlflowApiMlflowRegisteredModelsSearchFilterBuilder()
                .filter(from.filter())
                .maxResults(from.maxResults())
                .orderBy(from.orderBy())
                .pageToken(from.pageToken());
    }

    public GitLabProjectGetMlMlflowApiMlflowRegisteredModelsSearchFilterBuilder filter(final String filter) {
        this.filter = filter;
        return this;
    }

    public GitLabProjectGetMlMlflowApiMlflowRegisteredModelsSearchFilterBuilder maxResults(final Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }

    public GitLabProjectGetMlMlflowApiMlflowRegisteredModelsSearchFilterBuilder orderBy(final List<String> orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitLabProjectGetMlMlflowApiMlflowRegisteredModelsSearchFilterBuilder pageToken(final String pageToken) {
        this.pageToken = pageToken;
        return this;
    }

    public GitLabProjectGetMlMlflowApiMlflowRegisteredModelsSearchFilter build() {
        return new GitLabProjectGetMlMlflowApiMlflowRegisteredModelsSearchFilter(filter, maxResults, orderBy, pageToken);
    }
}
