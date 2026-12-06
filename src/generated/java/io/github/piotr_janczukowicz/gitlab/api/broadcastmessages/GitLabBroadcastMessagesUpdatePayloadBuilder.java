package io.github.piotr_janczukowicz.gitlab.api.broadcastmessages;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitLabBroadcastMessagesUpdatePayloadBuilder {

    private String message;
    private Instant startsAt;
    private Instant endsAt;
    private String color;
    private String font;
    private List<GitLabBroadcastMessagesUpdateTargetAccessLevel> targetAccessLevels;
    private String targetPath;
    private GitLabBroadcastMessagesUpdateBroadcastType broadcastType;
    private Boolean dismissable;
    private GitLabBroadcastMessagesUpdateTheme theme;

    private GitLabBroadcastMessagesUpdatePayloadBuilder() {}

    public static GitLabBroadcastMessagesUpdatePayloadBuilder builder() {
        return new GitLabBroadcastMessagesUpdatePayloadBuilder();
    }

    public static GitLabBroadcastMessagesUpdatePayloadBuilder builder(final GitLabBroadcastMessagesUpdatePayload from) {
        return new GitLabBroadcastMessagesUpdatePayloadBuilder()
                .message(from.message())
                .startsAt(from.startsAt())
                .endsAt(from.endsAt())
                .color(from.color())
                .font(from.font())
                .targetAccessLevels(from.targetAccessLevels())
                .targetPath(from.targetPath())
                .broadcastType(from.broadcastType())
                .dismissable(from.dismissable())
                .theme(from.theme());
    }

    public GitLabBroadcastMessagesUpdatePayloadBuilder message(final String message) {
        this.message = message;
        return this;
    }

    public GitLabBroadcastMessagesUpdatePayloadBuilder startsAt(final Instant startsAt) {
        this.startsAt = startsAt;
        return this;
    }

    public GitLabBroadcastMessagesUpdatePayloadBuilder endsAt(final Instant endsAt) {
        this.endsAt = endsAt;
        return this;
    }

    public GitLabBroadcastMessagesUpdatePayloadBuilder color(final String color) {
        this.color = color;
        return this;
    }

    public GitLabBroadcastMessagesUpdatePayloadBuilder font(final String font) {
        this.font = font;
        return this;
    }

    public GitLabBroadcastMessagesUpdatePayloadBuilder targetAccessLevels(final List<GitLabBroadcastMessagesUpdateTargetAccessLevel> targetAccessLevels) {
        this.targetAccessLevels = targetAccessLevels;
        return this;
    }

    public GitLabBroadcastMessagesUpdatePayloadBuilder targetPath(final String targetPath) {
        this.targetPath = targetPath;
        return this;
    }

    public GitLabBroadcastMessagesUpdatePayloadBuilder broadcastType(final GitLabBroadcastMessagesUpdateBroadcastType broadcastType) {
        this.broadcastType = broadcastType;
        return this;
    }

    public GitLabBroadcastMessagesUpdatePayloadBuilder dismissable(final Boolean dismissable) {
        this.dismissable = dismissable;
        return this;
    }

    public GitLabBroadcastMessagesUpdatePayloadBuilder theme(final GitLabBroadcastMessagesUpdateTheme theme) {
        this.theme = theme;
        return this;
    }

    public GitLabBroadcastMessagesUpdatePayload build() {
        return new GitLabBroadcastMessagesUpdatePayload(message, startsAt, endsAt, color, font, targetAccessLevels, targetPath, broadcastType, dismissable, theme);
    }
}
