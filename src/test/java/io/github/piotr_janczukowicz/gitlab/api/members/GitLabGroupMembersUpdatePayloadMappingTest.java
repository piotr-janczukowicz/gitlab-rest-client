package io.github.piotr_janczukowicz.gitlab.api.members;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.test.BaseMappingTest;
import io.github.piotr_janczukowicz.json.OptionalNull;
import org.junit.jupiter.api.Test;
import tools.jackson.databind.JsonNode;

class GitLabGroupMembersUpdatePayloadMappingTest extends BaseMappingTest {

    @Test
    void encode_shouldLeaveOutExpiresAt_whenItIsNull() {
        final GitLabGroupMembersUpdatePayload value = GitLabGroupMembersUpdatePayloadBuilder.builder(
                        MembersCatalogFixtures.groupMembersUpdatePayload())
                .expiresAt(null)
                .build();
        final JsonNode expected = tree("group-members-update-payload-expires-at-absent.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldLeaveNull_whenExpiresAtIsAbsent() {
        final GitLabGroupMembersUpdatePayload decoded =
                decode("group-members-update-payload-expires-at-absent.json", GitLabGroupMembersUpdatePayload.class);

        assertThat(decoded.expiresAt()).isNull();
    }

    @Test
    void encode_shouldWriteJsonNull_whenExpiresAtIsOfNull() {
        final GitLabGroupMembersUpdatePayload value = GitLabGroupMembersUpdatePayloadBuilder.builder(
                        MembersCatalogFixtures.groupMembersUpdatePayload())
                .expiresAt(OptionalNull.ofNull())
                .build();
        final JsonNode expected = tree("group-members-update-payload-expires-at-null.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldReadOfNull_whenExpiresAtIsJsonNull() {
        final GitLabGroupMembersUpdatePayload decoded =
                decode("group-members-update-payload-expires-at-null.json", GitLabGroupMembersUpdatePayload.class);

        assertThat(decoded.expiresAt()).isEqualTo(OptionalNull.ofNull());
    }

    @Test
    void encode_shouldLeaveOutMemberRoleId_whenItIsNull() {
        final GitLabGroupMembersUpdatePayload value = GitLabGroupMembersUpdatePayloadBuilder.builder(
                        MembersCatalogFixtures.groupMembersUpdatePayload())
                .memberRoleId(null)
                .build();
        final JsonNode expected = tree("group-members-update-payload-member-role-id-absent.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldLeaveNull_whenMemberRoleIdIsAbsent() {
        final GitLabGroupMembersUpdatePayload decoded = decode(
                "group-members-update-payload-member-role-id-absent.json", GitLabGroupMembersUpdatePayload.class);

        assertThat(decoded.memberRoleId()).isNull();
    }

    @Test
    void encode_shouldWriteJsonNull_whenMemberRoleIdIsOfNull() {
        final GitLabGroupMembersUpdatePayload value = GitLabGroupMembersUpdatePayloadBuilder.builder(
                        MembersCatalogFixtures.groupMembersUpdatePayload())
                .memberRoleId(OptionalNull.ofNull())
                .build();
        final JsonNode expected = tree("group-members-update-payload-member-role-id-null.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldReadOfNull_whenMemberRoleIdIsJsonNull() {
        final GitLabGroupMembersUpdatePayload decoded =
                decode("group-members-update-payload-member-role-id-null.json", GitLabGroupMembersUpdatePayload.class);

        assertThat(decoded.memberRoleId()).isEqualTo(OptionalNull.ofNull());
    }
}
