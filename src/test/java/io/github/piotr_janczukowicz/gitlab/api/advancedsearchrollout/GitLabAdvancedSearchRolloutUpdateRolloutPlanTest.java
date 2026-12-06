package io.github.piotr_janczukowicz.gitlab.api.advancedsearchrollout;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabAdvancedSearchRolloutUpdateRolloutPlanTest
        extends AbstractClosedStringEnumTest<GitLabAdvancedSearchRolloutUpdateRolloutPlan> {

    GitLabAdvancedSearchRolloutUpdateRolloutPlanTest() {
        super(
                GitLabAdvancedSearchRolloutUpdateRolloutPlan.class,
                GitLabAdvancedSearchRolloutUpdateRolloutPlan::of,
                GitLabAdvancedSearchRolloutUpdateRolloutPlan::value,
                "unknown-value");
    }
}
