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
class GitLabProjectIntegrationsDiffblueCoverServicePayloadTest {

    private static GitLabProjectIntegrationsDiffblueCoverServicePayloadBuilder valid() {
        return GitLabProjectIntegrationsDiffblueCoverServicePayloadBuilder.builder(
                IntegrationsCatalogFixtures.projectIntegrationsDiffblueCoverServicePayload());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("diffblueLicenseKey", valid().diffblueLicenseKey(null)),
                Arguments.of("diffblueAccessTokenName", valid().diffblueAccessTokenName(null)),
                Arguments.of("diffblueAccessTokenSecret", valid().diffblueAccessTokenSecret(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitLabProjectIntegrationsDiffblueCoverServicePayloadBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }

    @Test
    void toString_shouldMaskTheValue_whenDiffblueAccessTokenSecretIsACredential() {
        final GitLabProjectIntegrationsDiffblueCoverServicePayload value =
                GitLabProjectIntegrationsDiffblueCoverServicePayloadBuilder.builder(
                                IntegrationsCatalogFixtures.projectIntegrationsDiffblueCoverServicePayload())
                        .diffblueAccessTokenSecret("s3cr3t-pr0be")
                        .build();

        final String text = value.toString();

        assertSoftly(softly -> {
            softly.assertThat(text).contains("diffblueAccessTokenSecret=<redacted>");
            softly.assertThat(text).doesNotContain("s3cr3t-pr0be");
            softly.assertThat(value.diffblueAccessTokenSecret()).isEqualTo("s3cr3t-pr0be");
        });
    }
}
