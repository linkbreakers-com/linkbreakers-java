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
import com.linkbreakers.model.FunnelBranch;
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
 * One step of the journey, already placed in order.
 */
@javax.annotation.Generated(value = "org.openapitools.codegen.languages.JavaClientCodegen", comments = "Generator version: 7.21.0")
public class FunnelStep {
  public static final String SERIALIZED_NAME_BRANCHES = "branches";
  @SerializedName(SERIALIZED_NAME_BRANCHES)
  @javax.annotation.Nullable
  private List<FunnelBranch> branches = new ArrayList<>();

  public static final String SERIALIZED_NAME_CONVERSION_RATE = "conversionRate";
  @SerializedName(SERIALIZED_NAME_CONVERSION_RATE)
  @javax.annotation.Nullable
  private Double conversionRate;

  public static final String SERIALIZED_NAME_DROP_OFF_FROM_PREVIOUS = "dropOffFromPrevious";
  @SerializedName(SERIALIZED_NAME_DROP_OFF_FROM_PREVIOUS)
  @javax.annotation.Nullable
  private Long dropOffFromPrevious;

  public static final String SERIALIZED_NAME_IDENTIFIED_VISITORS = "identifiedVisitors";
  @SerializedName(SERIALIZED_NAME_IDENTIFIED_VISITORS)
  @javax.annotation.Nullable
  private Long identifiedVisitors;

  public static final String SERIALIZED_NAME_INTERACTION_RATE = "interactionRate";
  @SerializedName(SERIALIZED_NAME_INTERACTION_RATE)
  @javax.annotation.Nullable
  private Double interactionRate;

  public static final String SERIALIZED_NAME_INTERACTIONS = "interactions";
  @SerializedName(SERIALIZED_NAME_INTERACTIONS)
  @javax.annotation.Nullable
  private Long interactions;

  public static final String SERIALIZED_NAME_OCCURRENCES = "occurrences";
  @SerializedName(SERIALIZED_NAME_OCCURRENCES)
  @javax.annotation.Nullable
  private Long occurrences;

  public static final String SERIALIZED_NAME_STEP_ACTION = "stepAction";
  @SerializedName(SERIALIZED_NAME_STEP_ACTION)
  @javax.annotation.Nullable
  private String stepAction;

  public static final String SERIALIZED_NAME_STEP_KIND = "stepKind";
  @SerializedName(SERIALIZED_NAME_STEP_KIND)
  @javax.annotation.Nullable
  private String stepKind;

  public static final String SERIALIZED_NAME_VISITS = "visits";
  @SerializedName(SERIALIZED_NAME_VISITS)
  @javax.annotation.Nullable
  private Long visits;

  public FunnelStep() {
  }

  public FunnelStep branches(@javax.annotation.Nullable List<FunnelBranch> branches) {
    this.branches = branches;
    return this;
  }

  public FunnelStep addBranchesItem(FunnelBranch branchesItem) {
    if (this.branches == null) {
      this.branches = new ArrayList<>();
    }
    this.branches.add(branchesItem);
    return this;
  }

  /**
   * Choices offered inside this step, where it offers one. A multi-link step is a single row but several different things happened in it.
   * @return branches
   */
  @javax.annotation.Nullable
  public List<FunnelBranch> getBranches() {
    return branches;
  }

  public void setBranches(@javax.annotation.Nullable List<FunnelBranch> branches) {
    this.branches = branches;
  }


  public FunnelStep conversionRate(@javax.annotation.Nullable Double conversionRate) {
    this.conversionRate = conversionRate;
    return this;
  }

  /**
   * Get conversionRate
   * @return conversionRate
   */
  @javax.annotation.Nullable
  public Double getConversionRate() {
    return conversionRate;
  }

  public void setConversionRate(@javax.annotation.Nullable Double conversionRate) {
    this.conversionRate = conversionRate;
  }


  public FunnelStep dropOffFromPrevious(@javax.annotation.Nullable Long dropOffFromPrevious) {
    this.dropOffFromPrevious = dropOffFromPrevious;
    return this;
  }

  /**
   * Get dropOffFromPrevious
   * @return dropOffFromPrevious
   */
  @javax.annotation.Nullable
  public Long getDropOffFromPrevious() {
    return dropOffFromPrevious;
  }

  public void setDropOffFromPrevious(@javax.annotation.Nullable Long dropOffFromPrevious) {
    this.dropOffFromPrevious = dropOffFromPrevious;
  }


  public FunnelStep identifiedVisitors(@javax.annotation.Nullable Long identifiedVisitors) {
    this.identifiedVisitors = identifiedVisitors;
    return this;
  }

  /**
   * Get identifiedVisitors
   * @return identifiedVisitors
   */
  @javax.annotation.Nullable
  public Long getIdentifiedVisitors() {
    return identifiedVisitors;
  }

  public void setIdentifiedVisitors(@javax.annotation.Nullable Long identifiedVisitors) {
    this.identifiedVisitors = identifiedVisitors;
  }


  public FunnelStep interactionRate(@javax.annotation.Nullable Double interactionRate) {
    this.interactionRate = interactionRate;
    return this;
  }

  /**
   * Interactions as a percentage of occurrences.  The action is recorded on the trace the step already opened, so both counts come from the same rows and this cannot exceed 100, however many times one visitor pressed. Branch shares can add up past 100, which is a different and honest number: a social links page is not a fork, and one visitor may open every link on it.
   * @return interactionRate
   */
  @javax.annotation.Nullable
  public Double getInteractionRate() {
    return interactionRate;
  }

  public void setInteractionRate(@javax.annotation.Nullable Double interactionRate) {
    this.interactionRate = interactionRate;
  }


  public FunnelStep interactions(@javax.annotation.Nullable Long interactions) {
    this.interactions = interactions;
    return this;
  }

  /**
   * Journeys where the visitor acted on the step rather than only reaching it: pressing a link on a social links page, choosing a button on a multi-link. Zero on steps that offer nothing to act on.
   * @return interactions
   */
  @javax.annotation.Nullable
  public Long getInteractions() {
    return interactions;
  }

  public void setInteractions(@javax.annotation.Nullable Long interactions) {
    this.interactions = interactions;
  }


  public FunnelStep occurrences(@javax.annotation.Nullable Long occurrences) {
    this.occurrences = occurrences;
    return this;
  }

  /**
   * Get occurrences
   * @return occurrences
   */
  @javax.annotation.Nullable
  public Long getOccurrences() {
    return occurrences;
  }

  public void setOccurrences(@javax.annotation.Nullable Long occurrences) {
    this.occurrences = occurrences;
  }


  public FunnelStep stepAction(@javax.annotation.Nullable String stepAction) {
    this.stepAction = stepAction;
    return this;
  }

  /**
   * Get stepAction
   * @return stepAction
   */
  @javax.annotation.Nullable
  public String getStepAction() {
    return stepAction;
  }

  public void setStepAction(@javax.annotation.Nullable String stepAction) {
    this.stepAction = stepAction;
  }


  public FunnelStep stepKind(@javax.annotation.Nullable String stepKind) {
    this.stepKind = stepKind;
    return this;
  }

  /**
   * Get stepKind
   * @return stepKind
   */
  @javax.annotation.Nullable
  public String getStepKind() {
    return stepKind;
  }

  public void setStepKind(@javax.annotation.Nullable String stepKind) {
    this.stepKind = stepKind;
  }


  public FunnelStep visits(@javax.annotation.Nullable Long visits) {
    this.visits = visits;
    return this;
  }

  /**
   * Journeys that reached this step, counted per event. Events are used rather than visitors because visitorId is NULL on most traces in practice, and counting visitors makes later steps look wider than the arrival they came from, which pushes conversion rates above 100%.
   * @return visits
   */
  @javax.annotation.Nullable
  public Long getVisits() {
    return visits;
  }

  public void setVisits(@javax.annotation.Nullable Long visits) {
    this.visits = visits;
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
   * @return the FunnelStep instance itself
   */
  public FunnelStep putAdditionalProperty(String key, Object value) {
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
    FunnelStep funnelStep = (FunnelStep) o;
    return Objects.equals(this.branches, funnelStep.branches) &&
        Objects.equals(this.conversionRate, funnelStep.conversionRate) &&
        Objects.equals(this.dropOffFromPrevious, funnelStep.dropOffFromPrevious) &&
        Objects.equals(this.identifiedVisitors, funnelStep.identifiedVisitors) &&
        Objects.equals(this.interactionRate, funnelStep.interactionRate) &&
        Objects.equals(this.interactions, funnelStep.interactions) &&
        Objects.equals(this.occurrences, funnelStep.occurrences) &&
        Objects.equals(this.stepAction, funnelStep.stepAction) &&
        Objects.equals(this.stepKind, funnelStep.stepKind) &&
        Objects.equals(this.visits, funnelStep.visits)&&
        Objects.equals(this.additionalProperties, funnelStep.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(branches, conversionRate, dropOffFromPrevious, identifiedVisitors, interactionRate, interactions, occurrences, stepAction, stepKind, visits, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class FunnelStep {\n");
    sb.append("    branches: ").append(toIndentedString(branches)).append("\n");
    sb.append("    conversionRate: ").append(toIndentedString(conversionRate)).append("\n");
    sb.append("    dropOffFromPrevious: ").append(toIndentedString(dropOffFromPrevious)).append("\n");
    sb.append("    identifiedVisitors: ").append(toIndentedString(identifiedVisitors)).append("\n");
    sb.append("    interactionRate: ").append(toIndentedString(interactionRate)).append("\n");
    sb.append("    interactions: ").append(toIndentedString(interactions)).append("\n");
    sb.append("    occurrences: ").append(toIndentedString(occurrences)).append("\n");
    sb.append("    stepAction: ").append(toIndentedString(stepAction)).append("\n");
    sb.append("    stepKind: ").append(toIndentedString(stepKind)).append("\n");
    sb.append("    visits: ").append(toIndentedString(visits)).append("\n");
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
    openapiFields = new HashSet<String>(Arrays.asList("branches", "conversionRate", "dropOffFromPrevious", "identifiedVisitors", "interactionRate", "interactions", "occurrences", "stepAction", "stepKind", "visits"));

    // a set of required properties/fields (JSON key names)
    openapiRequiredFields = new HashSet<String>(0);
  }

  /**
   * Validates the JSON Element and throws an exception if issues found
   *
   * @param jsonElement JSON Element
   * @throws IOException if the JSON Element is invalid with respect to FunnelStep
   */
  public static void validateJsonElement(JsonElement jsonElement) throws IOException {
      if (jsonElement == null) {
        if (!FunnelStep.openapiRequiredFields.isEmpty()) { // has required fields but JSON element is null
          throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "The required field(s) %s in FunnelStep is not found in the empty JSON string", FunnelStep.openapiRequiredFields.toString()));
        }
      }
        JsonObject jsonObj = jsonElement.getAsJsonObject();
      if (jsonObj.get("branches") != null && !jsonObj.get("branches").isJsonNull()) {
        JsonArray jsonArraybranches = jsonObj.getAsJsonArray("branches");
        if (jsonArraybranches != null) {
          // ensure the json data is an array
          if (!jsonObj.get("branches").isJsonArray()) {
            throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `branches` to be an array in the JSON string but got `%s`", jsonObj.get("branches").toString()));
          }

          // validate the optional field `branches` (array)
          for (int i = 0; i < jsonArraybranches.size(); i++) {
            FunnelBranch.validateJsonElement(jsonArraybranches.get(i));
          };
        }
      }
      if ((jsonObj.get("stepAction") != null && !jsonObj.get("stepAction").isJsonNull()) && !jsonObj.get("stepAction").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `stepAction` to be a primitive type in the JSON string but got `%s`", jsonObj.get("stepAction").toString()));
      }
      if ((jsonObj.get("stepKind") != null && !jsonObj.get("stepKind").isJsonNull()) && !jsonObj.get("stepKind").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `stepKind` to be a primitive type in the JSON string but got `%s`", jsonObj.get("stepKind").toString()));
      }
  }

  public static class CustomTypeAdapterFactory implements TypeAdapterFactory {
    @SuppressWarnings("unchecked")
    @Override
    public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> type) {
       if (!FunnelStep.class.isAssignableFrom(type.getRawType())) {
         return null; // this class only serializes 'FunnelStep' and its subtypes
       }
       final TypeAdapter<JsonElement> elementAdapter = gson.getAdapter(JsonElement.class);
       final TypeAdapter<FunnelStep> thisAdapter
                        = gson.getDelegateAdapter(this, TypeToken.get(FunnelStep.class));

       return (TypeAdapter<T>) new TypeAdapter<FunnelStep>() {
           @Override
           public void write(JsonWriter out, FunnelStep value) throws IOException {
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
           public FunnelStep read(JsonReader in) throws IOException {
             JsonElement jsonElement = elementAdapter.read(in);
             validateJsonElement(jsonElement);
             JsonObject jsonObj = jsonElement.getAsJsonObject();
             // store additional fields in the deserialized instance
             FunnelStep instance = thisAdapter.fromJsonTree(jsonObj);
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
   * Create an instance of FunnelStep given an JSON string
   *
   * @param jsonString JSON string
   * @return An instance of FunnelStep
   * @throws IOException if the JSON string is invalid with respect to FunnelStep
   */
  public static FunnelStep fromJson(String jsonString) throws IOException {
    return JSON.getGson().fromJson(jsonString, FunnelStep.class);
  }

  /**
   * Convert an instance of FunnelStep to an JSON string
   *
   * @return JSON string
   */
  public String toJson() {
    return JSON.getGson().toJson(this);
  }
}

