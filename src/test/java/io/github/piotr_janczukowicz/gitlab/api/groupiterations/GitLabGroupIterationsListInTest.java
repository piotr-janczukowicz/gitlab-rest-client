package io.github.piotr_janczukowicz.gitlab.api.groupiterations;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabGroupIterationsListInTest extends AbstractClosedStringEnumTest<GitLabGroupIterationsListIn> {

    GitLabGroupIterationsListInTest() {
        super(
                GitLabGroupIterationsListIn.class,
                GitLabGroupIterationsListIn::of,
                GitLabGroupIterationsListIn::value,
                "unknown-value");
    }
}
