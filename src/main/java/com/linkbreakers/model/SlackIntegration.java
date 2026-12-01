/*
 * Linkbreakers API
 * The Linkbreakers REST API: links, QR codes, workflows, visitors and analytics, as JSON over HTTPS. Send a workspace API token as `Authorization: Bearer <token>`.  ## Entry points  `GET https://api.linkbreakers.com/` and `GET https://api.linkbreakers.com/v1` answer without credentials with the API's name, version and links. This document is served at `https://api.linkbreakers.com/openapi.json`.  ## Rate limits  Every response describes where the caller stands in the IETF `RateLimit-Policy` and `RateLimit` header fields (draft-ietf-httpapi-ratelimit-headers), and in `RateLimit-Limit`, `RateLimit-Remaining`, `RateLimit-Reset` and `X-RateLimit-Limit`, `X-RateLimit-Remaining`, `X-RateLimit-Reset` (a Unix timestamp) for clients that read those. A request past the limit gets `429 Too Many Requests` with `Retry-After` in seconds.  - Workspace API token: 720 requests per 60 seconds, per token. - Dashboard session or OAuth token: 600 requests per 60 seconds, per token. - No credentials: 300 requests per 60 seconds, per client IP.  Each plan also includes a number of API calls per billing cycle. Past it, calls answer `429` with the code `MAX_PUBLIC_API_QUERIED_REACHED` until the cycle renews or the plan changes.  ## Pagination  Every list pages with opaque cursors (AIP-158). Pass `pageSize`, then send the `nextPageToken` of each response back as `pageToken` (or its alias `cursor`) to get the next page. An empty or absent `nextPageToken` means the list is complete. Each list operation describes this in `x-pagination`.  ## Batches and background jobs  `POST /v1/links/bulk` creates up to 250 links in one transactional request; `POST /v1/links/batch` takes the same links as a bare JSON array. `POST /v1/links/bulk/jobs` accepts the same batch and answers `202 Accepted` at once with a link job and a `Location` header; poll `GET /v1/links/jobs/{id}` until `status` is `LINK_JOB_STATUS_SUCCEEDED` (the created link ids are in `linksBulkCreate.linkIds`) or `LINK_JOB_STATUS_FAILED` (`error` says why, and nothing was created). Link jobs can be read for 24 hours after they finish.  ## Paused workspaces  A free workspace whose members have not verified any email address is paused 7 days after sign-up. Its calls then answer `403` with the code `WORKSPACE_UNVERIFIED` and change nothing; QR codes and links keep working for visitors. To lift the pause, ask the workspace owner to verify their email: `POST /v1/members/email-verification` sends the verification email again, and works while the workspace is paused. `unverifiedPauseAt` on the workspace says when the pause starts.  ## Versioning and deprecation  The version is in the path: every operation lives under `/v1`. Within a version, changes are additive only: new operations, new optional request fields, new response fields and new enum values. Clients should ignore fields and enum values they do not know. Anything that would break an existing client ships under a new path version instead.  An operation is retired in two steps. First it is deprecated: it keeps working, is flagged `deprecated: true` in this document, and every response carries a `Deprecation` header field (RFC 9745) with the time it was deprecated and a `Link` with `rel=\"deprecation\"` to the policy. Then, at least 180 days later, it may be removed; that date is announced in advance in a `Sunset` header field (RFC 8594) and as `x-sunset` on the operation. The full policy: https://linkbreakers.com/help/article/api-versioning-and-deprecation-policy  A renamed operation keeps answering its former path while clients still call it, until that path's sunset at the latest: a former path no client calls for 14 days is removed. Responses on a former path carry the same `Deprecation`, `Sunset` and `Link` header fields; this document lists only the current path, and the policy lists the former paths that still answer.  ## Idempotent retries  Every POST, PUT and PATCH accepts an optional `Idempotency-Key` header (draft-ietf-httpapi-idempotency-key-header). Send a new unique value, such as a UUID, with each logical request and reuse it only to retry that request. A retry with the same key and the same request returns the first response, marked `Idempotent-Replayed: true`, instead of running again. Keys are scoped to the token and kept for 24 hours. The same key with a different request is refused with `422`, and a retry while the first request is still running gets `409` with `Retry-After`. Server errors (5xx) and refusals such as 401, 403 and 429 are not stored, so retrying them runs the request again.  ## Identifying your client  Send a `Linkbreakers-Client` request header saying which client made the call: `<client>/<version> (<details>)`, for example `my-integration/1.2.0 (python 3.12; linux)`. The official SDKs, the CLI and the MCP bridge set it for you, as `sdk-python/2.3.1 (python 3.12.4; linux)` or `cli/1.4.0 (darwin arm64)`. It is optional and changes nothing about how a request is handled; it tells us which clients and versions are in use, so we know what can be retired and what to fix first. Keep the details short and free of personal data. Browsers may send it too: it is allowed by CORS.
 *
 * The version of the OpenAPI document: 1.205.4
 * 
 *
 * NOTE: This class is auto generated by OpenAPI Generator (https://openapi-generator.tech).
 * https://openapi-generator.tech
 * Do not edit the class manually.
 */


package com.linkbreakers.model;

import java.util.Objects;
import com.google.gson.TypeAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import com.linkbreakers.model.IntegrationDelivery;
import com.linkbreakers.model.SlackIntegrationStatus;
import java.io.IOException;
import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.google.gson.TypeAdapterFactory;
import com.google.gson.reflect.TypeToken;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;

import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import com.linkbreakers.JSON;

/**
 * A Slack workspace connected to Linkbreakers. It posts a notification in its configured channel when workflow steps complete.
 */
@javax.annotation.Generated(value = "org.openapitools.codegen.languages.JavaClientCodegen", comments = "Generator version: 7.21.0")
public class SlackIntegration {
  public static final String SERIALIZED_NAME_CREATED_AT = "createdAt";
  @SerializedName(SERIALIZED_NAME_CREATED_AT)
  @javax.annotation.Nullable
  private OffsetDateTime createdAt;

  public static final String SERIALIZED_NAME_CREATED_BY = "createdBy";
  @SerializedName(SERIALIZED_NAME_CREATED_BY)
  @javax.annotation.Nullable
  private String createdBy;

  public static final String SERIALIZED_NAME_DELIVERY = "delivery";
  @SerializedName(SERIALIZED_NAME_DELIVERY)
  @javax.annotation.Nullable
  private IntegrationDelivery delivery;

  public static final String SERIALIZED_NAME_FAILURE_COUNT = "failureCount";
  @SerializedName(SERIALIZED_NAME_FAILURE_COUNT)
  @javax.annotation.Nullable
  private Long failureCount;

  public static final String SERIALIZED_NAME_ID = "id";
  @SerializedName(SERIALIZED_NAME_ID)
  @javax.annotation.Nullable
  private String id;

  public static final String SERIALIZED_NAME_LAST_SENT_AT = "lastSentAt";
  @SerializedName(SERIALIZED_NAME_LAST_SENT_AT)
  @javax.annotation.Nullable
  private OffsetDateTime lastSentAt;

  public static final String SERIALIZED_NAME_LINK_ID = "linkId";
  @SerializedName(SERIALIZED_NAME_LINK_ID)
  @javax.annotation.Nullable
  private String linkId;

  public static final String SERIALIZED_NAME_SLACK_CHANNEL_ID = "slackChannelId";
  @SerializedName(SERIALIZED_NAME_SLACK_CHANNEL_ID)
  @javax.annotation.Nullable
  private String slackChannelId;

  public static final String SERIALIZED_NAME_SLACK_CHANNEL_NAME = "slackChannelName";
  @SerializedName(SERIALIZED_NAME_SLACK_CHANNEL_NAME)
  @javax.annotation.Nullable
  private String slackChannelName;

  public static final String SERIALIZED_NAME_SLACK_TEAM_ID = "slackTeamId";
  @SerializedName(SERIALIZED_NAME_SLACK_TEAM_ID)
  @javax.annotation.Nullable
  private String slackTeamId;

  public static final String SERIALIZED_NAME_SLACK_TEAM_NAME = "slackTeamName";
  @SerializedName(SERIALIZED_NAME_SLACK_TEAM_NAME)
  @javax.annotation.Nullable
  private String slackTeamName;

  public static final String SERIALIZED_NAME_STATUS = "status";
  @SerializedName(SERIALIZED_NAME_STATUS)
  @javax.annotation.Nullable
  private SlackIntegrationStatus status;

  public static final String SERIALIZED_NAME_SUCCESS_COUNT = "successCount";
  @SerializedName(SERIALIZED_NAME_SUCCESS_COUNT)
  @javax.annotation.Nullable
  private Long successCount;

  /**
   * - KIND_UNSPECIFIED: Workflow step kind not specified  - KIND_ENTRY: Entry steps are automatically triggered when a visitor reaches the workflow  - KIND_EXIT: Exit steps finalize the workflow (commonly a redirect)  - KIND_INTERACTION: Interaction steps require visitor input (forms, passwords, etc.)  - KIND_CONDITION: Condition steps evaluate logic and route to different next steps
   */
  @JsonAdapter(TriggersEnum.Adapter.class)
  public enum TriggersEnum {
    KIND_UNSPECIFIED("KIND_UNSPECIFIED"),
    
    KIND_ENTRY("KIND_ENTRY"),
    
    KIND_EXIT("KIND_EXIT"),
    
    KIND_INTERACTION("KIND_INTERACTION"),
    
    KIND_CONDITION("KIND_CONDITION"),
    
    UNKNOWN_DEFAULT_OPEN_API("unknown_default_open_api");

    private String value;

    TriggersEnum(String value) {
      this.value = value;
    }

    public String getValue() {
      return value;
    }

    @Override
    public String toString() {
      return String.valueOf(value);
    }

    public static TriggersEnum fromValue(String value) {
      for (TriggersEnum b : TriggersEnum.values()) {
        if (b.value.equals(value)) {
          return b;
        }
      }
      return UNKNOWN_DEFAULT_OPEN_API;
    }

    public static class Adapter extends TypeAdapter<TriggersEnum> {
      @Override
      public void write(final JsonWriter jsonWriter, final TriggersEnum enumeration) throws IOException {
        jsonWriter.value(enumeration.getValue());
      }

      @Override
      public TriggersEnum read(final JsonReader jsonReader) throws IOException {
        String value =  jsonReader.nextString();
        return TriggersEnum.fromValue(value);
      }
    }

    public static void validateJsonElement(JsonElement jsonElement) throws IOException {
      String value = jsonElement.getAsString();
      TriggersEnum.fromValue(value);
    }
  }

  public static final String SERIALIZED_NAME_TRIGGERS = "triggers";
  @SerializedName(SERIALIZED_NAME_TRIGGERS)
  @javax.annotation.Nullable
  private List<TriggersEnum> triggers = new ArrayList<>();

  public static final String SERIALIZED_NAME_UPDATED_AT = "updatedAt";
  @SerializedName(SERIALIZED_NAME_UPDATED_AT)
  @javax.annotation.Nullable
  private OffsetDateTime updatedAt;

  public static final String SERIALIZED_NAME_WORKSPACE_ID = "workspaceId";
  @SerializedName(SERIALIZED_NAME_WORKSPACE_ID)
  @javax.annotation.Nullable
  private String workspaceId;

  public SlackIntegration() {
  }

  public SlackIntegration(
     OffsetDateTime createdAt, 
     Long failureCount, 
     OffsetDateTime lastSentAt, 
     Long successCount, 
     OffsetDateTime updatedAt
  ) {
    this();
    this.createdAt = createdAt;
    this.failureCount = failureCount;
    this.lastSentAt = lastSentAt;
    this.successCount = successCount;
    this.updatedAt = updatedAt;
  }

  /**
   * Get createdAt
   * @return createdAt
   */
  @javax.annotation.Nullable
  public OffsetDateTime getCreatedAt() {
    return createdAt;
  }



  public SlackIntegration createdBy(@javax.annotation.Nullable String createdBy) {
    this.createdBy = createdBy;
    return this;
  }

  /**
   * Get createdBy
   * @return createdBy
   */
  @javax.annotation.Nullable
  public String getCreatedBy() {
    return createdBy;
  }

  public void setCreatedBy(@javax.annotation.Nullable String createdBy) {
    this.createdBy = createdBy;
  }


  public SlackIntegration delivery(@javax.annotation.Nullable IntegrationDelivery delivery) {
    this.delivery = delivery;
    return this;
  }

  /**
   * Where, when and what it sends.
   * @return delivery
   */
  @javax.annotation.Nullable
  public IntegrationDelivery getDelivery() {
    return delivery;
  }

  public void setDelivery(@javax.annotation.Nullable IntegrationDelivery delivery) {
    this.delivery = delivery;
  }


  /**
   * Get failureCount
   * @return failureCount
   */
  @javax.annotation.Nullable
  public Long getFailureCount() {
    return failureCount;
  }



  public SlackIntegration id(@javax.annotation.Nullable String id) {
    this.id = id;
    return this;
  }

  /**
   * Get id
   * @return id
   */
  @javax.annotation.Nullable
  public String getId() {
    return id;
  }

  public void setId(@javax.annotation.Nullable String id) {
    this.id = id;
  }


  /**
   * Get lastSentAt
   * @return lastSentAt
   */
  @javax.annotation.Nullable
  public OffsetDateTime getLastSentAt() {
    return lastSentAt;
  }



  public SlackIntegration linkId(@javax.annotation.Nullable String linkId) {
    this.linkId = linkId;
    return this;
  }

  /**
   * Filter notifications by a specific link ID. Only events from this link will trigger notifications. If empty, all links in the workspace will trigger notifications.
   * @return linkId
   */
  @javax.annotation.Nullable
  public String getLinkId() {
    return linkId;
  }

  public void setLinkId(@javax.annotation.Nullable String linkId) {
    this.linkId = linkId;
  }


  public SlackIntegration slackChannelId(@javax.annotation.Nullable String slackChannelId) {
    this.slackChannelId = slackChannelId;
    return this;
  }

  /**
   * Get slackChannelId
   * @return slackChannelId
   */
  @javax.annotation.Nullable
  public String getSlackChannelId() {
    return slackChannelId;
  }

  public void setSlackChannelId(@javax.annotation.Nullable String slackChannelId) {
    this.slackChannelId = slackChannelId;
  }


  public SlackIntegration slackChannelName(@javax.annotation.Nullable String slackChannelName) {
    this.slackChannelName = slackChannelName;
    return this;
  }

  /**
   * Get slackChannelName
   * @return slackChannelName
   */
  @javax.annotation.Nullable
  public String getSlackChannelName() {
    return slackChannelName;
  }

  public void setSlackChannelName(@javax.annotation.Nullable String slackChannelName) {
    this.slackChannelName = slackChannelName;
  }


  public SlackIntegration slackTeamId(@javax.annotation.Nullable String slackTeamId) {
    this.slackTeamId = slackTeamId;
    return this;
  }

  /**
   * Get slackTeamId
   * @return slackTeamId
   */
  @javax.annotation.Nullable
  public String getSlackTeamId() {
    return slackTeamId;
  }

  public void setSlackTeamId(@javax.annotation.Nullable String slackTeamId) {
    this.slackTeamId = slackTeamId;
  }


  public SlackIntegration slackTeamName(@javax.annotation.Nullable String slackTeamName) {
    this.slackTeamName = slackTeamName;
    return this;
  }

  /**
   * Get slackTeamName
   * @return slackTeamName
   */
  @javax.annotation.Nullable
  public String getSlackTeamName() {
    return slackTeamName;
  }

  public void setSlackTeamName(@javax.annotation.Nullable String slackTeamName) {
    this.slackTeamName = slackTeamName;
  }


  public SlackIntegration status(@javax.annotation.Nullable SlackIntegrationStatus status) {
    this.status = status;
    return this;
  }

  /**
   * Get status
   * @return status
   */
  @javax.annotation.Nullable
  public SlackIntegrationStatus getStatus() {
    return status;
  }

  public void setStatus(@javax.annotation.Nullable SlackIntegrationStatus status) {
    this.status = status;
  }


  /**
   * Get successCount
   * @return successCount
   */
  @javax.annotation.Nullable
  public Long getSuccessCount() {
    return successCount;
  }



  public SlackIntegration triggers(@javax.annotation.Nullable List<TriggersEnum> triggers) {
    this.triggers = triggers;
    return this;
  }

  public SlackIntegration addTriggersItem(TriggersEnum triggersItem) {
    if (this.triggers == null) {
      this.triggers = new ArrayList<>();
    }
    this.triggers.add(triggersItem);
    return this;
  }

  /**
   * Filter notifications by workflow step kinds. Only workflow steps matching these kinds will trigger notifications. If empty, all workflow step kinds will trigger notifications.
   * @return triggers
   */
  @javax.annotation.Nullable
  public List<TriggersEnum> getTriggers() {
    return triggers;
  }

  public void setTriggers(@javax.annotation.Nullable List<TriggersEnum> triggers) {
    this.triggers = triggers;
  }


  /**
   * Get updatedAt
   * @return updatedAt
   */
  @javax.annotation.Nullable
  public OffsetDateTime getUpdatedAt() {
    return updatedAt;
  }



  public SlackIntegration workspaceId(@javax.annotation.Nullable String workspaceId) {
    this.workspaceId = workspaceId;
    return this;
  }

  /**
   * Get workspaceId
   * @return workspaceId
   */
  @javax.annotation.Nullable
  public String getWorkspaceId() {
    return workspaceId;
  }

  public void setWorkspaceId(@javax.annotation.Nullable String workspaceId) {
    this.workspaceId = workspaceId;
  }

  /**
   * A container for additional, undeclared properties.
   * This is a holder for any undeclared properties as specified with
   * the 'additionalProperties' keyword in the OAS document.
   */
  private Map<String, Object> additionalProperties;

  /**
   * Set the additional (undeclared) property with the specified name and value.
   * If the property does not already exist, create it otherwise replace it.
   *
   * @param key name of the property
   * @param value value of the property
   * @return the SlackIntegration instance itself
   */
  public SlackIntegration putAdditionalProperty(String key, Object value) {
    if (this.additionalProperties == null) {
        this.additionalProperties = new HashMap<String, Object>();
    }
    this.additionalProperties.put(key, value);
    return this;
  }

  /**
   * Return the additional (undeclared) property.
   *
   * @return a map of objects
   */
  public Map<String, Object> getAdditionalProperties() {
    return additionalProperties;
  }

  /**
   * Return the additional (undeclared) property with the specified name.
   *
   * @param key name of the property
   * @return an object
   */
  public Object getAdditionalProperty(String key) {
    if (this.additionalProperties == null) {
        return null;
    }
    return this.additionalProperties.get(key);
  }


  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    SlackIntegration slackIntegration = (SlackIntegration) o;
    return Objects.equals(this.createdAt, slackIntegration.createdAt) &&
        Objects.equals(this.createdBy, slackIntegration.createdBy) &&
        Objects.equals(this.delivery, slackIntegration.delivery) &&
        Objects.equals(this.failureCount, slackIntegration.failureCount) &&
        Objects.equals(this.id, slackIntegration.id) &&
        Objects.equals(this.lastSentAt, slackIntegration.lastSentAt) &&
        Objects.equals(this.linkId, slackIntegration.linkId) &&
        Objects.equals(this.slackChannelId, slackIntegration.slackChannelId) &&
        Objects.equals(this.slackChannelName, slackIntegration.slackChannelName) &&
        Objects.equals(this.slackTeamId, slackIntegration.slackTeamId) &&
        Objects.equals(this.slackTeamName, slackIntegration.slackTeamName) &&
        Objects.equals(this.status, slackIntegration.status) &&
        Objects.equals(this.successCount, slackIntegration.successCount) &&
        Objects.equals(this.triggers, slackIntegration.triggers) &&
        Objects.equals(this.updatedAt, slackIntegration.updatedAt) &&
        Objects.equals(this.workspaceId, slackIntegration.workspaceId)&&
        Objects.equals(this.additionalProperties, slackIntegration.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(createdAt, createdBy, delivery, failureCount, id, lastSentAt, linkId, slackChannelId, slackChannelName, slackTeamId, slackTeamName, status, successCount, triggers, updatedAt, workspaceId, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class SlackIntegration {\n");
    sb.append("    createdAt: ").append(toIndentedString(createdAt)).append("\n");
    sb.append("    createdBy: ").append(toIndentedString(createdBy)).append("\n");
    sb.append("    delivery: ").append(toIndentedString(delivery)).append("\n");
    sb.append("    failureCount: ").append(toIndentedString(failureCount)).append("\n");
    sb.append("    id: ").append(toIndentedString(id)).append("\n");
    sb.append("    lastSentAt: ").append(toIndentedString(lastSentAt)).append("\n");
    sb.append("    linkId: ").append(toIndentedString(linkId)).append("\n");
    sb.append("    slackChannelId: ").append(toIndentedString(slackChannelId)).append("\n");
    sb.append("    slackChannelName: ").append(toIndentedString(slackChannelName)).append("\n");
    sb.append("    slackTeamId: ").append(toIndentedString(slackTeamId)).append("\n");
    sb.append("    slackTeamName: ").append(toIndentedString(slackTeamName)).append("\n");
    sb.append("    status: ").append(toIndentedString(status)).append("\n");
    sb.append("    successCount: ").append(toIndentedString(successCount)).append("\n");
    sb.append("    triggers: ").append(toIndentedString(triggers)).append("\n");
    sb.append("    updatedAt: ").append(toIndentedString(updatedAt)).append("\n");
    sb.append("    workspaceId: ").append(toIndentedString(workspaceId)).append("\n");
    sb.append("    additionalProperties: ").append(toIndentedString(additionalProperties)).append("\n");
    sb.append("}");
    return sb.toString();
  }

  /**
   * Convert the given object to string with each line indented by 4 spaces
   * (except the first line).
   */
  private String toIndentedString(Object o) {
    return o == null ? "null" : o.toString().replace("\n", "\n    ");
  }


  public static HashSet<String> openapiFields;
  public static HashSet<String> openapiRequiredFields;

  static {
    // a set of all properties/fields (JSON key names)
    openapiFields = new HashSet<String>(Arrays.asList("createdAt", "createdBy", "delivery", "failureCount", "id", "lastSentAt", "linkId", "slackChannelId", "slackChannelName", "slackTeamId", "slackTeamName", "status", "successCount", "triggers", "updatedAt", "workspaceId"));

    // a set of required properties/fields (JSON key names)
    openapiRequiredFields = new HashSet<String>(0);
  }

  /**
   * Validates the JSON Element and throws an exception if issues found
   *
   * @param jsonElement JSON Element
   * @throws IOException if the JSON Element is invalid with respect to SlackIntegration
   */
  public static void validateJsonElement(JsonElement jsonElement) throws IOException {
      if (jsonElement == null) {
        if (!SlackIntegration.openapiRequiredFields.isEmpty()) { // has required fields but JSON element is null
          throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "The required field(s) %s in SlackIntegration is not found in the empty JSON string", SlackIntegration.openapiRequiredFields.toString()));
        }
      }
        JsonObject jsonObj = jsonElement.getAsJsonObject();
      if ((jsonObj.get("createdBy") != null && !jsonObj.get("createdBy").isJsonNull()) && !jsonObj.get("createdBy").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `createdBy` to be a primitive type in the JSON string but got `%s`", jsonObj.get("createdBy").toString()));
      }
      // validate the optional field `delivery`
      if (jsonObj.get("delivery") != null && !jsonObj.get("delivery").isJsonNull()) {
        IntegrationDelivery.validateJsonElement(jsonObj.get("delivery"));
      }
      if ((jsonObj.get("id") != null && !jsonObj.get("id").isJsonNull()) && !jsonObj.get("id").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `id` to be a primitive type in the JSON string but got `%s`", jsonObj.get("id").toString()));
      }
      if ((jsonObj.get("linkId") != null && !jsonObj.get("linkId").isJsonNull()) && !jsonObj.get("linkId").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `linkId` to be a primitive type in the JSON string but got `%s`", jsonObj.get("linkId").toString()));
      }
      if ((jsonObj.get("slackChannelId") != null && !jsonObj.get("slackChannelId").isJsonNull()) && !jsonObj.get("slackChannelId").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `slackChannelId` to be a primitive type in the JSON string but got `%s`", jsonObj.get("slackChannelId").toString()));
      }
      if ((jsonObj.get("slackChannelName") != null && !jsonObj.get("slackChannelName").isJsonNull()) && !jsonObj.get("slackChannelName").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `slackChannelName` to be a primitive type in the JSON string but got `%s`", jsonObj.get("slackChannelName").toString()));
      }
      if ((jsonObj.get("slackTeamId") != null && !jsonObj.get("slackTeamId").isJsonNull()) && !jsonObj.get("slackTeamId").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `slackTeamId` to be a primitive type in the JSON string but got `%s`", jsonObj.get("slackTeamId").toString()));
      }
      if ((jsonObj.get("slackTeamName") != null && !jsonObj.get("slackTeamName").isJsonNull()) && !jsonObj.get("slackTeamName").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `slackTeamName` to be a primitive type in the JSON string but got `%s`", jsonObj.get("slackTeamName").toString()));
      }
      // validate the optional field `status`
      if (jsonObj.get("status") != null && !jsonObj.get("status").isJsonNull()) {
        SlackIntegrationStatus.validateJsonElement(jsonObj.get("status"));
      }
      // ensure the optional json data is an array if present
      if (jsonObj.get("triggers") != null && !jsonObj.get("triggers").isJsonNull() && !jsonObj.get("triggers").isJsonArray()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `triggers` to be an array in the JSON string but got `%s`", jsonObj.get("triggers").toString()));
      }
      if ((jsonObj.get("workspaceId") != null && !jsonObj.get("workspaceId").isJsonNull()) && !jsonObj.get("workspaceId").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `workspaceId` to be a primitive type in the JSON string but got `%s`", jsonObj.get("workspaceId").toString()));
      }
  }

  public static class CustomTypeAdapterFactory implements TypeAdapterFactory {
    @SuppressWarnings("unchecked")
    @Override
    public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> type) {
       if (!SlackIntegration.class.isAssignableFrom(type.getRawType())) {
         return null; // this class only serializes 'SlackIntegration' and its subtypes
       }
       final TypeAdapter<JsonElement> elementAdapter = gson.getAdapter(JsonElement.class);
       final TypeAdapter<SlackIntegration> thisAdapter
                        = gson.getDelegateAdapter(this, TypeToken.get(SlackIntegration.class));

       return (TypeAdapter<T>) new TypeAdapter<SlackIntegration>() {
           @Override
           public void write(JsonWriter out, SlackIntegration value) throws IOException {
             JsonObject obj = thisAdapter.toJsonTree(value).getAsJsonObject();
             obj.remove("additionalProperties");
             // serialize additional properties
             if (value.getAdditionalProperties() != null) {
               for (Map.Entry<String, Object> entry : value.getAdditionalProperties().entrySet()) {
                 if (entry.getValue() instanceof String)
                   obj.addProperty(entry.getKey(), (String) entry.getValue());
                 else if (entry.getValue() instanceof Number)
                   obj.addProperty(entry.getKey(), (Number) entry.getValue());
                 else if (entry.getValue() instanceof Boolean)
                   obj.addProperty(entry.getKey(), (Boolean) entry.getValue());
                 else if (entry.getValue() instanceof Character)
                   obj.addProperty(entry.getKey(), (Character) entry.getValue());
                 else {
                   JsonElement jsonElement = gson.toJsonTree(entry.getValue());
                   if (jsonElement.isJsonArray()) {
                     obj.add(entry.getKey(), jsonElement.getAsJsonArray());
                   } else {
                     obj.add(entry.getKey(), jsonElement.getAsJsonObject());
                   }
                 }
               }
             }
             elementAdapter.write(out, obj);
           }

           @Override
           public SlackIntegration read(JsonReader in) throws IOException {
             JsonElement jsonElement = elementAdapter.read(in);
             validateJsonElement(jsonElement);
             JsonObject jsonObj = jsonElement.getAsJsonObject();
             // store additional fields in the deserialized instance
             SlackIntegration instance = thisAdapter.fromJsonTree(jsonObj);
             for (Map.Entry<String, JsonElement> entry : jsonObj.entrySet()) {
               if (!openapiFields.contains(entry.getKey())) {
                 if (entry.getValue().isJsonPrimitive()) { // primitive type
                   if (entry.getValue().getAsJsonPrimitive().isString())
                     instance.putAdditionalProperty(entry.getKey(), entry.getValue().getAsString());
                   else if (entry.getValue().getAsJsonPrimitive().isNumber())
                     instance.putAdditionalProperty(entry.getKey(), entry.getValue().getAsNumber());
                   else if (entry.getValue().getAsJsonPrimitive().isBoolean())
                     instance.putAdditionalProperty(entry.getKey(), entry.getValue().getAsBoolean());
                   else
                     throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "The field `%s` has unknown primitive type. Value: %s", entry.getKey(), entry.getValue().toString()));
                 } else if (entry.getValue().isJsonArray()) {
                     instance.putAdditionalProperty(entry.getKey(), gson.fromJson(entry.getValue(), List.class));
                 } else { // JSON object
                     instance.putAdditionalProperty(entry.getKey(), gson.fromJson(entry.getValue(), HashMap.class));
                 }
               }
             }
             return instance;
           }

       }.nullSafe();
    }
  }

  /**
   * Create an instance of SlackIntegration given an JSON string
   *
   * @param jsonString JSON string
   * @return An instance of SlackIntegration
   * @throws IOException if the JSON string is invalid with respect to SlackIntegration
   */
  public static SlackIntegration fromJson(String jsonString) throws IOException {
    return JSON.getGson().fromJson(jsonString, SlackIntegration.class);
  }

  /**
   * Convert an instance of SlackIntegration to an JSON string
   *
   * @return JSON string
   */
  public String toJson() {
    return JSON.getGson().toJson(this);
  }
}

