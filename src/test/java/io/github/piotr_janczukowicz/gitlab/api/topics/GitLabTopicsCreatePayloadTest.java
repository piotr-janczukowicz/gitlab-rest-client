package io.github.piotr_janczukowicz.gitlab.api.topics;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabTopicsCreatePayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenNameIsNull() {
        final GitLabTopicsCreatePayloadBuilder builder = GitLabTopicsCreatePayloadBuilder.builder(
                        TopicsCatalogFixtures.topicsCreatePayload())
                .name(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("name");
    }

    @Test
    void constructor_shouldRefuseNull_whenTitleIsNull() {
        final GitLabTopicsCreatePayloadBuilder builder = GitLabTopicsCreatePayloadBuilder.builder(
                        TopicsCatalogFixtures.topicsCreatePayload())
                .title(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("title");
    }
}
