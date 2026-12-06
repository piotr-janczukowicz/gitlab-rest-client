package io.github.piotr_janczukowicz.gitlab.api.protectedtags;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class ProtectedTagsCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenProjectProtectedTagsCreatePayloadIsCopied() {
        final GitLabProjectProtectedTagsCreatePayload fixture =
                ProtectedTagsCatalogFixtures.projectProtectedTagsCreatePayload();

        assertThat(GitLabProjectProtectedTagsCreatePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProtectedTagIsCopied() {
        final GitLabProtectedTag fixture = ProtectedTagsCatalogFixtures.protectedTag();

        assertThat(GitLabProtectedTagBuilder.builder(fixture).build()).isEqualTo(fixture);
    }
}
