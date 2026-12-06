package io.github.piotr_janczukowicz.gitlab.api.gitlabduochatcompletions;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitLabDuoChatCompletionsCreatePayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenContentIsNull() {
        final GitLabDuoChatCompletionsCreatePayloadBuilder builder =
                GitLabDuoChatCompletionsCreatePayloadBuilder.builder(
                                DuoChatCompletionsCatalogFixtures.duoChatCompletionsCreatePayload())
                        .content(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("content");
    }

    @Test
    void constructor_shouldRefuse_whenContentIsTooShort() {
        final GitLabDuoChatCompletionsCreatePayloadBuilder builder =
                GitLabDuoChatCompletionsCreatePayloadBuilder.builder(
                                DuoChatCompletionsCatalogFixtures.duoChatCompletionsCreatePayload())
                        .content("");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenContentHasTheMinimumLength() {
        final GitLabDuoChatCompletionsCreatePayloadBuilder builder =
                GitLabDuoChatCompletionsCreatePayloadBuilder.builder(
                                DuoChatCompletionsCatalogFixtures.duoChatCompletionsCreatePayload())
                        .content("x".repeat(1));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenContentIsTooLong() {
        final GitLabDuoChatCompletionsCreatePayloadBuilder builder =
                GitLabDuoChatCompletionsCreatePayloadBuilder.builder(
                                DuoChatCompletionsCatalogFixtures.duoChatCompletionsCreatePayload())
                        .content("x".repeat(1001));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenContentHasTheMaximumLength() {
        final GitLabDuoChatCompletionsCreatePayloadBuilder builder =
                GitLabDuoChatCompletionsCreatePayloadBuilder.builder(
                                DuoChatCompletionsCatalogFixtures.duoChatCompletionsCreatePayload())
                        .content("x".repeat(1000));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenRefererUrlIsTooLong() {
        final GitLabDuoChatCompletionsCreatePayloadBuilder builder =
                GitLabDuoChatCompletionsCreatePayloadBuilder.builder(
                                DuoChatCompletionsCatalogFixtures.duoChatCompletionsCreatePayload())
                        .refererUrl("x".repeat(1001));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenRefererUrlHasTheMaximumLength() {
        final GitLabDuoChatCompletionsCreatePayloadBuilder builder =
                GitLabDuoChatCompletionsCreatePayloadBuilder.builder(
                                DuoChatCompletionsCatalogFixtures.duoChatCompletionsCreatePayload())
                        .refererUrl("x".repeat(1000));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenClientSubscriptionIdIsTooLong() {
        final GitLabDuoChatCompletionsCreatePayloadBuilder builder =
                GitLabDuoChatCompletionsCreatePayloadBuilder.builder(
                                DuoChatCompletionsCatalogFixtures.duoChatCompletionsCreatePayload())
                        .clientSubscriptionId("x".repeat(501));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenClientSubscriptionIdHasTheMaximumLength() {
        final GitLabDuoChatCompletionsCreatePayloadBuilder builder =
                GitLabDuoChatCompletionsCreatePayloadBuilder.builder(
                                DuoChatCompletionsCatalogFixtures.duoChatCompletionsCreatePayload())
                        .clientSubscriptionId("x".repeat(500));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldCopyAdditionalContext_whenSourceChanges() {
        final List<GitLabDuoChatCompletionsCreateAdditionalContext> source =
                new ArrayList<>(List.of(DuoChatCompletionsCatalogFixtures.duoChatCompletionsCreateAdditionalContext()));
        final GitLabDuoChatCompletionsCreatePayload value = GitLabDuoChatCompletionsCreatePayloadBuilder.builder(
                        DuoChatCompletionsCatalogFixtures.duoChatCompletionsCreatePayload())
                .additionalContext(source)
                .build();

        source.clear();

        assertThat(value.additionalContext())
                .isEqualTo(List.of(DuoChatCompletionsCatalogFixtures.duoChatCompletionsCreateAdditionalContext()));
    }

    @Test
    void constructor_shouldRefuse_whenProjectIdIsMissingAndResourceTypeIsCommit() {
        final GitLabDuoChatCompletionsCreatePayloadBuilder builder =
                GitLabDuoChatCompletionsCreatePayloadBuilder.builder(
                                DuoChatCompletionsCatalogFixtures.duoChatCompletionsCreatePayload())
                        .resourceType(GitLabDuoChatCompletionsCreateResourceType.COMMIT)
                        .projectId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("projectId is required when resourceType is commit");
    }

    private static GitLabDuoChatCompletionsCreatePayloadBuilder valid() {
        return GitLabDuoChatCompletionsCreatePayloadBuilder.builder(
                DuoChatCompletionsCatalogFixtures.duoChatCompletionsCreatePayload());
    }

    private static Stream<Arguments> metRequirements() {
        return Stream.of(
                Arguments.of(
                        "project id is given and resource type is commit",
                        valid().resourceType(GitLabDuoChatCompletionsCreateResourceType.COMMIT)
                                .projectId(3_000_000_000L)),
                Arguments.of(
                        "project id is missing and resource type is another value",
                        valid().resourceType(GitLabDuoChatCompletionsCreateResourceType.ISSUE)
                                .projectId(null)),
                Arguments.of(
                        "project id is missing and resource type is null",
                        valid().resourceType(null).projectId(null)));
    }

    @MethodSource("metRequirements")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldAccept_whenRequirementsAreMet(
            final String name, final GitLabDuoChatCompletionsCreatePayloadBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }
}
