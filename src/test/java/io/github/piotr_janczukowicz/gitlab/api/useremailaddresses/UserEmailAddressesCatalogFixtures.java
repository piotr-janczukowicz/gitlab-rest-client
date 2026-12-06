package io.github.piotr_janczukowicz.gitlab.api.useremailaddresses;

public final class UserEmailAddressesCatalogFixtures {

    private UserEmailAddressesCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitLabUserEmailAddressesCreatePayload userEmailAddressesCreatePayload() {
        return GitLabUserEmailAddressesCreatePayloadBuilder.builder()
                .email("email")
                .build();
    }
}
