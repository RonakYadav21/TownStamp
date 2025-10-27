package com.townstamp.delegate;

import com.townstamp.APIs.Table.TablesApiDelegate;
import com.townstamp.entityDTO.ErrorResponse;
import com.townstamp.entityDTO.TableEntityDTO;
import com.townstamp.entityDTO.UnifiedApiResponse;
import com.townstamp.entityDTO.TableCreationDTO;
import com.townstamp.service.TableService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class TableApiDelegateImpl implements TablesApiDelegate {

    private final TableService tableService;

    public TableApiDelegateImpl(TableService tableService) {
        this.tableService = tableService;
    }

    @PreAuthorize("hasRole('USER')")
    @Override
    public ResponseEntity<UnifiedApiResponse> createTable(String xTenantID, TableCreationDTO tableCreationDTO) {
        TableEntityDTO table = tableService.createTable(tableCreationDTO);

        UnifiedApiResponse response = new UnifiedApiResponse();
        ErrorResponse meta = new ErrorResponse()
                .error(null)
                .responseCode(HttpStatus.CREATED.value());
        response.setMeta(meta); // implement setMeta method in DTO
        response.setData(table);

        return ResponseEntity.ok(response);
    }

    @PreAuthorize("hasRole('USER')")
    @Override
    public ResponseEntity<UnifiedApiResponse> deleteTable(String xTenantID, Integer id) {
        boolean deleted = tableService.deleteTable(id);

        UnifiedApiResponse response = new UnifiedApiResponse();
        ErrorResponse meta = new ErrorResponse();

        if (deleted) {
            meta.error("SUCCESS")
                    .httpResponse("OK")
                    .responseCode(HttpStatus.OK.value());
        } else {
            meta.error("Table not found or already deleted")
                    .httpResponse("NOT_FOUND")
                    .responseCode(HttpStatus.NOT_FOUND.value());
        }

        response.setMeta(meta);
        response.setData(null);

        return ResponseEntity.status(deleted ? HttpStatus.OK : HttpStatus.NOT_FOUND).body(response);
    }

//    @Override
//    public ResponseEntity<UnifiedApiResponse> getAllTables(String xTenantID) {
//        List<TableEntityDTO> tables = tableService.getAllTables();
//
//        UnifiedApiResponse response = new UnifiedApiResponse();
//        ErrorResponse meta = new ErrorResponse()
//                .error("SUCCESS")
//                .httpResponse("OK")
//                .responseCode(HttpStatus.OK.value());
//        response.setMeta(meta);
//        response.setData(tables);
//
//        return ResponseEntity.ok(response);
//    }


    @Override
    public ResponseEntity<UnifiedApiResponse> getAllTables(String xTenantID, Integer page, Integer size, String city, String state, String venueType, String theme, String genderPreference, Boolean isPremium, LocalDate fromDate, LocalDate toDate, String search, String sortBy, String orderBy) {
            String sortField = (sortBy != null && !sortBy.isEmpty()) ? sortBy : "createdAt";
            Sort.Direction direction = (orderBy != null && orderBy.equalsIgnoreCase("asc"))
                    ? Sort.Direction.ASC
                    : Sort.Direction.DESC;
            Pageable pageable = PageRequest.of(page, size, Sort.by(direction, sortField));

            Page<TableEntityDTO> tables = tableService.filterTables(
                    city, state, venueType, theme, genderPreference, isPremium, fromDate, toDate, search, pageable
            );

            UnifiedApiResponse response = new UnifiedApiResponse();
            ErrorResponse meta = new ErrorResponse()
                    .error("SUCCESS")
                    .httpResponse("OK")
                    .responseCode(HttpStatus.OK.value());
            response.setMeta(meta);
            response.setData(tables);

            return ResponseEntity.ok(response);

    }

    @Override
    public ResponseEntity<UnifiedApiResponse> getTableById(String xTenantID, Integer id) {
        TableEntityDTO table = tableService.getTableById(id);

        UnifiedApiResponse response = new UnifiedApiResponse();
        ErrorResponse meta = new ErrorResponse();

        if (table != null) {
            meta.error("SUCCESS")
                    .httpResponse("OK")
                    .responseCode(HttpStatus.OK.value());
            response.setData(table);
        } else {
            meta.error("Table not found")
                    .httpResponse("NOT_FOUND")
                    .responseCode(HttpStatus.NOT_FOUND.value());
            response.setData(null);
        }

        response.setMeta(meta);
        return ResponseEntity.status(table != null ? HttpStatus.OK : HttpStatus.NOT_FOUND).body(response);
    }

    @PreAuthorize("hasRole('USER')")
    @Override
    public ResponseEntity<UnifiedApiResponse> updateTable(String xTenantID, Integer id, TableCreationDTO tableCreationDTO) {
        TableEntityDTO updatedTable = tableService.updateTable(id, tableCreationDTO);

        UnifiedApiResponse response = new UnifiedApiResponse();
        ErrorResponse meta = new ErrorResponse();

        if (updatedTable != null) {
            meta.error("SUCCESS")
                    .httpResponse("OK")
                    .responseCode(HttpStatus.OK.value());
            response.setData(updatedTable);
        } else {
            meta.error("Table not found")
                    .httpResponse("NOT_FOUND")
                    .responseCode(HttpStatus.NOT_FOUND.value());
            response.setData(null);
        }

        response.setMeta(meta);
        return ResponseEntity.status(updatedTable != null ? HttpStatus.OK : HttpStatus.NOT_FOUND).body(response);
    }
}
