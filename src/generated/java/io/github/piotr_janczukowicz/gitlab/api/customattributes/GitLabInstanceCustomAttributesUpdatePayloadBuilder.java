package io.github.piotr_janczukowicz.gitlab.api.customattributes;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabInstanceCustomAttributesUpdatePayloadBuilder {

    private String value;

    private GitLabInstanceCustomAttributesUpdatePayloadBuilder() {}

    public static GitLabInstanceCustomAttributesUpdatePayloadBuilder builder() {
        return new GitLabInstanceCustomAttributesUpdatePayloadBuilder();
    }

    public static GitLabInstanceCustomAttributesUpdatePayloadBuilder builder(final GitLabInstanceCustomAttributesUpdatePayload from) {
        return new GitLabInstanceCustomAttributesUpdatePayloadBuilder()
                .value(from.value());
    }

    public GitLabInstanceCustomAttributesUpdatePayloadBuilder value(final String value) {
        this.value = value;
        return this;
    }

    public GitLabInstanceCustomAttributesUpdatePayload build() {
        return new GitLabInstanceCustomAttributesUpdatePayload(value);
    }
}
