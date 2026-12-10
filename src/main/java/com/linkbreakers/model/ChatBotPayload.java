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
import com.linkbreakers.model.ChatBotObjective;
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
 * ChatBotPayload
 */
@javax.annotation.Generated(value = "org.openapitools.codegen.languages.JavaClientCodegen", comments = "Generator version: 7.21.0")
public class ChatBotPayload {
  public static final String SERIALIZED_NAME_AGENT_ID = "agentId";
  @SerializedName(SERIALIZED_NAME_AGENT_ID)
  @javax.annotation.Nullable
  private String agentId;

  public static final String SERIALIZED_NAME_ELSE_NEXT_STEP_ID = "elseNextStepId";
  @SerializedName(SERIALIZED_NAME_ELSE_NEXT_STEP_ID)
  @javax.annotation.Nullable
  private String elseNextStepId;

  public static final String SERIALIZED_NAME_MAX_EXCHANGES = "maxExchanges";
  @SerializedName(SERIALIZED_NAME_MAX_EXCHANGES)
  @javax.annotation.Nullable
  private Integer maxExchanges;

  public static final String SERIALIZED_NAME_NEXT_STEP_ID = "nextStepId";
  @SerializedName(SERIALIZED_NAME_NEXT_STEP_ID)
  @javax.annotation.Nullable
  private String nextStepId;

  public static final String SERIALIZED_NAME_OBJECTIVES = "objectives";
  @SerializedName(SERIALIZED_NAME_OBJECTIVES)
  @javax.annotation.Nullable
  private List<ChatBotObjective> objectives = new ArrayList<>();

  public static final String SERIALIZED_NAME_OPENING_MESSAGE = "openingMessage";
  @SerializedName(SERIALIZED_NAME_OPENING_MESSAGE)
  @javax.annotation.Nullable
  private String openingMessage;

  public static final String SERIALIZED_NAME_SKIP_ENABLED = "skipEnabled";
  @SerializedName(SERIALIZED_NAME_SKIP_ENABLED)
  @javax.annotation.Nullable
  private Boolean skipEnabled;

  public static final String SERIALIZED_NAME_SKIP_LABEL = "skipLabel";
  @SerializedName(SERIALIZED_NAME_SKIP_LABEL)
  @javax.annotation.Nullable
  private String skipLabel;

  public static final String SERIALIZED_NAME_SKIP_WHEN_KNOWN = "skipWhenKnown";
  @SerializedName(SERIALIZED_NAME_SKIP_WHEN_KNOWN)
  @javax.annotation.Nullable
  private Boolean skipWhenKnown;

  public ChatBotPayload() {
  }

  public ChatBotPayload agentId(@javax.annotation.Nullable String agentId) {
    this.agentId = agentId;
    return this;
  }

  /**
   * Get agentId
   * @return agentId
   */
  @javax.annotation.Nullable
  public String getAgentId() {
    return agentId;
  }

  public void setAgentId(@javax.annotation.Nullable String agentId) {
    this.agentId = agentId;
  }


  public ChatBotPayload elseNextStepId(@javax.annotation.Nullable String elseNextStepId) {
    this.elseNextStepId = elseNextStepId;
    return this;
  }

  /**
   * Step the visitor goes to when the chat ends without them (\&quot;else\&quot; branch). Unset follows the \&quot;completed\&quot; branch.
   * @return elseNextStepId
   */
  @javax.annotation.Nullable
  public String getElseNextStepId() {
    return elseNextStepId;
  }

  public void setElseNextStepId(@javax.annotation.Nullable String elseNextStepId) {
    this.elseNextStepId = elseNextStepId;
  }


  public ChatBotPayload maxExchanges(@javax.annotation.Nullable Integer maxExchanges) {
    this.maxExchanges = maxExchanges;
    return this;
  }

  /**
   * Most messages the visitor can send before the step moves on. Defaults to 15.
   * @return maxExchanges
   */
  @javax.annotation.Nullable
  public Integer getMaxExchanges() {
    return maxExchanges;
  }

  public void setMaxExchanges(@javax.annotation.Nullable Integer maxExchanges) {
    this.maxExchanges = maxExchanges;
  }


  public ChatBotPayload nextStepId(@javax.annotation.Nullable String nextStepId) {
    this.nextStepId = nextStepId;
    return this;
  }

  /**
   * Get nextStepId
   * @return nextStepId
   */
  @javax.annotation.Nullable
  public String getNextStepId() {
    return nextStepId;
  }

  public void setNextStepId(@javax.annotation.Nullable String nextStepId) {
    this.nextStepId = nextStepId;
  }


  public ChatBotPayload objectives(@javax.annotation.Nullable List<ChatBotObjective> objectives) {
    this.objectives = objectives;
    return this;
  }

  public ChatBotPayload addObjectivesItem(ChatBotObjective objectivesItem) {
    if (this.objectives == null) {
      this.objectives = new ArrayList<>();
    }
    this.objectives.add(objectivesItem);
    return this;
  }

  /**
   * Get objectives
   * @return objectives
   */
  @javax.annotation.Nullable
  public List<ChatBotObjective> getObjectives() {
    return objectives;
  }

  public void setObjectives(@javax.annotation.Nullable List<ChatBotObjective> objectives) {
    this.objectives = objectives;
  }


  public ChatBotPayload openingMessage(@javax.annotation.Nullable String openingMessage) {
    this.openingMessage = openingMessage;
    return this;
  }

  /**
   * First message the agent sends. Empty lets the agent greet the visitor itself.
   * @return openingMessage
   */
  @javax.annotation.Nullable
  public String getOpeningMessage() {
    return openingMessage;
  }

  public void setOpeningMessage(@javax.annotation.Nullable String openingMessage) {
    this.openingMessage = openingMessage;
  }


  public ChatBotPayload skipEnabled(@javax.annotation.Nullable Boolean skipEnabled) {
    this.skipEnabled = skipEnabled;
    return this;
  }

  /**
   * Get skipEnabled
   * @return skipEnabled
   */
  @javax.annotation.Nullable
  public Boolean getSkipEnabled() {
    return skipEnabled;
  }

  public void setSkipEnabled(@javax.annotation.Nullable Boolean skipEnabled) {
    this.skipEnabled = skipEnabled;
  }


  public ChatBotPayload skipLabel(@javax.annotation.Nullable String skipLabel) {
    this.skipLabel = skipLabel;
    return this;
  }

  /**
   * Get skipLabel
   * @return skipLabel
   */
  @javax.annotation.Nullable
  public String getSkipLabel() {
    return skipLabel;
  }

  public void setSkipLabel(@javax.annotation.Nullable String skipLabel) {
    this.skipLabel = skipLabel;
  }


  public ChatBotPayload skipWhenKnown(@javax.annotation.Nullable Boolean skipWhenKnown) {
    this.skipWhenKnown = skipWhenKnown;
    return this;
  }

  /**
   * Get skipWhenKnown
   * @return skipWhenKnown
   */
  @javax.annotation.Nullable
  public Boolean getSkipWhenKnown() {
    return skipWhenKnown;
  }

  public void setSkipWhenKnown(@javax.annotation.Nullable Boolean skipWhenKnown) {
    this.skipWhenKnown = skipWhenKnown;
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
   * @return the ChatBotPayload instance itself
   */
  public ChatBotPayload putAdditionalProperty(String key, Object value) {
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
    ChatBotPayload chatBotPayload = (ChatBotPayload) o;
    return Objects.equals(this.agentId, chatBotPayload.agentId) &&
        Objects.equals(this.elseNextStepId, chatBotPayload.elseNextStepId) &&
        Objects.equals(this.maxExchanges, chatBotPayload.maxExchanges) &&
        Objects.equals(this.nextStepId, chatBotPayload.nextStepId) &&
        Objects.equals(this.objectives, chatBotPayload.objectives) &&
        Objects.equals(this.openingMessage, chatBotPayload.openingMessage) &&
        Objects.equals(this.skipEnabled, chatBotPayload.skipEnabled) &&
        Objects.equals(this.skipLabel, chatBotPayload.skipLabel) &&
        Objects.equals(this.skipWhenKnown, chatBotPayload.skipWhenKnown)&&
        Objects.equals(this.additionalProperties, chatBotPayload.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(agentId, elseNextStepId, maxExchanges, nextStepId, objectives, openingMessage, skipEnabled, skipLabel, skipWhenKnown, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class ChatBotPayload {\n");
    sb.append("    agentId: ").append(toIndentedString(agentId)).append("\n");
    sb.append("    elseNextStepId: ").append(toIndentedString(elseNextStepId)).append("\n");
    sb.append("    maxExchanges: ").append(toIndentedString(maxExchanges)).append("\n");
    sb.append("    nextStepId: ").append(toIndentedString(nextStepId)).append("\n");
    sb.append("    objectives: ").append(toIndentedString(objectives)).append("\n");
    sb.append("    openingMessage: ").append(toIndentedString(openingMessage)).append("\n");
    sb.append("    skipEnabled: ").append(toIndentedString(skipEnabled)).append("\n");
    sb.append("    skipLabel: ").append(toIndentedString(skipLabel)).append("\n");
    sb.append("    skipWhenKnown: ").append(toIndentedString(skipWhenKnown)).append("\n");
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
    openapiFields = new HashSet<String>(Arrays.asList("agentId", "elseNextStepId", "maxExchanges", "nextStepId", "objectives", "openingMessage", "skipEnabled", "skipLabel", "skipWhenKnown"));

    // a set of required properties/fields (JSON key names)
    openapiRequiredFields = new HashSet<String>(0);
  }

  /**
   * Validates the JSON Element and throws an exception if issues found
   *
   * @param jsonElement JSON Element
   * @throws IOException if the JSON Element is invalid with respect to ChatBotPayload
   */
  public static void validateJsonElement(JsonElement jsonElement) throws IOException {
      if (jsonElement == null) {
        if (!ChatBotPayload.openapiRequiredFields.isEmpty()) { // has required fields but JSON element is null
          throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "The required field(s) %s in ChatBotPayload is not found in the empty JSON string", ChatBotPayload.openapiRequiredFields.toString()));
        }
      }
        JsonObject jsonObj = jsonElement.getAsJsonObject();
      if ((jsonObj.get("agentId") != null && !jsonObj.get("agentId").isJsonNull()) && !jsonObj.get("agentId").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `agentId` to be a primitive type in the JSON string but got `%s`", jsonObj.get("agentId").toString()));
      }
      if ((jsonObj.get("elseNextStepId") != null && !jsonObj.get("elseNextStepId").isJsonNull()) && !jsonObj.get("elseNextStepId").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `elseNextStepId` to be a primitive type in the JSON string but got `%s`", jsonObj.get("elseNextStepId").toString()));
      }
      if ((jsonObj.get("nextStepId") != null && !jsonObj.get("nextStepId").isJsonNull()) && !jsonObj.get("nextStepId").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `nextStepId` to be a primitive type in the JSON string but got `%s`", jsonObj.get("nextStepId").toString()));
      }
      if (jsonObj.get("objectives") != null && !jsonObj.get("objectives").isJsonNull()) {
        JsonArray jsonArrayobjectives = jsonObj.getAsJsonArray("objectives");
        if (jsonArrayobjectives != null) {
          // ensure the json data is an array
          if (!jsonObj.get("objectives").isJsonArray()) {
            throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `objectives` to be an array in the JSON string but got `%s`", jsonObj.get("objectives").toString()));
          }

          // validate the optional field `objectives` (array)
          for (int i = 0; i < jsonArrayobjectives.size(); i++) {
            ChatBotObjective.validateJsonElement(jsonArrayobjectives.get(i));
          };
        }
      }
      if ((jsonObj.get("openingMessage") != null && !jsonObj.get("openingMessage").isJsonNull()) && !jsonObj.get("openingMessage").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `openingMessage` to be a primitive type in the JSON string but got `%s`", jsonObj.get("openingMessage").toString()));
      }
      if ((jsonObj.get("skipLabel") != null && !jsonObj.get("skipLabel").isJsonNull()) && !jsonObj.get("skipLabel").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `skipLabel` to be a primitive type in the JSON string but got `%s`", jsonObj.get("skipLabel").toString()));
      }
  }

  public static class CustomTypeAdapterFactory implements TypeAdapterFactory {
    @SuppressWarnings("unchecked")
    @Override
    public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> type) {
       if (!ChatBotPayload.class.isAssignableFrom(type.getRawType())) {
         return null; // this class only serializes 'ChatBotPayload' and its subtypes
       }
       final TypeAdapter<JsonElement> elementAdapter = gson.getAdapter(JsonElement.class);
       final TypeAdapter<ChatBotPayload> thisAdapter
                        = gson.getDelegateAdapter(this, TypeToken.get(ChatBotPayload.class));

       return (TypeAdapter<T>) new TypeAdapter<ChatBotPayload>() {
           @Override
           public void write(JsonWriter out, ChatBotPayload value) throws IOException {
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
           public ChatBotPayload read(JsonReader in) throws IOException {
             JsonElement jsonElement = elementAdapter.read(in);
             validateJsonElement(jsonElement);
             JsonObject jsonObj = jsonElement.getAsJsonObject();
             // store additional fields in the deserialized instance
             ChatBotPayload instance = thisAdapter.fromJsonTree(jsonObj);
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
   * Create an instance of ChatBotPayload given an JSON string
   *
   * @param jsonString JSON string
   * @return An instance of ChatBotPayload
   * @throws IOException if the JSON string is invalid with respect to ChatBotPayload
   */
  public static ChatBotPayload fromJson(String jsonString) throws IOException {
    return JSON.getGson().fromJson(jsonString, ChatBotPayload.class);
  }

  /**
   * Convert an instance of ChatBotPayload to an JSON string
   *
   * @return JSON string
   */
  public String toJson() {
    return JSON.getGson().toJson(this);
  }
}

