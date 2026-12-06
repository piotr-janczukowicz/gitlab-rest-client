package io.github.piotr_janczukowicz.gitlab.api.importrepositoryfrombitbucketserver;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class ImportRepositoryFromBitbucketServerCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenImportRepositoryFromBitbucketServerCreatePayloadIsCopied() {
        final GitLabImportRepositoryFromBitbucketServerCreatePayload fixture =
                ImportRepositoryFromBitbucketServerCatalogFixtures.importRepositoryFromBitbucketServerCreatePayload();

        assertThat(GitLabImportRepositoryFromBitbucketServerCreatePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }
}
