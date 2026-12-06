package io.github.piotr_janczukowicz.gitlab.api.grouplevelprotectedbranches;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabGroupLevelProtectedBranchesCreatePayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenNameIsNull() {
        final GitLabGroupLevelProtectedBranchesCreatePayloadBuilder builder =
                GitLabGroupLevelProtectedBranchesCreatePayloadBuilder.builder(
                                GroupLevelProtectedBranchesCatalogFixtures.groupLevelProtectedBranchesCreatePayload())
                        .name(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("name");
    }

    @Test
    void constructor_shouldLeaveAllowedToPushNull_whenAllowedToPushIsNull() {
        final GitLabGroupLevelProtectedBranchesCreatePayload value =
                GitLabGroupLevelProtectedBranchesCreatePayloadBuilder.builder(
                                GroupLevelProtectedBranchesCatalogFixtures.groupLevelProtectedBranchesCreatePayload())
                        .allowedToPush(null)
                        .build();

        assertThat(value.allowedToPush()).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenAllowedToPushHasANullItem() {
        final GitLabGroupLevelProtectedBranchesCreatePayloadBuilder builder =
                GitLabGroupLevelProtectedBranchesCreatePayloadBuilder.builder(
                                GroupLevelProtectedBranchesCatalogFixtures.groupLevelProtectedBranchesCreatePayload())
                        .allowedToPush(Collections.singletonList(null));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("allowedToPush");
    }

    @Test
    void constructor_shouldCopyAllowedToPush_whenSourceChanges() {
        final Map<String, Object> nested = new HashMap<>(Map.of("key", "value"));
        final List<Map<String, Object>> source = new ArrayList<>(List.of(nested));
        final GitLabGroupLevelProtectedBranchesCreatePayload value =
                GitLabGroupLevelProtectedBranchesCreatePayloadBuilder.builder(
                                GroupLevelProtectedBranchesCatalogFixtures.groupLevelProtectedBranchesCreatePayload())
                        .allowedToPush(source)
                        .build();

        source.clear();
        nested.clear();

        assertThat(value.allowedToPush()).isEqualTo(List.of(Map.of("key", "value")));
    }

    @Test
    void constructor_shouldLeaveAllowedToMergeNull_whenAllowedToMergeIsNull() {
        final GitLabGroupLevelProtectedBranchesCreatePayload value =
                GitLabGroupLevelProtectedBranchesCreatePayloadBuilder.builder(
                                GroupLevelProtectedBranchesCatalogFixtures.groupLevelProtectedBranchesCreatePayload())
                        .allowedToMerge(null)
                        .build();

        assertThat(value.allowedToMerge()).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenAllowedToMergeHasANullItem() {
        final GitLabGroupLevelProtectedBranchesCreatePayloadBuilder builder =
                GitLabGroupLevelProtectedBranchesCreatePayloadBuilder.builder(
                                GroupLevelProtectedBranchesCatalogFixtures.groupLevelProtectedBranchesCreatePayload())
                        .allowedToMerge(Collections.singletonList(null));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("allowedToMerge");
    }

    @Test
    void constructor_shouldCopyAllowedToMerge_whenSourceChanges() {
        final Map<String, Object> nested = new HashMap<>(Map.of("key", "value"));
        final List<Map<String, Object>> source = new ArrayList<>(List.of(nested));
        final GitLabGroupLevelProtectedBranchesCreatePayload value =
                GitLabGroupLevelProtectedBranchesCreatePayloadBuilder.builder(
                                GroupLevelProtectedBranchesCatalogFixtures.groupLevelProtectedBranchesCreatePayload())
                        .allowedToMerge(source)
                        .build();

        source.clear();
        nested.clear();

        assertThat(value.allowedToMerge()).isEqualTo(List.of(Map.of("key", "value")));
    }

    @Test
    void constructor_shouldLeaveAllowedToUnprotectNull_whenAllowedToUnprotectIsNull() {
        final GitLabGroupLevelProtectedBranchesCreatePayload value =
                GitLabGroupLevelProtectedBranchesCreatePayloadBuilder.builder(
                                GroupLevelProtectedBranchesCatalogFixtures.groupLevelProtectedBranchesCreatePayload())
                        .allowedToUnprotect(null)
                        .build();

        assertThat(value.allowedToUnprotect()).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenAllowedToUnprotectHasANullItem() {
        final GitLabGroupLevelProtectedBranchesCreatePayloadBuilder builder =
                GitLabGroupLevelProtectedBranchesCreatePayloadBuilder.builder(
                                GroupLevelProtectedBranchesCatalogFixtures.groupLevelProtectedBranchesCreatePayload())
                        .allowedToUnprotect(Collections.singletonList(null));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("allowedToUnprotect");
    }

    @Test
    void constructor_shouldCopyAllowedToUnprotect_whenSourceChanges() {
        final Map<String, Object> nested = new HashMap<>(Map.of("key", "value"));
        final List<Map<String, Object>> source = new ArrayList<>(List.of(nested));
        final GitLabGroupLevelProtectedBranchesCreatePayload value =
                GitLabGroupLevelProtectedBranchesCreatePayloadBuilder.builder(
                                GroupLevelProtectedBranchesCatalogFixtures.groupLevelProtectedBranchesCreatePayload())
                        .allowedToUnprotect(source)
                        .build();

        source.clear();
        nested.clear();

        assertThat(value.allowedToUnprotect()).isEqualTo(List.of(Map.of("key", "value")));
    }
}
