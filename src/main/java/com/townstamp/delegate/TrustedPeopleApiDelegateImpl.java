//package com.townstamp.delegate;
//
//import com.townstamp.APIs.TrustedPeople.TrustedPeopleApiDelegate;
//import com.townstamp.entity.TrustedPeople;
//import com.townstamp.entityDTO.TrustedPeopleRequestDTO;
//import com.townstamp.entityDTO.TrustedPeopleResponseDTO;
//import com.townstamp.entityDTO.UnifiedApiResponse;
//import com.townstamp.entityDTO.ErrorResponse;
//import com.townstamp.service.TrustedPeopleService;
//import com.townstamp.mapper.TrustedPeopleMapper;
//import com.townstamp.enums.Relation;
//
//import org.springframework.http.HttpStatus;
//import org.springframework.http.ResponseEntity;
//import org.springframework.stereotype.Service;
//
//import java.util.List;
//import java.util.Optional;
//import java.util.Arrays;
//import java.util.stream.Collectors;
//
//@Service
//public class TrustedPeopleApiDelegateImpl implements TrustedPeopleApiDelegate {
//
//    private final TrustedPeopleService trustedPeopleService;
//    private final TrustedPeopleMapper mapper;
//
//    public TrustedPeopleApiDelegateImpl(TrustedPeopleService trustedPeopleService, TrustedPeopleMapper mapper) {
//        this.trustedPeopleService = trustedPeopleService;
//        this.mapper = mapper;
//    }
//
//    // ✅ Create Trusted Person
//    @Override
//    public ResponseEntity<UnifiedApiResponse> createTrustedPerson(String xTenantID, TrustedPeopleRequestDTO dto) {
//        TrustedPeople entity = mapper.toEntity(dto);
//        TrustedPeople created = trustedPeopleService.createTrustedPerson(entity);
//
//        UnifiedApiResponse response = new UnifiedApiResponse();
//        response.setData(mapper.toDto(created));
//        response.setMeta(new ErrorResponse()
//                .error(null)
//                .httpResponse(HttpStatus.CREATED.name())
//                .responseCode(HttpStatus.CREATED.value()));
//
//        return new ResponseEntity<>(response, HttpStatus.CREATED);
//    }
//
//    // ✅ Get All Trusted People
//    @Override
//    public ResponseEntity<UnifiedApiResponse> getAllTrustedPeople(String xTenantID) {
//        List<TrustedPeople> list = trustedPeopleService.getAllTrustedPeople();
//
//        UnifiedApiResponse response = new UnifiedApiResponse();
//        response.setData(mapper.toDto(list));
//        response.setMeta(new ErrorResponse()
//                .error(null)
//                .httpResponse(HttpStatus.OK.name())
//                .responseCode(HttpStatus.OK.value()));
//
//        return new ResponseEntity<>(response, HttpStatus.OK);
//    }
//
//    // ✅ Get Trusted People by User ID
//    @Override
//    public ResponseEntity<UnifiedApiResponse> getTrustedPeopleByUserId(String xTenantID, Long userId) {
//        List<TrustedPeople> list = trustedPeopleService.getTrustedPeopleByUserId(userId);
//
//        UnifiedApiResponse response = new UnifiedApiResponse();
//        ErrorResponse meta = new ErrorResponse();
//
//        if (list.isEmpty()) {
//            meta.error("No trusted people found for user ID " + userId)
//                    .httpResponse(HttpStatus.NOT_FOUND.name())
//                    .responseCode(HttpStatus.NOT_FOUND.value());
//            response.setMeta(meta);
//            return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
//        }
//
//        meta.error(null)
//                .httpResponse(HttpStatus.OK.name())
//                .responseCode(HttpStatus.OK.value());
//        response.setMeta(meta);
//        response.setData(mapper.toDto(list));
//
//        return new ResponseEntity<>(response, HttpStatus.OK);
//    }
//
//    // ✅ Get Trusted Person by ID
//    @Override
//    public ResponseEntity<UnifiedApiResponse> getTrustedPersonById(String xTenantID, Long id) {
//        Optional<TrustedPeople> optional = trustedPeopleService.getTrustedPersonById(id);
//
//        UnifiedApiResponse response = new UnifiedApiResponse();
//        ErrorResponse meta = new ErrorResponse();
//
//        if (optional.isPresent()) {
//            response.setData(mapper.toDto(optional.get()));
//            meta.error(null)
//                    .httpResponse(HttpStatus.OK.name())
//                    .responseCode(HttpStatus.OK.value());
//            response.setMeta(meta);
//            return new ResponseEntity<>(response, HttpStatus.OK);
//        } else {
//            meta.error("Trusted person not found")
//                    .httpResponse(HttpStatus.NOT_FOUND.name())
//                    .responseCode(HttpStatus.NOT_FOUND.value());
//            response.setMeta(meta);
//            return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
//        }
//    }
//
//    // ✅ Update Trusted Person
//    @Override
//    public ResponseEntity<UnifiedApiResponse> updateTrustedPerson(String xTenantID, Long id, TrustedPeopleRequestDTO dto) {
//        TrustedPeople entityToUpdate = mapper.toEntity(dto);
//        TrustedPeople updated = trustedPeopleService.updateTrustedPerson(id, entityToUpdate);
//
//        UnifiedApiResponse response = new UnifiedApiResponse();
//        response.setData(mapper.toDto(updated));
//        response.setMeta(new ErrorResponse()
//                .error(null)
//                .httpResponse(HttpStatus.OK.name())
//                .responseCode(HttpStatus.OK.value()));
//
//        return new ResponseEntity<>(response, HttpStatus.OK);
//    }
//
//    // ✅ Delete Trusted Person
//    @Override
//    public ResponseEntity<Void> deleteTrustedPerson(String xTenantID, Long id) {
//        trustedPeopleService.deleteTrustedPerson(id);
//        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
//    }
//
//    // ✅ Get All Relation Types (from Enum)
//    @Override
//    public ResponseEntity<List<String>> getAllRelations() {
//        List<String> relations = Arrays.stream(Relation.values())
//                .map(Enum::name)
//                .collect(Collectors.toList());
//        return new ResponseEntity<>(relations, HttpStatus.OK);
//    }
//
//
//}
