package io.github.piotr_janczukowicz.gitlab.api.projectrelationsexport;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectRelationsExportCreatePayloadBuilder {

    private Boolean batched;

    private GitLabProjectRelationsExportCreatePayloadBuilder() {}

    public static GitLabProjectRelationsExportCreatePayloadBuilder builder() {
        return new GitLabProjectRelationsExportCreatePayloadBuilder();
    }

    public static GitLabProjectRelationsExportCreatePayloadBuilder builder(final GitLabProjectRelationsExportCreatePayload from) {
        return new GitLabProjectRelationsExportCreatePayloadBuilder()
                .batched(from.batched());
    }

    public GitLabProjectRelationsExportCreatePayloadBuilder batched(final Boolean batched) {
        this.batched = batched;
        return this;
    }

    public GitLabProjectRelationsExportCreatePayload build() {
        return new GitLabProjectRelationsExportCreatePayload(batched);
    }
}
