package io.github.piotr_janczukowicz.gitlab.api.attestations;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabSupplyChainAttestationSigningMethodTest
        extends AbstractOpenStringEnumTest<GitLabSupplyChainAttestationSigningMethod> {

    GitLabSupplyChainAttestationSigningMethodTest() {
        super(
                GitLabSupplyChainAttestationSigningMethod.class,
                GitLabSupplyChainAttestationSigningMethod::of,
                GitLabSupplyChainAttestationSigningMethod::value,
                "unknown-value",
                GitLabSupplyChainAttestationSigningMethod.UNRECOGNIZED);
    }
}
