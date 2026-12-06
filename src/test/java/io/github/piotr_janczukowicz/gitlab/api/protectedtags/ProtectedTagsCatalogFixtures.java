package io.github.piotr_janczukowicz.gitlab.api.protectedtags;

import io.github.piotr_janczukowicz.gitlab.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabProtectedRefAccessLevel;
import java.util.List;
import java.util.Map;

public final class ProtectedTagsCatalogFixtures {

    private ProtectedTagsCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitLabProjectProtectedTagsCreatePayload projectProtectedTagsCreatePayload() {
        return GitLabProjectProtectedTagsCreatePayloadBuilder.builder()
                .name("release-1-0")
                .createAccessLevel(GitLabProtectedRefAccessLevel.NO_ACCESS)
                .allowedToCreate(List.of(Map.of("key", "value")))
                .build();
    }

    public static GitLabProtectedTag protectedTag() {
        return GitLabProtectedTagBuilder.builder()
                .name("release-1-0")
                .createAccessLevels(List.of(CommonCatalogFixtures.protectedRefAccess()))
                .build();
    }
}
