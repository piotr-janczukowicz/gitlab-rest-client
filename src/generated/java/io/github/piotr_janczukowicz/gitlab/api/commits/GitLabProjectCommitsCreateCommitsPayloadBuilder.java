package io.github.piotr_janczukowicz.gitlab.api.commits;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabProjectCommitsCreateCommitsPayloadBuilder {

    private String branch;
    private String commitMessage;
    private List<GitLabProjectCommitsCreateCommitsAction> actions;
    private Boolean allowEmpty;
    private String authorEmail;
    private String authorName;
    private Boolean force;
    private String startBranch;
    private GitLabProjectCommitsCreateCommitsStartProject startProject;
    private String startSha;
    private Boolean stats;

    private GitLabProjectCommitsCreateCommitsPayloadBuilder() {}

    public static GitLabProjectCommitsCreateCommitsPayloadBuilder builder() {
        return new GitLabProjectCommitsCreateCommitsPayloadBuilder();
    }

    public static GitLabProjectCommitsCreateCommitsPayloadBuilder builder(final GitLabProjectCommitsCreateCommitsPayload from) {
        return new GitLabProjectCommitsCreateCommitsPayloadBuilder()
                .branch(from.branch())
                .commitMessage(from.commitMessage())
                .actions(from.actions())
                .allowEmpty(from.allowEmpty())
                .authorEmail(from.authorEmail())
                .authorName(from.authorName())
                .force(from.force())
                .startBranch(from.startBranch())
                .startProject(from.startProject())
                .startSha(from.startSha())
                .stats(from.stats());
    }

    public GitLabProjectCommitsCreateCommitsPayloadBuilder branch(final String branch) {
        this.branch = branch;
        return this;
    }

    public GitLabProjectCommitsCreateCommitsPayloadBuilder commitMessage(final String commitMessage) {
        this.commitMessage = commitMessage;
        return this;
    }

    public GitLabProjectCommitsCreateCommitsPayloadBuilder actions(final List<GitLabProjectCommitsCreateCommitsAction> actions) {
        this.actions = actions;
        return this;
    }

    public GitLabProjectCommitsCreateCommitsPayloadBuilder allowEmpty(final Boolean allowEmpty) {
        this.allowEmpty = allowEmpty;
        return this;
    }

    public GitLabProjectCommitsCreateCommitsPayloadBuilder authorEmail(final String authorEmail) {
        this.authorEmail = authorEmail;
        return this;
    }

    public GitLabProjectCommitsCreateCommitsPayloadBuilder authorName(final String authorName) {
        this.authorName = authorName;
        return this;
    }

    public GitLabProjectCommitsCreateCommitsPayloadBuilder force(final Boolean force) {
        this.force = force;
        return this;
    }

    public GitLabProjectCommitsCreateCommitsPayloadBuilder startBranch(final String startBranch) {
        this.startBranch = startBranch;
        return this;
    }

    public GitLabProjectCommitsCreateCommitsPayloadBuilder startProject(final GitLabProjectCommitsCreateCommitsStartProject startProject) {
        this.startProject = startProject;
        return this;
    }

    public GitLabProjectCommitsCreateCommitsPayloadBuilder startSha(final String startSha) {
        this.startSha = startSha;
        return this;
    }

    public GitLabProjectCommitsCreateCommitsPayloadBuilder stats(final Boolean stats) {
        this.stats = stats;
        return this;
    }

    public GitLabProjectCommitsCreateCommitsPayload build() {
        return new GitLabProjectCommitsCreateCommitsPayload(branch, commitMessage, actions, allowEmpty, authorEmail, authorName, force, startBranch, startProject, startSha, stats);
    }
}
