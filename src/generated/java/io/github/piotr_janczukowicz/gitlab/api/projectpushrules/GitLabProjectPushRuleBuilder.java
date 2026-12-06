package io.github.piotr_janczukowicz.gitlab.api.projectpushrules;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabProjectPushRuleBuilder {

    private Long id;
    private Long projectId;
    private Instant createdAt;
    private String commitMessageRegex;
    private String commitMessageNegativeRegex;
    private String branchNameRegex;
    private Boolean denyDeleteTag;
    private Boolean memberCheck;
    private Boolean preventSecrets;
    private String authorEmailRegex;
    private String fileNameRegex;
    private Long maxFileSize;
    private Boolean commitCommitterCheck;
    private Boolean commitCommitterNameCheck;
    private Boolean rejectUnsignedCommits;
    private Boolean rejectNonDcoCommits;

    private GitLabProjectPushRuleBuilder() {}

    public static GitLabProjectPushRuleBuilder builder() {
        return new GitLabProjectPushRuleBuilder();
    }

    public static GitLabProjectPushRuleBuilder builder(final GitLabProjectPushRule from) {
        return new GitLabProjectPushRuleBuilder()
                .id(from.id())
                .projectId(from.projectId())
                .createdAt(from.createdAt())
                .commitMessageRegex(from.commitMessageRegex())
                .commitMessageNegativeRegex(from.commitMessageNegativeRegex())
                .branchNameRegex(from.branchNameRegex())
                .denyDeleteTag(from.denyDeleteTag())
                .memberCheck(from.memberCheck())
                .preventSecrets(from.preventSecrets())
                .authorEmailRegex(from.authorEmailRegex())
                .fileNameRegex(from.fileNameRegex())
                .maxFileSize(from.maxFileSize())
                .commitCommitterCheck(from.commitCommitterCheck())
                .commitCommitterNameCheck(from.commitCommitterNameCheck())
                .rejectUnsignedCommits(from.rejectUnsignedCommits())
                .rejectNonDcoCommits(from.rejectNonDcoCommits());
    }

    public GitLabProjectPushRuleBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabProjectPushRuleBuilder projectId(final Long projectId) {
        this.projectId = projectId;
        return this;
    }

    public GitLabProjectPushRuleBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitLabProjectPushRuleBuilder commitMessageRegex(final String commitMessageRegex) {
        this.commitMessageRegex = commitMessageRegex;
        return this;
    }

    public GitLabProjectPushRuleBuilder commitMessageNegativeRegex(final String commitMessageNegativeRegex) {
        this.commitMessageNegativeRegex = commitMessageNegativeRegex;
        return this;
    }

    public GitLabProjectPushRuleBuilder branchNameRegex(final String branchNameRegex) {
        this.branchNameRegex = branchNameRegex;
        return this;
    }

    public GitLabProjectPushRuleBuilder denyDeleteTag(final Boolean denyDeleteTag) {
        this.denyDeleteTag = denyDeleteTag;
        return this;
    }

    public GitLabProjectPushRuleBuilder memberCheck(final Boolean memberCheck) {
        this.memberCheck = memberCheck;
        return this;
    }

    public GitLabProjectPushRuleBuilder preventSecrets(final Boolean preventSecrets) {
        this.preventSecrets = preventSecrets;
        return this;
    }

    public GitLabProjectPushRuleBuilder authorEmailRegex(final String authorEmailRegex) {
        this.authorEmailRegex = authorEmailRegex;
        return this;
    }

    public GitLabProjectPushRuleBuilder fileNameRegex(final String fileNameRegex) {
        this.fileNameRegex = fileNameRegex;
        return this;
    }

    public GitLabProjectPushRuleBuilder maxFileSize(final Long maxFileSize) {
        this.maxFileSize = maxFileSize;
        return this;
    }

    public GitLabProjectPushRuleBuilder commitCommitterCheck(final Boolean commitCommitterCheck) {
        this.commitCommitterCheck = commitCommitterCheck;
        return this;
    }

    public GitLabProjectPushRuleBuilder commitCommitterNameCheck(final Boolean commitCommitterNameCheck) {
        this.commitCommitterNameCheck = commitCommitterNameCheck;
        return this;
    }

    public GitLabProjectPushRuleBuilder rejectUnsignedCommits(final Boolean rejectUnsignedCommits) {
        this.rejectUnsignedCommits = rejectUnsignedCommits;
        return this;
    }

    public GitLabProjectPushRuleBuilder rejectNonDcoCommits(final Boolean rejectNonDcoCommits) {
        this.rejectNonDcoCommits = rejectNonDcoCommits;
        return this;
    }

    public GitLabProjectPushRule build() {
        return new GitLabProjectPushRule(id, projectId, createdAt, commitMessageRegex, commitMessageNegativeRegex, branchNameRegex, denyDeleteTag, memberCheck, preventSecrets, authorEmailRegex, fileNameRegex, maxFileSize, commitCommitterCheck, commitCommitterNameCheck, rejectUnsignedCommits, rejectNonDcoCommits);
    }
}
