package io.github.piotr_janczukowicz.gitlab.api.mergetrains;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabMergeRequestState;
import java.time.Instant;

@Generated
public final class GitLabMergeRequestSimpleBuilder {

    private Long id;
    private Long iid;
    private Long projectId;
    private String title;
    private String description;
    private GitLabMergeRequestState state;
    private Instant createdAt;
    private Instant updatedAt;
    private String webUrl;

    private GitLabMergeRequestSimpleBuilder() {}

    public static GitLabMergeRequestSimpleBuilder builder() {
        return new GitLabMergeRequestSimpleBuilder();
    }

    public static GitLabMergeRequestSimpleBuilder builder(final GitLabMergeRequestSimple from) {
        return new GitLabMergeRequestSimpleBuilder()
                .id(from.id())
                .iid(from.iid())
                .projectId(from.projectId())
                .title(from.title())
                .description(from.description())
                .state(from.state())
                .createdAt(from.createdAt())
                .updatedAt(from.updatedAt())
                .webUrl(from.webUrl());
    }

    public GitLabMergeRequestSimpleBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabMergeRequestSimpleBuilder iid(final Long iid) {
        this.iid = iid;
        return this;
    }

    public GitLabMergeRequestSimpleBuilder projectId(final Long projectId) {
        this.projectId = projectId;
        return this;
    }

    public GitLabMergeRequestSimpleBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public GitLabMergeRequestSimpleBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabMergeRequestSimpleBuilder state(final GitLabMergeRequestState state) {
        this.state = state;
        return this;
    }

    public GitLabMergeRequestSimpleBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitLabMergeRequestSimpleBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitLabMergeRequestSimpleBuilder webUrl(final String webUrl) {
        this.webUrl = webUrl;
        return this;
    }

    public GitLabMergeRequestSimple build() {
        return new GitLabMergeRequestSimple(id, iid, projectId, title, description, state, createdAt, updatedAt, webUrl);
    }
}
