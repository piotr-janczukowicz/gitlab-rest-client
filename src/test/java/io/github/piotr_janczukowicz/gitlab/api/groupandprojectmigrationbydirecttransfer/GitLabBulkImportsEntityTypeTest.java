package io.github.piotr_janczukowicz.gitlab.api.groupandprojectmigrationbydirecttransfer;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabBulkImportsEntityTypeTest extends AbstractOpenStringEnumTest<GitLabBulkImportsEntityType> {

    GitLabBulkImportsEntityTypeTest() {
        super(
                GitLabBulkImportsEntityType.class,
                GitLabBulkImportsEntityType::of,
                GitLabBulkImportsEntityType::value,
                "unknown-value",
                GitLabBulkImportsEntityType.UNRECOGNIZED);
    }
}
