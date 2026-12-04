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
import com.linkbreakers.model.SocketAssistantErrorMessage;
import com.linkbreakers.model.SocketAssistantProgressMessage;
import com.linkbreakers.model.SocketAssistantResponseMessage;
import com.linkbreakers.model.SocketAssistantSendRequest;
import com.linkbreakers.model.SocketConnectedMessage;
import com.linkbreakers.model.SocketEventMessage;
import com.linkbreakers.model.SocketPingRequest;
import com.linkbreakers.model.SocketPongMessage;
import com.linkbreakers.model.SocketSubscribeDeniedMessage;
import com.linkbreakers.model.SocketSubscribeRequest;
import com.linkbreakers.model.SocketSubscribedMessage;
import com.linkbreakers.model.SocketUnsubscribeRequest;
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
 * Names every frame the socket carries.  Its fields are what put these messages in the generated clients: a websocket has no HTTP operation of its own, and a message no operation mentions is not emitted. The endpoint answers with the protocol version; the rest of this message is the schema both sides are generated from.
 */
@javax.annotation.Generated(value = "org.openapitools.codegen.languages.JavaClientCodegen", comments = "Generator version: 7.21.0")
public class SocketContract {
  public static final String SERIALIZED_NAME_ASSISTANT_ERROR = "assistantError";
  @SerializedName(SERIALIZED_NAME_ASSISTANT_ERROR)
  @javax.annotation.Nullable
  private SocketAssistantErrorMessage assistantError;

  public static final String SERIALIZED_NAME_ASSISTANT_PROGRESS = "assistantProgress";
  @SerializedName(SERIALIZED_NAME_ASSISTANT_PROGRESS)
  @javax.annotation.Nullable
  private SocketAssistantProgressMessage assistantProgress;

  public static final String SERIALIZED_NAME_ASSISTANT_RESPONSE = "assistantResponse";
  @SerializedName(SERIALIZED_NAME_ASSISTANT_RESPONSE)
  @javax.annotation.Nullable
  private SocketAssistantResponseMessage assistantResponse;

  public static final String SERIALIZED_NAME_ASSISTANT_SEND = "assistantSend";
  @SerializedName(SERIALIZED_NAME_ASSISTANT_SEND)
  @javax.annotation.Nullable
  private SocketAssistantSendRequest assistantSend;

  public static final String SERIALIZED_NAME_CONNECTED = "connected";
  @SerializedName(SERIALIZED_NAME_CONNECTED)
  @javax.annotation.Nullable
  private SocketConnectedMessage connected;

  public static final String SERIALIZED_NAME_EVENT = "event";
  @SerializedName(SERIALIZED_NAME_EVENT)
  @javax.annotation.Nullable
  private SocketEventMessage event;

  public static final String SERIALIZED_NAME_PING = "ping";
  @SerializedName(SERIALIZED_NAME_PING)
  @javax.annotation.Nullable
  private SocketPingRequest ping;

  public static final String SERIALIZED_NAME_PONG = "pong";
  @SerializedName(SERIALIZED_NAME_PONG)
  @javax.annotation.Nullable
  private SocketPongMessage pong;

  public static final String SERIALIZED_NAME_PROTOCOL_VERSION = "protocolVersion";
  @SerializedName(SERIALIZED_NAME_PROTOCOL_VERSION)
  @javax.annotation.Nullable
  private String protocolVersion;

  public static final String SERIALIZED_NAME_SUBSCRIBE = "subscribe";
  @SerializedName(SERIALIZED_NAME_SUBSCRIBE)
  @javax.annotation.Nullable
  private SocketSubscribeRequest subscribe;

  public static final String SERIALIZED_NAME_SUBSCRIBE_DENIED = "subscribeDenied";
  @SerializedName(SERIALIZED_NAME_SUBSCRIBE_DENIED)
  @javax.annotation.Nullable
  private SocketSubscribeDeniedMessage subscribeDenied;

  public static final String SERIALIZED_NAME_SUBSCRIBED = "subscribed";
  @SerializedName(SERIALIZED_NAME_SUBSCRIBED)
  @javax.annotation.Nullable
  private SocketSubscribedMessage subscribed;

  public static final String SERIALIZED_NAME_UNSUBSCRIBE = "unsubscribe";
  @SerializedName(SERIALIZED_NAME_UNSUBSCRIBE)
  @javax.annotation.Nullable
  private SocketUnsubscribeRequest unsubscribe;

  public SocketContract() {
  }

  public SocketContract assistantError(@javax.annotation.Nullable SocketAssistantErrorMessage assistantError) {
    this.assistantError = assistantError;
    return this;
  }

  /**
   * Get assistantError
   * @return assistantError
   */
  @javax.annotation.Nullable
  public SocketAssistantErrorMessage getAssistantError() {
    return assistantError;
  }

  public void setAssistantError(@javax.annotation.Nullable SocketAssistantErrorMessage assistantError) {
    this.assistantError = assistantError;
  }


  public SocketContract assistantProgress(@javax.annotation.Nullable SocketAssistantProgressMessage assistantProgress) {
    this.assistantProgress = assistantProgress;
    return this;
  }

  /**
   * Get assistantProgress
   * @return assistantProgress
   */
  @javax.annotation.Nullable
  public SocketAssistantProgressMessage getAssistantProgress() {
    return assistantProgress;
  }

  public void setAssistantProgress(@javax.annotation.Nullable SocketAssistantProgressMessage assistantProgress) {
    this.assistantProgress = assistantProgress;
  }


  public SocketContract assistantResponse(@javax.annotation.Nullable SocketAssistantResponseMessage assistantResponse) {
    this.assistantResponse = assistantResponse;
    return this;
  }

  /**
   * Get assistantResponse
   * @return assistantResponse
   */
  @javax.annotation.Nullable
  public SocketAssistantResponseMessage getAssistantResponse() {
    return assistantResponse;
  }

  public void setAssistantResponse(@javax.annotation.Nullable SocketAssistantResponseMessage assistantResponse) {
    this.assistantResponse = assistantResponse;
  }


  public SocketContract assistantSend(@javax.annotation.Nullable SocketAssistantSendRequest assistantSend) {
    this.assistantSend = assistantSend;
    return this;
  }

  /**
   * Get assistantSend
   * @return assistantSend
   */
  @javax.annotation.Nullable
  public SocketAssistantSendRequest getAssistantSend() {
    return assistantSend;
  }

  public void setAssistantSend(@javax.annotation.Nullable SocketAssistantSendRequest assistantSend) {
    this.assistantSend = assistantSend;
  }


  public SocketContract connected(@javax.annotation.Nullable SocketConnectedMessage connected) {
    this.connected = connected;
    return this;
  }

  /**
   * Get connected
   * @return connected
   */
  @javax.annotation.Nullable
  public SocketConnectedMessage getConnected() {
    return connected;
  }

  public void setConnected(@javax.annotation.Nullable SocketConnectedMessage connected) {
    this.connected = connected;
  }


  public SocketContract event(@javax.annotation.Nullable SocketEventMessage event) {
    this.event = event;
    return this;
  }

  /**
   * Get event
   * @return event
   */
  @javax.annotation.Nullable
  public SocketEventMessage getEvent() {
    return event;
  }

  public void setEvent(@javax.annotation.Nullable SocketEventMessage event) {
    this.event = event;
  }


  public SocketContract ping(@javax.annotation.Nullable SocketPingRequest ping) {
    this.ping = ping;
    return this;
  }

  /**
   * Get ping
   * @return ping
   */
  @javax.annotation.Nullable
  public SocketPingRequest getPing() {
    return ping;
  }

  public void setPing(@javax.annotation.Nullable SocketPingRequest ping) {
    this.ping = ping;
  }


  public SocketContract pong(@javax.annotation.Nullable SocketPongMessage pong) {
    this.pong = pong;
    return this;
  }

  /**
   * Get pong
   * @return pong
   */
  @javax.annotation.Nullable
  public SocketPongMessage getPong() {
    return pong;
  }

  public void setPong(@javax.annotation.Nullable SocketPongMessage pong) {
    this.pong = pong;
  }


  public SocketContract protocolVersion(@javax.annotation.Nullable String protocolVersion) {
    this.protocolVersion = protocolVersion;
    return this;
  }

  /**
   * Get protocolVersion
   * @return protocolVersion
   */
  @javax.annotation.Nullable
  public String getProtocolVersion() {
    return protocolVersion;
  }

  public void setProtocolVersion(@javax.annotation.Nullable String protocolVersion) {
    this.protocolVersion = protocolVersion;
  }


  public SocketContract subscribe(@javax.annotation.Nullable SocketSubscribeRequest subscribe) {
    this.subscribe = subscribe;
    return this;
  }

  /**
   * Get subscribe
   * @return subscribe
   */
  @javax.annotation.Nullable
  public SocketSubscribeRequest getSubscribe() {
    return subscribe;
  }

  public void setSubscribe(@javax.annotation.Nullable SocketSubscribeRequest subscribe) {
    this.subscribe = subscribe;
  }


  public SocketContract subscribeDenied(@javax.annotation.Nullable SocketSubscribeDeniedMessage subscribeDenied) {
    this.subscribeDenied = subscribeDenied;
    return this;
  }

  /**
   * Get subscribeDenied
   * @return subscribeDenied
   */
  @javax.annotation.Nullable
  public SocketSubscribeDeniedMessage getSubscribeDenied() {
    return subscribeDenied;
  }

  public void setSubscribeDenied(@javax.annotation.Nullable SocketSubscribeDeniedMessage subscribeDenied) {
    this.subscribeDenied = subscribeDenied;
  }


  public SocketContract subscribed(@javax.annotation.Nullable SocketSubscribedMessage subscribed) {
    this.subscribed = subscribed;
    return this;
  }

  /**
   * Get subscribed
   * @return subscribed
   */
  @javax.annotation.Nullable
  public SocketSubscribedMessage getSubscribed() {
    return subscribed;
  }

  public void setSubscribed(@javax.annotation.Nullable SocketSubscribedMessage subscribed) {
    this.subscribed = subscribed;
  }


  public SocketContract unsubscribe(@javax.annotation.Nullable SocketUnsubscribeRequest unsubscribe) {
    this.unsubscribe = unsubscribe;
    return this;
  }

  /**
   * Get unsubscribe
   * @return unsubscribe
   */
  @javax.annotation.Nullable
  public SocketUnsubscribeRequest getUnsubscribe() {
    return unsubscribe;
  }

  public void setUnsubscribe(@javax.annotation.Nullable SocketUnsubscribeRequest unsubscribe) {
    this.unsubscribe = unsubscribe;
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
   * @return the SocketContract instance itself
   */
  public SocketContract putAdditionalProperty(String key, Object value) {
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
    SocketContract socketContract = (SocketContract) o;
    return Objects.equals(this.assistantError, socketContract.assistantError) &&
        Objects.equals(this.assistantProgress, socketContract.assistantProgress) &&
        Objects.equals(this.assistantResponse, socketContract.assistantResponse) &&
        Objects.equals(this.assistantSend, socketContract.assistantSend) &&
        Objects.equals(this.connected, socketContract.connected) &&
        Objects.equals(this.event, socketContract.event) &&
        Objects.equals(this.ping, socketContract.ping) &&
        Objects.equals(this.pong, socketContract.pong) &&
        Objects.equals(this.protocolVersion, socketContract.protocolVersion) &&
        Objects.equals(this.subscribe, socketContract.subscribe) &&
        Objects.equals(this.subscribeDenied, socketContract.subscribeDenied) &&
        Objects.equals(this.subscribed, socketContract.subscribed) &&
        Objects.equals(this.unsubscribe, socketContract.unsubscribe)&&
        Objects.equals(this.additionalProperties, socketContract.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(assistantError, assistantProgress, assistantResponse, assistantSend, connected, event, ping, pong, protocolVersion, subscribe, subscribeDenied, subscribed, unsubscribe, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class SocketContract {\n");
    sb.append("    assistantError: ").append(toIndentedString(assistantError)).append("\n");
    sb.append("    assistantProgress: ").append(toIndentedString(assistantProgress)).append("\n");
    sb.append("    assistantResponse: ").append(toIndentedString(assistantResponse)).append("\n");
    sb.append("    assistantSend: ").append(toIndentedString(assistantSend)).append("\n");
    sb.append("    connected: ").append(toIndentedString(connected)).append("\n");
    sb.append("    event: ").append(toIndentedString(event)).append("\n");
    sb.append("    ping: ").append(toIndentedString(ping)).append("\n");
    sb.append("    pong: ").append(toIndentedString(pong)).append("\n");
    sb.append("    protocolVersion: ").append(toIndentedString(protocolVersion)).append("\n");
    sb.append("    subscribe: ").append(toIndentedString(subscribe)).append("\n");
    sb.append("    subscribeDenied: ").append(toIndentedString(subscribeDenied)).append("\n");
    sb.append("    subscribed: ").append(toIndentedString(subscribed)).append("\n");
    sb.append("    unsubscribe: ").append(toIndentedString(unsubscribe)).append("\n");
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
    openapiFields = new HashSet<String>(Arrays.asList("assistantError", "assistantProgress", "assistantResponse", "assistantSend", "connected", "event", "ping", "pong", "protocolVersion", "subscribe", "subscribeDenied", "subscribed", "unsubscribe"));

    // a set of required properties/fields (JSON key names)
    openapiRequiredFields = new HashSet<String>(0);
  }

  /**
   * Validates the JSON Element and throws an exception if issues found
   *
   * @param jsonElement JSON Element
   * @throws IOException if the JSON Element is invalid with respect to SocketContract
   */
  public static void validateJsonElement(JsonElement jsonElement) throws IOException {
      if (jsonElement == null) {
        if (!SocketContract.openapiRequiredFields.isEmpty()) { // has required fields but JSON element is null
          throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "The required field(s) %s in SocketContract is not found in the empty JSON string", SocketContract.openapiRequiredFields.toString()));
        }
      }
        JsonObject jsonObj = jsonElement.getAsJsonObject();
      // validate the optional field `assistantError`
      if (jsonObj.get("assistantError") != null && !jsonObj.get("assistantError").isJsonNull()) {
        SocketAssistantErrorMessage.validateJsonElement(jsonObj.get("assistantError"));
      }
      // validate the optional field `assistantProgress`
      if (jsonObj.get("assistantProgress") != null && !jsonObj.get("assistantProgress").isJsonNull()) {
        SocketAssistantProgressMessage.validateJsonElement(jsonObj.get("assistantProgress"));
      }
      // validate the optional field `assistantResponse`
      if (jsonObj.get("assistantResponse") != null && !jsonObj.get("assistantResponse").isJsonNull()) {
        SocketAssistantResponseMessage.validateJsonElement(jsonObj.get("assistantResponse"));
      }
      // validate the optional field `assistantSend`
      if (jsonObj.get("assistantSend") != null && !jsonObj.get("assistantSend").isJsonNull()) {
        SocketAssistantSendRequest.validateJsonElement(jsonObj.get("assistantSend"));
      }
      // validate the optional field `connected`
      if (jsonObj.get("connected") != null && !jsonObj.get("connected").isJsonNull()) {
        SocketConnectedMessage.validateJsonElement(jsonObj.get("connected"));
      }
      // validate the optional field `event`
      if (jsonObj.get("event") != null && !jsonObj.get("event").isJsonNull()) {
        SocketEventMessage.validateJsonElement(jsonObj.get("event"));
      }
      // validate the optional field `ping`
      if (jsonObj.get("ping") != null && !jsonObj.get("ping").isJsonNull()) {
        SocketPingRequest.validateJsonElement(jsonObj.get("ping"));
      }
      // validate the optional field `pong`
      if (jsonObj.get("pong") != null && !jsonObj.get("pong").isJsonNull()) {
        SocketPongMessage.validateJsonElement(jsonObj.get("pong"));
      }
      if ((jsonObj.get("protocolVersion") != null && !jsonObj.get("protocolVersion").isJsonNull()) && !jsonObj.get("protocolVersion").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `protocolVersion` to be a primitive type in the JSON string but got `%s`", jsonObj.get("protocolVersion").toString()));
      }
      // validate the optional field `subscribe`
      if (jsonObj.get("subscribe") != null && !jsonObj.get("subscribe").isJsonNull()) {
        SocketSubscribeRequest.validateJsonElement(jsonObj.get("subscribe"));
      }
      // validate the optional field `subscribeDenied`
      if (jsonObj.get("subscribeDenied") != null && !jsonObj.get("subscribeDenied").isJsonNull()) {
        SocketSubscribeDeniedMessage.validateJsonElement(jsonObj.get("subscribeDenied"));
      }
      // validate the optional field `subscribed`
      if (jsonObj.get("subscribed") != null && !jsonObj.get("subscribed").isJsonNull()) {
        SocketSubscribedMessage.validateJsonElement(jsonObj.get("subscribed"));
      }
      // validate the optional field `unsubscribe`
      if (jsonObj.get("unsubscribe") != null && !jsonObj.get("unsubscribe").isJsonNull()) {
        SocketUnsubscribeRequest.validateJsonElement(jsonObj.get("unsubscribe"));
      }
  }

  public static class CustomTypeAdapterFactory implements TypeAdapterFactory {
    @SuppressWarnings("unchecked")
    @Override
    public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> type) {
       if (!SocketContract.class.isAssignableFrom(type.getRawType())) {
         return null; // this class only serializes 'SocketContract' and its subtypes
       }
       final TypeAdapter<JsonElement> elementAdapter = gson.getAdapter(JsonElement.class);
       final TypeAdapter<SocketContract> thisAdapter
                        = gson.getDelegateAdapter(this, TypeToken.get(SocketContract.class));

       return (TypeAdapter<T>) new TypeAdapter<SocketContract>() {
           @Override
           public void write(JsonWriter out, SocketContract value) throws IOException {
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
           public SocketContract read(JsonReader in) throws IOException {
             JsonElement jsonElement = elementAdapter.read(in);
             validateJsonElement(jsonElement);
             JsonObject jsonObj = jsonElement.getAsJsonObject();
             // store additional fields in the deserialized instance
             SocketContract instance = thisAdapter.fromJsonTree(jsonObj);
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
   * Create an instance of SocketContract given an JSON string
   *
   * @param jsonString JSON string
   * @return An instance of SocketContract
   * @throws IOException if the JSON string is invalid with respect to SocketContract
   */
  public static SocketContract fromJson(String jsonString) throws IOException {
    return JSON.getGson().fromJson(jsonString, SocketContract.class);
  }

  /**
   * Convert an instance of SocketContract to an JSON string
   *
   * @return JSON string
   */
  public String toJson() {
    return JSON.getGson().toJson(this);
  }
}

