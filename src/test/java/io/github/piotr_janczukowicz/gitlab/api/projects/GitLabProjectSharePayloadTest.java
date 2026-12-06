package io.github.piotr_janczukowicz.gitlab.api.projects;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectSharePayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenGroupAccessIsNull() {
        final GitLabProjectSharePayloadBuilder builder = GitLabProjectSharePayloadBuilder.builder(
                        ProjectsCatalogFixtures.projectSharePayload())
                .groupAccess(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("groupAccess");
    }
}
