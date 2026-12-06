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
class GitLabGroupIntegrationsZentaoPayloadTest {

    private static GitLabGroupIntegrationsZentaoPayloadBuilder valid() {
        return GitLabGroupIntegrationsZentaoPayloadBuilder.builder(
                GroupIntegrationsCatalogFixtures.groupIntegrationsZentaoPayload());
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
            final String component, final GitLabGroupIntegrationsZentaoPayloadBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }

    @Test
    void toString_shouldMaskTheValue_whenApiTokenIsACredential() {
        final GitLabGroupIntegrationsZentaoPayload value = GitLabGroupIntegrationsZentaoPayloadBuilder.builder(
                        GroupIntegrationsCatalogFixtures.groupIntegrationsZentaoPayload())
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
