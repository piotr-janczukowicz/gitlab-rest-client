package io.github.piotr_janczukowicz.gitlab.api.groupwikis;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabGroupWikisCreatePayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenTitleIsNull() {
        final GitLabGroupWikisCreatePayloadBuilder builder = GitLabGroupWikisCreatePayloadBuilder.builder(
                        GroupWikisCatalogFixtures.groupWikisCreatePayload())
                .title(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("title");
    }

    @Test
    void constructor_shouldRefuseNull_whenContentIsNull() {
        final GitLabGroupWikisCreatePayloadBuilder builder = GitLabGroupWikisCreatePayloadBuilder.builder(
                        GroupWikisCatalogFixtures.groupWikisCreatePayload())
                .content(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("content");
    }
}
