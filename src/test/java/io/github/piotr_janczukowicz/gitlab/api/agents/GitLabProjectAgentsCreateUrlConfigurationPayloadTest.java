package io.github.piotr_janczukowicz.gitlab.api.agents;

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
class GitLabProjectAgentsCreateUrlConfigurationPayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenUrlIsNull() {
        final GitLabProjectAgentsCreateUrlConfigurationPayloadBuilder builder =
                GitLabProjectAgentsCreateUrlConfigurationPayloadBuilder.builder(
                                AgentsCatalogFixtures.projectAgentsCreateUrlConfigurationPayload())
                        .url(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("url");
    }

    private static GitLabProjectAgentsCreateUrlConfigurationPayloadBuilder valid() {
        return GitLabProjectAgentsCreateUrlConfigurationPayloadBuilder.builder(
                AgentsCatalogFixtures.projectAgentsCreateUrlConfigurationPayload());
    }

    private static Stream<Arguments> unmetRequirements() {
        return Stream.of(
                Arguments.of(
                        "client cert is missing from client cert client key",
                        valid().clientCert(null).clientKey("item"),
                        "clientCert and clientKey must both be given or both be null"),
                Arguments.of(
                        "client key is missing from client cert client key",
                        valid().clientCert("item").clientKey(null),
                        "clientCert and clientKey must both be given or both be null"));
    }

    @MethodSource("unmetRequirements")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuse_whenARequirementIsNotMet(
            final String name,
            final GitLabProjectAgentsCreateUrlConfigurationPayloadBuilder builder,
            final String message) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessage(message);
    }

    private static Stream<Arguments> metRequirements() {
        return Stream.of(
                Arguments.of(
                        "none of client cert client key is given",
                        valid().clientCert(null).clientKey(null)),
                Arguments.of(
                        "client cert client key are given",
                        valid().clientCert("item").clientKey("item")));
    }

    @MethodSource("metRequirements")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldAccept_whenRequirementsAreMet(
            final String name, final GitLabProjectAgentsCreateUrlConfigurationPayloadBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void toString_shouldMaskTheValue_whenClientKeyIsACredential() {
        final GitLabProjectAgentsCreateUrlConfigurationPayload value =
                GitLabProjectAgentsCreateUrlConfigurationPayloadBuilder.builder(
                                AgentsCatalogFixtures.projectAgentsCreateUrlConfigurationPayload())
                        .clientKey("s3cr3t-pr0be")
                        .build();

        final String text = value.toString();

        assertSoftly(softly -> {
            softly.assertThat(text).contains("clientKey=<redacted>");
            softly.assertThat(text).doesNotContain("s3cr3t-pr0be");
            softly.assertThat(value.clientKey()).isEqualTo("s3cr3t-pr0be");
        });
    }
}
