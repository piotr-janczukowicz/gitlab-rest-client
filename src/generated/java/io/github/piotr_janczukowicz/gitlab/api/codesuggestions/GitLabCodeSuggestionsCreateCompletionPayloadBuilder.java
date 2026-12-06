package io.github.piotr_janczukowicz.gitlab.api.codesuggestions;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabCodeSuggestionsCreateCompletionPayloadBuilder {

    private GitLabCodeSuggestionsCreateCompletionCurrentFile currentFile;
    private GitLabCodeSuggestionsCreateCompletionIntent intent;
    private GitLabCodeSuggestionsCreateCompletionGenerationType generationType;
    private Boolean stream;
    private String projectPath;
    private String userInstruction;
    private List<GitLabCodeSuggestionsCreateCompletionContext> context;

    private GitLabCodeSuggestionsCreateCompletionPayloadBuilder() {}

    public static GitLabCodeSuggestionsCreateCompletionPayloadBuilder builder() {
        return new GitLabCodeSuggestionsCreateCompletionPayloadBuilder();
    }

    public static GitLabCodeSuggestionsCreateCompletionPayloadBuilder builder(final GitLabCodeSuggestionsCreateCompletionPayload from) {
        return new GitLabCodeSuggestionsCreateCompletionPayloadBuilder()
                .currentFile(from.currentFile())
                .intent(from.intent())
                .generationType(from.generationType())
                .stream(from.stream())
                .projectPath(from.projectPath())
                .userInstruction(from.userInstruction())
                .context(from.context());
    }

    public GitLabCodeSuggestionsCreateCompletionPayloadBuilder currentFile(final GitLabCodeSuggestionsCreateCompletionCurrentFile currentFile) {
        this.currentFile = currentFile;
        return this;
    }

    public GitLabCodeSuggestionsCreateCompletionPayloadBuilder intent(final GitLabCodeSuggestionsCreateCompletionIntent intent) {
        this.intent = intent;
        return this;
    }

    public GitLabCodeSuggestionsCreateCompletionPayloadBuilder generationType(final GitLabCodeSuggestionsCreateCompletionGenerationType generationType) {
        this.generationType = generationType;
        return this;
    }

    public GitLabCodeSuggestionsCreateCompletionPayloadBuilder stream(final Boolean stream) {
        this.stream = stream;
        return this;
    }

    public GitLabCodeSuggestionsCreateCompletionPayloadBuilder projectPath(final String projectPath) {
        this.projectPath = projectPath;
        return this;
    }

    public GitLabCodeSuggestionsCreateCompletionPayloadBuilder userInstruction(final String userInstruction) {
        this.userInstruction = userInstruction;
        return this;
    }

    public GitLabCodeSuggestionsCreateCompletionPayloadBuilder context(final List<GitLabCodeSuggestionsCreateCompletionContext> context) {
        this.context = context;
        return this;
    }

    public GitLabCodeSuggestionsCreateCompletionPayload build() {
        return new GitLabCodeSuggestionsCreateCompletionPayload(currentFile, intent, generationType, stream, projectPath, userInstruction, context);
    }
}
