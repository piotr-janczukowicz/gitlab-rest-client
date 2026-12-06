package io.github.piotr_janczukowicz.gitlab.api.packages;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.api.common.GitLabPackageType;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectPackagesListFilterTest {

    @Test
    void toQueryParameters_shouldHoldEveryGivenParameterUnderItsWireName() {
        final GitLabProjectPackagesListFilter filter = GitLabProjectPackagesListFilterBuilder.builder()
                .orderBy(GitLabProjectPackagesListOrderBy.CREATED_AT)
                .sort(GitLabProjectPackagesListSort.ASC)
                .packageType(GitLabPackageType.MAVEN)
                .packageName("package_name")
                .packageVersion("package_version")
                .includeVersionless(true)
                .status(GitLabProjectPackagesListStatus.DEFAULT)
                .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query)
                .containsExactly(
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
        final GitLabProjectPackagesListFilter filter = GitLabProjectPackagesListFilterBuilder.builder()
                .orderBy(GitLabProjectPackagesListOrderBy.CREATED_AT)
                .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("order_by", "created_at"));
    }

    @Test
    void toQueryParameters_shouldBeEmpty_whenNoParameterIsSet() {
        final GitLabProjectPackagesListFilter filter = GitLabProjectPackagesListFilter.empty();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).isEmpty();
    }
}
