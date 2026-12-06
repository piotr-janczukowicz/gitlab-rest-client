package io.github.piotr_janczukowicz.gitlab.api.externalstatuschecks;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabProjectExternalStatusChecksUpdatePayloadBuilder {

    private String name;
    private String sharedSecret;
    private String externalUrl;
    private List<Long> protectedBranchIds;

    private GitLabProjectExternalStatusChecksUpdatePayloadBuilder() {}

    public static GitLabProjectExternalStatusChecksUpdatePayloadBuilder builder() {
        return new GitLabProjectExternalStatusChecksUpdatePayloadBuilder();
    }

    public static GitLabProjectExternalStatusChecksUpdatePayloadBuilder builder(final GitLabProjectExternalStatusChecksUpdatePayload from) {
        return new GitLabProjectExternalStatusChecksUpdatePayloadBuilder()
                .name(from.name())
                .sharedSecret(from.sharedSecret())
                .externalUrl(from.externalUrl())
                .protectedBranchIds(from.protectedBranchIds());
    }

    public GitLabProjectExternalStatusChecksUpdatePayloadBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabProjectExternalStatusChecksUpdatePayloadBuilder sharedSecret(final String sharedSecret) {
        this.sharedSecret = sharedSecret;
        return this;
    }

    public GitLabProjectExternalStatusChecksUpdatePayloadBuilder externalUrl(final String externalUrl) {
        this.externalUrl = externalUrl;
        return this;
    }

    public GitLabProjectExternalStatusChecksUpdatePayloadBuilder protectedBranchIds(final List<Long> protectedBranchIds) {
        this.protectedBranchIds = protectedBranchIds;
        return this;
    }

    public GitLabProjectExternalStatusChecksUpdatePayload build() {
        return new GitLabProjectExternalStatusChecksUpdatePayload(name, sharedSecret, externalUrl, protectedBranchIds);
    }
}
