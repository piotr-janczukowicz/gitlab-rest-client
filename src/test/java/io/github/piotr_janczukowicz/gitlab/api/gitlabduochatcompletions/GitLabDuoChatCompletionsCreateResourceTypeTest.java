package io.github.piotr_janczukowicz.gitlab.api.gitlabduochatcompletions;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabDuoChatCompletionsCreateResourceTypeTest
        extends AbstractClosedStringEnumTest<GitLabDuoChatCompletionsCreateResourceType> {

    GitLabDuoChatCompletionsCreateResourceTypeTest() {
        super(
                GitLabDuoChatCompletionsCreateResourceType.class,
                GitLabDuoChatCompletionsCreateResourceType::of,
                GitLabDuoChatCompletionsCreateResourceType::value,
                "unknown-value");
    }
}
