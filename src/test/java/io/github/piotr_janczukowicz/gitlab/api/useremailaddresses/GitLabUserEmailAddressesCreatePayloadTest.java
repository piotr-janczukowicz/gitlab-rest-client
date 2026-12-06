package io.github.piotr_janczukowicz.gitlab.api.useremailaddresses;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabUserEmailAddressesCreatePayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenEmailIsNull() {
        final GitLabUserEmailAddressesCreatePayloadBuilder builder =
                GitLabUserEmailAddressesCreatePayloadBuilder.builder(
                                UserEmailAddressesCatalogFixtures.userEmailAddressesCreatePayload())
                        .email(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("email");
    }
}
