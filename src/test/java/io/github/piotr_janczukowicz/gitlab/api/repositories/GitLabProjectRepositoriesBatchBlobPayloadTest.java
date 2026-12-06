package io.github.piotr_janczukowicz.gitlab.api.repositories;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectRepositoriesBatchBlobPayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenFilesIsNull() {
        final GitLabProjectRepositoriesBatchBlobPayloadBuilder builder =
                GitLabProjectRepositoriesBatchBlobPayloadBuilder.builder(
                                RepositoriesCatalogFixtures.projectRepositoriesBatchBlobPayload())
                        .files(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("files");
    }

    @Test
    void constructor_shouldRefuse_whenFilesHasTooManyItems() {
        final GitLabProjectRepositoriesBatchBlobPayloadBuilder builder =
                GitLabProjectRepositoriesBatchBlobPayloadBuilder.builder(
                                RepositoriesCatalogFixtures.projectRepositoriesBatchBlobPayload())
                        .files(List.of(
                                RepositoriesCatalogFixtures.projectRepositoriesBatchBlobFile(),
                                RepositoriesCatalogFixtures.projectRepositoriesBatchBlobFile(),
                                RepositoriesCatalogFixtures.projectRepositoriesBatchBlobFile(),
                                RepositoriesCatalogFixtures.projectRepositoriesBatchBlobFile(),
                                RepositoriesCatalogFixtures.projectRepositoriesBatchBlobFile(),
                                RepositoriesCatalogFixtures.projectRepositoriesBatchBlobFile(),
                                RepositoriesCatalogFixtures.projectRepositoriesBatchBlobFile(),
                                RepositoriesCatalogFixtures.projectRepositoriesBatchBlobFile(),
                                RepositoriesCatalogFixtures.projectRepositoriesBatchBlobFile(),
                                RepositoriesCatalogFixtures.projectRepositoriesBatchBlobFile(),
                                RepositoriesCatalogFixtures.projectRepositoriesBatchBlobFile(),
                                RepositoriesCatalogFixtures.projectRepositoriesBatchBlobFile(),
                                RepositoriesCatalogFixtures.projectRepositoriesBatchBlobFile(),
                                RepositoriesCatalogFixtures.projectRepositoriesBatchBlobFile(),
                                RepositoriesCatalogFixtures.projectRepositoriesBatchBlobFile(),
                                RepositoriesCatalogFixtures.projectRepositoriesBatchBlobFile(),
                                RepositoriesCatalogFixtures.projectRepositoriesBatchBlobFile(),
                                RepositoriesCatalogFixtures.projectRepositoriesBatchBlobFile(),
                                RepositoriesCatalogFixtures.projectRepositoriesBatchBlobFile(),
                                RepositoriesCatalogFixtures.projectRepositoriesBatchBlobFile(),
                                RepositoriesCatalogFixtures.projectRepositoriesBatchBlobFile()));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldCopyFiles_whenSourceChanges() {
        final List<GitLabProjectRepositoriesBatchBlobFile> source =
                new ArrayList<>(List.of(RepositoriesCatalogFixtures.projectRepositoriesBatchBlobFile()));
        final GitLabProjectRepositoriesBatchBlobPayload value =
                GitLabProjectRepositoriesBatchBlobPayloadBuilder.builder(
                                RepositoriesCatalogFixtures.projectRepositoriesBatchBlobPayload())
                        .files(source)
                        .build();

        source.clear();

        assertThat(value.files()).isEqualTo(List.of(RepositoriesCatalogFixtures.projectRepositoriesBatchBlobFile()));
    }
}
