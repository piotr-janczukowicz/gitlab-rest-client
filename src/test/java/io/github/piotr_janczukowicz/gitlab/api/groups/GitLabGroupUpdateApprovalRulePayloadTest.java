package io.github.piotr_janczukowicz.gitlab.api.groups;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabGroupUpdateApprovalRulePayloadTest {

    @Test
    void constructor_shouldCopyUserIds_whenSourceChanges() {
        final List<Long> source = new ArrayList<>(List.of(1L));
        final GitLabGroupUpdateApprovalRulePayload value = GitLabGroupUpdateApprovalRulePayloadBuilder.builder(
                        GroupsCatalogFixtures.groupUpdateApprovalRulePayload())
                .userIds(source)
                .build();

        source.clear();

        assertThat(value.userIds()).isEqualTo(List.of(1L));
    }

    @Test
    void constructor_shouldCopyGroupIds_whenSourceChanges() {
        final List<Long> source = new ArrayList<>(List.of(1L));
        final GitLabGroupUpdateApprovalRulePayload value = GitLabGroupUpdateApprovalRulePayloadBuilder.builder(
                        GroupsCatalogFixtures.groupUpdateApprovalRulePayload())
                .groupIds(source)
                .build();

        source.clear();

        assertThat(value.groupIds()).isEqualTo(List.of(1L));
    }
}
