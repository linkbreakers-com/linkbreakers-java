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
import com.linkbreakers.model.AgentGuardrail;
import com.linkbreakers.model.AgentKnowledgeItem;
import com.linkbreakers.model.AgentQuestionHandling;
import com.linkbreakers.model.AgentReplyLength;
import com.linkbreakers.model.AgentRole;
import com.linkbreakers.model.AgentTone;
import com.linkbreakers.model.AgentUsage;
import java.io.IOException;
import java.time.OffsetDateTime;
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
 * A chat persona the workspace builds and plugs into workflow steps.
 */
@javax.annotation.Generated(value = "org.openapitools.codegen.languages.JavaClientCodegen", comments = "Generator version: 7.21.0")
public class Agent {
  public static final String SERIALIZED_NAME_CREATED_AT = "createdAt";
  @SerializedName(SERIALIZED_NAME_CREATED_AT)
  @javax.annotation.Nullable
  private OffsetDateTime createdAt;

  public static final String SERIALIZED_NAME_CUSTOM_RULES = "customRules";
  @SerializedName(SERIALIZED_NAME_CUSTOM_RULES)
  @javax.annotation.Nullable
  private String customRules;

  public static final String SERIALIZED_NAME_EMOJI_ENABLED = "emojiEnabled";
  @SerializedName(SERIALIZED_NAME_EMOJI_ENABLED)
  @javax.annotation.Nullable
  private Boolean emojiEnabled;

  public static final String SERIALIZED_NAME_GUARDRAILS = "guardrails";
  @SerializedName(SERIALIZED_NAME_GUARDRAILS)
  @javax.annotation.Nullable
  private List<AgentGuardrail> guardrails = new ArrayList<>();

  public static final String SERIALIZED_NAME_ID = "id";
  @SerializedName(SERIALIZED_NAME_ID)
  @javax.annotation.Nullable
  private String id;

  public static final String SERIALIZED_NAME_INSTRUCTIONS = "instructions";
  @SerializedName(SERIALIZED_NAME_INSTRUCTIONS)
  @javax.annotation.Nullable
  private String instructions;

  public static final String SERIALIZED_NAME_KNOWLEDGE_ITEM_COUNT = "knowledgeItemCount";
  @SerializedName(SERIALIZED_NAME_KNOWLEDGE_ITEM_COUNT)
  @javax.annotation.Nullable
  private Integer knowledgeItemCount;

  public static final String SERIALIZED_NAME_KNOWLEDGE_ITEMS = "knowledgeItems";
  @SerializedName(SERIALIZED_NAME_KNOWLEDGE_ITEMS)
  @javax.annotation.Nullable
  private List<AgentKnowledgeItem> knowledgeItems = new ArrayList<>();

  public static final String SERIALIZED_NAME_LANGUAGE = "language";
  @SerializedName(SERIALIZED_NAME_LANGUAGE)
  @javax.annotation.Nullable
  private String language;

  public static final String SERIALIZED_NAME_NAME = "name";
  @SerializedName(SERIALIZED_NAME_NAME)
  @javax.annotation.Nullable
  private String name;

  public static final String SERIALIZED_NAME_QUESTION_HANDLING = "questionHandling";
  @SerializedName(SERIALIZED_NAME_QUESTION_HANDLING)
  @javax.annotation.Nullable
  private AgentQuestionHandling questionHandling;

  public static final String SERIALIZED_NAME_REPLY_LENGTH = "replyLength";
  @SerializedName(SERIALIZED_NAME_REPLY_LENGTH)
  @javax.annotation.Nullable
  private AgentReplyLength replyLength;

  public static final String SERIALIZED_NAME_ROLE = "role";
  @SerializedName(SERIALIZED_NAME_ROLE)
  @javax.annotation.Nullable
  private AgentRole role;

  public static final String SERIALIZED_NAME_STYLE_NOTES = "styleNotes";
  @SerializedName(SERIALIZED_NAME_STYLE_NOTES)
  @javax.annotation.Nullable
  private String styleNotes;

  public static final String SERIALIZED_NAME_TONE = "tone";
  @SerializedName(SERIALIZED_NAME_TONE)
  @javax.annotation.Nullable
  private AgentTone tone;

  public static final String SERIALIZED_NAME_UPDATED_AT = "updatedAt";
  @SerializedName(SERIALIZED_NAME_UPDATED_AT)
  @javax.annotation.Nullable
  private OffsetDateTime updatedAt;

  public static final String SERIALIZED_NAME_USAGES = "usages";
  @SerializedName(SERIALIZED_NAME_USAGES)
  @javax.annotation.Nullable
  private List<AgentUsage> usages = new ArrayList<>();

  public static final String SERIALIZED_NAME_WORKSPACE_ID = "workspaceId";
  @SerializedName(SERIALIZED_NAME_WORKSPACE_ID)
  @javax.annotation.Nullable
  private String workspaceId;

  public Agent() {
  }

  public Agent(
     OffsetDateTime createdAt, 
     String id, 
     Integer knowledgeItemCount, 
     List<AgentKnowledgeItem> knowledgeItems, 
     OffsetDateTime updatedAt, 
     List<AgentUsage> usages, 
     String workspaceId
  ) {
    this();
    this.createdAt = createdAt;
    this.id = id;
    this.knowledgeItemCount = knowledgeItemCount;
    this.knowledgeItems = knowledgeItems;
    this.updatedAt = updatedAt;
    this.usages = usages;
    this.workspaceId = workspaceId;
  }

  /**
   * When the agent was created.
   * @return createdAt
   */
  @javax.annotation.Nullable
  public OffsetDateTime getCreatedAt() {
    return createdAt;
  }



  public Agent customRules(@javax.annotation.Nullable String customRules) {
    this.customRules = customRules;
    return this;
  }

  /**
   * Free-text rules the agent never breaks, on top of the guardrails.
   * @return customRules
   */
  @javax.annotation.Nullable
  public String getCustomRules() {
    return customRules;
  }

  public void setCustomRules(@javax.annotation.Nullable String customRules) {
    this.customRules = customRules;
  }


  public Agent emojiEnabled(@javax.annotation.Nullable Boolean emojiEnabled) {
    this.emojiEnabled = emojiEnabled;
    return this;
  }

  /**
   * Whether the agent may use emoji.
   * @return emojiEnabled
   */
  @javax.annotation.Nullable
  public Boolean getEmojiEnabled() {
    return emojiEnabled;
  }

  public void setEmojiEnabled(@javax.annotation.Nullable Boolean emojiEnabled) {
    this.emojiEnabled = emojiEnabled;
  }


  public Agent guardrails(@javax.annotation.Nullable List<AgentGuardrail> guardrails) {
    this.guardrails = guardrails;
    return this;
  }

  public Agent addGuardrailsItem(AgentGuardrail guardrailsItem) {
    if (this.guardrails == null) {
      this.guardrails = new ArrayList<>();
    }
    this.guardrails.add(guardrailsItem);
    return this;
  }

  /**
   * The preset rules the agent never breaks.
   * @return guardrails
   */
  @javax.annotation.Nullable
  public List<AgentGuardrail> getGuardrails() {
    return guardrails;
  }

  public void setGuardrails(@javax.annotation.Nullable List<AgentGuardrail> guardrails) {
    this.guardrails = guardrails;
  }


  /**
   * The unique identifier of the agent (UUID).
   * @return id
   */
  @javax.annotation.Nullable
  public String getId() {
    return id;
  }



  public Agent instructions(@javax.annotation.Nullable String instructions) {
    this.instructions = instructions;
    return this;
  }

  /**
   * Free-text instructions that refine the role: who the business is, what matters to it.
   * @return instructions
   */
  @javax.annotation.Nullable
  public String getInstructions() {
    return instructions;
  }

  public void setInstructions(@javax.annotation.Nullable String instructions) {
    this.instructions = instructions;
  }


  /**
   * How many knowledge items the agent has.
   * @return knowledgeItemCount
   */
  @javax.annotation.Nullable
  public Integer getKnowledgeItemCount() {
    return knowledgeItemCount;
  }



  /**
   * The agent&#39;s knowledge items, oldest first. Getting one agent returns them with their content; listing agents leaves them out.
   * @return knowledgeItems
   */
  @javax.annotation.Nullable
  public List<AgentKnowledgeItem> getKnowledgeItems() {
    return knowledgeItems;
  }



  public Agent language(@javax.annotation.Nullable String language) {
    this.language = language;
    return this;
  }

  /**
   * ISO 639-1 code of the language the agent always speaks. Empty matches the visitor&#39;s language.
   * @return language
   */
  @javax.annotation.Nullable
  public String getLanguage() {
    return language;
  }

  public void setLanguage(@javax.annotation.Nullable String language) {
    this.language = language;
  }


  public Agent name(@javax.annotation.Nullable String name) {
    this.name = name;
    return this;
  }

  /**
   * The agent&#39;s name, shown to the workspace and used by the agent to introduce itself.
   * @return name
   */
  @javax.annotation.Nullable
  public String getName() {
    return name;
  }

  public void setName(@javax.annotation.Nullable String name) {
    this.name = name;
  }


  public Agent questionHandling(@javax.annotation.Nullable AgentQuestionHandling questionHandling) {
    this.questionHandling = questionHandling;
    return this;
  }

  /**
   * What the agent does when a visitor asks it something.
   * @return questionHandling
   */
  @javax.annotation.Nullable
  public AgentQuestionHandling getQuestionHandling() {
    return questionHandling;
  }

  public void setQuestionHandling(@javax.annotation.Nullable AgentQuestionHandling questionHandling) {
    this.questionHandling = questionHandling;
  }


  public Agent replyLength(@javax.annotation.Nullable AgentReplyLength replyLength) {
    this.replyLength = replyLength;
    return this;
  }

  /**
   * How long the agent&#39;s messages are.
   * @return replyLength
   */
  @javax.annotation.Nullable
  public AgentReplyLength getReplyLength() {
    return replyLength;
  }

  public void setReplyLength(@javax.annotation.Nullable AgentReplyLength replyLength) {
    this.replyLength = replyLength;
  }


  public Agent role(@javax.annotation.Nullable AgentRole role) {
    this.role = role;
    return this;
  }

  /**
   * The job the agent does.
   * @return role
   */
  @javax.annotation.Nullable
  public AgentRole getRole() {
    return role;
  }

  public void setRole(@javax.annotation.Nullable AgentRole role) {
    this.role = role;
  }


  public Agent styleNotes(@javax.annotation.Nullable String styleNotes) {
    this.styleNotes = styleNotes;
    return this;
  }

  /**
   * Free-text notes that refine the tone.
   * @return styleNotes
   */
  @javax.annotation.Nullable
  public String getStyleNotes() {
    return styleNotes;
  }

  public void setStyleNotes(@javax.annotation.Nullable String styleNotes) {
    this.styleNotes = styleNotes;
  }


  public Agent tone(@javax.annotation.Nullable AgentTone tone) {
    this.tone = tone;
    return this;
  }

  /**
   * How the agent sounds.
   * @return tone
   */
  @javax.annotation.Nullable
  public AgentTone getTone() {
    return tone;
  }

  public void setTone(@javax.annotation.Nullable AgentTone tone) {
    this.tone = tone;
  }


  /**
   * When the agent was last updated.
   * @return updatedAt
   */
  @javax.annotation.Nullable
  public OffsetDateTime getUpdatedAt() {
    return updatedAt;
  }



  /**
   * The workflow steps that talk through this agent. An agent in use cannot be deleted.
   * @return usages
   */
  @javax.annotation.Nullable
  public List<AgentUsage> getUsages() {
    return usages;
  }



  /**
   * The workspace the agent belongs to (UUID).
   * @return workspaceId
   */
  @javax.annotation.Nullable
  public String getWorkspaceId() {
    return workspaceId;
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
   * @return the Agent instance itself
   */
  public Agent putAdditionalProperty(String key, Object value) {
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
    Agent agent = (Agent) o;
    return Objects.equals(this.createdAt, agent.createdAt) &&
        Objects.equals(this.customRules, agent.customRules) &&
        Objects.equals(this.emojiEnabled, agent.emojiEnabled) &&
        Objects.equals(this.guardrails, agent.guardrails) &&
        Objects.equals(this.id, agent.id) &&
        Objects.equals(this.instructions, agent.instructions) &&
        Objects.equals(this.knowledgeItemCount, agent.knowledgeItemCount) &&
        Objects.equals(this.knowledgeItems, agent.knowledgeItems) &&
        Objects.equals(this.language, agent.language) &&
        Objects.equals(this.name, agent.name) &&
        Objects.equals(this.questionHandling, agent.questionHandling) &&
        Objects.equals(this.replyLength, agent.replyLength) &&
        Objects.equals(this.role, agent.role) &&
        Objects.equals(this.styleNotes, agent.styleNotes) &&
        Objects.equals(this.tone, agent.tone) &&
        Objects.equals(this.updatedAt, agent.updatedAt) &&
        Objects.equals(this.usages, agent.usages) &&
        Objects.equals(this.workspaceId, agent.workspaceId)&&
        Objects.equals(this.additionalProperties, agent.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(createdAt, customRules, emojiEnabled, guardrails, id, instructions, knowledgeItemCount, knowledgeItems, language, name, questionHandling, replyLength, role, styleNotes, tone, updatedAt, usages, workspaceId, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class Agent {\n");
    sb.append("    createdAt: ").append(toIndentedString(createdAt)).append("\n");
    sb.append("    customRules: ").append(toIndentedString(customRules)).append("\n");
    sb.append("    emojiEnabled: ").append(toIndentedString(emojiEnabled)).append("\n");
    sb.append("    guardrails: ").append(toIndentedString(guardrails)).append("\n");
    sb.append("    id: ").append(toIndentedString(id)).append("\n");
    sb.append("    instructions: ").append(toIndentedString(instructions)).append("\n");
    sb.append("    knowledgeItemCount: ").append(toIndentedString(knowledgeItemCount)).append("\n");
    sb.append("    knowledgeItems: ").append(toIndentedString(knowledgeItems)).append("\n");
    sb.append("    language: ").append(toIndentedString(language)).append("\n");
    sb.append("    name: ").append(toIndentedString(name)).append("\n");
    sb.append("    questionHandling: ").append(toIndentedString(questionHandling)).append("\n");
    sb.append("    replyLength: ").append(toIndentedString(replyLength)).append("\n");
    sb.append("    role: ").append(toIndentedString(role)).append("\n");
    sb.append("    styleNotes: ").append(toIndentedString(styleNotes)).append("\n");
    sb.append("    tone: ").append(toIndentedString(tone)).append("\n");
    sb.append("    updatedAt: ").append(toIndentedString(updatedAt)).append("\n");
    sb.append("    usages: ").append(toIndentedString(usages)).append("\n");
    sb.append("    workspaceId: ").append(toIndentedString(workspaceId)).append("\n");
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
    openapiFields = new HashSet<String>(Arrays.asList("createdAt", "customRules", "emojiEnabled", "guardrails", "id", "instructions", "knowledgeItemCount", "knowledgeItems", "language", "name", "questionHandling", "replyLength", "role", "styleNotes", "tone", "updatedAt", "usages", "workspaceId"));

    // a set of required properties/fields (JSON key names)
    openapiRequiredFields = new HashSet<String>(0);
  }

  /**
   * Validates the JSON Element and throws an exception if issues found
   *
   * @param jsonElement JSON Element
   * @throws IOException if the JSON Element is invalid with respect to Agent
   */
  public static void validateJsonElement(JsonElement jsonElement) throws IOException {
      if (jsonElement == null) {
        if (!Agent.openapiRequiredFields.isEmpty()) { // has required fields but JSON element is null
          throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "The required field(s) %s in Agent is not found in the empty JSON string", Agent.openapiRequiredFields.toString()));
        }
      }
        JsonObject jsonObj = jsonElement.getAsJsonObject();
      if ((jsonObj.get("customRules") != null && !jsonObj.get("customRules").isJsonNull()) && !jsonObj.get("customRules").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `customRules` to be a primitive type in the JSON string but got `%s`", jsonObj.get("customRules").toString()));
      }
      // ensure the optional json data is an array if present
      if (jsonObj.get("guardrails") != null && !jsonObj.get("guardrails").isJsonNull() && !jsonObj.get("guardrails").isJsonArray()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `guardrails` to be an array in the JSON string but got `%s`", jsonObj.get("guardrails").toString()));
      }
      if ((jsonObj.get("id") != null && !jsonObj.get("id").isJsonNull()) && !jsonObj.get("id").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `id` to be a primitive type in the JSON string but got `%s`", jsonObj.get("id").toString()));
      }
      if ((jsonObj.get("instructions") != null && !jsonObj.get("instructions").isJsonNull()) && !jsonObj.get("instructions").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `instructions` to be a primitive type in the JSON string but got `%s`", jsonObj.get("instructions").toString()));
      }
      if (jsonObj.get("knowledgeItems") != null && !jsonObj.get("knowledgeItems").isJsonNull()) {
        JsonArray jsonArrayknowledgeItems = jsonObj.getAsJsonArray("knowledgeItems");
        if (jsonArrayknowledgeItems != null) {
          // ensure the json data is an array
          if (!jsonObj.get("knowledgeItems").isJsonArray()) {
            throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `knowledgeItems` to be an array in the JSON string but got `%s`", jsonObj.get("knowledgeItems").toString()));
          }

          // validate the optional field `knowledgeItems` (array)
          for (int i = 0; i < jsonArrayknowledgeItems.size(); i++) {
            AgentKnowledgeItem.validateJsonElement(jsonArrayknowledgeItems.get(i));
          };
        }
      }
      if ((jsonObj.get("language") != null && !jsonObj.get("language").isJsonNull()) && !jsonObj.get("language").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `language` to be a primitive type in the JSON string but got `%s`", jsonObj.get("language").toString()));
      }
      if ((jsonObj.get("name") != null && !jsonObj.get("name").isJsonNull()) && !jsonObj.get("name").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `name` to be a primitive type in the JSON string but got `%s`", jsonObj.get("name").toString()));
      }
      // validate the optional field `questionHandling`
      if (jsonObj.get("questionHandling") != null && !jsonObj.get("questionHandling").isJsonNull()) {
        AgentQuestionHandling.validateJsonElement(jsonObj.get("questionHandling"));
      }
      // validate the optional field `replyLength`
      if (jsonObj.get("replyLength") != null && !jsonObj.get("replyLength").isJsonNull()) {
        AgentReplyLength.validateJsonElement(jsonObj.get("replyLength"));
      }
      // validate the optional field `role`
      if (jsonObj.get("role") != null && !jsonObj.get("role").isJsonNull()) {
        AgentRole.validateJsonElement(jsonObj.get("role"));
      }
      if ((jsonObj.get("styleNotes") != null && !jsonObj.get("styleNotes").isJsonNull()) && !jsonObj.get("styleNotes").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `styleNotes` to be a primitive type in the JSON string but got `%s`", jsonObj.get("styleNotes").toString()));
      }
      // validate the optional field `tone`
      if (jsonObj.get("tone") != null && !jsonObj.get("tone").isJsonNull()) {
        AgentTone.validateJsonElement(jsonObj.get("tone"));
      }
      if (jsonObj.get("usages") != null && !jsonObj.get("usages").isJsonNull()) {
        JsonArray jsonArrayusages = jsonObj.getAsJsonArray("usages");
        if (jsonArrayusages != null) {
          // ensure the json data is an array
          if (!jsonObj.get("usages").isJsonArray()) {
            throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `usages` to be an array in the JSON string but got `%s`", jsonObj.get("usages").toString()));
          }

          // validate the optional field `usages` (array)
          for (int i = 0; i < jsonArrayusages.size(); i++) {
            AgentUsage.validateJsonElement(jsonArrayusages.get(i));
          };
        }
      }
      if ((jsonObj.get("workspaceId") != null && !jsonObj.get("workspaceId").isJsonNull()) && !jsonObj.get("workspaceId").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `workspaceId` to be a primitive type in the JSON string but got `%s`", jsonObj.get("workspaceId").toString()));
      }
  }

  public static class CustomTypeAdapterFactory implements TypeAdapterFactory {
    @SuppressWarnings("unchecked")
    @Override
    public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> type) {
       if (!Agent.class.isAssignableFrom(type.getRawType())) {
         return null; // this class only serializes 'Agent' and its subtypes
       }
       final TypeAdapter<JsonElement> elementAdapter = gson.getAdapter(JsonElement.class);
       final TypeAdapter<Agent> thisAdapter
                        = gson.getDelegateAdapter(this, TypeToken.get(Agent.class));

       return (TypeAdapter<T>) new TypeAdapter<Agent>() {
           @Override
           public void write(JsonWriter out, Agent value) throws IOException {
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
           public Agent read(JsonReader in) throws IOException {
             JsonElement jsonElement = elementAdapter.read(in);
             validateJsonElement(jsonElement);
             JsonObject jsonObj = jsonElement.getAsJsonObject();
             // store additional fields in the deserialized instance
             Agent instance = thisAdapter.fromJsonTree(jsonObj);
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
   * Create an instance of Agent given an JSON string
   *
   * @param jsonString JSON string
   * @return An instance of Agent
   * @throws IOException if the JSON string is invalid with respect to Agent
   */
  public static Agent fromJson(String jsonString) throws IOException {
    return JSON.getGson().fromJson(jsonString, Agent.class);
  }

  /**
   * Convert an instance of Agent to an JSON string
   *
   * @return JSON string
   */
  public String toJson() {
    return JSON.getGson().toJson(this);
  }
}

