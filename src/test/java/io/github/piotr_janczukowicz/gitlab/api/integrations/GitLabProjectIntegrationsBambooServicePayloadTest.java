package io.github.piotr_janczukowicz.gitlab.api.integrations;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitLabProjectIntegrationsBambooServicePayloadTest {

    private static GitLabProjectIntegrationsBambooServicePayloadBuilder valid() {
        return GitLabProjectIntegrationsBambooServicePayloadBuilder.builder(
                IntegrationsCatalogFixtures.projectIntegrationsBambooServicePayload());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("bambooUrl", valid().bambooUrl(null)),
                Arguments.of("buildKey", valid().buildKey(null)),
                Arguments.of("username", valid().username(null)),
                Arguments.of("password", valid().password(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitLabProjectIntegrationsBambooServicePayloadBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }

    @Test
    void toString_shouldMaskTheValue_whenPasswordIsACredential() {
        final GitLabProjectIntegrationsBambooServicePayload value =
                GitLabProjectIntegrationsBambooServicePayloadBuilder.builder(
                                IntegrationsCatalogFixtures.projectIntegrationsBambooServicePayload())
                        .password("s3cr3t-pr0be")
                        .build();

        final String text = value.toString();

        assertSoftly(softly -> {
            softly.assertThat(text).contains("password=<redacted>");
            softly.assertThat(text).doesNotContain("s3cr3t-pr0be");
            softly.assertThat(value.password()).isEqualTo("s3cr3t-pr0be");
        });
    }
}
