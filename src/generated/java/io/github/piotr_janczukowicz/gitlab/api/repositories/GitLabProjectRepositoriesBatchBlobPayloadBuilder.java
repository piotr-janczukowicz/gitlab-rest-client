package io.github.piotr_janczukowicz.gitlab.api.repositories;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabProjectRepositoriesBatchBlobPayloadBuilder {

    private List<GitLabProjectRepositoriesBatchBlobFile> files;

    private GitLabProjectRepositoriesBatchBlobPayloadBuilder() {}

    public static GitLabProjectRepositoriesBatchBlobPayloadBuilder builder() {
        return new GitLabProjectRepositoriesBatchBlobPayloadBuilder();
    }

    public static GitLabProjectRepositoriesBatchBlobPayloadBuilder builder(final GitLabProjectRepositoriesBatchBlobPayload from) {
        return new GitLabProjectRepositoriesBatchBlobPayloadBuilder()
                .files(from.files());
    }

    public GitLabProjectRepositoriesBatchBlobPayloadBuilder files(final List<GitLabProjectRepositoriesBatchBlobFile> files) {
        this.files = files;
        return this;
    }

    public GitLabProjectRepositoriesBatchBlobPayload build() {
        return new GitLabProjectRepositoriesBatchBlobPayload(files);
    }
}
