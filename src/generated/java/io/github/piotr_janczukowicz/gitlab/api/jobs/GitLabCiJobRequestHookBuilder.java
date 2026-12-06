package io.github.piotr_janczukowicz.gitlab.api.jobs;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabCiJobRequestHookBuilder {

    private String name;
    private List<String> script;

    private GitLabCiJobRequestHookBuilder() {}

    public static GitLabCiJobRequestHookBuilder builder() {
        return new GitLabCiJobRequestHookBuilder();
    }

    public static GitLabCiJobRequestHookBuilder builder(final GitLabCiJobRequestHook from) {
        return new GitLabCiJobRequestHookBuilder()
                .name(from.name())
                .script(from.script());
    }

    public GitLabCiJobRequestHookBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabCiJobRequestHookBuilder script(final List<String> script) {
        this.script = script;
        return this;
    }

    public GitLabCiJobRequestHook build() {
        return new GitLabCiJobRequestHook(name, script);
    }
}
