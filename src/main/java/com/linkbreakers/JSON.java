/*
 * Linkbreakers API
 * The Linkbreakers REST API: links, QR codes, workflows, visitors and analytics, as JSON over HTTPS. Send a workspace API token as `Authorization: Bearer <token>`.  ## Entry points  `GET https://api.linkbreakers.com/` and `GET https://api.linkbreakers.com/v1` answer without credentials with the API's name, version and links. This document is served at `https://api.linkbreakers.com/openapi.json`.  ## Rate limits  Every response describes where the caller stands in the IETF `RateLimit-Policy` and `RateLimit` header fields (draft-ietf-httpapi-ratelimit-headers), and in `RateLimit-Limit`, `RateLimit-Remaining`, `RateLimit-Reset` and `X-RateLimit-Limit`, `X-RateLimit-Remaining`, `X-RateLimit-Reset` (a Unix timestamp) for clients that read those. A request past the limit gets `429 Too Many Requests` with `Retry-After` in seconds.  - Workspace API token: 720 requests per 60 seconds, per token. - Dashboard session or OAuth token: 600 requests per 60 seconds, per token. - No credentials: 300 requests per 60 seconds, per client IP.  Each plan also includes a number of API calls per billing cycle. Past it, calls answer `429` with the code `MAX_PUBLIC_API_QUERIED_REACHED` until the cycle renews or the plan changes.  ## Pagination  Every list pages with opaque cursors (AIP-158). Pass `pageSize`, then send the `nextPageToken` of each response back as `pageToken` (or its alias `cursor`) to get the next page. An empty or absent `nextPageToken` means the list is complete. Each list operation describes this in `x-pagination`.  ## Batches and background jobs  `POST /v1/links/bulk` creates up to 250 links in one transactional request; `POST /v1/links/batch` takes the same links as a bare JSON array. `POST /v1/links/bulk/jobs` accepts the same batch and answers `202 Accepted` at once with a link job and a `Location` header; poll `GET /v1/links/jobs/{id}` until `status` is `LINK_JOB_STATUS_SUCCEEDED` (the created link ids are in `linksBulkCreate.linkIds`) or `LINK_JOB_STATUS_FAILED` (`error` says why, and nothing was created). Link jobs can be read for 24 hours after they finish.  ## Paused workspaces  A free workspace whose members have not verified any email address is paused 7 days after sign-up. Its calls then answer `403` with the code `WORKSPACE_UNVERIFIED` and change nothing; QR codes and links keep working for visitors. To lift the pause, ask the workspace owner to verify their email: `POST /v1/members/email-verification` sends the verification email again, and works while the workspace is paused. `unverifiedPauseAt` on the workspace says when the pause starts.  ## Versioning and deprecation  The version is in the path: every operation lives under `/v1`. Within a version, changes are additive only: new operations, new optional request fields, new response fields and new enum values. Clients should ignore fields and enum values they do not know. Anything that would break an existing client ships under a new path version instead.  An operation is retired in two steps. First it is deprecated: it keeps working, is flagged `deprecated: true` in this document, and every response carries a `Deprecation` header field (RFC 9745) with the time it was deprecated and a `Link` with `rel=\"deprecation\"` to the policy. Then, at least 180 days later, it may be removed; that date is announced in advance in a `Sunset` header field (RFC 8594) and as `x-sunset` on the operation. The full policy: https://linkbreakers.com/help/article/api-versioning-and-deprecation-policy  A renamed operation keeps answering its former path while clients still call it, until that path's sunset at the latest: a former path no client calls for 14 days is removed. Responses on a former path carry the same `Deprecation`, `Sunset` and `Link` header fields; this document lists only the current path, and the policy lists the former paths that still answer.  ## Idempotent retries  Every POST, PUT and PATCH accepts an optional `Idempotency-Key` header (draft-ietf-httpapi-idempotency-key-header). Send a new unique value, such as a UUID, with each logical request and reuse it only to retry that request. A retry with the same key and the same request returns the first response, marked `Idempotent-Replayed: true`, instead of running again. Keys are scoped to the token and kept for 24 hours. The same key with a different request is refused with `422`, and a retry while the first request is still running gets `409` with `Retry-After`. Server errors (5xx) and refusals such as 401, 403 and 429 are not stored, so retrying them runs the request again.  ## Identifying your client  Send a `Linkbreakers-Client` request header saying which client made the call: `<client>/<version> (<details>)`, for example `my-integration/1.2.0 (python 3.12; linux)`. The official SDKs, the CLI and the MCP bridge set it for you, as `sdk-python/2.3.1 (python 3.12.4; linux)` or `cli/1.4.0 (darwin arm64)`. It is optional and changes nothing about how a request is handled; it tells us which clients and versions are in use, so we know what can be retired and what to fix first. Keep the details short and free of personal data. Browsers may send it too: it is allowed by CORS.
 *
 * The version of the OpenAPI document: 1.206.0
 * 
 *
 * NOTE: This class is auto generated by OpenAPI Generator (https://openapi-generator.tech).
 * https://openapi-generator.tech
 * Do not edit the class manually.
 */


package com.linkbreakers;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonParseException;
import com.google.gson.TypeAdapter;
import com.google.gson.internal.bind.util.ISO8601Utils;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import com.google.gson.JsonElement;
import io.gsonfire.GsonFireBuilder;
import io.gsonfire.TypeSelector;

import okio.ByteString;

import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.StringReader;
import java.lang.reflect.Type;
import java.nio.charset.StandardCharsets;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.ParsePosition;
import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Date;
import java.util.Locale;
import java.util.Map;
import java.util.HashMap;

/*
 * A JSON utility class
 *
 * NOTE: in the future, this class may be converted to static, which may break
 *       backward-compatibility
 */
public class JSON {
    private static Gson gson;
    private static boolean isLenientOnJson = false;
    private static DateTypeAdapter dateTypeAdapter = new DateTypeAdapter();
    private static SqlDateTypeAdapter sqlDateTypeAdapter = new SqlDateTypeAdapter();
    private static OffsetDateTimeTypeAdapter offsetDateTimeTypeAdapter = new OffsetDateTimeTypeAdapter();
    private static LocalDateTypeAdapter localDateTypeAdapter = new LocalDateTypeAdapter();
    private static ByteArrayAdapter byteArrayAdapter = new ByteArrayAdapter();

    @SuppressWarnings("unchecked")
    public static GsonBuilder createGson() {
        GsonFireBuilder fireBuilder = new GsonFireBuilder()
        ;
        GsonBuilder builder = fireBuilder.createGsonBuilder();
        return builder;
    }

    private static String getDiscriminatorValue(JsonElement readElement, String discriminatorField) {
        JsonElement element = readElement.getAsJsonObject().get(discriminatorField);
        if (null == element) {
            throw new IllegalArgumentException("missing discriminator field: <" + discriminatorField + ">");
        }
        return element.getAsString();
    }

    /**
     * Returns the Java class that implements the OpenAPI schema for the specified discriminator value.
     *
     * @param classByDiscriminatorValue The map of discriminator values to Java classes.
     * @param discriminatorValue The value of the OpenAPI discriminator in the input data.
     * @return The Java class that implements the OpenAPI schema
     */
    private static Class getClassByDiscriminator(Map classByDiscriminatorValue, String discriminatorValue) {
        Class clazz = (Class) classByDiscriminatorValue.get(discriminatorValue);
        if (null == clazz) {
            throw new IllegalArgumentException("cannot determine model class of name: <" + discriminatorValue + ">");
        }
        return clazz;
    }

    static {
        GsonBuilder gsonBuilder = createGson();
        gsonBuilder.registerTypeAdapter(Date.class, dateTypeAdapter);
        gsonBuilder.registerTypeAdapter(java.sql.Date.class, sqlDateTypeAdapter);
        gsonBuilder.registerTypeAdapter(OffsetDateTime.class, offsetDateTimeTypeAdapter);
        gsonBuilder.registerTypeAdapter(LocalDate.class, localDateTypeAdapter);
        gsonBuilder.registerTypeAdapter(byte[].class, byteArrayAdapter);
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.Agent.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.AgentClaim.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.AgentGuardrailList.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.AgentGuardrailPreset.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.AgentKnowledgeItem.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.AgentLimits.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.AgentQuestionHandlingPreset.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.AgentReplyLengthPreset.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.AgentRolePreset.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.AgentTonePreset.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.AgentUsage.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.AgentsServiceCreateKnowledgeItemBody.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.AgentsServiceUpdateBody.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.AgentsServiceUpdateKnowledgeItemBody.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.AnalyticsDashboard.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.AnalyticsDashboardsServiceGenerateWidgetSummaryBody.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.AnalyticsDashboardsServiceUpdateBody.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.AnalyticsWidgetResult.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.ApiScopeInfo.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.ApiTag.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.ApplyPageThemeTemplateRequest.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.ApplyPageThemeTemplateResponse.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.ApplyQrcodeTemplateRequest.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.ApplyQrcodeTemplateResponse.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.AssistantCompleteAttachmentUploadResponse.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.AssistantCreateAttachmentUploadRequest.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.AssistantCreateAttachmentUploadResponse.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.AssistantDisplayMessage.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.AssistantDisplayMessageAttachment.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.AssistantGetConversationResponse.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.AssistantMarkConversationReadRequest.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.AssistantMarkConversationReadResponse.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.AttributeCapture.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.AttributeValueDataPoint.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.AttributeValueEntry.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.AttributeWrite.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.AutoLayoutWorkflowResponse.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.BackButton.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.BackgroundOptions.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.BreakdownDataPoint.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.BulkInsertWorkflowStepOverride.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.BulkInsertWorkflowStepRequest.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.BulkInsertWorkflowStepResponse.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.BulkInsertWorkflowStepResult.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.BulkPageThemeChange.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.BulkPageThemeResult.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.BulkPageThemeValues.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.BulkStepBranch.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.BulkUpdatePageThemesRequest.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.BulkUpdatePageThemesResponse.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.CanvasPosition.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.ChatBotCollectedValue.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.ChatBotObjective.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.ChatBotPayload.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.ChatBotTraceData.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.ChatBotTraceMessage.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.ChatDisplayMessage.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.ChatUIAction.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.ChatUIOption.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.CheckShortlinkAvailabilityResponse.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.ClaimAgentWorkspaceRequest.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.ClientRedirectPayload.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.CompleteContactToolOAuthResponse.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.CompleteFormToolOAuthResponse.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.CompleteMediaReplaceResponse.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.CompleteMediaUploadResponse.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.CompletePublicMediaUploadResponse.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.CompleteSlackOAuthRequest.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.CompleteSlackOAuthResponse.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.ConnectContactToolResponse.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.ConnectFormToolResponse.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.ConnectWorkflowStepResponse.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.ContactCardTraceCard.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.ContactCardTraceData.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.ContactConnection.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.ContactField.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.ContactFieldMapping.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.ContactIntegrationsServiceCompleteOAuthBody.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.ContactIntegrationsServiceConnectToolBody.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.ContactIntegrationsServiceStartOAuthBody.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.ContactIntegrationsServiceUpdateBody.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.ContactList.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.ContactPipeline.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.ContactPipelineStage.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.ContactSyncOptions.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.ContactToolCapabilities.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.ContactToolInfo.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.ContainerConfig.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.CornersDotOptions.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.CornersSquareOptions.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.CountryConditionOutcome.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.CountryConditionPayload.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.CountryConditionTraceData.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.CountryConditionTraceOption.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.CreateAgentKnowledgeItemResponse.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.CreateAgentRequest.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.CreateAgentResponse.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.CreateBulkLinksRequest.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.CreateBulkLinksResponse.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.CreateContactLinkRequest.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.CreateContactLinkResponse.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.CreateCustomDomainRequest.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.CreateCustomDomainResponse.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.CreateDashboardRequest.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.CreateDashboardResponse.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.CreateDirectoryRequest.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.CreateDirectoryResponse.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.CreateEventTraceResponse.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.CreateLinkRequest.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.CreateLinkResponse.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.CreateMediaReplaceUploadResponse.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.CreateMediaUploadRequest.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.CreateMediaUploadResponse.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.CreateMyWorkspaceRequest.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.CreateMyWorkspaceResponse.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.CreateOpenMediaLinkRequest.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.CreateOpenMediaLinkResponse.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.CreatePageThemeTemplateRequest.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.CreatePageThemeTemplateResponse.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.CreatePublicMediaUploadRequest.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.CreatePublicMediaUploadResponse.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.CreateQrcodeDesignRequest.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.CreateQrcodeDesignResponse.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.CreateQrcodeTemplateRequest.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.CreateQrcodeTemplateResponse.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.CreateThankYouLinkRequest.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.CreateThankYouLinkResponse.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.CreateWebhookRequest.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.CreateWebhookResponse.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.CreateWorkflowStepResponse.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.CreateWorkspaceTokenRequest.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.CreateWorkspaceTokenResponse.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.CreditTopup.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.CustomDomain.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.CustomDomainDnsRecord.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.CustomDomainOneClickSetup.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.CustomDomainSetupGuide.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.CustomDomainsServiceUpdateBody.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.DashboardConfig.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.DashboardWidget.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.DayOfMonthConditionPayload.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.DayOfMonthConditionTraceData.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.DayOfMonthConditionTraceOption.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.DayOfMonthOption.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.DayOfWeekConditionPayload.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.DayOfWeekConditionTraceData.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.DayOfWeekConditionTraceOption.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.DayOfWeekOption.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.DeleteAttributeResponse.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.DeleteVisitorResponse.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.DetectedToolForm.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.Device.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.DeviceActorConditionOption.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.DeviceActorConditionPayload.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.DeviceActorConditionTraceData.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.DeviceActorConditionTraceOption.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.DeviceBrandConditionOption.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.DeviceBrandConditionPayload.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.DeviceBrandConditionTraceData.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.DeviceBrandConditionTraceOption.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.DeviceBrowserConditionOption.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.DeviceBrowserConditionPayload.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.DeviceBrowserConditionTraceData.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.DeviceBrowserConditionTraceOption.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.DeviceDataPoint.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.DeviceInput.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.DevicePlatformConditionOption.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.DevicePlatformConditionPayload.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.DevicePlatformConditionTraceData.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.DevicePlatformConditionTraceOption.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.DeviceTypeConditionOption.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.DeviceTypeConditionPayload.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.DeviceTypeConditionTraceData.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.DeviceTypeConditionTraceOption.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.DirectoriesServiceUpdateBody.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.Directory.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.DisconnectWorkflowStepResponse.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.DismissWorkspaceUsageNoticeRequest.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.DotsOptions.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.EntryAccessTraceData.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.ErrorResponse.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.Event.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.EventTrace.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.EventTraceData.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.EventsMetric.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.EventsServiceCreateTraceBody.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.EventsServiceUpdateDeviceBody.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.EventsTimeSeries.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.EventsTimeSeriesData.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.ExportWorkflowStepsResponse.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.FindMatchingPageThemeTemplateResponse.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.FiringRetargetingPixel.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.FontConfig.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.FormConnection.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.FormField.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.FormFieldOption.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.FormIntegrationsServiceChooseFormLinkBody.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.FormIntegrationsServiceCompleteOAuthBody.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.FormIntegrationsServiceConnectBody.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.FormIntegrationsServiceUpdateBody.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.FormPayload.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.FormTraceData.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.FormTraceDataField.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.FunnelBranch.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.FunnelStep.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.GenerateShortlinkResponse.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.GenerateWidgetSummaryResponse.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.GeoDataPoint.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.GetAgentClaimRequest.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.GetAgentResponse.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.GetAttributeDistributionRequest.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.GetAttributeDistributionResponse.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.GetAttributeMetricRequest.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.GetAttributeMetricResponse.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.GetAttributeValuesRequest.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.GetAttributeValuesResponse.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.GetBreakdownRequest.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.GetBreakdownResponse.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.GetContactConnectionResponse.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.GetContactToolResponse.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.GetCustomDomainResponse.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.GetCustomDomainSetupGuideResponse.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.GetDataCollectionResponse.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.GetDeviceDistributionRequest.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.GetDeviceDistributionResponse.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.GetDirectoryResponse.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.GetEventsTimeSeriesRequest.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.GetEventsTimeSeriesResponse.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.GetFormConnectionResponse.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.GetFormToolOAuthURLResponse.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.GetGeoBreakdownRequest.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.GetGeoBreakdownResponse.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.GetGoogleAnalyticsIntegrationResponse.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.GetGroupedTimeSeriesRequest.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.GetGroupedTimeSeriesResponse.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.GetHourOfDayDistributionRequest.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.GetHourOfDayDistributionResponse.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.GetLinkResponse.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.GetLinkSettingResponse.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.GetMediaResponse.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.GetPageThemeResponse.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.GetQrcodeDesignResponse.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.GetRetargetingPixelsResponse.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.GetReviewRewardOfferResponse.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.GetSharedLocationsResponse.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.GetSlackIntegrationResponse.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.GetSlackOAuthURLResponse.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.GetStepFunnelRequest.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.GetStepFunnelResponse.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.GetTopLinksRequest.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.GetTopLinksResponse.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.GetTrafficSplitResultsRequest.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.GetTrafficSplitResultsResponse.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.GetVisitorTrendsRequest.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.GetVisitorTrendsResponse.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.GetWalletPassSupportResponse.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.GetWebhookResponse.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.GetWidgetSummaryResponse.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.GetWorkflowStepResponse.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.GetWorkspaceTokenResponse.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.GoogleAnalyticsAttributeKeys.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.GoogleAnalyticsIntegration.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.GooglerpcStatus.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.HourOfDayDataPoint.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.IdentifyRequest.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.IdentifyResponse.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.IdentifyVisitorTraceData.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.ImportMediaRequest.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.ImportMediaResponse.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.ImportPageThemeTemplateRequest.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.ImportPageThemeTemplateResponse.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.ImportQrcodeTemplateRequest.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.ImportQrcodeTemplateResponse.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.ImportWorkflowStepsResponse.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.ImportedWorkflowStep.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.InAppBrowserDetails.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.IntegrationDelivery.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.InviteMemberRequest.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.JourneyProgress.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.LanguageConditionOutcome.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.LanguageConditionPayload.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.LanguageConditionTraceData.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.LanguageConditionTraceOption.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.Link.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.LinkIntegration.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.LinkJob.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.LinkJobError.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.LinkSetting.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.LinkSettingsServiceUpdateBody.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.LinksBulkCreateResult.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.LinksServiceRenderQrcodeImagesBody.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.LinksServiceUpdateBody.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.ListAgentPresetsResponse.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.ListAgentsResponse.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.ListApiScopesResponse.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.ListContactConnectionsResponse.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.ListContactToolFieldsResponse.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.ListContactToolListsResponse.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.ListContactToolPipelinesResponse.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.ListCustomDomainsResponse.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.ListDashboardsResponse.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.ListDirectoriesResponse.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.ListEventTracesResponse.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.ListEventsCsvResponse.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.ListEventsJsonResponse.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.ListEventsResponse.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.ListFormConnectionsResponse.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.ListFormToolFormsResponse.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.ListLinkIntegrationsResponse.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.ListLinksResponse.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.ListMediaResponse.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.ListMyWorkspacesResponse.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.ListPageThemeTemplatesResponse.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.ListPageThemesResponse.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.ListPricingPlansResponse.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.ListQrcodeTemplatesResponse.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.ListResponse.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.ListRetargetingPixelsForLinkResponse.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.ListSlackChannelsResponse.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.ListTagsResponse.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.ListVisitorAttributeKeysResponse.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.ListVisitorConsentsResponse.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.ListVisitorCountriesResponse.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.ListVisitorsCsvResponse.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.ListVisitorsJsonResponse.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.ListVisitorsRequest.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.ListVisitorsResponse.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.ListWebhooksResponse.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.ListWorkflowStepsResponse.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.ListWorkspaceTokensResponse.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.LocationRequestPayload.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.LocationRequestTraceData.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.Media.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.MediaReference.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.MediaSelection.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.MediaServiceCreateReplaceUploadBody.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.MediaServiceReplaceImportBody.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.MediaTraceData.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.Member.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.MemberSession.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.MembersServiceSwitchWorkspaceBody.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.MembersServiceUpdateBody.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.MessagePagePayload.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.Money.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.MultiLinkButton.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.MultiLinkPayload.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.MultiLinkTraceButton.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.MultiLinkTraceData.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.MultiLinkTraceSelectedButton.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.MyWorkspace.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.OpenMediaPayload.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.PageTheme.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.PageThemeElementStyle.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.PageThemeElementStyleOverride.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.PageThemeShape.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.PageThemeSmallText.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.PageThemeStyling.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.PageThemeTemplate.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.PageThemeTemplateImages.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.PageThemeTemplatesServiceUpdateBody.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.PageThemeTemplatesServiceUpdateStylingBody.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.PageThemesServiceUpdateBody.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.PasswordPayload.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.PasswordTraceData.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.PlanLimit.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.PlanPrice.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.PlanTrial.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.PricingPlan.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.ProtobufAny.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.PublicListPageThemeTemplatesResponse.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.PublicListQrcodeTemplatesResponse.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.PublicPageThemeTemplate.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.PublicQrcodeTemplate.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.PublicWorkspace.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.PublishPageThemeTemplateResponse.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.PublishQrcodeTemplateResponse.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.QrcodeDesign.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.QrcodeDesignsServiceUpdateBody.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.QrcodeRenderItem.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.QrcodeTemplate.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.QrcodeTemplatesServiceUpdateBody.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.RedirectTraceData.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.RefreshAgentKnowledgeItemResponse.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.RenderQrcodeImagesResponse.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.RenderedQrcode.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.ReplaceMediaImportResponse.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.ReportIntegrationSearchMissRequest.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.ReportStepSearchMissRequest.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.ReportStepSearchRequest.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.RequestEmailVerificationRequest.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.RequestWorkspaceEnrollmentRequest.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.ResolvePageThemeTemplateImagesRequest.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.ResolvePageThemeTemplateImagesResponse.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.ResolveQrcodeImagesRequest.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.ResolveQrcodeImagesResponse.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.ResolveQrcodeTemplateImagesRequest.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.ResolveQrcodeTemplateImagesResponse.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.ResolveStepCollisionsResponse.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.RetargetingPixelScope.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.RetargetingPixels.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.ReviewPlatformProfile.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.ReviewReward.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.SharedLocation.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.ShortenTextRequest.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.ShortenTextResponse.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.ShortenTextSkippedUrl.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.ShortenedTextLink.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.SlackChannel.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.SlackIntegration.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.SocialLinkButton.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.SocialLinkTraceButton.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.SocialLinksPayload.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.SocialLinksTraceData.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.SocketAssistantErrorMessage.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.SocketAssistantProgressMessage.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.SocketAssistantResponseMessage.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.SocketAssistantSendRequest.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.SocketConnectedMessage.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.SocketContract.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.SocketEventMessage.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.SocketPingRequest.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.SocketPongMessage.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.SocketSubscribeDeniedMessage.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.SocketSubscribeRequest.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.SocketSubscribedMessage.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.SocketUnsubscribeRequest.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.SpecificDateConditionPayload.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.SpecificDateConditionTraceData.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.SpecificDateConditionTraceOption.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.SpecificDateOption.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.StartContactToolOAuthResponse.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.SubmitReviewRewardRequest.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.SubmitReviewRewardResponse.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.SwitchWorkspaceResponse.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.TestContactConnectionResponse.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.TestGoogleAnalyticsIntegrationResponse.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.TestSlackIntegrationResponse.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.ThankYouPagePayload.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.ThemeColor.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.TimeOfDayConditionPayload.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.TimeOfDayConditionTraceData.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.TimeOfDayConditionTraceRange.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.TimeOfDayRange.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.TimeSeriesPoint.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.TimeSeriesSeries.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.TopLinkDataPoint.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.TrafficSplitPayload.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.TrafficSplitTraceData.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.TrafficSplitVariant.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.TrafficSplitVariantResult.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.TypeDate.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.UpdateAgentKnowledgeItemResponse.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.UpdateAgentResponse.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.UpdateContactConnectionResponse.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.UpdateCustomDomainResponse.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.UpdateDashboardResponse.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.UpdateDataCollectionRequest.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.UpdateDataCollectionResponse.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.UpdateDeviceResponse.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.UpdateDirectoryResponse.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.UpdateFormConnectionResponse.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.UpdateGoogleAnalyticsIntegrationRequest.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.UpdateGoogleAnalyticsIntegrationResponse.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.UpdateLinkResponse.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.UpdateLinkSettingResponse.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.UpdateMeRequest.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.UpdatePageThemeResponse.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.UpdatePageThemeTemplateResponse.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.UpdatePageThemeTemplateStylingResponse.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.UpdateQrcodeDesignResponse.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.UpdateQrcodeTemplateResponse.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.UpdateRetargetingPixelsRequest.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.UpdateRetargetingPixelsResponse.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.UpdateSlackIntegrationRequest.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.UpdateSlackIntegrationResponse.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.UpdateWebhookResponse.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.UpdateWorkflowStepResponse.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.UpdateWorkspaceOriginInquiryRequest.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.UpdateWorkspaceOriginPurposeRequest.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.UpdateWorkspaceRequest.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.UpdateWorkspaceTokenResponse.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.VCardData.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.VCardPayload.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.VCardSocialLink.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.ValidateWorkflowResponse.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.ValidationInstructionsCustomDomainResponse.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.ValidationInstructionsCustomDomainResponseValidation.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.VerifyCustomDomainResponse.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.VisitTypeConditionOption.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.VisitTypeConditionPayload.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.VisitTypeConditionTraceData.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.VisitTypeConditionTraceOption.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.Visitor.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.VisitorAttribute.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.VisitorAttributeFilter.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.VisitorAttributeKey.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.VisitorConsent.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.VisitorCountry.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.VisitorDataConditionOption.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.VisitorDataConditionPayload.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.VisitorDataConditionTraceData.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.VisitorDataConditionTraceOption.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.VisitorEvent.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.VisitorInput.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.VisitorLink.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.VisitorTrendDataPoint.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.VisitorsServiceUpdateBody.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.Webhook.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.WebhooksServiceUpdateBody.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.WidgetDataSource.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.WidgetFieldMapping.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.WidgetPosition.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.WidgetSize.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.WidgetTab.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.WidgetVisualization.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.WorkflowIssue.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.WorkflowStep.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.WorkflowStepBranch.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.WorkflowStepCopyNotice.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.WorkflowStepMedia.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.WorkflowStepPayload.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.WorkflowStepsDocument.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.WorkflowStepsDocumentEdge.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.WorkflowStepsDocumentEntry.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.WorkflowStepsDocumentMedia.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.WorkflowStepsDocumentStep.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.WorkflowStepsDocumentStepMedia.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.WorkflowStepsServiceConnectBody.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.WorkflowStepsServiceCreateBody.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.WorkflowStepsServiceExportBody.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.WorkflowStepsServiceImportBody.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.WorkflowStepsServiceUpdateBody.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.Workspace.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.WorkspaceAllowance.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.WorkspaceInsight.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.WorkspaceMetric.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.WorkspaceToken.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.WorkspaceTokensServiceUpdateBody.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new com.linkbreakers.model.WorkspaceUsage.CustomTypeAdapterFactory());
        gson = gsonBuilder.create();
    }

    /**
     * Get Gson.
     *
     * @return Gson
     */
    public static Gson getGson() {
        return gson;
    }

    /**
     * Set Gson.
     *
     * @param gson Gson
     */
    public static void setGson(Gson gson) {
        JSON.gson = gson;
    }

    public static void setLenientOnJson(boolean lenientOnJson) {
        isLenientOnJson = lenientOnJson;
    }

    /**
     * Serialize the given Java object into JSON string.
     *
     * @param obj Object
     * @return String representation of the JSON
     */
    public static String serialize(Object obj) {
        return gson.toJson(obj);
    }

    /**
     * Deserialize the given JSON string to Java object.
     *
     * @param <T>        Type
     * @param body       The JSON string
     * @param returnType The type to deserialize into
     * @return The deserialized Java object
     */
    @SuppressWarnings("unchecked")
    public static <T> T deserialize(String body, Type returnType) {
        try {
            if (isLenientOnJson) {
                JsonReader jsonReader = new JsonReader(new StringReader(body));
                // see https://google-gson.googlecode.com/svn/trunk/gson/docs/javadocs/com/google/gson/stream/JsonReader.html#setLenient(boolean)
                jsonReader.setLenient(true);
                return gson.fromJson(jsonReader, returnType);
            } else {
                return gson.fromJson(body, returnType);
            }
        } catch (JsonParseException e) {
            // Fallback processing when failed to parse JSON form response body:
            // return the response body string directly for the String return type;
            if (returnType.equals(String.class)) {
                return (T) body;
            } else {
                throw (e);
            }
        }
    }

    /**
    * Deserialize the given JSON InputStream to a Java object.
    *
    * @param <T>         Type
    * @param inputStream The JSON InputStream
    * @param returnType  The type to deserialize into
    * @return The deserialized Java object
    */
    @SuppressWarnings("unchecked")
    public static <T> T deserialize(InputStream inputStream, Type returnType) throws IOException {
        try (InputStreamReader reader = new InputStreamReader(inputStream, StandardCharsets.UTF_8)) {
        if (isLenientOnJson) {
            // see https://google-gson.googlecode.com/svn/trunk/gson/docs/javadocs/com/google/gson/stream/JsonReader.html#setLenient(boolean)
            JsonReader jsonReader = new JsonReader(reader);
            jsonReader.setLenient(true);
            return gson.fromJson(jsonReader, returnType);
            } else {
                return gson.fromJson(reader, returnType);
            }
        }
    }

    /**
     * Gson TypeAdapter for Byte Array type
     */
    public static class ByteArrayAdapter extends TypeAdapter<byte[]> {

        @Override
        public void write(JsonWriter out, byte[] value) throws IOException {
            if (value == null) {
                out.nullValue();
            } else {
                out.value(ByteString.of(value).base64());
            }
        }

        @Override
        public byte[] read(JsonReader in) throws IOException {
            switch (in.peek()) {
                case NULL:
                    in.nextNull();
                    return null;
                default:
                    String bytesAsBase64 = in.nextString();
                    ByteString byteString = ByteString.decodeBase64(bytesAsBase64);
                    return byteString.toByteArray();
            }
        }
    }

    /**
     * Gson TypeAdapter for JSR310 OffsetDateTime type
     */
    public static class OffsetDateTimeTypeAdapter extends TypeAdapter<OffsetDateTime> {

        private DateTimeFormatter formatter;

        public OffsetDateTimeTypeAdapter() {
            this(DateTimeFormatter.ISO_OFFSET_DATE_TIME);
        }

        public OffsetDateTimeTypeAdapter(DateTimeFormatter formatter) {
            this.formatter = formatter;
        }

        public void setFormat(DateTimeFormatter dateFormat) {
            this.formatter = dateFormat;
        }

        @Override
        public void write(JsonWriter out, OffsetDateTime date) throws IOException {
            if (date == null) {
                out.nullValue();
            } else {
                out.value(formatter.format(date));
            }
        }

        @Override
        public OffsetDateTime read(JsonReader in) throws IOException {
            switch (in.peek()) {
                case NULL:
                    in.nextNull();
                    return null;
                default:
                    String date = in.nextString();
                    if (date.endsWith("+0000")) {
                        date = date.substring(0, date.length()-5) + "Z";
                    }
                    return OffsetDateTime.parse(date, formatter);
            }
        }
    }

    /**
     * Gson TypeAdapter for JSR310 LocalDate type
     */
    public static class LocalDateTypeAdapter extends TypeAdapter<LocalDate> {

        private DateTimeFormatter formatter;

        public LocalDateTypeAdapter() {
            this(DateTimeFormatter.ISO_LOCAL_DATE);
        }

        public LocalDateTypeAdapter(DateTimeFormatter formatter) {
            this.formatter = formatter;
        }

        public void setFormat(DateTimeFormatter dateFormat) {
            this.formatter = dateFormat;
        }

        @Override
        public void write(JsonWriter out, LocalDate date) throws IOException {
            if (date == null) {
                out.nullValue();
            } else {
                out.value(formatter.format(date));
            }
        }

        @Override
        public LocalDate read(JsonReader in) throws IOException {
            switch (in.peek()) {
                case NULL:
                    in.nextNull();
                    return null;
                default:
                    String date = in.nextString();
                    return LocalDate.parse(date, formatter);
            }
        }
    }

    public static void setOffsetDateTimeFormat(DateTimeFormatter dateFormat) {
        offsetDateTimeTypeAdapter.setFormat(dateFormat);
    }

    public static void setLocalDateFormat(DateTimeFormatter dateFormat) {
        localDateTypeAdapter.setFormat(dateFormat);
    }

    /**
     * Gson TypeAdapter for java.sql.Date type
     * If the dateFormat is null, a simple "yyyy-MM-dd" format will be used
     * (more efficient than SimpleDateFormat).
     */
    public static class SqlDateTypeAdapter extends TypeAdapter<java.sql.Date> {

        private DateFormat dateFormat;

        public SqlDateTypeAdapter() {}

        public SqlDateTypeAdapter(DateFormat dateFormat) {
            this.dateFormat = dateFormat;
        }

        public void setFormat(DateFormat dateFormat) {
            this.dateFormat = dateFormat;
        }

        @Override
        public void write(JsonWriter out, java.sql.Date date) throws IOException {
            if (date == null) {
                out.nullValue();
            } else {
                String value;
                if (dateFormat != null) {
                    value = dateFormat.format(date);
                } else {
                    value = date.toString();
                }
                out.value(value);
            }
        }

        @Override
        public java.sql.Date read(JsonReader in) throws IOException {
            switch (in.peek()) {
                case NULL:
                    in.nextNull();
                    return null;
                default:
                    String date = in.nextString();
                    try {
                        if (dateFormat != null) {
                            return new java.sql.Date(dateFormat.parse(date).getTime());
                        }
                        return new java.sql.Date(ISO8601Utils.parse(date, new ParsePosition(0)).getTime());
                    } catch (ParseException e) {
                        throw new JsonParseException(e);
                    }
            }
        }
    }

    /**
     * Gson TypeAdapter for java.util.Date type
     * If the dateFormat is null, ISO8601Utils will be used.
     */
    public static class DateTypeAdapter extends TypeAdapter<Date> {

        private DateFormat dateFormat;

        public DateTypeAdapter() {}

        public DateTypeAdapter(DateFormat dateFormat) {
            this.dateFormat = dateFormat;
        }

        public void setFormat(DateFormat dateFormat) {
            this.dateFormat = dateFormat;
        }

        @Override
        public void write(JsonWriter out, Date date) throws IOException {
            if (date == null) {
                out.nullValue();
            } else {
                String value;
                if (dateFormat != null) {
                    value = dateFormat.format(date);
                } else {
                    value = ISO8601Utils.format(date, true);
                }
                out.value(value);
            }
        }

        @Override
        public Date read(JsonReader in) throws IOException {
            try {
                switch (in.peek()) {
                    case NULL:
                        in.nextNull();
                        return null;
                    default:
                        String date = in.nextString();
                        try {
                            if (dateFormat != null) {
                                return dateFormat.parse(date);
                            }
                            return ISO8601Utils.parse(date, new ParsePosition(0));
                        } catch (ParseException e) {
                            throw new JsonParseException(e);
                        }
                }
            } catch (IllegalArgumentException e) {
                throw new JsonParseException(e);
            }
        }
    }

    public static void setDateFormat(DateFormat dateFormat) {
        dateTypeAdapter.setFormat(dateFormat);
    }

    public static void setSqlDateFormat(DateFormat dateFormat) {
        sqlDateTypeAdapter.setFormat(dateFormat);
    }
}
