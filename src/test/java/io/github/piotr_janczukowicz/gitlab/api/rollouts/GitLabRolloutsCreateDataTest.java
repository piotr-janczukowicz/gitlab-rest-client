package io.github.piotr_janczukowicz.gitlab.api.rollouts;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabRolloutsCreateDataTest {

    @Test
    void constructor_shouldCopyPosition_whenSourceChanges() {
        final List<Integer> source = new ArrayList<>(List.of(1));
        final GitLabRolloutsCreateData value = GitLabRolloutsCreateDataBuilder.builder(
                        RolloutsCatalogFixtures.rolloutsCreateData())
                .position(source)
                .build();

        source.clear();

        assertThat(value.position()).isEqualTo(List.of(1));
    }

    @Test
    void constructor_shouldRefuse_whenStageNameIsTooLong() {
        final GitLabRolloutsCreateDataBuilder builder = GitLabRolloutsCreateDataBuilder.builder(
                        RolloutsCatalogFixtures.rolloutsCreateData())
                .stageName("x".repeat(256));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenStageNameHasTheMaximumLength() {
        final GitLabRolloutsCreateDataBuilder builder = GitLabRolloutsCreateDataBuilder.builder(
                        RolloutsCatalogFixtures.rolloutsCreateData())
                .stageName("x".repeat(255));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenEnvironmentIsTooLong() {
        final GitLabRolloutsCreateDataBuilder builder = GitLabRolloutsCreateDataBuilder.builder(
                        RolloutsCatalogFixtures.rolloutsCreateData())
                .environment("x".repeat(256));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenEnvironmentHasTheMaximumLength() {
        final GitLabRolloutsCreateDataBuilder builder = GitLabRolloutsCreateDataBuilder.builder(
                        RolloutsCatalogFixtures.rolloutsCreateData())
                .environment("x".repeat(255));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenStepTypeIsTooLong() {
        final GitLabRolloutsCreateDataBuilder builder = GitLabRolloutsCreateDataBuilder.builder(
                        RolloutsCatalogFixtures.rolloutsCreateData())
                .stepType("x".repeat(256));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenStepTypeHasTheMaximumLength() {
        final GitLabRolloutsCreateDataBuilder builder = GitLabRolloutsCreateDataBuilder.builder(
                        RolloutsCatalogFixtures.rolloutsCreateData())
                .stepType("x".repeat(255));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenServiceIsTooLong() {
        final GitLabRolloutsCreateDataBuilder builder = GitLabRolloutsCreateDataBuilder.builder(
                        RolloutsCatalogFixtures.rolloutsCreateData())
                .service("x".repeat(256));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenServiceHasTheMaximumLength() {
        final GitLabRolloutsCreateDataBuilder builder = GitLabRolloutsCreateDataBuilder.builder(
                        RolloutsCatalogFixtures.rolloutsCreateData())
                .service("x".repeat(255));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenErrorIsTooLong() {
        final GitLabRolloutsCreateDataBuilder builder = GitLabRolloutsCreateDataBuilder.builder(
                        RolloutsCatalogFixtures.rolloutsCreateData())
                .error("x".repeat(2001));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenErrorHasTheMaximumLength() {
        final GitLabRolloutsCreateDataBuilder builder = GitLabRolloutsCreateDataBuilder.builder(
                        RolloutsCatalogFixtures.rolloutsCreateData())
                .error("x".repeat(2000));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenReasonIsTooLong() {
        final GitLabRolloutsCreateDataBuilder builder = GitLabRolloutsCreateDataBuilder.builder(
                        RolloutsCatalogFixtures.rolloutsCreateData())
                .reason("x".repeat(2001));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenReasonHasTheMaximumLength() {
        final GitLabRolloutsCreateDataBuilder builder = GitLabRolloutsCreateDataBuilder.builder(
                        RolloutsCatalogFixtures.rolloutsCreateData())
                .reason("x".repeat(2000));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenReplyIsTooLong() {
        final GitLabRolloutsCreateDataBuilder builder = GitLabRolloutsCreateDataBuilder.builder(
                        RolloutsCatalogFixtures.rolloutsCreateData())
                .reply("x".repeat(256));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenReplyHasTheMaximumLength() {
        final GitLabRolloutsCreateDataBuilder builder = GitLabRolloutsCreateDataBuilder.builder(
                        RolloutsCatalogFixtures.rolloutsCreateData())
                .reply("x".repeat(255));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }
}
