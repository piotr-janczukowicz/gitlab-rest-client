package io.github.piotr_janczukowicz.gitlab.api.geo;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabGeoInfoRefsReceivePackPayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenSecretTokenIsNull() {
        final GitLabGeoInfoRefsReceivePackPayloadBuilder builder = GitLabGeoInfoRefsReceivePackPayloadBuilder.builder(
                        GeoCatalogFixtures.geoInfoRefsReceivePackPayload())
                .secretToken(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("secretToken");
    }

    @Test
    void constructor_shouldRefuseNull_whenDataIsNull() {
        final GitLabGeoInfoRefsReceivePackPayloadBuilder builder = GitLabGeoInfoRefsReceivePackPayloadBuilder.builder(
                        GeoCatalogFixtures.geoInfoRefsReceivePackPayload())
                .data(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("data");
    }

    @Test
    void toString_shouldMaskTheValue_whenSecretTokenIsACredential() {
        final GitLabGeoInfoRefsReceivePackPayload value = GitLabGeoInfoRefsReceivePackPayloadBuilder.builder(
                        GeoCatalogFixtures.geoInfoRefsReceivePackPayload())
                .secretToken("s3cr3t-pr0be")
                .build();

        final String text = value.toString();

        assertSoftly(softly -> {
            softly.assertThat(text).contains("secretToken=<redacted>");
            softly.assertThat(text).doesNotContain("s3cr3t-pr0be");
            softly.assertThat(value.secretToken()).isEqualTo("s3cr3t-pr0be");
        });
    }
}
