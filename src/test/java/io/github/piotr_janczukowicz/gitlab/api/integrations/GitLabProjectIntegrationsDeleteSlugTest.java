package io.github.piotr_janczukowicz.gitlab.api.integrations;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectIntegrationsDeleteSlugTest
        extends AbstractClosedStringEnumTest<GitLabProjectIntegrationsDeleteSlug> {

    GitLabProjectIntegrationsDeleteSlugTest() {
        super(
                GitLabProjectIntegrationsDeleteSlug.class,
                GitLabProjectIntegrationsDeleteSlug::of,
                GitLabProjectIntegrationsDeleteSlug::value,
                "unknown-value");
    }
}
