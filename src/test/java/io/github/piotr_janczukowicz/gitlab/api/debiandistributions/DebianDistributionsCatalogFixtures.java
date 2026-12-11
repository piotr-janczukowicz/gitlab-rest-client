package io.github.piotr_janczukowicz.gitlab.api.debiandistributions;

import java.util.List;

public final class DebianDistributionsCatalogFixtures {

    private DebianDistributionsCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitLabProjectDebianDistributionsCreatePayload projectDebianDistributionsCreatePayload() {
        return GitLabProjectDebianDistributionsCreatePayloadBuilder.builder()
                .codename("sid")
                .suite("unstable")
                .origin("Grep")
                .label("grep.be")
                .version("12")
                .description("My description")
                .validTimeDurationSeconds(1)
                .components(List.of("component"))
                .architectures(List.of("architecture"))
                .build();
    }

    public static GitLabProjectDebianDistributionsDeleteFilter projectDebianDistributionsDeleteFilter() {
        return GitLabProjectDebianDistributionsDeleteFilterBuilder.builder()
                .suite("suite")
                .origin("origin")
                .label("label")
                .version("1.0-1")
                .description("description")
                .validTimeDurationSeconds(1)
                .components(List.of("component"))
                .architectures(List.of("architecture"))
                .build();
    }

    public static GitLabProjectDebianDistributionsListFilter projectDebianDistributionsListFilter() {
        return GitLabProjectDebianDistributionsListFilterBuilder.builder()
                .codename("codename")
                .suite("suite")
                .origin("origin")
                .label("label")
                .version("1.0-1")
                .description("description")
                .validTimeDurationSeconds(1)
                .components(List.of("component"))
                .architectures(List.of("architecture"))
                .build();
    }

    public static GitLabProjectDebianDistributionsUpdatePayload projectDebianDistributionsUpdatePayload() {
        return GitLabProjectDebianDistributionsUpdatePayloadBuilder.builder()
                .suite("unstable")
                .origin("Grep")
                .label("grep.be")
                .version("12")
                .description("My description")
                .validTimeDurationSeconds(1)
                .components(List.of("component"))
                .architectures(List.of("architecture"))
                .build();
    }
}
