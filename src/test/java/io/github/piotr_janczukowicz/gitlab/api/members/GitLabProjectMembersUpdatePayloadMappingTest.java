package io.github.piotr_janczukowicz.gitlab.api.members;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.test.BaseMappingTest;
import io.github.piotr_janczukowicz.json.OptionalNull;
import org.junit.jupiter.api.Test;
import tools.jackson.databind.JsonNode;

class GitLabProjectMembersUpdatePayloadMappingTest extends BaseMappingTest {

    @Test
    void encode_shouldLeaveOutExpiresAt_whenItIsNull() {
        final GitLabProjectMembersUpdatePayload value = GitLabProjectMembersUpdatePayloadBuilder.builder(
                        MembersCatalogFixtures.projectMembersUpdatePayload())
                .expiresAt(null)
                .build();
        final JsonNode expected = tree("project-members-update-payload-expires-at-absent.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldLeaveNull_whenExpiresAtIsAbsent() {
        final GitLabProjectMembersUpdatePayload decoded = decode(
                "project-members-update-payload-expires-at-absent.json", GitLabProjectMembersUpdatePayload.class);

        assertThat(decoded.expiresAt()).isNull();
    }

    @Test
    void encode_shouldWriteJsonNull_whenExpiresAtIsOfNull() {
        final GitLabProjectMembersUpdatePayload value = GitLabProjectMembersUpdatePayloadBuilder.builder(
                        MembersCatalogFixtures.projectMembersUpdatePayload())
                .expiresAt(OptionalNull.ofNull())
                .build();
        final JsonNode expected = tree("project-members-update-payload-expires-at-null.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldReadOfNull_whenExpiresAtIsJsonNull() {
        final GitLabProjectMembersUpdatePayload decoded =
                decode("project-members-update-payload-expires-at-null.json", GitLabProjectMembersUpdatePayload.class);

        assertThat(decoded.expiresAt()).isEqualTo(OptionalNull.ofNull());
    }

    @Test
    void encode_shouldLeaveOutMemberRoleId_whenItIsNull() {
        final GitLabProjectMembersUpdatePayload value = GitLabProjectMembersUpdatePayloadBuilder.builder(
                        MembersCatalogFixtures.projectMembersUpdatePayload())
                .memberRoleId(null)
                .build();
        final JsonNode expected = tree("project-members-update-payload-member-role-id-absent.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldLeaveNull_whenMemberRoleIdIsAbsent() {
        final GitLabProjectMembersUpdatePayload decoded = decode(
                "project-members-update-payload-member-role-id-absent.json", GitLabProjectMembersUpdatePayload.class);

        assertThat(decoded.memberRoleId()).isNull();
    }

    @Test
    void encode_shouldWriteJsonNull_whenMemberRoleIdIsOfNull() {
        final GitLabProjectMembersUpdatePayload value = GitLabProjectMembersUpdatePayloadBuilder.builder(
                        MembersCatalogFixtures.projectMembersUpdatePayload())
                .memberRoleId(OptionalNull.ofNull())
                .build();
        final JsonNode expected = tree("project-members-update-payload-member-role-id-null.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldReadOfNull_whenMemberRoleIdIsJsonNull() {
        final GitLabProjectMembersUpdatePayload decoded = decode(
                "project-members-update-payload-member-role-id-null.json", GitLabProjectMembersUpdatePayload.class);

        assertThat(decoded.memberRoleId()).isEqualTo(OptionalNull.ofNull());
    }
}
