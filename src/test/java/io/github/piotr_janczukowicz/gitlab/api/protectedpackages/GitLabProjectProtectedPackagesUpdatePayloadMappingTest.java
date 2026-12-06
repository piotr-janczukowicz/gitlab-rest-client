package io.github.piotr_janczukowicz.gitlab.api.protectedpackages;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.test.BaseMappingTest;
import io.github.piotr_janczukowicz.json.OptionalNull;
import org.junit.jupiter.api.Test;
import tools.jackson.databind.JsonNode;

class GitLabProjectProtectedPackagesUpdatePayloadMappingTest extends BaseMappingTest {

    @Test
    void encode_shouldLeaveOutMinimumAccessLevelForDelete_whenItIsNull() {
        final GitLabProjectProtectedPackagesUpdatePayload value =
                GitLabProjectProtectedPackagesUpdatePayloadBuilder.builder(
                                ProtectedPackagesCatalogFixtures.projectProtectedPackagesUpdatePayload())
                        .minimumAccessLevelForDelete(null)
                        .build();
        final JsonNode expected =
                tree("project-protected-packages-update-payload-minimum-access-level-for-delete-absent.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldLeaveNull_whenMinimumAccessLevelForDeleteIsAbsent() {
        final GitLabProjectProtectedPackagesUpdatePayload decoded = decode(
                "project-protected-packages-update-payload-minimum-access-level-for-delete-absent.json",
                GitLabProjectProtectedPackagesUpdatePayload.class);

        assertThat(decoded.minimumAccessLevelForDelete()).isNull();
    }

    @Test
    void encode_shouldWriteJsonNull_whenMinimumAccessLevelForDeleteIsOfNull() {
        final GitLabProjectProtectedPackagesUpdatePayload value =
                GitLabProjectProtectedPackagesUpdatePayloadBuilder.builder(
                                ProtectedPackagesCatalogFixtures.projectProtectedPackagesUpdatePayload())
                        .minimumAccessLevelForDelete(OptionalNull.ofNull())
                        .build();
        final JsonNode expected =
                tree("project-protected-packages-update-payload-minimum-access-level-for-delete-null.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldReadOfNull_whenMinimumAccessLevelForDeleteIsJsonNull() {
        final GitLabProjectProtectedPackagesUpdatePayload decoded = decode(
                "project-protected-packages-update-payload-minimum-access-level-for-delete-null.json",
                GitLabProjectProtectedPackagesUpdatePayload.class);

        assertThat(decoded.minimumAccessLevelForDelete()).isEqualTo(OptionalNull.ofNull());
    }

    @Test
    void encode_shouldLeaveOutMinimumAccessLevelForPush_whenItIsNull() {
        final GitLabProjectProtectedPackagesUpdatePayload value =
                GitLabProjectProtectedPackagesUpdatePayloadBuilder.builder(
                                ProtectedPackagesCatalogFixtures.projectProtectedPackagesUpdatePayload())
                        .minimumAccessLevelForPush(null)
                        .build();
        final JsonNode expected =
                tree("project-protected-packages-update-payload-minimum-access-level-for-push-absent.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldLeaveNull_whenMinimumAccessLevelForPushIsAbsent() {
        final GitLabProjectProtectedPackagesUpdatePayload decoded = decode(
                "project-protected-packages-update-payload-minimum-access-level-for-push-absent.json",
                GitLabProjectProtectedPackagesUpdatePayload.class);

        assertThat(decoded.minimumAccessLevelForPush()).isNull();
    }

    @Test
    void encode_shouldWriteJsonNull_whenMinimumAccessLevelForPushIsOfNull() {
        final GitLabProjectProtectedPackagesUpdatePayload value =
                GitLabProjectProtectedPackagesUpdatePayloadBuilder.builder(
                                ProtectedPackagesCatalogFixtures.projectProtectedPackagesUpdatePayload())
                        .minimumAccessLevelForPush(OptionalNull.ofNull())
                        .build();
        final JsonNode expected =
                tree("project-protected-packages-update-payload-minimum-access-level-for-push-null.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldReadOfNull_whenMinimumAccessLevelForPushIsJsonNull() {
        final GitLabProjectProtectedPackagesUpdatePayload decoded = decode(
                "project-protected-packages-update-payload-minimum-access-level-for-push-null.json",
                GitLabProjectProtectedPackagesUpdatePayload.class);

        assertThat(decoded.minimumAccessLevelForPush()).isEqualTo(OptionalNull.ofNull());
    }
}
