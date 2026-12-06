package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectListInvitedGroupsRelationTest
        extends AbstractClosedStringEnumTest<GitLabProjectListInvitedGroupsRelation> {

    GitLabProjectListInvitedGroupsRelationTest() {
        super(
                GitLabProjectListInvitedGroupsRelation.class,
                GitLabProjectListInvitedGroupsRelation::of,
                GitLabProjectListInvitedGroupsRelation::value,
                "unknown-value");
    }
}
