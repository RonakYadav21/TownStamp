package com.townstamp.repository;

import com.townstamp.entity.TableInvite;
import com.townstamp.entity.Signup;
import com.townstamp.entity.TableEntity;
import com.townstamp.enums.InviteStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TableInviteRepository extends JpaRepository<TableInvite, Long> {

    List<TableInvite> findByInvitedUserAndStatus(Signup invitedUser, InviteStatus status);

    List<TableInvite> findByTableAndStatus(TableEntity table, InviteStatus status);
}
