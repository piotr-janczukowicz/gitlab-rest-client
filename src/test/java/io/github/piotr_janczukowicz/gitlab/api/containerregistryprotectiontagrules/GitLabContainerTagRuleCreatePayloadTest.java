package io.github.piotr_janczukowicz.gitlab.api.containerregistryprotectiontagrules;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitLabContainerTagRuleCreatePayloadTest {

    private static GitLabContainerTagRuleCreatePayloadBuilder valid() {
        return GitLabContainerTagRuleCreatePayloadBuilder.builder(
                ContainerRegistryProtectionTagRulesCatalogFixtures.containerTagRuleCreatePayload());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("tagNamePattern", valid().tagNamePattern(null)),
                Arguments.of("minimumAccessLevelForPush", valid().minimumAccessLevelForPush(null)),
                Arguments.of("minimumAccessLevelForDelete", valid().minimumAccessLevelForDelete(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitLabContainerTagRuleCreatePayloadBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }
}
