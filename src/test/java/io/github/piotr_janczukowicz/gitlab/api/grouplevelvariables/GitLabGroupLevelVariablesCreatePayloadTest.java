package io.github.piotr_janczukowicz.gitlab.api.grouplevelvariables;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabGroupLevelVariablesCreatePayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenKeyIsNull() {
        final GitLabGroupLevelVariablesCreatePayloadBuilder builder =
                GitLabGroupLevelVariablesCreatePayloadBuilder.builder(
                                GroupLevelVariablesCatalogFixtures.groupLevelVariablesCreatePayload())
                        .key(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("key");
    }

    @Test
    void constructor_shouldRefuseNull_whenValueIsNull() {
        final GitLabGroupLevelVariablesCreatePayloadBuilder builder =
                GitLabGroupLevelVariablesCreatePayloadBuilder.builder(
                                GroupLevelVariablesCatalogFixtures.groupLevelVariablesCreatePayload())
                        .value(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("value");
    }

    @Test
    void toString_shouldMaskTheValue_whenValueIsACredential() {
        final GitLabGroupLevelVariablesCreatePayload value = GitLabGroupLevelVariablesCreatePayloadBuilder.builder(
                        GroupLevelVariablesCatalogFixtures.groupLevelVariablesCreatePayload())
                .value("s3cr3t-pr0be")
                .build();

        final String text = value.toString();

        assertSoftly(softly -> {
            softly.assertThat(text).contains("value=<redacted>");
            softly.assertThat(text).doesNotContain("s3cr3t-pr0be");
            softly.assertThat(value.value()).isEqualTo("s3cr3t-pr0be");
        });
    }
}
