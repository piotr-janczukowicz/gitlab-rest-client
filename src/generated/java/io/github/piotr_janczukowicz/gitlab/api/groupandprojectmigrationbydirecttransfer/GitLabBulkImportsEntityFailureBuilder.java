package io.github.piotr_janczukowicz.gitlab.api.groupandprojectmigrationbydirecttransfer;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabBulkImportsEntityFailureBuilder {

    private String relation;
    private String exceptionMessage;
    private String exceptionClass;
    private String correlationIdValue;
    private String sourceUrl;
    private String sourceTitle;

    private GitLabBulkImportsEntityFailureBuilder() {}

    public static GitLabBulkImportsEntityFailureBuilder builder() {
        return new GitLabBulkImportsEntityFailureBuilder();
    }

    public static GitLabBulkImportsEntityFailureBuilder builder(final GitLabBulkImportsEntityFailure from) {
        return new GitLabBulkImportsEntityFailureBuilder()
                .relation(from.relation())
                .exceptionMessage(from.exceptionMessage())
                .exceptionClass(from.exceptionClass())
                .correlationIdValue(from.correlationIdValue())
                .sourceUrl(from.sourceUrl())
                .sourceTitle(from.sourceTitle());
    }

    public GitLabBulkImportsEntityFailureBuilder relation(final String relation) {
        this.relation = relation;
        return this;
    }

    public GitLabBulkImportsEntityFailureBuilder exceptionMessage(final String exceptionMessage) {
        this.exceptionMessage = exceptionMessage;
        return this;
    }

    public GitLabBulkImportsEntityFailureBuilder exceptionClass(final String exceptionClass) {
        this.exceptionClass = exceptionClass;
        return this;
    }

    public GitLabBulkImportsEntityFailureBuilder correlationIdValue(final String correlationIdValue) {
        this.correlationIdValue = correlationIdValue;
        return this;
    }

    public GitLabBulkImportsEntityFailureBuilder sourceUrl(final String sourceUrl) {
        this.sourceUrl = sourceUrl;
        return this;
    }

    public GitLabBulkImportsEntityFailureBuilder sourceTitle(final String sourceTitle) {
        this.sourceTitle = sourceTitle;
        return this;
    }

    public GitLabBulkImportsEntityFailure build() {
        return new GitLabBulkImportsEntityFailure(relation, exceptionMessage, exceptionClass, correlationIdValue, sourceUrl, sourceTitle);
    }
}
