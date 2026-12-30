package io.github.piotr_janczukowicz.gitlab.api.groups;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabGroupCreatePayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenNameIsNull() {
        final GitLabGroupCreatePayloadBuilder builder = GitLabGroupCreatePayloadBuilder.builder(
                        GroupsCatalogFixtures.groupCreatePayload())
                .name(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("name");
    }

    @Test
    void constructor_shouldRefuseNull_whenPathIsNull() {
        final GitLabGroupCreatePayloadBuilder builder = GitLabGroupCreatePayloadBuilder.builder(
                        GroupsCatalogFixtures.groupCreatePayload())
                .path(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("path");
    }

    @Test
    void constructor_shouldCopyFoundationalAgentsStatuses_whenSourceChanges() {
        final List<GitLabGroupCreateFoundationalAgentsStatuse> source =
                new ArrayList<>(List.of(GroupsCatalogFixtures.groupCreateFoundationalAgentsStatuse()));
        final GitLabGroupCreatePayload value = GitLabGroupCreatePayloadBuilder.builder(
                        GroupsCatalogFixtures.groupCreatePayload())
                .foundationalAgentsStatuses(source)
                .build();

        source.clear();

        assertThat(value.foundationalAgentsStatuses())
                .isEqualTo(List.of(GroupsCatalogFixtures.groupCreateFoundationalAgentsStatuse()));
    }
}
