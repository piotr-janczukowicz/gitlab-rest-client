package io.github.piotr_janczukowicz.gitlab.api.servicedata;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabServiceDataIncrementCounterPayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenEventIsNull() {
        final GitLabServiceDataIncrementCounterPayloadBuilder builder =
                GitLabServiceDataIncrementCounterPayloadBuilder.builder(
                                ServiceDataCatalogFixtures.serviceDataIncrementCounterPayload())
                        .event(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("event");
    }
}
