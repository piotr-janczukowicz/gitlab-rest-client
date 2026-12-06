package io.github.piotr_janczukowicz.gitlab.api.groups;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.api.common.GitLabPackageType;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabGroupListPackagesFilterTest {

    @Test
    void toQueryParameters_shouldHoldEveryGivenParameterUnderItsWireName() {
        final GitLabGroupListPackagesFilter filter = GitLabGroupListPackagesFilterBuilder.builder()
                .excludeSubgroups(true)
                .orderBy(GitLabGroupListPackagesOrderBy.CREATED_AT)
                .sort(GitLabGroupListPackagesSort.ASC)
                .packageType(GitLabPackageType.MAVEN)
                .packageName("package_name")
                .packageVersion("package_version")
                .includeVersionless(true)
                .status(GitLabGroupListPackagesStatus.DEFAULT)
                .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query)
                .containsExactly(
                        Map.entry("exclude_subgroups", "true"),
                        Map.entry("order_by", "created_at"),
                        Map.entry("sort", "asc"),
                        Map.entry("package_type", "maven"),
                        Map.entry("package_name", "package_name"),
                        Map.entry("package_version", "package_version"),
                        Map.entry("include_versionless", "true"),
                        Map.entry("status", "default"));
    }

    @Test
    void toQueryParameters_shouldSkipNull_whenOnlyOneParameterIsSet() {
        final GitLabGroupListPackagesFilter filter = GitLabGroupListPackagesFilterBuilder.builder()
                .excludeSubgroups(true)
                .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("exclude_subgroups", "true"));
    }

    @Test
    void toQueryParameters_shouldBeEmpty_whenNoParameterIsSet() {
        final GitLabGroupListPackagesFilter filter = GitLabGroupListPackagesFilter.empty();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).isEmpty();
    }
}
