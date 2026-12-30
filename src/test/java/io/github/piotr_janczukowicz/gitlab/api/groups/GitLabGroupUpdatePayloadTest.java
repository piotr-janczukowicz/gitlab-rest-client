package io.github.piotr_janczukowicz.gitlab.api.groups;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.IntStream;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabGroupUpdatePayloadTest {

    @Test
    void constructor_shouldCopyFoundationalAgentsStatuses_whenSourceChanges() {
        final List<GitLabGroupUpdateFoundationalAgentsStatuse> source =
                new ArrayList<>(List.of(GroupsCatalogFixtures.groupUpdateFoundationalAgentsStatuse()));
        final GitLabGroupUpdatePayload value = GitLabGroupUpdatePayloadBuilder.builder(
                        GroupsCatalogFixtures.groupUpdatePayload())
                .foundationalAgentsStatuses(source)
                .build();

        source.clear();

        assertThat(value.foundationalAgentsStatuses())
                .isEqualTo(List.of(GroupsCatalogFixtures.groupUpdateFoundationalAgentsStatuse()));
    }

    @Test
    void constructor_shouldRefuse_whenUniqueProjectDownloadLimitAllowlistHasTooManyItems() {
        final GitLabGroupUpdatePayloadBuilder builder = GitLabGroupUpdatePayloadBuilder.builder(
                        GroupsCatalogFixtures.groupUpdatePayload())
                .uniqueProjectDownloadLimitAllowlist(
                        IntStream.rangeClosed(0, 100).mapToObj(i -> "item-" + i).toList());

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void
            constructor_shouldLeaveUniqueProjectDownloadLimitAllowlistNull_whenUniqueProjectDownloadLimitAllowlistIsNull() {
        final GitLabGroupUpdatePayload value = GitLabGroupUpdatePayloadBuilder.builder(
                        GroupsCatalogFixtures.groupUpdatePayload())
                .uniqueProjectDownloadLimitAllowlist(null)
                .build();

        assertThat(value.uniqueProjectDownloadLimitAllowlist()).isNull();
    }

    @Test
    void constructor_shouldCopyUniqueProjectDownloadLimitAllowlist_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitLabGroupUpdatePayload value = GitLabGroupUpdatePayloadBuilder.builder(
                        GroupsCatalogFixtures.groupUpdatePayload())
                .uniqueProjectDownloadLimitAllowlist(source)
                .build();

        source.clear();

        assertThat(value.uniqueProjectDownloadLimitAllowlist()).isEqualTo(List.of("item-0"));
    }

    @Test
    void constructor_shouldRefuse_whenUniqueProjectDownloadLimitAlertlistHasTooManyItems() {
        final GitLabGroupUpdatePayloadBuilder builder = GitLabGroupUpdatePayloadBuilder.builder(
                        GroupsCatalogFixtures.groupUpdatePayload())
                .uniqueProjectDownloadLimitAlertlist(
                        IntStream.rangeClosed(0, 100).mapToObj(i -> i + 1L).toList());

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void
            constructor_shouldLeaveUniqueProjectDownloadLimitAlertlistNull_whenUniqueProjectDownloadLimitAlertlistIsNull() {
        final GitLabGroupUpdatePayload value = GitLabGroupUpdatePayloadBuilder.builder(
                        GroupsCatalogFixtures.groupUpdatePayload())
                .uniqueProjectDownloadLimitAlertlist(null)
                .build();

        assertThat(value.uniqueProjectDownloadLimitAlertlist()).isNull();
    }

    @Test
    void constructor_shouldCopyUniqueProjectDownloadLimitAlertlist_whenSourceChanges() {
        final List<Long> source = new ArrayList<>(List.of(1L));
        final GitLabGroupUpdatePayload value = GitLabGroupUpdatePayloadBuilder.builder(
                        GroupsCatalogFixtures.groupUpdatePayload())
                .uniqueProjectDownloadLimitAlertlist(source)
                .build();

        source.clear();

        assertThat(value.uniqueProjectDownloadLimitAlertlist()).isEqualTo(List.of(1L));
    }

    @Test
    void constructor_shouldCopyEnabledFoundationalFlows_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitLabGroupUpdatePayload value = GitLabGroupUpdatePayloadBuilder.builder(
                        GroupsCatalogFixtures.groupUpdatePayload())
                .enabledFoundationalFlows(source)
                .build();

        source.clear();

        assertThat(value.enabledFoundationalFlows()).isEqualTo(List.of("item-0"));
    }

    @Test
    void constructor_shouldCopyDuoNamespaceAccessRules_whenSourceChanges() {
        final List<GitLabGroupUpdateDuoNamespaceAccessRule> source =
                new ArrayList<>(List.of(GroupsCatalogFixtures.groupUpdateDuoNamespaceAccessRule()));
        final GitLabGroupUpdatePayload value = GitLabGroupUpdatePayloadBuilder.builder(
                        GroupsCatalogFixtures.groupUpdatePayload())
                .duoNamespaceAccessRules(source)
                .build();

        source.clear();

        assertThat(value.duoNamespaceAccessRules())
                .isEqualTo(List.of(GroupsCatalogFixtures.groupUpdateDuoNamespaceAccessRule()));
    }
}
