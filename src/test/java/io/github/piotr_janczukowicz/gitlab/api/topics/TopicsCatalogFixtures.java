package io.github.piotr_janczukowicz.gitlab.api.topics;

public final class TopicsCatalogFixtures {

    private TopicsCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitLabProjectTopic projectTopic() {
        return GitLabProjectTopicBuilder.builder()
                .id(3_000_000_000L)
                .name("topic1")
                .title("Topic 1")
                .description("A description")
                .totalProjectsCount(1)
                .organizationId(3_000_000_000L)
                .avatarUrl("http://gitlab.example.com/uploads/topic/avatar/1/avatar.png")
                .build();
    }

    public static GitLabTopicsCreatePayload topicsCreatePayload() {
        return GitLabTopicsCreatePayloadBuilder.builder()
                .name("name")
                .title("title")
                .description("description")
                .organizationId(3_000_000_000L)
                .build();
    }

    public static GitLabTopicsListFilter topicsListFilter() {
        return GitLabTopicsListFilterBuilder.builder()
                .search("search")
                .withoutProjects(true)
                .organizationId(3_000_000_000L)
                .build();
    }

    public static GitLabTopicsMergePayload topicsMergePayload() {
        return GitLabTopicsMergePayloadBuilder.builder()
                .sourceTopicId(3_000_000_000L)
                .targetTopicId(3_000_000_000L)
                .build();
    }

    public static GitLabTopicsUpdatePayload topicsUpdatePayload() {
        return GitLabTopicsUpdatePayloadBuilder.builder()
                .name("name")
                .title("title")
                .description("description")
                .build();
    }
}
