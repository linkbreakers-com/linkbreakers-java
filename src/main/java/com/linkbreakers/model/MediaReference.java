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
import com.linkbreakers.model.MediaReferenceType;
import java.io.IOException;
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
 * One place a media item is used. A media item&#39;s references are where it is used; none means it is not used anywhere.
 */
@javax.annotation.Generated(value = "org.openapitools.codegen.languages.JavaClientCodegen", comments = "Generator version: 7.21.0")
public class MediaReference {
  public static final String SERIALIZED_NAME_AGENT_ID = "agentId";
  @SerializedName(SERIALIZED_NAME_AGENT_ID)
  @javax.annotation.Nullable
  private String agentId;

  public static final String SERIALIZED_NAME_AGENT_KNOWLEDGE_ITEM_ID = "agentKnowledgeItemId";
  @SerializedName(SERIALIZED_NAME_AGENT_KNOWLEDGE_ITEM_ID)
  @javax.annotation.Nullable
  private String agentKnowledgeItemId;

  public static final String SERIALIZED_NAME_AGENT_NAME = "agentName";
  @SerializedName(SERIALIZED_NAME_AGENT_NAME)
  @javax.annotation.Nullable
  private String agentName;

  public static final String SERIALIZED_NAME_LINK_ID = "linkId";
  @SerializedName(SERIALIZED_NAME_LINK_ID)
  @javax.annotation.Nullable
  private String linkId;

  public static final String SERIALIZED_NAME_LINK_NAME = "linkName";
  @SerializedName(SERIALIZED_NAME_LINK_NAME)
  @javax.annotation.Nullable
  private String linkName;

  public static final String SERIALIZED_NAME_PAGE_THEME_TEMPLATE_ID = "pageThemeTemplateId";
  @SerializedName(SERIALIZED_NAME_PAGE_THEME_TEMPLATE_ID)
  @javax.annotation.Nullable
  private String pageThemeTemplateId;

  public static final String SERIALIZED_NAME_PAGE_THEME_TEMPLATE_NAME = "pageThemeTemplateName";
  @SerializedName(SERIALIZED_NAME_PAGE_THEME_TEMPLATE_NAME)
  @javax.annotation.Nullable
  private String pageThemeTemplateName;

  public static final String SERIALIZED_NAME_QRCODE_TEMPLATE_ID = "qrcodeTemplateId";
  @SerializedName(SERIALIZED_NAME_QRCODE_TEMPLATE_ID)
  @javax.annotation.Nullable
  private String qrcodeTemplateId;

  public static final String SERIALIZED_NAME_QRCODE_TEMPLATE_NAME = "qrcodeTemplateName";
  @SerializedName(SERIALIZED_NAME_QRCODE_TEMPLATE_NAME)
  @javax.annotation.Nullable
  private String qrcodeTemplateName;

  public static final String SERIALIZED_NAME_TYPE = "type";
  @SerializedName(SERIALIZED_NAME_TYPE)
  @javax.annotation.Nullable
  private MediaReferenceType type;

  public static final String SERIALIZED_NAME_WORKFLOW_STEP_ID = "workflowStepId";
  @SerializedName(SERIALIZED_NAME_WORKFLOW_STEP_ID)
  @javax.annotation.Nullable
  private String workflowStepId;

  public MediaReference() {
  }

  public MediaReference(
     String agentId, 
     String agentKnowledgeItemId, 
     String agentName, 
     String linkId, 
     String linkName, 
     String pageThemeTemplateId, 
     String pageThemeTemplateName, 
     String qrcodeTemplateId, 
     String qrcodeTemplateName, 
     MediaReferenceType type, 
     String workflowStepId
  ) {
    this();
    this.agentId = agentId;
    this.agentKnowledgeItemId = agentKnowledgeItemId;
    this.agentName = agentName;
    this.linkId = linkId;
    this.linkName = linkName;
    this.pageThemeTemplateId = pageThemeTemplateId;
    this.pageThemeTemplateName = pageThemeTemplateName;
    this.qrcodeTemplateId = qrcodeTemplateId;
    this.qrcodeTemplateName = qrcodeTemplateName;
    this.type = type;
    this.workflowStepId = workflowStepId;
  }

  /**
   * The agent that reads the media as knowledge (UUID). Set only for TYPE_AGENT_KNOWLEDGE.
   * @return agentId
   */
  @javax.annotation.Nullable
  public String getAgentId() {
    return agentId;
  }



  /**
   * The knowledge item that reads the media (UUID). Set with agentId.
   * @return agentKnowledgeItemId
   */
  @javax.annotation.Nullable
  public String getAgentKnowledgeItemId() {
    return agentKnowledgeItemId;
  }



  /**
   * The agent&#39;s name. Set with agentId.
   * @return agentName
   */
  @javax.annotation.Nullable
  public String getAgentName() {
    return agentName;
  }



  /**
   * The link that uses the media (UUID): the Open media step&#39;s or the step&#39;s link, a link whose page theme shows it, or a link whose QR code uses it as its logo. Empty when the use is not tied to a link, as for a template&#39;s own theme or QR code design.
   * @return linkId
   */
  @javax.annotation.Nullable
  public String getLinkId() {
    return linkId;
  }



  /**
   * The link&#39;s name, or its shortlink when it has no name. Empty when linkId is empty.
   * @return linkName
   */
  @javax.annotation.Nullable
  public String getLinkName() {
    return linkName;
  }



  /**
   * The page theme template whose theme shows the media (UUID). Set only for page theme uses that belong to a template rather than a link.
   * @return pageThemeTemplateId
   */
  @javax.annotation.Nullable
  public String getPageThemeTemplateId() {
    return pageThemeTemplateId;
  }



  /**
   * The page theme template&#39;s name. Set with pageThemeTemplateId.
   * @return pageThemeTemplateName
   */
  @javax.annotation.Nullable
  public String getPageThemeTemplateName() {
    return pageThemeTemplateName;
  }



  /**
   * The QR code template whose QR code design uses the media as its logo (UUID). Set only for TYPE_QR_CODE_LOGO uses that belong to a QR code template rather than a link.
   * @return qrcodeTemplateId
   */
  @javax.annotation.Nullable
  public String getQrcodeTemplateId() {
    return qrcodeTemplateId;
  }



  /**
   * The QR code template&#39;s name. Set with qrcodeTemplateId.
   * @return qrcodeTemplateName
   */
  @javax.annotation.Nullable
  public String getQrcodeTemplateName() {
    return qrcodeTemplateName;
  }



  /**
   * Get type
   * @return type
   */
  @javax.annotation.Nullable
  public MediaReferenceType getType() {
    return type;
  }



  /**
   * The workflow step using the media (UUID): the Open media step handing it out, or the step showing it as its own badge or cover. Set only for TYPE_OPEN_MEDIA_STEP, TYPE_STEP_BADGE and TYPE_STEP_COVER.
   * @return workflowStepId
   */
  @javax.annotation.Nullable
  public String getWorkflowStepId() {
    return workflowStepId;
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
   * @return the MediaReference instance itself
   */
  public MediaReference putAdditionalProperty(String key, Object value) {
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
    MediaReference mediaReference = (MediaReference) o;
    return Objects.equals(this.agentId, mediaReference.agentId) &&
        Objects.equals(this.agentKnowledgeItemId, mediaReference.agentKnowledgeItemId) &&
        Objects.equals(this.agentName, mediaReference.agentName) &&
        Objects.equals(this.linkId, mediaReference.linkId) &&
        Objects.equals(this.linkName, mediaReference.linkName) &&
        Objects.equals(this.pageThemeTemplateId, mediaReference.pageThemeTemplateId) &&
        Objects.equals(this.pageThemeTemplateName, mediaReference.pageThemeTemplateName) &&
        Objects.equals(this.qrcodeTemplateId, mediaReference.qrcodeTemplateId) &&
        Objects.equals(this.qrcodeTemplateName, mediaReference.qrcodeTemplateName) &&
        Objects.equals(this.type, mediaReference.type) &&
        Objects.equals(this.workflowStepId, mediaReference.workflowStepId)&&
        Objects.equals(this.additionalProperties, mediaReference.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(agentId, agentKnowledgeItemId, agentName, linkId, linkName, pageThemeTemplateId, pageThemeTemplateName, qrcodeTemplateId, qrcodeTemplateName, type, workflowStepId, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class MediaReference {\n");
    sb.append("    agentId: ").append(toIndentedString(agentId)).append("\n");
    sb.append("    agentKnowledgeItemId: ").append(toIndentedString(agentKnowledgeItemId)).append("\n");
    sb.append("    agentName: ").append(toIndentedString(agentName)).append("\n");
    sb.append("    linkId: ").append(toIndentedString(linkId)).append("\n");
    sb.append("    linkName: ").append(toIndentedString(linkName)).append("\n");
    sb.append("    pageThemeTemplateId: ").append(toIndentedString(pageThemeTemplateId)).append("\n");
    sb.append("    pageThemeTemplateName: ").append(toIndentedString(pageThemeTemplateName)).append("\n");
    sb.append("    qrcodeTemplateId: ").append(toIndentedString(qrcodeTemplateId)).append("\n");
    sb.append("    qrcodeTemplateName: ").append(toIndentedString(qrcodeTemplateName)).append("\n");
    sb.append("    type: ").append(toIndentedString(type)).append("\n");
    sb.append("    workflowStepId: ").append(toIndentedString(workflowStepId)).append("\n");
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
    openapiFields = new HashSet<String>(Arrays.asList("agentId", "agentKnowledgeItemId", "agentName", "linkId", "linkName", "pageThemeTemplateId", "pageThemeTemplateName", "qrcodeTemplateId", "qrcodeTemplateName", "type", "workflowStepId"));

    // a set of required properties/fields (JSON key names)
    openapiRequiredFields = new HashSet<String>(0);
  }

  /**
   * Validates the JSON Element and throws an exception if issues found
   *
   * @param jsonElement JSON Element
   * @throws IOException if the JSON Element is invalid with respect to MediaReference
   */
  public static void validateJsonElement(JsonElement jsonElement) throws IOException {
      if (jsonElement == null) {
        if (!MediaReference.openapiRequiredFields.isEmpty()) { // has required fields but JSON element is null
          throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "The required field(s) %s in MediaReference is not found in the empty JSON string", MediaReference.openapiRequiredFields.toString()));
        }
      }
        JsonObject jsonObj = jsonElement.getAsJsonObject();
      if ((jsonObj.get("agentId") != null && !jsonObj.get("agentId").isJsonNull()) && !jsonObj.get("agentId").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `agentId` to be a primitive type in the JSON string but got `%s`", jsonObj.get("agentId").toString()));
      }
      if ((jsonObj.get("agentKnowledgeItemId") != null && !jsonObj.get("agentKnowledgeItemId").isJsonNull()) && !jsonObj.get("agentKnowledgeItemId").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `agentKnowledgeItemId` to be a primitive type in the JSON string but got `%s`", jsonObj.get("agentKnowledgeItemId").toString()));
      }
      if ((jsonObj.get("agentName") != null && !jsonObj.get("agentName").isJsonNull()) && !jsonObj.get("agentName").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `agentName` to be a primitive type in the JSON string but got `%s`", jsonObj.get("agentName").toString()));
      }
      if ((jsonObj.get("linkId") != null && !jsonObj.get("linkId").isJsonNull()) && !jsonObj.get("linkId").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `linkId` to be a primitive type in the JSON string but got `%s`", jsonObj.get("linkId").toString()));
      }
      if ((jsonObj.get("linkName") != null && !jsonObj.get("linkName").isJsonNull()) && !jsonObj.get("linkName").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `linkName` to be a primitive type in the JSON string but got `%s`", jsonObj.get("linkName").toString()));
      }
      if ((jsonObj.get("pageThemeTemplateId") != null && !jsonObj.get("pageThemeTemplateId").isJsonNull()) && !jsonObj.get("pageThemeTemplateId").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `pageThemeTemplateId` to be a primitive type in the JSON string but got `%s`", jsonObj.get("pageThemeTemplateId").toString()));
      }
      if ((jsonObj.get("pageThemeTemplateName") != null && !jsonObj.get("pageThemeTemplateName").isJsonNull()) && !jsonObj.get("pageThemeTemplateName").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `pageThemeTemplateName` to be a primitive type in the JSON string but got `%s`", jsonObj.get("pageThemeTemplateName").toString()));
      }
      if ((jsonObj.get("qrcodeTemplateId") != null && !jsonObj.get("qrcodeTemplateId").isJsonNull()) && !jsonObj.get("qrcodeTemplateId").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `qrcodeTemplateId` to be a primitive type in the JSON string but got `%s`", jsonObj.get("qrcodeTemplateId").toString()));
      }
      if ((jsonObj.get("qrcodeTemplateName") != null && !jsonObj.get("qrcodeTemplateName").isJsonNull()) && !jsonObj.get("qrcodeTemplateName").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `qrcodeTemplateName` to be a primitive type in the JSON string but got `%s`", jsonObj.get("qrcodeTemplateName").toString()));
      }
      // validate the optional field `type`
      if (jsonObj.get("type") != null && !jsonObj.get("type").isJsonNull()) {
        MediaReferenceType.validateJsonElement(jsonObj.get("type"));
      }
      if ((jsonObj.get("workflowStepId") != null && !jsonObj.get("workflowStepId").isJsonNull()) && !jsonObj.get("workflowStepId").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `workflowStepId` to be a primitive type in the JSON string but got `%s`", jsonObj.get("workflowStepId").toString()));
      }
  }

  public static class CustomTypeAdapterFactory implements TypeAdapterFactory {
    @SuppressWarnings("unchecked")
    @Override
    public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> type) {
       if (!MediaReference.class.isAssignableFrom(type.getRawType())) {
         return null; // this class only serializes 'MediaReference' and its subtypes
       }
       final TypeAdapter<JsonElement> elementAdapter = gson.getAdapter(JsonElement.class);
       final TypeAdapter<MediaReference> thisAdapter
                        = gson.getDelegateAdapter(this, TypeToken.get(MediaReference.class));

       return (TypeAdapter<T>) new TypeAdapter<MediaReference>() {
           @Override
           public void write(JsonWriter out, MediaReference value) throws IOException {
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
           public MediaReference read(JsonReader in) throws IOException {
             JsonElement jsonElement = elementAdapter.read(in);
             validateJsonElement(jsonElement);
             JsonObject jsonObj = jsonElement.getAsJsonObject();
             // store additional fields in the deserialized instance
             MediaReference instance = thisAdapter.fromJsonTree(jsonObj);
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
   * Create an instance of MediaReference given an JSON string
   *
   * @param jsonString JSON string
   * @return An instance of MediaReference
   * @throws IOException if the JSON string is invalid with respect to MediaReference
   */
  public static MediaReference fromJson(String jsonString) throws IOException {
    return JSON.getGson().fromJson(jsonString, MediaReference.class);
  }

  /**
   * Convert an instance of MediaReference to an JSON string
   *
   * @return JSON string
   */
  public String toJson() {
    return JSON.getGson().toJson(this);
  }
}

