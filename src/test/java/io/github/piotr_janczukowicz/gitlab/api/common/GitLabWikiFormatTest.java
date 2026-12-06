package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabWikiFormatTest extends AbstractOpenStringEnumTest<GitLabWikiFormat> {

    GitLabWikiFormatTest() {
        super(
                GitLabWikiFormat.class,
                GitLabWikiFormat::of,
                GitLabWikiFormat::value,
                "unknown-value",
                GitLabWikiFormat.UNRECOGNIZED);
    }
}
