package io.github.piotr_janczukowicz.gitlab.api.integrations;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectIntegrationsGetSlugTest extends AbstractClosedStringEnumTest<GitLabProjectIntegrationsGetSlug> {

    GitLabProjectIntegrationsGetSlugTest() {
        super(
                GitLabProjectIntegrationsGetSlug.class,
                GitLabProjectIntegrationsGetSlug::of,
                GitLabProjectIntegrationsGetSlug::value,
                "unknown-value");
    }
}
