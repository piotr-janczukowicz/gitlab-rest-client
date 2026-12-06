package io.github.piotr_janczukowicz.gitlab.api.keys;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabKeysCreateUsersGpgKeyPayloadBuilder {

    private String key;

    private GitLabKeysCreateUsersGpgKeyPayloadBuilder() {}

    public static GitLabKeysCreateUsersGpgKeyPayloadBuilder builder() {
        return new GitLabKeysCreateUsersGpgKeyPayloadBuilder();
    }

    public static GitLabKeysCreateUsersGpgKeyPayloadBuilder builder(final GitLabKeysCreateUsersGpgKeyPayload from) {
        return new GitLabKeysCreateUsersGpgKeyPayloadBuilder()
                .key(from.key());
    }

    public GitLabKeysCreateUsersGpgKeyPayloadBuilder key(final String key) {
        this.key = key;
        return this;
    }

    public GitLabKeysCreateUsersGpgKeyPayload build() {
        return new GitLabKeysCreateUsersGpgKeyPayload(key);
    }
}
