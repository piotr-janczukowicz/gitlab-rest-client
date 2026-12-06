package io.github.piotr_janczukowicz.gitlab.api.iterations;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectIterationsListInTest extends AbstractClosedStringEnumTest<GitLabProjectIterationsListIn> {

    GitLabProjectIterationsListInTest() {
        super(
                GitLabProjectIterationsListIn.class,
                GitLabProjectIterationsListIn::of,
                GitLabProjectIterationsListIn::value,
                "unknown-value");
    }
}
