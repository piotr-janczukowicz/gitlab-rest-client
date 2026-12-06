package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.util.List;
import java.util.Map;

@Generated
public final class GitLabInstanceSearchListItemBuilder {

    private String basename;
    private String data;
    private String path;
    private String filename;
    private Long id;
    private String ref;
    private Integer startline;
    private Long projectId;
    private Long groupId;
    private String shortId;
    private OffsetDateTime createdAt;
    private List<String> parentIds;
    private String title;
    private String message;
    private String authorName;
    private String authorEmail;
    private OffsetDateTime authoredDate;
    private String committerName;
    private String committerEmail;
    private OffsetDateTime committedDate;
    private Map<String, Object> trailers;
    private Map<String, Object> extendedTrailers;
    private String webUrl;
    private GitLabCommitStats stats;
    private String status;
    private GitLabCiPipelineBasic lastPipeline;
    private String type;
    private String body;
    private GitLabMergeRequestAuthor author;
    private Instant updatedAt;
    private Boolean system;
    private Long noteableId;
    private String noteableType;
    private String commitId;
    private Map<String, Object> position;
    private Boolean resolvable;
    private Boolean resolved;
    private GitLabUserBasic resolvedBy;
    private Instant resolvedAt;
    private List<GitLabSuggestion> suggestions;
    private Boolean confidential;
    private Boolean internal;
    private Boolean imported;
    private String importedFrom;
    private Long noteableIid;
    private Map<String, Object> commandsChanges;
    private String description;
    private String name;
    private String nameWithNamespace;
    private String pathWithNamespace;
    private String defaultBranch;
    private List<String> tagList;
    private List<String> topics;
    private String sshUrlToRepo;
    private String httpUrlToRepo;
    private String readmeUrl;
    private Integer forksCount;
    private String licenseUrl;
    private GitLabLicenseBasic license;
    private String avatarUrl;
    private Integer starCount;
    private Instant lastActivityAt;
    private GitLabVisibility visibility;
    private GitLabNamespaceBasic namespace;
    private List<GitLabCustomAttribute> customAttributes;
    private String repositoryStorage;
    private Long iid;
    private String state;
    private Instant closedAt;
    private GitLabUserBasic closedBy;
    private List<String> labels;
    private GitLabMilestone milestone;
    private List<GitLabUserBasic> assignees;
    private GitLabUserBasic assignee;
    private Integer userNotesCount;
    private Integer mergeRequestsCount;
    private Integer upvotes;
    private Integer downvotes;
    private LocalDate startDate;
    private LocalDate dueDate;
    private Boolean discussionLocked;
    private String issueType;
    private GitLabIssuableTimeStats timeStats;
    private GitLabTaskCompletionStatus taskCompletionStatus;
    private Integer weight;
    private Integer blockingIssuesCount;
    private Boolean hasTasks;
    private String taskStatus;
    private GitLabInstanceSearchListItemLinks links;
    private GitLabIssuableReferences references;
    private GitLabInstanceSearchListItemSeverity severity;
    private Boolean subscribed;
    private Long movedToId;
    private String serviceDeskReplyTo;
    private String epicIid;
    private GitLabEpicBaseEntity epic;
    private GitLabIteration iteration;
    private String healthStatus;
    private GitLabUserBasic mergedBy;
    private GitLabUserBasic mergeUser;
    private Instant mergedAt;
    private String titleHtml;
    private String descriptionHtml;
    private String targetBranch;
    private String sourceBranch;
    private List<GitLabUserBasic> reviewers;
    private Long sourceProjectId;
    private Long targetProjectId;
    private Boolean draft;
    private Boolean workInProgress;
    private Boolean mergeWhenPipelineSucceeds;
    private String mergeStatus;
    private String detailedMergeStatus;
    private Instant mergeAfter;
    private String sha;
    private String mergeCommitSha;
    private String squashCommitSha;
    private Boolean shouldRemoveSourceBranch;
    private Boolean forceRemoveSourceBranch;
    private Instant preparedAt;
    private Boolean allowCollaboration;
    private Boolean allowMaintainerToPush;
    private String reference;
    private Boolean squash;
    private Boolean squashOnMerge;
    private Boolean hasConflicts;
    private Boolean blockingDiscussionsResolved;
    private Integer approvalsBeforeMerge;
    private Boolean expired;
    private String rawUrl;
    private String fileName;
    private List<Map<String, Object>> files;
    private String username;
    private String publicEmail;
    private Boolean locked;
    private String avatarPath;

    private GitLabInstanceSearchListItemBuilder() {}

    public static GitLabInstanceSearchListItemBuilder builder() {
        return new GitLabInstanceSearchListItemBuilder();
    }

    public static GitLabInstanceSearchListItemBuilder builder(final GitLabInstanceSearchListItem from) {
        return new GitLabInstanceSearchListItemBuilder()
                .basename(from.basename())
                .data(from.data())
                .path(from.path())
                .filename(from.filename())
                .id(from.id())
                .ref(from.ref())
                .startline(from.startline())
                .projectId(from.projectId())
                .groupId(from.groupId())
                .shortId(from.shortId())
                .createdAt(from.createdAt())
                .parentIds(from.parentIds())
                .title(from.title())
                .message(from.message())
                .authorName(from.authorName())
                .authorEmail(from.authorEmail())
                .authoredDate(from.authoredDate())
                .committerName(from.committerName())
                .committerEmail(from.committerEmail())
                .committedDate(from.committedDate())
                .trailers(from.trailers())
                .extendedTrailers(from.extendedTrailers())
                .webUrl(from.webUrl())
                .stats(from.stats())
                .status(from.status())
                .lastPipeline(from.lastPipeline())
                .type(from.type())
                .body(from.body())
                .author(from.author())
                .updatedAt(from.updatedAt())
                .system(from.system())
                .noteableId(from.noteableId())
                .noteableType(from.noteableType())
                .commitId(from.commitId())
                .position(from.position())
                .resolvable(from.resolvable())
                .resolved(from.resolved())
                .resolvedBy(from.resolvedBy())
                .resolvedAt(from.resolvedAt())
                .suggestions(from.suggestions())
                .confidential(from.confidential())
                .internal(from.internal())
                .imported(from.imported())
                .importedFrom(from.importedFrom())
                .noteableIid(from.noteableIid())
                .commandsChanges(from.commandsChanges())
                .description(from.description())
                .name(from.name())
                .nameWithNamespace(from.nameWithNamespace())
                .pathWithNamespace(from.pathWithNamespace())
                .defaultBranch(from.defaultBranch())
                .tagList(from.tagList())
                .topics(from.topics())
                .sshUrlToRepo(from.sshUrlToRepo())
                .httpUrlToRepo(from.httpUrlToRepo())
                .readmeUrl(from.readmeUrl())
                .forksCount(from.forksCount())
                .licenseUrl(from.licenseUrl())
                .license(from.license())
                .avatarUrl(from.avatarUrl())
                .starCount(from.starCount())
                .lastActivityAt(from.lastActivityAt())
                .visibility(from.visibility())
                .namespace(from.namespace())
                .customAttributes(from.customAttributes())
                .repositoryStorage(from.repositoryStorage())
                .iid(from.iid())
                .state(from.state())
                .closedAt(from.closedAt())
                .closedBy(from.closedBy())
                .labels(from.labels())
                .milestone(from.milestone())
                .assignees(from.assignees())
                .assignee(from.assignee())
                .userNotesCount(from.userNotesCount())
                .mergeRequestsCount(from.mergeRequestsCount())
                .upvotes(from.upvotes())
                .downvotes(from.downvotes())
                .startDate(from.startDate())
                .dueDate(from.dueDate())
                .discussionLocked(from.discussionLocked())
                .issueType(from.issueType())
                .timeStats(from.timeStats())
                .taskCompletionStatus(from.taskCompletionStatus())
                .weight(from.weight())
                .blockingIssuesCount(from.blockingIssuesCount())
                .hasTasks(from.hasTasks())
                .taskStatus(from.taskStatus())
                .links(from.links())
                .references(from.references())
                .severity(from.severity())
                .subscribed(from.subscribed())
                .movedToId(from.movedToId())
                .serviceDeskReplyTo(from.serviceDeskReplyTo())
                .epicIid(from.epicIid())
                .epic(from.epic())
                .iteration(from.iteration())
                .healthStatus(from.healthStatus())
                .mergedBy(from.mergedBy())
                .mergeUser(from.mergeUser())
                .mergedAt(from.mergedAt())
                .titleHtml(from.titleHtml())
                .descriptionHtml(from.descriptionHtml())
                .targetBranch(from.targetBranch())
                .sourceBranch(from.sourceBranch())
                .reviewers(from.reviewers())
                .sourceProjectId(from.sourceProjectId())
                .targetProjectId(from.targetProjectId())
                .draft(from.draft())
                .workInProgress(from.workInProgress())
                .mergeWhenPipelineSucceeds(from.mergeWhenPipelineSucceeds())
                .mergeStatus(from.mergeStatus())
                .detailedMergeStatus(from.detailedMergeStatus())
                .mergeAfter(from.mergeAfter())
                .sha(from.sha())
                .mergeCommitSha(from.mergeCommitSha())
                .squashCommitSha(from.squashCommitSha())
                .shouldRemoveSourceBranch(from.shouldRemoveSourceBranch())
                .forceRemoveSourceBranch(from.forceRemoveSourceBranch())
                .preparedAt(from.preparedAt())
                .allowCollaboration(from.allowCollaboration())
                .allowMaintainerToPush(from.allowMaintainerToPush())
                .reference(from.reference())
                .squash(from.squash())
                .squashOnMerge(from.squashOnMerge())
                .hasConflicts(from.hasConflicts())
                .blockingDiscussionsResolved(from.blockingDiscussionsResolved())
                .approvalsBeforeMerge(from.approvalsBeforeMerge())
                .expired(from.expired())
                .rawUrl(from.rawUrl())
                .fileName(from.fileName())
                .files(from.files())
                .username(from.username())
                .publicEmail(from.publicEmail())
                .locked(from.locked())
                .avatarPath(from.avatarPath());
    }

    public GitLabInstanceSearchListItemBuilder basename(final String basename) {
        this.basename = basename;
        return this;
    }

    public GitLabInstanceSearchListItemBuilder data(final String data) {
        this.data = data;
        return this;
    }

    public GitLabInstanceSearchListItemBuilder path(final String path) {
        this.path = path;
        return this;
    }

    public GitLabInstanceSearchListItemBuilder filename(final String filename) {
        this.filename = filename;
        return this;
    }

    public GitLabInstanceSearchListItemBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabInstanceSearchListItemBuilder ref(final String ref) {
        this.ref = ref;
        return this;
    }

    public GitLabInstanceSearchListItemBuilder startline(final Integer startline) {
        this.startline = startline;
        return this;
    }

    public GitLabInstanceSearchListItemBuilder projectId(final Long projectId) {
        this.projectId = projectId;
        return this;
    }

    public GitLabInstanceSearchListItemBuilder groupId(final Long groupId) {
        this.groupId = groupId;
        return this;
    }

    public GitLabInstanceSearchListItemBuilder shortId(final String shortId) {
        this.shortId = shortId;
        return this;
    }

    public GitLabInstanceSearchListItemBuilder createdAt(final OffsetDateTime createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitLabInstanceSearchListItemBuilder parentIds(final List<String> parentIds) {
        this.parentIds = parentIds;
        return this;
    }

    public GitLabInstanceSearchListItemBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public GitLabInstanceSearchListItemBuilder message(final String message) {
        this.message = message;
        return this;
    }

    public GitLabInstanceSearchListItemBuilder authorName(final String authorName) {
        this.authorName = authorName;
        return this;
    }

    public GitLabInstanceSearchListItemBuilder authorEmail(final String authorEmail) {
        this.authorEmail = authorEmail;
        return this;
    }

    public GitLabInstanceSearchListItemBuilder authoredDate(final OffsetDateTime authoredDate) {
        this.authoredDate = authoredDate;
        return this;
    }

    public GitLabInstanceSearchListItemBuilder committerName(final String committerName) {
        this.committerName = committerName;
        return this;
    }

    public GitLabInstanceSearchListItemBuilder committerEmail(final String committerEmail) {
        this.committerEmail = committerEmail;
        return this;
    }

    public GitLabInstanceSearchListItemBuilder committedDate(final OffsetDateTime committedDate) {
        this.committedDate = committedDate;
        return this;
    }

    public GitLabInstanceSearchListItemBuilder trailers(final Map<String, Object> trailers) {
        this.trailers = trailers;
        return this;
    }

    public GitLabInstanceSearchListItemBuilder extendedTrailers(final Map<String, Object> extendedTrailers) {
        this.extendedTrailers = extendedTrailers;
        return this;
    }

    public GitLabInstanceSearchListItemBuilder webUrl(final String webUrl) {
        this.webUrl = webUrl;
        return this;
    }

    public GitLabInstanceSearchListItemBuilder stats(final GitLabCommitStats stats) {
        this.stats = stats;
        return this;
    }

    public GitLabInstanceSearchListItemBuilder status(final String status) {
        this.status = status;
        return this;
    }

    public GitLabInstanceSearchListItemBuilder lastPipeline(final GitLabCiPipelineBasic lastPipeline) {
        this.lastPipeline = lastPipeline;
        return this;
    }

    public GitLabInstanceSearchListItemBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public GitLabInstanceSearchListItemBuilder body(final String body) {
        this.body = body;
        return this;
    }

    public GitLabInstanceSearchListItemBuilder author(final GitLabMergeRequestAuthor author) {
        this.author = author;
        return this;
    }

    public GitLabInstanceSearchListItemBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitLabInstanceSearchListItemBuilder system(final Boolean system) {
        this.system = system;
        return this;
    }

    public GitLabInstanceSearchListItemBuilder noteableId(final Long noteableId) {
        this.noteableId = noteableId;
        return this;
    }

    public GitLabInstanceSearchListItemBuilder noteableType(final String noteableType) {
        this.noteableType = noteableType;
        return this;
    }

    public GitLabInstanceSearchListItemBuilder commitId(final String commitId) {
        this.commitId = commitId;
        return this;
    }

    public GitLabInstanceSearchListItemBuilder position(final Map<String, Object> position) {
        this.position = position;
        return this;
    }

    public GitLabInstanceSearchListItemBuilder resolvable(final Boolean resolvable) {
        this.resolvable = resolvable;
        return this;
    }

    public GitLabInstanceSearchListItemBuilder resolved(final Boolean resolved) {
        this.resolved = resolved;
        return this;
    }

    public GitLabInstanceSearchListItemBuilder resolvedBy(final GitLabUserBasic resolvedBy) {
        this.resolvedBy = resolvedBy;
        return this;
    }

    public GitLabInstanceSearchListItemBuilder resolvedAt(final Instant resolvedAt) {
        this.resolvedAt = resolvedAt;
        return this;
    }

    public GitLabInstanceSearchListItemBuilder suggestions(final List<GitLabSuggestion> suggestions) {
        this.suggestions = suggestions;
        return this;
    }

    public GitLabInstanceSearchListItemBuilder confidential(final Boolean confidential) {
        this.confidential = confidential;
        return this;
    }

    public GitLabInstanceSearchListItemBuilder internal(final Boolean internal) {
        this.internal = internal;
        return this;
    }

    public GitLabInstanceSearchListItemBuilder imported(final Boolean imported) {
        this.imported = imported;
        return this;
    }

    public GitLabInstanceSearchListItemBuilder importedFrom(final String importedFrom) {
        this.importedFrom = importedFrom;
        return this;
    }

    public GitLabInstanceSearchListItemBuilder noteableIid(final Long noteableIid) {
        this.noteableIid = noteableIid;
        return this;
    }

    public GitLabInstanceSearchListItemBuilder commandsChanges(final Map<String, Object> commandsChanges) {
        this.commandsChanges = commandsChanges;
        return this;
    }

    public GitLabInstanceSearchListItemBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabInstanceSearchListItemBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabInstanceSearchListItemBuilder nameWithNamespace(final String nameWithNamespace) {
        this.nameWithNamespace = nameWithNamespace;
        return this;
    }

    public GitLabInstanceSearchListItemBuilder pathWithNamespace(final String pathWithNamespace) {
        this.pathWithNamespace = pathWithNamespace;
        return this;
    }

    public GitLabInstanceSearchListItemBuilder defaultBranch(final String defaultBranch) {
        this.defaultBranch = defaultBranch;
        return this;
    }

    public GitLabInstanceSearchListItemBuilder tagList(final List<String> tagList) {
        this.tagList = tagList;
        return this;
    }

    public GitLabInstanceSearchListItemBuilder topics(final List<String> topics) {
        this.topics = topics;
        return this;
    }

    public GitLabInstanceSearchListItemBuilder sshUrlToRepo(final String sshUrlToRepo) {
        this.sshUrlToRepo = sshUrlToRepo;
        return this;
    }

    public GitLabInstanceSearchListItemBuilder httpUrlToRepo(final String httpUrlToRepo) {
        this.httpUrlToRepo = httpUrlToRepo;
        return this;
    }

    public GitLabInstanceSearchListItemBuilder readmeUrl(final String readmeUrl) {
        this.readmeUrl = readmeUrl;
        return this;
    }

    public GitLabInstanceSearchListItemBuilder forksCount(final Integer forksCount) {
        this.forksCount = forksCount;
        return this;
    }

    public GitLabInstanceSearchListItemBuilder licenseUrl(final String licenseUrl) {
        this.licenseUrl = licenseUrl;
        return this;
    }

    public GitLabInstanceSearchListItemBuilder license(final GitLabLicenseBasic license) {
        this.license = license;
        return this;
    }

    public GitLabInstanceSearchListItemBuilder avatarUrl(final String avatarUrl) {
        this.avatarUrl = avatarUrl;
        return this;
    }

    public GitLabInstanceSearchListItemBuilder starCount(final Integer starCount) {
        this.starCount = starCount;
        return this;
    }

    public GitLabInstanceSearchListItemBuilder lastActivityAt(final Instant lastActivityAt) {
        this.lastActivityAt = lastActivityAt;
        return this;
    }

    public GitLabInstanceSearchListItemBuilder visibility(final GitLabVisibility visibility) {
        this.visibility = visibility;
        return this;
    }

    public GitLabInstanceSearchListItemBuilder namespace(final GitLabNamespaceBasic namespace) {
        this.namespace = namespace;
        return this;
    }

    public GitLabInstanceSearchListItemBuilder customAttributes(final List<GitLabCustomAttribute> customAttributes) {
        this.customAttributes = customAttributes;
        return this;
    }

    public GitLabInstanceSearchListItemBuilder repositoryStorage(final String repositoryStorage) {
        this.repositoryStorage = repositoryStorage;
        return this;
    }

    public GitLabInstanceSearchListItemBuilder iid(final Long iid) {
        this.iid = iid;
        return this;
    }

    public GitLabInstanceSearchListItemBuilder state(final String state) {
        this.state = state;
        return this;
    }

    public GitLabInstanceSearchListItemBuilder closedAt(final Instant closedAt) {
        this.closedAt = closedAt;
        return this;
    }

    public GitLabInstanceSearchListItemBuilder closedBy(final GitLabUserBasic closedBy) {
        this.closedBy = closedBy;
        return this;
    }

    public GitLabInstanceSearchListItemBuilder labels(final List<String> labels) {
        this.labels = labels;
        return this;
    }

    public GitLabInstanceSearchListItemBuilder milestone(final GitLabMilestone milestone) {
        this.milestone = milestone;
        return this;
    }

    public GitLabInstanceSearchListItemBuilder assignees(final List<GitLabUserBasic> assignees) {
        this.assignees = assignees;
        return this;
    }

    public GitLabInstanceSearchListItemBuilder assignee(final GitLabUserBasic assignee) {
        this.assignee = assignee;
        return this;
    }

    public GitLabInstanceSearchListItemBuilder userNotesCount(final Integer userNotesCount) {
        this.userNotesCount = userNotesCount;
        return this;
    }

    public GitLabInstanceSearchListItemBuilder mergeRequestsCount(final Integer mergeRequestsCount) {
        this.mergeRequestsCount = mergeRequestsCount;
        return this;
    }

    public GitLabInstanceSearchListItemBuilder upvotes(final Integer upvotes) {
        this.upvotes = upvotes;
        return this;
    }

    public GitLabInstanceSearchListItemBuilder downvotes(final Integer downvotes) {
        this.downvotes = downvotes;
        return this;
    }

    public GitLabInstanceSearchListItemBuilder startDate(final LocalDate startDate) {
        this.startDate = startDate;
        return this;
    }

    public GitLabInstanceSearchListItemBuilder dueDate(final LocalDate dueDate) {
        this.dueDate = dueDate;
        return this;
    }

    public GitLabInstanceSearchListItemBuilder discussionLocked(final Boolean discussionLocked) {
        this.discussionLocked = discussionLocked;
        return this;
    }

    public GitLabInstanceSearchListItemBuilder issueType(final String issueType) {
        this.issueType = issueType;
        return this;
    }

    public GitLabInstanceSearchListItemBuilder timeStats(final GitLabIssuableTimeStats timeStats) {
        this.timeStats = timeStats;
        return this;
    }

    public GitLabInstanceSearchListItemBuilder taskCompletionStatus(final GitLabTaskCompletionStatus taskCompletionStatus) {
        this.taskCompletionStatus = taskCompletionStatus;
        return this;
    }

    public GitLabInstanceSearchListItemBuilder weight(final Integer weight) {
        this.weight = weight;
        return this;
    }

    public GitLabInstanceSearchListItemBuilder blockingIssuesCount(final Integer blockingIssuesCount) {
        this.blockingIssuesCount = blockingIssuesCount;
        return this;
    }

    public GitLabInstanceSearchListItemBuilder hasTasks(final Boolean hasTasks) {
        this.hasTasks = hasTasks;
        return this;
    }

    public GitLabInstanceSearchListItemBuilder taskStatus(final String taskStatus) {
        this.taskStatus = taskStatus;
        return this;
    }

    public GitLabInstanceSearchListItemBuilder links(final GitLabInstanceSearchListItemLinks links) {
        this.links = links;
        return this;
    }

    public GitLabInstanceSearchListItemBuilder references(final GitLabIssuableReferences references) {
        this.references = references;
        return this;
    }

    public GitLabInstanceSearchListItemBuilder severity(final GitLabInstanceSearchListItemSeverity severity) {
        this.severity = severity;
        return this;
    }

    public GitLabInstanceSearchListItemBuilder subscribed(final Boolean subscribed) {
        this.subscribed = subscribed;
        return this;
    }

    public GitLabInstanceSearchListItemBuilder movedToId(final Long movedToId) {
        this.movedToId = movedToId;
        return this;
    }

    public GitLabInstanceSearchListItemBuilder serviceDeskReplyTo(final String serviceDeskReplyTo) {
        this.serviceDeskReplyTo = serviceDeskReplyTo;
        return this;
    }

    public GitLabInstanceSearchListItemBuilder epicIid(final String epicIid) {
        this.epicIid = epicIid;
        return this;
    }

    public GitLabInstanceSearchListItemBuilder epic(final GitLabEpicBaseEntity epic) {
        this.epic = epic;
        return this;
    }

    public GitLabInstanceSearchListItemBuilder iteration(final GitLabIteration iteration) {
        this.iteration = iteration;
        return this;
    }

    public GitLabInstanceSearchListItemBuilder healthStatus(final String healthStatus) {
        this.healthStatus = healthStatus;
        return this;
    }

    public GitLabInstanceSearchListItemBuilder mergedBy(final GitLabUserBasic mergedBy) {
        this.mergedBy = mergedBy;
        return this;
    }

    public GitLabInstanceSearchListItemBuilder mergeUser(final GitLabUserBasic mergeUser) {
        this.mergeUser = mergeUser;
        return this;
    }

    public GitLabInstanceSearchListItemBuilder mergedAt(final Instant mergedAt) {
        this.mergedAt = mergedAt;
        return this;
    }

    public GitLabInstanceSearchListItemBuilder titleHtml(final String titleHtml) {
        this.titleHtml = titleHtml;
        return this;
    }

    public GitLabInstanceSearchListItemBuilder descriptionHtml(final String descriptionHtml) {
        this.descriptionHtml = descriptionHtml;
        return this;
    }

    public GitLabInstanceSearchListItemBuilder targetBranch(final String targetBranch) {
        this.targetBranch = targetBranch;
        return this;
    }

    public GitLabInstanceSearchListItemBuilder sourceBranch(final String sourceBranch) {
        this.sourceBranch = sourceBranch;
        return this;
    }

    public GitLabInstanceSearchListItemBuilder reviewers(final List<GitLabUserBasic> reviewers) {
        this.reviewers = reviewers;
        return this;
    }

    public GitLabInstanceSearchListItemBuilder sourceProjectId(final Long sourceProjectId) {
        this.sourceProjectId = sourceProjectId;
        return this;
    }

    public GitLabInstanceSearchListItemBuilder targetProjectId(final Long targetProjectId) {
        this.targetProjectId = targetProjectId;
        return this;
    }

    public GitLabInstanceSearchListItemBuilder draft(final Boolean draft) {
        this.draft = draft;
        return this;
    }

    public GitLabInstanceSearchListItemBuilder workInProgress(final Boolean workInProgress) {
        this.workInProgress = workInProgress;
        return this;
    }

    public GitLabInstanceSearchListItemBuilder mergeWhenPipelineSucceeds(final Boolean mergeWhenPipelineSucceeds) {
        this.mergeWhenPipelineSucceeds = mergeWhenPipelineSucceeds;
        return this;
    }

    public GitLabInstanceSearchListItemBuilder mergeStatus(final String mergeStatus) {
        this.mergeStatus = mergeStatus;
        return this;
    }

    public GitLabInstanceSearchListItemBuilder detailedMergeStatus(final String detailedMergeStatus) {
        this.detailedMergeStatus = detailedMergeStatus;
        return this;
    }

    public GitLabInstanceSearchListItemBuilder mergeAfter(final Instant mergeAfter) {
        this.mergeAfter = mergeAfter;
        return this;
    }

    public GitLabInstanceSearchListItemBuilder sha(final String sha) {
        this.sha = sha;
        return this;
    }

    public GitLabInstanceSearchListItemBuilder mergeCommitSha(final String mergeCommitSha) {
        this.mergeCommitSha = mergeCommitSha;
        return this;
    }

    public GitLabInstanceSearchListItemBuilder squashCommitSha(final String squashCommitSha) {
        this.squashCommitSha = squashCommitSha;
        return this;
    }

    public GitLabInstanceSearchListItemBuilder shouldRemoveSourceBranch(final Boolean shouldRemoveSourceBranch) {
        this.shouldRemoveSourceBranch = shouldRemoveSourceBranch;
        return this;
    }

    public GitLabInstanceSearchListItemBuilder forceRemoveSourceBranch(final Boolean forceRemoveSourceBranch) {
        this.forceRemoveSourceBranch = forceRemoveSourceBranch;
        return this;
    }

    public GitLabInstanceSearchListItemBuilder preparedAt(final Instant preparedAt) {
        this.preparedAt = preparedAt;
        return this;
    }

    public GitLabInstanceSearchListItemBuilder allowCollaboration(final Boolean allowCollaboration) {
        this.allowCollaboration = allowCollaboration;
        return this;
    }

    public GitLabInstanceSearchListItemBuilder allowMaintainerToPush(final Boolean allowMaintainerToPush) {
        this.allowMaintainerToPush = allowMaintainerToPush;
        return this;
    }

    public GitLabInstanceSearchListItemBuilder reference(final String reference) {
        this.reference = reference;
        return this;
    }

    public GitLabInstanceSearchListItemBuilder squash(final Boolean squash) {
        this.squash = squash;
        return this;
    }

    public GitLabInstanceSearchListItemBuilder squashOnMerge(final Boolean squashOnMerge) {
        this.squashOnMerge = squashOnMerge;
        return this;
    }

    public GitLabInstanceSearchListItemBuilder hasConflicts(final Boolean hasConflicts) {
        this.hasConflicts = hasConflicts;
        return this;
    }

    public GitLabInstanceSearchListItemBuilder blockingDiscussionsResolved(final Boolean blockingDiscussionsResolved) {
        this.blockingDiscussionsResolved = blockingDiscussionsResolved;
        return this;
    }

    public GitLabInstanceSearchListItemBuilder approvalsBeforeMerge(final Integer approvalsBeforeMerge) {
        this.approvalsBeforeMerge = approvalsBeforeMerge;
        return this;
    }

    public GitLabInstanceSearchListItemBuilder expired(final Boolean expired) {
        this.expired = expired;
        return this;
    }

    public GitLabInstanceSearchListItemBuilder rawUrl(final String rawUrl) {
        this.rawUrl = rawUrl;
        return this;
    }

    public GitLabInstanceSearchListItemBuilder fileName(final String fileName) {
        this.fileName = fileName;
        return this;
    }

    public GitLabInstanceSearchListItemBuilder files(final List<Map<String, Object>> files) {
        this.files = files;
        return this;
    }

    public GitLabInstanceSearchListItemBuilder username(final String username) {
        this.username = username;
        return this;
    }

    public GitLabInstanceSearchListItemBuilder publicEmail(final String publicEmail) {
        this.publicEmail = publicEmail;
        return this;
    }

    public GitLabInstanceSearchListItemBuilder locked(final Boolean locked) {
        this.locked = locked;
        return this;
    }

    public GitLabInstanceSearchListItemBuilder avatarPath(final String avatarPath) {
        this.avatarPath = avatarPath;
        return this;
    }

    public GitLabInstanceSearchListItem build() {
        return new GitLabInstanceSearchListItem(basename, data, path, filename, id, ref, startline, projectId, groupId, shortId, createdAt, parentIds, title, message, authorName, authorEmail, authoredDate, committerName, committerEmail, committedDate, trailers, extendedTrailers, webUrl, stats, status, lastPipeline, type, body, author, updatedAt, system, noteableId, noteableType, commitId, position, resolvable, resolved, resolvedBy, resolvedAt, suggestions, confidential, internal, imported, importedFrom, noteableIid, commandsChanges, description, name, nameWithNamespace, pathWithNamespace, defaultBranch, tagList, topics, sshUrlToRepo, httpUrlToRepo, readmeUrl, forksCount, licenseUrl, license, avatarUrl, starCount, lastActivityAt, visibility, namespace, customAttributes, repositoryStorage, iid, state, closedAt, closedBy, labels, milestone, assignees, assignee, userNotesCount, mergeRequestsCount, upvotes, downvotes, startDate, dueDate, discussionLocked, issueType, timeStats, taskCompletionStatus, weight, blockingIssuesCount, hasTasks, taskStatus, links, references, severity, subscribed, movedToId, serviceDeskReplyTo, epicIid, epic, iteration, healthStatus, mergedBy, mergeUser, mergedAt, titleHtml, descriptionHtml, targetBranch, sourceBranch, reviewers, sourceProjectId, targetProjectId, draft, workInProgress, mergeWhenPipelineSucceeds, mergeStatus, detailedMergeStatus, mergeAfter, sha, mergeCommitSha, squashCommitSha, shouldRemoveSourceBranch, forceRemoveSourceBranch, preparedAt, allowCollaboration, allowMaintainerToPush, reference, squash, squashOnMerge, hasConflicts, blockingDiscussionsResolved, approvalsBeforeMerge, expired, rawUrl, fileName, files, username, publicEmail, locked, avatarPath);
    }
}
