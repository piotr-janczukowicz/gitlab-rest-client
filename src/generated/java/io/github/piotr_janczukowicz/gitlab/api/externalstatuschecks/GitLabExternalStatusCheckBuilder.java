package io.github.piotr_janczukowicz.gitlab.api.externalstatuschecks;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabProtectedBranch;
import java.util.List;

@Generated
public final class GitLabExternalStatusCheckBuilder {

    private Long id;
    private String name;
    private Long projectId;
    private String externalUrl;
    private List<GitLabProtectedBranch> protectedBranches;
    private Boolean hmac;

    private GitLabExternalStatusCheckBuilder() {}

    public static GitLabExternalStatusCheckBuilder builder() {
        return new GitLabExternalStatusCheckBuilder();
    }

    public static GitLabExternalStatusCheckBuilder builder(final GitLabExternalStatusCheck from) {
        return new GitLabExternalStatusCheckBuilder()
                .id(from.id())
                .name(from.name())
                .projectId(from.projectId())
                .externalUrl(from.externalUrl())
                .protectedBranches(from.protectedBranches())
                .hmac(from.hmac());
    }

    public GitLabExternalStatusCheckBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabExternalStatusCheckBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabExternalStatusCheckBuilder projectId(final Long projectId) {
        this.projectId = projectId;
        return this;
    }

    public GitLabExternalStatusCheckBuilder externalUrl(final String externalUrl) {
        this.externalUrl = externalUrl;
        return this;
    }

    public GitLabExternalStatusCheckBuilder protectedBranches(final List<GitLabProtectedBranch> protectedBranches) {
        this.protectedBranches = protectedBranches;
        return this;
    }

    public GitLabExternalStatusCheckBuilder hmac(final Boolean hmac) {
        this.hmac = hmac;
        return this;
    }

    public GitLabExternalStatusCheck build() {
        return new GitLabExternalStatusCheck(id, name, projectId, externalUrl, protectedBranches, hmac);
    }
}
