package io.github.piotr_janczukowicz.gitlab.api.groups;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupUpdateSamlPayloadBuilder {

    private String externUid;

    private GitLabGroupUpdateSamlPayloadBuilder() {}

    public static GitLabGroupUpdateSamlPayloadBuilder builder() {
        return new GitLabGroupUpdateSamlPayloadBuilder();
    }

    public static GitLabGroupUpdateSamlPayloadBuilder builder(final GitLabGroupUpdateSamlPayload from) {
        return new GitLabGroupUpdateSamlPayloadBuilder()
                .externUid(from.externUid());
    }

    public GitLabGroupUpdateSamlPayloadBuilder externUid(final String externUid) {
        this.externUid = externUid;
        return this;
    }

    public GitLabGroupUpdateSamlPayload build() {
        return new GitLabGroupUpdateSamlPayload(externUid);
    }
}
