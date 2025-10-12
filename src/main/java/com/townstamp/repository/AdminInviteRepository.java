//package com.townstamp.repository;
//
//import com.armory.WeaponVault.entity.AdminInvite;
//import org.springframework.data.jpa.repository.JpaRepository;
//import org.springframework.data.jpa.repository.Query;
//import org.springframework.data.repository.query.Param;
//import org.springframework.stereotype.Repository;
//
//import java.util.List;
//import java.util.Optional;
//
//@Repository
//public interface AdminInviteRepository extends JpaRepository<AdminInvite, Long> {
//
//    @Query(value = "SELECT * FROM public.admin_invites a WHERE " +
//            "LOWER(SUBSTRING(a.email, POSITION('@' IN a.email) + 1)) = LOWER(:domain) " +
//            "ORDER BY a.created_at DESC " +
//            "LIMIT 1",
//            nativeQuery = true)
//    Optional<AdminInvite> findFirstByEmailDomainOrderByCreatedAtDesc( @Param("domain") String domain);
//
//    Optional<AdminInvite> findFirstByEmailOrderByCreatedAtDesc(String email);
//    List<AdminInvite> findByOrganization_OrganizationId(Long organizationId);
//    Optional<AdminInvite> findByToken(String token);
//
////    List<AdminInvite> findByStatus(String status);
//
//}
