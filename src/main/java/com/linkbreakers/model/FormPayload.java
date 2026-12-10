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
import com.linkbreakers.model.FormField;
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
 * FormPayload
 */
@javax.annotation.Generated(value = "org.openapitools.codegen.languages.JavaClientCodegen", comments = "Generator version: 7.21.0")
public class FormPayload {
  public static final String SERIALIZED_NAME_AUTO_SKIP_IF_KNOWN = "autoSkipIfKnown";
  @SerializedName(SERIALIZED_NAME_AUTO_SKIP_IF_KNOWN)
  @javax.annotation.Nullable
  private Boolean autoSkipIfKnown;

  public static final String SERIALIZED_NAME_FORM_DESCRIPTION = "formDescription";
  @SerializedName(SERIALIZED_NAME_FORM_DESCRIPTION)
  @javax.annotation.Nullable
  private String formDescription;

  public static final String SERIALIZED_NAME_FORM_FIELDS = "formFields";
  @SerializedName(SERIALIZED_NAME_FORM_FIELDS)
  @javax.annotation.Nullable
  private List<FormField> formFields = new ArrayList<>();

  public static final String SERIALIZED_NAME_FORM_TITLE = "formTitle";
  @SerializedName(SERIALIZED_NAME_FORM_TITLE)
  @javax.annotation.Nullable
  private String formTitle;

  public static final String SERIALIZED_NAME_SKIP_BUTTON_TEXT = "skipButtonText";
  @SerializedName(SERIALIZED_NAME_SKIP_BUTTON_TEXT)
  @javax.annotation.Nullable
  private String skipButtonText;

  public static final String SERIALIZED_NAME_SKIP_FORM = "skipForm";
  @SerializedName(SERIALIZED_NAME_SKIP_FORM)
  @javax.annotation.Nullable
  private Boolean skipForm;

  public static final String SERIALIZED_NAME_SUBMIT_BUTTON_TEXT = "submitButtonText";
  @SerializedName(SERIALIZED_NAME_SUBMIT_BUTTON_TEXT)
  @javax.annotation.Nullable
  private String submitButtonText;

  public FormPayload() {
  }

  public FormPayload autoSkipIfKnown(@javax.annotation.Nullable Boolean autoSkipIfKnown) {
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


  public FormPayload formDescription(@javax.annotation.Nullable String formDescription) {
    this.formDescription = formDescription;
    return this;
  }

  /**
   * Get formDescription
   * @return formDescription
   */
  @javax.annotation.Nullable
  public String getFormDescription() {
    return formDescription;
  }

  public void setFormDescription(@javax.annotation.Nullable String formDescription) {
    this.formDescription = formDescription;
  }


  public FormPayload formFields(@javax.annotation.Nullable List<FormField> formFields) {
    this.formFields = formFields;
    return this;
  }

  public FormPayload addFormFieldsItem(FormField formFieldsItem) {
    if (this.formFields == null) {
      this.formFields = new ArrayList<>();
    }
    this.formFields.add(formFieldsItem);
    return this;
  }

  /**
   * Get formFields
   * @return formFields
   */
  @javax.annotation.Nullable
  public List<FormField> getFormFields() {
    return formFields;
  }

  public void setFormFields(@javax.annotation.Nullable List<FormField> formFields) {
    this.formFields = formFields;
  }


  public FormPayload formTitle(@javax.annotation.Nullable String formTitle) {
    this.formTitle = formTitle;
    return this;
  }

  /**
   * Get formTitle
   * @return formTitle
   */
  @javax.annotation.Nullable
  public String getFormTitle() {
    return formTitle;
  }

  public void setFormTitle(@javax.annotation.Nullable String formTitle) {
    this.formTitle = formTitle;
  }


  public FormPayload skipButtonText(@javax.annotation.Nullable String skipButtonText) {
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


  public FormPayload skipForm(@javax.annotation.Nullable Boolean skipForm) {
    this.skipForm = skipForm;
    return this;
  }

  /**
   * Get skipForm
   * @return skipForm
   */
  @javax.annotation.Nullable
  public Boolean getSkipForm() {
    return skipForm;
  }

  public void setSkipForm(@javax.annotation.Nullable Boolean skipForm) {
    this.skipForm = skipForm;
  }


  public FormPayload submitButtonText(@javax.annotation.Nullable String submitButtonText) {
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
   * @return the FormPayload instance itself
   */
  public FormPayload putAdditionalProperty(String key, Object value) {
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
    FormPayload formPayload = (FormPayload) o;
    return Objects.equals(this.autoSkipIfKnown, formPayload.autoSkipIfKnown) &&
        Objects.equals(this.formDescription, formPayload.formDescription) &&
        Objects.equals(this.formFields, formPayload.formFields) &&
        Objects.equals(this.formTitle, formPayload.formTitle) &&
        Objects.equals(this.skipButtonText, formPayload.skipButtonText) &&
        Objects.equals(this.skipForm, formPayload.skipForm) &&
        Objects.equals(this.submitButtonText, formPayload.submitButtonText)&&
        Objects.equals(this.additionalProperties, formPayload.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(autoSkipIfKnown, formDescription, formFields, formTitle, skipButtonText, skipForm, submitButtonText, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class FormPayload {\n");
    sb.append("    autoSkipIfKnown: ").append(toIndentedString(autoSkipIfKnown)).append("\n");
    sb.append("    formDescription: ").append(toIndentedString(formDescription)).append("\n");
    sb.append("    formFields: ").append(toIndentedString(formFields)).append("\n");
    sb.append("    formTitle: ").append(toIndentedString(formTitle)).append("\n");
    sb.append("    skipButtonText: ").append(toIndentedString(skipButtonText)).append("\n");
    sb.append("    skipForm: ").append(toIndentedString(skipForm)).append("\n");
    sb.append("    submitButtonText: ").append(toIndentedString(submitButtonText)).append("\n");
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
    openapiFields = new HashSet<String>(Arrays.asList("autoSkipIfKnown", "formDescription", "formFields", "formTitle", "skipButtonText", "skipForm", "submitButtonText"));

    // a set of required properties/fields (JSON key names)
    openapiRequiredFields = new HashSet<String>(0);
  }

  /**
   * Validates the JSON Element and throws an exception if issues found
   *
   * @param jsonElement JSON Element
   * @throws IOException if the JSON Element is invalid with respect to FormPayload
   */
  public static void validateJsonElement(JsonElement jsonElement) throws IOException {
      if (jsonElement == null) {
        if (!FormPayload.openapiRequiredFields.isEmpty()) { // has required fields but JSON element is null
          throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "The required field(s) %s in FormPayload is not found in the empty JSON string", FormPayload.openapiRequiredFields.toString()));
        }
      }
        JsonObject jsonObj = jsonElement.getAsJsonObject();
      if ((jsonObj.get("formDescription") != null && !jsonObj.get("formDescription").isJsonNull()) && !jsonObj.get("formDescription").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `formDescription` to be a primitive type in the JSON string but got `%s`", jsonObj.get("formDescription").toString()));
      }
      if (jsonObj.get("formFields") != null && !jsonObj.get("formFields").isJsonNull()) {
        JsonArray jsonArrayformFields = jsonObj.getAsJsonArray("formFields");
        if (jsonArrayformFields != null) {
          // ensure the json data is an array
          if (!jsonObj.get("formFields").isJsonArray()) {
            throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `formFields` to be an array in the JSON string but got `%s`", jsonObj.get("formFields").toString()));
          }

          // validate the optional field `formFields` (array)
          for (int i = 0; i < jsonArrayformFields.size(); i++) {
            FormField.validateJsonElement(jsonArrayformFields.get(i));
          };
        }
      }
      if ((jsonObj.get("formTitle") != null && !jsonObj.get("formTitle").isJsonNull()) && !jsonObj.get("formTitle").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `formTitle` to be a primitive type in the JSON string but got `%s`", jsonObj.get("formTitle").toString()));
      }
      if ((jsonObj.get("skipButtonText") != null && !jsonObj.get("skipButtonText").isJsonNull()) && !jsonObj.get("skipButtonText").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `skipButtonText` to be a primitive type in the JSON string but got `%s`", jsonObj.get("skipButtonText").toString()));
      }
      if ((jsonObj.get("submitButtonText") != null && !jsonObj.get("submitButtonText").isJsonNull()) && !jsonObj.get("submitButtonText").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `submitButtonText` to be a primitive type in the JSON string but got `%s`", jsonObj.get("submitButtonText").toString()));
      }
  }

  public static class CustomTypeAdapterFactory implements TypeAdapterFactory {
    @SuppressWarnings("unchecked")
    @Override
    public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> type) {
       if (!FormPayload.class.isAssignableFrom(type.getRawType())) {
         return null; // this class only serializes 'FormPayload' and its subtypes
       }
       final TypeAdapter<JsonElement> elementAdapter = gson.getAdapter(JsonElement.class);
       final TypeAdapter<FormPayload> thisAdapter
                        = gson.getDelegateAdapter(this, TypeToken.get(FormPayload.class));

       return (TypeAdapter<T>) new TypeAdapter<FormPayload>() {
           @Override
           public void write(JsonWriter out, FormPayload value) throws IOException {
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
           public FormPayload read(JsonReader in) throws IOException {
             JsonElement jsonElement = elementAdapter.read(in);
             validateJsonElement(jsonElement);
             JsonObject jsonObj = jsonElement.getAsJsonObject();
             // store additional fields in the deserialized instance
             FormPayload instance = thisAdapter.fromJsonTree(jsonObj);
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
   * Create an instance of FormPayload given an JSON string
   *
   * @param jsonString JSON string
   * @return An instance of FormPayload
   * @throws IOException if the JSON string is invalid with respect to FormPayload
   */
  public static FormPayload fromJson(String jsonString) throws IOException {
    return JSON.getGson().fromJson(jsonString, FormPayload.class);
  }

  /**
   * Convert an instance of FormPayload to an JSON string
   *
   * @return JSON string
   */
  public String toJson() {
    return JSON.getGson().toJson(this);
  }
}

