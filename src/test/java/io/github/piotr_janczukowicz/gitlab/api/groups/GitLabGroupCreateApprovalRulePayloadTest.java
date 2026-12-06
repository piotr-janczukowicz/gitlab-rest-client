package io.github.piotr_janczukowicz.gitlab.api.groups;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabGroupCreateApprovalRulePayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenNameIsNull() {
        final GitLabGroupCreateApprovalRulePayloadBuilder builder = GitLabGroupCreateApprovalRulePayloadBuilder.builder(
                        GroupsCatalogFixtures.groupCreateApprovalRulePayload())
                .name(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("name");
    }

    @Test
    void constructor_shouldCopyUserIds_whenSourceChanges() {
        final List<Long> source = new ArrayList<>(List.of(1L));
        final GitLabGroupCreateApprovalRulePayload value = GitLabGroupCreateApprovalRulePayloadBuilder.builder(
                        GroupsCatalogFixtures.groupCreateApprovalRulePayload())
                .userIds(source)
                .build();

        source.clear();

        assertThat(value.userIds()).isEqualTo(List.of(1L));
    }

    @Test
    void constructor_shouldCopyGroupIds_whenSourceChanges() {
        final List<Long> source = new ArrayList<>(List.of(1L));
        final GitLabGroupCreateApprovalRulePayload value = GitLabGroupCreateApprovalRulePayloadBuilder.builder(
                        GroupsCatalogFixtures.groupCreateApprovalRulePayload())
                .groupIds(source)
                .build();

        source.clear();

        assertThat(value.groupIds()).isEqualTo(List.of(1L));
    }
}
