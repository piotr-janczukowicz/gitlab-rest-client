package io.github.piotr_janczukowicz.gitlab.api.terraformmodules;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectTerraformModulesCallByModuleVersionFilterTest {

    @Test
    void toQueryParameters_shouldHoldEveryGivenParameterUnderItsWireName() {
        final GitLabProjectTerraformModulesCallByModuleVersionFilter filter =
                GitLabProjectTerraformModulesCallByModuleVersionFilterBuilder.builder()
                        .terraformGet(GitLabProjectTerraformModulesCallByModuleVersionTerraformGet.N_1)
                        .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("terraform-get", "1"));
    }

    @Test
    void toQueryParameters_shouldBeEmpty_whenNoParameterIsSet() {
        final GitLabProjectTerraformModulesCallByModuleVersionFilter filter =
                GitLabProjectTerraformModulesCallByModuleVersionFilter.empty();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).isEmpty();
    }
}
