package io.github.piotr_janczukowicz.gitlab.api.customattributes;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class CustomAttributesCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenGroupCustomAttributesUpdatePayloadIsCopied() {
        final GitLabGroupCustomAttributesUpdatePayload fixture =
                CustomAttributesCatalogFixtures.groupCustomAttributesUpdatePayload();

        assertThat(GitLabGroupCustomAttributesUpdatePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenInstanceCustomAttributesUpdatePayloadIsCopied() {
        final GitLabInstanceCustomAttributesUpdatePayload fixture =
                CustomAttributesCatalogFixtures.instanceCustomAttributesUpdatePayload();

        assertThat(GitLabInstanceCustomAttributesUpdatePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectCustomAttributesUpdatePayloadIsCopied() {
        final GitLabProjectCustomAttributesUpdatePayload fixture =
                CustomAttributesCatalogFixtures.projectCustomAttributesUpdatePayload();

        assertThat(GitLabProjectCustomAttributesUpdatePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }
}
