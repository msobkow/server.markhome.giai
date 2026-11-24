// Description: Java 25 Spring JPA Repository for SecUser

/*
 *	server.markhome.giai.GiKb
 *
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow
 *	
 *	Guided Intelligence Architecture Implementation 1.1 Fractal GiKb
 *	
 *	Copyright 2016-2027 Mark Stephen Sobkow
 *	
 *	This file is part of the Guided Intelligence Architecture Implementation 1.1 Fractal GiKb.
 *	
 *	Guided Intelligence Architecture Implementation Fractal GiKb is available under dual commercial
 *	license from Mark Stephen Sobkow, or under the terms of the GNU General Public License, Version 3
 *	or later with classpath exception.
 *	
 *	Yorkton Code Fractal GiKb is free software: you can redistribute it and/or
 *	modify it under the terms of the GNU General Public License as published by the Free
 *	Software Foundation, either version 3 of the License, or (at your option) any later version.
 *	
 *	Guided Intelligence Architecture Implementation Fractal GiKb is distributed in the hope that it will be useful,
 *	but WITHOUT ANY WARRANTY; without even the implied warranty of MERCHANTABILITY or FITNESS FOR A
 *	PARTICULAR PURPOSE express or implied unless required by Canadian Software Standards or
 *	International Law and Treaties.
 *	
 *	You should have received a copy of the GNU General Public License along with
 *	Guided Intelligence Architecture Implementation Fractal GiKb.  If not, see https://www.gnu.org/licenses/.
 *	
 *	If you wish to modify and use this code without publishing your changes,
 *	or integrate it with proprietary code, please contact Mark Stephen Sobkow
 *	for a commercial license at mark.sobkow@gmail.com
 */

package server.markhome.giai.v1_1.gikb.gikb.jpa;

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
import server.markhome.giai.v1_1.gikb.gikb.*;

/**
 *	JpaRepository for the GiKbJpaSecUser entities defined in server.markhome.giai.v1_1.gikb.gikb.jpa.
 *	The manufactured repositories try to provide a rich, do-it-all interface to the JPA data store, with both object and argument-cored implementations of the interface defined.
 */
@Transactional(readOnly = true)
public interface GiKbJpaSecUserRepository extends JpaRepository<GiKbJpaSecUser, $implCommaIJavaOptAtomType$> {

	@Transactional
	@Modifying
	GiKbJpaSecUser save(GiKbJpaSecUser obj);

	/**
	 *	Argument-cored get database instance for compatibility with the current MSS code factory code base.
	 *
	 *		@param requiredSecUserId
	 *
	 *		@return The retrieved entity, usually from the JPA cache, or null if no such entity exists.
	 */
	@Query("select r from GiKbJpaSecUser r where r.requiredSecUserId = :secUserId")
	GiKbJpaSecUser get(@Param("secUserId") UUID requiredSecUserId);

	// GiKbJpaSecUser specified index readers

	/**
	 *	Read an entity using the columns of the GiKbSecUserByULoginIdxKey as arguments.
	 *
	 *		@param requiredLoginId
	 *
	 *		@return The found entity, typically from the JPA cache, or null if no such entity exists.
	 */
	@Query("select r from GiKbJpaSecUser r where r.requiredLoginId = :loginId")
	GiKbJpaSecUser findByULoginIdx(@Param("loginId") String requiredLoginId);

	/**
	 *	GiKbSecUserByULoginIdxKey entity reader convenience method for object-cored access.
	 *
	 *		@param key The GiKbSecUserByULoginIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity, typically from the JPA cache, or null if no such entity exists.
	 */
	default GiKbJpaSecUser findByULoginIdx(IGiKbSecUserByULoginIdxKey key) {
		return( findByULoginIdx(key.getRequiredLoginId()));
	}

	/**
	 *	Read zero or more entities into a List using the columns of the GiKbSecUserByEMConfIdxKey as arguments.
	 *
	 *		@param optionalEMailConfirmUuid
	 *
	 *		@return List&lt;GiKbJpaSecUser&gt; of the found entities, typically from the JPA cache, or an empty list if no such entities exist.
	 */
	@Query("select r from GiKbJpaSecUser r where r.optionalEMailConfirmUuid = :eMailConfirmUuid")
	List<GiKbJpaSecUser> findByEMConfIdx(@Param("eMailConfirmUuid") UUID optionalEMailConfirmUuid);

	/**
	 *	GiKbSecUserByEMConfIdxKey entity list reader convenience method for object-cored access.
	 *
	 *		@param key The GiKbSecUserByEMConfIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty, typically populated from the JPA cache.
	 */
	default List<GiKbJpaSecUser> findByEMConfIdx(IGiKbSecUserByEMConfIdxKey key) {
		return( findByEMConfIdx(key.getOptionalEMailConfirmUuid()));
	}

	/**
	 *	Read zero or more entities into a List using the columns of the GiKbSecUserByPwdResetIdxKey as arguments.
	 *
	 *		@param optionalPasswordResetUuid
	 *
	 *		@return List&lt;GiKbJpaSecUser&gt; of the found entities, typically from the JPA cache, or an empty list if no such entities exist.
	 */
	@Query("select r from GiKbJpaSecUser r where r.optionalPasswordResetUuid = :passwordResetUuid")
	List<GiKbJpaSecUser> findByPwdResetIdx(@Param("passwordResetUuid") UUID optionalPasswordResetUuid);

	/**
	 *	GiKbSecUserByPwdResetIdxKey entity list reader convenience method for object-cored access.
	 *
	 *		@param key The GiKbSecUserByPwdResetIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty, typically populated from the JPA cache.
	 */
	default List<GiKbJpaSecUser> findByPwdResetIdx(IGiKbSecUserByPwdResetIdxKey key) {
		return( findByPwdResetIdx(key.getOptionalPasswordResetUuid()));
	}

	/**
	 *	Read zero or more entities into a List using the columns of the GiKbSecUserByDefDevIdxKey as arguments.
	 *
	 *		@param optionalDfltDevUserId
	 *		@param optionalDfltDevName
	 *
	 *		@return List&lt;GiKbJpaSecUser&gt; of the found entities, typically from the JPA cache, or an empty list if no such entities exist.
	 */
	@Query("select r from GiKbJpaSecUser r where r.optionalLookupDefDev.requiredContainerSecUser.requiredSecUserId = :secUserId and r.optionalLookupDefDev.requiredDevName = :dfltDevName")
	List<GiKbJpaSecUser> findByDefDevIdx(@Param("dfltDevUserId") UUID optionalDfltDevUserId,
		@Param("dfltDevName") String optionalDfltDevName);

	/**
	 *	GiKbSecUserByDefDevIdxKey entity list reader convenience method for object-cored access.
	 *
	 *		@param key The GiKbSecUserByDefDevIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty, typically populated from the JPA cache.
	 */
	default List<GiKbJpaSecUser> findByDefDevIdx(IGiKbSecUserByDefDevIdxKey key) {
		return( findByDefDevIdx(key.getOptionalDfltDevUserId(), key.getOptionalDfltDevName()));
	}

	// GiKbJpaSecUser specified delete-by-index methods

	/**
	 *	Argument-cored lock database entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredSecUserId
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	@Transactional
	@Lock(LockModeType.WRITE)
	@Query("select r from GiKbJpaSecUser r where r.requiredSecUserId = :secUserId")
	GiKbJpaSecUser lockByIdIdx(@Param("secUserId") UUID requiredSecUserId);

	/**
	 *	Argument-cored lock database entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredLoginId
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	@Transactional
	@Lock(LockModeType.WRITE)
	@Query("select r from GiKbJpaSecUser r where r.requiredLoginId = :loginId")
	GiKbJpaSecUser lockByULoginIdx(@Param("loginId") String requiredLoginId);

	/**
	 *	GiKbSecUserByULoginIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	default GiKbJpaSecUser lockByULoginIdx(IGiKbSecUserByULoginIdxKey key) {
		return( lockByULoginIdx(key.getRequiredLoginId()));
	}

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param optionalEMailConfirmUuid
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional
	@Lock(LockModeType.WRITE)
	@Query("select r from GiKbJpaSecUser r where r.optionalEMailConfirmUuid = :eMailConfirmUuid")
	List<GiKbJpaSecUser> lockByEMConfIdx(@Param("eMailConfirmUuid") UUID optionalEMailConfirmUuid);

	/**
	 *	GiKbSecUserByEMConfIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	default List<GiKbJpaSecUser> lockByEMConfIdx(IGiKbSecUserByEMConfIdxKey key) {
		return( lockByEMConfIdx(key.getOptionalEMailConfirmUuid()));
	}

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param optionalPasswordResetUuid
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional
	@Lock(LockModeType.WRITE)
	@Query("select r from GiKbJpaSecUser r where r.optionalPasswordResetUuid = :passwordResetUuid")
	List<GiKbJpaSecUser> lockByPwdResetIdx(@Param("passwordResetUuid") UUID optionalPasswordResetUuid);

	/**
	 *	GiKbSecUserByPwdResetIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	default List<GiKbJpaSecUser> lockByPwdResetIdx(IGiKbSecUserByPwdResetIdxKey key) {
		return( lockByPwdResetIdx(key.getOptionalPasswordResetUuid()));
	}

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param optionalDfltDevUserId
	 *		@param optionalDfltDevName
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional
	@Lock(LockModeType.WRITE)
	@Query("select r from GiKbJpaSecUser r where r.optionalLookupDefDev.requiredContainerSecUser.requiredSecUserId = :secUserId and r.optionalLookupDefDev.requiredDevName = :dfltDevName")
	List<GiKbJpaSecUser> lockByDefDevIdx(@Param("dfltDevUserId") UUID optionalDfltDevUserId,
		@Param("dfltDevName") String optionalDfltDevName);

	/**
	 *	GiKbSecUserByDefDevIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	default List<GiKbJpaSecUser> lockByDefDevIdx(IGiKbSecUserByDefDevIdxKey key) {
		return( lockByDefDevIdx(key.getOptionalDfltDevUserId(), key.getOptionalDfltDevName()));
	}

	// GiKbJpaSecUser specified delete-by-index methods

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredSecUserId
	 */
	@Transactional
	@Modifying
	@Query("delete from GiKbJpaSecUser r where r.requiredSecUserId = :secUserId")
	void deleteByIdIdx(@Param("secUserId") UUID requiredSecUserId);

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredLoginId
	 */
	@Transactional
	@Modifying
	@Query("delete from GiKbJpaSecUser r where r.requiredLoginId = :loginId")
	void deleteByULoginIdx(@Param("loginId") String requiredLoginId);

	/**
	 *	GiKbSecUserByULoginIdxKey based lock method for object-cored access.
	 *
	 *		@param key The GiKbSecUserByULoginIdxKey of the entity to be locked.
	 */
	default void deleteByULoginIdx(IGiKbSecUserByULoginIdxKey key) {
		deleteByULoginIdx(key.getRequiredLoginId());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param optionalEMailConfirmUuid
	 */
	@Transactional
	@Modifying
	@Query("delete from GiKbJpaSecUser r where r.optionalEMailConfirmUuid = :eMailConfirmUuid")
	void deleteByEMConfIdx(@Param("eMailConfirmUuid") UUID optionalEMailConfirmUuid);

	/**
	 *	GiKbSecUserByEMConfIdxKey based lock method for object-cored access.
	 *
	 *		@param key The GiKbSecUserByEMConfIdxKey of the entity to be locked.
	 */
	default void deleteByEMConfIdx(IGiKbSecUserByEMConfIdxKey key) {
		deleteByEMConfIdx(key.getOptionalEMailConfirmUuid());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param optionalPasswordResetUuid
	 */
	@Transactional
	@Modifying
	@Query("delete from GiKbJpaSecUser r where r.optionalPasswordResetUuid = :passwordResetUuid")
	void deleteByPwdResetIdx(@Param("passwordResetUuid") UUID optionalPasswordResetUuid);

	/**
	 *	GiKbSecUserByPwdResetIdxKey based lock method for object-cored access.
	 *
	 *		@param key The GiKbSecUserByPwdResetIdxKey of the entity to be locked.
	 */
	default void deleteByPwdResetIdx(IGiKbSecUserByPwdResetIdxKey key) {
		deleteByPwdResetIdx(key.getOptionalPasswordResetUuid());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param optionalDfltDevUserId
	 *		@param optionalDfltDevName
	 */
	@Transactional
	@Modifying
	@Query("delete from GiKbJpaSecUser r where r.optionalLookupDefDev.requiredContainerSecUser.requiredSecUserId = :secUserId and r.optionalLookupDefDev.requiredDevName = :dfltDevName")
	void deleteByDefDevIdx(@Param("dfltDevUserId") UUID optionalDfltDevUserId,
		@Param("dfltDevName") String optionalDfltDevName);

	/**
	 *	GiKbSecUserByDefDevIdxKey based lock method for object-cored access.
	 *
	 *		@param key The GiKbSecUserByDefDevIdxKey of the entity to be locked.
	 */
	default void deleteByDefDevIdx(IGiKbSecUserByDefDevIdxKey key) {
		deleteByDefDevIdx(key.getOptionalDfltDevUserId(), key.getOptionalDfltDevName());
	}

}
