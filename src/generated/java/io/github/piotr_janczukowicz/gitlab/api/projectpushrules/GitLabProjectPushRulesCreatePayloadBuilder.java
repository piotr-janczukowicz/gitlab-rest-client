package io.github.piotr_janczukowicz.gitlab.api.projectpushrules;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectPushRulesCreatePayloadBuilder {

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

    private GitLabProjectPushRulesCreatePayloadBuilder() {}

    public static GitLabProjectPushRulesCreatePayloadBuilder builder() {
        return new GitLabProjectPushRulesCreatePayloadBuilder();
    }

    public static GitLabProjectPushRulesCreatePayloadBuilder builder(final GitLabProjectPushRulesCreatePayload from) {
        return new GitLabProjectPushRulesCreatePayloadBuilder()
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

    public GitLabProjectPushRulesCreatePayloadBuilder denyDeleteTag(final Boolean denyDeleteTag) {
        this.denyDeleteTag = denyDeleteTag;
        return this;
    }

    public GitLabProjectPushRulesCreatePayloadBuilder memberCheck(final Boolean memberCheck) {
        this.memberCheck = memberCheck;
        return this;
    }

    public GitLabProjectPushRulesCreatePayloadBuilder preventSecrets(final Boolean preventSecrets) {
        this.preventSecrets = preventSecrets;
        return this;
    }

    public GitLabProjectPushRulesCreatePayloadBuilder commitMessageRegex(final String commitMessageRegex) {
        this.commitMessageRegex = commitMessageRegex;
        return this;
    }

    public GitLabProjectPushRulesCreatePayloadBuilder commitMessageNegativeRegex(final String commitMessageNegativeRegex) {
        this.commitMessageNegativeRegex = commitMessageNegativeRegex;
        return this;
    }

    public GitLabProjectPushRulesCreatePayloadBuilder branchNameRegex(final String branchNameRegex) {
        this.branchNameRegex = branchNameRegex;
        return this;
    }

    public GitLabProjectPushRulesCreatePayloadBuilder authorEmailRegex(final String authorEmailRegex) {
        this.authorEmailRegex = authorEmailRegex;
        return this;
    }

    public GitLabProjectPushRulesCreatePayloadBuilder fileNameRegex(final String fileNameRegex) {
        this.fileNameRegex = fileNameRegex;
        return this;
    }

    public GitLabProjectPushRulesCreatePayloadBuilder maxFileSize(final Long maxFileSize) {
        this.maxFileSize = maxFileSize;
        return this;
    }

    public GitLabProjectPushRulesCreatePayloadBuilder commitCommitterCheck(final Boolean commitCommitterCheck) {
        this.commitCommitterCheck = commitCommitterCheck;
        return this;
    }

    public GitLabProjectPushRulesCreatePayloadBuilder commitCommitterNameCheck(final Boolean commitCommitterNameCheck) {
        this.commitCommitterNameCheck = commitCommitterNameCheck;
        return this;
    }

    public GitLabProjectPushRulesCreatePayloadBuilder rejectUnsignedCommits(final Boolean rejectUnsignedCommits) {
        this.rejectUnsignedCommits = rejectUnsignedCommits;
        return this;
    }

    public GitLabProjectPushRulesCreatePayloadBuilder rejectNonDcoCommits(final Boolean rejectNonDcoCommits) {
        this.rejectNonDcoCommits = rejectNonDcoCommits;
        return this;
    }

    public GitLabProjectPushRulesCreatePayload build() {
        return new GitLabProjectPushRulesCreatePayload(denyDeleteTag, memberCheck, preventSecrets, commitMessageRegex, commitMessageNegativeRegex, branchNameRegex, authorEmailRegex, fileNameRegex, maxFileSize, commitCommitterCheck, commitCommitterNameCheck, rejectUnsignedCommits, rejectNonDcoCommits);
    }
}
