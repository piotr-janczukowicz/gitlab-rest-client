package io.github.piotr_janczukowicz.gitlab.api.projectbadges;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectBadgesCreatePayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenLinkUrlIsNull() {
        final GitLabProjectBadgesCreatePayloadBuilder builder = GitLabProjectBadgesCreatePayloadBuilder.builder(
                        ProjectBadgesCatalogFixtures.projectBadgesCreatePayload())
                .linkUrl(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("linkUrl");
    }

    @Test
    void constructor_shouldRefuseNull_whenImageUrlIsNull() {
        final GitLabProjectBadgesCreatePayloadBuilder builder = GitLabProjectBadgesCreatePayloadBuilder.builder(
                        ProjectBadgesCatalogFixtures.projectBadgesCreatePayload())
                .imageUrl(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("imageUrl");
    }
}
