package io.github.piotr_janczukowicz.gitlab.api.labels;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectLabelsCreatePayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenNameIsNull() {
        final GitLabProjectLabelsCreatePayloadBuilder builder = GitLabProjectLabelsCreatePayloadBuilder.builder(
                        LabelsCatalogFixtures.projectLabelsCreatePayload())
                .name(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("name");
    }

    @Test
    void constructor_shouldRefuseNull_whenColorIsNull() {
        final GitLabProjectLabelsCreatePayloadBuilder builder = GitLabProjectLabelsCreatePayloadBuilder.builder(
                        LabelsCatalogFixtures.projectLabelsCreatePayload())
                .color(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("color");
    }
}
