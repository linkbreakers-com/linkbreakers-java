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
import com.linkbreakers.model.FormReadiness;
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
 * A form of a connected tool found behind a link.
 */
@javax.annotation.Generated(value = "org.openapitools.codegen.languages.JavaClientCodegen", comments = "Generator version: 7.21.0")
public class DetectedToolForm {
  public static final String SERIALIZED_NAME_CHECKED_AT = "checkedAt";
  @SerializedName(SERIALIZED_NAME_CHECKED_AT)
  @javax.annotation.Nullable
  private OffsetDateTime checkedAt;

  public static final String SERIALIZED_NAME_CHOSEN = "chosen";
  @SerializedName(SERIALIZED_NAME_CHOSEN)
  @javax.annotation.Nullable
  private Boolean chosen;

  public static final String SERIALIZED_NAME_CUSTOMER_STEP = "customerStep";
  @SerializedName(SERIALIZED_NAME_CUSTOMER_STEP)
  @javax.annotation.Nullable
  private String customerStep;

  public static final String SERIALIZED_NAME_FORM_ID = "formId";
  @SerializedName(SERIALIZED_NAME_FORM_ID)
  @javax.annotation.Nullable
  private String formId;

  public static final String SERIALIZED_NAME_FORM_URL = "formUrl";
  @SerializedName(SERIALIZED_NAME_FORM_URL)
  @javax.annotation.Nullable
  private String formUrl;

  public static final String SERIALIZED_NAME_LAST_ERROR = "lastError";
  @SerializedName(SERIALIZED_NAME_LAST_ERROR)
  @javax.annotation.Nullable
  private String lastError;

  public static final String SERIALIZED_NAME_LINK_ID = "linkId";
  @SerializedName(SERIALIZED_NAME_LINK_ID)
  @javax.annotation.Nullable
  private String linkId;

  public static final String SERIALIZED_NAME_LINK_NAME = "linkName";
  @SerializedName(SERIALIZED_NAME_LINK_NAME)
  @javax.annotation.Nullable
  private String linkName;

  public static final String SERIALIZED_NAME_READINESS = "readiness";
  @SerializedName(SERIALIZED_NAME_READINESS)
  @javax.annotation.Nullable
  private FormReadiness readiness;

  public static final String SERIALIZED_NAME_SHARED = "shared";
  @SerializedName(SERIALIZED_NAME_SHARED)
  @javax.annotation.Nullable
  private Boolean shared;

  public DetectedToolForm() {
  }

  public DetectedToolForm checkedAt(@javax.annotation.Nullable OffsetDateTime checkedAt) {
    this.checkedAt = checkedAt;
    return this;
  }

  /**
   * When the form was last checked.
   * @return checkedAt
   */
  @javax.annotation.Nullable
  public OffsetDateTime getCheckedAt() {
    return checkedAt;
  }

  public void setCheckedAt(@javax.annotation.Nullable OffsetDateTime checkedAt) {
    this.checkedAt = checkedAt;
  }


  public DetectedToolForm chosen(@javax.annotation.Nullable Boolean chosen) {
    this.chosen = chosen;
    return this;
  }

  /**
   * Google Forms only: this link gets the responses of a shared form.
   * @return chosen
   */
  @javax.annotation.Nullable
  public Boolean getChosen() {
    return chosen;
  }

  public void setChosen(@javax.annotation.Nullable Boolean chosen) {
    this.chosen = chosen;
  }


  public DetectedToolForm customerStep(@javax.annotation.Nullable String customerStep) {
    this.customerStep = customerStep;
    return this;
  }

  /**
   * What the customer must still do in the tool, when something is missing.
   * @return customerStep
   */
  @javax.annotation.Nullable
  public String getCustomerStep() {
    return customerStep;
  }

  public void setCustomerStep(@javax.annotation.Nullable String customerStep) {
    this.customerStep = customerStep;
  }


  public DetectedToolForm formId(@javax.annotation.Nullable String formId) {
    this.formId = formId;
    return this;
  }

  /**
   * The form&#39;s ID at the tool.
   * @return formId
   */
  @javax.annotation.Nullable
  public String getFormId() {
    return formId;
  }

  public void setFormId(@javax.annotation.Nullable String formId) {
    this.formId = formId;
  }


  public DetectedToolForm formUrl(@javax.annotation.Nullable String formUrl) {
    this.formUrl = formUrl;
    return this;
  }

  /**
   * The address the link opens.
   * @return formUrl
   */
  @javax.annotation.Nullable
  public String getFormUrl() {
    return formUrl;
  }

  public void setFormUrl(@javax.annotation.Nullable String formUrl) {
    this.formUrl = formUrl;
  }


  public DetectedToolForm lastError(@javax.annotation.Nullable String lastError) {
    this.lastError = lastError;
    return this;
  }

  /**
   * The tool&#39;s answer when it refused a call.
   * @return lastError
   */
  @javax.annotation.Nullable
  public String getLastError() {
    return lastError;
  }

  public void setLastError(@javax.annotation.Nullable String lastError) {
    this.lastError = lastError;
  }


  public DetectedToolForm linkId(@javax.annotation.Nullable String linkId) {
    this.linkId = linkId;
    return this;
  }

  /**
   * The link that opens the form.
   * @return linkId
   */
  @javax.annotation.Nullable
  public String getLinkId() {
    return linkId;
  }

  public void setLinkId(@javax.annotation.Nullable String linkId) {
    this.linkId = linkId;
  }


  public DetectedToolForm linkName(@javax.annotation.Nullable String linkName) {
    this.linkName = linkName;
    return this;
  }

  /**
   * Get linkName
   * @return linkName
   */
  @javax.annotation.Nullable
  public String getLinkName() {
    return linkName;
  }

  public void setLinkName(@javax.annotation.Nullable String linkName) {
    this.linkName = linkName;
  }


  public DetectedToolForm readiness(@javax.annotation.Nullable FormReadiness readiness) {
    this.readiness = readiness;
    return this;
  }

  /**
   * Whether the form will match its responses to visits.
   * @return readiness
   */
  @javax.annotation.Nullable
  public FormReadiness getReadiness() {
    return readiness;
  }

  public void setReadiness(@javax.annotation.Nullable FormReadiness readiness) {
    this.readiness = readiness;
  }


  public DetectedToolForm shared(@javax.annotation.Nullable Boolean shared) {
    this.shared = shared;
    return this;
  }

  /**
   * Google Forms only: the same form is behind several links. Google cannot always tell which link a response came from, so its responses go to the chosen one.
   * @return shared
   */
  @javax.annotation.Nullable
  public Boolean getShared() {
    return shared;
  }

  public void setShared(@javax.annotation.Nullable Boolean shared) {
    this.shared = shared;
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
   * @return the DetectedToolForm instance itself
   */
  public DetectedToolForm putAdditionalProperty(String key, Object value) {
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
    DetectedToolForm detectedToolForm = (DetectedToolForm) o;
    return Objects.equals(this.checkedAt, detectedToolForm.checkedAt) &&
        Objects.equals(this.chosen, detectedToolForm.chosen) &&
        Objects.equals(this.customerStep, detectedToolForm.customerStep) &&
        Objects.equals(this.formId, detectedToolForm.formId) &&
        Objects.equals(this.formUrl, detectedToolForm.formUrl) &&
        Objects.equals(this.lastError, detectedToolForm.lastError) &&
        Objects.equals(this.linkId, detectedToolForm.linkId) &&
        Objects.equals(this.linkName, detectedToolForm.linkName) &&
        Objects.equals(this.readiness, detectedToolForm.readiness) &&
        Objects.equals(this.shared, detectedToolForm.shared)&&
        Objects.equals(this.additionalProperties, detectedToolForm.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(checkedAt, chosen, customerStep, formId, formUrl, lastError, linkId, linkName, readiness, shared, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class DetectedToolForm {\n");
    sb.append("    checkedAt: ").append(toIndentedString(checkedAt)).append("\n");
    sb.append("    chosen: ").append(toIndentedString(chosen)).append("\n");
    sb.append("    customerStep: ").append(toIndentedString(customerStep)).append("\n");
    sb.append("    formId: ").append(toIndentedString(formId)).append("\n");
    sb.append("    formUrl: ").append(toIndentedString(formUrl)).append("\n");
    sb.append("    lastError: ").append(toIndentedString(lastError)).append("\n");
    sb.append("    linkId: ").append(toIndentedString(linkId)).append("\n");
    sb.append("    linkName: ").append(toIndentedString(linkName)).append("\n");
    sb.append("    readiness: ").append(toIndentedString(readiness)).append("\n");
    sb.append("    shared: ").append(toIndentedString(shared)).append("\n");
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
    openapiFields = new HashSet<String>(Arrays.asList("checkedAt", "chosen", "customerStep", "formId", "formUrl", "lastError", "linkId", "linkName", "readiness", "shared"));

    // a set of required properties/fields (JSON key names)
    openapiRequiredFields = new HashSet<String>(0);
  }

  /**
   * Validates the JSON Element and throws an exception if issues found
   *
   * @param jsonElement JSON Element
   * @throws IOException if the JSON Element is invalid with respect to DetectedToolForm
   */
  public static void validateJsonElement(JsonElement jsonElement) throws IOException {
      if (jsonElement == null) {
        if (!DetectedToolForm.openapiRequiredFields.isEmpty()) { // has required fields but JSON element is null
          throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "The required field(s) %s in DetectedToolForm is not found in the empty JSON string", DetectedToolForm.openapiRequiredFields.toString()));
        }
      }
        JsonObject jsonObj = jsonElement.getAsJsonObject();
      if ((jsonObj.get("customerStep") != null && !jsonObj.get("customerStep").isJsonNull()) && !jsonObj.get("customerStep").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `customerStep` to be a primitive type in the JSON string but got `%s`", jsonObj.get("customerStep").toString()));
      }
      if ((jsonObj.get("formId") != null && !jsonObj.get("formId").isJsonNull()) && !jsonObj.get("formId").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `formId` to be a primitive type in the JSON string but got `%s`", jsonObj.get("formId").toString()));
      }
      if ((jsonObj.get("formUrl") != null && !jsonObj.get("formUrl").isJsonNull()) && !jsonObj.get("formUrl").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `formUrl` to be a primitive type in the JSON string but got `%s`", jsonObj.get("formUrl").toString()));
      }
      if ((jsonObj.get("lastError") != null && !jsonObj.get("lastError").isJsonNull()) && !jsonObj.get("lastError").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `lastError` to be a primitive type in the JSON string but got `%s`", jsonObj.get("lastError").toString()));
      }
      if ((jsonObj.get("linkId") != null && !jsonObj.get("linkId").isJsonNull()) && !jsonObj.get("linkId").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `linkId` to be a primitive type in the JSON string but got `%s`", jsonObj.get("linkId").toString()));
      }
      if ((jsonObj.get("linkName") != null && !jsonObj.get("linkName").isJsonNull()) && !jsonObj.get("linkName").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `linkName` to be a primitive type in the JSON string but got `%s`", jsonObj.get("linkName").toString()));
      }
      // validate the optional field `readiness`
      if (jsonObj.get("readiness") != null && !jsonObj.get("readiness").isJsonNull()) {
        FormReadiness.validateJsonElement(jsonObj.get("readiness"));
      }
  }

  public static class CustomTypeAdapterFactory implements TypeAdapterFactory {
    @SuppressWarnings("unchecked")
    @Override
    public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> type) {
       if (!DetectedToolForm.class.isAssignableFrom(type.getRawType())) {
         return null; // this class only serializes 'DetectedToolForm' and its subtypes
       }
       final TypeAdapter<JsonElement> elementAdapter = gson.getAdapter(JsonElement.class);
       final TypeAdapter<DetectedToolForm> thisAdapter
                        = gson.getDelegateAdapter(this, TypeToken.get(DetectedToolForm.class));

       return (TypeAdapter<T>) new TypeAdapter<DetectedToolForm>() {
           @Override
           public void write(JsonWriter out, DetectedToolForm value) throws IOException {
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
           public DetectedToolForm read(JsonReader in) throws IOException {
             JsonElement jsonElement = elementAdapter.read(in);
             validateJsonElement(jsonElement);
             JsonObject jsonObj = jsonElement.getAsJsonObject();
             // store additional fields in the deserialized instance
             DetectedToolForm instance = thisAdapter.fromJsonTree(jsonObj);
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
   * Create an instance of DetectedToolForm given an JSON string
   *
   * @param jsonString JSON string
   * @return An instance of DetectedToolForm
   * @throws IOException if the JSON string is invalid with respect to DetectedToolForm
   */
  public static DetectedToolForm fromJson(String jsonString) throws IOException {
    return JSON.getGson().fromJson(jsonString, DetectedToolForm.class);
  }

  /**
   * Convert an instance of DetectedToolForm to an JSON string
   *
   * @return JSON string
   */
  public String toJson() {
    return JSON.getGson().toJson(this);
  }
}

