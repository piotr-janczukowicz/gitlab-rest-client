package io.github.piotr_janczukowicz.gitlab.api.instancelevelcicdvariables;

import static org.assertj.core.api.SoftAssertions.assertSoftly;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabInstanceLevelCiCdVariablesUpdatePayloadTest {

    @Test
    void toString_shouldMaskTheValue_whenValueIsACredential() {
        final GitLabInstanceLevelCiCdVariablesUpdatePayload value =
                GitLabInstanceLevelCiCdVariablesUpdatePayloadBuilder.builder(
                                InstanceLevelCiCdVariablesCatalogFixtures.instanceLevelCiCdVariablesUpdatePayload())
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
