package io.github.piotr_janczukowicz.gitlab.api.organizations;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabOrganizationsCreateTransferUserPayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenUserIdsIsNull() {
        final GitLabOrganizationsCreateTransferUserPayloadBuilder builder =
                GitLabOrganizationsCreateTransferUserPayloadBuilder.builder(
                                OrganizationsCatalogFixtures.organizationsCreateTransferUserPayload())
                        .userIds(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("userIds");
    }

    @Test
    void constructor_shouldRefuse_whenUserIdsHasTooManyItems() {
        final GitLabOrganizationsCreateTransferUserPayloadBuilder builder =
                GitLabOrganizationsCreateTransferUserPayloadBuilder.builder(
                                OrganizationsCatalogFixtures.organizationsCreateTransferUserPayload())
                        .userIds(List.of(
                                1L, 2L, 3L, 4L, 5L, 6L, 7L, 8L, 9L, 10L, 11L, 12L, 13L, 14L, 15L, 16L, 17L, 18L, 19L,
                                20L, 21L, 22L, 23L, 24L, 25L, 26L, 27L, 28L, 29L, 30L, 31L, 32L, 33L, 34L, 35L, 36L,
                                37L, 38L, 39L, 40L, 41L, 42L, 43L, 44L, 45L, 46L, 47L, 48L, 49L, 50L, 51L));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldCopyUserIds_whenSourceChanges() {
        final List<Long> source = new ArrayList<>(List.of(1L));
        final GitLabOrganizationsCreateTransferUserPayload value =
                GitLabOrganizationsCreateTransferUserPayloadBuilder.builder(
                                OrganizationsCatalogFixtures.organizationsCreateTransferUserPayload())
                        .userIds(source)
                        .build();

        source.clear();

        assertThat(value.userIds()).isEqualTo(List.of(1L));
    }
}
