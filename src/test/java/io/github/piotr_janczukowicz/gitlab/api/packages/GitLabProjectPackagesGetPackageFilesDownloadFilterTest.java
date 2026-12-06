package io.github.piotr_janczukowicz.gitlab.api.packages;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectPackagesGetPackageFilesDownloadFilterTest {

    @Test
    void toQueryParameters_shouldHoldEveryGivenParameterUnderItsWireName() {
        final GitLabProjectPackagesGetPackageFilesDownloadFilter filter =
                GitLabProjectPackagesGetPackageFilesDownloadFilterBuilder.builder()
                        .downloadMode(GitLabProjectPackagesGetPackageFilesDownloadMode.PROXY)
                        .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("download_mode", "proxy"));
    }

    @Test
    void toQueryParameters_shouldBeEmpty_whenNoParameterIsSet() {
        final GitLabProjectPackagesGetPackageFilesDownloadFilter filter =
                GitLabProjectPackagesGetPackageFilesDownloadFilter.empty();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).isEmpty();
    }
}
