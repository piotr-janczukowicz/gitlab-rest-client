package io.github.piotr_janczukowicz.gitlab.api.search;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabGroupSearchListFilterBuilder {

    private String search;
    private GitLabGroupSearchListScope scope;
    private GitLabGroupSearchListState state;
    private Boolean confidential;
    private List<String> type;
    private Boolean includeArchived;
    private List<GitLabGroupSearchListField> fields;
    private Boolean excludeForks;
    private Integer numContextLines;
    private Boolean regex;
    private String sourceBranch;
    private String targetBranch;
    private String authorUsername;
    private List<String> labelName;
    private String notSourceBranch;
    private String notTargetBranch;
    private String notAuthorUsername;

    private GitLabGroupSearchListFilterBuilder() {}

    public static GitLabGroupSearchListFilterBuilder builder() {
        return new GitLabGroupSearchListFilterBuilder();
    }

    public static GitLabGroupSearchListFilterBuilder builder(final GitLabGroupSearchListFilter from) {
        return new GitLabGroupSearchListFilterBuilder()
                .search(from.search())
                .scope(from.scope())
                .state(from.state())
                .confidential(from.confidential())
                .type(from.type())
                .includeArchived(from.includeArchived())
                .fields(from.fields())
                .excludeForks(from.excludeForks())
                .numContextLines(from.numContextLines())
                .regex(from.regex())
                .sourceBranch(from.sourceBranch())
                .targetBranch(from.targetBranch())
                .authorUsername(from.authorUsername())
                .labelName(from.labelName())
                .notSourceBranch(from.notSourceBranch())
                .notTargetBranch(from.notTargetBranch())
                .notAuthorUsername(from.notAuthorUsername());
    }

    public GitLabGroupSearchListFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabGroupSearchListFilterBuilder scope(final GitLabGroupSearchListScope scope) {
        this.scope = scope;
        return this;
    }

    public GitLabGroupSearchListFilterBuilder state(final GitLabGroupSearchListState state) {
        this.state = state;
        return this;
    }

    public GitLabGroupSearchListFilterBuilder confidential(final Boolean confidential) {
        this.confidential = confidential;
        return this;
    }

    public GitLabGroupSearchListFilterBuilder type(final List<String> type) {
        this.type = type;
        return this;
    }

    public GitLabGroupSearchListFilterBuilder includeArchived(final Boolean includeArchived) {
        this.includeArchived = includeArchived;
        return this;
    }

    public GitLabGroupSearchListFilterBuilder fields(final List<GitLabGroupSearchListField> fields) {
        this.fields = fields;
        return this;
    }

    public GitLabGroupSearchListFilterBuilder excludeForks(final Boolean excludeForks) {
        this.excludeForks = excludeForks;
        return this;
    }

    public GitLabGroupSearchListFilterBuilder numContextLines(final Integer numContextLines) {
        this.numContextLines = numContextLines;
        return this;
    }

    public GitLabGroupSearchListFilterBuilder regex(final Boolean regex) {
        this.regex = regex;
        return this;
    }

    public GitLabGroupSearchListFilterBuilder sourceBranch(final String sourceBranch) {
        this.sourceBranch = sourceBranch;
        return this;
    }

    public GitLabGroupSearchListFilterBuilder targetBranch(final String targetBranch) {
        this.targetBranch = targetBranch;
        return this;
    }

    public GitLabGroupSearchListFilterBuilder authorUsername(final String authorUsername) {
        this.authorUsername = authorUsername;
        return this;
    }

    public GitLabGroupSearchListFilterBuilder labelName(final List<String> labelName) {
        this.labelName = labelName;
        return this;
    }

    public GitLabGroupSearchListFilterBuilder notSourceBranch(final String notSourceBranch) {
        this.notSourceBranch = notSourceBranch;
        return this;
    }

    public GitLabGroupSearchListFilterBuilder notTargetBranch(final String notTargetBranch) {
        this.notTargetBranch = notTargetBranch;
        return this;
    }

    public GitLabGroupSearchListFilterBuilder notAuthorUsername(final String notAuthorUsername) {
        this.notAuthorUsername = notAuthorUsername;
        return this;
    }

    public GitLabGroupSearchListFilter build() {
        return new GitLabGroupSearchListFilter(search, scope, state, confidential, type, includeArchived, fields, excludeForks, numContextLines, regex, sourceBranch, targetBranch, authorUsername, labelName, notSourceBranch, notTargetBranch, notAuthorUsername);
    }
}
