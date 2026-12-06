package io.github.piotr_janczukowicz.gitlab.api.search;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabProjectSearchListFilterBuilder {

    private String search;
    private GitLabProjectSearchListScope scope;
    private String ref;
    private GitLabProjectSearchListState state;
    private Boolean confidential;
    private List<String> type;
    private List<GitLabProjectSearchListField> fields;
    private Integer numContextLines;
    private Boolean regex;
    private String sourceBranch;
    private String targetBranch;
    private String authorUsername;
    private List<String> labelName;
    private String notSourceBranch;
    private String notTargetBranch;
    private String notAuthorUsername;

    private GitLabProjectSearchListFilterBuilder() {}

    public static GitLabProjectSearchListFilterBuilder builder() {
        return new GitLabProjectSearchListFilterBuilder();
    }

    public static GitLabProjectSearchListFilterBuilder builder(final GitLabProjectSearchListFilter from) {
        return new GitLabProjectSearchListFilterBuilder()
                .search(from.search())
                .scope(from.scope())
                .ref(from.ref())
                .state(from.state())
                .confidential(from.confidential())
                .type(from.type())
                .fields(from.fields())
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

    public GitLabProjectSearchListFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabProjectSearchListFilterBuilder scope(final GitLabProjectSearchListScope scope) {
        this.scope = scope;
        return this;
    }

    public GitLabProjectSearchListFilterBuilder ref(final String ref) {
        this.ref = ref;
        return this;
    }

    public GitLabProjectSearchListFilterBuilder state(final GitLabProjectSearchListState state) {
        this.state = state;
        return this;
    }

    public GitLabProjectSearchListFilterBuilder confidential(final Boolean confidential) {
        this.confidential = confidential;
        return this;
    }

    public GitLabProjectSearchListFilterBuilder type(final List<String> type) {
        this.type = type;
        return this;
    }

    public GitLabProjectSearchListFilterBuilder fields(final List<GitLabProjectSearchListField> fields) {
        this.fields = fields;
        return this;
    }

    public GitLabProjectSearchListFilterBuilder numContextLines(final Integer numContextLines) {
        this.numContextLines = numContextLines;
        return this;
    }

    public GitLabProjectSearchListFilterBuilder regex(final Boolean regex) {
        this.regex = regex;
        return this;
    }

    public GitLabProjectSearchListFilterBuilder sourceBranch(final String sourceBranch) {
        this.sourceBranch = sourceBranch;
        return this;
    }

    public GitLabProjectSearchListFilterBuilder targetBranch(final String targetBranch) {
        this.targetBranch = targetBranch;
        return this;
    }

    public GitLabProjectSearchListFilterBuilder authorUsername(final String authorUsername) {
        this.authorUsername = authorUsername;
        return this;
    }

    public GitLabProjectSearchListFilterBuilder labelName(final List<String> labelName) {
        this.labelName = labelName;
        return this;
    }

    public GitLabProjectSearchListFilterBuilder notSourceBranch(final String notSourceBranch) {
        this.notSourceBranch = notSourceBranch;
        return this;
    }

    public GitLabProjectSearchListFilterBuilder notTargetBranch(final String notTargetBranch) {
        this.notTargetBranch = notTargetBranch;
        return this;
    }

    public GitLabProjectSearchListFilterBuilder notAuthorUsername(final String notAuthorUsername) {
        this.notAuthorUsername = notAuthorUsername;
        return this;
    }

    public GitLabProjectSearchListFilter build() {
        return new GitLabProjectSearchListFilter(search, scope, ref, state, confidential, type, fields, numContextLines, regex, sourceBranch, targetBranch, authorUsername, labelName, notSourceBranch, notTargetBranch, notAuthorUsername);
    }
}
