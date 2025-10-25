package com.townstamp.delegate;

import com.townstamp.APIs.Table.TablesApiDelegate;
import com.townstamp.APIs.UserSubscription.UserSubscriptionApiDelegate;
import com.townstamp.entity.TableEntity;
import com.townstamp.entityDTO.ErrorResponse;
import com.townstamp.entityDTO.TableCreationDTO;
import com.townstamp.entityDTO.UnifiedApiResponse;
import com.townstamp.entityDTO.UserSubscriptionDTO;
import com.townstamp.service.TableService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;

@Service
public class TableApiDelegateImpl implements TablesApiDelegate {

    private final TableService tableService;

    public TableApiDelegateImpl(TableService tableService) {
        this.tableService = tableService;
    }

    @PreAuthorize("hasRole('Administrator')")
    @Override
    public ResponseEntity<UnifiedApiResponse> createTable(String xTenantID, TableCreationDTO tableCreationDTO) {
        TableEntity table = tableService.createTable(tableCreationDTO);

        UnifiedApiResponse response = new UnifiedApiResponse();
        ErrorResponse meta = new ErrorResponse()
                .error(null)
                .responseCode(HttpStatus.CREATED.value());
        response.setMeta(meta); // implement setMeta method in DTO
        response.setData(table);

        return ResponseEntity.ok(response);
    }

    @Override
    public ResponseEntity<Void> deleteTable(String xTenantID, Integer id) {
        return TablesApiDelegate.super.deleteTable(xTenantID, id);
    }

    @Override
    public ResponseEntity<UnifiedApiResponse> getAllTables(String xTenantID) {
        return TablesApiDelegate.super.getAllTables(xTenantID);
    }

    @Override
    public ResponseEntity<UnifiedApiResponse> getTableById(String xTenantID, Integer id) {
        return TablesApiDelegate.super.getTableById(xTenantID, id);
    }

    @Override
    public ResponseEntity<UnifiedApiResponse> updateTable(String xTenantID, Integer id, TableCreationDTO tableCreationDTO) {
        return TablesApiDelegate.super.updateTable(xTenantID, id, tableCreationDTO);
    }
}
