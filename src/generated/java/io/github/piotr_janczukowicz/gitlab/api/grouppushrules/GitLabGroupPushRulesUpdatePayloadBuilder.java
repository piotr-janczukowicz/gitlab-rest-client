package io.github.piotr_janczukowicz.gitlab.api.grouppushrules;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupPushRulesUpdatePayloadBuilder {

    private Boolean denyDeleteTag;
    private Boolean memberCheck;
    private Boolean preventSecrets;
    private String commitMessageRegex;
    private String commitMessageNegativeRegex;
    private String branchNameRegex;
    private String authorEmailRegex;
    private String fileNameRegex;
    private Long maxFileSize;
    private Boolean commitCommitterCheck;
    private Boolean commitCommitterNameCheck;
    private Boolean rejectUnsignedCommits;
    private Boolean rejectNonDcoCommits;

    private GitLabGroupPushRulesUpdatePayloadBuilder() {}

    public static GitLabGroupPushRulesUpdatePayloadBuilder builder() {
        return new GitLabGroupPushRulesUpdatePayloadBuilder();
    }

    public static GitLabGroupPushRulesUpdatePayloadBuilder builder(final GitLabGroupPushRulesUpdatePayload from) {
        return new GitLabGroupPushRulesUpdatePayloadBuilder()
                .denyDeleteTag(from.denyDeleteTag())
                .memberCheck(from.memberCheck())
                .preventSecrets(from.preventSecrets())
                .commitMessageRegex(from.commitMessageRegex())
                .commitMessageNegativeRegex(from.commitMessageNegativeRegex())
                .branchNameRegex(from.branchNameRegex())
                .authorEmailRegex(from.authorEmailRegex())
                .fileNameRegex(from.fileNameRegex())
                .maxFileSize(from.maxFileSize())
                .commitCommitterCheck(from.commitCommitterCheck())
                .commitCommitterNameCheck(from.commitCommitterNameCheck())
                .rejectUnsignedCommits(from.rejectUnsignedCommits())
                .rejectNonDcoCommits(from.rejectNonDcoCommits());
    }

    public GitLabGroupPushRulesUpdatePayloadBuilder denyDeleteTag(final Boolean denyDeleteTag) {
        this.denyDeleteTag = denyDeleteTag;
        return this;
    }

    public GitLabGroupPushRulesUpdatePayloadBuilder memberCheck(final Boolean memberCheck) {
        this.memberCheck = memberCheck;
        return this;
    }

    public GitLabGroupPushRulesUpdatePayloadBuilder preventSecrets(final Boolean preventSecrets) {
        this.preventSecrets = preventSecrets;
        return this;
    }

    public GitLabGroupPushRulesUpdatePayloadBuilder commitMessageRegex(final String commitMessageRegex) {
        this.commitMessageRegex = commitMessageRegex;
        return this;
    }

    public GitLabGroupPushRulesUpdatePayloadBuilder commitMessageNegativeRegex(final String commitMessageNegativeRegex) {
        this.commitMessageNegativeRegex = commitMessageNegativeRegex;
        return this;
    }

    public GitLabGroupPushRulesUpdatePayloadBuilder branchNameRegex(final String branchNameRegex) {
        this.branchNameRegex = branchNameRegex;
        return this;
    }

    public GitLabGroupPushRulesUpdatePayloadBuilder authorEmailRegex(final String authorEmailRegex) {
        this.authorEmailRegex = authorEmailRegex;
        return this;
    }

    public GitLabGroupPushRulesUpdatePayloadBuilder fileNameRegex(final String fileNameRegex) {
        this.fileNameRegex = fileNameRegex;
        return this;
    }

    public GitLabGroupPushRulesUpdatePayloadBuilder maxFileSize(final Long maxFileSize) {
        this.maxFileSize = maxFileSize;
        return this;
    }

    public GitLabGroupPushRulesUpdatePayloadBuilder commitCommitterCheck(final Boolean commitCommitterCheck) {
        this.commitCommitterCheck = commitCommitterCheck;
        return this;
    }

    public GitLabGroupPushRulesUpdatePayloadBuilder commitCommitterNameCheck(final Boolean commitCommitterNameCheck) {
        this.commitCommitterNameCheck = commitCommitterNameCheck;
        return this;
    }

    public GitLabGroupPushRulesUpdatePayloadBuilder rejectUnsignedCommits(final Boolean rejectUnsignedCommits) {
        this.rejectUnsignedCommits = rejectUnsignedCommits;
        return this;
    }

    public GitLabGroupPushRulesUpdatePayloadBuilder rejectNonDcoCommits(final Boolean rejectNonDcoCommits) {
        this.rejectNonDcoCommits = rejectNonDcoCommits;
        return this;
    }

    public GitLabGroupPushRulesUpdatePayload build() {
        return new GitLabGroupPushRulesUpdatePayload(denyDeleteTag, memberCheck, preventSecrets, commitMessageRegex, commitMessageNegativeRegex, branchNameRegex, authorEmailRegex, fileNameRegex, maxFileSize, commitCommitterCheck, commitCommitterNameCheck, rejectUnsignedCommits, rejectNonDcoCommits);
    }
}
