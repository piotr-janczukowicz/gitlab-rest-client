package io.github.piotr_janczukowicz.gitlab.api.repositorysubmodules;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class RepositorySubmodulesCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenProjectRepositorySubmodulesUpdatePayloadIsCopied() {
        final GitLabProjectRepositorySubmodulesUpdatePayload fixture =
                RepositorySubmodulesCatalogFixtures.projectRepositorySubmodulesUpdatePayload();

        assertThat(GitLabProjectRepositorySubmodulesUpdatePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }
}
