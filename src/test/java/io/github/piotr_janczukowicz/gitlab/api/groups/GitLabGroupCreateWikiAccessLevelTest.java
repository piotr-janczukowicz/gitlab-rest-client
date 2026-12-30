package io.github.piotr_janczukowicz.gitlab.api.groups;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabGroupCreateWikiAccessLevelTest extends AbstractClosedStringEnumTest<GitLabGroupCreateWikiAccessLevel> {

    GitLabGroupCreateWikiAccessLevelTest() {
        super(
                GitLabGroupCreateWikiAccessLevel.class,
                GitLabGroupCreateWikiAccessLevel::of,
                GitLabGroupCreateWikiAccessLevel::value,
                "unknown-value");
    }
}
