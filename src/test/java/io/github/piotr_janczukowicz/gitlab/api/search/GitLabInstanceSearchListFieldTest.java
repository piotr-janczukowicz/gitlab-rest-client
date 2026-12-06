package io.github.piotr_janczukowicz.gitlab.api.search;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabInstanceSearchListFieldTest extends AbstractClosedStringEnumTest<GitLabInstanceSearchListField> {

    GitLabInstanceSearchListFieldTest() {
        super(
                GitLabInstanceSearchListField.class,
                GitLabInstanceSearchListField::of,
                GitLabInstanceSearchListField::value,
                "unknown-value");
    }
}
