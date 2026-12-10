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
import com.linkbreakers.model.ContactFieldMapping;
import com.linkbreakers.model.ContactRecordKind;
import java.io.IOException;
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
 * How contacts are made in a tool.
 */
@javax.annotation.Generated(value = "org.openapitools.codegen.languages.JavaClientCodegen", comments = "Generator version: 7.21.0")
public class ContactSyncOptions {
  public static final String SERIALIZED_NAME_CONSENT_ATTRIBUTE_KEY = "consentAttributeKey";
  @SerializedName(SERIALIZED_NAME_CONSENT_ATTRIBUTE_KEY)
  @javax.annotation.Nullable
  private String consentAttributeKey;

  public static final String SERIALIZED_NAME_DOUBLE_OPT_IN = "doubleOptIn";
  @SerializedName(SERIALIZED_NAME_DOUBLE_OPT_IN)
  @javax.annotation.Nullable
  private Boolean doubleOptIn;

  public static final String SERIALIZED_NAME_FIELD_MAPPINGS = "fieldMappings";
  @SerializedName(SERIALIZED_NAME_FIELD_MAPPINGS)
  @javax.annotation.Nullable
  private List<ContactFieldMapping> fieldMappings = new ArrayList<>();

  public static final String SERIALIZED_NAME_LIST_REQUIRES_CONSENT = "listRequiresConsent";
  @SerializedName(SERIALIZED_NAME_LIST_REQUIRES_CONSENT)
  @javax.annotation.Nullable
  private Boolean listRequiresConsent;

  public static final String SERIALIZED_NAME_PIPELINE_ID = "pipelineId";
  @SerializedName(SERIALIZED_NAME_PIPELINE_ID)
  @javax.annotation.Nullable
  private String pipelineId;

  public static final String SERIALIZED_NAME_RECORD_KIND = "recordKind";
  @SerializedName(SERIALIZED_NAME_RECORD_KIND)
  @javax.annotation.Nullable
  private ContactRecordKind recordKind;

  public static final String SERIALIZED_NAME_RECORD_TITLE = "recordTitle";
  @SerializedName(SERIALIZED_NAME_RECORD_TITLE)
  @javax.annotation.Nullable
  private String recordTitle;

  public static final String SERIALIZED_NAME_STAGE_ID = "stageId";
  @SerializedName(SERIALIZED_NAME_STAGE_ID)
  @javax.annotation.Nullable
  private String stageId;

  public static final String SERIALIZED_NAME_TAGS = "tags";
  @SerializedName(SERIALIZED_NAME_TAGS)
  @javax.annotation.Nullable
  private List<String> tags = new ArrayList<>();

  public ContactSyncOptions() {
  }

  public ContactSyncOptions consentAttributeKey(@javax.annotation.Nullable String consentAttributeKey) {
    this.consentAttributeKey = consentAttributeKey;
    return this;
  }

  /**
   * The visitor attribute key whose answer is the visitor&#39;s marketing consent, e.g. a form checkbox. A new connection reads the Linkbreakers consent, \&quot;$marketingConsent\&quot; (a Consent form field or the chat bot): a visitor without it is treated as one who did not consent. Empty: nobody is subscribed to marketing by Linkbreakers. Answers read as yes: granted, true, yes, 1, on, accepted, agree, oui, si, ja. In Freshsales a contact created without consent is not subscribed and a consent subscribes one not subscribed. Pipedrive has no subscription Linkbreakers sets: there the answer only decides, with listRequiresConsent, who gets the person label.
   * @return consentAttributeKey
   */
  @javax.annotation.Nullable
  public String getConsentAttributeKey() {
    return consentAttributeKey;
  }

  public void setConsentAttributeKey(@javax.annotation.Nullable String consentAttributeKey) {
    this.consentAttributeKey = consentAttributeKey;
  }


  public ContactSyncOptions doubleOptIn(@javax.annotation.Nullable Boolean doubleOptIn) {
    this.doubleOptIn = doubleOptIn;
    return this;
  }

  /**
   * Where the tool can, subscribe a consenting visitor through its double opt-in (a confirmation email) rather than directly. Constant Contact applies the account&#39;s own Confirmed Opt-in setting instead.
   * @return doubleOptIn
   */
  @javax.annotation.Nullable
  public Boolean getDoubleOptIn() {
    return doubleOptIn;
  }

  public void setDoubleOptIn(@javax.annotation.Nullable Boolean doubleOptIn) {
    this.doubleOptIn = doubleOptIn;
  }


  public ContactSyncOptions fieldMappings(@javax.annotation.Nullable List<ContactFieldMapping> fieldMappings) {
    this.fieldMappings = fieldMappings;
    return this;
  }

  public ContactSyncOptions addFieldMappingsItem(ContactFieldMapping fieldMappingsItem) {
    if (this.fieldMappings == null) {
      this.fieldMappings = new ArrayList<>();
    }
    this.fieldMappings.add(fieldMappingsItem);
    return this;
  }

  /**
   * Answers sent to fields named differently in the tool. Answers whose key is a field of the tool still go there without a mapping.
   * @return fieldMappings
   */
  @javax.annotation.Nullable
  public List<ContactFieldMapping> getFieldMappings() {
    return fieldMappings;
  }

  public void setFieldMappings(@javax.annotation.Nullable List<ContactFieldMapping> fieldMappings) {
    this.fieldMappings = fieldMappings;
  }


  public ContactSyncOptions listRequiresConsent(@javax.annotation.Nullable Boolean listRequiresConsent) {
    this.listRequiresConsent = listRequiresConsent;
    return this;
  }

  /**
   * Add contacts to the list only when they consented. Mailchimp keeps every contact in an audience, so there a visitor who did not consent is not synced at all. Klaviyo mails a list&#39;s members who never subscribed, so there the list always waits for consent: a visitor who did not consent is created as a profile outside the list.
   * @return listRequiresConsent
   */
  @javax.annotation.Nullable
  public Boolean getListRequiresConsent() {
    return listRequiresConsent;
  }

  public void setListRequiresConsent(@javax.annotation.Nullable Boolean listRequiresConsent) {
    this.listRequiresConsent = listRequiresConsent;
  }


  public ContactSyncOptions pipelineId(@javax.annotation.Nullable String pipelineId) {
    this.pipelineId = pipelineId;
    return this;
  }

  /**
   * For a deal: the pipeline, as listed by the CRM&#39;s pipelines.
   * @return pipelineId
   */
  @javax.annotation.Nullable
  public String getPipelineId() {
    return pipelineId;
  }

  public void setPipelineId(@javax.annotation.Nullable String pipelineId) {
    this.pipelineId = pipelineId;
  }


  public ContactSyncOptions recordKind(@javax.annotation.Nullable ContactRecordKind recordKind) {
    this.recordKind = recordKind;
    return this;
  }

  /**
   * For a CRM: what is created with each contact.
   * @return recordKind
   */
  @javax.annotation.Nullable
  public ContactRecordKind getRecordKind() {
    return recordKind;
  }

  public void setRecordKind(@javax.annotation.Nullable ContactRecordKind recordKind) {
    this.recordKind = recordKind;
  }


  public ContactSyncOptions recordTitle(@javax.annotation.Nullable String recordTitle) {
    this.recordTitle = recordTitle;
    return this;
  }

  /**
   * For a lead or deal: its title. \&quot;{link}\&quot; stands for the link&#39;s name and \&quot;{name}\&quot; for the visitor&#39;s name or email.
   * @return recordTitle
   */
  @javax.annotation.Nullable
  public String getRecordTitle() {
    return recordTitle;
  }

  public void setRecordTitle(@javax.annotation.Nullable String recordTitle) {
    this.recordTitle = recordTitle;
  }


  public ContactSyncOptions stageId(@javax.annotation.Nullable String stageId) {
    this.stageId = stageId;
    return this;
  }

  /**
   * For a deal: the stage in that pipeline.
   * @return stageId
   */
  @javax.annotation.Nullable
  public String getStageId() {
    return stageId;
  }

  public void setStageId(@javax.annotation.Nullable String stageId) {
    this.stageId = stageId;
  }


  public ContactSyncOptions tags(@javax.annotation.Nullable List<String> tags) {
    this.tags = tags;
    return this;
  }

  public ContactSyncOptions addTagsItem(String tagsItem) {
    if (this.tags == null) {
      this.tags = new ArrayList<>();
    }
    this.tags.add(tagsItem);
    return this;
  }

  /**
   * Tags added to each contact, where the tool has tags. \&quot;{link}\&quot; stands for the name of the link the visitor came through.
   * @return tags
   */
  @javax.annotation.Nullable
  public List<String> getTags() {
    return tags;
  }

  public void setTags(@javax.annotation.Nullable List<String> tags) {
    this.tags = tags;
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
   * @return the ContactSyncOptions instance itself
   */
  public ContactSyncOptions putAdditionalProperty(String key, Object value) {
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
    ContactSyncOptions contactSyncOptions = (ContactSyncOptions) o;
    return Objects.equals(this.consentAttributeKey, contactSyncOptions.consentAttributeKey) &&
        Objects.equals(this.doubleOptIn, contactSyncOptions.doubleOptIn) &&
        Objects.equals(this.fieldMappings, contactSyncOptions.fieldMappings) &&
        Objects.equals(this.listRequiresConsent, contactSyncOptions.listRequiresConsent) &&
        Objects.equals(this.pipelineId, contactSyncOptions.pipelineId) &&
        Objects.equals(this.recordKind, contactSyncOptions.recordKind) &&
        Objects.equals(this.recordTitle, contactSyncOptions.recordTitle) &&
        Objects.equals(this.stageId, contactSyncOptions.stageId) &&
        Objects.equals(this.tags, contactSyncOptions.tags)&&
        Objects.equals(this.additionalProperties, contactSyncOptions.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(consentAttributeKey, doubleOptIn, fieldMappings, listRequiresConsent, pipelineId, recordKind, recordTitle, stageId, tags, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class ContactSyncOptions {\n");
    sb.append("    consentAttributeKey: ").append(toIndentedString(consentAttributeKey)).append("\n");
    sb.append("    doubleOptIn: ").append(toIndentedString(doubleOptIn)).append("\n");
    sb.append("    fieldMappings: ").append(toIndentedString(fieldMappings)).append("\n");
    sb.append("    listRequiresConsent: ").append(toIndentedString(listRequiresConsent)).append("\n");
    sb.append("    pipelineId: ").append(toIndentedString(pipelineId)).append("\n");
    sb.append("    recordKind: ").append(toIndentedString(recordKind)).append("\n");
    sb.append("    recordTitle: ").append(toIndentedString(recordTitle)).append("\n");
    sb.append("    stageId: ").append(toIndentedString(stageId)).append("\n");
    sb.append("    tags: ").append(toIndentedString(tags)).append("\n");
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
    openapiFields = new HashSet<String>(Arrays.asList("consentAttributeKey", "doubleOptIn", "fieldMappings", "listRequiresConsent", "pipelineId", "recordKind", "recordTitle", "stageId", "tags"));

    // a set of required properties/fields (JSON key names)
    openapiRequiredFields = new HashSet<String>(0);
  }

  /**
   * Validates the JSON Element and throws an exception if issues found
   *
   * @param jsonElement JSON Element
   * @throws IOException if the JSON Element is invalid with respect to ContactSyncOptions
   */
  public static void validateJsonElement(JsonElement jsonElement) throws IOException {
      if (jsonElement == null) {
        if (!ContactSyncOptions.openapiRequiredFields.isEmpty()) { // has required fields but JSON element is null
          throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "The required field(s) %s in ContactSyncOptions is not found in the empty JSON string", ContactSyncOptions.openapiRequiredFields.toString()));
        }
      }
        JsonObject jsonObj = jsonElement.getAsJsonObject();
      if ((jsonObj.get("consentAttributeKey") != null && !jsonObj.get("consentAttributeKey").isJsonNull()) && !jsonObj.get("consentAttributeKey").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `consentAttributeKey` to be a primitive type in the JSON string but got `%s`", jsonObj.get("consentAttributeKey").toString()));
      }
      if (jsonObj.get("fieldMappings") != null && !jsonObj.get("fieldMappings").isJsonNull()) {
        JsonArray jsonArrayfieldMappings = jsonObj.getAsJsonArray("fieldMappings");
        if (jsonArrayfieldMappings != null) {
          // ensure the json data is an array
          if (!jsonObj.get("fieldMappings").isJsonArray()) {
            throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `fieldMappings` to be an array in the JSON string but got `%s`", jsonObj.get("fieldMappings").toString()));
          }

          // validate the optional field `fieldMappings` (array)
          for (int i = 0; i < jsonArrayfieldMappings.size(); i++) {
            ContactFieldMapping.validateJsonElement(jsonArrayfieldMappings.get(i));
          };
        }
      }
      if ((jsonObj.get("pipelineId") != null && !jsonObj.get("pipelineId").isJsonNull()) && !jsonObj.get("pipelineId").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `pipelineId` to be a primitive type in the JSON string but got `%s`", jsonObj.get("pipelineId").toString()));
      }
      // validate the optional field `recordKind`
      if (jsonObj.get("recordKind") != null && !jsonObj.get("recordKind").isJsonNull()) {
        ContactRecordKind.validateJsonElement(jsonObj.get("recordKind"));
      }
      if ((jsonObj.get("recordTitle") != null && !jsonObj.get("recordTitle").isJsonNull()) && !jsonObj.get("recordTitle").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `recordTitle` to be a primitive type in the JSON string but got `%s`", jsonObj.get("recordTitle").toString()));
      }
      if ((jsonObj.get("stageId") != null && !jsonObj.get("stageId").isJsonNull()) && !jsonObj.get("stageId").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `stageId` to be a primitive type in the JSON string but got `%s`", jsonObj.get("stageId").toString()));
      }
      // ensure the optional json data is an array if present
      if (jsonObj.get("tags") != null && !jsonObj.get("tags").isJsonNull() && !jsonObj.get("tags").isJsonArray()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `tags` to be an array in the JSON string but got `%s`", jsonObj.get("tags").toString()));
      }
  }

  public static class CustomTypeAdapterFactory implements TypeAdapterFactory {
    @SuppressWarnings("unchecked")
    @Override
    public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> type) {
       if (!ContactSyncOptions.class.isAssignableFrom(type.getRawType())) {
         return null; // this class only serializes 'ContactSyncOptions' and its subtypes
       }
       final TypeAdapter<JsonElement> elementAdapter = gson.getAdapter(JsonElement.class);
       final TypeAdapter<ContactSyncOptions> thisAdapter
                        = gson.getDelegateAdapter(this, TypeToken.get(ContactSyncOptions.class));

       return (TypeAdapter<T>) new TypeAdapter<ContactSyncOptions>() {
           @Override
           public void write(JsonWriter out, ContactSyncOptions value) throws IOException {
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
           public ContactSyncOptions read(JsonReader in) throws IOException {
             JsonElement jsonElement = elementAdapter.read(in);
             validateJsonElement(jsonElement);
             JsonObject jsonObj = jsonElement.getAsJsonObject();
             // store additional fields in the deserialized instance
             ContactSyncOptions instance = thisAdapter.fromJsonTree(jsonObj);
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
   * Create an instance of ContactSyncOptions given an JSON string
   *
   * @param jsonString JSON string
   * @return An instance of ContactSyncOptions
   * @throws IOException if the JSON string is invalid with respect to ContactSyncOptions
   */
  public static ContactSyncOptions fromJson(String jsonString) throws IOException {
    return JSON.getGson().fromJson(jsonString, ContactSyncOptions.class);
  }

  /**
   * Convert an instance of ContactSyncOptions to an JSON string
   *
   * @return JSON string
   */
  public String toJson() {
    return JSON.getGson().toJson(this);
  }
}

