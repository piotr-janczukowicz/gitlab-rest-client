package io.github.piotr_janczukowicz.gitlab.api.saml;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabGroupSamlCreatePayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenSamlGroupNameIsNull() {
        final GitLabGroupSamlCreatePayloadBuilder builder = GitLabGroupSamlCreatePayloadBuilder.builder(
                        SamlCatalogFixtures.groupSamlCreatePayload())
                .samlGroupName(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("samlGroupName");
    }

    @Test
    void constructor_shouldRefuseNull_whenAccessLevelIsNull() {
        final GitLabGroupSamlCreatePayloadBuilder builder = GitLabGroupSamlCreatePayloadBuilder.builder(
                        SamlCatalogFixtures.groupSamlCreatePayload())
                .accessLevel(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("accessLevel");
    }
}
