package io.github.piotr_janczukowicz.gitlab.api.commits;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectCommitsListOrderTest extends AbstractClosedStringEnumTest<GitLabProjectCommitsListOrder> {

    GitLabProjectCommitsListOrderTest() {
        super(
                GitLabProjectCommitsListOrder.class,
                GitLabProjectCommitsListOrder::of,
                GitLabProjectCommitsListOrder::value,
                "unknown-value");
    }
}
