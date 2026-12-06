package io.github.piotr_janczukowicz.gitlab.api.protectedtags;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabProtectedRefAccessLevel;
import java.util.List;
import java.util.Map;

@Generated
public final class GitLabProjectProtectedTagsCreatePayloadBuilder {

    private String name;
    private GitLabProtectedRefAccessLevel createAccessLevel;
    private List<Map<String, Object>> allowedToCreate;

    private GitLabProjectProtectedTagsCreatePayloadBuilder() {}

    public static GitLabProjectProtectedTagsCreatePayloadBuilder builder() {
        return new GitLabProjectProtectedTagsCreatePayloadBuilder();
    }

    public static GitLabProjectProtectedTagsCreatePayloadBuilder builder(final GitLabProjectProtectedTagsCreatePayload from) {
        return new GitLabProjectProtectedTagsCreatePayloadBuilder()
                .name(from.name())
                .createAccessLevel(from.createAccessLevel())
                .allowedToCreate(from.allowedToCreate());
    }

    public GitLabProjectProtectedTagsCreatePayloadBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabProjectProtectedTagsCreatePayloadBuilder createAccessLevel(final GitLabProtectedRefAccessLevel createAccessLevel) {
        this.createAccessLevel = createAccessLevel;
        return this;
    }

    public GitLabProjectProtectedTagsCreatePayloadBuilder allowedToCreate(final List<Map<String, Object>> allowedToCreate) {
        this.allowedToCreate = allowedToCreate;
        return this;
    }

    public GitLabProjectProtectedTagsCreatePayload build() {
        return new GitLabProjectProtectedTagsCreatePayload(name, createAccessLevel, allowedToCreate);
    }
}
