package io.github.piotr_janczukowicz.gitlab.api.groups;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabGroupCreateEnabledGitAccessProtocolTest
        extends AbstractClosedStringEnumTest<GitLabGroupCreateEnabledGitAccessProtocol> {

    GitLabGroupCreateEnabledGitAccessProtocolTest() {
        super(
                GitLabGroupCreateEnabledGitAccessProtocol.class,
                GitLabGroupCreateEnabledGitAccessProtocol::of,
                GitLabGroupCreateEnabledGitAccessProtocol::value,
                "unknown-value");
    }
}
