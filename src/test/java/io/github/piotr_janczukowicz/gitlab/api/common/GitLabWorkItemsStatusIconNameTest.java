package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabWorkItemsStatusIconNameTest extends AbstractOpenStringEnumTest<GitLabWorkItemsStatusIconName> {

    GitLabWorkItemsStatusIconNameTest() {
        super(
                GitLabWorkItemsStatusIconName.class,
                GitLabWorkItemsStatusIconName::of,
                GitLabWorkItemsStatusIconName::value,
                "unknown-value",
                GitLabWorkItemsStatusIconName.UNRECOGNIZED);
    }
}
