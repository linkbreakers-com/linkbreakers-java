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
import com.linkbreakers.model.TrafficSplitVariantResult;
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
 * What can honestly be said about a split. It never names a winner: it counts arrivals per variant, not outcomes.
 */
@javax.annotation.Generated(value = "org.openapitools.codegen.languages.JavaClientCodegen", comments = "Generator version: 7.21.0")
public class GetTrafficSplitResultsResponse {
  public static final String SERIALIZED_NAME_AUTOMATED_VISITS_EXCLUDED = "automatedVisitsExcluded";
  @SerializedName(SERIALIZED_NAME_AUTOMATED_VISITS_EXCLUDED)
  @javax.annotation.Nullable
  private Long automatedVisitsExcluded;

  public static final String SERIALIZED_NAME_ENOUGH_DATA = "enoughData";
  @SerializedName(SERIALIZED_NAME_ENOUGH_DATA)
  @javax.annotation.Nullable
  private Boolean enoughData;

  public static final String SERIALIZED_NAME_MINIMUM_VISITORS_PER_VARIANT = "minimumVisitorsPerVariant";
  @SerializedName(SERIALIZED_NAME_MINIMUM_VISITORS_PER_VARIANT)
  @javax.annotation.Nullable
  private Integer minimumVisitorsPerVariant;

  public static final String SERIALIZED_NAME_SAMPLE_RATIO_MISMATCH = "sampleRatioMismatch";
  @SerializedName(SERIALIZED_NAME_SAMPLE_RATIO_MISMATCH)
  @javax.annotation.Nullable
  private Boolean sampleRatioMismatch;

  public static final String SERIALIZED_NAME_STICKY = "sticky";
  @SerializedName(SERIALIZED_NAME_STICKY)
  @javax.annotation.Nullable
  private Boolean sticky;

  public static final String SERIALIZED_NAME_TOTAL_VISITORS = "totalVisitors";
  @SerializedName(SERIALIZED_NAME_TOTAL_VISITORS)
  @javax.annotation.Nullable
  private Long totalVisitors;

  public static final String SERIALIZED_NAME_TOTAL_VISITS = "totalVisits";
  @SerializedName(SERIALIZED_NAME_TOTAL_VISITS)
  @javax.annotation.Nullable
  private Long totalVisits;

  public static final String SERIALIZED_NAME_VARIANTS = "variants";
  @SerializedName(SERIALIZED_NAME_VARIANTS)
  @javax.annotation.Nullable
  private List<TrafficSplitVariantResult> variants = new ArrayList<>();

  public GetTrafficSplitResultsResponse() {
  }

  public GetTrafficSplitResultsResponse automatedVisitsExcluded(@javax.annotation.Nullable Long automatedVisitsExcluded) {
    this.automatedVisitsExcluded = automatedVisitsExcluded;
    return this;
  }

  /**
   * Get automatedVisitsExcluded
   * @return automatedVisitsExcluded
   */
  @javax.annotation.Nullable
  public Long getAutomatedVisitsExcluded() {
    return automatedVisitsExcluded;
  }

  public void setAutomatedVisitsExcluded(@javax.annotation.Nullable Long automatedVisitsExcluded) {
    this.automatedVisitsExcluded = automatedVisitsExcluded;
  }


  public GetTrafficSplitResultsResponse enoughData(@javax.annotation.Nullable Boolean enoughData) {
    this.enoughData = enoughData;
    return this;
  }

  /**
   * True once every variant with a weight above 0 has at least minimumVisitorsPerVariant visitors (visits when sticky is false). Below that, show \&quot;Not enough data yet\&quot;.
   * @return enoughData
   */
  @javax.annotation.Nullable
  public Boolean getEnoughData() {
    return enoughData;
  }

  public void setEnoughData(@javax.annotation.Nullable Boolean enoughData) {
    this.enoughData = enoughData;
  }


  public GetTrafficSplitResultsResponse minimumVisitorsPerVariant(@javax.annotation.Nullable Integer minimumVisitorsPerVariant) {
    this.minimumVisitorsPerVariant = minimumVisitorsPerVariant;
    return this;
  }

  /**
   * Get minimumVisitorsPerVariant
   * @return minimumVisitorsPerVariant
   */
  @javax.annotation.Nullable
  public Integer getMinimumVisitorsPerVariant() {
    return minimumVisitorsPerVariant;
  }

  public void setMinimumVisitorsPerVariant(@javax.annotation.Nullable Integer minimumVisitorsPerVariant) {
    this.minimumVisitorsPerVariant = minimumVisitorsPerVariant;
  }


  public GetTrafficSplitResultsResponse sampleRatioMismatch(@javax.annotation.Nullable Boolean sampleRatioMismatch) {
    this.sampleRatioMismatch = sampleRatioMismatch;
    return this;
  }

  /**
   * True when the real split is further from the configured weights than chance explains (chi-square test on visitors, or on visits when sticky is false, at p &lt; 0.001, once each variant expects at least 100). Usually means the weights changed during the test or one path is broken; compare variants only after looking into it.
   * @return sampleRatioMismatch
   */
  @javax.annotation.Nullable
  public Boolean getSampleRatioMismatch() {
    return sampleRatioMismatch;
  }

  public void setSampleRatioMismatch(@javax.annotation.Nullable Boolean sampleRatioMismatch) {
    this.sampleRatioMismatch = sampleRatioMismatch;
  }


  public GetTrafficSplitResultsResponse sticky(@javax.annotation.Nullable Boolean sticky) {
    this.sticky = sticky;
    return this;
  }

  /**
   * The split&#39;s current sticky setting. When false, read the numbers as visits: one person may appear under more than one variant.
   * @return sticky
   */
  @javax.annotation.Nullable
  public Boolean getSticky() {
    return sticky;
  }

  public void setSticky(@javax.annotation.Nullable Boolean sticky) {
    this.sticky = sticky;
  }


  public GetTrafficSplitResultsResponse totalVisitors(@javax.annotation.Nullable Long totalVisitors) {
    this.totalVisitors = totalVisitors;
    return this;
  }

  /**
   * Sum of the variants&#39; visitors, bots and link previews left out. A device that changed variant counts under each.
   * @return totalVisitors
   */
  @javax.annotation.Nullable
  public Long getTotalVisitors() {
    return totalVisitors;
  }

  public void setTotalVisitors(@javax.annotation.Nullable Long totalVisitors) {
    this.totalVisitors = totalVisitors;
  }


  public GetTrafficSplitResultsResponse totalVisits(@javax.annotation.Nullable Long totalVisits) {
    this.totalVisits = totalVisits;
    return this;
  }

  /**
   * Get totalVisits
   * @return totalVisits
   */
  @javax.annotation.Nullable
  public Long getTotalVisits() {
    return totalVisits;
  }

  public void setTotalVisits(@javax.annotation.Nullable Long totalVisits) {
    this.totalVisits = totalVisits;
  }


  public GetTrafficSplitResultsResponse variants(@javax.annotation.Nullable List<TrafficSplitVariantResult> variants) {
    this.variants = variants;
    return this;
  }

  public GetTrafficSplitResultsResponse addVariantsItem(TrafficSplitVariantResult variantsItem) {
    if (this.variants == null) {
      this.variants = new ArrayList<>();
    }
    this.variants.add(variantsItem);
    return this;
  }

  /**
   * Get variants
   * @return variants
   */
  @javax.annotation.Nullable
  public List<TrafficSplitVariantResult> getVariants() {
    return variants;
  }

  public void setVariants(@javax.annotation.Nullable List<TrafficSplitVariantResult> variants) {
    this.variants = variants;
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
   * @return the GetTrafficSplitResultsResponse instance itself
   */
  public GetTrafficSplitResultsResponse putAdditionalProperty(String key, Object value) {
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
    GetTrafficSplitResultsResponse getTrafficSplitResultsResponse = (GetTrafficSplitResultsResponse) o;
    return Objects.equals(this.automatedVisitsExcluded, getTrafficSplitResultsResponse.automatedVisitsExcluded) &&
        Objects.equals(this.enoughData, getTrafficSplitResultsResponse.enoughData) &&
        Objects.equals(this.minimumVisitorsPerVariant, getTrafficSplitResultsResponse.minimumVisitorsPerVariant) &&
        Objects.equals(this.sampleRatioMismatch, getTrafficSplitResultsResponse.sampleRatioMismatch) &&
        Objects.equals(this.sticky, getTrafficSplitResultsResponse.sticky) &&
        Objects.equals(this.totalVisitors, getTrafficSplitResultsResponse.totalVisitors) &&
        Objects.equals(this.totalVisits, getTrafficSplitResultsResponse.totalVisits) &&
        Objects.equals(this.variants, getTrafficSplitResultsResponse.variants)&&
        Objects.equals(this.additionalProperties, getTrafficSplitResultsResponse.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(automatedVisitsExcluded, enoughData, minimumVisitorsPerVariant, sampleRatioMismatch, sticky, totalVisitors, totalVisits, variants, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class GetTrafficSplitResultsResponse {\n");
    sb.append("    automatedVisitsExcluded: ").append(toIndentedString(automatedVisitsExcluded)).append("\n");
    sb.append("    enoughData: ").append(toIndentedString(enoughData)).append("\n");
    sb.append("    minimumVisitorsPerVariant: ").append(toIndentedString(minimumVisitorsPerVariant)).append("\n");
    sb.append("    sampleRatioMismatch: ").append(toIndentedString(sampleRatioMismatch)).append("\n");
    sb.append("    sticky: ").append(toIndentedString(sticky)).append("\n");
    sb.append("    totalVisitors: ").append(toIndentedString(totalVisitors)).append("\n");
    sb.append("    totalVisits: ").append(toIndentedString(totalVisits)).append("\n");
    sb.append("    variants: ").append(toIndentedString(variants)).append("\n");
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
    openapiFields = new HashSet<String>(Arrays.asList("automatedVisitsExcluded", "enoughData", "minimumVisitorsPerVariant", "sampleRatioMismatch", "sticky", "totalVisitors", "totalVisits", "variants"));

    // a set of required properties/fields (JSON key names)
    openapiRequiredFields = new HashSet<String>(0);
  }

  /**
   * Validates the JSON Element and throws an exception if issues found
   *
   * @param jsonElement JSON Element
   * @throws IOException if the JSON Element is invalid with respect to GetTrafficSplitResultsResponse
   */
  public static void validateJsonElement(JsonElement jsonElement) throws IOException {
      if (jsonElement == null) {
        if (!GetTrafficSplitResultsResponse.openapiRequiredFields.isEmpty()) { // has required fields but JSON element is null
          throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "The required field(s) %s in GetTrafficSplitResultsResponse is not found in the empty JSON string", GetTrafficSplitResultsResponse.openapiRequiredFields.toString()));
        }
      }
        JsonObject jsonObj = jsonElement.getAsJsonObject();
      if (jsonObj.get("variants") != null && !jsonObj.get("variants").isJsonNull()) {
        JsonArray jsonArrayvariants = jsonObj.getAsJsonArray("variants");
        if (jsonArrayvariants != null) {
          // ensure the json data is an array
          if (!jsonObj.get("variants").isJsonArray()) {
            throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `variants` to be an array in the JSON string but got `%s`", jsonObj.get("variants").toString()));
          }

          // validate the optional field `variants` (array)
          for (int i = 0; i < jsonArrayvariants.size(); i++) {
            TrafficSplitVariantResult.validateJsonElement(jsonArrayvariants.get(i));
          };
        }
      }
  }

  public static class CustomTypeAdapterFactory implements TypeAdapterFactory {
    @SuppressWarnings("unchecked")
    @Override
    public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> type) {
       if (!GetTrafficSplitResultsResponse.class.isAssignableFrom(type.getRawType())) {
         return null; // this class only serializes 'GetTrafficSplitResultsResponse' and its subtypes
       }
       final TypeAdapter<JsonElement> elementAdapter = gson.getAdapter(JsonElement.class);
       final TypeAdapter<GetTrafficSplitResultsResponse> thisAdapter
                        = gson.getDelegateAdapter(this, TypeToken.get(GetTrafficSplitResultsResponse.class));

       return (TypeAdapter<T>) new TypeAdapter<GetTrafficSplitResultsResponse>() {
           @Override
           public void write(JsonWriter out, GetTrafficSplitResultsResponse value) throws IOException {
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
           public GetTrafficSplitResultsResponse read(JsonReader in) throws IOException {
             JsonElement jsonElement = elementAdapter.read(in);
             validateJsonElement(jsonElement);
             JsonObject jsonObj = jsonElement.getAsJsonObject();
             // store additional fields in the deserialized instance
             GetTrafficSplitResultsResponse instance = thisAdapter.fromJsonTree(jsonObj);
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
   * Create an instance of GetTrafficSplitResultsResponse given an JSON string
   *
   * @param jsonString JSON string
   * @return An instance of GetTrafficSplitResultsResponse
   * @throws IOException if the JSON string is invalid with respect to GetTrafficSplitResultsResponse
   */
  public static GetTrafficSplitResultsResponse fromJson(String jsonString) throws IOException {
    return JSON.getGson().fromJson(jsonString, GetTrafficSplitResultsResponse.class);
  }

  /**
   * Convert an instance of GetTrafficSplitResultsResponse to an JSON string
   *
   * @return JSON string
   */
  public String toJson() {
    return JSON.getGson().toJson(this);
  }
}

