package io.github.piotr_janczukowicz.gitlab.api.grouppushrules;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabGroupPushRuleBuilder {

    private Long id;
    private Instant createdAt;
    private String commitMessageRegex;
    private String commitMessageNegativeRegex;
    private String branchNameRegex;
    private String authorEmailRegex;
    private String fileNameRegex;
    private Boolean denyDeleteTag;
    private Boolean memberCheck;
    private Boolean preventSecrets;
    private Long maxFileSize;
    private Boolean commitCommitterCheck;
    private Boolean commitCommitterNameCheck;
    private Boolean rejectUnsignedCommits;
    private Boolean rejectNonDcoCommits;

    private GitLabGroupPushRuleBuilder() {}

    public static GitLabGroupPushRuleBuilder builder() {
        return new GitLabGroupPushRuleBuilder();
    }

    public static GitLabGroupPushRuleBuilder builder(final GitLabGroupPushRule from) {
        return new GitLabGroupPushRuleBuilder()
                .id(from.id())
                .createdAt(from.createdAt())
                .commitMessageRegex(from.commitMessageRegex())
                .commitMessageNegativeRegex(from.commitMessageNegativeRegex())
                .branchNameRegex(from.branchNameRegex())
                .authorEmailRegex(from.authorEmailRegex())
                .fileNameRegex(from.fileNameRegex())
                .denyDeleteTag(from.denyDeleteTag())
                .memberCheck(from.memberCheck())
                .preventSecrets(from.preventSecrets())
                .maxFileSize(from.maxFileSize())
                .commitCommitterCheck(from.commitCommitterCheck())
                .commitCommitterNameCheck(from.commitCommitterNameCheck())
                .rejectUnsignedCommits(from.rejectUnsignedCommits())
                .rejectNonDcoCommits(from.rejectNonDcoCommits());
    }

    public GitLabGroupPushRuleBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabGroupPushRuleBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitLabGroupPushRuleBuilder commitMessageRegex(final String commitMessageRegex) {
        this.commitMessageRegex = commitMessageRegex;
        return this;
    }

    public GitLabGroupPushRuleBuilder commitMessageNegativeRegex(final String commitMessageNegativeRegex) {
        this.commitMessageNegativeRegex = commitMessageNegativeRegex;
        return this;
    }

    public GitLabGroupPushRuleBuilder branchNameRegex(final String branchNameRegex) {
        this.branchNameRegex = branchNameRegex;
        return this;
    }

    public GitLabGroupPushRuleBuilder authorEmailRegex(final String authorEmailRegex) {
        this.authorEmailRegex = authorEmailRegex;
        return this;
    }

    public GitLabGroupPushRuleBuilder fileNameRegex(final String fileNameRegex) {
        this.fileNameRegex = fileNameRegex;
        return this;
    }

    public GitLabGroupPushRuleBuilder denyDeleteTag(final Boolean denyDeleteTag) {
        this.denyDeleteTag = denyDeleteTag;
        return this;
    }

    public GitLabGroupPushRuleBuilder memberCheck(final Boolean memberCheck) {
        this.memberCheck = memberCheck;
        return this;
    }

    public GitLabGroupPushRuleBuilder preventSecrets(final Boolean preventSecrets) {
        this.preventSecrets = preventSecrets;
        return this;
    }

    public GitLabGroupPushRuleBuilder maxFileSize(final Long maxFileSize) {
        this.maxFileSize = maxFileSize;
        return this;
    }

    public GitLabGroupPushRuleBuilder commitCommitterCheck(final Boolean commitCommitterCheck) {
        this.commitCommitterCheck = commitCommitterCheck;
        return this;
    }

    public GitLabGroupPushRuleBuilder commitCommitterNameCheck(final Boolean commitCommitterNameCheck) {
        this.commitCommitterNameCheck = commitCommitterNameCheck;
        return this;
    }

    public GitLabGroupPushRuleBuilder rejectUnsignedCommits(final Boolean rejectUnsignedCommits) {
        this.rejectUnsignedCommits = rejectUnsignedCommits;
        return this;
    }

    public GitLabGroupPushRuleBuilder rejectNonDcoCommits(final Boolean rejectNonDcoCommits) {
        this.rejectNonDcoCommits = rejectNonDcoCommits;
        return this;
    }

    public GitLabGroupPushRule build() {
        return new GitLabGroupPushRule(id, createdAt, commitMessageRegex, commitMessageNegativeRegex, branchNameRegex, authorEmailRegex, fileNameRegex, denyDeleteTag, memberCheck, preventSecrets, maxFileSize, commitCommitterCheck, commitCommitterNameCheck, rejectUnsignedCommits, rejectNonDcoCommits);
    }
}
