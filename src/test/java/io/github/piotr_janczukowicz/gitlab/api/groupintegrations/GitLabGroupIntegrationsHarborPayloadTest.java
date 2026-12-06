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
class GitLabGroupIntegrationsHarborPayloadTest {

    private static GitLabGroupIntegrationsHarborPayloadBuilder valid() {
        return GitLabGroupIntegrationsHarborPayloadBuilder.builder(
                GroupIntegrationsCatalogFixtures.groupIntegrationsHarborPayload());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("url", valid().url(null)),
                Arguments.of("projectName", valid().projectName(null)),
                Arguments.of("username", valid().username(null)),
                Arguments.of("password", valid().password(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitLabGroupIntegrationsHarborPayloadBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }

    @Test
    void toString_shouldMaskTheValue_whenPasswordIsACredential() {
        final GitLabGroupIntegrationsHarborPayload value = GitLabGroupIntegrationsHarborPayloadBuilder.builder(
                        GroupIntegrationsCatalogFixtures.groupIntegrationsHarborPayload())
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
