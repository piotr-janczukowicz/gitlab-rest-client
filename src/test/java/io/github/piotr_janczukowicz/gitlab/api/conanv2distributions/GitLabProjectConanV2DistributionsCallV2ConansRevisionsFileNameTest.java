package io.github.piotr_janczukowicz.gitlab.api.conanv2distributions;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectConanV2DistributionsCallV2ConansRevisionsFileNameTest
        extends AbstractClosedStringEnumTest<GitLabProjectConanV2DistributionsCallV2ConansRevisionsFileName> {

    GitLabProjectConanV2DistributionsCallV2ConansRevisionsFileNameTest() {
        super(
                GitLabProjectConanV2DistributionsCallV2ConansRevisionsFileName.class,
                GitLabProjectConanV2DistributionsCallV2ConansRevisionsFileName::of,
                GitLabProjectConanV2DistributionsCallV2ConansRevisionsFileName::value,
                "unknown-value");
    }
}
