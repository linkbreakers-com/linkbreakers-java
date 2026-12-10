/*
 * Linkbreakers API
 * The Linkbreakers REST API: links, QR codes, workflows, visitors and analytics, as JSON over HTTPS. Send a workspace API token as `Authorization: Bearer <token>`.  ## Entry points  `GET https://api.linkbreakers.com/` and `GET https://api.linkbreakers.com/v1` answer without credentials with the API's name, version and links. This document is served at `https://api.linkbreakers.com/openapi.json`.  ## Rate limits  Every response describes where the caller stands in the IETF `RateLimit-Policy` and `RateLimit` header fields (draft-ietf-httpapi-ratelimit-headers), and in `RateLimit-Limit`, `RateLimit-Remaining`, `RateLimit-Reset` and `X-RateLimit-Limit`, `X-RateLimit-Remaining`, `X-RateLimit-Reset` (a Unix timestamp) for clients that read those. A request past the limit gets `429 Too Many Requests` with `Retry-After` in seconds.  - Workspace API token: 720 requests per 60 seconds, per token. - Dashboard session or OAuth token: 600 requests per 60 seconds, per token. - No credentials: 300 requests per 60 seconds, per client IP.  Each plan also includes a number of API calls per billing cycle. Past it, calls answer `429` with the code `MAX_PUBLIC_API_QUERIED_REACHED` until the cycle renews or the plan changes.  ## Pagination  Every list pages with opaque cursors (AIP-158). Pass `pageSize`, then send the `nextPageToken` of each response back as `pageToken` (or its alias `cursor`) to get the next page. An empty or absent `nextPageToken` means the list is complete. Each list operation describes this in `x-pagination`.  ## Batches and background jobs  `POST /v1/links/bulk` creates up to 250 links in one transactional request; `POST /v1/links/batch` takes the same links as a bare JSON array. `POST /v1/links/bulk/jobs` accepts the same batch and answers `202 Accepted` at once with a link job and a `Location` header; poll `GET /v1/links/jobs/{id}` until `status` is `LINK_JOB_STATUS_SUCCEEDED` (the created link ids are in `linksBulkCreate.linkIds`) or `LINK_JOB_STATUS_FAILED` (`error` says why, and nothing was created). Link jobs can be read for 24 hours after they finish.  ## Paused workspaces  A free workspace whose members have not verified any email address is paused 7 days after sign-up. Its calls then answer `403` with the code `WORKSPACE_UNVERIFIED` and change nothing; QR codes and links keep working for visitors. To lift the pause, ask the workspace owner to verify their email: `POST /v1/members/email-verification` sends the verification email again, and works while the workspace is paused. `unverifiedPauseAt` on the workspace says when the pause starts.  ## Versioning and deprecation  The version is in the path: every operation lives under `/v1`. Within a version, changes are additive only: new operations, new optional request fields, new response fields and new enum values. Clients should ignore fields and enum values they do not know. Anything that would break an existing client ships under a new path version instead.  An operation is retired in two steps. First it is deprecated: it keeps working, is flagged `deprecated: true` in this document, and every response carries a `Deprecation` header field (RFC 9745) with the time it was deprecated and a `Link` with `rel=\"deprecation\"` to the policy. Then, at least 180 days later, it may be removed; that date is announced in advance in a `Sunset` header field (RFC 8594) and as `x-sunset` on the operation. The full policy: https://linkbreakers.com/help/article/api-versioning-and-deprecation-policy  A renamed operation keeps answering its former path while clients still call it, until that path's sunset at the latest: a former path no client calls for 14 days is removed. Responses on a former path carry the same `Deprecation`, `Sunset` and `Link` header fields; this document lists only the current path, and the policy lists the former paths that still answer.  ## Idempotent retries  Every POST, PUT and PATCH accepts an optional `Idempotency-Key` header (draft-ietf-httpapi-idempotency-key-header). Send a new unique value, such as a UUID, with each logical request and reuse it only to retry that request. A retry with the same key and the same request returns the first response, marked `Idempotent-Replayed: true`, instead of running again. Keys are scoped to the token and kept for 24 hours. The same key with a different request is refused with `422`, and a retry while the first request is still running gets `409` with `Retry-After`. Server errors (5xx) and refusals such as 401, 403 and 429 are not stored, so retrying them runs the request again.  ## Identifying your client  Send a `Linkbreakers-Client` request header saying which client made the call: `<client>/<version> (<details>)`, for example `my-integration/1.2.0 (python 3.12; linux)`. The official SDKs, the CLI and the MCP bridge set it for you, as `sdk-python/2.3.1 (python 3.12.4; linux)` or `cli/1.4.0 (darwin arm64)`. It is optional and changes nothing about how a request is handled; it tells us which clients and versions are in use, so we know what can be retired and what to fix first. Keep the details short and free of personal data. Browsers may send it too: it is allowed by CORS.
 *
 * The version of the OpenAPI document: 1.207.0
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
import com.linkbreakers.model.ContactSyncOptions;
import com.linkbreakers.model.ContactTool;
import com.linkbreakers.model.ContactToolCapabilities;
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
 * One tool a workspace syncs its identified visitors to.
 */
@javax.annotation.Generated(value = "org.openapitools.codegen.languages.JavaClientCodegen", comments = "Generator version: 7.21.0")
public class ContactConnection {
  public static final String SERIALIZED_NAME_ACCOUNT_LABEL = "accountLabel";
  @SerializedName(SERIALIZED_NAME_ACCOUNT_LABEL)
  @javax.annotation.Nullable
  private String accountLabel;

  public static final String SERIALIZED_NAME_CAPABILITIES = "capabilities";
  @SerializedName(SERIALIZED_NAME_CAPABILITIES)
  @javax.annotation.Nullable
  private ContactToolCapabilities capabilities;

  public static final String SERIALIZED_NAME_CONTACT_LIST_ID = "contactListId";
  @SerializedName(SERIALIZED_NAME_CONTACT_LIST_ID)
  @javax.annotation.Nullable
  private String contactListId;

  public static final String SERIALIZED_NAME_CONTACT_LIST_NAME = "contactListName";
  @SerializedName(SERIALIZED_NAME_CONTACT_LIST_NAME)
  @javax.annotation.Nullable
  private String contactListName;

  public static final String SERIALIZED_NAME_CONTACTS_SYNCED = "contactsSynced";
  @SerializedName(SERIALIZED_NAME_CONTACTS_SYNCED)
  @javax.annotation.Nullable
  private Long contactsSynced;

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

  public static final String SERIALIZED_NAME_LAST_SYNCED_AT = "lastSyncedAt";
  @SerializedName(SERIALIZED_NAME_LAST_SYNCED_AT)
  @javax.annotation.Nullable
  private OffsetDateTime lastSyncedAt;

  public static final String SERIALIZED_NAME_OPTIONS = "options";
  @SerializedName(SERIALIZED_NAME_OPTIONS)
  @javax.annotation.Nullable
  private ContactSyncOptions options;

  public static final String SERIALIZED_NAME_TOOL = "tool";
  @SerializedName(SERIALIZED_NAME_TOOL)
  @javax.annotation.Nullable
  private ContactTool tool;

  public static final String SERIALIZED_NAME_UPDATED_AT = "updatedAt";
  @SerializedName(SERIALIZED_NAME_UPDATED_AT)
  @javax.annotation.Nullable
  private OffsetDateTime updatedAt;

  public ContactConnection() {
  }

  public ContactConnection accountLabel(@javax.annotation.Nullable String accountLabel) {
    this.accountLabel = accountLabel;
    return this;
  }

  /**
   * What the credential belongs to, to tell connections apart: for Bird, its region and the start of the API key. Never the credential itself.
   * @return accountLabel
   */
  @javax.annotation.Nullable
  public String getAccountLabel() {
    return accountLabel;
  }

  public void setAccountLabel(@javax.annotation.Nullable String accountLabel) {
    this.accountLabel = accountLabel;
  }


  public ContactConnection capabilities(@javax.annotation.Nullable ContactToolCapabilities capabilities) {
    this.capabilities = capabilities;
    return this;
  }

  /**
   * What the tool supports, so only the options that apply are offered.
   * @return capabilities
   */
  @javax.annotation.Nullable
  public ContactToolCapabilities getCapabilities() {
    return capabilities;
  }

  public void setCapabilities(@javax.annotation.Nullable ContactToolCapabilities capabilities) {
    this.capabilities = capabilities;
  }


  public ContactConnection contactListId(@javax.annotation.Nullable String contactListId) {
    this.contactListId = contactListId;
    return this;
  }

  /**
   * The list or audience contacts are added to. Empty adds them to none.
   * @return contactListId
   */
  @javax.annotation.Nullable
  public String getContactListId() {
    return contactListId;
  }

  public void setContactListId(@javax.annotation.Nullable String contactListId) {
    this.contactListId = contactListId;
  }


  public ContactConnection contactListName(@javax.annotation.Nullable String contactListName) {
    this.contactListName = contactListName;
    return this;
  }

  /**
   * That list&#39;s name, as the tool had it when it was chosen.
   * @return contactListName
   */
  @javax.annotation.Nullable
  public String getContactListName() {
    return contactListName;
  }

  public void setContactListName(@javax.annotation.Nullable String contactListName) {
    this.contactListName = contactListName;
  }


  public ContactConnection contactsSynced(@javax.annotation.Nullable Long contactsSynced) {
    this.contactsSynced = contactsSynced;
    return this;
  }

  /**
   * How many contacts the tool accepted.
   * @return contactsSynced
   */
  @javax.annotation.Nullable
  public Long getContactsSynced() {
    return contactsSynced;
  }

  public void setContactsSynced(@javax.annotation.Nullable Long contactsSynced) {
    this.contactsSynced = contactsSynced;
  }


  public ContactConnection createdAt(@javax.annotation.Nullable OffsetDateTime createdAt) {
    this.createdAt = createdAt;
    return this;
  }

  /**
   * When the tool was connected.
   * @return createdAt
   */
  @javax.annotation.Nullable
  public OffsetDateTime getCreatedAt() {
    return createdAt;
  }

  public void setCreatedAt(@javax.annotation.Nullable OffsetDateTime createdAt) {
    this.createdAt = createdAt;
  }


  public ContactConnection delivery(@javax.annotation.Nullable IntegrationDelivery delivery) {
    this.delivery = delivery;
    return this;
  }

  /**
   * Where, when and what it syncs.
   * @return delivery
   */
  @javax.annotation.Nullable
  public IntegrationDelivery getDelivery() {
    return delivery;
  }

  public void setDelivery(@javax.annotation.Nullable IntegrationDelivery delivery) {
    this.delivery = delivery;
  }


  public ContactConnection lastError(@javax.annotation.Nullable String lastError) {
    this.lastError = lastError;
    return this;
  }

  /**
   * The last error met syncing a contact, cleared by the next success.
   * @return lastError
   */
  @javax.annotation.Nullable
  public String getLastError() {
    return lastError;
  }

  public void setLastError(@javax.annotation.Nullable String lastError) {
    this.lastError = lastError;
  }


  public ContactConnection lastErrorAt(@javax.annotation.Nullable OffsetDateTime lastErrorAt) {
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


  public ContactConnection lastSyncedAt(@javax.annotation.Nullable OffsetDateTime lastSyncedAt) {
    this.lastSyncedAt = lastSyncedAt;
    return this;
  }

  /**
   * When a contact was last accepted.
   * @return lastSyncedAt
   */
  @javax.annotation.Nullable
  public OffsetDateTime getLastSyncedAt() {
    return lastSyncedAt;
  }

  public void setLastSyncedAt(@javax.annotation.Nullable OffsetDateTime lastSyncedAt) {
    this.lastSyncedAt = lastSyncedAt;
  }


  public ContactConnection options(@javax.annotation.Nullable ContactSyncOptions options) {
    this.options = options;
    return this;
  }

  /**
   * How contacts are made in the tool: field mappings, tags, consent and, for CRMs, the record created with each contact.
   * @return options
   */
  @javax.annotation.Nullable
  public ContactSyncOptions getOptions() {
    return options;
  }

  public void setOptions(@javax.annotation.Nullable ContactSyncOptions options) {
    this.options = options;
  }


  public ContactConnection tool(@javax.annotation.Nullable ContactTool tool) {
    this.tool = tool;
    return this;
  }

  /**
   * Which tool it is.
   * @return tool
   */
  @javax.annotation.Nullable
  public ContactTool getTool() {
    return tool;
  }

  public void setTool(@javax.annotation.Nullable ContactTool tool) {
    this.tool = tool;
  }


  public ContactConnection updatedAt(@javax.annotation.Nullable OffsetDateTime updatedAt) {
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
   * @return the ContactConnection instance itself
   */
  public ContactConnection putAdditionalProperty(String key, Object value) {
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
    ContactConnection contactConnection = (ContactConnection) o;
    return Objects.equals(this.accountLabel, contactConnection.accountLabel) &&
        Objects.equals(this.capabilities, contactConnection.capabilities) &&
        Objects.equals(this.contactListId, contactConnection.contactListId) &&
        Objects.equals(this.contactListName, contactConnection.contactListName) &&
        Objects.equals(this.contactsSynced, contactConnection.contactsSynced) &&
        Objects.equals(this.createdAt, contactConnection.createdAt) &&
        Objects.equals(this.delivery, contactConnection.delivery) &&
        Objects.equals(this.lastError, contactConnection.lastError) &&
        Objects.equals(this.lastErrorAt, contactConnection.lastErrorAt) &&
        Objects.equals(this.lastSyncedAt, contactConnection.lastSyncedAt) &&
        Objects.equals(this.options, contactConnection.options) &&
        Objects.equals(this.tool, contactConnection.tool) &&
        Objects.equals(this.updatedAt, contactConnection.updatedAt)&&
        Objects.equals(this.additionalProperties, contactConnection.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(accountLabel, capabilities, contactListId, contactListName, contactsSynced, createdAt, delivery, lastError, lastErrorAt, lastSyncedAt, options, tool, updatedAt, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class ContactConnection {\n");
    sb.append("    accountLabel: ").append(toIndentedString(accountLabel)).append("\n");
    sb.append("    capabilities: ").append(toIndentedString(capabilities)).append("\n");
    sb.append("    contactListId: ").append(toIndentedString(contactListId)).append("\n");
    sb.append("    contactListName: ").append(toIndentedString(contactListName)).append("\n");
    sb.append("    contactsSynced: ").append(toIndentedString(contactsSynced)).append("\n");
    sb.append("    createdAt: ").append(toIndentedString(createdAt)).append("\n");
    sb.append("    delivery: ").append(toIndentedString(delivery)).append("\n");
    sb.append("    lastError: ").append(toIndentedString(lastError)).append("\n");
    sb.append("    lastErrorAt: ").append(toIndentedString(lastErrorAt)).append("\n");
    sb.append("    lastSyncedAt: ").append(toIndentedString(lastSyncedAt)).append("\n");
    sb.append("    options: ").append(toIndentedString(options)).append("\n");
    sb.append("    tool: ").append(toIndentedString(tool)).append("\n");
    sb.append("    updatedAt: ").append(toIndentedString(updatedAt)).append("\n");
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
    openapiFields = new HashSet<String>(Arrays.asList("accountLabel", "capabilities", "contactListId", "contactListName", "contactsSynced", "createdAt", "delivery", "lastError", "lastErrorAt", "lastSyncedAt", "options", "tool", "updatedAt"));

    // a set of required properties/fields (JSON key names)
    openapiRequiredFields = new HashSet<String>(0);
  }

  /**
   * Validates the JSON Element and throws an exception if issues found
   *
   * @param jsonElement JSON Element
   * @throws IOException if the JSON Element is invalid with respect to ContactConnection
   */
  public static void validateJsonElement(JsonElement jsonElement) throws IOException {
      if (jsonElement == null) {
        if (!ContactConnection.openapiRequiredFields.isEmpty()) { // has required fields but JSON element is null
          throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "The required field(s) %s in ContactConnection is not found in the empty JSON string", ContactConnection.openapiRequiredFields.toString()));
        }
      }
        JsonObject jsonObj = jsonElement.getAsJsonObject();
      if ((jsonObj.get("accountLabel") != null && !jsonObj.get("accountLabel").isJsonNull()) && !jsonObj.get("accountLabel").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `accountLabel` to be a primitive type in the JSON string but got `%s`", jsonObj.get("accountLabel").toString()));
      }
      // validate the optional field `capabilities`
      if (jsonObj.get("capabilities") != null && !jsonObj.get("capabilities").isJsonNull()) {
        ContactToolCapabilities.validateJsonElement(jsonObj.get("capabilities"));
      }
      if ((jsonObj.get("contactListId") != null && !jsonObj.get("contactListId").isJsonNull()) && !jsonObj.get("contactListId").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `contactListId` to be a primitive type in the JSON string but got `%s`", jsonObj.get("contactListId").toString()));
      }
      if ((jsonObj.get("contactListName") != null && !jsonObj.get("contactListName").isJsonNull()) && !jsonObj.get("contactListName").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `contactListName` to be a primitive type in the JSON string but got `%s`", jsonObj.get("contactListName").toString()));
      }
      // validate the optional field `delivery`
      if (jsonObj.get("delivery") != null && !jsonObj.get("delivery").isJsonNull()) {
        IntegrationDelivery.validateJsonElement(jsonObj.get("delivery"));
      }
      if ((jsonObj.get("lastError") != null && !jsonObj.get("lastError").isJsonNull()) && !jsonObj.get("lastError").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `lastError` to be a primitive type in the JSON string but got `%s`", jsonObj.get("lastError").toString()));
      }
      // validate the optional field `options`
      if (jsonObj.get("options") != null && !jsonObj.get("options").isJsonNull()) {
        ContactSyncOptions.validateJsonElement(jsonObj.get("options"));
      }
      // validate the optional field `tool`
      if (jsonObj.get("tool") != null && !jsonObj.get("tool").isJsonNull()) {
        ContactTool.validateJsonElement(jsonObj.get("tool"));
      }
  }

  public static class CustomTypeAdapterFactory implements TypeAdapterFactory {
    @SuppressWarnings("unchecked")
    @Override
    public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> type) {
       if (!ContactConnection.class.isAssignableFrom(type.getRawType())) {
         return null; // this class only serializes 'ContactConnection' and its subtypes
       }
       final TypeAdapter<JsonElement> elementAdapter = gson.getAdapter(JsonElement.class);
       final TypeAdapter<ContactConnection> thisAdapter
                        = gson.getDelegateAdapter(this, TypeToken.get(ContactConnection.class));

       return (TypeAdapter<T>) new TypeAdapter<ContactConnection>() {
           @Override
           public void write(JsonWriter out, ContactConnection value) throws IOException {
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
           public ContactConnection read(JsonReader in) throws IOException {
             JsonElement jsonElement = elementAdapter.read(in);
             validateJsonElement(jsonElement);
             JsonObject jsonObj = jsonElement.getAsJsonObject();
             // store additional fields in the deserialized instance
             ContactConnection instance = thisAdapter.fromJsonTree(jsonObj);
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
   * Create an instance of ContactConnection given an JSON string
   *
   * @param jsonString JSON string
   * @return An instance of ContactConnection
   * @throws IOException if the JSON string is invalid with respect to ContactConnection
   */
  public static ContactConnection fromJson(String jsonString) throws IOException {
    return JSON.getGson().fromJson(jsonString, ContactConnection.class);
  }

  /**
   * Convert an instance of ContactConnection to an JSON string
   *
   * @return JSON string
   */
  public String toJson() {
    return JSON.getGson().toJson(this);
  }
}

