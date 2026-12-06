package io.github.piotr_janczukowicz.gitlab.api.rollouts;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabRolloutsCreateChannelTokenTest {

    @Test
    void constructor_shouldRefuseNull_whenChannelNameIsNull() {
        final GitLabRolloutsCreateChannelTokenBuilder builder = GitLabRolloutsCreateChannelTokenBuilder.builder(
                        RolloutsCatalogFixtures.rolloutsCreateChannelToken())
                .channelName(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("channelName");
    }

    @Test
    void constructor_shouldRefuse_whenChannelNameIsTooLong() {
        final GitLabRolloutsCreateChannelTokenBuilder builder = GitLabRolloutsCreateChannelTokenBuilder.builder(
                        RolloutsCatalogFixtures.rolloutsCreateChannelToken())
                .channelName("x".repeat(256));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenChannelNameHasTheMaximumLength() {
        final GitLabRolloutsCreateChannelTokenBuilder builder = GitLabRolloutsCreateChannelTokenBuilder.builder(
                        RolloutsCatalogFixtures.rolloutsCreateChannelToken())
                .channelName("x".repeat(255));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuseNull_whenTokenIsNull() {
        final GitLabRolloutsCreateChannelTokenBuilder builder = GitLabRolloutsCreateChannelTokenBuilder.builder(
                        RolloutsCatalogFixtures.rolloutsCreateChannelToken())
                .token(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("token");
    }

    @Test
    void constructor_shouldRefuse_whenTokenIsTooLong() {
        final GitLabRolloutsCreateChannelTokenBuilder builder = GitLabRolloutsCreateChannelTokenBuilder.builder(
                        RolloutsCatalogFixtures.rolloutsCreateChannelToken())
                .token("x".repeat(4097));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenTokenHasTheMaximumLength() {
        final GitLabRolloutsCreateChannelTokenBuilder builder = GitLabRolloutsCreateChannelTokenBuilder.builder(
                        RolloutsCatalogFixtures.rolloutsCreateChannelToken())
                .token("x".repeat(4096));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void toString_shouldMaskTheValue_whenTokenIsACredential() {
        final GitLabRolloutsCreateChannelToken value = GitLabRolloutsCreateChannelTokenBuilder.builder(
                        RolloutsCatalogFixtures.rolloutsCreateChannelToken())
                .token("s3cr3t-pr0be")
                .build();

        final String text = value.toString();

        assertSoftly(softly -> {
            softly.assertThat(text).contains("token=<redacted>");
            softly.assertThat(text).doesNotContain("s3cr3t-pr0be");
            softly.assertThat(value.token()).isEqualTo("s3cr3t-pr0be");
        });
    }
}
