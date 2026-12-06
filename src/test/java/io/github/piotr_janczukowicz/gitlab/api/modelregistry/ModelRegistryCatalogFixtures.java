package io.github.piotr_janczukowicz.gitlab.api.modelregistry;

public final class ModelRegistryCatalogFixtures {

    private ModelRegistryCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitLabProjectModelRegistryAuthorizeFileByPathPayload
            projectModelRegistryAuthorizeFileByPathPayload() {
        return GitLabProjectModelRegistryAuthorizeFileByPathPayloadBuilder.builder()
                .status(GitLabProjectModelRegistryAuthorizeFileByPathStatus.DEFAULT)
                .build();
    }

    public static GitLabProjectModelRegistryAuthorizeFilePayload projectModelRegistryAuthorizeFilePayload() {
        return GitLabProjectModelRegistryAuthorizeFilePayloadBuilder.builder()
                .status(GitLabProjectModelRegistryAuthorizeFileStatus.DEFAULT)
                .build();
    }

    public static GitLabProjectModelRegistryCallFileByPathFilter projectModelRegistryCallFileByPathFilter() {
        return GitLabProjectModelRegistryCallFileByPathFilterBuilder.builder()
                .status(GitLabProjectModelRegistryCallFileByPathStatus.DEFAULT)
                .build();
    }

    public static GitLabProjectModelRegistryCallFileFilter projectModelRegistryCallFileFilter() {
        return GitLabProjectModelRegistryCallFileFilterBuilder.builder()
                .status(GitLabProjectModelRegistryCallFileStatus.DEFAULT)
                .build();
    }
}
