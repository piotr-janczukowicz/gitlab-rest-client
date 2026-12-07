package io.github.piotr_janczukowicz.gitlab.api.settings;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitLabApplicationSettingTest {

    private static GitLabApplicationSettingBuilder valid() {
        return GitLabApplicationSettingBuilder.builder(SettingsCatalogFixtures.applicationSetting());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("allow", valid().allow(null)),
                Arguments.of("ci", valid().ci(null)),
                Arguments.of("container", valid().container(null)),
                Arguments.of("defaultValue", valid().defaultValue(null)),
                Arguments.of("external", valid().external(null)),
                Arguments.of("lock", valid().lock(null)),
                Arguments.of("max", valid().max(null)),
                Arguments.of("project", valid().project(null)),
                Arguments.of("throttle", valid().throttle(null)),
                Arguments.of("user", valid().user(null)),
                Arguments.of("group", valid().group(null)),
                Arguments.of("merge", valid().merge(null)),
                Arguments.of("users", valid().users(null)),
                Arguments.of("runner", valid().runner(null)),
                Arguments.of("pipeline", valid().pipeline(null)),
                Arguments.of("global", valid().global(null)),
                Arguments.of("duo", valid().duo(null)),
                Arguments.of("elasticsearch", valid().elasticsearch(null)),
                Arguments.of("zoekt", valid().zoekt(null)),
                Arguments.of("other", valid().other(null)),
                Arguments.of("otherMore", valid().otherMore(null)),
                Arguments.of("otherFurther", valid().otherFurther(null)),
                Arguments.of("otherAdditional", valid().otherAdditional(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitLabApplicationSettingBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }
}
