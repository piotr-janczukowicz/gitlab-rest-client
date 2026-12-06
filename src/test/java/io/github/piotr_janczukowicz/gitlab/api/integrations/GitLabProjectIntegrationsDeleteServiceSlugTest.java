package io.github.piotr_janczukowicz.gitlab.api.integrations;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectIntegrationsDeleteServiceSlugTest
        extends AbstractClosedStringEnumTest<GitLabProjectIntegrationsDeleteServiceSlug> {

    GitLabProjectIntegrationsDeleteServiceSlugTest() {
        super(
                GitLabProjectIntegrationsDeleteServiceSlug.class,
                GitLabProjectIntegrationsDeleteServiceSlug::of,
                GitLabProjectIntegrationsDeleteServiceSlug::value,
                "unknown-value");
    }
}
