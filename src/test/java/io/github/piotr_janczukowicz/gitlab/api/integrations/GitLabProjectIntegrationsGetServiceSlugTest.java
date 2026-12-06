package io.github.piotr_janczukowicz.gitlab.api.integrations;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectIntegrationsGetServiceSlugTest
        extends AbstractClosedStringEnumTest<GitLabProjectIntegrationsGetServiceSlug> {

    GitLabProjectIntegrationsGetServiceSlugTest() {
        super(
                GitLabProjectIntegrationsGetServiceSlug.class,
                GitLabProjectIntegrationsGetServiceSlug::of,
                GitLabProjectIntegrationsGetServiceSlug::value,
                "unknown-value");
    }
}
