package io.github.piotr_janczukowicz.gitlab.api.memberroles;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabGroupMemberRolesCreateGroupPayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenBaseAccessLevelIsNull() {
        final GitLabGroupMemberRolesCreateGroupPayloadBuilder builder =
                GitLabGroupMemberRolesCreateGroupPayloadBuilder.builder(
                                MemberRolesCatalogFixtures.groupMemberRolesCreateGroupPayload())
                        .baseAccessLevel(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("baseAccessLevel");
    }
}
