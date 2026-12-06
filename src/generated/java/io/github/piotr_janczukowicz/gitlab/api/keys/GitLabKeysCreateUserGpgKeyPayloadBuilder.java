package io.github.piotr_janczukowicz.gitlab.api.keys;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabKeysCreateUserGpgKeyPayloadBuilder {

    private String key;

    private GitLabKeysCreateUserGpgKeyPayloadBuilder() {}

    public static GitLabKeysCreateUserGpgKeyPayloadBuilder builder() {
        return new GitLabKeysCreateUserGpgKeyPayloadBuilder();
    }

    public static GitLabKeysCreateUserGpgKeyPayloadBuilder builder(final GitLabKeysCreateUserGpgKeyPayload from) {
        return new GitLabKeysCreateUserGpgKeyPayloadBuilder()
                .key(from.key());
    }

    public GitLabKeysCreateUserGpgKeyPayloadBuilder key(final String key) {
        this.key = key;
        return this;
    }

    public GitLabKeysCreateUserGpgKeyPayload build() {
        return new GitLabKeysCreateUserGpgKeyPayload(key);
    }
}
