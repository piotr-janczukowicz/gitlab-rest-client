package io.github.piotr_janczukowicz.gitlab.api.draftnotes;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectDraftNotesUpdatePositionTypeTest
        extends AbstractClosedStringEnumTest<GitLabProjectDraftNotesUpdatePositionType> {

    GitLabProjectDraftNotesUpdatePositionTypeTest() {
        super(
                GitLabProjectDraftNotesUpdatePositionType.class,
                GitLabProjectDraftNotesUpdatePositionType::of,
                GitLabProjectDraftNotesUpdatePositionType::value,
                "unknown-value");
    }
}
