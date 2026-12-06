package io.github.piotr_janczukowicz.gitlab.api.accesstokens;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.client.GitLabCaller;
import io.github.piotr_janczukowicz.util.LazyValue;

public final class GitLabAccessTokensApi {

    private final LazyValue<GitLabGroupAccessTokensApi> group;
    private final LazyValue<GitLabProjectAccessTokensApi> project;

    public GitLabAccessTokensApi(final GitLabCaller caller) {
        requireNonNull(caller, "caller");
        this.group = new LazyValue<>(() -> new GitLabGroupAccessTokensApi(caller));
        this.project = new LazyValue<>(() -> new GitLabProjectAccessTokensApi(caller));
    }

    public GitLabGroupAccessTokensApi group() {
        return group.get();
    }

    public GitLabProjectAccessTokensApi project() {
        return project.get();
    }
}
