package io.github.piotr_janczukowicz.gitlab.api.gitlabduo;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabDuoGitCommandPayloadBuilder {

    private String prompt;

    private GitLabDuoGitCommandPayloadBuilder() {}

    public static GitLabDuoGitCommandPayloadBuilder builder() {
        return new GitLabDuoGitCommandPayloadBuilder();
    }

    public static GitLabDuoGitCommandPayloadBuilder builder(final GitLabDuoGitCommandPayload from) {
        return new GitLabDuoGitCommandPayloadBuilder()
                .prompt(from.prompt());
    }

    public GitLabDuoGitCommandPayloadBuilder prompt(final String prompt) {
        this.prompt = prompt;
        return this;
    }

    public GitLabDuoGitCommandPayload build() {
        return new GitLabDuoGitCommandPayload(prompt);
    }
}
