package io.github.piotr_janczukowicz.gitlab.api.featureflaguserlists;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectFeatureFlagUserListsCreatePayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenNameIsNull() {
        final GitLabProjectFeatureFlagUserListsCreatePayloadBuilder builder =
                GitLabProjectFeatureFlagUserListsCreatePayloadBuilder.builder(
                                FeatureFlagUserListsCatalogFixtures.projectFeatureFlagUserListsCreatePayload())
                        .name(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("name");
    }

    @Test
    void constructor_shouldRefuseNull_whenUserXidsIsNull() {
        final GitLabProjectFeatureFlagUserListsCreatePayloadBuilder builder =
                GitLabProjectFeatureFlagUserListsCreatePayloadBuilder.builder(
                                FeatureFlagUserListsCatalogFixtures.projectFeatureFlagUserListsCreatePayload())
                        .userXids(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("userXids");
    }
}
