package io.github.piotr_janczukowicz.gitlab.api.projectwikis;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectWikisCreatePayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenTitleIsNull() {
        final GitLabProjectWikisCreatePayloadBuilder builder = GitLabProjectWikisCreatePayloadBuilder.builder(
                        ProjectWikisCatalogFixtures.projectWikisCreatePayload())
                .title(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("title");
    }

    @Test
    void constructor_shouldRefuseNull_whenContentIsNull() {
        final GitLabProjectWikisCreatePayloadBuilder builder = GitLabProjectWikisCreatePayloadBuilder.builder(
                        ProjectWikisCatalogFixtures.projectWikisCreatePayload())
                .content(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("content");
    }
}
