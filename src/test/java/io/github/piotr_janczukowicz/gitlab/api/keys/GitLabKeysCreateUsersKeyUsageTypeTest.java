package io.github.piotr_janczukowicz.gitlab.api.keys;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabKeysCreateUsersKeyUsageTypeTest extends AbstractClosedStringEnumTest<GitLabKeysCreateUsersKeyUsageType> {

    GitLabKeysCreateUsersKeyUsageTypeTest() {
        super(
                GitLabKeysCreateUsersKeyUsageType.class,
                GitLabKeysCreateUsersKeyUsageType::of,
                GitLabKeysCreateUsersKeyUsageType::value,
                "unknown-value");
    }
}
