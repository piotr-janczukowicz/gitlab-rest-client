package io.github.piotr_janczukowicz.gitlab.api.codesuggestions;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabCodeSuggestionsCreateCompletionGenerationTypeTest
        extends AbstractClosedStringEnumTest<GitLabCodeSuggestionsCreateCompletionGenerationType> {

    GitLabCodeSuggestionsCreateCompletionGenerationTypeTest() {
        super(
                GitLabCodeSuggestionsCreateCompletionGenerationType.class,
                GitLabCodeSuggestionsCreateCompletionGenerationType::of,
                GitLabCodeSuggestionsCreateCompletionGenerationType::value,
                "unknown-value");
    }
}
