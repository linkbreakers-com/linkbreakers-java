/*
 * Linkbreakers API
 * The Linkbreakers REST API: links, QR codes, workflows, visitors and analytics, as JSON over HTTPS. Send a workspace API token as `Authorization: Bearer <token>`.  ## Entry points  `GET https://api.linkbreakers.com/` and `GET https://api.linkbreakers.com/v1` answer without credentials with the API's name, version and links. This document is served at `https://api.linkbreakers.com/openapi.json`.  ## Rate limits  Every response describes where the caller stands in the IETF `RateLimit-Policy` and `RateLimit` header fields (draft-ietf-httpapi-ratelimit-headers), and in `RateLimit-Limit`, `RateLimit-Remaining`, `RateLimit-Reset` and `X-RateLimit-Limit`, `X-RateLimit-Remaining`, `X-RateLimit-Reset` (a Unix timestamp) for clients that read those. A request past the limit gets `429 Too Many Requests` with `Retry-After` in seconds.  - Workspace API token: 720 requests per 60 seconds, per token. - Dashboard session or OAuth token: 600 requests per 60 seconds, per token. - No credentials: 300 requests per 60 seconds, per client IP.  Each plan also includes a number of API calls per billing cycle. Past it, calls answer `429` with the code `MAX_PUBLIC_API_QUERIED_REACHED` until the cycle renews or the plan changes.  ## Pagination  Every list pages with opaque cursors (AIP-158). Pass `pageSize`, then send the `nextPageToken` of each response back as `pageToken` (or its alias `cursor`) to get the next page. An empty or absent `nextPageToken` means the list is complete. Each list operation describes this in `x-pagination`.  ## Batches and background jobs  `POST /v1/links/bulk` creates up to 250 links in one transactional request; `POST /v1/links/batch` takes the same links as a bare JSON array. `POST /v1/links/bulk/jobs` accepts the same batch and answers `202 Accepted` at once with a link job and a `Location` header; poll `GET /v1/links/jobs/{id}` until `status` is `LINK_JOB_STATUS_SUCCEEDED` (the created link ids are in `linksBulkCreate.linkIds`) or `LINK_JOB_STATUS_FAILED` (`error` says why, and nothing was created). Link jobs can be read for 24 hours after they finish.  ## Paused workspaces  A free workspace whose members have not verified any email address is paused 7 days after sign-up. Its calls then answer `403` with the code `WORKSPACE_UNVERIFIED` and change nothing; QR codes and links keep working for visitors. To lift the pause, ask the workspace owner to verify their email: `POST /v1/members/email-verification` sends the verification email again, and works while the workspace is paused. `unverifiedPauseAt` on the workspace says when the pause starts.  ## Versioning and deprecation  The version is in the path: every operation lives under `/v1`. Within a version, changes are additive only: new operations, new optional request fields, new response fields and new enum values. Clients should ignore fields and enum values they do not know. Anything that would break an existing client ships under a new path version instead.  An operation is retired in two steps. First it is deprecated: it keeps working, is flagged `deprecated: true` in this document, and every response carries a `Deprecation` header field (RFC 9745) with the time it was deprecated and a `Link` with `rel=\"deprecation\"` to the policy. Then, at least 180 days later, it may be removed; that date is announced in advance in a `Sunset` header field (RFC 8594) and as `x-sunset` on the operation. The full policy: https://linkbreakers.com/help/article/api-versioning-and-deprecation-policy  A renamed operation keeps answering its former path while clients still call it, until that path's sunset at the latest: a former path no client calls for 14 days is removed. Responses on a former path carry the same `Deprecation`, `Sunset` and `Link` header fields; this document lists only the current path, and the policy lists the former paths that still answer.  ## Idempotent retries  Every POST, PUT and PATCH accepts an optional `Idempotency-Key` header (draft-ietf-httpapi-idempotency-key-header). Send a new unique value, such as a UUID, with each logical request and reuse it only to retry that request. A retry with the same key and the same request returns the first response, marked `Idempotent-Replayed: true`, instead of running again. Keys are scoped to the token and kept for 24 hours. The same key with a different request is refused with `422`, and a retry while the first request is still running gets `409` with `Retry-After`. Server errors (5xx) and refusals such as 401, 403 and 429 are not stored, so retrying them runs the request again.  ## Identifying your client  Send a `Linkbreakers-Client` request header saying which client made the call: `<client>/<version> (<details>)`, for example `my-integration/1.2.0 (python 3.12; linux)`. The official SDKs, the CLI and the MCP bridge set it for you, as `sdk-python/2.3.1 (python 3.12.4; linux)` or `cli/1.4.0 (darwin arm64)`. It is optional and changes nothing about how a request is handled; it tells us which clients and versions are in use, so we know what can be retired and what to fix first. Keep the details short and free of personal data. Browsers may send it too: it is allowed by CORS.
 *
 * The version of the OpenAPI document: 1.205.5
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
import com.linkbreakers.model.FormConnectionStatus;
import com.linkbreakers.model.FormTool;
import com.linkbreakers.model.IntegrationDelivery;
import java.io.IOException;
import java.time.OffsetDateTime;
import java.util.Arrays;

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
 * The workspace&#39;s account at one form tool.
 */
@javax.annotation.Generated(value = "org.openapitools.codegen.languages.JavaClientCodegen", comments = "Generator version: 7.21.0")
public class FormConnection {
  public static final String SERIALIZED_NAME_ACCOUNT_LABEL = "accountLabel";
  @SerializedName(SERIALIZED_NAME_ACCOUNT_LABEL)
  @javax.annotation.Nullable
  private String accountLabel;

  public static final String SERIALIZED_NAME_CREATED_AT = "createdAt";
  @SerializedName(SERIALIZED_NAME_CREATED_AT)
  @javax.annotation.Nullable
  private OffsetDateTime createdAt;

  public static final String SERIALIZED_NAME_DELIVERY = "delivery";
  @SerializedName(SERIALIZED_NAME_DELIVERY)
  @javax.annotation.Nullable
  private IntegrationDelivery delivery;

  public static final String SERIALIZED_NAME_LAST_RESPONSE_AT = "lastResponseAt";
  @SerializedName(SERIALIZED_NAME_LAST_RESPONSE_AT)
  @javax.annotation.Nullable
  private OffsetDateTime lastResponseAt;

  public static final String SERIALIZED_NAME_LAST_SYNCED_AT = "lastSyncedAt";
  @SerializedName(SERIALIZED_NAME_LAST_SYNCED_AT)
  @javax.annotation.Nullable
  private OffsetDateTime lastSyncedAt;

  public static final String SERIALIZED_NAME_REGION = "region";
  @SerializedName(SERIALIZED_NAME_REGION)
  @javax.annotation.Nullable
  private String region;

  public static final String SERIALIZED_NAME_RESPONSES_RECEIVED = "responsesReceived";
  @SerializedName(SERIALIZED_NAME_RESPONSES_RECEIVED)
  @javax.annotation.Nullable
  private Long responsesReceived;

  public static final String SERIALIZED_NAME_RESPONSES_SKIPPED = "responsesSkipped";
  @SerializedName(SERIALIZED_NAME_RESPONSES_SKIPPED)
  @javax.annotation.Nullable
  private Long responsesSkipped;

  public static final String SERIALIZED_NAME_STATUS = "status";
  @SerializedName(SERIALIZED_NAME_STATUS)
  @javax.annotation.Nullable
  private FormConnectionStatus status;

  public static final String SERIALIZED_NAME_TOOL = "tool";
  @SerializedName(SERIALIZED_NAME_TOOL)
  @javax.annotation.Nullable
  private FormTool tool;

  public static final String SERIALIZED_NAME_VISITORS_ENRICHED = "visitorsEnriched";
  @SerializedName(SERIALIZED_NAME_VISITORS_ENRICHED)
  @javax.annotation.Nullable
  private Long visitorsEnriched;

  public static final String SERIALIZED_NAME_WEBHOOK_URL = "webhookUrl";
  @SerializedName(SERIALIZED_NAME_WEBHOOK_URL)
  @javax.annotation.Nullable
  private String webhookUrl;

  public FormConnection() {
  }

  public FormConnection(
     OffsetDateTime createdAt, 
     OffsetDateTime lastResponseAt, 
     OffsetDateTime lastSyncedAt, 
     Long responsesReceived, 
     Long responsesSkipped, 
     Long visitorsEnriched, 
     String webhookUrl
  ) {
    this();
    this.createdAt = createdAt;
    this.lastResponseAt = lastResponseAt;
    this.lastSyncedAt = lastSyncedAt;
    this.responsesReceived = responsesReceived;
    this.responsesSkipped = responsesSkipped;
    this.visitorsEnriched = visitorsEnriched;
    this.webhookUrl = webhookUrl;
  }

  public FormConnection accountLabel(@javax.annotation.Nullable String accountLabel) {
    this.accountLabel = accountLabel;
    return this;
  }

  /**
   * The account it is connected to, such as an email address.
   * @return accountLabel
   */
  @javax.annotation.Nullable
  public String getAccountLabel() {
    return accountLabel;
  }

  public void setAccountLabel(@javax.annotation.Nullable String accountLabel) {
    this.accountLabel = accountLabel;
  }


  /**
   * When the tool was connected.
   * @return createdAt
   */
  @javax.annotation.Nullable
  public OffsetDateTime getCreatedAt() {
    return createdAt;
  }



  public FormConnection delivery(@javax.annotation.Nullable IntegrationDelivery delivery) {
    this.delivery = delivery;
    return this;
  }

  /**
   * Where: the links whose forms bring answers in. What: ALL answers, or SELECTED keys.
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
   * When the last response came in.
   * @return lastResponseAt
   */
  @javax.annotation.Nullable
  public OffsetDateTime getLastResponseAt() {
    return lastResponseAt;
  }



  /**
   * Google Forms only: when its responses were last read. The other tools send each response as it comes.
   * @return lastSyncedAt
   */
  @javax.annotation.Nullable
  public OffsetDateTime getLastSyncedAt() {
    return lastSyncedAt;
  }



  public FormConnection region(@javax.annotation.Nullable String region) {
    this.region = region;
    return this;
  }

  /**
   * Jotform only: EU or HIPAA when the account lives there.
   * @return region
   */
  @javax.annotation.Nullable
  public String getRegion() {
    return region;
  }

  public void setRegion(@javax.annotation.Nullable String region) {
    this.region = region;
  }


  /**
   * Responses brought in since it was connected.
   * @return responsesReceived
   */
  @javax.annotation.Nullable
  public Long getResponsesReceived() {
    return responsesReceived;
  }



  /**
   * Responses that came in without a visit ID, from another workspace, or from a link outside delivery.
   * @return responsesSkipped
   */
  @javax.annotation.Nullable
  public Long getResponsesSkipped() {
    return responsesSkipped;
  }



  public FormConnection status(@javax.annotation.Nullable FormConnectionStatus status) {
    this.status = status;
    return this;
  }

  /**
   * Whether responses come in.
   * @return status
   */
  @javax.annotation.Nullable
  public FormConnectionStatus getStatus() {
    return status;
  }

  public void setStatus(@javax.annotation.Nullable FormConnectionStatus status) {
    this.status = status;
  }


  public FormConnection tool(@javax.annotation.Nullable FormTool tool) {
    this.tool = tool;
    return this;
  }

  /**
   * Get tool
   * @return tool
   */
  @javax.annotation.Nullable
  public FormTool getTool() {
    return tool;
  }

  public void setTool(@javax.annotation.Nullable FormTool tool) {
    this.tool = tool;
  }


  /**
   * Visitors whose profile a response added answers to.
   * @return visitorsEnriched
   */
  @javax.annotation.Nullable
  public Long getVisitorsEnriched() {
    return visitorsEnriched;
  }



  /**
   * The address to paste in the tool when it cannot be registered for the customer (Paperform without the Business API plan).
   * @return webhookUrl
   */
  @javax.annotation.Nullable
  public String getWebhookUrl() {
    return webhookUrl;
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
   * @return the FormConnection instance itself
   */
  public FormConnection putAdditionalProperty(String key, Object value) {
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
    FormConnection formConnection = (FormConnection) o;
    return Objects.equals(this.accountLabel, formConnection.accountLabel) &&
        Objects.equals(this.createdAt, formConnection.createdAt) &&
        Objects.equals(this.delivery, formConnection.delivery) &&
        Objects.equals(this.lastResponseAt, formConnection.lastResponseAt) &&
        Objects.equals(this.lastSyncedAt, formConnection.lastSyncedAt) &&
        Objects.equals(this.region, formConnection.region) &&
        Objects.equals(this.responsesReceived, formConnection.responsesReceived) &&
        Objects.equals(this.responsesSkipped, formConnection.responsesSkipped) &&
        Objects.equals(this.status, formConnection.status) &&
        Objects.equals(this.tool, formConnection.tool) &&
        Objects.equals(this.visitorsEnriched, formConnection.visitorsEnriched) &&
        Objects.equals(this.webhookUrl, formConnection.webhookUrl)&&
        Objects.equals(this.additionalProperties, formConnection.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(accountLabel, createdAt, delivery, lastResponseAt, lastSyncedAt, region, responsesReceived, responsesSkipped, status, tool, visitorsEnriched, webhookUrl, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class FormConnection {\n");
    sb.append("    accountLabel: ").append(toIndentedString(accountLabel)).append("\n");
    sb.append("    createdAt: ").append(toIndentedString(createdAt)).append("\n");
    sb.append("    delivery: ").append(toIndentedString(delivery)).append("\n");
    sb.append("    lastResponseAt: ").append(toIndentedString(lastResponseAt)).append("\n");
    sb.append("    lastSyncedAt: ").append(toIndentedString(lastSyncedAt)).append("\n");
    sb.append("    region: ").append(toIndentedString(region)).append("\n");
    sb.append("    responsesReceived: ").append(toIndentedString(responsesReceived)).append("\n");
    sb.append("    responsesSkipped: ").append(toIndentedString(responsesSkipped)).append("\n");
    sb.append("    status: ").append(toIndentedString(status)).append("\n");
    sb.append("    tool: ").append(toIndentedString(tool)).append("\n");
    sb.append("    visitorsEnriched: ").append(toIndentedString(visitorsEnriched)).append("\n");
    sb.append("    webhookUrl: ").append(toIndentedString(webhookUrl)).append("\n");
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
    openapiFields = new HashSet<String>(Arrays.asList("accountLabel", "createdAt", "delivery", "lastResponseAt", "lastSyncedAt", "region", "responsesReceived", "responsesSkipped", "status", "tool", "visitorsEnriched", "webhookUrl"));

    // a set of required properties/fields (JSON key names)
    openapiRequiredFields = new HashSet<String>(0);
  }

  /**
   * Validates the JSON Element and throws an exception if issues found
   *
   * @param jsonElement JSON Element
   * @throws IOException if the JSON Element is invalid with respect to FormConnection
   */
  public static void validateJsonElement(JsonElement jsonElement) throws IOException {
      if (jsonElement == null) {
        if (!FormConnection.openapiRequiredFields.isEmpty()) { // has required fields but JSON element is null
          throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "The required field(s) %s in FormConnection is not found in the empty JSON string", FormConnection.openapiRequiredFields.toString()));
        }
      }
        JsonObject jsonObj = jsonElement.getAsJsonObject();
      if ((jsonObj.get("accountLabel") != null && !jsonObj.get("accountLabel").isJsonNull()) && !jsonObj.get("accountLabel").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `accountLabel` to be a primitive type in the JSON string but got `%s`", jsonObj.get("accountLabel").toString()));
      }
      // validate the optional field `delivery`
      if (jsonObj.get("delivery") != null && !jsonObj.get("delivery").isJsonNull()) {
        IntegrationDelivery.validateJsonElement(jsonObj.get("delivery"));
      }
      if ((jsonObj.get("region") != null && !jsonObj.get("region").isJsonNull()) && !jsonObj.get("region").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `region` to be a primitive type in the JSON string but got `%s`", jsonObj.get("region").toString()));
      }
      // validate the optional field `status`
      if (jsonObj.get("status") != null && !jsonObj.get("status").isJsonNull()) {
        FormConnectionStatus.validateJsonElement(jsonObj.get("status"));
      }
      // validate the optional field `tool`
      if (jsonObj.get("tool") != null && !jsonObj.get("tool").isJsonNull()) {
        FormTool.validateJsonElement(jsonObj.get("tool"));
      }
      if ((jsonObj.get("webhookUrl") != null && !jsonObj.get("webhookUrl").isJsonNull()) && !jsonObj.get("webhookUrl").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `webhookUrl` to be a primitive type in the JSON string but got `%s`", jsonObj.get("webhookUrl").toString()));
      }
  }

  public static class CustomTypeAdapterFactory implements TypeAdapterFactory {
    @SuppressWarnings("unchecked")
    @Override
    public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> type) {
       if (!FormConnection.class.isAssignableFrom(type.getRawType())) {
         return null; // this class only serializes 'FormConnection' and its subtypes
       }
       final TypeAdapter<JsonElement> elementAdapter = gson.getAdapter(JsonElement.class);
       final TypeAdapter<FormConnection> thisAdapter
                        = gson.getDelegateAdapter(this, TypeToken.get(FormConnection.class));

       return (TypeAdapter<T>) new TypeAdapter<FormConnection>() {
           @Override
           public void write(JsonWriter out, FormConnection value) throws IOException {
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
           public FormConnection read(JsonReader in) throws IOException {
             JsonElement jsonElement = elementAdapter.read(in);
             validateJsonElement(jsonElement);
             JsonObject jsonObj = jsonElement.getAsJsonObject();
             // store additional fields in the deserialized instance
             FormConnection instance = thisAdapter.fromJsonTree(jsonObj);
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
   * Create an instance of FormConnection given an JSON string
   *
   * @param jsonString JSON string
   * @return An instance of FormConnection
   * @throws IOException if the JSON string is invalid with respect to FormConnection
   */
  public static FormConnection fromJson(String jsonString) throws IOException {
    return JSON.getGson().fromJson(jsonString, FormConnection.class);
  }

  /**
   * Convert an instance of FormConnection to an JSON string
   *
   * @return JSON string
   */
  public String toJson() {
    return JSON.getGson().toJson(this);
  }
}

