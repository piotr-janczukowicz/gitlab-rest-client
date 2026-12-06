package io.github.piotr_janczukowicz.gitlab.api.projectpushrules;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectPushRulesUpdatePayloadBuilder {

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

    private GitLabProjectPushRulesUpdatePayloadBuilder() {}

    public static GitLabProjectPushRulesUpdatePayloadBuilder builder() {
        return new GitLabProjectPushRulesUpdatePayloadBuilder();
    }

    public static GitLabProjectPushRulesUpdatePayloadBuilder builder(final GitLabProjectPushRulesUpdatePayload from) {
        return new GitLabProjectPushRulesUpdatePayloadBuilder()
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

    public GitLabProjectPushRulesUpdatePayloadBuilder denyDeleteTag(final Boolean denyDeleteTag) {
        this.denyDeleteTag = denyDeleteTag;
        return this;
    }

    public GitLabProjectPushRulesUpdatePayloadBuilder memberCheck(final Boolean memberCheck) {
        this.memberCheck = memberCheck;
        return this;
    }

    public GitLabProjectPushRulesUpdatePayloadBuilder preventSecrets(final Boolean preventSecrets) {
        this.preventSecrets = preventSecrets;
        return this;
    }

    public GitLabProjectPushRulesUpdatePayloadBuilder commitMessageRegex(final String commitMessageRegex) {
        this.commitMessageRegex = commitMessageRegex;
        return this;
    }

    public GitLabProjectPushRulesUpdatePayloadBuilder commitMessageNegativeRegex(final String commitMessageNegativeRegex) {
        this.commitMessageNegativeRegex = commitMessageNegativeRegex;
        return this;
    }

    public GitLabProjectPushRulesUpdatePayloadBuilder branchNameRegex(final String branchNameRegex) {
        this.branchNameRegex = branchNameRegex;
        return this;
    }

    public GitLabProjectPushRulesUpdatePayloadBuilder authorEmailRegex(final String authorEmailRegex) {
        this.authorEmailRegex = authorEmailRegex;
        return this;
    }

    public GitLabProjectPushRulesUpdatePayloadBuilder fileNameRegex(final String fileNameRegex) {
        this.fileNameRegex = fileNameRegex;
        return this;
    }

    public GitLabProjectPushRulesUpdatePayloadBuilder maxFileSize(final Long maxFileSize) {
        this.maxFileSize = maxFileSize;
        return this;
    }

    public GitLabProjectPushRulesUpdatePayloadBuilder commitCommitterCheck(final Boolean commitCommitterCheck) {
        this.commitCommitterCheck = commitCommitterCheck;
        return this;
    }

    public GitLabProjectPushRulesUpdatePayloadBuilder commitCommitterNameCheck(final Boolean commitCommitterNameCheck) {
        this.commitCommitterNameCheck = commitCommitterNameCheck;
        return this;
    }

    public GitLabProjectPushRulesUpdatePayloadBuilder rejectUnsignedCommits(final Boolean rejectUnsignedCommits) {
        this.rejectUnsignedCommits = rejectUnsignedCommits;
        return this;
    }

    public GitLabProjectPushRulesUpdatePayloadBuilder rejectNonDcoCommits(final Boolean rejectNonDcoCommits) {
        this.rejectNonDcoCommits = rejectNonDcoCommits;
        return this;
    }

    public GitLabProjectPushRulesUpdatePayload build() {
        return new GitLabProjectPushRulesUpdatePayload(denyDeleteTag, memberCheck, preventSecrets, commitMessageRegex, commitMessageNegativeRegex, branchNameRegex, authorEmailRegex, fileNameRegex, maxFileSize, commitCommitterCheck, commitCommitterNameCheck, rejectUnsignedCommits, rejectNonDcoCommits);
    }
}
