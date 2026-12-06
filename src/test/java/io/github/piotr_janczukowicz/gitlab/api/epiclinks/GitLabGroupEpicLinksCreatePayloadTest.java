package io.github.piotr_janczukowicz.gitlab.api.epiclinks;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabGroupEpicLinksCreatePayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenTitleIsNull() {
        final GitLabGroupEpicLinksCreatePayloadBuilder builder = GitLabGroupEpicLinksCreatePayloadBuilder.builder(
                        EpicLinksCatalogFixtures.groupEpicLinksCreatePayload())
                .title(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("title");
    }
}
