package io.github.piotr_janczukowicz.gitlab.api.users;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabUsersCreateEmailPayloadBuilder {

    private String email;
    private Boolean skipConfirmation;

    private GitLabUsersCreateEmailPayloadBuilder() {}

    public static GitLabUsersCreateEmailPayloadBuilder builder() {
        return new GitLabUsersCreateEmailPayloadBuilder();
    }

    public static GitLabUsersCreateEmailPayloadBuilder builder(final GitLabUsersCreateEmailPayload from) {
        return new GitLabUsersCreateEmailPayloadBuilder()
                .email(from.email())
                .skipConfirmation(from.skipConfirmation());
    }

    public GitLabUsersCreateEmailPayloadBuilder email(final String email) {
        this.email = email;
        return this;
    }

    public GitLabUsersCreateEmailPayloadBuilder skipConfirmation(final Boolean skipConfirmation) {
        this.skipConfirmation = skipConfirmation;
        return this;
    }

    public GitLabUsersCreateEmailPayload build() {
        return new GitLabUsersCreateEmailPayload(email, skipConfirmation);
    }
}
