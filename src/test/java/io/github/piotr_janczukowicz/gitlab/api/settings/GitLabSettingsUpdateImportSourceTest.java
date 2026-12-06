package io.github.piotr_janczukowicz.gitlab.api.settings;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabSettingsUpdateImportSourceTest extends AbstractClosedStringEnumTest<GitLabSettingsUpdateImportSource> {

    GitLabSettingsUpdateImportSourceTest() {
        super(
                GitLabSettingsUpdateImportSource.class,
                GitLabSettingsUpdateImportSource::of,
                GitLabSettingsUpdateImportSource::value,
                "unknown-value");
    }
}
