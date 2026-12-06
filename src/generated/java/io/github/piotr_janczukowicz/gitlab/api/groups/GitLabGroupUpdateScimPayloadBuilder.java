package io.github.piotr_janczukowicz.gitlab.api.groups;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupUpdateScimPayloadBuilder {

    private String externUid;

    private GitLabGroupUpdateScimPayloadBuilder() {}

    public static GitLabGroupUpdateScimPayloadBuilder builder() {
        return new GitLabGroupUpdateScimPayloadBuilder();
    }

    public static GitLabGroupUpdateScimPayloadBuilder builder(final GitLabGroupUpdateScimPayload from) {
        return new GitLabGroupUpdateScimPayloadBuilder()
                .externUid(from.externUid());
    }

    public GitLabGroupUpdateScimPayloadBuilder externUid(final String externUid) {
        this.externUid = externUid;
        return this;
    }

    public GitLabGroupUpdateScimPayload build() {
        return new GitLabGroupUpdateScimPayload(externUid);
    }
}
