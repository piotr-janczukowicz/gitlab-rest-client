package io.github.piotr_janczukowicz.gitlab.api.advancedsearchrollout;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabAdvancedSearchRolloutUpdateRollbackPlanTest
        extends AbstractClosedStringEnumTest<GitLabAdvancedSearchRolloutUpdateRollbackPlan> {

    GitLabAdvancedSearchRolloutUpdateRollbackPlanTest() {
        super(
                GitLabAdvancedSearchRolloutUpdateRollbackPlan.class,
                GitLabAdvancedSearchRolloutUpdateRollbackPlan::of,
                GitLabAdvancedSearchRolloutUpdateRollbackPlan::value,
                "unknown-value");
    }
}
