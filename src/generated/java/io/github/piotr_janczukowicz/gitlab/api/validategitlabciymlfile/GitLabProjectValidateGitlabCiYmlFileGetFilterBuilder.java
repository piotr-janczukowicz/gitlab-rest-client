package io.github.piotr_janczukowicz.gitlab.api.validategitlabciymlfile;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectValidateGitlabCiYmlFileGetFilterBuilder {

    private String sha;
    private String contentRef;
    private Boolean dryRun;
    private Boolean includeJobs;
    private String ref;
    private String dryRunRef;

    private GitLabProjectValidateGitlabCiYmlFileGetFilterBuilder() {}

    public static GitLabProjectValidateGitlabCiYmlFileGetFilterBuilder builder() {
        return new GitLabProjectValidateGitlabCiYmlFileGetFilterBuilder();
    }

    public static GitLabProjectValidateGitlabCiYmlFileGetFilterBuilder builder(final GitLabProjectValidateGitlabCiYmlFileGetFilter from) {
        return new GitLabProjectValidateGitlabCiYmlFileGetFilterBuilder()
                .sha(from.sha())
                .contentRef(from.contentRef())
                .dryRun(from.dryRun())
                .includeJobs(from.includeJobs())
                .ref(from.ref())
                .dryRunRef(from.dryRunRef());
    }

    public GitLabProjectValidateGitlabCiYmlFileGetFilterBuilder sha(final String sha) {
        this.sha = sha;
        return this;
    }

    public GitLabProjectValidateGitlabCiYmlFileGetFilterBuilder contentRef(final String contentRef) {
        this.contentRef = contentRef;
        return this;
    }

    public GitLabProjectValidateGitlabCiYmlFileGetFilterBuilder dryRun(final Boolean dryRun) {
        this.dryRun = dryRun;
        return this;
    }

    public GitLabProjectValidateGitlabCiYmlFileGetFilterBuilder includeJobs(final Boolean includeJobs) {
        this.includeJobs = includeJobs;
        return this;
    }

    public GitLabProjectValidateGitlabCiYmlFileGetFilterBuilder ref(final String ref) {
        this.ref = ref;
        return this;
    }

    public GitLabProjectValidateGitlabCiYmlFileGetFilterBuilder dryRunRef(final String dryRunRef) {
        this.dryRunRef = dryRunRef;
        return this;
    }

    public GitLabProjectValidateGitlabCiYmlFileGetFilter build() {
        return new GitLabProjectValidateGitlabCiYmlFileGetFilter(sha, contentRef, dryRun, includeJobs, ref, dryRunRef);
    }
}
