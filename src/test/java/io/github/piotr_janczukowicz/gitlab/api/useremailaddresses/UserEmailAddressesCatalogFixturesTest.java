package io.github.piotr_janczukowicz.gitlab.api.useremailaddresses;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class UserEmailAddressesCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenUserEmailAddressesCreatePayloadIsCopied() {
        final GitLabUserEmailAddressesCreatePayload fixture =
                UserEmailAddressesCatalogFixtures.userEmailAddressesCreatePayload();

        assertThat(GitLabUserEmailAddressesCreatePayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }
}
