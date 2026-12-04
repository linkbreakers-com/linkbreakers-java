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
import com.linkbreakers.model.CustomDomainDnsRecord;
import com.linkbreakers.model.CustomDomainOneClickSetup;
import com.linkbreakers.model.CustomDomainSetupHint;
import com.linkbreakers.model.DnsProvider;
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
 * Everything needed to connect a custom domain, derived from its DNS. Says who manages the domain, where to go, and which records to add.
 */
@javax.annotation.Generated(value = "org.openapitools.codegen.languages.JavaClientCodegen", comments = "Generator version: 7.21.0")
public class CustomDomainSetupGuide {
  public static final String SERIALIZED_NAME_CUSTOM_DOMAIN_ID = "customDomainId";
  @SerializedName(SERIALIZED_NAME_CUSTOM_DOMAIN_ID)
  @javax.annotation.Nullable
  private String customDomainId;

  public static final String SERIALIZED_NAME_DNS_PROVIDER = "dnsProvider";
  @SerializedName(SERIALIZED_NAME_DNS_PROVIDER)
  @javax.annotation.Nullable
  private DnsProvider dnsProvider;

  public static final String SERIALIZED_NAME_DNS_PROVIDER_NAME = "dnsProviderName";
  @SerializedName(SERIALIZED_NAME_DNS_PROVIDER_NAME)
  @javax.annotation.Nullable
  private String dnsProviderName;

  public static final String SERIALIZED_NAME_DNS_SETTINGS_URL = "dnsSettingsUrl";
  @SerializedName(SERIALIZED_NAME_DNS_SETTINGS_URL)
  @javax.annotation.Nullable
  private String dnsSettingsUrl;

  public static final String SERIALIZED_NAME_DOMAIN = "domain";
  @SerializedName(SERIALIZED_NAME_DOMAIN)
  @javax.annotation.Nullable
  private String domain;

  public static final String SERIALIZED_NAME_HINTS = "hints";
  @SerializedName(SERIALIZED_NAME_HINTS)
  @javax.annotation.Nullable
  private List<CustomDomainSetupHint> hints = new ArrayList<>();

  public static final String SERIALIZED_NAME_HOST = "host";
  @SerializedName(SERIALIZED_NAME_HOST)
  @javax.annotation.Nullable
  private String host;

  public static final String SERIALIZED_NAME_HOST_FIELD_LABEL = "hostFieldLabel";
  @SerializedName(SERIALIZED_NAME_HOST_FIELD_LABEL)
  @javax.annotation.Nullable
  private String hostFieldLabel;

  public static final String SERIALIZED_NAME_NAMESERVERS = "nameservers";
  @SerializedName(SERIALIZED_NAME_NAMESERVERS)
  @javax.annotation.Nullable
  private List<String> nameservers = new ArrayList<>();

  public static final String SERIALIZED_NAME_ONE_CLICK_SETUP = "oneClickSetup";
  @SerializedName(SERIALIZED_NAME_ONE_CLICK_SETUP)
  @javax.annotation.Nullable
  private CustomDomainOneClickSetup oneClickSetup;

  public static final String SERIALIZED_NAME_RECORDS = "records";
  @SerializedName(SERIALIZED_NAME_RECORDS)
  @javax.annotation.Nullable
  private List<CustomDomainDnsRecord> records = new ArrayList<>();

  public static final String SERIALIZED_NAME_ZONE = "zone";
  @SerializedName(SERIALIZED_NAME_ZONE)
  @javax.annotation.Nullable
  private String zone;

  public CustomDomainSetupGuide() {
  }

  public CustomDomainSetupGuide customDomainId(@javax.annotation.Nullable String customDomainId) {
    this.customDomainId = customDomainId;
    return this;
  }

  /**
   * Get customDomainId
   * @return customDomainId
   */
  @javax.annotation.Nullable
  public String getCustomDomainId() {
    return customDomainId;
  }

  public void setCustomDomainId(@javax.annotation.Nullable String customDomainId) {
    this.customDomainId = customDomainId;
  }


  public CustomDomainSetupGuide dnsProvider(@javax.annotation.Nullable DnsProvider dnsProvider) {
    this.dnsProvider = dnsProvider;
    return this;
  }

  /**
   * Get dnsProvider
   * @return dnsProvider
   */
  @javax.annotation.Nullable
  public DnsProvider getDnsProvider() {
    return dnsProvider;
  }

  public void setDnsProvider(@javax.annotation.Nullable DnsProvider dnsProvider) {
    this.dnsProvider = dnsProvider;
  }


  public CustomDomainSetupGuide dnsProviderName(@javax.annotation.Nullable String dnsProviderName) {
    this.dnsProviderName = dnsProviderName;
    return this;
  }

  /**
   * Get dnsProviderName
   * @return dnsProviderName
   */
  @javax.annotation.Nullable
  public String getDnsProviderName() {
    return dnsProviderName;
  }

  public void setDnsProviderName(@javax.annotation.Nullable String dnsProviderName) {
    this.dnsProviderName = dnsProviderName;
  }


  public CustomDomainSetupGuide dnsSettingsUrl(@javax.annotation.Nullable String dnsSettingsUrl) {
    this.dnsSettingsUrl = dnsSettingsUrl;
    return this;
  }

  /**
   * Link to the provider&#39;s DNS settings for this zone, or to its domain list when no direct link exists. Empty when the provider is unknown.
   * @return dnsSettingsUrl
   */
  @javax.annotation.Nullable
  public String getDnsSettingsUrl() {
    return dnsSettingsUrl;
  }

  public void setDnsSettingsUrl(@javax.annotation.Nullable String dnsSettingsUrl) {
    this.dnsSettingsUrl = dnsSettingsUrl;
  }


  public CustomDomainSetupGuide domain(@javax.annotation.Nullable String domain) {
    this.domain = domain;
    return this;
  }

  /**
   * Get domain
   * @return domain
   */
  @javax.annotation.Nullable
  public String getDomain() {
    return domain;
  }

  public void setDomain(@javax.annotation.Nullable String domain) {
    this.domain = domain;
  }


  public CustomDomainSetupGuide hints(@javax.annotation.Nullable List<CustomDomainSetupHint> hints) {
    this.hints = hints;
    return this;
  }

  public CustomDomainSetupGuide addHintsItem(CustomDomainSetupHint hintsItem) {
    if (this.hints == null) {
      this.hints = new ArrayList<>();
    }
    this.hints.add(hintsItem);
    return this;
  }

  /**
   * Get hints
   * @return hints
   */
  @javax.annotation.Nullable
  public List<CustomDomainSetupHint> getHints() {
    return hints;
  }

  public void setHints(@javax.annotation.Nullable List<CustomDomainSetupHint> hints) {
    this.hints = hints;
  }


  public CustomDomainSetupGuide host(@javax.annotation.Nullable String host) {
    this.host = host;
    return this;
  }

  /**
   * The domain relative to the zone, e.g. \&quot;qr\&quot;. Empty when the domain is the zone itself.
   * @return host
   */
  @javax.annotation.Nullable
  public String getHost() {
    return host;
  }

  public void setHost(@javax.annotation.Nullable String host) {
    this.host = host;
  }


  public CustomDomainSetupGuide hostFieldLabel(@javax.annotation.Nullable String hostFieldLabel) {
    this.hostFieldLabel = hostFieldLabel;
    return this;
  }

  /**
   * Get hostFieldLabel
   * @return hostFieldLabel
   */
  @javax.annotation.Nullable
  public String getHostFieldLabel() {
    return hostFieldLabel;
  }

  public void setHostFieldLabel(@javax.annotation.Nullable String hostFieldLabel) {
    this.hostFieldLabel = hostFieldLabel;
  }


  public CustomDomainSetupGuide nameservers(@javax.annotation.Nullable List<String> nameservers) {
    this.nameservers = nameservers;
    return this;
  }

  public CustomDomainSetupGuide addNameserversItem(String nameserversItem) {
    if (this.nameservers == null) {
      this.nameservers = new ArrayList<>();
    }
    this.nameservers.add(nameserversItem);
    return this;
  }

  /**
   * Get nameservers
   * @return nameservers
   */
  @javax.annotation.Nullable
  public List<String> getNameservers() {
    return nameservers;
  }

  public void setNameservers(@javax.annotation.Nullable List<String> nameservers) {
    this.nameservers = nameservers;
  }


  public CustomDomainSetupGuide oneClickSetup(@javax.annotation.Nullable CustomDomainOneClickSetup oneClickSetup) {
    this.oneClickSetup = oneClickSetup;
    return this;
  }

  /**
   * Get oneClickSetup
   * @return oneClickSetup
   */
  @javax.annotation.Nullable
  public CustomDomainOneClickSetup getOneClickSetup() {
    return oneClickSetup;
  }

  public void setOneClickSetup(@javax.annotation.Nullable CustomDomainOneClickSetup oneClickSetup) {
    this.oneClickSetup = oneClickSetup;
  }


  public CustomDomainSetupGuide records(@javax.annotation.Nullable List<CustomDomainDnsRecord> records) {
    this.records = records;
    return this;
  }

  public CustomDomainSetupGuide addRecordsItem(CustomDomainDnsRecord recordsItem) {
    if (this.records == null) {
      this.records = new ArrayList<>();
    }
    this.records.add(recordsItem);
    return this;
  }

  /**
   * Get records
   * @return records
   */
  @javax.annotation.Nullable
  public List<CustomDomainDnsRecord> getRecords() {
    return records;
  }

  public void setRecords(@javax.annotation.Nullable List<CustomDomainDnsRecord> records) {
    this.records = records;
  }


  public CustomDomainSetupGuide zone(@javax.annotation.Nullable String zone) {
    this.zone = zone;
    return this;
  }

  /**
   * Get zone
   * @return zone
   */
  @javax.annotation.Nullable
  public String getZone() {
    return zone;
  }

  public void setZone(@javax.annotation.Nullable String zone) {
    this.zone = zone;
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
   * @return the CustomDomainSetupGuide instance itself
   */
  public CustomDomainSetupGuide putAdditionalProperty(String key, Object value) {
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
    CustomDomainSetupGuide customDomainSetupGuide = (CustomDomainSetupGuide) o;
    return Objects.equals(this.customDomainId, customDomainSetupGuide.customDomainId) &&
        Objects.equals(this.dnsProvider, customDomainSetupGuide.dnsProvider) &&
        Objects.equals(this.dnsProviderName, customDomainSetupGuide.dnsProviderName) &&
        Objects.equals(this.dnsSettingsUrl, customDomainSetupGuide.dnsSettingsUrl) &&
        Objects.equals(this.domain, customDomainSetupGuide.domain) &&
        Objects.equals(this.hints, customDomainSetupGuide.hints) &&
        Objects.equals(this.host, customDomainSetupGuide.host) &&
        Objects.equals(this.hostFieldLabel, customDomainSetupGuide.hostFieldLabel) &&
        Objects.equals(this.nameservers, customDomainSetupGuide.nameservers) &&
        Objects.equals(this.oneClickSetup, customDomainSetupGuide.oneClickSetup) &&
        Objects.equals(this.records, customDomainSetupGuide.records) &&
        Objects.equals(this.zone, customDomainSetupGuide.zone)&&
        Objects.equals(this.additionalProperties, customDomainSetupGuide.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(customDomainId, dnsProvider, dnsProviderName, dnsSettingsUrl, domain, hints, host, hostFieldLabel, nameservers, oneClickSetup, records, zone, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class CustomDomainSetupGuide {\n");
    sb.append("    customDomainId: ").append(toIndentedString(customDomainId)).append("\n");
    sb.append("    dnsProvider: ").append(toIndentedString(dnsProvider)).append("\n");
    sb.append("    dnsProviderName: ").append(toIndentedString(dnsProviderName)).append("\n");
    sb.append("    dnsSettingsUrl: ").append(toIndentedString(dnsSettingsUrl)).append("\n");
    sb.append("    domain: ").append(toIndentedString(domain)).append("\n");
    sb.append("    hints: ").append(toIndentedString(hints)).append("\n");
    sb.append("    host: ").append(toIndentedString(host)).append("\n");
    sb.append("    hostFieldLabel: ").append(toIndentedString(hostFieldLabel)).append("\n");
    sb.append("    nameservers: ").append(toIndentedString(nameservers)).append("\n");
    sb.append("    oneClickSetup: ").append(toIndentedString(oneClickSetup)).append("\n");
    sb.append("    records: ").append(toIndentedString(records)).append("\n");
    sb.append("    zone: ").append(toIndentedString(zone)).append("\n");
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
    openapiFields = new HashSet<String>(Arrays.asList("customDomainId", "dnsProvider", "dnsProviderName", "dnsSettingsUrl", "domain", "hints", "host", "hostFieldLabel", "nameservers", "oneClickSetup", "records", "zone"));

    // a set of required properties/fields (JSON key names)
    openapiRequiredFields = new HashSet<String>(0);
  }

  /**
   * Validates the JSON Element and throws an exception if issues found
   *
   * @param jsonElement JSON Element
   * @throws IOException if the JSON Element is invalid with respect to CustomDomainSetupGuide
   */
  public static void validateJsonElement(JsonElement jsonElement) throws IOException {
      if (jsonElement == null) {
        if (!CustomDomainSetupGuide.openapiRequiredFields.isEmpty()) { // has required fields but JSON element is null
          throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "The required field(s) %s in CustomDomainSetupGuide is not found in the empty JSON string", CustomDomainSetupGuide.openapiRequiredFields.toString()));
        }
      }
        JsonObject jsonObj = jsonElement.getAsJsonObject();
      if ((jsonObj.get("customDomainId") != null && !jsonObj.get("customDomainId").isJsonNull()) && !jsonObj.get("customDomainId").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `customDomainId` to be a primitive type in the JSON string but got `%s`", jsonObj.get("customDomainId").toString()));
      }
      // validate the optional field `dnsProvider`
      if (jsonObj.get("dnsProvider") != null && !jsonObj.get("dnsProvider").isJsonNull()) {
        DnsProvider.validateJsonElement(jsonObj.get("dnsProvider"));
      }
      if ((jsonObj.get("dnsProviderName") != null && !jsonObj.get("dnsProviderName").isJsonNull()) && !jsonObj.get("dnsProviderName").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `dnsProviderName` to be a primitive type in the JSON string but got `%s`", jsonObj.get("dnsProviderName").toString()));
      }
      if ((jsonObj.get("dnsSettingsUrl") != null && !jsonObj.get("dnsSettingsUrl").isJsonNull()) && !jsonObj.get("dnsSettingsUrl").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `dnsSettingsUrl` to be a primitive type in the JSON string but got `%s`", jsonObj.get("dnsSettingsUrl").toString()));
      }
      if ((jsonObj.get("domain") != null && !jsonObj.get("domain").isJsonNull()) && !jsonObj.get("domain").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `domain` to be a primitive type in the JSON string but got `%s`", jsonObj.get("domain").toString()));
      }
      // ensure the optional json data is an array if present
      if (jsonObj.get("hints") != null && !jsonObj.get("hints").isJsonNull() && !jsonObj.get("hints").isJsonArray()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `hints` to be an array in the JSON string but got `%s`", jsonObj.get("hints").toString()));
      }
      if ((jsonObj.get("host") != null && !jsonObj.get("host").isJsonNull()) && !jsonObj.get("host").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `host` to be a primitive type in the JSON string but got `%s`", jsonObj.get("host").toString()));
      }
      if ((jsonObj.get("hostFieldLabel") != null && !jsonObj.get("hostFieldLabel").isJsonNull()) && !jsonObj.get("hostFieldLabel").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `hostFieldLabel` to be a primitive type in the JSON string but got `%s`", jsonObj.get("hostFieldLabel").toString()));
      }
      // ensure the optional json data is an array if present
      if (jsonObj.get("nameservers") != null && !jsonObj.get("nameservers").isJsonNull() && !jsonObj.get("nameservers").isJsonArray()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `nameservers` to be an array in the JSON string but got `%s`", jsonObj.get("nameservers").toString()));
      }
      // validate the optional field `oneClickSetup`
      if (jsonObj.get("oneClickSetup") != null && !jsonObj.get("oneClickSetup").isJsonNull()) {
        CustomDomainOneClickSetup.validateJsonElement(jsonObj.get("oneClickSetup"));
      }
      if (jsonObj.get("records") != null && !jsonObj.get("records").isJsonNull()) {
        JsonArray jsonArrayrecords = jsonObj.getAsJsonArray("records");
        if (jsonArrayrecords != null) {
          // ensure the json data is an array
          if (!jsonObj.get("records").isJsonArray()) {
            throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `records` to be an array in the JSON string but got `%s`", jsonObj.get("records").toString()));
          }

          // validate the optional field `records` (array)
          for (int i = 0; i < jsonArrayrecords.size(); i++) {
            CustomDomainDnsRecord.validateJsonElement(jsonArrayrecords.get(i));
          };
        }
      }
      if ((jsonObj.get("zone") != null && !jsonObj.get("zone").isJsonNull()) && !jsonObj.get("zone").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `zone` to be a primitive type in the JSON string but got `%s`", jsonObj.get("zone").toString()));
      }
  }

  public static class CustomTypeAdapterFactory implements TypeAdapterFactory {
    @SuppressWarnings("unchecked")
    @Override
    public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> type) {
       if (!CustomDomainSetupGuide.class.isAssignableFrom(type.getRawType())) {
         return null; // this class only serializes 'CustomDomainSetupGuide' and its subtypes
       }
       final TypeAdapter<JsonElement> elementAdapter = gson.getAdapter(JsonElement.class);
       final TypeAdapter<CustomDomainSetupGuide> thisAdapter
                        = gson.getDelegateAdapter(this, TypeToken.get(CustomDomainSetupGuide.class));

       return (TypeAdapter<T>) new TypeAdapter<CustomDomainSetupGuide>() {
           @Override
           public void write(JsonWriter out, CustomDomainSetupGuide value) throws IOException {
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
           public CustomDomainSetupGuide read(JsonReader in) throws IOException {
             JsonElement jsonElement = elementAdapter.read(in);
             validateJsonElement(jsonElement);
             JsonObject jsonObj = jsonElement.getAsJsonObject();
             // store additional fields in the deserialized instance
             CustomDomainSetupGuide instance = thisAdapter.fromJsonTree(jsonObj);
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
   * Create an instance of CustomDomainSetupGuide given an JSON string
   *
   * @param jsonString JSON string
   * @return An instance of CustomDomainSetupGuide
   * @throws IOException if the JSON string is invalid with respect to CustomDomainSetupGuide
   */
  public static CustomDomainSetupGuide fromJson(String jsonString) throws IOException {
    return JSON.getGson().fromJson(jsonString, CustomDomainSetupGuide.class);
  }

  /**
   * Convert an instance of CustomDomainSetupGuide to an JSON string
   *
   * @return JSON string
   */
  public String toJson() {
    return JSON.getGson().toJson(this);
  }
}

