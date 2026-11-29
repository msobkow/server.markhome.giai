// Description: Java 25 Spring JPA Repository for SecTentGrpMemb

/*
 *	server.markhome.giai.BusModel
 *
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow
 *	
 *	Guided Intelligence Architecture Implementation BusModel - Business Application Model
 *	
 *	Copyright 2016-2027 Mark Stephen Sobkow
 *	
 *	This file is part of the Yorkton Code Fractal Business Model.
 *	
 *	Guided Intelligence Architecture Implementation BusModel - Business Application Model
 *	is available under dual commercial license from Mark Stephen Sobkow, or under the terms
 *	of the GNU General Public License, Version 3 or later with classpath exception.
 *	
 *	Guided Intelligence Architecture Implementation BusModel - Business Application Model is
 *	free software: you can redistribute it and/or modify it under the terms of the GNU General
 *	Public License as published by the Free Software Foundation, either version 3 of the License, or
 *	(at your option) any later version.
 *	
 *	Guided Intelligence Architecture Implementation BusModel - Business Application Model is
 *	distributed in the hope that it will be useful, but WITHOUT ANY WARRANTY; without even
 *	the implied warranty of MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE express or
 *	implied unless required by Canadian Software Standards or International Law and Treaties.
 *	
 *	You should have received a copy of the GNU General Public License along with
 *	Guided Intelligence Architecture Implementation BusModel - Business Application Model.
 *	If not, see https://www.gnu.org/licenses/.
 *	
 *	If you wish to modify and use this code without publishing your changes, or integrate
 *	it with proprietary code, please contact Mark Stephen Sobkow for a commercial license
 *	at mark.sobkow@gmail.com
 *	
 */

package server.markhome.giai.v1_1.secure.secure.jpa;

import java.io.Serializable;
import java.math.*;
import java.time.*;
import java.util.*;
import jakarta.persistence.*;
import server.markhome.cf.*;
import server.markhome.cf.dbutil.*;
import server.markhome.cf.CFXmlUtil;
import org.apache.commons.codec.binaryCFCore64;
import org.apache.commons.text.StringEscapeUtils;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.transaction.annotation.Transactional;
import server.markhome.giai.v1_1.secure.secure.*;
import server.markhome.giai.v1_1.internet.internet.*;
import server.markhome.giai.v1_1.secure.secure.*;

/**
 *	JpaRepository for the SecureJpaSecTentGrpMemb entities defined in server.markhome.giai.v1_1.secure.secure.jpa.
 *	The manufactured repositories try to provide a rich, do-it-all interface to the JPA data store, with both object and argument-cored implementations of the interface defined.
 */
@Transactional(readOnly = true)
public interface SecureJpaSecTentGrpMembRepository extends JpaRepository<SecureJpaSecTentGrpMemb, SecureJpaSecTentGrpMembPKey> {

	@Transactional
	@Modifying
	SecureJpaSecTentGrpMemb save(SecureJpaSecTentGrpMemb obj);

	/**
	 *	Argument-cored get database instance for compatibility with the current MSS code factory code base.
	 *
	 *		@param requiredSecTentGrpId
	 *		@param requiredLoginId
	 *
	 *		@return The retrieved entity, usually from the JPA cache, or null if no such entity exists.
	 */
	@Query("select r from SecureJpaSecTentGrpMemb r where r.requiredContainerGroup.requiredSecTentGrpId = :secTentGrpId and r.requiredParentUser.requiredLoginId = :loginId")
	SecureJpaSecTentGrpMemb get(@Param("secTentGrpId") ICFKeyHash256 requiredSecTentGrpId,
		@Param("loginId") String requiredLoginId);

	/**
	 *	SecureSecTentGrpMembPKey based read method for object-cored access.
	 *
	 *		@param key The key of the entity to be read.
	 *
	 *		@return The entity read, usually from the JPA cache, or null if no such entity exists.
	 */
	default SecureJpaSecTentGrpMemb get(ISecureSecTentGrpMembPKey key) {
		return( get(key.getRequiredSecTentGrpId(), key.getRequiredLoginId()));
	}

	// SecureJpaSecTentGrpMemb specified index readers

	/**
	 *	Read zero or more entities into a List using the columns of the SecureSecTentGrpMembByTentGrpIdxKey as arguments.
	 *
	 *		@param requiredSecTentGrpId
	 *
	 *		@return List&lt;SecureJpaSecTentGrpMemb&gt; of the found entities, typically from the JPA cache, or an empty list if no such entities exist.
	 */
	@Query("select r from SecureJpaSecTentGrpMemb r where r.requiredContainerGroup.requiredSecTentGrpId = :secTentGrpId")
	List<SecureJpaSecTentGrpMemb> findByTentGrpIdx(@Param("secTentGrpId") ICFKeyHash256 requiredSecTentGrpId);

	/**
	 *	SecureSecTentGrpMembByTentGrpIdxKey entity list reader convenience method for object-cored access.
	 *
	 *		@param key The SecureSecTentGrpMembByTentGrpIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty, typically populated from the JPA cache.
	 */
	default List<SecureJpaSecTentGrpMemb> findByTentGrpIdx(ISecureSecTentGrpMembByTentGrpIdxKey key) {
		return( findByTentGrpIdx(key.getRequiredSecTentGrpId()));
	}

	/**
	 *	Read zero or more entities into a List using the columns of the SecureSecTentGrpMembByUserIdxKey as arguments.
	 *
	 *		@param requiredLoginId
	 *
	 *		@return List&lt;SecureJpaSecTentGrpMemb&gt; of the found entities, typically from the JPA cache, or an empty list if no such entities exist.
	 */
	@Query("select r from SecureJpaSecTentGrpMemb r where r.requiredParentUser.requiredLoginId = :loginId")
	List<SecureJpaSecTentGrpMemb> findByUserIdx(@Param("loginId") String requiredLoginId);

	/**
	 *	SecureSecTentGrpMembByUserIdxKey entity list reader convenience method for object-cored access.
	 *
	 *		@param key The SecureSecTentGrpMembByUserIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty, typically populated from the JPA cache.
	 */
	default List<SecureJpaSecTentGrpMemb> findByUserIdx(ISecureSecTentGrpMembByUserIdxKey key) {
		return( findByUserIdx(key.getRequiredLoginId()));
	}

	// SecureJpaSecTentGrpMemb specified delete-by-index methods

	/**
	 *	Argument-cored lock database entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredSecTentGrpId
	 *		@param requiredLoginId
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	@Transactional
	@Lock(LockModeType.WRITE)
	@Query("select r from SecureJpaSecTentGrpMemb r where r.requiredContainerGroup.requiredSecTentGrpId = :secTentGrpId and r.requiredParentUser.requiredLoginId = :loginId")
	SecureJpaSecTentGrpMemb lockByIdIdx(@Param("secTentGrpId") ICFKeyHash256 requiredSecTentGrpId,
		@Param("loginId") String requiredLoginId);

	/**
	 *	SecureSecTentGrpMembByIdIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	default SecureJpaSecTentGrpMemb lockByIdIdx(ISecureSecTentGrpMembPKey key) {
		return( lockByIdIdx(key.getRequiredSecTentGrpId(), key.getRequiredLoginId()));
	}

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredSecTentGrpId
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional
	@Lock(LockModeType.WRITE)
	@Query("select r from SecureJpaSecTentGrpMemb r where r.requiredContainerGroup.requiredSecTentGrpId = :secTentGrpId")
	List<SecureJpaSecTentGrpMemb> lockByTentGrpIdx(@Param("secTentGrpId") ICFKeyHash256 requiredSecTentGrpId);

	/**
	 *	SecureSecTentGrpMembByTentGrpIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	default List<SecureJpaSecTentGrpMemb> lockByTentGrpIdx(ISecureSecTentGrpMembByTentGrpIdxKey key) {
		return( lockByTentGrpIdx(key.getRequiredSecTentGrpId()));
	}

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredLoginId
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional
	@Lock(LockModeType.WRITE)
	@Query("select r from SecureJpaSecTentGrpMemb r where r.requiredParentUser.requiredLoginId = :loginId")
	List<SecureJpaSecTentGrpMemb> lockByUserIdx(@Param("loginId") String requiredLoginId);

	/**
	 *	SecureSecTentGrpMembByUserIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	default List<SecureJpaSecTentGrpMemb> lockByUserIdx(ISecureSecTentGrpMembByUserIdxKey key) {
		return( lockByUserIdx(key.getRequiredLoginId()));
	}

	// SecureJpaSecTentGrpMemb specified delete-by-index methods

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredSecTentGrpId
	 *		@param requiredLoginId
	 */
	@Transactional
	@Modifying
	@Query("delete from SecureJpaSecTentGrpMemb r where r.requiredContainerGroup.requiredSecTentGrpId = :secTentGrpId and r.requiredParentUser.requiredLoginId = :loginId")
	void deleteByIdIdx(@Param("secTentGrpId") ICFKeyHash256 requiredSecTentGrpId,
		@Param("loginId") String requiredLoginId);

	/**
	 *	SecureSecTentGrpMembByIdIdxKey based lock method for object-cored access.
	 *
	 *		@param key The SecureSecTentGrpMembByIdIdxKey of the entity to be locked.
	 */
	default void deleteByIdIdx(ISecureSecTentGrpMembPKey key) {
		deleteByIdIdx(key.getRequiredSecTentGrpId(), key.getRequiredLoginId());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredSecTentGrpId
	 */
	@Transactional
	@Modifying
	@Query("delete from SecureJpaSecTentGrpMemb r where r.requiredContainerGroup.requiredSecTentGrpId = :secTentGrpId")
	void deleteByTentGrpIdx(@Param("secTentGrpId") ICFKeyHash256 requiredSecTentGrpId);

	/**
	 *	SecureSecTentGrpMembByTentGrpIdxKey based lock method for object-cored access.
	 *
	 *		@param key The SecureSecTentGrpMembByTentGrpIdxKey of the entity to be locked.
	 */
	default void deleteByTentGrpIdx(ISecureSecTentGrpMembByTentGrpIdxKey key) {
		deleteByTentGrpIdx(key.getRequiredSecTentGrpId());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredLoginId
	 */
	@Transactional
	@Modifying
	@Query("delete from SecureJpaSecTentGrpMemb r where r.requiredParentUser.requiredLoginId = :loginId")
	void deleteByUserIdx(@Param("loginId") String requiredLoginId);

	/**
	 *	SecureSecTentGrpMembByUserIdxKey based lock method for object-cored access.
	 *
	 *		@param key The SecureSecTentGrpMembByUserIdxKey of the entity to be locked.
	 */
	default void deleteByUserIdx(ISecureSecTentGrpMembByUserIdxKey key) {
		deleteByUserIdx(key.getRequiredLoginId());
	}

}
