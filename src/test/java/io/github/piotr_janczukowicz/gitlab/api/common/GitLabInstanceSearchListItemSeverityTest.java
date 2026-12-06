package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabInstanceSearchListItemSeverityTest
        extends AbstractOpenStringEnumTest<GitLabInstanceSearchListItemSeverity> {

    GitLabInstanceSearchListItemSeverityTest() {
        super(
                GitLabInstanceSearchListItemSeverity.class,
                GitLabInstanceSearchListItemSeverity::of,
                GitLabInstanceSearchListItemSeverity::value,
                "unknown-value",
                GitLabInstanceSearchListItemSeverity.UNRECOGNIZED);
    }
}
