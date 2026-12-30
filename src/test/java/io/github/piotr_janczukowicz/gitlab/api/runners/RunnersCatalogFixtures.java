package io.github.piotr_janczukowicz.gitlab.api.runners;

import io.github.piotr_janczukowicz.gitlab.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabJobStatus;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabRunnerType;
import java.time.Instant;
import java.util.List;
import java.util.Map;

public final class RunnersCatalogFixtures {

    private RunnersCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitLabCiJobBasicWithProject ciJobBasicWithProject() {
        return GitLabCiJobBasicWithProjectBuilder.builder()
                .id(3_000_000_000L)
                .status(GitLabJobStatus.CREATED)
                .stage("deploy")
                .name("deploy_to_production")
                .ref("main")
                .tag(true)
                .coverage(1.5)
                .allowFailure(true)
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .startedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .finishedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .erasedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .duration(1.5)
                .queuedDuration(1.5)
                .user(CommonCatalogFixtures.user())
                .commit(CommonCatalogFixtures.commit())
                .pipeline(CommonCatalogFixtures.ciPipelineBasic())
                .failureReason("script_failure")
                .webUrl("https://example.com/foo/bar/-/jobs/1")
                .project(CommonCatalogFixtures.projectIdentity())
                .build();
    }

    public static GitLabCiJobRouterDiscoveryInformation ciJobRouterDiscoveryInformation() {
        return GitLabCiJobRouterDiscoveryInformationBuilder.builder()
                .serverUrl("wss://kas.example.com")
                .build();
    }

    public static GitLabCiRunnerDetails ciRunnerDetails() {
        return GitLabCiRunnerDetailsBuilder.builder()
                .id(3_000_000_000L)
                .description("test-1-20150125")
                .ipAddress("127.0.0.1")
                .active(true)
                .paused(true)
                .isShared(true)
                .runnerType(GitLabRunnerType.INSTANCE_TYPE)
                .name("test")
                .online(true)
                .createdBy(CommonCatalogFixtures.userBasic())
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .status("online")
                .jobExecutionStatus(GitLabCiRunnerDetailsJobExecutionStatus.ACTIVE)
                .uuid("01966aa0-f383-7a6b-b694-cd4f2f96cca1")
                .tagList(List.of("docker"))
                .runUntagged(true)
                .locked(true)
                .maximumTimeout(1)
                .accessLevel("access_level")
                .tokenExpiresAt(Instant.parse("2026-01-01T00:00:00Z"))
                .version("version")
                .revision("revision")
                .platform("platform")
                .architecture("architecture")
                .contactedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .maintenanceNote("maintenance_note")
                .projects(List.of(CommonCatalogFixtures.basicProjectDetails()))
                .groups(List.of(CommonCatalogFixtures.basicGroupDetails()))
                .build();
    }

    public static GitLabInstanceRunnersCreateInfo instanceRunnersCreateInfo() {
        return GitLabInstanceRunnersCreateInfoBuilder.builder()
                .name("name")
                .version("version")
                .revision("revision")
                .platform("platform")
                .architecture("architecture")
                .build();
    }

    public static GitLabInstanceRunnersCreatePayload instanceRunnersCreatePayload() {
        return GitLabInstanceRunnersCreatePayloadBuilder.builder()
                .token("token")
                .description("description")
                .maintainerNote("maintainer_note")
                .info(instanceRunnersCreateInfo())
                .active(true)
                .locked(true)
                .accessLevel(GitLabInstanceRunnersCreateAccessLevel.NOT_PROTECTED)
                .runUntagged(true)
                .tagList(List.of("tag_list"))
                .maximumTimeout(1)
                .build();
    }

    public static GitLabInstanceRunnersDeleteFilter instanceRunnersDeleteFilter() {
        return GitLabInstanceRunnersDeleteFilterBuilder.builder().token("token").build();
    }

    public static GitLabInstanceRunnersDeleteManagerFilter instanceRunnersDeleteManagerFilter() {
        return GitLabInstanceRunnersDeleteManagerFilterBuilder.builder()
                .token("token")
                .systemId("system_id")
                .build();
    }

    public static GitLabInstanceRunnersGetFilter instanceRunnersGetFilter() {
        return GitLabInstanceRunnersGetFilterBuilder.builder()
                .includeProjects(true)
                .build();
    }

    public static GitLabInstanceRunnersListAllFilter instanceRunnersListAllFilter() {
        return GitLabInstanceRunnersListAllFilterBuilder.builder()
                .scope(GitLabInstanceRunnersListAllScope.SPECIFIC)
                .type(GitLabInstanceRunnersListAllType.INSTANCE_TYPE)
                .paused(true)
                .status(GitLabInstanceRunnersListAllStatus.ACTIVE)
                .tagList(List.of("tag_list"))
                .versionPrefix("1.2")
                .build();
    }

    public static GitLabInstanceRunnersListFilter instanceRunnersListFilter() {
        return GitLabInstanceRunnersListFilterBuilder.builder()
                .scope(GitLabInstanceRunnersListScope.SPECIFIC)
                .type(GitLabInstanceRunnersListType.INSTANCE_TYPE)
                .paused(true)
                .status(GitLabInstanceRunnersListStatus.ACTIVE)
                .tagList(List.of("tag_list"))
                .versionPrefix("1.2")
                .build();
    }

    public static GitLabInstanceRunnersListJobsFilter instanceRunnersListJobsFilter() {
        return GitLabInstanceRunnersListJobsFilterBuilder.builder()
                .systemId("system_id")
                .status(GitLabJobStatus.CREATED)
                .cursor("cursor")
                .build();
    }

    public static GitLabInstanceRunnersResetAuthenticationTokenInfo instanceRunnersResetAuthenticationTokenInfo() {
        return GitLabInstanceRunnersResetAuthenticationTokenInfoBuilder.builder()
                .name("name")
                .version("version")
                .revision("revision")
                .platform("platform")
                .architecture("architecture")
                .executor("executor")
                .features(Map.of("key", "value"))
                .config(instanceRunnersResetAuthenticationTokenInfoConfig())
                .labels(Map.of("key", "value"))
                .build();
    }

    public static GitLabInstanceRunnersResetAuthenticationTokenInfoConfig
            instanceRunnersResetAuthenticationTokenInfoConfig() {
        return GitLabInstanceRunnersResetAuthenticationTokenInfoConfigBuilder.builder()
                .gpus("gpus")
                .build();
    }

    public static GitLabInstanceRunnersResetAuthenticationTokenPayload
            instanceRunnersResetAuthenticationTokenPayload() {
        return GitLabInstanceRunnersResetAuthenticationTokenPayloadBuilder.builder()
                .token("token")
                .info(instanceRunnersResetAuthenticationTokenInfo())
                .build();
    }

    public static GitLabInstanceRunnersUpdatePayload instanceRunnersUpdatePayload() {
        return GitLabInstanceRunnersUpdatePayloadBuilder.builder()
                .description("description")
                .build();
    }

    public static GitLabInstanceRunnersVerifyInfo instanceRunnersVerifyInfo() {
        return GitLabInstanceRunnersVerifyInfoBuilder.builder()
                .name("name")
                .version("version")
                .revision("revision")
                .platform("platform")
                .architecture("architecture")
                .executor("executor")
                .features(Map.of("key", "value"))
                .config(instanceRunnersVerifyInfoConfig())
                .labels(Map.of("key", "value"))
                .build();
    }

    public static GitLabInstanceRunnersVerifyInfoConfig instanceRunnersVerifyInfoConfig() {
        return GitLabInstanceRunnersVerifyInfoConfigBuilder.builder()
                .gpus("gpus")
                .build();
    }

    public static GitLabInstanceRunnersVerifyPayload instanceRunnersVerifyPayload() {
        return GitLabInstanceRunnersVerifyPayloadBuilder.builder()
                .token("token")
                .systemId("system_id")
                .info(instanceRunnersVerifyInfo())
                .build();
    }

    public static GitLabProjectRunnersCreatePayload projectRunnersCreatePayload() {
        return GitLabProjectRunnersCreatePayloadBuilder.builder()
                .runnerId(3_000_000_000L)
                .build();
    }

    public static GitLabProjectRunnersListFilter projectRunnersListFilter() {
        return GitLabProjectRunnersListFilterBuilder.builder()
                .scope(GitLabProjectRunnersListScope.SPECIFIC)
                .type(GitLabProjectRunnersListType.INSTANCE_TYPE)
                .paused(true)
                .status(GitLabProjectRunnersListStatus.ACTIVE)
                .tagList(List.of("tag_list"))
                .versionPrefix("1.2")
                .build();
    }
}
