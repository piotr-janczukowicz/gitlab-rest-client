package io.github.piotr_janczukowicz.gitlab.api.gitlabduochatcompletions;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabDuoChatCompletionsCreateAdditionalContextCategoryTest
        extends AbstractClosedStringEnumTest<GitLabDuoChatCompletionsCreateAdditionalContextCategory> {

    GitLabDuoChatCompletionsCreateAdditionalContextCategoryTest() {
        super(
                GitLabDuoChatCompletionsCreateAdditionalContextCategory.class,
                GitLabDuoChatCompletionsCreateAdditionalContextCategory::of,
                GitLabDuoChatCompletionsCreateAdditionalContextCategory::value,
                "unknown-value");
    }
}
