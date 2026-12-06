package io.github.piotr_janczukowicz.gitlab.api.search;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabGroupSearchListFieldTest extends AbstractClosedStringEnumTest<GitLabGroupSearchListField> {

    GitLabGroupSearchListFieldTest() {
        super(
                GitLabGroupSearchListField.class,
                GitLabGroupSearchListField::of,
                GitLabGroupSearchListField::value,
                "unknown-value");
    }
}
