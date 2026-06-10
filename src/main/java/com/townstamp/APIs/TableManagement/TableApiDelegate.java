package com.townstamp.APIs.TableManagement;

import com.townstamp.entityDTO.TableChatSessionDTO;
import com.townstamp.entityDTO.TableInviteDTO;
import com.townstamp.entityDTO.UnifiedApiResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.context.request.NativeWebRequest;
import org.springframework.web.multipart.MultipartFile;

import jakarta.validation.constraints.*;
import jakarta.validation.Valid;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import jakarta.annotation.Generated;

/**
 * A delegate to be called by the {@link TableApiController}}.
 * Implement this interface with a {@link org.springframework.stereotype.Service} annotated class.
 */
@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2026-05-29T16:40:43.615448400+05:30[Asia/Calcutta]", comments = "Generator version: 7.11.0")
public interface TableApiDelegate {

    default Optional<NativeWebRequest> getRequest() {
        return Optional.empty();
    }

    /**
     * POST /table/{tableId}/sessions : Create a chat session
     *
     * @param xTenantID Tenant ID for multi-tenancy (required)
     * @param tableId  (required)
     * @param tableChatSessionDTO  (required)
     * @return Chat session created (status code 200)
     * @see TableApi#createTableChatSession
     */
    default ResponseEntity<UnifiedApiResponse> createTableChatSession(String xTenantID,
        Integer tableId,
        TableChatSessionDTO tableChatSessionDTO) {
        getRequest().ifPresent(request -> {
            for (MediaType mediaType: MediaType.parseMediaTypes(request.getHeader("Accept"))) {
                if (mediaType.isCompatibleWith(MediaType.valueOf("application/json"))) {
                    String exampleString = "{ \"data\" : { \"invitedUserId\" : 12 }, \"meta\" : { \"error\" : \"SUCCESS\", \"httpResponse\" : \"OK\", \"responseCode\" : 200 } }";
                    ApiUtil.setExampleResponse(request, "application/json", exampleString);
                    break;
                }
            }
        });
        return new ResponseEntity<>(HttpStatus.NOT_IMPLEMENTED);

    }

    /**
     * GET /table/{tableId}/activities : Get all activities for a table
     *
     * @param xTenantID Tenant ID for multi-tenancy (required)
     * @param tableId  (required)
     * @return List of activities (status code 200)
     * @see TableApi#getTableActivities
     */
    default ResponseEntity<UnifiedApiResponse> getTableActivities(String xTenantID,
        Integer tableId) {
        getRequest().ifPresent(request -> {
            for (MediaType mediaType: MediaType.parseMediaTypes(request.getHeader("Accept"))) {
                if (mediaType.isCompatibleWith(MediaType.valueOf("application/json"))) {
                    String exampleString = "{ \"data\" : { \"invitedUserId\" : 12 }, \"meta\" : { \"error\" : \"SUCCESS\", \"httpResponse\" : \"OK\", \"responseCode\" : 200 } }";
                    ApiUtil.setExampleResponse(request, "application/json", exampleString);
                    break;
                }
            }
        });
        return new ResponseEntity<>(HttpStatus.NOT_IMPLEMENTED);

    }

    /**
     * GET /table/{tableId}/sessions : Get chat sessions for a table
     *
     * @param xTenantID Tenant ID for multi-tenancy (required)
     * @param tableId  (required)
     * @return List of chat sessions (status code 200)
     * @see TableApi#getTableChatSessions
     */
    default ResponseEntity<UnifiedApiResponse> getTableChatSessions(String xTenantID,
        Integer tableId) {
        getRequest().ifPresent(request -> {
            for (MediaType mediaType: MediaType.parseMediaTypes(request.getHeader("Accept"))) {
                if (mediaType.isCompatibleWith(MediaType.valueOf("application/json"))) {
                    String exampleString = "{ \"data\" : { \"invitedUserId\" : 12 }, \"meta\" : { \"error\" : \"SUCCESS\", \"httpResponse\" : \"OK\", \"responseCode\" : 200 } }";
                    ApiUtil.setExampleResponse(request, "application/json", exampleString);
                    break;
                }
            }
        });
        return new ResponseEntity<>(HttpStatus.NOT_IMPLEMENTED);

    }

    /**
     * GET /table/{tableId}/invites : Get invites for a table
     *
     * @param xTenantID Tenant ID for multi-tenancy (required)
     * @param tableId  (required)
     * @return List of invites (status code 200)
     * @see TableApi#getTableInvites
     */
    default ResponseEntity<UnifiedApiResponse> getTableInvites(String xTenantID,
        Integer tableId) {
        getRequest().ifPresent(request -> {
            for (MediaType mediaType: MediaType.parseMediaTypes(request.getHeader("Accept"))) {
                if (mediaType.isCompatibleWith(MediaType.valueOf("application/json"))) {
                    String exampleString = "{ \"data\" : { \"invitedUserId\" : 12 }, \"meta\" : { \"error\" : \"SUCCESS\", \"httpResponse\" : \"OK\", \"responseCode\" : 200 } }";
                    ApiUtil.setExampleResponse(request, "application/json", exampleString);
                    break;
                }
            }
        });
        return new ResponseEntity<>(HttpStatus.NOT_IMPLEMENTED);

    }

    /**
     * POST /table/{tableId}/invites : Send an invite to a user
     *
     * @param xTenantID Tenant ID for multi-tenancy (required)
     * @param tableId  (required)
     * @param tableInviteDTO  (required)
     * @return Invite sent successfully (status code 200)
     * @see TableApi#sendTableInvite
     */
    default ResponseEntity<UnifiedApiResponse> sendTableInvite(String xTenantID,
        Integer tableId,
        TableInviteDTO tableInviteDTO) {
        getRequest().ifPresent(request -> {
            for (MediaType mediaType: MediaType.parseMediaTypes(request.getHeader("Accept"))) {
                if (mediaType.isCompatibleWith(MediaType.valueOf("application/json"))) {
                    String exampleString = "{ \"data\" : { \"invitedUserId\" : 12 }, \"meta\" : { \"error\" : \"SUCCESS\", \"httpResponse\" : \"OK\", \"responseCode\" : 200 } }";
                    ApiUtil.setExampleResponse(request, "application/json", exampleString);
                    break;
                }
            }
        });
        return new ResponseEntity<>(HttpStatus.NOT_IMPLEMENTED);

    }

}
