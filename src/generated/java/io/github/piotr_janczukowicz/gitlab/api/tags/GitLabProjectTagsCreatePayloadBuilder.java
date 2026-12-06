package io.github.piotr_janczukowicz.gitlab.api.tags;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectTagsCreatePayloadBuilder {

    private String tagName;
    private String ref;
    private String message;

    private GitLabProjectTagsCreatePayloadBuilder() {}

    public static GitLabProjectTagsCreatePayloadBuilder builder() {
        return new GitLabProjectTagsCreatePayloadBuilder();
    }

    public static GitLabProjectTagsCreatePayloadBuilder builder(final GitLabProjectTagsCreatePayload from) {
        return new GitLabProjectTagsCreatePayloadBuilder()
                .tagName(from.tagName())
                .ref(from.ref())
                .message(from.message());
    }

    public GitLabProjectTagsCreatePayloadBuilder tagName(final String tagName) {
        this.tagName = tagName;
        return this;
    }

    public GitLabProjectTagsCreatePayloadBuilder ref(final String ref) {
        this.ref = ref;
        return this;
    }

    public GitLabProjectTagsCreatePayloadBuilder message(final String message) {
        this.message = message;
        return this;
    }

    public GitLabProjectTagsCreatePayload build() {
        return new GitLabProjectTagsCreatePayload(tagName, ref, message);
    }
}
