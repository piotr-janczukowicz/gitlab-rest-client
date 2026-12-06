package io.github.piotr_janczukowicz.gitlab.api.useremailaddresses;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabUserEmailAddressesCreatePayloadBuilder {

    private String email;

    private GitLabUserEmailAddressesCreatePayloadBuilder() {}

    public static GitLabUserEmailAddressesCreatePayloadBuilder builder() {
        return new GitLabUserEmailAddressesCreatePayloadBuilder();
    }

    public static GitLabUserEmailAddressesCreatePayloadBuilder builder(final GitLabUserEmailAddressesCreatePayload from) {
        return new GitLabUserEmailAddressesCreatePayloadBuilder()
                .email(from.email());
    }

    public GitLabUserEmailAddressesCreatePayloadBuilder email(final String email) {
        this.email = email;
        return this;
    }

    public GitLabUserEmailAddressesCreatePayload build() {
        return new GitLabUserEmailAddressesCreatePayload(email);
    }
}
