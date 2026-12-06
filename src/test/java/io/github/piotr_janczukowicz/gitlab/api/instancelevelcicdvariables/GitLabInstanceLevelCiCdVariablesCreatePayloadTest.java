package io.github.piotr_janczukowicz.gitlab.api.instancelevelcicdvariables;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabInstanceLevelCiCdVariablesCreatePayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenKeyIsNull() {
        final GitLabInstanceLevelCiCdVariablesCreatePayloadBuilder builder =
                GitLabInstanceLevelCiCdVariablesCreatePayloadBuilder.builder(
                                InstanceLevelCiCdVariablesCatalogFixtures.instanceLevelCiCdVariablesCreatePayload())
                        .key(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("key");
    }

    @Test
    void constructor_shouldRefuseNull_whenValueIsNull() {
        final GitLabInstanceLevelCiCdVariablesCreatePayloadBuilder builder =
                GitLabInstanceLevelCiCdVariablesCreatePayloadBuilder.builder(
                                InstanceLevelCiCdVariablesCatalogFixtures.instanceLevelCiCdVariablesCreatePayload())
                        .value(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("value");
    }

    @Test
    void toString_shouldMaskTheValue_whenValueIsACredential() {
        final GitLabInstanceLevelCiCdVariablesCreatePayload value =
                GitLabInstanceLevelCiCdVariablesCreatePayloadBuilder.builder(
                                InstanceLevelCiCdVariablesCatalogFixtures.instanceLevelCiCdVariablesCreatePayload())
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
