package io.github.piotr_janczukowicz.gitlab.api.groupintegrations;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabGroupIntegrationsDeleteSlugTest extends AbstractClosedStringEnumTest<GitLabGroupIntegrationsDeleteSlug> {

    GitLabGroupIntegrationsDeleteSlugTest() {
        super(
                GitLabGroupIntegrationsDeleteSlug.class,
                GitLabGroupIntegrationsDeleteSlug::of,
                GitLabGroupIntegrationsDeleteSlug::value,
                "unknown-value");
    }
}
