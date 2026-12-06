package io.github.piotr_janczukowicz.gitlab.api.avatar;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class AvatarCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenAvatarIsCopied() {
        final GitLabAvatar fixture = AvatarCatalogFixtures.avatar();

        assertThat(GitLabAvatarBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAvatarGetFilterIsCopied() {
        final GitLabAvatarGetFilter fixture = AvatarCatalogFixtures.avatarGetFilter();

        assertThat(GitLabAvatarGetFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }
}
