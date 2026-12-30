package io.github.piotr_janczukowicz.gitlab.api.geosites;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitLabGeoSiteStatusTest {

    private static GitLabGeoSiteStatusBuilder valid() {
        return GitLabGeoSiteStatusBuilder.builder(GeoSitesCatalogFixtures.geoSiteStatus());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("container", valid().container(null)),
                Arguments.of("abuse", valid().abuse(null)),
                Arguments.of("achievement", valid().achievement(null)),
                Arguments.of("alert", valid().alert(null)),
                Arguments.of("appearance", valid().appearance(null)),
                Arguments.of("bulk", valid().bulk(null)),
                Arguments.of("ci", valid().ci(null)),
                Arguments.of("dependency", valid().dependency(null)),
                Arguments.of("design", valid().design(null)),
                Arguments.of("group", valid().group(null)),
                Arguments.of("importValue", valid().importValue(null)),
                Arguments.of("issuable", valid().issuable(null)),
                Arguments.of("job", valid().job(null)),
                Arguments.of("lfs", valid().lfs(null)),
                Arguments.of("merge", valid().merge(null)),
                Arguments.of("organization", valid().organization(null)),
                Arguments.of("packageValue", valid().packageValue(null)),
                Arguments.of("packages", valid().packages(null)),
                Arguments.of("pages", valid().pages(null)),
                Arguments.of("personal", valid().personal(null)),
                Arguments.of("pipeline", valid().pipeline(null)),
                Arguments.of("project", valid().project(null)),
                Arguments.of("snippet", valid().snippet(null)),
                Arguments.of("supply", valid().supply(null)),
                Arguments.of("terraform", valid().terraform(null)),
                Arguments.of("uploads", valid().uploads(null)),
                Arguments.of("user", valid().user(null)),
                Arguments.of("vulnerability", valid().vulnerability(null)),
                Arguments.of("ai", valid().ai(null)),
                Arguments.of("duo", valid().duo(null)),
                Arguments.of("other", valid().other(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitLabGeoSiteStatusBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }
}
