package io.github.piotr_janczukowicz.gitlab.api.ldapgrouplinks;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitLabGroupLdapGroupLinksCreatePayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenGroupAccessIsNull() {
        final GitLabGroupLdapGroupLinksCreatePayloadBuilder builder =
                GitLabGroupLdapGroupLinksCreatePayloadBuilder.builder(
                                LdapGroupLinksCatalogFixtures.groupLdapGroupLinksCreatePayload())
                        .groupAccess(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("groupAccess");
    }

    @Test
    void constructor_shouldRefuseNull_whenProviderIsNull() {
        final GitLabGroupLdapGroupLinksCreatePayloadBuilder builder =
                GitLabGroupLdapGroupLinksCreatePayloadBuilder.builder(
                                LdapGroupLinksCatalogFixtures.groupLdapGroupLinksCreatePayload())
                        .provider(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("provider");
    }

    private static GitLabGroupLdapGroupLinksCreatePayloadBuilder valid() {
        return GitLabGroupLdapGroupLinksCreatePayloadBuilder.builder(
                LdapGroupLinksCatalogFixtures.groupLdapGroupLinksCreatePayload());
    }

    private static Stream<Arguments> unmetRequirements() {
        return Stream.of(
                Arguments.of(
                        "no required set is given",
                        valid().cn(null).filter(null),
                        "exactly one of cn or filter is required"),
                Arguments.of(
                        "cn and filter are given",
                        valid().cn("item").filter("item"),
                        "exactly one of cn or filter is required"));
    }

    @MethodSource("unmetRequirements")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuse_whenARequirementIsNotMet(
            final String name, final GitLabGroupLdapGroupLinksCreatePayloadBuilder builder, final String message) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessage(message);
    }

    private static Stream<Arguments> metRequirements() {
        return Stream.of(
                Arguments.of("only cn is given", valid().cn("item").filter(null)),
                Arguments.of("only filter is given", valid().cn(null).filter("item")));
    }

    @MethodSource("metRequirements")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldAccept_whenRequirementsAreMet(
            final String name, final GitLabGroupLdapGroupLinksCreatePayloadBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }
}
