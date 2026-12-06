package io.github.piotr_janczukowicz.gitlab.api.validategitlabciymlfile;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectValidateGitlabCiYmlFileCreatePayloadBuilder {

    private String content;
    private Boolean dryRun;
    private Boolean includeJobs;
    private String ref;

    private GitLabProjectValidateGitlabCiYmlFileCreatePayloadBuilder() {}

    public static GitLabProjectValidateGitlabCiYmlFileCreatePayloadBuilder builder() {
        return new GitLabProjectValidateGitlabCiYmlFileCreatePayloadBuilder();
    }

    public static GitLabProjectValidateGitlabCiYmlFileCreatePayloadBuilder builder(final GitLabProjectValidateGitlabCiYmlFileCreatePayload from) {
        return new GitLabProjectValidateGitlabCiYmlFileCreatePayloadBuilder()
                .content(from.content())
                .dryRun(from.dryRun())
                .includeJobs(from.includeJobs())
                .ref(from.ref());
    }

    public GitLabProjectValidateGitlabCiYmlFileCreatePayloadBuilder content(final String content) {
        this.content = content;
        return this;
    }

    public GitLabProjectValidateGitlabCiYmlFileCreatePayloadBuilder dryRun(final Boolean dryRun) {
        this.dryRun = dryRun;
        return this;
    }

    public GitLabProjectValidateGitlabCiYmlFileCreatePayloadBuilder includeJobs(final Boolean includeJobs) {
        this.includeJobs = includeJobs;
        return this;
    }

    public GitLabProjectValidateGitlabCiYmlFileCreatePayloadBuilder ref(final String ref) {
        this.ref = ref;
        return this;
    }

    public GitLabProjectValidateGitlabCiYmlFileCreatePayload build() {
        return new GitLabProjectValidateGitlabCiYmlFileCreatePayload(content, dryRun, includeJobs, ref);
    }
}
