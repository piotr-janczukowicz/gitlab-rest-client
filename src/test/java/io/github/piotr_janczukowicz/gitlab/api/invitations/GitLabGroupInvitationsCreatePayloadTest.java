package io.github.piotr_janczukowicz.gitlab.api.invitations;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitLabGroupInvitationsCreatePayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenAccessLevelIsNull() {
        final GitLabGroupInvitationsCreatePayloadBuilder builder = GitLabGroupInvitationsCreatePayloadBuilder.builder(
                        InvitationsCatalogFixtures.groupInvitationsCreatePayload())
                .accessLevel(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("accessLevel");
    }

    @Test
    void constructor_shouldCopyEmail_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitLabGroupInvitationsCreatePayload value = GitLabGroupInvitationsCreatePayloadBuilder.builder(
                        InvitationsCatalogFixtures.groupInvitationsCreatePayload())
                .userId(null)
                .email(source)
                .build();

        source.clear();

        assertThat(value.email()).isEqualTo(List.of("item-0"));
    }

    @Test
    void constructor_shouldCopyUserId_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitLabGroupInvitationsCreatePayload value = GitLabGroupInvitationsCreatePayloadBuilder.builder(
                        InvitationsCatalogFixtures.groupInvitationsCreatePayload())
                .email(null)
                .userId(source)
                .build();

        source.clear();

        assertThat(value.userId()).isEqualTo(List.of("item-0"));
    }

    @Test
    void constructor_shouldRefuse_whenNoRequiredSetIsGiven() {
        final GitLabGroupInvitationsCreatePayloadBuilder builder = GitLabGroupInvitationsCreatePayloadBuilder.builder(
                        InvitationsCatalogFixtures.groupInvitationsCreatePayload())
                .email(null)
                .userId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("at least one of email or userId is required");
    }

    private static GitLabGroupInvitationsCreatePayloadBuilder valid() {
        return GitLabGroupInvitationsCreatePayloadBuilder.builder(
                InvitationsCatalogFixtures.groupInvitationsCreatePayload());
    }

    private static Stream<Arguments> metRequirements() {
        return Stream.of(
                Arguments.of(
                        "only email is given", valid().email(List.of("item-0")).userId(null)),
                Arguments.of("only user id is given", valid().email(null).userId(List.of("item-0"))));
    }

    @MethodSource("metRequirements")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldAccept_whenRequirementsAreMet(
            final String name, final GitLabGroupInvitationsCreatePayloadBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }
}
