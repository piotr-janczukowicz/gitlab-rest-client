package io.github.piotr_janczukowicz.gitlab.api.customattributes;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupCustomAttributesUpdatePayloadBuilder {

    private String value;

    private GitLabGroupCustomAttributesUpdatePayloadBuilder() {}

    public static GitLabGroupCustomAttributesUpdatePayloadBuilder builder() {
        return new GitLabGroupCustomAttributesUpdatePayloadBuilder();
    }

    public static GitLabGroupCustomAttributesUpdatePayloadBuilder builder(final GitLabGroupCustomAttributesUpdatePayload from) {
        return new GitLabGroupCustomAttributesUpdatePayloadBuilder()
                .value(from.value());
    }

    public GitLabGroupCustomAttributesUpdatePayloadBuilder value(final String value) {
        this.value = value;
        return this;
    }

    public GitLabGroupCustomAttributesUpdatePayload build() {
        return new GitLabGroupCustomAttributesUpdatePayload(value);
    }
}
