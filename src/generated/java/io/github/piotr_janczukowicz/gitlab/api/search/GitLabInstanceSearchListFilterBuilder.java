package io.github.piotr_janczukowicz.gitlab.api.search;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabInstanceSearchListFilterBuilder {

    private String search;
    private GitLabInstanceSearchListScope scope;
    private GitLabInstanceSearchListState state;
    private Boolean confidential;
    private List<String> type;
    private Boolean includeArchived;
    private List<GitLabInstanceSearchListField> fields;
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

    private GitLabInstanceSearchListFilterBuilder() {}

    public static GitLabInstanceSearchListFilterBuilder builder() {
        return new GitLabInstanceSearchListFilterBuilder();
    }

    public static GitLabInstanceSearchListFilterBuilder builder(final GitLabInstanceSearchListFilter from) {
        return new GitLabInstanceSearchListFilterBuilder()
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

    public GitLabInstanceSearchListFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabInstanceSearchListFilterBuilder scope(final GitLabInstanceSearchListScope scope) {
        this.scope = scope;
        return this;
    }

    public GitLabInstanceSearchListFilterBuilder state(final GitLabInstanceSearchListState state) {
        this.state = state;
        return this;
    }

    public GitLabInstanceSearchListFilterBuilder confidential(final Boolean confidential) {
        this.confidential = confidential;
        return this;
    }

    public GitLabInstanceSearchListFilterBuilder type(final List<String> type) {
        this.type = type;
        return this;
    }

    public GitLabInstanceSearchListFilterBuilder includeArchived(final Boolean includeArchived) {
        this.includeArchived = includeArchived;
        return this;
    }

    public GitLabInstanceSearchListFilterBuilder fields(final List<GitLabInstanceSearchListField> fields) {
        this.fields = fields;
        return this;
    }

    public GitLabInstanceSearchListFilterBuilder excludeForks(final Boolean excludeForks) {
        this.excludeForks = excludeForks;
        return this;
    }

    public GitLabInstanceSearchListFilterBuilder numContextLines(final Integer numContextLines) {
        this.numContextLines = numContextLines;
        return this;
    }

    public GitLabInstanceSearchListFilterBuilder regex(final Boolean regex) {
        this.regex = regex;
        return this;
    }

    public GitLabInstanceSearchListFilterBuilder sourceBranch(final String sourceBranch) {
        this.sourceBranch = sourceBranch;
        return this;
    }

    public GitLabInstanceSearchListFilterBuilder targetBranch(final String targetBranch) {
        this.targetBranch = targetBranch;
        return this;
    }

    public GitLabInstanceSearchListFilterBuilder authorUsername(final String authorUsername) {
        this.authorUsername = authorUsername;
        return this;
    }

    public GitLabInstanceSearchListFilterBuilder labelName(final List<String> labelName) {
        this.labelName = labelName;
        return this;
    }

    public GitLabInstanceSearchListFilterBuilder notSourceBranch(final String notSourceBranch) {
        this.notSourceBranch = notSourceBranch;
        return this;
    }

    public GitLabInstanceSearchListFilterBuilder notTargetBranch(final String notTargetBranch) {
        this.notTargetBranch = notTargetBranch;
        return this;
    }

    public GitLabInstanceSearchListFilterBuilder notAuthorUsername(final String notAuthorUsername) {
        this.notAuthorUsername = notAuthorUsername;
        return this;
    }

    public GitLabInstanceSearchListFilter build() {
        return new GitLabInstanceSearchListFilter(search, scope, state, confidential, type, includeArchived, fields, excludeForks, numContextLines, regex, sourceBranch, targetBranch, authorUsername, labelName, notSourceBranch, notTargetBranch, notAuthorUsername);
    }
}
