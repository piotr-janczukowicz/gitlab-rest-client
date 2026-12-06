package io.github.piotr_janczukowicz.gitlab.api.conanv1distributions;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.Map;

@Generated
public final class GitLabPackageConanRecipeManifestBuilder {

    private Map<String, Object> recipeUrls;

    private GitLabPackageConanRecipeManifestBuilder() {}

    public static GitLabPackageConanRecipeManifestBuilder builder() {
        return new GitLabPackageConanRecipeManifestBuilder();
    }

    public static GitLabPackageConanRecipeManifestBuilder builder(final GitLabPackageConanRecipeManifest from) {
        return new GitLabPackageConanRecipeManifestBuilder()
                .recipeUrls(from.recipeUrls());
    }

    public GitLabPackageConanRecipeManifestBuilder recipeUrls(final Map<String, Object> recipeUrls) {
        this.recipeUrls = recipeUrls;
        return this;
    }

    public GitLabPackageConanRecipeManifest build() {
        return new GitLabPackageConanRecipeManifest(recipeUrls);
    }
}
