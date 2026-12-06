package io.github.piotr_janczukowicz.gitlab.api.protectedtags;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectProtectedTagsCreatePayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenNameIsNull() {
        final GitLabProjectProtectedTagsCreatePayloadBuilder builder =
                GitLabProjectProtectedTagsCreatePayloadBuilder.builder(
                                ProtectedTagsCatalogFixtures.projectProtectedTagsCreatePayload())
                        .name(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("name");
    }

    @Test
    void constructor_shouldLeaveAllowedToCreateNull_whenAllowedToCreateIsNull() {
        final GitLabProjectProtectedTagsCreatePayload value = GitLabProjectProtectedTagsCreatePayloadBuilder.builder(
                        ProtectedTagsCatalogFixtures.projectProtectedTagsCreatePayload())
                .allowedToCreate(null)
                .build();

        assertThat(value.allowedToCreate()).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenAllowedToCreateHasANullItem() {
        final GitLabProjectProtectedTagsCreatePayloadBuilder builder =
                GitLabProjectProtectedTagsCreatePayloadBuilder.builder(
                                ProtectedTagsCatalogFixtures.projectProtectedTagsCreatePayload())
                        .allowedToCreate(Collections.singletonList(null));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("allowedToCreate");
    }

    @Test
    void constructor_shouldCopyAllowedToCreate_whenSourceChanges() {
        final Map<String, Object> nested = new HashMap<>(Map.of("key", "value"));
        final List<Map<String, Object>> source = new ArrayList<>(List.of(nested));
        final GitLabProjectProtectedTagsCreatePayload value = GitLabProjectProtectedTagsCreatePayloadBuilder.builder(
                        ProtectedTagsCatalogFixtures.projectProtectedTagsCreatePayload())
                .allowedToCreate(source)
                .build();

        source.clear();
        nested.clear();

        assertThat(value.allowedToCreate()).isEqualTo(List.of(Map.of("key", "value")));
    }
}
