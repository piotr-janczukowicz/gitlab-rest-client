package io.github.piotr_janczukowicz.gitlab.api.codesuggestions;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabCodeSuggestionsCreateCompletionIntentTest
        extends AbstractClosedStringEnumTest<GitLabCodeSuggestionsCreateCompletionIntent> {

    GitLabCodeSuggestionsCreateCompletionIntentTest() {
        super(
                GitLabCodeSuggestionsCreateCompletionIntent.class,
                GitLabCodeSuggestionsCreateCompletionIntent::of,
                GitLabCodeSuggestionsCreateCompletionIntent::value,
                "unknown-value");
    }
}
