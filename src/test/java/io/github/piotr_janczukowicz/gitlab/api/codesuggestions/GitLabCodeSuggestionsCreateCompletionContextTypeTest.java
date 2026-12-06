package io.github.piotr_janczukowicz.gitlab.api.codesuggestions;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabCodeSuggestionsCreateCompletionContextTypeTest
        extends AbstractClosedStringEnumTest<GitLabCodeSuggestionsCreateCompletionContextType> {

    GitLabCodeSuggestionsCreateCompletionContextTypeTest() {
        super(
                GitLabCodeSuggestionsCreateCompletionContextType.class,
                GitLabCodeSuggestionsCreateCompletionContextType::of,
                GitLabCodeSuggestionsCreateCompletionContextType::value,
                "unknown-value");
    }
}
