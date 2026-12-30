package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectCreateWikiAccessLevelTest extends AbstractClosedStringEnumTest<GitLabProjectCreateWikiAccessLevel> {

    GitLabProjectCreateWikiAccessLevelTest() {
        super(
                GitLabProjectCreateWikiAccessLevel.class,
                GitLabProjectCreateWikiAccessLevel::of,
                GitLabProjectCreateWikiAccessLevel::value,
                "unknown-value");
    }
}
