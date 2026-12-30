package io.github.piotr_janczukowicz.gitlab.api.groups;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabGroupUpdateEnabledGitAccessProtocolTest
        extends AbstractClosedStringEnumTest<GitLabGroupUpdateEnabledGitAccessProtocol> {

    GitLabGroupUpdateEnabledGitAccessProtocolTest() {
        super(
                GitLabGroupUpdateEnabledGitAccessProtocol.class,
                GitLabGroupUpdateEnabledGitAccessProtocol::of,
                GitLabGroupUpdateEnabledGitAccessProtocol::value,
                "unknown-value");
    }
}
