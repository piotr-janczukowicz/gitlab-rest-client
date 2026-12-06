package io.github.piotr_janczukowicz.gitlab.api.groupintegrations;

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
class GitLabGroupIntegrationsDiffblueCoverPayloadTest {

    private static GitLabGroupIntegrationsDiffblueCoverPayloadBuilder valid() {
        return GitLabGroupIntegrationsDiffblueCoverPayloadBuilder.builder(
                GroupIntegrationsCatalogFixtures.groupIntegrationsDiffblueCoverPayload());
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
            final String component, final GitLabGroupIntegrationsDiffblueCoverPayloadBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }

    @Test
    void toString_shouldMaskTheValue_whenDiffblueAccessTokenSecretIsACredential() {
        final GitLabGroupIntegrationsDiffblueCoverPayload value =
                GitLabGroupIntegrationsDiffblueCoverPayloadBuilder.builder(
                                GroupIntegrationsCatalogFixtures.groupIntegrationsDiffblueCoverPayload())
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
