package io.github.piotr_janczukowicz.gitlab.api.tokeninformation;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class TokenInformationCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenTokenInformationCreatePayloadIsCopied() {
        final GitLabTokenInformationCreatePayload fixture =
                TokenInformationCatalogFixtures.tokenInformationCreatePayload();

        assertThat(GitLabTokenInformationCreatePayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenTokenInformationDeleteFilterIsCopied() {
        final GitLabTokenInformationDeleteFilter fixture =
                TokenInformationCatalogFixtures.tokenInformationDeleteFilter();

        assertThat(GitLabTokenInformationDeleteFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }
}
