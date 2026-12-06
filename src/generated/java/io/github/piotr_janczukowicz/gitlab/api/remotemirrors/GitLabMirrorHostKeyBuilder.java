package io.github.piotr_janczukowicz.gitlab.api.remotemirrors;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabMirrorHostKeyBuilder {

    private String fingerprintSha256;

    private GitLabMirrorHostKeyBuilder() {}

    public static GitLabMirrorHostKeyBuilder builder() {
        return new GitLabMirrorHostKeyBuilder();
    }

    public static GitLabMirrorHostKeyBuilder builder(final GitLabMirrorHostKey from) {
        return new GitLabMirrorHostKeyBuilder()
                .fingerprintSha256(from.fingerprintSha256());
    }

    public GitLabMirrorHostKeyBuilder fingerprintSha256(final String fingerprintSha256) {
        this.fingerprintSha256 = fingerprintSha256;
        return this;
    }

    public GitLabMirrorHostKey build() {
        return new GitLabMirrorHostKey(fingerprintSha256);
    }
}
