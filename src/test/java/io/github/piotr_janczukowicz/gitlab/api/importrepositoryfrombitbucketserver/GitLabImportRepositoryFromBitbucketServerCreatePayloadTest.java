package io.github.piotr_janczukowicz.gitlab.api.importrepositoryfrombitbucketserver;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitLabImportRepositoryFromBitbucketServerCreatePayloadTest {

    private static GitLabImportRepositoryFromBitbucketServerCreatePayloadBuilder valid() {
        return GitLabImportRepositoryFromBitbucketServerCreatePayloadBuilder.builder(
                ImportRepositoryFromBitbucketServerCatalogFixtures.importRepositoryFromBitbucketServerCreatePayload());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("bitbucketServerUrl", valid().bitbucketServerUrl(null)),
                Arguments.of("bitbucketServerUsername", valid().bitbucketServerUsername(null)),
                Arguments.of("personalAccessToken", valid().personalAccessToken(null)),
                Arguments.of("bitbucketServerProject", valid().bitbucketServerProject(null)),
                Arguments.of("bitbucketServerRepo", valid().bitbucketServerRepo(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitLabImportRepositoryFromBitbucketServerCreatePayloadBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }

    @Test
    void toString_shouldMaskTheValue_whenPersonalAccessTokenIsACredential() {
        final GitLabImportRepositoryFromBitbucketServerCreatePayload value =
                GitLabImportRepositoryFromBitbucketServerCreatePayloadBuilder.builder(
                                ImportRepositoryFromBitbucketServerCatalogFixtures
                                        .importRepositoryFromBitbucketServerCreatePayload())
                        .personalAccessToken("s3cr3t-pr0be")
                        .build();

        final String text = value.toString();

        assertSoftly(softly -> {
            softly.assertThat(text).contains("personalAccessToken=<redacted>");
            softly.assertThat(text).doesNotContain("s3cr3t-pr0be");
            softly.assertThat(value.personalAccessToken()).isEqualTo("s3cr3t-pr0be");
        });
    }
}
