package io.github.piotr_janczukowicz.gitlab.api.tags;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectTagsCreatePayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenTagNameIsNull() {
        final GitLabProjectTagsCreatePayloadBuilder builder = GitLabProjectTagsCreatePayloadBuilder.builder(
                        TagsCatalogFixtures.projectTagsCreatePayload())
                .tagName(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("tagName");
    }

    @Test
    void constructor_shouldRefuseNull_whenRefIsNull() {
        final GitLabProjectTagsCreatePayloadBuilder builder = GitLabProjectTagsCreatePayloadBuilder.builder(
                        TagsCatalogFixtures.projectTagsCreatePayload())
                .ref(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("ref");
    }
}
