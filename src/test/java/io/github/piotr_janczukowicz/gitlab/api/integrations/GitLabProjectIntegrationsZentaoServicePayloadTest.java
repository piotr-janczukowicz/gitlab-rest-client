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
class GitLabProjectIntegrationsZentaoServicePayloadTest {

    private static GitLabProjectIntegrationsZentaoServicePayloadBuilder valid() {
        return GitLabProjectIntegrationsZentaoServicePayloadBuilder.builder(
                IntegrationsCatalogFixtures.projectIntegrationsZentaoServicePayload());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("url", valid().url(null)),
                Arguments.of("apiToken", valid().apiToken(null)),
                Arguments.of("zentaoProductXid", valid().zentaoProductXid(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitLabProjectIntegrationsZentaoServicePayloadBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }

    @Test
    void toString_shouldMaskTheValue_whenApiTokenIsACredential() {
        final GitLabProjectIntegrationsZentaoServicePayload value =
                GitLabProjectIntegrationsZentaoServicePayloadBuilder.builder(
                                IntegrationsCatalogFixtures.projectIntegrationsZentaoServicePayload())
                        .apiToken("s3cr3t-pr0be")
                        .build();

        final String text = value.toString();

        assertSoftly(softly -> {
            softly.assertThat(text).contains("apiToken=<redacted>");
            softly.assertThat(text).doesNotContain("s3cr3t-pr0be");
            softly.assertThat(value.apiToken()).isEqualTo("s3cr3t-pr0be");
        });
    }
}
