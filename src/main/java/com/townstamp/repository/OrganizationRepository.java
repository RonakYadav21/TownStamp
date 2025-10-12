//    package com.townstamp.repository;
//
//    import com.armory.WeaponVault.entity.Organization;
//    import org.springframework.data.jpa.repository.JpaRepository;
//    import org.springframework.data.jpa.repository.Query;
//    import org.springframework.data.repository.query.Param;
//    import org.springframework.stereotype.Repository;
//
//    import java.util.List;
//    import java.util.Optional;
//
//    @Repository
//    public interface OrganizationRepository extends JpaRepository<Organization,Long> {
//        Organization findByOrganizationId(Long organizationId);
//        Organization findByOrganizationName(String organizationName);
//
//        @Query(value = "SELECT * FROM organization o WHERE " +
//                "LOWER(SUBSTRING(o.organization_details->>'email', POSITION('@' IN o.organization_details->>'email') + 1)) = LOWER(:domain) " +
//                "ORDER BY o.created_at DESC " +
//                "LIMIT 1",
//                nativeQuery = true)
//        Optional<Organization> findFirstByEmailDomainFromJsonb(@Param("domain") String domain);
//
//        @Query(value = "SELECT COUNT(*) FROM organization", nativeQuery = true)
//        public long getCount();
//
//        @Query("SELECT o.organizationName FROM Organization o WHERE o.status = :status")
//        List<String> findOrganizationNamesByStatus(@Param("status") String status);
//
//
//    }
