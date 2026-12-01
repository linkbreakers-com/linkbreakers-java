/*
 * Linkbreakers API
 * The Linkbreakers REST API: links, QR codes, workflows, visitors and analytics, as JSON over HTTPS. Send a workspace API token as `Authorization: Bearer <token>`.  ## Entry points  `GET https://api.linkbreakers.com/` and `GET https://api.linkbreakers.com/v1` answer without credentials with the API's name, version and links. This document is served at `https://api.linkbreakers.com/openapi.json`.  ## Rate limits  Every response describes where the caller stands in the IETF `RateLimit-Policy` and `RateLimit` header fields (draft-ietf-httpapi-ratelimit-headers), and in `RateLimit-Limit`, `RateLimit-Remaining`, `RateLimit-Reset` and `X-RateLimit-Limit`, `X-RateLimit-Remaining`, `X-RateLimit-Reset` (a Unix timestamp) for clients that read those. A request past the limit gets `429 Too Many Requests` with `Retry-After` in seconds.  - Workspace API token: 720 requests per 60 seconds, per token. - Dashboard session or OAuth token: 600 requests per 60 seconds, per token. - No credentials: 300 requests per 60 seconds, per client IP.  Each plan also includes a number of API calls per billing cycle. Past it, calls answer `429` with the code `MAX_PUBLIC_API_QUERIED_REACHED` until the cycle renews or the plan changes.  ## Pagination  Every list pages with opaque cursors (AIP-158). Pass `pageSize`, then send the `nextPageToken` of each response back as `pageToken` (or its alias `cursor`) to get the next page. An empty or absent `nextPageToken` means the list is complete. Each list operation describes this in `x-pagination`.  ## Batches and background jobs  `POST /v1/links/bulk` creates up to 250 links in one transactional request; `POST /v1/links/batch` takes the same links as a bare JSON array. `POST /v1/links/bulk/jobs` accepts the same batch and answers `202 Accepted` at once with a link job and a `Location` header; poll `GET /v1/links/jobs/{id}` until `status` is `LINK_JOB_STATUS_SUCCEEDED` (the created link ids are in `linksBulkCreate.linkIds`) or `LINK_JOB_STATUS_FAILED` (`error` says why, and nothing was created). Link jobs can be read for 24 hours after they finish.  ## Paused workspaces  A free workspace whose members have not verified any email address is paused 7 days after sign-up. Its calls then answer `403` with the code `WORKSPACE_UNVERIFIED` and change nothing; QR codes and links keep working for visitors. To lift the pause, ask the workspace owner to verify their email: `POST /v1/members/email-verification` sends the verification email again, and works while the workspace is paused. `unverifiedPauseAt` on the workspace says when the pause starts.  ## Versioning and deprecation  The version is in the path: every operation lives under `/v1`. Within a version, changes are additive only: new operations, new optional request fields, new response fields and new enum values. Clients should ignore fields and enum values they do not know. Anything that would break an existing client ships under a new path version instead.  An operation is retired in two steps. First it is deprecated: it keeps working, is flagged `deprecated: true` in this document, and every response carries a `Deprecation` header field (RFC 9745) with the time it was deprecated and a `Link` with `rel=\"deprecation\"` to the policy. Then, at least 180 days later, it may be removed; that date is announced in advance in a `Sunset` header field (RFC 8594) and as `x-sunset` on the operation. The full policy: https://linkbreakers.com/help/article/api-versioning-and-deprecation-policy  A renamed operation keeps answering its former path while clients still call it, until that path's sunset at the latest: a former path no client calls for 14 days is removed. Responses on a former path carry the same `Deprecation`, `Sunset` and `Link` header fields; this document lists only the current path, and the policy lists the former paths that still answer.  ## Idempotent retries  Every POST, PUT and PATCH accepts an optional `Idempotency-Key` header (draft-ietf-httpapi-idempotency-key-header). Send a new unique value, such as a UUID, with each logical request and reuse it only to retry that request. A retry with the same key and the same request returns the first response, marked `Idempotent-Replayed: true`, instead of running again. Keys are scoped to the token and kept for 24 hours. The same key with a different request is refused with `422`, and a retry while the first request is still running gets `409` with `Retry-After`. Server errors (5xx) and refusals such as 401, 403 and 429 are not stored, so retrying them runs the request again.  ## Identifying your client  Send a `Linkbreakers-Client` request header saying which client made the call: `<client>/<version> (<details>)`, for example `my-integration/1.2.0 (python 3.12; linux)`. The official SDKs, the CLI and the MCP bridge set it for you, as `sdk-python/2.3.1 (python 3.12.4; linux)` or `cli/1.4.0 (darwin arm64)`. It is optional and changes nothing about how a request is handled; it tells us which clients and versions are in use, so we know what can be retired and what to fix first. Keep the details short and free of personal data. Browsers may send it too: it is allowed by CORS.
 *
 * The version of the OpenAPI document: 1.205.2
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
import com.linkbreakers.model.WorkspaceTokenKeyType;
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
 * A long-lived credential that lets back-end integrations call the workspace&#39;s API without a person signing in. Keeps audit metadata for security reviews.
 */
@javax.annotation.Generated(value = "org.openapitools.codegen.languages.JavaClientCodegen", comments = "Generator version: 7.21.0")
public class WorkspaceToken {
  public static final String SERIALIZED_NAME_CREATED_AT = "createdAt";
  @SerializedName(SERIALIZED_NAME_CREATED_AT)
  @javax.annotation.Nullable
  private OffsetDateTime createdAt;

  public static final String SERIALIZED_NAME_CREATED_BY = "createdBy";
  @SerializedName(SERIALIZED_NAME_CREATED_BY)
  @javax.annotation.Nullable
  private String createdBy;

  public static final String SERIALIZED_NAME_FULL_ACCESS = "fullAccess";
  @SerializedName(SERIALIZED_NAME_FULL_ACCESS)
  @javax.annotation.Nullable
  private Boolean fullAccess;

  public static final String SERIALIZED_NAME_ID = "id";
  @SerializedName(SERIALIZED_NAME_ID)
  @javax.annotation.Nullable
  private String id;

  public static final String SERIALIZED_NAME_KEY_TYPE = "keyType";
  @SerializedName(SERIALIZED_NAME_KEY_TYPE)
  @javax.annotation.Nullable
  private WorkspaceTokenKeyType keyType;

  public static final String SERIALIZED_NAME_LAST_USED_AT = "lastUsedAt";
  @SerializedName(SERIALIZED_NAME_LAST_USED_AT)
  @javax.annotation.Nullable
  private OffsetDateTime lastUsedAt;

  public static final String SERIALIZED_NAME_NAME = "name";
  @SerializedName(SERIALIZED_NAME_NAME)
  @javax.annotation.Nullable
  private String name;

  /**
   * One permission an API token or OAuth grant can hold.  A write scope also grants the read scope of the same resource.   - API_SCOPE_UNSPECIFIED: Not a scope. Rejected wherever a scope is expected.  - API_SCOPE_LINKS_READ: Read links, their QR code images, tags, folders and link settings.  - API_SCOPE_LINKS_WRITE: Create, update and delete links, tags, folders and link settings.  - API_SCOPE_WORKFLOWS_READ: Read the workflow steps behind a link and validate them.  - API_SCOPE_WORKFLOWS_WRITE: Create, connect, update, lay out and delete workflow steps.  - API_SCOPE_QRCODES_READ: Read QR code designs and QR code templates.  - API_SCOPE_QRCODES_WRITE: Change QR code designs and create, publish and delete QR code templates.  - API_SCOPE_PAGE_THEMES_READ: Read page themes and page theme templates.  - API_SCOPE_PAGE_THEMES_WRITE: Change page themes and create, publish and delete page theme templates.  - API_SCOPE_MEDIA_READ: Read uploaded media.  - API_SCOPE_MEDIA_WRITE: Upload and delete media.  - API_SCOPE_DOMAINS_READ: Read custom domains and their DNS instructions.  - API_SCOPE_DOMAINS_WRITE: Add, verify, update and delete custom domains.  - API_SCOPE_VISITORS_READ: Read and search visitors and their attributes.  - API_SCOPE_VISITORS_WRITE: Identify, update and delete visitors and their attributes.  - API_SCOPE_ANALYTICS_READ: Read events, metrics, time series, analytics data and dashboards.  - API_SCOPE_ANALYTICS_WRITE: Create, update and delete analytics dashboards and generate widget summaries.  - API_SCOPE_WEBHOOKS_READ: Read webhooks.  - API_SCOPE_WEBHOOKS_WRITE: Create, update and delete webhooks.  - API_SCOPE_INTEGRATIONS_READ: Read the Slack and Google Forms integrations.  - API_SCOPE_INTEGRATIONS_WRITE: Connect, configure, test, sync and disconnect the Slack and Google Forms integrations.  - API_SCOPE_WORKSPACE_READ: Read the workspace and its settings.  - API_SCOPE_WORKSPACE_WRITE: Update the workspace, request enrollment and delete the workspace.  - API_SCOPE_MEMBERS_READ: Read workspace members.  - API_SCOPE_MEMBERS_WRITE: Update, revoke, sign out and remove members. Inviting a member or changing a sign-in email or password needs full access.  - API_SCOPE_TOKENS_READ: Read API tokens and their scopes, never their secrets.  - API_SCOPE_TOKENS_WRITE: Create, update and delete API tokens, limited to the scopes the calling token holds.  - API_SCOPE_BILLING_WRITE: Open checkout, credit top-up and billing portal sessions.  - API_SCOPE_ASSISTANT_READ: Read the Assistant conversation.  - API_SCOPE_ASSISTANT_WRITE: Send files to the Assistant, clear the conversation and contact support.  - API_SCOPE_AGENTS_READ: Read agents and their knowledge items.  - API_SCOPE_AGENTS_WRITE: Create, update and delete agents and their knowledge items.
   */
  @JsonAdapter(ScopesEnum.Adapter.class)
  public enum ScopesEnum {
    API_SCOPE_UNSPECIFIED("API_SCOPE_UNSPECIFIED"),
    
    API_SCOPE_LINKS_READ("API_SCOPE_LINKS_READ"),
    
    API_SCOPE_LINKS_WRITE("API_SCOPE_LINKS_WRITE"),
    
    API_SCOPE_WORKFLOWS_READ("API_SCOPE_WORKFLOWS_READ"),
    
    API_SCOPE_WORKFLOWS_WRITE("API_SCOPE_WORKFLOWS_WRITE"),
    
    API_SCOPE_QRCODES_READ("API_SCOPE_QRCODES_READ"),
    
    API_SCOPE_QRCODES_WRITE("API_SCOPE_QRCODES_WRITE"),
    
    API_SCOPE_PAGE_THEMES_READ("API_SCOPE_PAGE_THEMES_READ"),
    
    API_SCOPE_PAGE_THEMES_WRITE("API_SCOPE_PAGE_THEMES_WRITE"),
    
    API_SCOPE_MEDIA_READ("API_SCOPE_MEDIA_READ"),
    
    API_SCOPE_MEDIA_WRITE("API_SCOPE_MEDIA_WRITE"),
    
    API_SCOPE_DOMAINS_READ("API_SCOPE_DOMAINS_READ"),
    
    API_SCOPE_DOMAINS_WRITE("API_SCOPE_DOMAINS_WRITE"),
    
    API_SCOPE_VISITORS_READ("API_SCOPE_VISITORS_READ"),
    
    API_SCOPE_VISITORS_WRITE("API_SCOPE_VISITORS_WRITE"),
    
    API_SCOPE_ANALYTICS_READ("API_SCOPE_ANALYTICS_READ"),
    
    API_SCOPE_ANALYTICS_WRITE("API_SCOPE_ANALYTICS_WRITE"),
    
    API_SCOPE_WEBHOOKS_READ("API_SCOPE_WEBHOOKS_READ"),
    
    API_SCOPE_WEBHOOKS_WRITE("API_SCOPE_WEBHOOKS_WRITE"),
    
    API_SCOPE_INTEGRATIONS_READ("API_SCOPE_INTEGRATIONS_READ"),
    
    API_SCOPE_INTEGRATIONS_WRITE("API_SCOPE_INTEGRATIONS_WRITE"),
    
    API_SCOPE_WORKSPACE_READ("API_SCOPE_WORKSPACE_READ"),
    
    API_SCOPE_WORKSPACE_WRITE("API_SCOPE_WORKSPACE_WRITE"),
    
    API_SCOPE_MEMBERS_READ("API_SCOPE_MEMBERS_READ"),
    
    API_SCOPE_MEMBERS_WRITE("API_SCOPE_MEMBERS_WRITE"),
    
    API_SCOPE_TOKENS_READ("API_SCOPE_TOKENS_READ"),
    
    API_SCOPE_TOKENS_WRITE("API_SCOPE_TOKENS_WRITE"),
    
    API_SCOPE_BILLING_WRITE("API_SCOPE_BILLING_WRITE"),
    
    API_SCOPE_ASSISTANT_READ("API_SCOPE_ASSISTANT_READ"),
    
    API_SCOPE_ASSISTANT_WRITE("API_SCOPE_ASSISTANT_WRITE"),
    
    API_SCOPE_AGENTS_READ("API_SCOPE_AGENTS_READ"),
    
    API_SCOPE_AGENTS_WRITE("API_SCOPE_AGENTS_WRITE"),
    
    UNKNOWN_DEFAULT_OPEN_API("unknown_default_open_api");

    private String value;

    ScopesEnum(String value) {
      this.value = value;
    }

    public String getValue() {
      return value;
    }

    @Override
    public String toString() {
      return String.valueOf(value);
    }

    public static ScopesEnum fromValue(String value) {
      for (ScopesEnum b : ScopesEnum.values()) {
        if (b.value.equals(value)) {
          return b;
        }
      }
      return UNKNOWN_DEFAULT_OPEN_API;
    }

    public static class Adapter extends TypeAdapter<ScopesEnum> {
      @Override
      public void write(final JsonWriter jsonWriter, final ScopesEnum enumeration) throws IOException {
        jsonWriter.value(enumeration.getValue());
      }

      @Override
      public ScopesEnum read(final JsonReader jsonReader) throws IOException {
        String value =  jsonReader.nextString();
        return ScopesEnum.fromValue(value);
      }
    }

    public static void validateJsonElement(JsonElement jsonElement) throws IOException {
      String value = jsonElement.getAsString();
      ScopesEnum.fromValue(value);
    }
  }

  public static final String SERIALIZED_NAME_SCOPES = "scopes";
  @SerializedName(SERIALIZED_NAME_SCOPES)
  @javax.annotation.Nullable
  private List<ScopesEnum> scopes = new ArrayList<>();

  public static final String SERIALIZED_NAME_SUPPORT = "support";
  @SerializedName(SERIALIZED_NAME_SUPPORT)
  @javax.annotation.Nullable
  private Boolean support;

  public static final String SERIALIZED_NAME_UPDATED_AT = "updatedAt";
  @SerializedName(SERIALIZED_NAME_UPDATED_AT)
  @javax.annotation.Nullable
  private OffsetDateTime updatedAt;

  public static final String SERIALIZED_NAME_WORKSPACE_ID = "workspaceId";
  @SerializedName(SERIALIZED_NAME_WORKSPACE_ID)
  @javax.annotation.Nullable
  private String workspaceId;

  public WorkspaceToken() {
  }

  public WorkspaceToken(
     OffsetDateTime createdAt, 
     Boolean fullAccess, 
     WorkspaceTokenKeyType keyType, 
     OffsetDateTime lastUsedAt, 
     List<ScopesEnum> scopes, 
     Boolean support, 
     OffsetDateTime updatedAt
  ) {
    this();
    this.createdAt = createdAt;
    this.fullAccess = fullAccess;
    this.keyType = keyType;
    this.lastUsedAt = lastUsedAt;
    this.scopes = scopes;
    this.support = support;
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



  public WorkspaceToken createdBy(@javax.annotation.Nullable String createdBy) {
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


  /**
   * True when the token may call every endpoint, including ones behind scopes added later. Tokens created without scopes have full access.
   * @return fullAccess
   */
  @javax.annotation.Nullable
  public Boolean getFullAccess() {
    return fullAccess;
  }



  public WorkspaceToken id(@javax.annotation.Nullable String id) {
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
   * Get keyType
   * @return keyType
   */
  @javax.annotation.Nullable
  public WorkspaceTokenKeyType getKeyType() {
    return keyType;
  }



  /**
   * Get lastUsedAt
   * @return lastUsedAt
   */
  @javax.annotation.Nullable
  public OffsetDateTime getLastUsedAt() {
    return lastUsedAt;
  }



  public WorkspaceToken name(@javax.annotation.Nullable String name) {
    this.name = name;
    return this;
  }

  /**
   * Get name
   * @return name
   */
  @javax.annotation.Nullable
  public String getName() {
    return name;
  }

  public void setName(@javax.annotation.Nullable String name) {
    this.name = name;
  }


  /**
   * The scopes the token holds. With full access, every scope that exists today.
   * @return scopes
   */
  @javax.annotation.Nullable
  public List<ScopesEnum> getScopes() {
    return scopes;
  }



  /**
   * True when Linkbreakers support issued the token to act on the workspace. Its calls do not count toward the workspace&#39;s API usage. Delete it to revoke support&#39;s access.
   * @return support
   */
  @javax.annotation.Nullable
  public Boolean getSupport() {
    return support;
  }



  /**
   * Get updatedAt
   * @return updatedAt
   */
  @javax.annotation.Nullable
  public OffsetDateTime getUpdatedAt() {
    return updatedAt;
  }



  public WorkspaceToken workspaceId(@javax.annotation.Nullable String workspaceId) {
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
   * @return the WorkspaceToken instance itself
   */
  public WorkspaceToken putAdditionalProperty(String key, Object value) {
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
    WorkspaceToken workspaceToken = (WorkspaceToken) o;
    return Objects.equals(this.createdAt, workspaceToken.createdAt) &&
        Objects.equals(this.createdBy, workspaceToken.createdBy) &&
        Objects.equals(this.fullAccess, workspaceToken.fullAccess) &&
        Objects.equals(this.id, workspaceToken.id) &&
        Objects.equals(this.keyType, workspaceToken.keyType) &&
        Objects.equals(this.lastUsedAt, workspaceToken.lastUsedAt) &&
        Objects.equals(this.name, workspaceToken.name) &&
        Objects.equals(this.scopes, workspaceToken.scopes) &&
        Objects.equals(this.support, workspaceToken.support) &&
        Objects.equals(this.updatedAt, workspaceToken.updatedAt) &&
        Objects.equals(this.workspaceId, workspaceToken.workspaceId)&&
        Objects.equals(this.additionalProperties, workspaceToken.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(createdAt, createdBy, fullAccess, id, keyType, lastUsedAt, name, scopes, support, updatedAt, workspaceId, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class WorkspaceToken {\n");
    sb.append("    createdAt: ").append(toIndentedString(createdAt)).append("\n");
    sb.append("    createdBy: ").append(toIndentedString(createdBy)).append("\n");
    sb.append("    fullAccess: ").append(toIndentedString(fullAccess)).append("\n");
    sb.append("    id: ").append(toIndentedString(id)).append("\n");
    sb.append("    keyType: ").append(toIndentedString(keyType)).append("\n");
    sb.append("    lastUsedAt: ").append(toIndentedString(lastUsedAt)).append("\n");
    sb.append("    name: ").append(toIndentedString(name)).append("\n");
    sb.append("    scopes: ").append(toIndentedString(scopes)).append("\n");
    sb.append("    support: ").append(toIndentedString(support)).append("\n");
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
    openapiFields = new HashSet<String>(Arrays.asList("createdAt", "createdBy", "fullAccess", "id", "keyType", "lastUsedAt", "name", "scopes", "support", "updatedAt", "workspaceId"));

    // a set of required properties/fields (JSON key names)
    openapiRequiredFields = new HashSet<String>(0);
  }

  /**
   * Validates the JSON Element and throws an exception if issues found
   *
   * @param jsonElement JSON Element
   * @throws IOException if the JSON Element is invalid with respect to WorkspaceToken
   */
  public static void validateJsonElement(JsonElement jsonElement) throws IOException {
      if (jsonElement == null) {
        if (!WorkspaceToken.openapiRequiredFields.isEmpty()) { // has required fields but JSON element is null
          throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "The required field(s) %s in WorkspaceToken is not found in the empty JSON string", WorkspaceToken.openapiRequiredFields.toString()));
        }
      }
        JsonObject jsonObj = jsonElement.getAsJsonObject();
      if ((jsonObj.get("createdBy") != null && !jsonObj.get("createdBy").isJsonNull()) && !jsonObj.get("createdBy").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `createdBy` to be a primitive type in the JSON string but got `%s`", jsonObj.get("createdBy").toString()));
      }
      if ((jsonObj.get("id") != null && !jsonObj.get("id").isJsonNull()) && !jsonObj.get("id").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `id` to be a primitive type in the JSON string but got `%s`", jsonObj.get("id").toString()));
      }
      // validate the optional field `keyType`
      if (jsonObj.get("keyType") != null && !jsonObj.get("keyType").isJsonNull()) {
        WorkspaceTokenKeyType.validateJsonElement(jsonObj.get("keyType"));
      }
      if ((jsonObj.get("name") != null && !jsonObj.get("name").isJsonNull()) && !jsonObj.get("name").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `name` to be a primitive type in the JSON string but got `%s`", jsonObj.get("name").toString()));
      }
      // ensure the optional json data is an array if present
      if (jsonObj.get("scopes") != null && !jsonObj.get("scopes").isJsonNull() && !jsonObj.get("scopes").isJsonArray()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `scopes` to be an array in the JSON string but got `%s`", jsonObj.get("scopes").toString()));
      }
      if ((jsonObj.get("workspaceId") != null && !jsonObj.get("workspaceId").isJsonNull()) && !jsonObj.get("workspaceId").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `workspaceId` to be a primitive type in the JSON string but got `%s`", jsonObj.get("workspaceId").toString()));
      }
  }

  public static class CustomTypeAdapterFactory implements TypeAdapterFactory {
    @SuppressWarnings("unchecked")
    @Override
    public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> type) {
       if (!WorkspaceToken.class.isAssignableFrom(type.getRawType())) {
         return null; // this class only serializes 'WorkspaceToken' and its subtypes
       }
       final TypeAdapter<JsonElement> elementAdapter = gson.getAdapter(JsonElement.class);
       final TypeAdapter<WorkspaceToken> thisAdapter
                        = gson.getDelegateAdapter(this, TypeToken.get(WorkspaceToken.class));

       return (TypeAdapter<T>) new TypeAdapter<WorkspaceToken>() {
           @Override
           public void write(JsonWriter out, WorkspaceToken value) throws IOException {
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
           public WorkspaceToken read(JsonReader in) throws IOException {
             JsonElement jsonElement = elementAdapter.read(in);
             validateJsonElement(jsonElement);
             JsonObject jsonObj = jsonElement.getAsJsonObject();
             // store additional fields in the deserialized instance
             WorkspaceToken instance = thisAdapter.fromJsonTree(jsonObj);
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
   * Create an instance of WorkspaceToken given an JSON string
   *
   * @param jsonString JSON string
   * @return An instance of WorkspaceToken
   * @throws IOException if the JSON string is invalid with respect to WorkspaceToken
   */
  public static WorkspaceToken fromJson(String jsonString) throws IOException {
    return JSON.getGson().fromJson(jsonString, WorkspaceToken.class);
  }

  /**
   * Convert an instance of WorkspaceToken to an JSON string
   *
   * @return JSON string
   */
  public String toJson() {
    return JSON.getGson().toJson(this);
  }
}

