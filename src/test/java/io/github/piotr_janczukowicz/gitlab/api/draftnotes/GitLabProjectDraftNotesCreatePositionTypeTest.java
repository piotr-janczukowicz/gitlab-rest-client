package io.github.piotr_janczukowicz.gitlab.api.draftnotes;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectDraftNotesCreatePositionTypeTest
        extends AbstractClosedStringEnumTest<GitLabProjectDraftNotesCreatePositionType> {

    GitLabProjectDraftNotesCreatePositionTypeTest() {
        super(
                GitLabProjectDraftNotesCreatePositionType.class,
                GitLabProjectDraftNotesCreatePositionType::of,
                GitLabProjectDraftNotesCreatePositionType::value,
                "unknown-value");
    }
}
