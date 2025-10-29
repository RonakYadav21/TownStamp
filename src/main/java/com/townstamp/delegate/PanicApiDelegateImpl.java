package com.townstamp.delegate;

import com.townstamp.APIs.PanicAlert.PanicApiDelegate;
import com.townstamp.entityDTO.PanicRequestDTO;
import com.townstamp.entityDTO.PanicResponseDTO;
import com.townstamp.entityDTO.UnifiedApiResponse;
import com.townstamp.entityDTO.ErrorResponse;
import com.townstamp.service.TrustedPeopleService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PanicApiDelegateImpl implements PanicApiDelegate {

    private final TrustedPeopleService trustedPeopleService;

    @Override
    public ResponseEntity<UnifiedApiResponse> sendPanicAlert(String xTenantID, PanicRequestDTO panicRequestDTO) {
        PanicResponseDTO responseDTO = trustedPeopleService.sendPanicAlert(panicRequestDTO);

        ErrorResponse meta = new ErrorResponse();
        meta.setError(null);
        meta.setResponseCode(HttpStatus.OK.value());
        meta.setHttpResponse(HttpStatus.OK.name());

        UnifiedApiResponse response = new UnifiedApiResponse();
        response.setMeta(meta);
        response.setData(responseDTO);

        return new ResponseEntity<>(response, HttpStatus.OK);
    }
}
