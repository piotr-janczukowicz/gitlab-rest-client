package io.github.piotr_janczukowicz.gitlab.api.groupbadges;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabGroupBadgesGetRenderFilterTest {

    @Test
    void constructor_shouldRefuseNull_whenLinkUrlIsNull() {
        final GitLabGroupBadgesGetRenderFilterBuilder builder = GitLabGroupBadgesGetRenderFilterBuilder.builder(
                        GitLabGroupBadgesGetRenderFilterBuilder.builder()
                                .linkUrl("link_url")
                                .imageUrl("image_url")
                                .build())
                .linkUrl(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("linkUrl");
    }

    @Test
    void constructor_shouldRefuseBlank_whenLinkUrlIsBlank() {
        final GitLabGroupBadgesGetRenderFilterBuilder builder = GitLabGroupBadgesGetRenderFilterBuilder.builder(
                        GitLabGroupBadgesGetRenderFilterBuilder.builder()
                                .linkUrl("link_url")
                                .imageUrl("image_url")
                                .build())
                .linkUrl(" ");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("linkUrl");
    }

    @Test
    void constructor_shouldRefuseNull_whenImageUrlIsNull() {
        final GitLabGroupBadgesGetRenderFilterBuilder builder = GitLabGroupBadgesGetRenderFilterBuilder.builder(
                        GitLabGroupBadgesGetRenderFilterBuilder.builder()
                                .linkUrl("link_url")
                                .imageUrl("image_url")
                                .build())
                .imageUrl(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("imageUrl");
    }

    @Test
    void constructor_shouldRefuseBlank_whenImageUrlIsBlank() {
        final GitLabGroupBadgesGetRenderFilterBuilder builder = GitLabGroupBadgesGetRenderFilterBuilder.builder(
                        GitLabGroupBadgesGetRenderFilterBuilder.builder()
                                .linkUrl("link_url")
                                .imageUrl("image_url")
                                .build())
                .imageUrl(" ");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("imageUrl");
    }

    @Test
    void toQueryParameters_shouldHoldEveryGivenParameterUnderItsWireName() {
        final GitLabGroupBadgesGetRenderFilter filter = GitLabGroupBadgesGetRenderFilterBuilder.builder()
                .linkUrl("link_url")
                .imageUrl("image_url")
                .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("link_url", "link_url"), Map.entry("image_url", "image_url"));
    }

    @Test
    void toQueryParameters_shouldHoldOnlyTheRequiredParameters_whenBuiltWithOf() {
        final GitLabGroupBadgesGetRenderFilter filter = GitLabGroupBadgesGetRenderFilter.of("link_url", "image_url");

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("link_url", "link_url"), Map.entry("image_url", "image_url"));
    }
}
