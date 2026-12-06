package io.github.piotr_janczukowicz.gitlab.api.groupwikis;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.gitlab.api.common.GitLabWikiFormat;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitLabGroupWikisUpdatePayloadTest {

    @Test
    void constructor_shouldRefuse_whenNoRequiredSetIsGiven() {
        final GitLabGroupWikisUpdatePayloadBuilder builder = GitLabGroupWikisUpdatePayloadBuilder.builder(
                        GroupWikisCatalogFixtures.groupWikisUpdatePayload())
                .title(null)
                .content(null)
                .format(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("at least one of title, content or format is required");
    }

    private static GitLabGroupWikisUpdatePayloadBuilder valid() {
        return GitLabGroupWikisUpdatePayloadBuilder.builder(GroupWikisCatalogFixtures.groupWikisUpdatePayload());
    }

    private static Stream<Arguments> metRequirements() {
        return Stream.of(
                Arguments.of(
                        "only title is given",
                        valid().title("item").content(null).format(null)),
                Arguments.of(
                        "only content is given",
                        valid().title(null).content("item").format(null)),
                Arguments.of(
                        "only format is given",
                        valid().title(null).content(null).format(GitLabWikiFormat.MARKDOWN)));
    }

    @MethodSource("metRequirements")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldAccept_whenRequirementsAreMet(
            final String name, final GitLabGroupWikisUpdatePayloadBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }
}
