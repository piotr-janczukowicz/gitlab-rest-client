package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectCreateUserWikiAccessLevelTest
        extends AbstractClosedStringEnumTest<GitLabProjectCreateUserWikiAccessLevel> {

    GitLabProjectCreateUserWikiAccessLevelTest() {
        super(
                GitLabProjectCreateUserWikiAccessLevel.class,
                GitLabProjectCreateUserWikiAccessLevel::of,
                GitLabProjectCreateUserWikiAccessLevel::value,
                "unknown-value");
    }
}
