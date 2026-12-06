package io.github.piotr_janczukowicz.gitlab.api.terraformstate;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectTerraformStateRuleCreatePayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenStateNameIsNull() {
        final GitLabProjectTerraformStateRuleCreatePayloadBuilder builder =
                GitLabProjectTerraformStateRuleCreatePayloadBuilder.builder(
                                TerraformStateCatalogFixtures.projectTerraformStateRuleCreatePayload())
                        .stateName(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("stateName");
    }

    @Test
    void constructor_shouldRefuse_whenStateNameIsTooLong() {
        final GitLabProjectTerraformStateRuleCreatePayloadBuilder builder =
                GitLabProjectTerraformStateRuleCreatePayloadBuilder.builder(
                                TerraformStateCatalogFixtures.projectTerraformStateRuleCreatePayload())
                        .stateName("x".repeat(256));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenStateNameHasTheMaximumLength() {
        final GitLabProjectTerraformStateRuleCreatePayloadBuilder builder =
                GitLabProjectTerraformStateRuleCreatePayloadBuilder.builder(
                                TerraformStateCatalogFixtures.projectTerraformStateRuleCreatePayload())
                        .stateName("x".repeat(255));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuseNull_whenMinimumAccessLevelForWriteIsNull() {
        final GitLabProjectTerraformStateRuleCreatePayloadBuilder builder =
                GitLabProjectTerraformStateRuleCreatePayloadBuilder.builder(
                                TerraformStateCatalogFixtures.projectTerraformStateRuleCreatePayload())
                        .minimumAccessLevelForWrite(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("minimumAccessLevelForWrite");
    }
}
