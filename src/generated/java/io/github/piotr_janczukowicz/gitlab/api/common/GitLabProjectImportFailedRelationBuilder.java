package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabProjectImportFailedRelationBuilder {

    private Long id;
    private Instant createdAt;
    private String exceptionClass;
    private String source;
    private String exceptionMessage;
    private String relationName;
    private Integer lineNumber;

    private GitLabProjectImportFailedRelationBuilder() {}

    public static GitLabProjectImportFailedRelationBuilder builder() {
        return new GitLabProjectImportFailedRelationBuilder();
    }

    public static GitLabProjectImportFailedRelationBuilder builder(final GitLabProjectImportFailedRelation from) {
        return new GitLabProjectImportFailedRelationBuilder()
                .id(from.id())
                .createdAt(from.createdAt())
                .exceptionClass(from.exceptionClass())
                .source(from.source())
                .exceptionMessage(from.exceptionMessage())
                .relationName(from.relationName())
                .lineNumber(from.lineNumber());
    }

    public GitLabProjectImportFailedRelationBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabProjectImportFailedRelationBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitLabProjectImportFailedRelationBuilder exceptionClass(final String exceptionClass) {
        this.exceptionClass = exceptionClass;
        return this;
    }

    public GitLabProjectImportFailedRelationBuilder source(final String source) {
        this.source = source;
        return this;
    }

    public GitLabProjectImportFailedRelationBuilder exceptionMessage(final String exceptionMessage) {
        this.exceptionMessage = exceptionMessage;
        return this;
    }

    public GitLabProjectImportFailedRelationBuilder relationName(final String relationName) {
        this.relationName = relationName;
        return this;
    }

    public GitLabProjectImportFailedRelationBuilder lineNumber(final Integer lineNumber) {
        this.lineNumber = lineNumber;
        return this;
    }

    public GitLabProjectImportFailedRelation build() {
        return new GitLabProjectImportFailedRelation(id, createdAt, exceptionClass, source, exceptionMessage, relationName, lineNumber);
    }
}
