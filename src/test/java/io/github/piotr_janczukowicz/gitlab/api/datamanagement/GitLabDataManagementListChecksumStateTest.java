package io.github.piotr_janczukowicz.gitlab.api.datamanagement;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabDataManagementListChecksumStateTest
        extends AbstractClosedStringEnumTest<GitLabDataManagementListChecksumState> {

    GitLabDataManagementListChecksumStateTest() {
        super(
                GitLabDataManagementListChecksumState.class,
                GitLabDataManagementListChecksumState::of,
                GitLabDataManagementListChecksumState::value,
                "unknown-value");
    }
}
