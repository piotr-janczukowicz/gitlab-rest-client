package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectUpdateWikiAccessLevelTest extends AbstractClosedStringEnumTest<GitLabProjectUpdateWikiAccessLevel> {

    GitLabProjectUpdateWikiAccessLevelTest() {
        super(
                GitLabProjectUpdateWikiAccessLevel.class,
                GitLabProjectUpdateWikiAccessLevel::of,
                GitLabProjectUpdateWikiAccessLevel::value,
                "unknown-value");
    }
}
