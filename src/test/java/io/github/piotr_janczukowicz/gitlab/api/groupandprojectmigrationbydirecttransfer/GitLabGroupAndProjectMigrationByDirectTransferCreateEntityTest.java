package io.github.piotr_janczukowicz.gitlab.api.groupandprojectmigrationbydirecttransfer;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitLabGroupAndProjectMigrationByDirectTransferCreateEntityTest {

    private static GitLabGroupAndProjectMigrationByDirectTransferCreateEntityBuilder valid() {
        return GitLabGroupAndProjectMigrationByDirectTransferCreateEntityBuilder.builder(
                GroupAndProjectMigrationByDirectTransferCatalogFixtures
                        .groupAndProjectMigrationByDirectTransferCreateEntity());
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
            final String component, final GitLabGroupAndProjectMigrationByDirectTransferCreateEntityBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }

    @Test
    void constructor_shouldRefuse_whenNoRequiredSetIsGiven() {
        final GitLabGroupAndProjectMigrationByDirectTransferCreateEntityBuilder builder =
                GitLabGroupAndProjectMigrationByDirectTransferCreateEntityBuilder.builder(
                                GroupAndProjectMigrationByDirectTransferCatalogFixtures
                                        .groupAndProjectMigrationByDirectTransferCreateEntity())
                        .destinationSlug(null)
                        .destinationName(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("at least one of destinationSlug or destinationName is required");
    }

    private static Stream<Arguments> metRequirements() {
        return Stream.of(
                Arguments.of(
                        "only destination slug is given",
                        valid().destinationSlug("item").destinationName(null)),
                Arguments.of(
                        "only destination name is given",
                        valid().destinationSlug(null).destinationName("item")));
    }

    @MethodSource("metRequirements")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldAccept_whenRequirementsAreMet(
            final String name, final GitLabGroupAndProjectMigrationByDirectTransferCreateEntityBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }
}
