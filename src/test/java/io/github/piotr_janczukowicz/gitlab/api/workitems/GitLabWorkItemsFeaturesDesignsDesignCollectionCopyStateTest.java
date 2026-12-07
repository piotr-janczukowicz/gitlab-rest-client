package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabWorkItemsFeaturesDesignsDesignCollectionCopyStateTest
        extends AbstractOpenStringEnumTest<GitLabWorkItemsFeaturesDesignsDesignCollectionCopyState> {

    GitLabWorkItemsFeaturesDesignsDesignCollectionCopyStateTest() {
        super(
                GitLabWorkItemsFeaturesDesignsDesignCollectionCopyState.class,
                GitLabWorkItemsFeaturesDesignsDesignCollectionCopyState::of,
                GitLabWorkItemsFeaturesDesignsDesignCollectionCopyState::value,
                "unknown-value",
                GitLabWorkItemsFeaturesDesignsDesignCollectionCopyState.UNRECOGNIZED);
    }
}
