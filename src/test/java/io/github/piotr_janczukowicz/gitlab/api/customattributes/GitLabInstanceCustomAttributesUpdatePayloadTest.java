package io.github.piotr_janczukowicz.gitlab.api.customattributes;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabInstanceCustomAttributesUpdatePayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenValueIsNull() {
        final GitLabInstanceCustomAttributesUpdatePayloadBuilder builder =
                GitLabInstanceCustomAttributesUpdatePayloadBuilder.builder(
                                CustomAttributesCatalogFixtures.instanceCustomAttributesUpdatePayload())
                        .value(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("value");
    }
}
