package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabVerificationStatusVerificationStatusTest
        extends AbstractClosedStringEnumTest<GitLabVerificationStatusVerificationStatus> {

    GitLabVerificationStatusVerificationStatusTest() {
        super(
                GitLabVerificationStatusVerificationStatus.class,
                GitLabVerificationStatusVerificationStatus::of,
                GitLabVerificationStatusVerificationStatus::value,
                "unknown-value");
    }
}
