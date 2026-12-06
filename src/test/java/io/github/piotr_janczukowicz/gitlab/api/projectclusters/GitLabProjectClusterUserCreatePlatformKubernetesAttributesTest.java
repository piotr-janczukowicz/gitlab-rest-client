package io.github.piotr_janczukowicz.gitlab.api.projectclusters;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectClusterUserCreatePlatformKubernetesAttributesTest {

    @Test
    void constructor_shouldRefuseNull_whenApiUrlIsNull() {
        final GitLabProjectClusterUserCreatePlatformKubernetesAttributesBuilder builder =
                GitLabProjectClusterUserCreatePlatformKubernetesAttributesBuilder.builder(
                                ProjectClustersCatalogFixtures.projectClusterUserCreatePlatformKubernetesAttributes())
                        .apiUrl(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("apiUrl");
    }

    @Test
    void constructor_shouldRefuse_whenApiUrlIsTooShort() {
        final GitLabProjectClusterUserCreatePlatformKubernetesAttributesBuilder builder =
                GitLabProjectClusterUserCreatePlatformKubernetesAttributesBuilder.builder(
                                ProjectClustersCatalogFixtures.projectClusterUserCreatePlatformKubernetesAttributes())
                        .apiUrl("");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenApiUrlHasTheMinimumLength() {
        final GitLabProjectClusterUserCreatePlatformKubernetesAttributesBuilder builder =
                GitLabProjectClusterUserCreatePlatformKubernetesAttributesBuilder.builder(
                                ProjectClustersCatalogFixtures.projectClusterUserCreatePlatformKubernetesAttributes())
                        .apiUrl("x".repeat(1));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuseNull_whenTokenIsNull() {
        final GitLabProjectClusterUserCreatePlatformKubernetesAttributesBuilder builder =
                GitLabProjectClusterUserCreatePlatformKubernetesAttributesBuilder.builder(
                                ProjectClustersCatalogFixtures.projectClusterUserCreatePlatformKubernetesAttributes())
                        .token(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("token");
    }

    @Test
    void toString_shouldMaskTheValue_whenTokenIsACredential() {
        final GitLabProjectClusterUserCreatePlatformKubernetesAttributes value =
                GitLabProjectClusterUserCreatePlatformKubernetesAttributesBuilder.builder(
                                ProjectClustersCatalogFixtures.projectClusterUserCreatePlatformKubernetesAttributes())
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
