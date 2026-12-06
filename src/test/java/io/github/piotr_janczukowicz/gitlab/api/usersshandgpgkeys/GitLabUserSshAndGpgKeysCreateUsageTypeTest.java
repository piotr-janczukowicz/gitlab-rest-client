package io.github.piotr_janczukowicz.gitlab.api.usersshandgpgkeys;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabUserSshAndGpgKeysCreateUsageTypeTest
        extends AbstractClosedStringEnumTest<GitLabUserSshAndGpgKeysCreateUsageType> {

    GitLabUserSshAndGpgKeysCreateUsageTypeTest() {
        super(
                GitLabUserSshAndGpgKeysCreateUsageType.class,
                GitLabUserSshAndGpgKeysCreateUsageType::of,
                GitLabUserSshAndGpgKeysCreateUsageType::value,
                "unknown-value");
    }
}
