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
class GitLabProjectIntegrationsPushoverServicePayloadTest {

    private static GitLabProjectIntegrationsPushoverServicePayloadBuilder valid() {
        return GitLabProjectIntegrationsPushoverServicePayloadBuilder.builder(
                IntegrationsCatalogFixtures.projectIntegrationsPushoverServicePayload());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("apiKey", valid().apiKey(null)),
                Arguments.of("userKey", valid().userKey(null)),
                Arguments.of("priority", valid().priority(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitLabProjectIntegrationsPushoverServicePayloadBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }

    @Test
    void toString_shouldMaskTheValue_whenApiKeyIsACredential() {
        final GitLabProjectIntegrationsPushoverServicePayload value =
                GitLabProjectIntegrationsPushoverServicePayloadBuilder.builder(
                                IntegrationsCatalogFixtures.projectIntegrationsPushoverServicePayload())
                        .apiKey("s3cr3t-pr0be")
                        .build();

        final String text = value.toString();

        assertSoftly(softly -> {
            softly.assertThat(text).contains("apiKey=<redacted>");
            softly.assertThat(text).doesNotContain("s3cr3t-pr0be");
            softly.assertThat(value.apiKey()).isEqualTo("s3cr3t-pr0be");
        });
    }
}
