package io.github.piotr_janczukowicz.gitlab.api.releaselinks;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class ReleaseLinksCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenProjectReleaseLinksCreatePayloadIsCopied() {
        final GitLabProjectReleaseLinksCreatePayload fixture =
                ReleaseLinksCatalogFixtures.projectReleaseLinksCreatePayload();

        assertThat(GitLabProjectReleaseLinksCreatePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectReleaseLinksUpdatePayloadIsCopied() {
        final GitLabProjectReleaseLinksUpdatePayload fixture =
                ReleaseLinksCatalogFixtures.projectReleaseLinksUpdatePayload();

        assertThat(GitLabProjectReleaseLinksUpdatePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }
}
