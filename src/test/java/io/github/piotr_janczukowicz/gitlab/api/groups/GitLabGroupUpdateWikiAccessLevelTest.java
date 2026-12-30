package io.github.piotr_janczukowicz.gitlab.api.groups;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabGroupUpdateWikiAccessLevelTest extends AbstractClosedStringEnumTest<GitLabGroupUpdateWikiAccessLevel> {

    GitLabGroupUpdateWikiAccessLevelTest() {
        super(
                GitLabGroupUpdateWikiAccessLevel.class,
                GitLabGroupUpdateWikiAccessLevel::of,
                GitLabGroupUpdateWikiAccessLevel::value,
                "unknown-value");
    }
}
