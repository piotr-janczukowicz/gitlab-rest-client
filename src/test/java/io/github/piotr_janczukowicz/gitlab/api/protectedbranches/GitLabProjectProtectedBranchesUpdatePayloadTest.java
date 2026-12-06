package io.github.piotr_janczukowicz.gitlab.api.protectedbranches;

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
class GitLabProjectProtectedBranchesUpdatePayloadTest {

    @Test
    void constructor_shouldLeaveAllowedToPushNull_whenAllowedToPushIsNull() {
        final GitLabProjectProtectedBranchesUpdatePayload value =
                GitLabProjectProtectedBranchesUpdatePayloadBuilder.builder(
                                ProtectedBranchesCatalogFixtures.projectProtectedBranchesUpdatePayload())
                        .allowedToPush(null)
                        .build();

        assertThat(value.allowedToPush()).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenAllowedToPushHasANullItem() {
        final GitLabProjectProtectedBranchesUpdatePayloadBuilder builder =
                GitLabProjectProtectedBranchesUpdatePayloadBuilder.builder(
                                ProtectedBranchesCatalogFixtures.projectProtectedBranchesUpdatePayload())
                        .allowedToPush(Collections.singletonList(null));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("allowedToPush");
    }

    @Test
    void constructor_shouldCopyAllowedToPush_whenSourceChanges() {
        final Map<String, Object> nested = new HashMap<>(Map.of("key", "value"));
        final List<Map<String, Object>> source = new ArrayList<>(List.of(nested));
        final GitLabProjectProtectedBranchesUpdatePayload value =
                GitLabProjectProtectedBranchesUpdatePayloadBuilder.builder(
                                ProtectedBranchesCatalogFixtures.projectProtectedBranchesUpdatePayload())
                        .allowedToPush(source)
                        .build();

        source.clear();
        nested.clear();

        assertThat(value.allowedToPush()).isEqualTo(List.of(Map.of("key", "value")));
    }

    @Test
    void constructor_shouldLeaveAllowedToMergeNull_whenAllowedToMergeIsNull() {
        final GitLabProjectProtectedBranchesUpdatePayload value =
                GitLabProjectProtectedBranchesUpdatePayloadBuilder.builder(
                                ProtectedBranchesCatalogFixtures.projectProtectedBranchesUpdatePayload())
                        .allowedToMerge(null)
                        .build();

        assertThat(value.allowedToMerge()).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenAllowedToMergeHasANullItem() {
        final GitLabProjectProtectedBranchesUpdatePayloadBuilder builder =
                GitLabProjectProtectedBranchesUpdatePayloadBuilder.builder(
                                ProtectedBranchesCatalogFixtures.projectProtectedBranchesUpdatePayload())
                        .allowedToMerge(Collections.singletonList(null));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("allowedToMerge");
    }

    @Test
    void constructor_shouldCopyAllowedToMerge_whenSourceChanges() {
        final Map<String, Object> nested = new HashMap<>(Map.of("key", "value"));
        final List<Map<String, Object>> source = new ArrayList<>(List.of(nested));
        final GitLabProjectProtectedBranchesUpdatePayload value =
                GitLabProjectProtectedBranchesUpdatePayloadBuilder.builder(
                                ProtectedBranchesCatalogFixtures.projectProtectedBranchesUpdatePayload())
                        .allowedToMerge(source)
                        .build();

        source.clear();
        nested.clear();

        assertThat(value.allowedToMerge()).isEqualTo(List.of(Map.of("key", "value")));
    }

    @Test
    void constructor_shouldLeaveAllowedToUnprotectNull_whenAllowedToUnprotectIsNull() {
        final GitLabProjectProtectedBranchesUpdatePayload value =
                GitLabProjectProtectedBranchesUpdatePayloadBuilder.builder(
                                ProtectedBranchesCatalogFixtures.projectProtectedBranchesUpdatePayload())
                        .allowedToUnprotect(null)
                        .build();

        assertThat(value.allowedToUnprotect()).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenAllowedToUnprotectHasANullItem() {
        final GitLabProjectProtectedBranchesUpdatePayloadBuilder builder =
                GitLabProjectProtectedBranchesUpdatePayloadBuilder.builder(
                                ProtectedBranchesCatalogFixtures.projectProtectedBranchesUpdatePayload())
                        .allowedToUnprotect(Collections.singletonList(null));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("allowedToUnprotect");
    }

    @Test
    void constructor_shouldCopyAllowedToUnprotect_whenSourceChanges() {
        final Map<String, Object> nested = new HashMap<>(Map.of("key", "value"));
        final List<Map<String, Object>> source = new ArrayList<>(List.of(nested));
        final GitLabProjectProtectedBranchesUpdatePayload value =
                GitLabProjectProtectedBranchesUpdatePayloadBuilder.builder(
                                ProtectedBranchesCatalogFixtures.projectProtectedBranchesUpdatePayload())
                        .allowedToUnprotect(source)
                        .build();

        source.clear();
        nested.clear();

        assertThat(value.allowedToUnprotect()).isEqualTo(List.of(Map.of("key", "value")));
    }
}
