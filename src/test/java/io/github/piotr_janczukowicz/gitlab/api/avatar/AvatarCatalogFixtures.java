package io.github.piotr_janczukowicz.gitlab.api.avatar;

public final class AvatarCatalogFixtures {

    private AvatarCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitLabAvatar avatar() {
        return GitLabAvatarBuilder.builder()
                .avatarUrl("https://example.com/avatar.png")
                .build();
    }

    public static GitLabAvatarGetFilter avatarGetFilter() {
        return GitLabAvatarGetFilterBuilder.builder()
                .email("email")
                .size(3_000_000_000L)
                .build();
    }
}
