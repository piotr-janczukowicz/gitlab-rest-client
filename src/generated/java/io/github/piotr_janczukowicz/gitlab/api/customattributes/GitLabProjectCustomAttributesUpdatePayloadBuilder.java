package io.github.piotr_janczukowicz.gitlab.api.customattributes;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectCustomAttributesUpdatePayloadBuilder {

    private String value;

    private GitLabProjectCustomAttributesUpdatePayloadBuilder() {}

    public static GitLabProjectCustomAttributesUpdatePayloadBuilder builder() {
        return new GitLabProjectCustomAttributesUpdatePayloadBuilder();
    }

    public static GitLabProjectCustomAttributesUpdatePayloadBuilder builder(final GitLabProjectCustomAttributesUpdatePayload from) {
        return new GitLabProjectCustomAttributesUpdatePayloadBuilder()
                .value(from.value());
    }

    public GitLabProjectCustomAttributesUpdatePayloadBuilder value(final String value) {
        this.value = value;
        return this;
    }

    public GitLabProjectCustomAttributesUpdatePayload build() {
        return new GitLabProjectCustomAttributesUpdatePayload(value);
    }
}
