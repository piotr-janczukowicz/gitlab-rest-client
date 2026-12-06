package io.github.piotr_janczukowicz.gitlab.api.settings;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabSettingsUpdateEnabledGitAccessProtocolTest
        extends AbstractClosedStringEnumTest<GitLabSettingsUpdateEnabledGitAccessProtocol> {

    GitLabSettingsUpdateEnabledGitAccessProtocolTest() {
        super(
                GitLabSettingsUpdateEnabledGitAccessProtocol.class,
                GitLabSettingsUpdateEnabledGitAccessProtocol::of,
                GitLabSettingsUpdateEnabledGitAccessProtocol::value,
                "unknown-value");
    }
}
