package io.github.piotr_janczukowicz.gitlab.api.releaselinks;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectReleaseLinksCreatePayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenNameIsNull() {
        final GitLabProjectReleaseLinksCreatePayloadBuilder builder =
                GitLabProjectReleaseLinksCreatePayloadBuilder.builder(
                                ReleaseLinksCatalogFixtures.projectReleaseLinksCreatePayload())
                        .name(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("name");
    }

    @Test
    void constructor_shouldRefuseNull_whenUrlIsNull() {
        final GitLabProjectReleaseLinksCreatePayloadBuilder builder =
                GitLabProjectReleaseLinksCreatePayloadBuilder.builder(
                                ReleaseLinksCatalogFixtures.projectReleaseLinksCreatePayload())
                        .url(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("url");
    }
}
