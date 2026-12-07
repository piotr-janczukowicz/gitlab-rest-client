package io.github.piotr_janczukowicz.gitlab.api.jobs;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabCiJobRequestGitInfoBuilder {

    private String repoUrl;
    private String ref;
    private String sha;
    private String beforeSha;
    private String refType;
    private List<String> refspecs;
    private String depth;
    private String repoObjectFormat;
    private Boolean isProtected;

    private GitLabCiJobRequestGitInfoBuilder() {}

    public static GitLabCiJobRequestGitInfoBuilder builder() {
        return new GitLabCiJobRequestGitInfoBuilder();
    }

    public static GitLabCiJobRequestGitInfoBuilder builder(final GitLabCiJobRequestGitInfo from) {
        return new GitLabCiJobRequestGitInfoBuilder()
                .repoUrl(from.repoUrl())
                .ref(from.ref())
                .sha(from.sha())
                .beforeSha(from.beforeSha())
                .refType(from.refType())
                .refspecs(from.refspecs())
                .depth(from.depth())
                .repoObjectFormat(from.repoObjectFormat())
                .isProtected(from.isProtected());
    }

    public GitLabCiJobRequestGitInfoBuilder repoUrl(final String repoUrl) {
        this.repoUrl = repoUrl;
        return this;
    }

    public GitLabCiJobRequestGitInfoBuilder ref(final String ref) {
        this.ref = ref;
        return this;
    }

    public GitLabCiJobRequestGitInfoBuilder sha(final String sha) {
        this.sha = sha;
        return this;
    }

    public GitLabCiJobRequestGitInfoBuilder beforeSha(final String beforeSha) {
        this.beforeSha = beforeSha;
        return this;
    }

    public GitLabCiJobRequestGitInfoBuilder refType(final String refType) {
        this.refType = refType;
        return this;
    }

    public GitLabCiJobRequestGitInfoBuilder refspecs(final List<String> refspecs) {
        this.refspecs = refspecs;
        return this;
    }

    public GitLabCiJobRequestGitInfoBuilder depth(final String depth) {
        this.depth = depth;
        return this;
    }

    public GitLabCiJobRequestGitInfoBuilder repoObjectFormat(final String repoObjectFormat) {
        this.repoObjectFormat = repoObjectFormat;
        return this;
    }

    public GitLabCiJobRequestGitInfoBuilder isProtected(final Boolean isProtected) {
        this.isProtected = isProtected;
        return this;
    }

    public GitLabCiJobRequestGitInfo build() {
        return new GitLabCiJobRequestGitInfo(repoUrl, ref, sha, beforeSha, refType, refspecs, depth, repoObjectFormat, isProtected);
    }
}
