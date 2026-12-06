package io.github.piotr_janczukowicz.gitlab.api.users;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitLabUsersCreditCardValidationPayloadTest {

    private static GitLabUsersCreditCardValidationPayloadBuilder valid() {
        return GitLabUsersCreditCardValidationPayloadBuilder.builder(
                UsersCatalogFixtures.usersCreditCardValidationPayload());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("creditCardValidatedAt", valid().creditCardValidatedAt(null)),
                Arguments.of("creditCardHolderName", valid().creditCardHolderName(null)),
                Arguments.of("creditCardMaskNumber", valid().creditCardMaskNumber(null)),
                Arguments.of("creditCardType", valid().creditCardType(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitLabUsersCreditCardValidationPayloadBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }
}
