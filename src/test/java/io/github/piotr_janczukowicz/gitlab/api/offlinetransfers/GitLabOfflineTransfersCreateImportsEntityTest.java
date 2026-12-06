package io.github.piotr_janczukowicz.gitlab.api.offlinetransfers;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitLabOfflineTransfersCreateImportsEntityTest {

    private static GitLabOfflineTransfersCreateImportsEntityBuilder valid() {
        return GitLabOfflineTransfersCreateImportsEntityBuilder.builder(
                OfflineTransfersCatalogFixtures.offlineTransfersCreateImportsEntity());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("sourceType", valid().sourceType(null)),
                Arguments.of("sourceFullPath", valid().sourceFullPath(null)),
                Arguments.of("destinationNamespace", valid().destinationNamespace(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitLabOfflineTransfersCreateImportsEntityBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }
}
