package io.github.piotr_janczukowicz.gitlab.api.importrepositoryfromgithub;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.HashMap;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabImportRepositoryFromGitHubCreatePayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenPersonalAccessTokenIsNull() {
        final GitLabImportRepositoryFromGitHubCreatePayloadBuilder builder =
                GitLabImportRepositoryFromGitHubCreatePayloadBuilder.builder(
                                ImportRepositoryFromGitHubCatalogFixtures.importRepositoryFromGitHubCreatePayload())
                        .personalAccessToken(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("personalAccessToken");
    }

    @Test
    void constructor_shouldRefuseNull_whenTargetNamespaceIsNull() {
        final GitLabImportRepositoryFromGitHubCreatePayloadBuilder builder =
                GitLabImportRepositoryFromGitHubCreatePayloadBuilder.builder(
                                ImportRepositoryFromGitHubCatalogFixtures.importRepositoryFromGitHubCreatePayload())
                        .targetNamespace(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("targetNamespace");
    }

    @Test
    void constructor_shouldRefuse_whenTargetNamespaceIsTooShort() {
        final GitLabImportRepositoryFromGitHubCreatePayloadBuilder builder =
                GitLabImportRepositoryFromGitHubCreatePayloadBuilder.builder(
                                ImportRepositoryFromGitHubCatalogFixtures.importRepositoryFromGitHubCreatePayload())
                        .targetNamespace("");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenTargetNamespaceHasTheMinimumLength() {
        final GitLabImportRepositoryFromGitHubCreatePayloadBuilder builder =
                GitLabImportRepositoryFromGitHubCreatePayloadBuilder.builder(
                                ImportRepositoryFromGitHubCatalogFixtures.importRepositoryFromGitHubCreatePayload())
                        .targetNamespace("x".repeat(1));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldLeaveOptionalStagesNull_whenOptionalStagesIsNull() {
        final GitLabImportRepositoryFromGitHubCreatePayload value =
                GitLabImportRepositoryFromGitHubCreatePayloadBuilder.builder(
                                ImportRepositoryFromGitHubCatalogFixtures.importRepositoryFromGitHubCreatePayload())
                        .optionalStages(null)
                        .build();

        assertThat(value.optionalStages()).isNull();
    }

    @Test
    void constructor_shouldKeepANullValue_whenOptionalStagesHasOne() {
        final Map<String, Object> values = new HashMap<>();
        values.put("k", null);

        final GitLabImportRepositoryFromGitHubCreatePayload value =
                GitLabImportRepositoryFromGitHubCreatePayloadBuilder.builder(
                                ImportRepositoryFromGitHubCatalogFixtures.importRepositoryFromGitHubCreatePayload())
                        .optionalStages(values)
                        .build();

        assertThat(value.optionalStages()).containsEntry("k", null);
    }

    @Test
    void constructor_shouldCopyOptionalStages_whenSourceChanges() {
        final Map<String, Object> nested = new HashMap<>(Map.of("key", "value"));
        final Map<String, Object> source = new HashMap<>(Map.of("key", nested));
        final GitLabImportRepositoryFromGitHubCreatePayload value =
                GitLabImportRepositoryFromGitHubCreatePayloadBuilder.builder(
                                ImportRepositoryFromGitHubCatalogFixtures.importRepositoryFromGitHubCreatePayload())
                        .optionalStages(source)
                        .build();

        source.clear();
        nested.clear();

        assertThat(value.optionalStages()).isEqualTo(Map.of("key", Map.of("key", "value")));
    }

    @Test
    void constructor_shouldRefuse_whenPaginationLimitIsBelowTheMinimum() {
        final GitLabImportRepositoryFromGitHubCreatePayloadBuilder builder =
                GitLabImportRepositoryFromGitHubCreatePayloadBuilder.builder(
                                ImportRepositoryFromGitHubCatalogFixtures.importRepositoryFromGitHubCreatePayload())
                        .paginationLimit(0);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenPaginationLimitIsTheMinimum() {
        final GitLabImportRepositoryFromGitHubCreatePayloadBuilder builder =
                GitLabImportRepositoryFromGitHubCreatePayloadBuilder.builder(
                                ImportRepositoryFromGitHubCatalogFixtures.importRepositoryFromGitHubCreatePayload())
                        .paginationLimit(1);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenPaginationLimitIsAboveTheMaximum() {
        final GitLabImportRepositoryFromGitHubCreatePayloadBuilder builder =
                GitLabImportRepositoryFromGitHubCreatePayloadBuilder.builder(
                                ImportRepositoryFromGitHubCatalogFixtures.importRepositoryFromGitHubCreatePayload())
                        .paginationLimit(101);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenPaginationLimitIsTheMaximum() {
        final GitLabImportRepositoryFromGitHubCreatePayloadBuilder builder =
                GitLabImportRepositoryFromGitHubCreatePayloadBuilder.builder(
                                ImportRepositoryFromGitHubCatalogFixtures.importRepositoryFromGitHubCreatePayload())
                        .paginationLimit(100);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void toString_shouldMaskTheValue_whenPersonalAccessTokenIsACredential() {
        final GitLabImportRepositoryFromGitHubCreatePayload value =
                GitLabImportRepositoryFromGitHubCreatePayloadBuilder.builder(
                                ImportRepositoryFromGitHubCatalogFixtures.importRepositoryFromGitHubCreatePayload())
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
