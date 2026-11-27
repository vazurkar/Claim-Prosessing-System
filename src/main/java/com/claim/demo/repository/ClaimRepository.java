package com.claim.demo.repository;

import java.util.Date;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.claim.demo.dto.ClaimDTO;
import com.claim.demo.entity.Claim;

public interface ClaimRepository extends JpaRepository<Claim, Long> {
    List<Claim> findByUser_UserId(Long userId);

	Claim save(Claim claim);
	
    List<Claim> findClaimsByClaimStatusAndLastUpdatedBefore(String status, Date lastUpdated);

}