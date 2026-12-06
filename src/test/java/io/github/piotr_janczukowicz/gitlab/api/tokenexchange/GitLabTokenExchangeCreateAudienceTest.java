package io.github.piotr_janczukowicz.gitlab.api.tokenexchange;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabTokenExchangeCreateAudienceTest extends AbstractClosedStringEnumTest<GitLabTokenExchangeCreateAudience> {

    GitLabTokenExchangeCreateAudienceTest() {
        super(
                GitLabTokenExchangeCreateAudience.class,
                GitLabTokenExchangeCreateAudience::of,
                GitLabTokenExchangeCreateAudience::value,
                "unknown-value");
    }
}
