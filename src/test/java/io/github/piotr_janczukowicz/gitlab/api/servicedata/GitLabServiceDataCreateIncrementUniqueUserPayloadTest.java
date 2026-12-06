package io.github.piotr_janczukowicz.gitlab.api.servicedata;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabServiceDataCreateIncrementUniqueUserPayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenEventIsNull() {
        final GitLabServiceDataCreateIncrementUniqueUserPayloadBuilder builder =
                GitLabServiceDataCreateIncrementUniqueUserPayloadBuilder.builder(
                                ServiceDataCatalogFixtures.serviceDataCreateIncrementUniqueUserPayload())
                        .event(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("event");
    }
}
