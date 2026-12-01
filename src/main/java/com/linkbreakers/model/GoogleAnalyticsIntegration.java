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
import com.linkbreakers.model.IntegrationDelivery;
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
 * The Google Analytics 4 property a workspace sends its visits to.
 */
@javax.annotation.Generated(value = "org.openapitools.codegen.languages.JavaClientCodegen", comments = "Generator version: 7.21.0")
public class GoogleAnalyticsIntegration {
  public static final String SERIALIZED_NAME_API_SECRET_SET = "apiSecretSet";
  @SerializedName(SERIALIZED_NAME_API_SECRET_SET)
  @javax.annotation.Nullable
  private Boolean apiSecretSet;

  public static final String SERIALIZED_NAME_CREATED_AT = "createdAt";
  @SerializedName(SERIALIZED_NAME_CREATED_AT)
  @javax.annotation.Nullable
  private OffsetDateTime createdAt;

  public static final String SERIALIZED_NAME_DELIVERY = "delivery";
  @SerializedName(SERIALIZED_NAME_DELIVERY)
  @javax.annotation.Nullable
  private IntegrationDelivery delivery;

  public static final String SERIALIZED_NAME_LAST_ERROR = "lastError";
  @SerializedName(SERIALIZED_NAME_LAST_ERROR)
  @javax.annotation.Nullable
  private String lastError;

  public static final String SERIALIZED_NAME_LAST_ERROR_AT = "lastErrorAt";
  @SerializedName(SERIALIZED_NAME_LAST_ERROR_AT)
  @javax.annotation.Nullable
  private OffsetDateTime lastErrorAt;

  public static final String SERIALIZED_NAME_LAST_SENT_AT = "lastSentAt";
  @SerializedName(SERIALIZED_NAME_LAST_SENT_AT)
  @javax.annotation.Nullable
  private OffsetDateTime lastSentAt;

  public static final String SERIALIZED_NAME_MEASUREMENT_ID = "measurementId";
  @SerializedName(SERIALIZED_NAME_MEASUREMENT_ID)
  @javax.annotation.Nullable
  private String measurementId;

  public static final String SERIALIZED_NAME_UPDATED_AT = "updatedAt";
  @SerializedName(SERIALIZED_NAME_UPDATED_AT)
  @javax.annotation.Nullable
  private OffsetDateTime updatedAt;

  public static final String SERIALIZED_NAME_VISITOR_ATTRIBUTE_KEYS = "visitorAttributeKeys";
  @SerializedName(SERIALIZED_NAME_VISITOR_ATTRIBUTE_KEYS)
  @javax.annotation.Nullable
  private List<String> visitorAttributeKeys = new ArrayList<>();

  public static final String SERIALIZED_NAME_VISITOR_ATTRIBUTES_ENABLED = "visitorAttributesEnabled";
  @SerializedName(SERIALIZED_NAME_VISITOR_ATTRIBUTES_ENABLED)
  @javax.annotation.Nullable
  private Boolean visitorAttributesEnabled;

  public GoogleAnalyticsIntegration() {
  }

  public GoogleAnalyticsIntegration apiSecretSet(@javax.annotation.Nullable Boolean apiSecretSet) {
    this.apiSecretSet = apiSecretSet;
    return this;
  }

  /**
   * Whether a Measurement Protocol API secret is stored. The secret itself is never returned.
   * @return apiSecretSet
   */
  @javax.annotation.Nullable
  public Boolean getApiSecretSet() {
    return apiSecretSet;
  }

  public void setApiSecretSet(@javax.annotation.Nullable Boolean apiSecretSet) {
    this.apiSecretSet = apiSecretSet;
  }


  public GoogleAnalyticsIntegration createdAt(@javax.annotation.Nullable OffsetDateTime createdAt) {
    this.createdAt = createdAt;
    return this;
  }

  /**
   * When the integration was connected.
   * @return createdAt
   */
  @javax.annotation.Nullable
  public OffsetDateTime getCreatedAt() {
    return createdAt;
  }

  public void setCreatedAt(@javax.annotation.Nullable OffsetDateTime createdAt) {
    this.createdAt = createdAt;
  }


  public GoogleAnalyticsIntegration delivery(@javax.annotation.Nullable IntegrationDelivery delivery) {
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


  public GoogleAnalyticsIntegration lastError(@javax.annotation.Nullable String lastError) {
    this.lastError = lastError;
    return this;
  }

  /**
   * The last error met sending events, cleared by the next success.
   * @return lastError
   */
  @javax.annotation.Nullable
  public String getLastError() {
    return lastError;
  }

  public void setLastError(@javax.annotation.Nullable String lastError) {
    this.lastError = lastError;
  }


  public GoogleAnalyticsIntegration lastErrorAt(@javax.annotation.Nullable OffsetDateTime lastErrorAt) {
    this.lastErrorAt = lastErrorAt;
    return this;
  }

  /**
   * When that error happened.
   * @return lastErrorAt
   */
  @javax.annotation.Nullable
  public OffsetDateTime getLastErrorAt() {
    return lastErrorAt;
  }

  public void setLastErrorAt(@javax.annotation.Nullable OffsetDateTime lastErrorAt) {
    this.lastErrorAt = lastErrorAt;
  }


  public GoogleAnalyticsIntegration lastSentAt(@javax.annotation.Nullable OffsetDateTime lastSentAt) {
    this.lastSentAt = lastSentAt;
    return this;
  }

  /**
   * When an event was last accepted by Google Analytics.
   * @return lastSentAt
   */
  @javax.annotation.Nullable
  public OffsetDateTime getLastSentAt() {
    return lastSentAt;
  }

  public void setLastSentAt(@javax.annotation.Nullable OffsetDateTime lastSentAt) {
    this.lastSentAt = lastSentAt;
  }


  public GoogleAnalyticsIntegration measurementId(@javax.annotation.Nullable String measurementId) {
    this.measurementId = measurementId;
    return this;
  }

  /**
   * GA4 Measurement ID, e.g. \&quot;G-ABC123DEF4\&quot;.
   * @return measurementId
   */
  @javax.annotation.Nullable
  public String getMeasurementId() {
    return measurementId;
  }

  public void setMeasurementId(@javax.annotation.Nullable String measurementId) {
    this.measurementId = measurementId;
  }


  public GoogleAnalyticsIntegration updatedAt(@javax.annotation.Nullable OffsetDateTime updatedAt) {
    this.updatedAt = updatedAt;
    return this;
  }

  /**
   * When it was last changed.
   * @return updatedAt
   */
  @javax.annotation.Nullable
  public OffsetDateTime getUpdatedAt() {
    return updatedAt;
  }

  public void setUpdatedAt(@javax.annotation.Nullable OffsetDateTime updatedAt) {
    this.updatedAt = updatedAt;
  }


  public GoogleAnalyticsIntegration visitorAttributeKeys(@javax.annotation.Nullable List<String> visitorAttributeKeys) {
    this.visitorAttributeKeys = visitorAttributeKeys;
    return this;
  }

  public GoogleAnalyticsIntegration addVisitorAttributeKeysItem(String visitorAttributeKeysItem) {
    if (this.visitorAttributeKeys == null) {
      this.visitorAttributeKeys = new ArrayList<>();
    }
    this.visitorAttributeKeys.add(visitorAttributeKeysItem);
    return this;
  }

  /**
   * The attribute keys sent, when visitorAttributesEnabled is on. Empty sends every attribute that is not personal data, except free-text answers, which are sent only when their key is listed here.
   * @return visitorAttributeKeys
   */
  @javax.annotation.Nullable
  public List<String> getVisitorAttributeKeys() {
    return visitorAttributeKeys;
  }

  public void setVisitorAttributeKeys(@javax.annotation.Nullable List<String> visitorAttributeKeys) {
    this.visitorAttributeKeys = visitorAttributeKeys;
  }


  public GoogleAnalyticsIntegration visitorAttributesEnabled(@javax.annotation.Nullable Boolean visitorAttributesEnabled) {
    this.visitorAttributesEnabled = visitorAttributesEnabled;
    return this;
  }

  /**
   * Whether the visitor&#39;s data captured at a step (form answers such as a rating, custom visitor attributes) is added to its event as parameters named lb_&lt;key&gt;. Personal data is never sent.
   * @return visitorAttributesEnabled
   */
  @javax.annotation.Nullable
  public Boolean getVisitorAttributesEnabled() {
    return visitorAttributesEnabled;
  }

  public void setVisitorAttributesEnabled(@javax.annotation.Nullable Boolean visitorAttributesEnabled) {
    this.visitorAttributesEnabled = visitorAttributesEnabled;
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
   * @return the GoogleAnalyticsIntegration instance itself
   */
  public GoogleAnalyticsIntegration putAdditionalProperty(String key, Object value) {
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
    GoogleAnalyticsIntegration googleAnalyticsIntegration = (GoogleAnalyticsIntegration) o;
    return Objects.equals(this.apiSecretSet, googleAnalyticsIntegration.apiSecretSet) &&
        Objects.equals(this.createdAt, googleAnalyticsIntegration.createdAt) &&
        Objects.equals(this.delivery, googleAnalyticsIntegration.delivery) &&
        Objects.equals(this.lastError, googleAnalyticsIntegration.lastError) &&
        Objects.equals(this.lastErrorAt, googleAnalyticsIntegration.lastErrorAt) &&
        Objects.equals(this.lastSentAt, googleAnalyticsIntegration.lastSentAt) &&
        Objects.equals(this.measurementId, googleAnalyticsIntegration.measurementId) &&
        Objects.equals(this.updatedAt, googleAnalyticsIntegration.updatedAt) &&
        Objects.equals(this.visitorAttributeKeys, googleAnalyticsIntegration.visitorAttributeKeys) &&
        Objects.equals(this.visitorAttributesEnabled, googleAnalyticsIntegration.visitorAttributesEnabled)&&
        Objects.equals(this.additionalProperties, googleAnalyticsIntegration.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(apiSecretSet, createdAt, delivery, lastError, lastErrorAt, lastSentAt, measurementId, updatedAt, visitorAttributeKeys, visitorAttributesEnabled, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class GoogleAnalyticsIntegration {\n");
    sb.append("    apiSecretSet: ").append(toIndentedString(apiSecretSet)).append("\n");
    sb.append("    createdAt: ").append(toIndentedString(createdAt)).append("\n");
    sb.append("    delivery: ").append(toIndentedString(delivery)).append("\n");
    sb.append("    lastError: ").append(toIndentedString(lastError)).append("\n");
    sb.append("    lastErrorAt: ").append(toIndentedString(lastErrorAt)).append("\n");
    sb.append("    lastSentAt: ").append(toIndentedString(lastSentAt)).append("\n");
    sb.append("    measurementId: ").append(toIndentedString(measurementId)).append("\n");
    sb.append("    updatedAt: ").append(toIndentedString(updatedAt)).append("\n");
    sb.append("    visitorAttributeKeys: ").append(toIndentedString(visitorAttributeKeys)).append("\n");
    sb.append("    visitorAttributesEnabled: ").append(toIndentedString(visitorAttributesEnabled)).append("\n");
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
    openapiFields = new HashSet<String>(Arrays.asList("apiSecretSet", "createdAt", "delivery", "lastError", "lastErrorAt", "lastSentAt", "measurementId", "updatedAt", "visitorAttributeKeys", "visitorAttributesEnabled"));

    // a set of required properties/fields (JSON key names)
    openapiRequiredFields = new HashSet<String>(0);
  }

  /**
   * Validates the JSON Element and throws an exception if issues found
   *
   * @param jsonElement JSON Element
   * @throws IOException if the JSON Element is invalid with respect to GoogleAnalyticsIntegration
   */
  public static void validateJsonElement(JsonElement jsonElement) throws IOException {
      if (jsonElement == null) {
        if (!GoogleAnalyticsIntegration.openapiRequiredFields.isEmpty()) { // has required fields but JSON element is null
          throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "The required field(s) %s in GoogleAnalyticsIntegration is not found in the empty JSON string", GoogleAnalyticsIntegration.openapiRequiredFields.toString()));
        }
      }
        JsonObject jsonObj = jsonElement.getAsJsonObject();
      // validate the optional field `delivery`
      if (jsonObj.get("delivery") != null && !jsonObj.get("delivery").isJsonNull()) {
        IntegrationDelivery.validateJsonElement(jsonObj.get("delivery"));
      }
      if ((jsonObj.get("lastError") != null && !jsonObj.get("lastError").isJsonNull()) && !jsonObj.get("lastError").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `lastError` to be a primitive type in the JSON string but got `%s`", jsonObj.get("lastError").toString()));
      }
      if ((jsonObj.get("measurementId") != null && !jsonObj.get("measurementId").isJsonNull()) && !jsonObj.get("measurementId").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `measurementId` to be a primitive type in the JSON string but got `%s`", jsonObj.get("measurementId").toString()));
      }
      // ensure the optional json data is an array if present
      if (jsonObj.get("visitorAttributeKeys") != null && !jsonObj.get("visitorAttributeKeys").isJsonNull() && !jsonObj.get("visitorAttributeKeys").isJsonArray()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `visitorAttributeKeys` to be an array in the JSON string but got `%s`", jsonObj.get("visitorAttributeKeys").toString()));
      }
  }

  public static class CustomTypeAdapterFactory implements TypeAdapterFactory {
    @SuppressWarnings("unchecked")
    @Override
    public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> type) {
       if (!GoogleAnalyticsIntegration.class.isAssignableFrom(type.getRawType())) {
         return null; // this class only serializes 'GoogleAnalyticsIntegration' and its subtypes
       }
       final TypeAdapter<JsonElement> elementAdapter = gson.getAdapter(JsonElement.class);
       final TypeAdapter<GoogleAnalyticsIntegration> thisAdapter
                        = gson.getDelegateAdapter(this, TypeToken.get(GoogleAnalyticsIntegration.class));

       return (TypeAdapter<T>) new TypeAdapter<GoogleAnalyticsIntegration>() {
           @Override
           public void write(JsonWriter out, GoogleAnalyticsIntegration value) throws IOException {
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
           public GoogleAnalyticsIntegration read(JsonReader in) throws IOException {
             JsonElement jsonElement = elementAdapter.read(in);
             validateJsonElement(jsonElement);
             JsonObject jsonObj = jsonElement.getAsJsonObject();
             // store additional fields in the deserialized instance
             GoogleAnalyticsIntegration instance = thisAdapter.fromJsonTree(jsonObj);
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
   * Create an instance of GoogleAnalyticsIntegration given an JSON string
   *
   * @param jsonString JSON string
   * @return An instance of GoogleAnalyticsIntegration
   * @throws IOException if the JSON string is invalid with respect to GoogleAnalyticsIntegration
   */
  public static GoogleAnalyticsIntegration fromJson(String jsonString) throws IOException {
    return JSON.getGson().fromJson(jsonString, GoogleAnalyticsIntegration.class);
  }

  /**
   * Convert an instance of GoogleAnalyticsIntegration to an JSON string
   *
   * @return JSON string
   */
  public String toJson() {
    return JSON.getGson().toJson(this);
  }
}

