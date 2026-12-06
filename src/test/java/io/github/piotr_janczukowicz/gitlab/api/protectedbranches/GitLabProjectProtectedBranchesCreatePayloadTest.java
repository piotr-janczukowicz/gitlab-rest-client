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
class GitLabProjectProtectedBranchesCreatePayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenNameIsNull() {
        final GitLabProjectProtectedBranchesCreatePayloadBuilder builder =
                GitLabProjectProtectedBranchesCreatePayloadBuilder.builder(
                                ProtectedBranchesCatalogFixtures.projectProtectedBranchesCreatePayload())
                        .name(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("name");
    }

    @Test
    void constructor_shouldLeaveAllowedToPushNull_whenAllowedToPushIsNull() {
        final GitLabProjectProtectedBranchesCreatePayload value =
                GitLabProjectProtectedBranchesCreatePayloadBuilder.builder(
                                ProtectedBranchesCatalogFixtures.projectProtectedBranchesCreatePayload())
                        .allowedToPush(null)
                        .build();

        assertThat(value.allowedToPush()).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenAllowedToPushHasANullItem() {
        final GitLabProjectProtectedBranchesCreatePayloadBuilder builder =
                GitLabProjectProtectedBranchesCreatePayloadBuilder.builder(
                                ProtectedBranchesCatalogFixtures.projectProtectedBranchesCreatePayload())
                        .allowedToPush(Collections.singletonList(null));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("allowedToPush");
    }

    @Test
    void constructor_shouldCopyAllowedToPush_whenSourceChanges() {
        final Map<String, Object> nested = new HashMap<>(Map.of("key", "value"));
        final List<Map<String, Object>> source = new ArrayList<>(List.of(nested));
        final GitLabProjectProtectedBranchesCreatePayload value =
                GitLabProjectProtectedBranchesCreatePayloadBuilder.builder(
                                ProtectedBranchesCatalogFixtures.projectProtectedBranchesCreatePayload())
                        .allowedToPush(source)
                        .build();

        source.clear();
        nested.clear();

        assertThat(value.allowedToPush()).isEqualTo(List.of(Map.of("key", "value")));
    }

    @Test
    void constructor_shouldLeaveAllowedToMergeNull_whenAllowedToMergeIsNull() {
        final GitLabProjectProtectedBranchesCreatePayload value =
                GitLabProjectProtectedBranchesCreatePayloadBuilder.builder(
                                ProtectedBranchesCatalogFixtures.projectProtectedBranchesCreatePayload())
                        .allowedToMerge(null)
                        .build();

        assertThat(value.allowedToMerge()).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenAllowedToMergeHasANullItem() {
        final GitLabProjectProtectedBranchesCreatePayloadBuilder builder =
                GitLabProjectProtectedBranchesCreatePayloadBuilder.builder(
                                ProtectedBranchesCatalogFixtures.projectProtectedBranchesCreatePayload())
                        .allowedToMerge(Collections.singletonList(null));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("allowedToMerge");
    }

    @Test
    void constructor_shouldCopyAllowedToMerge_whenSourceChanges() {
        final Map<String, Object> nested = new HashMap<>(Map.of("key", "value"));
        final List<Map<String, Object>> source = new ArrayList<>(List.of(nested));
        final GitLabProjectProtectedBranchesCreatePayload value =
                GitLabProjectProtectedBranchesCreatePayloadBuilder.builder(
                                ProtectedBranchesCatalogFixtures.projectProtectedBranchesCreatePayload())
                        .allowedToMerge(source)
                        .build();

        source.clear();
        nested.clear();

        assertThat(value.allowedToMerge()).isEqualTo(List.of(Map.of("key", "value")));
    }

    @Test
    void constructor_shouldLeaveAllowedToUnprotectNull_whenAllowedToUnprotectIsNull() {
        final GitLabProjectProtectedBranchesCreatePayload value =
                GitLabProjectProtectedBranchesCreatePayloadBuilder.builder(
                                ProtectedBranchesCatalogFixtures.projectProtectedBranchesCreatePayload())
                        .allowedToUnprotect(null)
                        .build();

        assertThat(value.allowedToUnprotect()).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenAllowedToUnprotectHasANullItem() {
        final GitLabProjectProtectedBranchesCreatePayloadBuilder builder =
                GitLabProjectProtectedBranchesCreatePayloadBuilder.builder(
                                ProtectedBranchesCatalogFixtures.projectProtectedBranchesCreatePayload())
                        .allowedToUnprotect(Collections.singletonList(null));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("allowedToUnprotect");
    }

    @Test
    void constructor_shouldCopyAllowedToUnprotect_whenSourceChanges() {
        final Map<String, Object> nested = new HashMap<>(Map.of("key", "value"));
        final List<Map<String, Object>> source = new ArrayList<>(List.of(nested));
        final GitLabProjectProtectedBranchesCreatePayload value =
                GitLabProjectProtectedBranchesCreatePayloadBuilder.builder(
                                ProtectedBranchesCatalogFixtures.projectProtectedBranchesCreatePayload())
                        .allowedToUnprotect(source)
                        .build();

        source.clear();
        nested.clear();

        assertThat(value.allowedToUnprotect()).isEqualTo(List.of(Map.of("key", "value")));
    }
}
