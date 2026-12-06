package io.github.piotr_janczukowicz.gitlab.api.personalaccesstokens;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabPersonalAccessTokenCreateGranularScopeTest {

    @Test
    void constructor_shouldRefuseNull_whenAccessIsNull() {
        final GitLabPersonalAccessTokenCreateGranularScopeBuilder builder =
                GitLabPersonalAccessTokenCreateGranularScopeBuilder.builder(
                                PersonalAccessTokensCatalogFixtures.personalAccessTokenCreateGranularScope())
                        .access(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("access");
    }

    @Test
    void constructor_shouldRefuseNull_whenPermissionsIsNull() {
        final GitLabPersonalAccessTokenCreateGranularScopeBuilder builder =
                GitLabPersonalAccessTokenCreateGranularScopeBuilder.builder(
                                PersonalAccessTokensCatalogFixtures.personalAccessTokenCreateGranularScope())
                        .permissions(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("permissions");
    }

    @Test
    void constructor_shouldCopyPermissions_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitLabPersonalAccessTokenCreateGranularScope value =
                GitLabPersonalAccessTokenCreateGranularScopeBuilder.builder(
                                PersonalAccessTokensCatalogFixtures.personalAccessTokenCreateGranularScope())
                        .permissions(source)
                        .build();

        source.clear();

        assertThat(value.permissions()).isEqualTo(List.of("item-0"));
    }

    @Test
    void constructor_shouldCopyProjectIds_whenSourceChanges() {
        final List<Long> source = new ArrayList<>(List.of(1L));
        final GitLabPersonalAccessTokenCreateGranularScope value =
                GitLabPersonalAccessTokenCreateGranularScopeBuilder.builder(
                                PersonalAccessTokensCatalogFixtures.personalAccessTokenCreateGranularScope())
                        .projectIds(source)
                        .build();

        source.clear();

        assertThat(value.projectIds()).isEqualTo(List.of(1L));
    }

    @Test
    void constructor_shouldCopyGroupIds_whenSourceChanges() {
        final List<Long> source = new ArrayList<>(List.of(1L));
        final GitLabPersonalAccessTokenCreateGranularScope value =
                GitLabPersonalAccessTokenCreateGranularScopeBuilder.builder(
                                PersonalAccessTokensCatalogFixtures.personalAccessTokenCreateGranularScope())
                        .groupIds(source)
                        .build();

        source.clear();

        assertThat(value.groupIds()).isEqualTo(List.of(1L));
    }
}
