package io.github.piotr_janczukowicz.gitlab.api.featureflaguserlists;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabFeatureFlagUserListBuilder {

    private Long id;
    private Long iid;
    private String name;
    private String userXids;
    private Long projectId;
    private Instant createdAt;
    private Instant updatedAt;
    private String path;
    private String editPath;

    private GitLabFeatureFlagUserListBuilder() {}

    public static GitLabFeatureFlagUserListBuilder builder() {
        return new GitLabFeatureFlagUserListBuilder();
    }

    public static GitLabFeatureFlagUserListBuilder builder(final GitLabFeatureFlagUserList from) {
        return new GitLabFeatureFlagUserListBuilder()
                .id(from.id())
                .iid(from.iid())
                .name(from.name())
                .userXids(from.userXids())
                .projectId(from.projectId())
                .createdAt(from.createdAt())
                .updatedAt(from.updatedAt())
                .path(from.path())
                .editPath(from.editPath());
    }

    public GitLabFeatureFlagUserListBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabFeatureFlagUserListBuilder iid(final Long iid) {
        this.iid = iid;
        return this;
    }

    public GitLabFeatureFlagUserListBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabFeatureFlagUserListBuilder userXids(final String userXids) {
        this.userXids = userXids;
        return this;
    }

    public GitLabFeatureFlagUserListBuilder projectId(final Long projectId) {
        this.projectId = projectId;
        return this;
    }

    public GitLabFeatureFlagUserListBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitLabFeatureFlagUserListBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitLabFeatureFlagUserListBuilder path(final String path) {
        this.path = path;
        return this;
    }

    public GitLabFeatureFlagUserListBuilder editPath(final String editPath) {
        this.editPath = editPath;
        return this;
    }

    public GitLabFeatureFlagUserList build() {
        return new GitLabFeatureFlagUserList(id, iid, name, userXids, projectId, createdAt, updatedAt, path, editPath);
    }
}
