package io.github.piotr_janczukowicz.gitlab.api.projects;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectTransferPayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenNamespaceIsNull() {
        final GitLabProjectTransferPayloadBuilder builder = GitLabProjectTransferPayloadBuilder.builder(
                        ProjectsCatalogFixtures.projectTransferPayload())
                .namespace(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("namespace");
    }
}
