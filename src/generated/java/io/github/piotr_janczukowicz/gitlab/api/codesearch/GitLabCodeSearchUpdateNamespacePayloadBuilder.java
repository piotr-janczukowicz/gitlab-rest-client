package io.github.piotr_janczukowicz.gitlab.api.codesearch;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.json.OptionalNull;

@Generated
public final class GitLabCodeSearchUpdateNamespacePayloadBuilder {

    private OptionalNull<Integer> numberOfReplicasOverride;

    private GitLabCodeSearchUpdateNamespacePayloadBuilder() {}

    public static GitLabCodeSearchUpdateNamespacePayloadBuilder builder() {
        return new GitLabCodeSearchUpdateNamespacePayloadBuilder();
    }

    public static GitLabCodeSearchUpdateNamespacePayloadBuilder builder(final GitLabCodeSearchUpdateNamespacePayload from) {
        return new GitLabCodeSearchUpdateNamespacePayloadBuilder()
                .numberOfReplicasOverride(from.numberOfReplicasOverride());
    }

    public GitLabCodeSearchUpdateNamespacePayloadBuilder numberOfReplicasOverride(final OptionalNull<Integer> numberOfReplicasOverride) {
        this.numberOfReplicasOverride = numberOfReplicasOverride;
        return this;
    }

    public GitLabCodeSearchUpdateNamespacePayload build() {
        return new GitLabCodeSearchUpdateNamespacePayload(numberOfReplicasOverride);
    }
}
