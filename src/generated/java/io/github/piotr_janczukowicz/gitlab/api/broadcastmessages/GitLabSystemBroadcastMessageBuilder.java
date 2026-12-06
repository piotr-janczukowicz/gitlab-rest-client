package io.github.piotr_janczukowicz.gitlab.api.broadcastmessages;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitLabSystemBroadcastMessageBuilder {

    private Long id;
    private String message;
    private Instant startsAt;
    private Instant endsAt;
    private String color;
    private String font;
    private List<Integer> targetAccessLevels;
    private String targetPath;
    private String broadcastType;
    private String theme;
    private Boolean dismissable;
    private Boolean active;

    private GitLabSystemBroadcastMessageBuilder() {}

    public static GitLabSystemBroadcastMessageBuilder builder() {
        return new GitLabSystemBroadcastMessageBuilder();
    }

    public static GitLabSystemBroadcastMessageBuilder builder(final GitLabSystemBroadcastMessage from) {
        return new GitLabSystemBroadcastMessageBuilder()
                .id(from.id())
                .message(from.message())
                .startsAt(from.startsAt())
                .endsAt(from.endsAt())
                .color(from.color())
                .font(from.font())
                .targetAccessLevels(from.targetAccessLevels())
                .targetPath(from.targetPath())
                .broadcastType(from.broadcastType())
                .theme(from.theme())
                .dismissable(from.dismissable())
                .active(from.active());
    }

    public GitLabSystemBroadcastMessageBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabSystemBroadcastMessageBuilder message(final String message) {
        this.message = message;
        return this;
    }

    public GitLabSystemBroadcastMessageBuilder startsAt(final Instant startsAt) {
        this.startsAt = startsAt;
        return this;
    }

    public GitLabSystemBroadcastMessageBuilder endsAt(final Instant endsAt) {
        this.endsAt = endsAt;
        return this;
    }

    public GitLabSystemBroadcastMessageBuilder color(final String color) {
        this.color = color;
        return this;
    }

    public GitLabSystemBroadcastMessageBuilder font(final String font) {
        this.font = font;
        return this;
    }

    public GitLabSystemBroadcastMessageBuilder targetAccessLevels(final List<Integer> targetAccessLevels) {
        this.targetAccessLevels = targetAccessLevels;
        return this;
    }

    public GitLabSystemBroadcastMessageBuilder targetPath(final String targetPath) {
        this.targetPath = targetPath;
        return this;
    }

    public GitLabSystemBroadcastMessageBuilder broadcastType(final String broadcastType) {
        this.broadcastType = broadcastType;
        return this;
    }

    public GitLabSystemBroadcastMessageBuilder theme(final String theme) {
        this.theme = theme;
        return this;
    }

    public GitLabSystemBroadcastMessageBuilder dismissable(final Boolean dismissable) {
        this.dismissable = dismissable;
        return this;
    }

    public GitLabSystemBroadcastMessageBuilder active(final Boolean active) {
        this.active = active;
        return this;
    }

    public GitLabSystemBroadcastMessage build() {
        return new GitLabSystemBroadcastMessage(id, message, startsAt, endsAt, color, font, targetAccessLevels, targetPath, broadcastType, theme, dismissable, active);
    }
}
