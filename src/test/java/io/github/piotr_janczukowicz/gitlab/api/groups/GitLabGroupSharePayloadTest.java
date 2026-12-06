package io.github.piotr_janczukowicz.gitlab.api.groups;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabGroupSharePayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenGroupAccessIsNull() {
        final GitLabGroupSharePayloadBuilder builder = GitLabGroupSharePayloadBuilder.builder(
                        GroupsCatalogFixtures.groupSharePayload())
                .groupAccess(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("groupAccess");
    }
}
