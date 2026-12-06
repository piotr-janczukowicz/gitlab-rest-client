package io.github.piotr_janczukowicz.gitlab.api.groups;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabGroupClusterUserCreatePlatformKubernetesAttributesTest {

    @Test
    void constructor_shouldRefuseNull_whenApiUrlIsNull() {
        final GitLabGroupClusterUserCreatePlatformKubernetesAttributesBuilder builder =
                GitLabGroupClusterUserCreatePlatformKubernetesAttributesBuilder.builder(
                                GroupsCatalogFixtures.groupClusterUserCreatePlatformKubernetesAttributes())
                        .apiUrl(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("apiUrl");
    }

    @Test
    void constructor_shouldRefuse_whenApiUrlIsTooShort() {
        final GitLabGroupClusterUserCreatePlatformKubernetesAttributesBuilder builder =
                GitLabGroupClusterUserCreatePlatformKubernetesAttributesBuilder.builder(
                                GroupsCatalogFixtures.groupClusterUserCreatePlatformKubernetesAttributes())
                        .apiUrl("");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenApiUrlHasTheMinimumLength() {
        final GitLabGroupClusterUserCreatePlatformKubernetesAttributesBuilder builder =
                GitLabGroupClusterUserCreatePlatformKubernetesAttributesBuilder.builder(
                                GroupsCatalogFixtures.groupClusterUserCreatePlatformKubernetesAttributes())
                        .apiUrl("x".repeat(1));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuseNull_whenTokenIsNull() {
        final GitLabGroupClusterUserCreatePlatformKubernetesAttributesBuilder builder =
                GitLabGroupClusterUserCreatePlatformKubernetesAttributesBuilder.builder(
                                GroupsCatalogFixtures.groupClusterUserCreatePlatformKubernetesAttributes())
                        .token(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("token");
    }

    @Test
    void toString_shouldMaskTheValue_whenTokenIsACredential() {
        final GitLabGroupClusterUserCreatePlatformKubernetesAttributes value =
                GitLabGroupClusterUserCreatePlatformKubernetesAttributesBuilder.builder(
                                GroupsCatalogFixtures.groupClusterUserCreatePlatformKubernetesAttributes())
                        .token("s3cr3t-pr0be")
                        .build();

        final String text = value.toString();

        assertSoftly(softly -> {
            softly.assertThat(text).contains("token=<redacted>");
            softly.assertThat(text).doesNotContain("s3cr3t-pr0be");
            softly.assertThat(value.token()).isEqualTo("s3cr3t-pr0be");
        });
    }
}
