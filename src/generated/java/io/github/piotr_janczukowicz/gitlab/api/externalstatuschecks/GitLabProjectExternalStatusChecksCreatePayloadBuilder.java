package io.github.piotr_janczukowicz.gitlab.api.externalstatuschecks;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabProjectExternalStatusChecksCreatePayloadBuilder {

    private String name;
    private String sharedSecret;
    private String externalUrl;
    private List<Long> protectedBranchIds;

    private GitLabProjectExternalStatusChecksCreatePayloadBuilder() {}

    public static GitLabProjectExternalStatusChecksCreatePayloadBuilder builder() {
        return new GitLabProjectExternalStatusChecksCreatePayloadBuilder();
    }

    public static GitLabProjectExternalStatusChecksCreatePayloadBuilder builder(final GitLabProjectExternalStatusChecksCreatePayload from) {
        return new GitLabProjectExternalStatusChecksCreatePayloadBuilder()
                .name(from.name())
                .sharedSecret(from.sharedSecret())
                .externalUrl(from.externalUrl())
                .protectedBranchIds(from.protectedBranchIds());
    }

    public GitLabProjectExternalStatusChecksCreatePayloadBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabProjectExternalStatusChecksCreatePayloadBuilder sharedSecret(final String sharedSecret) {
        this.sharedSecret = sharedSecret;
        return this;
    }

    public GitLabProjectExternalStatusChecksCreatePayloadBuilder externalUrl(final String externalUrl) {
        this.externalUrl = externalUrl;
        return this;
    }

    public GitLabProjectExternalStatusChecksCreatePayloadBuilder protectedBranchIds(final List<Long> protectedBranchIds) {
        this.protectedBranchIds = protectedBranchIds;
        return this;
    }

    public GitLabProjectExternalStatusChecksCreatePayload build() {
        return new GitLabProjectExternalStatusChecksCreatePayload(name, sharedSecret, externalUrl, protectedBranchIds);
    }
}
