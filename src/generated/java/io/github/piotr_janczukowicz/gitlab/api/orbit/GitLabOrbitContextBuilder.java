package io.github.piotr_janczukowicz.gitlab.api.orbit;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabOrbitContextBuilder {

    private String version;
    private List<GitLabOrbitContextEntity> entities;

    private GitLabOrbitContextBuilder() {}

    public static GitLabOrbitContextBuilder builder() {
        return new GitLabOrbitContextBuilder();
    }

    public static GitLabOrbitContextBuilder builder(final GitLabOrbitContext from) {
        return new GitLabOrbitContextBuilder()
                .version(from.version())
                .entities(from.entities());
    }

    public GitLabOrbitContextBuilder version(final String version) {
        this.version = version;
        return this;
    }

    public GitLabOrbitContextBuilder entities(final List<GitLabOrbitContextEntity> entities) {
        this.entities = entities;
        return this;
    }

    public GitLabOrbitContext build() {
        return new GitLabOrbitContext(version, entities);
    }
}
