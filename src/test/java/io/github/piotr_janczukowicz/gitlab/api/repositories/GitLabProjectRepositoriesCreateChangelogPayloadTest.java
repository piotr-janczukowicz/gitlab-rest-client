package io.github.piotr_janczukowicz.gitlab.api.repositories;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectRepositoriesCreateChangelogPayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenVersionIsNull() {
        final GitLabProjectRepositoriesCreateChangelogPayloadBuilder builder =
                GitLabProjectRepositoriesCreateChangelogPayloadBuilder.builder(
                                RepositoriesCatalogFixtures.projectRepositoriesCreateChangelogPayload())
                        .version(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("version");
    }

    @Test
    void constructor_shouldRefuse_whenVersionIsTooShort() {
        final GitLabProjectRepositoriesCreateChangelogPayloadBuilder builder =
                GitLabProjectRepositoriesCreateChangelogPayloadBuilder.builder(
                                RepositoriesCatalogFixtures.projectRepositoriesCreateChangelogPayload())
                        .version("");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldRefuse_whenVersionDoesNotMatchThePattern() {
        final GitLabProjectRepositoriesCreateChangelogPayloadBuilder builder =
                GitLabProjectRepositoriesCreateChangelogPayloadBuilder.builder(
                                RepositoriesCatalogFixtures.projectRepositoriesCreateChangelogPayload())
                        .version("x");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("version");
    }

    @Test
    void constructor_shouldRefuse_whenTrailerIsTooLong() {
        final GitLabProjectRepositoriesCreateChangelogPayloadBuilder builder =
                GitLabProjectRepositoriesCreateChangelogPayloadBuilder.builder(
                                RepositoriesCatalogFixtures.projectRepositoriesCreateChangelogPayload())
                        .trailer("x".repeat(256));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenTrailerHasTheMaximumLength() {
        final GitLabProjectRepositoriesCreateChangelogPayloadBuilder builder =
                GitLabProjectRepositoriesCreateChangelogPayloadBuilder.builder(
                                RepositoriesCatalogFixtures.projectRepositoriesCreateChangelogPayload())
                        .trailer("x".repeat(255));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }
}
