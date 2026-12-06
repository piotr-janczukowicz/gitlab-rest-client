package io.github.piotr_janczukowicz.gitlab.api.personalaccesstokens;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedEnumTest;

@UnitTest
class GitLabPersonalAccessTokensGetSelfAssociationsMinAccessLevelTest
        extends AbstractClosedEnumTest<GitLabPersonalAccessTokensGetSelfAssociationsMinAccessLevel, Integer> {

    GitLabPersonalAccessTokensGetSelfAssociationsMinAccessLevelTest() {
        super(
                GitLabPersonalAccessTokensGetSelfAssociationsMinAccessLevel.class,
                GitLabPersonalAccessTokensGetSelfAssociationsMinAccessLevel::of,
                GitLabPersonalAccessTokensGetSelfAssociationsMinAccessLevel::value,
                -12_345);
    }
}
