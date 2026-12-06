package io.github.piotr_janczukowicz.gitlab.api.datamanagement;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabDataManagementChecksumStateTest extends AbstractClosedStringEnumTest<GitLabDataManagementChecksumState> {

    GitLabDataManagementChecksumStateTest() {
        super(
                GitLabDataManagementChecksumState.class,
                GitLabDataManagementChecksumState::of,
                GitLabDataManagementChecksumState::value,
                "unknown-value");
    }
}
