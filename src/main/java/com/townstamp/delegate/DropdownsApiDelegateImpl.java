package com.townstamp.delegate;

import com.townstamp.APIs.UserProfile.DropdownsApiDelegate;
import com.townstamp.enums.Occupation;
import com.townstamp.enums.RelationshipStatus;
import com.townstamp.enums.Religion;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class DropdownsApiDelegateImpl implements DropdownsApiDelegate {

    @Override
    public ResponseEntity<List<String>> dropdownsRelationshipStatusGet() {
        List<String> statuses = Arrays.stream(RelationshipStatus.values())
                .map(Enum::name)
                .collect(Collectors.toList());
        return ResponseEntity.ok(statuses);
    }

    @Override
    public ResponseEntity<List<String>> dropdownsOccupationsGet() {
        // Return all enum values as list of strings
        List<String> occupations = Arrays.stream(Occupation.values())
                .map(Enum::name)
                .collect(Collectors.toList());
        return ResponseEntity.ok(occupations);
    }

    @Override
    public ResponseEntity<List<String>> dropdownsReligionsGet() {
        // Return all enum values as list of strings
        List<String> religions = Arrays.stream(Religion.values())
                .map(Enum::name)
                .collect(Collectors.toList());
        return ResponseEntity.ok(religions);
    }
}
