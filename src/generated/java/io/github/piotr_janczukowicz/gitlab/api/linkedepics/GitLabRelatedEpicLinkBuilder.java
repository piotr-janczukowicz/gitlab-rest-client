package io.github.piotr_janczukowicz.gitlab.api.linkedepics;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabEpic;
import java.time.Instant;

@Generated
public final class GitLabRelatedEpicLinkBuilder {

    private Long id;
    private GitLabEpic sourceEpic;
    private GitLabEpic targetEpic;
    private String linkType;
    private Instant createdAt;
    private Instant updatedAt;

    private GitLabRelatedEpicLinkBuilder() {}

    public static GitLabRelatedEpicLinkBuilder builder() {
        return new GitLabRelatedEpicLinkBuilder();
    }

    public static GitLabRelatedEpicLinkBuilder builder(final GitLabRelatedEpicLink from) {
        return new GitLabRelatedEpicLinkBuilder()
                .id(from.id())
                .sourceEpic(from.sourceEpic())
                .targetEpic(from.targetEpic())
                .linkType(from.linkType())
                .createdAt(from.createdAt())
                .updatedAt(from.updatedAt());
    }

    public GitLabRelatedEpicLinkBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabRelatedEpicLinkBuilder sourceEpic(final GitLabEpic sourceEpic) {
        this.sourceEpic = sourceEpic;
        return this;
    }

    public GitLabRelatedEpicLinkBuilder targetEpic(final GitLabEpic targetEpic) {
        this.targetEpic = targetEpic;
        return this;
    }

    public GitLabRelatedEpicLinkBuilder linkType(final String linkType) {
        this.linkType = linkType;
        return this;
    }

    public GitLabRelatedEpicLinkBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitLabRelatedEpicLinkBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitLabRelatedEpicLink build() {
        return new GitLabRelatedEpicLink(id, sourceEpic, targetEpic, linkType, createdAt, updatedAt);
    }
}
