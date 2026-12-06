package io.github.piotr_janczukowicz.gitlab.api.projectaliases;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectAliasesCreatePayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenProjectIdIsNull() {
        final GitLabProjectAliasesCreatePayloadBuilder builder = GitLabProjectAliasesCreatePayloadBuilder.builder(
                        ProjectAliasesCatalogFixtures.projectAliasesCreatePayload())
                .projectId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("projectId");
    }

    @Test
    void constructor_shouldRefuseNull_whenNameIsNull() {
        final GitLabProjectAliasesCreatePayloadBuilder builder = GitLabProjectAliasesCreatePayloadBuilder.builder(
                        ProjectAliasesCatalogFixtures.projectAliasesCreatePayload())
                .name(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("name");
    }
}
