package io.github.piotr_janczukowicz.gitlab.api.glql;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGlqlCreatePayloadBuilder {

    private String glqlYaml;
    private String after;

    private GitLabGlqlCreatePayloadBuilder() {}

    public static GitLabGlqlCreatePayloadBuilder builder() {
        return new GitLabGlqlCreatePayloadBuilder();
    }

    public static GitLabGlqlCreatePayloadBuilder builder(final GitLabGlqlCreatePayload from) {
        return new GitLabGlqlCreatePayloadBuilder()
                .glqlYaml(from.glqlYaml())
                .after(from.after());
    }

    public GitLabGlqlCreatePayloadBuilder glqlYaml(final String glqlYaml) {
        this.glqlYaml = glqlYaml;
        return this;
    }

    public GitLabGlqlCreatePayloadBuilder after(final String after) {
        this.after = after;
        return this;
    }

    public GitLabGlqlCreatePayload build() {
        return new GitLabGlqlCreatePayload(glqlYaml, after);
    }
}
