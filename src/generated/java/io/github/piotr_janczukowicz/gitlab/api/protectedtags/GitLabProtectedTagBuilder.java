package io.github.piotr_janczukowicz.gitlab.api.protectedtags;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabProtectedRefAccess;
import java.util.List;

@Generated
public final class GitLabProtectedTagBuilder {

    private String name;
    private List<GitLabProtectedRefAccess> createAccessLevels;

    private GitLabProtectedTagBuilder() {}

    public static GitLabProtectedTagBuilder builder() {
        return new GitLabProtectedTagBuilder();
    }

    public static GitLabProtectedTagBuilder builder(final GitLabProtectedTag from) {
        return new GitLabProtectedTagBuilder()
                .name(from.name())
                .createAccessLevels(from.createAccessLevels());
    }

    public GitLabProtectedTagBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabProtectedTagBuilder createAccessLevels(final List<GitLabProtectedRefAccess> createAccessLevels) {
        this.createAccessLevels = createAccessLevels;
        return this;
    }

    public GitLabProtectedTag build() {
        return new GitLabProtectedTag(name, createAccessLevels);
    }
}
