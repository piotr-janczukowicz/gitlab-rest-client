package io.github.piotr_janczukowicz.gitlab.api.search;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectSearchListFieldTest extends AbstractClosedStringEnumTest<GitLabProjectSearchListField> {

    GitLabProjectSearchListFieldTest() {
        super(
                GitLabProjectSearchListField.class,
                GitLabProjectSearchListField::of,
                GitLabProjectSearchListField::value,
                "unknown-value");
    }
}
