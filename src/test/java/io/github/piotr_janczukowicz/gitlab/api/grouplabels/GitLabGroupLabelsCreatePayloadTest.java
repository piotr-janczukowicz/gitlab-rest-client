package io.github.piotr_janczukowicz.gitlab.api.grouplabels;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabGroupLabelsCreatePayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenNameIsNull() {
        final GitLabGroupLabelsCreatePayloadBuilder builder = GitLabGroupLabelsCreatePayloadBuilder.builder(
                        GroupLabelsCatalogFixtures.groupLabelsCreatePayload())
                .name(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("name");
    }

    @Test
    void constructor_shouldRefuseNull_whenColorIsNull() {
        final GitLabGroupLabelsCreatePayloadBuilder builder = GitLabGroupLabelsCreatePayloadBuilder.builder(
                        GroupLabelsCatalogFixtures.groupLabelsCreatePayload())
                .color(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("color");
    }
}
