# Known issues

Places where the published API description is wrong or ambiguous, and what this library does about each. Every item names the Java types it affects. A response that does not decode, or a value that surprises you and is not listed here, is worth an issue.

## `accessrequests`

- **Where:** `GitLabGroupAccessRequestsApprovePayload` (`access_level`), `GitLabProjectAccessRequestsApprovePayload` (`access_level`)
  - **The API description:** The access levels of group links, access tokens, members and access requests are described as plain integers, while the same reference lists them: 5 to 50 for group links and 10 to 50 for the rest.
  - **This library:** Each level is a `GitLabAccessLevel`, wherever it is read or sent.
  - **You see:** An enum where the reference shows an integer; a value GitLab adds later reads as `UNRECOGNIZED`.

## `accesstokens`

- **Where:** `GitLabResourceAccessTokenWithToken` (`access_level`)
  - **The API description:** The access levels of group links, access tokens, members and access requests are described as plain integers, while the same reference lists them: 5 to 50 for group links and 10 to 50 for the rest.
  - **This library:** Each level is a `GitLabAccessLevel`, wherever it is read or sent.
  - **You see:** An enum where the reference shows an integer; a value GitLab adds later reads as `UNRECOGNIZED`.

## `codesnippets`

- **Where:** `GitLabCodeSnippetsApi` (`getFilesRaw()`, `getRaw()`)
  - **The API description:** Reading the raw content of a snippet or of one of its files is described as answering a snippet object or no content, but GitLab sends the content as plain text.
  - **This library:** Each returns the content as a `String`.
  - **You see:** You get the text itself, not a snippet record.

- **Where:** `GitLabPersonalSnippet` (`visibility`)
  - **The API description:** `visibility` is described as free text, while the requests that set it accept only `private`, `internal` and `public`.
  - **This library:** `visibility` is `GitLabVisibility`, the enum the requests use.
  - **You see:** An enum where the reference shows text; a value GitLab adds later reads as `UNRECOGNIZED`.

## `common`

- **Where:** `GitLabBasicProjectDetails` (`visibility`), `GitLabBasicSnippet` (`visibility`), `GitLabGroup` (`visibility`), `GitLabProject` (`visibility`), `GitLabSnippet` (`visibility`)
  - **The API description:** `visibility` is described as free text, while the requests that set it accept only `private`, `internal` and `public`.
  - **This library:** `visibility` is `GitLabVisibility`, the enum the requests use.
  - **You see:** An enum where the reference shows text; a value GitLab adds later reads as `UNRECOGNIZED`.

- **Where:** `GitLabCiJob` (`status`), `GitLabCiJobBasic` (`status`)
  - **The API description:** `status` of a job is described as free text, while the list filters of the same resources name the 13 values.
  - **This library:** `status` is a `GitLabJobStatus`.
  - **You see:** An enum where the reference shows text; a value GitLab adds later reads as `UNRECOGNIZED`.

- **Where:** `GitLabCiJobProject` (`ci_job_token_scope_enabled`)
  - **The API description:** `ci_job_token_scope_enabled` of the project of a CI job and of a CI bridge is described as a string, but GitLab sends a flag.
  - **This library:** It is read as a `Boolean`.
  - **You see:** A `Boolean` where the reference shows a string.

- **Where:** `GitLabCiPipeline` (`status`), `GitLabCiPipelineBasic` (`status`), `GitLabPackagePipeline` (`status`)
  - **The API description:** `status` of a pipeline is described as free text, while the list filters of the same resources name the 13 values.
  - **This library:** `status` is a `GitLabPipelineStatus`.
  - **You see:** An enum where the reference shows text; a value GitLab adds later reads as `UNRECOGNIZED`.

- **Where:** `GitLabCiVariable` (`variable_type`)
  - **The API description:** `variable_type` of a CI/CD variable is described as free text, while the requests that write it list `env_var` and `file`.
  - **This library:** `variable_type` is a `GitLabVariableType`.
  - **You see:** An enum where the reference shows text; a value GitLab adds later reads as `UNRECOGNIZED`.

- **Where:** `GitLabDeployment` (`status`)
  - **The API description:** `status` of a deployment is described as free text, while the list filters name the 7 values.
  - **This library:** `status` is a `GitLabDeploymentStatus`.
  - **You see:** An enum where the reference shows text; a value GitLab adds later reads as `UNRECOGNIZED`.

- **Where:** `GitLabEpic` (`due_date`, `due_date_fixed`, `end_date`, `start_date`, `start_date_fixed`), `GitLabRelatedEpic` (`due_date`, `due_date_fixed`, `end_date`, `start_date`, `start_date_fixed`)
  - **The API description:** These epic dates are described as a date and time, but GitLab sends a plain date such as `2024-03-01`.
  - **This library:** Each is read as a date.
  - **You see:** A `LocalDate` where the reference shows a date and time.

- **Where:** `GitLabEpic` (`references`), `GitLabRelatedEpic` (`references`)
  - **The API description:** `references` of an epic is described as an array of objects, but GitLab sends one object with the short, relative and full reference.
  - **This library:** It is one `GitLabIssuableReferences`, the type that issues and merge requests use.
  - **You see:** Read the references from one record, not from a list.

- **Where:** `GitLabEpicIssue` (`state`), `GitLabIssueBasic` (`state`)
  - **The API description:** `state` of an issue is described as free text, while the descriptions name the values `opened` and `closed`.
  - **This library:** `state` is a `GitLabIssueState`.
  - **You see:** An enum where the reference shows text; a value GitLab adds later reads as `UNRECOGNIZED`.

- **Where:** `GitLabGroup` (`default_branch_protection_defaults`)
  - **The API description:** `default_branch_protection_defaults` of a group is described as an object without properties, but GitLab sends `allowed_to_push`, `allow_force_push` and `allowed_to_merge`.
  - **This library:** It is a `GitLabGroupDefaultBranchProtectionDefaults` with those properties.
  - **You see:** Read the push and merge rules from the properties of the record; the reference lists none.

- **Where:** `GitLabGroupSearchListItem`
  - **The API description:** `GitLabGroupSearchListItem` is one of several object shapes, and nothing in the data says which one arrived.
  - **This library:** One record with the properties of every shape; a property is required only where every shape requires it.
  - **You see:** The properties of the other shapes are `null`, and the record does not say which shape arrived.

- **Where:** `GitLabInstanceSearchListItem`
  - **The API description:** `GitLabInstanceSearchListItem` is one of several object shapes, and nothing in the data says which one arrived.
  - **This library:** One record with the properties of every shape; a property is required only where every shape requires it.
  - **You see:** The properties of the other shapes are `null`, and the record does not say which shape arrived.

- **Where:** `GitLabLdapGroupLink` (`group_access`), `GitLabResourceAccessToken` (`access_level`), `GitLabSamlGroupLink` (`access_level`)
  - **The API description:** The access levels of group links, access tokens, members and access requests are described as plain integers, while the same reference lists them: 5 to 50 for group links and 10 to 50 for the rest.
  - **This library:** Each level is a `GitLabAccessLevel`, wherever it is read or sent.
  - **You see:** An enum where the reference shows an integer; a value GitLab adds later reads as `UNRECOGNIZED`.

- **Where:** `GitLabMember` (`access_level`)
  - **The API description:** `access_level` of a member is described as a string, but GitLab sends a whole number such as 50.
  - **This library:** `access_level` is a `GitLabAccessLevel`.
  - **You see:** An enum where the reference shows a string; a value GitLab adds later reads as `UNRECOGNIZED`.

- **Where:** `GitLabMergeRequest` (`state`), `GitLabMergeRequestBasic` (`state`)
  - **The API description:** `state` of a merge request is described as free text, while the descriptions name the values `opened`, `closed`, `locked` and `merged`.
  - **This library:** `state` is a `GitLabMergeRequestState`.
  - **You see:** An enum where the reference shows text; a value GitLab adds later reads as `UNRECOGNIZED`.

- **Where:** `GitLabMilestone` (`state`), `GitLabMilestoneWithStats` (`state`)
  - **The API description:** `state` of a milestone is described as free text, while the descriptions name the values `active` and `closed`.
  - **This library:** `state` is a `GitLabMilestoneState`.
  - **You see:** An enum where the reference shows text; a value GitLab adds later reads as `UNRECOGNIZED`.

- **Where:** `GitLabPackage` (`package_type`)
  - **The API description:** `package_type` of a package is described as free text, while the list filters name the 16 package types.
  - **This library:** `package_type` is a `GitLabPackageType`.
  - **You see:** An enum where the reference shows text; a value GitLab adds later reads as `UNRECOGNIZED`.

- **Where:** `GitLabPackage` (`tags[]`)
  - **The API description:** `tags` of a package is described as a list of objects without properties, but GitLab sends tag objects with `id`, `name` and more.
  - **This library:** It is a `List<GitLabPackageTag>`.
  - **You see:** Read the `name` of each tag from the list.

- **Where:** `GitLabPackageVersion` (`tags[]`)
  - **The API description:** `tags` of a package version is described as a list of objects without properties, but GitLab sends tag objects with `id`, `name` and more.
  - **This library:** It is a `List<GitLabPackageVersionTag>`.
  - **You see:** Read the `name` of each tag from the list.

- **Where:** `GitLabPersonalAccessToken` (`expires_at`)
  - **The API description:** `expires_at` of a personal access token is described as a date and time, but GitLab sends a plain date such as `2024-03-01`.
  - **This library:** It is read as a date.
  - **You see:** A `LocalDate` where the reference shows a date and time.

- **Where:** `GitLabProject` (`marked_for_deletion_at`, `marked_for_deletion_on`)
  - **The API description:** `marked_for_deletion_at` and `marked_for_deletion_on` of project entities are described as a date and time, but GitLab sends a plain date such as `2024-03-01`.
  - **This library:** Each is read as a date.
  - **You see:** A `LocalDate` where the reference shows a date and time.

- **Where:** `GitLabProtectedRefAccess` (`access_level`)
  - **The API description:** `access_level` of a protected branch or tag access is described as a plain integer, while the requests that set it list 0, 30, 40 and 60.
  - **This library:** `access_level` is a `GitLabProtectedRefAccessLevel`.
  - **You see:** An enum where the reference shows an integer; a value GitLab adds later reads as `UNRECOGNIZED`.

- **Where:** `GitLabReleaseLink` (`link_type`)
  - **The API description:** `link_type` of a release link is described as free text, while the requests that write it list `other`, `runbook`, `image` and `package`.
  - **This library:** `link_type` is a `GitLabReleaseLinkType`.
  - **You see:** An enum where the reference shows text; a value GitLab adds later reads as `UNRECOGNIZED`.

- **Where:** `GitLabUserPublic` (`last_activity_on`)
  - **The API description:** `last_activity_on` of the user entities is described as a date and time, but GitLab sends a plain date such as `2024-03-01`.
  - **This library:** It is read as a date.
  - **You see:** A `LocalDate` where the reference shows a date and time.

- **Where:** `GitLabWikiPage` (`format`), `GitLabWikiPageBasic` (`format`)
  - **The API description:** `format` of a wiki page is described as free text, while the requests that write it list `markdown`, `rdoc`, `asciidoc` and `org`.
  - **This library:** `format` is a `GitLabWikiFormat`.
  - **You see:** An enum where the reference shows text; a value GitLab adds later reads as `UNRECOGNIZED`.

## `databasedictionary`

- **Where:** `GitLabDictionaryTable` (`feature_categories[]`)
  - **The API description:** `feature_categories` of a database dictionary table is described as a list of strings, but GitLab can send `null` as an item.
  - **This library:** The list is a `List<@Nullable String>`.
  - **You see:** Check each item for `null` before you use it.

## `deployments`

- **Where:** `GitLabDeploymentExtended` (`status`)
  - **The API description:** `status` of a deployment is described as free text, while the list filters name the 7 values.
  - **This library:** `status` is a `GitLabDeploymentStatus`.
  - **You see:** An enum where the reference shows text; a value GitLab adds later reads as `UNRECOGNIZED`.

## `draftnotes`

- **Where:** `GitLabProjectDraftNotesApi` (`delete()`)
  - **The API description:** Deleting a note or a draft note is described as answering the deleted note, but GitLab answers 204 with no body.
  - **This library:** Each delete returns `void`.
  - **You see:** Nothing comes back; keep the note's data first if you need it.

## `environments`

- **Where:** `GitLabEnvironment` (`tier`)
  - **The API description:** `tier` of an environment is described as free text, while the requests that write it list `production`, `staging`, `testing`, `development` and `other`.
  - **This library:** `tier` is a `GitLabEnvironmentTier`.
  - **You see:** An enum where the reference shows text; a value GitLab adds later reads as `UNRECOGNIZED`.

## `events`

- **Where:** `GitLabEvent` (`target_iid`)
  - **The API description:** `target_iid` of an event is described as a 32-bit integer, but its values are larger.
  - **This library:** It is read as a `Long`.
  - **You see:** A `Long` where the reference shows a 32-bit integer.

## `featureflags`

- **Where:** `GitLabFeatureFlagStrategy` (`parameters`)
  - **The API description:** `parameters` of a feature flag strategy is described as a string that holds JSON text, but GitLab sends an object whose values are strings.
  - **This library:** It is a `Map<String, String>`.
  - **You see:** Read a parameter by its key, such as `userIds`; there is no JSON text to parse.

## `gitlabduoagentplatformflows`

- **Where:** `GitLabDuoAgentPlatformFlowsApi` (`getWorkflowsTraceJsonl()`)
  - **The API description:** The trace of a Duo workflow is described as answering no content, but GitLab sends JSON Lines.
  - **This library:** `getWorkflowsTraceJsonl` writes the body to an `OutputStream` or a `Path`.
  - **You see:** Pass a stream or a path; the method returns the number of bytes written, or the path.

## `groups`

- **Where:** `GitLabGroupDetail` (`default_branch_protection_defaults`)
  - **The API description:** `default_branch_protection_defaults` of the details of a group is described as an object without properties, but GitLab sends `allowed_to_push`, `allow_force_push` and `allowed_to_merge`.
  - **This library:** It is a `GitLabGroupDetailDefaultBranchProtectionDefaults` with those properties.
  - **You see:** Read the push and merge rules from the properties of the record; the reference lists none.

- **Where:** `GitLabGroupDetail` (`visibility`)
  - **The API description:** `visibility` is described as free text, while the requests that set it accept only `private`, `internal` and `public`.
  - **This library:** `visibility` is `GitLabVisibility`, the enum the requests use.
  - **You see:** An enum where the reference shows text; a value GitLab adds later reads as `UNRECOGNIZED`.

## `issuelinks`

- **Where:** `GitLabIssueLink` (`link_type`), `GitLabRelatedIssue` (`link_type`)
  - **The API description:** `link_type` of an issue link is described as free text, while the request that creates one lists `relates_to`, `blocks` and `is_blocked_by`.
  - **This library:** `link_type` is a `GitLabIssueLinkType`.
  - **You see:** An enum where the reference shows text; a value GitLab adds later reads as `UNRECOGNIZED`.

- **Where:** `GitLabRelatedIssue` (`state`)
  - **The API description:** `state` of an issue is described as free text, while the descriptions name the values `opened` and `closed`.
  - **This library:** `state` is a `GitLabIssueState`.
  - **You see:** An enum where the reference shows text; a value GitLab adds later reads as `UNRECOGNIZED`.

## `issues`

- **Where:** `GitLabIssue` (`state`)
  - **The API description:** `state` of an issue is described as free text, while the descriptions name the values `opened` and `closed`.
  - **This library:** `state` is a `GitLabIssueState`.
  - **You see:** An enum where the reference shows text; a value GitLab adds later reads as `UNRECOGNIZED`.

## `jobs`

- **Where:** `GitLabProjectJobsApi` (`getTrace()`)
  - **The API description:** Reading the log of a job is described as answering a job object, but GitLab sends the log as plain text.
  - **This library:** `getTrace` returns the log as a `String`.
  - **You see:** The log text; a job without a log gives an empty string.

## `labels`

- **Where:** `GitLabProjectLabelsApi` (`delete()`, `deleteByName()`)
  - **The API description:** Deleting a project label is described as answering the label, but GitLab answers 204 with no body.
  - **This library:** `delete` and `deleteByName` return `void`.
  - **You see:** Nothing comes back; keep the label's data first if you need it.

## `members`

- **Where:** `GitLabGroupMembersCreatePayload` (`access_level`), `GitLabGroupMembersUpdatePayload` (`access_level`), `GitLabProjectMembersCreatePayload` (`access_level`), `GitLabProjectMembersUpdatePayload` (`access_level`)
  - **The API description:** The access levels of group links, access tokens, members and access requests are described as plain integers, while the same reference lists them: 5 to 50 for group links and 10 to 50 for the rest.
  - **This library:** Each level is a `GitLabAccessLevel`, wherever it is read or sent.
  - **You see:** An enum where the reference shows an integer; a value GitLab adds later reads as `UNRECOGNIZED`.

## `mergerequests`

- **Where:** `GitLabGroupMergeRequestsListFilter` (`approved_by_ids`, `approved_by_usernames`, `approver_ids`), `GitLabInstanceMergeRequestsListFilter` (`approved_by_ids`, `approved_by_usernames`, `approver_ids`), `GitLabProjectMergeRequestsListFilter` (`approved_by_ids`, `approved_by_usernames`, `approver_ids`)
  - **The API description:** `approver_ids`, `approved_by_ids` and `approved_by_usernames` of the merge request lists are described as a string or an array of untyped items, and the string is not limited to the keywords `None` and `Any`.
  - **This library:** Each filter is a union of a text, for the keyword `None` or `Any`, and a list of ids (`List<Long>`) or of user names.
  - **You see:** Pass `None` or `Any` as text and several values as a list; GitLab answers 400 for any other text.

- **Where:** `GitLabMergeRequestChanges` (`state`)
  - **The API description:** `state` of a merge request is described as free text, while the descriptions name the values `opened`, `closed`, `locked` and `merged`.
  - **This library:** `state` is a `GitLabMergeRequestState`.
  - **You see:** An enum where the reference shows text; a value GitLab adds later reads as `UNRECOGNIZED`.

## `mergetrains`

- **Where:** `GitLabMergeRequestSimple` (`state`)
  - **The API description:** `state` of a merge request is described as free text, while the descriptions name the values `opened`, `closed`, `locked` and `merged`.
  - **This library:** `state` is a `GitLabMergeRequestState`.
  - **You see:** An enum where the reference shows text; a value GitLab adds later reads as `UNRECOGNIZED`.

## `notes`

- **Where:** `GitLabProjectNotesApi` (`deleteIssuesDiscussionsNotes()`, `deleteIssuesNotes()`, `deleteRequestsNotes()`, `deleteSnippetsNotes()`)
  - **The API description:** Deleting a note or a draft note is described as answering the deleted note, but GitLab answers 204 with no body.
  - **This library:** Each delete returns `void`.
  - **You see:** Nothing comes back; keep the note's data first if you need it.

## `pipelines`

- **Where:** `GitLabCiBridgeProject` (`ci_job_token_scope_enabled`)
  - **The API description:** `ci_job_token_scope_enabled` of the project of a CI job and of a CI bridge is described as a string, but GitLab sends a flag.
  - **This library:** It is read as a `Boolean`.
  - **You see:** A `Boolean` where the reference shows a string.

- **Where:** `GitLabCiPipelineWithMetadata` (`coverage`)
  - **The API description:** `coverage` of a pipeline is described as a number, but GitLab sends text such as `98.29`.
  - **This library:** It is a `String`.
  - **You see:** Parse `coverage` yourself when you need a number.

- **Where:** `GitLabCiPipelineWithMetadata` (`status`), `GitLabCiUserPipeline` (`status`)
  - **The API description:** `status` of a pipeline is described as free text, while the list filters of the same resources name the 13 values.
  - **This library:** `status` is a `GitLabPipelineStatus`.
  - **You see:** An enum where the reference shows text; a value GitLab adds later reads as `UNRECOGNIZED`.

- **Where:** `GitLabTestCaseEntity` (`execution_time`), `GitLabTestReportEntity` (`total_time`), `GitLabTestSuiteEntity` (`total_time`), `GitLabTestSuiteSummaryEntity` (`total_time`)
  - **The API description:** The durations of a test report are described as integers, but they are seconds with fractions such as 14.18.
  - **This library:** Each is read as a `Double`.
  - **You see:** A `Double` where the reference shows an integer.

## `pipelineschedules`

- **Where:** `GitLabCiInput` (`value`)
  - **The API description:** `value` of a pipeline schedule input is described as a string, but a CI/CD input can also be a number, a boolean or an array.
  - **This library:** `value` is a `GitLabCiInputValue`, a union of text, number, boolean and list.
  - **You see:** Check which kind of value you got before you use it; a kind that is none of these reads as `GitLabCiInputValueUnknown`.

## `projects`

- **Where:** `GitLabGroupAccess` (`access_level`), `GitLabProjectAccess` (`access_level`)
  - **The API description:** `access_level` of the group and project access of the current user is described as a string, but GitLab sends a whole number such as 50.
  - **This library:** It is read as an `Integer`.
  - **You see:** An `Integer` where the reference shows a string.

- **Where:** `GitLabProjectApi` (`getLanguages()`)
  - **The API description:** Reading the languages of a project is described as answering no content, but GitLab sends an object that maps each language to its share of the code in percent.
  - **This library:** `getLanguages` returns a `Map<String, Double>`.
  - **You see:** Read the share of a language by its name.

- **Where:** `GitLabProjectGroupLink` (`group_access`)
  - **The API description:** The access levels of group links, access tokens, members and access requests are described as plain integers, while the same reference lists them: 5 to 50 for group links and 10 to 50 for the rest.
  - **This library:** Each level is a `GitLabAccessLevel`, wherever it is read or sent.
  - **You see:** An enum where the reference shows an integer; a value GitLab adds later reads as `UNRECOGNIZED`.

- **Where:** `GitLabProjectWithAccess` (`marked_for_deletion_at`, `marked_for_deletion_on`), `GitLabProjectWithAccessAndCatalog` (`marked_for_deletion_at`, `marked_for_deletion_on`), `GitLabProjectWithCatalog` (`marked_for_deletion_at`, `marked_for_deletion_on`)
  - **The API description:** `marked_for_deletion_at` and `marked_for_deletion_on` of project entities are described as a date and time, but GitLab sends a plain date such as `2024-03-01`.
  - **This library:** Each is read as a date.
  - **You see:** A `LocalDate` where the reference shows a date and time.

- **Where:** `GitLabProjectWithAccess` (`visibility`), `GitLabProjectWithAccessAndCatalog` (`visibility`), `GitLabProjectWithCatalog` (`visibility`)
  - **The API description:** `visibility` is described as free text, while the requests that set it accept only `private`, `internal` and `public`.
  - **This library:** `visibility` is `GitLabVisibility`, the enum the requests use.
  - **You see:** An enum where the reference shows text; a value GitLab adds later reads as `UNRECOGNIZED`.

## `projectsnippets`

- **Where:** `GitLabProjectSnippet` (`visibility`)
  - **The API description:** `visibility` is described as free text, while the requests that set it accept only `private`, `internal` and `public`.
  - **This library:** `visibility` is `GitLabVisibility`, the enum the requests use.
  - **You see:** An enum where the reference shows text; a value GitLab adds later reads as `UNRECOGNIZED`.

- **Where:** `GitLabProjectSnippetsApi` (`getFilesRaw()`, `getRaw()`)
  - **The API description:** Reading the raw content of a snippet or of one of its files is described as answering a snippet object or no content, but GitLab sends the content as plain text.
  - **This library:** Each returns the content as a `String`.
  - **You see:** You get the text itself, not a snippet record.

## `projecttemplates`

- **Where:** `GitLabProjectTemplatesApi` (`get()`)
  - **The API description:** Reading one template of a project is described as answering a license for every kind, but only the `licenses` kind does; the other kinds answer only `name` and `content`.
  - **This library:** `get` returns an `Optional<GitLabTemplate>` with `name` and `content`.
  - **You see:** For the license-only fields, call `GitLabOpenSourceLicenseTemplatesApi.get`.

## `remotemirrors`

- **Where:** `GitLabProjectRemoteMirrorsUpdatePayload` (`auth_method`), `GitLabRemoteMirror` (`auth_method`)
  - **The API description:** `auth_method` of a remote mirror is described as free text, and the update request names its values only in the description: `ssh_public_key` and `password`.
  - **This library:** `auth_method` is a `GitLabRemoteMirrorAuthMethod`, also in the update request.
  - **You see:** An enum where the reference shows text; a value GitLab adds later reads as `UNRECOGNIZED`.

## `repositoryfiles`

- **Where:** `GitLabProjectRepositoryFilesApi` (`create()`, `get()`, `update()`)
  - **The API description:** Reading, creating and updating a repository file are described as answering no content, but GitLab sends the file for a read, and `file_path` with `branch` for the other two.
  - **This library:** `get` returns an `Optional<GitLabProjectRepositoryFilesGetResponse>`, and `create` and `update` return a record with `filePath` and `branch`.
  - **You see:** Read the name, size, content and commit ids of a file from the result of `get`.

- **Where:** `GitLabProjectRepositoryFilesApi` (`head()`, `headBlame()`)
  - **The API description:** Checking a repository file with HEAD, also in its blame form, is described with `ref` as a request body, but a HEAD request has no body and GitLab reads `ref` from the query.
  - **This library:** `head` and `headBlame` take a filter with a required `ref`, sent as a query parameter, and return a `boolean`.
  - **You see:** Pass the ref in the filter, such as `GitLabProjectRepositoryFilesHeadFilter.of(ref)`; there is no payload.

## `runners`

- **Where:** `GitLabCiJobBasicWithProject` (`status`)
  - **The API description:** `status` of a job is described as free text, while the list filters of the same resources name the 13 values.
  - **This library:** `status` is a `GitLabJobStatus`.
  - **You see:** An enum where the reference shows text; a value GitLab adds later reads as `UNRECOGNIZED`.

- **Where:** `GitLabCiRunnerDetails` (`locked`, `maximum_timeout`)
  - **The API description:** `locked` and `maximum_timeout` of a runner are described as strings, but the GitLab documentation shows a flag and a whole number or `null`.
  - **This library:** `locked` is a `Boolean` and `maximumTimeout` an `Integer`.
  - **You see:** Check `maximumTimeout` for `null`.

## `settings`

- **Where:** `GitLabApplicationSettingDefault` (`default_branch_protection_defaults`)
  - **The API description:** `default_branch_protection_defaults` of the application settings is described as an object without properties, but GitLab sends `allowed_to_push`, `allow_force_push` and `allowed_to_merge`.
  - **This library:** It is a `GitLabApplicationSettingDefaultBranchProtectionDefaults` with those properties.
  - **You see:** Read the push and merge rules from the properties of the record; the reference lists none.

## `users`

- **Where:** `GitLabUserPreferences` (`emoji_skin_tone`)
  - **The API description:** `emoji_skin_tone` of the user preferences is described as an integer, but GitLab sends the name of the skin tone, such as `default`.
  - **This library:** It is a `GitLabUserPreferencesEmojiSkinTone` enum of the six names the update request accepts.
  - **You see:** An enum where the reference shows an integer; a value GitLab adds later reads as `UNRECOGNIZED`.

- **Where:** `GitLabUserWithAdmin` (`last_activity_on`)
  - **The API description:** `last_activity_on` of the user entities is described as a date and time, but GitLab sends a plain date such as `2024-03-01`.
  - **This library:** It is read as a date.
  - **You see:** A `LocalDate` where the reference shows a date and time.

## `vscode`

- **Where:** `GitLabApiVsCodeSettingsEntitiesVsCodeManifest` (`latest`)
  - **The API description:** `latest` of the VS Code settings manifest is described as a string, but GitLab sends an object whose values are strings.
  - **This library:** It is a `Map<String, String>`.
  - **You see:** Read an entry by its key, such as `machines`.

## `workitems`

- **Where:** `GitLabGroupWorkItemsListWorkItemsFilter` (`relative_date_filters[*]`), `GitLabInstanceWorkItemsListNamespacesWorkItemsFilter` (`relative_date_filters[*]`), `GitLabProjectWorkItemsListWorkItemsFilter` (`relative_date_filters[*]`)
  - **The API description:** The relative date bounds of the work item list filters, such as `relative_date_filters[created_after][amount]` and its `[unit]`, are marked required, but a list needs none of them.
  - **This library:** Each is optional and `null` when you do not set it.
  - **You see:** Leave out the bounds you do not need; set the amount and the unit together for each one you use.
