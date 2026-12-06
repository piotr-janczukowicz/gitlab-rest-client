package io.github.piotr_janczukowicz.gitlab.api.groupbadges;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabGroupBadgesCreatePayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenLinkUrlIsNull() {
        final GitLabGroupBadgesCreatePayloadBuilder builder = GitLabGroupBadgesCreatePayloadBuilder.builder(
                        GroupBadgesCatalogFixtures.groupBadgesCreatePayload())
                .linkUrl(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("linkUrl");
    }

    @Test
    void constructor_shouldRefuseNull_whenImageUrlIsNull() {
        final GitLabGroupBadgesCreatePayloadBuilder builder = GitLabGroupBadgesCreatePayloadBuilder.builder(
                        GroupBadgesCatalogFixtures.groupBadgesCreatePayload())
                .imageUrl(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("imageUrl");
    }
}
