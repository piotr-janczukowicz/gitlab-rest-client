package io.github.piotr_janczukowicz.gitlab.api.settings;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedEnumTest;

@UnitTest
class GitLabSettingsUpdateLoggingFieldSchemaVersionTest
        extends AbstractClosedEnumTest<GitLabSettingsUpdateLoggingFieldSchemaVersion, Integer> {

    GitLabSettingsUpdateLoggingFieldSchemaVersionTest() {
        super(
                GitLabSettingsUpdateLoggingFieldSchemaVersion.class,
                GitLabSettingsUpdateLoggingFieldSchemaVersion::of,
                GitLabSettingsUpdateLoggingFieldSchemaVersion::value,
                -12_345);
    }
}
