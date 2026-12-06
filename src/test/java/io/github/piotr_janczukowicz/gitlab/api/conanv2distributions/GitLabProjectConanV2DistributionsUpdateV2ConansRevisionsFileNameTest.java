package io.github.piotr_janczukowicz.gitlab.api.conanv2distributions;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectConanV2DistributionsUpdateV2ConansRevisionsFileNameTest
        extends AbstractClosedStringEnumTest<GitLabProjectConanV2DistributionsUpdateV2ConansRevisionsFileName> {

    GitLabProjectConanV2DistributionsUpdateV2ConansRevisionsFileNameTest() {
        super(
                GitLabProjectConanV2DistributionsUpdateV2ConansRevisionsFileName.class,
                GitLabProjectConanV2DistributionsUpdateV2ConansRevisionsFileName::of,
                GitLabProjectConanV2DistributionsUpdateV2ConansRevisionsFileName::value,
                "unknown-value");
    }
}
