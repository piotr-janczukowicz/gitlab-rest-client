package io.github.piotr_janczukowicz.gitlab.api.groups;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabGroupListInvitedGroupsRelationTest
        extends AbstractClosedStringEnumTest<GitLabGroupListInvitedGroupsRelation> {

    GitLabGroupListInvitedGroupsRelationTest() {
        super(
                GitLabGroupListInvitedGroupsRelation.class,
                GitLabGroupListInvitedGroupsRelation::of,
                GitLabGroupListInvitedGroupsRelation::value,
                "unknown-value");
    }
}
