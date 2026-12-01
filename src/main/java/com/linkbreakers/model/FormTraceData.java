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
import com.linkbreakers.model.FormTraceDataField;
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
 * Stores summary data about a form interaction.
 */
@javax.annotation.Generated(value = "org.openapitools.codegen.languages.JavaClientCodegen", comments = "Generator version: 7.21.0")
public class FormTraceData {
  public static final String SERIALIZED_NAME_ACTION = "action";
  @SerializedName(SERIALIZED_NAME_ACTION)
  @javax.annotation.Nullable
  private String action;

  public static final String SERIALIZED_NAME_AUTO_SKIP_IF_KNOWN = "autoSkipIfKnown";
  @SerializedName(SERIALIZED_NAME_AUTO_SKIP_IF_KNOWN)
  @javax.annotation.Nullable
  private Boolean autoSkipIfKnown;

  public static final String SERIALIZED_NAME_DESCRIPTION = "description";
  @SerializedName(SERIALIZED_NAME_DESCRIPTION)
  @javax.annotation.Nullable
  private String description;

  public static final String SERIALIZED_NAME_FIELDS = "fields";
  @SerializedName(SERIALIZED_NAME_FIELDS)
  @javax.annotation.Nullable
  private List<FormTraceDataField> fields = new ArrayList<>();

  public static final String SERIALIZED_NAME_SKIP_BUTTON_TEXT = "skipButtonText";
  @SerializedName(SERIALIZED_NAME_SKIP_BUTTON_TEXT)
  @javax.annotation.Nullable
  private String skipButtonText;

  public static final String SERIALIZED_NAME_SKIP_METHOD = "skipMethod";
  @SerializedName(SERIALIZED_NAME_SKIP_METHOD)
  @javax.annotation.Nullable
  private String skipMethod;

  public static final String SERIALIZED_NAME_SKIPPED = "skipped";
  @SerializedName(SERIALIZED_NAME_SKIPPED)
  @javax.annotation.Nullable
  private Boolean skipped;

  public static final String SERIALIZED_NAME_SUBMIT_BUTTON_TEXT = "submitButtonText";
  @SerializedName(SERIALIZED_NAME_SUBMIT_BUTTON_TEXT)
  @javax.annotation.Nullable
  private String submitButtonText;

  public static final String SERIALIZED_NAME_SUBMITTED_FIELDS = "submittedFields";
  @SerializedName(SERIALIZED_NAME_SUBMITTED_FIELDS)
  @javax.annotation.Nullable
  private Integer submittedFields;

  public static final String SERIALIZED_NAME_TITLE = "title";
  @SerializedName(SERIALIZED_NAME_TITLE)
  @javax.annotation.Nullable
  private String title;

  public static final String SERIALIZED_NAME_TOTAL_FIELDS = "totalFields";
  @SerializedName(SERIALIZED_NAME_TOTAL_FIELDS)
  @javax.annotation.Nullable
  private Integer totalFields;

  public FormTraceData() {
  }

  public FormTraceData action(@javax.annotation.Nullable String action) {
    this.action = action;
    return this;
  }

  /**
   * Get action
   * @return action
   */
  @javax.annotation.Nullable
  public String getAction() {
    return action;
  }

  public void setAction(@javax.annotation.Nullable String action) {
    this.action = action;
  }


  public FormTraceData autoSkipIfKnown(@javax.annotation.Nullable Boolean autoSkipIfKnown) {
    this.autoSkipIfKnown = autoSkipIfKnown;
    return this;
  }

  /**
   * Get autoSkipIfKnown
   * @return autoSkipIfKnown
   */
  @javax.annotation.Nullable
  public Boolean getAutoSkipIfKnown() {
    return autoSkipIfKnown;
  }

  public void setAutoSkipIfKnown(@javax.annotation.Nullable Boolean autoSkipIfKnown) {
    this.autoSkipIfKnown = autoSkipIfKnown;
  }


  public FormTraceData description(@javax.annotation.Nullable String description) {
    this.description = description;
    return this;
  }

  /**
   * Get description
   * @return description
   */
  @javax.annotation.Nullable
  public String getDescription() {
    return description;
  }

  public void setDescription(@javax.annotation.Nullable String description) {
    this.description = description;
  }


  public FormTraceData fields(@javax.annotation.Nullable List<FormTraceDataField> fields) {
    this.fields = fields;
    return this;
  }

  public FormTraceData addFieldsItem(FormTraceDataField fieldsItem) {
    if (this.fields == null) {
      this.fields = new ArrayList<>();
    }
    this.fields.add(fieldsItem);
    return this;
  }

  /**
   * Get fields
   * @return fields
   */
  @javax.annotation.Nullable
  public List<FormTraceDataField> getFields() {
    return fields;
  }

  public void setFields(@javax.annotation.Nullable List<FormTraceDataField> fields) {
    this.fields = fields;
  }


  public FormTraceData skipButtonText(@javax.annotation.Nullable String skipButtonText) {
    this.skipButtonText = skipButtonText;
    return this;
  }

  /**
   * Get skipButtonText
   * @return skipButtonText
   */
  @javax.annotation.Nullable
  public String getSkipButtonText() {
    return skipButtonText;
  }

  public void setSkipButtonText(@javax.annotation.Nullable String skipButtonText) {
    this.skipButtonText = skipButtonText;
  }


  public FormTraceData skipMethod(@javax.annotation.Nullable String skipMethod) {
    this.skipMethod = skipMethod;
    return this;
  }

  /**
   * Get skipMethod
   * @return skipMethod
   */
  @javax.annotation.Nullable
  public String getSkipMethod() {
    return skipMethod;
  }

  public void setSkipMethod(@javax.annotation.Nullable String skipMethod) {
    this.skipMethod = skipMethod;
  }


  public FormTraceData skipped(@javax.annotation.Nullable Boolean skipped) {
    this.skipped = skipped;
    return this;
  }

  /**
   * Get skipped
   * @return skipped
   */
  @javax.annotation.Nullable
  public Boolean getSkipped() {
    return skipped;
  }

  public void setSkipped(@javax.annotation.Nullable Boolean skipped) {
    this.skipped = skipped;
  }


  public FormTraceData submitButtonText(@javax.annotation.Nullable String submitButtonText) {
    this.submitButtonText = submitButtonText;
    return this;
  }

  /**
   * Get submitButtonText
   * @return submitButtonText
   */
  @javax.annotation.Nullable
  public String getSubmitButtonText() {
    return submitButtonText;
  }

  public void setSubmitButtonText(@javax.annotation.Nullable String submitButtonText) {
    this.submitButtonText = submitButtonText;
  }


  public FormTraceData submittedFields(@javax.annotation.Nullable Integer submittedFields) {
    this.submittedFields = submittedFields;
    return this;
  }

  /**
   * Get submittedFields
   * @return submittedFields
   */
  @javax.annotation.Nullable
  public Integer getSubmittedFields() {
    return submittedFields;
  }

  public void setSubmittedFields(@javax.annotation.Nullable Integer submittedFields) {
    this.submittedFields = submittedFields;
  }


  public FormTraceData title(@javax.annotation.Nullable String title) {
    this.title = title;
    return this;
  }

  /**
   * Get title
   * @return title
   */
  @javax.annotation.Nullable
  public String getTitle() {
    return title;
  }

  public void setTitle(@javax.annotation.Nullable String title) {
    this.title = title;
  }


  public FormTraceData totalFields(@javax.annotation.Nullable Integer totalFields) {
    this.totalFields = totalFields;
    return this;
  }

  /**
   * Get totalFields
   * @return totalFields
   */
  @javax.annotation.Nullable
  public Integer getTotalFields() {
    return totalFields;
  }

  public void setTotalFields(@javax.annotation.Nullable Integer totalFields) {
    this.totalFields = totalFields;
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
   * @return the FormTraceData instance itself
   */
  public FormTraceData putAdditionalProperty(String key, Object value) {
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
    FormTraceData formTraceData = (FormTraceData) o;
    return Objects.equals(this.action, formTraceData.action) &&
        Objects.equals(this.autoSkipIfKnown, formTraceData.autoSkipIfKnown) &&
        Objects.equals(this.description, formTraceData.description) &&
        Objects.equals(this.fields, formTraceData.fields) &&
        Objects.equals(this.skipButtonText, formTraceData.skipButtonText) &&
        Objects.equals(this.skipMethod, formTraceData.skipMethod) &&
        Objects.equals(this.skipped, formTraceData.skipped) &&
        Objects.equals(this.submitButtonText, formTraceData.submitButtonText) &&
        Objects.equals(this.submittedFields, formTraceData.submittedFields) &&
        Objects.equals(this.title, formTraceData.title) &&
        Objects.equals(this.totalFields, formTraceData.totalFields)&&
        Objects.equals(this.additionalProperties, formTraceData.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(action, autoSkipIfKnown, description, fields, skipButtonText, skipMethod, skipped, submitButtonText, submittedFields, title, totalFields, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class FormTraceData {\n");
    sb.append("    action: ").append(toIndentedString(action)).append("\n");
    sb.append("    autoSkipIfKnown: ").append(toIndentedString(autoSkipIfKnown)).append("\n");
    sb.append("    description: ").append(toIndentedString(description)).append("\n");
    sb.append("    fields: ").append(toIndentedString(fields)).append("\n");
    sb.append("    skipButtonText: ").append(toIndentedString(skipButtonText)).append("\n");
    sb.append("    skipMethod: ").append(toIndentedString(skipMethod)).append("\n");
    sb.append("    skipped: ").append(toIndentedString(skipped)).append("\n");
    sb.append("    submitButtonText: ").append(toIndentedString(submitButtonText)).append("\n");
    sb.append("    submittedFields: ").append(toIndentedString(submittedFields)).append("\n");
    sb.append("    title: ").append(toIndentedString(title)).append("\n");
    sb.append("    totalFields: ").append(toIndentedString(totalFields)).append("\n");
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
    openapiFields = new HashSet<String>(Arrays.asList("action", "autoSkipIfKnown", "description", "fields", "skipButtonText", "skipMethod", "skipped", "submitButtonText", "submittedFields", "title", "totalFields"));

    // a set of required properties/fields (JSON key names)
    openapiRequiredFields = new HashSet<String>(0);
  }

  /**
   * Validates the JSON Element and throws an exception if issues found
   *
   * @param jsonElement JSON Element
   * @throws IOException if the JSON Element is invalid with respect to FormTraceData
   */
  public static void validateJsonElement(JsonElement jsonElement) throws IOException {
      if (jsonElement == null) {
        if (!FormTraceData.openapiRequiredFields.isEmpty()) { // has required fields but JSON element is null
          throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "The required field(s) %s in FormTraceData is not found in the empty JSON string", FormTraceData.openapiRequiredFields.toString()));
        }
      }
        JsonObject jsonObj = jsonElement.getAsJsonObject();
      if ((jsonObj.get("action") != null && !jsonObj.get("action").isJsonNull()) && !jsonObj.get("action").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `action` to be a primitive type in the JSON string but got `%s`", jsonObj.get("action").toString()));
      }
      if ((jsonObj.get("description") != null && !jsonObj.get("description").isJsonNull()) && !jsonObj.get("description").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `description` to be a primitive type in the JSON string but got `%s`", jsonObj.get("description").toString()));
      }
      if (jsonObj.get("fields") != null && !jsonObj.get("fields").isJsonNull()) {
        JsonArray jsonArrayfields = jsonObj.getAsJsonArray("fields");
        if (jsonArrayfields != null) {
          // ensure the json data is an array
          if (!jsonObj.get("fields").isJsonArray()) {
            throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `fields` to be an array in the JSON string but got `%s`", jsonObj.get("fields").toString()));
          }

          // validate the optional field `fields` (array)
          for (int i = 0; i < jsonArrayfields.size(); i++) {
            FormTraceDataField.validateJsonElement(jsonArrayfields.get(i));
          };
        }
      }
      if ((jsonObj.get("skipButtonText") != null && !jsonObj.get("skipButtonText").isJsonNull()) && !jsonObj.get("skipButtonText").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `skipButtonText` to be a primitive type in the JSON string but got `%s`", jsonObj.get("skipButtonText").toString()));
      }
      if ((jsonObj.get("skipMethod") != null && !jsonObj.get("skipMethod").isJsonNull()) && !jsonObj.get("skipMethod").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `skipMethod` to be a primitive type in the JSON string but got `%s`", jsonObj.get("skipMethod").toString()));
      }
      if ((jsonObj.get("submitButtonText") != null && !jsonObj.get("submitButtonText").isJsonNull()) && !jsonObj.get("submitButtonText").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `submitButtonText` to be a primitive type in the JSON string but got `%s`", jsonObj.get("submitButtonText").toString()));
      }
      if ((jsonObj.get("title") != null && !jsonObj.get("title").isJsonNull()) && !jsonObj.get("title").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `title` to be a primitive type in the JSON string but got `%s`", jsonObj.get("title").toString()));
      }
  }

  public static class CustomTypeAdapterFactory implements TypeAdapterFactory {
    @SuppressWarnings("unchecked")
    @Override
    public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> type) {
       if (!FormTraceData.class.isAssignableFrom(type.getRawType())) {
         return null; // this class only serializes 'FormTraceData' and its subtypes
       }
       final TypeAdapter<JsonElement> elementAdapter = gson.getAdapter(JsonElement.class);
       final TypeAdapter<FormTraceData> thisAdapter
                        = gson.getDelegateAdapter(this, TypeToken.get(FormTraceData.class));

       return (TypeAdapter<T>) new TypeAdapter<FormTraceData>() {
           @Override
           public void write(JsonWriter out, FormTraceData value) throws IOException {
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
           public FormTraceData read(JsonReader in) throws IOException {
             JsonElement jsonElement = elementAdapter.read(in);
             validateJsonElement(jsonElement);
             JsonObject jsonObj = jsonElement.getAsJsonObject();
             // store additional fields in the deserialized instance
             FormTraceData instance = thisAdapter.fromJsonTree(jsonObj);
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
   * Create an instance of FormTraceData given an JSON string
   *
   * @param jsonString JSON string
   * @return An instance of FormTraceData
   * @throws IOException if the JSON string is invalid with respect to FormTraceData
   */
  public static FormTraceData fromJson(String jsonString) throws IOException {
    return JSON.getGson().fromJson(jsonString, FormTraceData.class);
  }

  /**
   * Convert an instance of FormTraceData to an JSON string
   *
   * @return JSON string
   */
  public String toJson() {
    return JSON.getGson().toJson(this);
  }
}

