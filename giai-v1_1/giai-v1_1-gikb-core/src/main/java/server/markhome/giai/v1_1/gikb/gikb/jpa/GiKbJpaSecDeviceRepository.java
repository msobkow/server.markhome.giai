// Description: Java 25 Spring JPA Repository for SecDevice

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
 *	JpaRepository for the GiKbJpaSecDevice entities defined in server.markhome.giai.v1_1.gikb.gikb.jpa.
 *	The manufactured repositories try to provide a rich, do-it-all interface to the JPA data store, with both object and argument-cored implementations of the interface defined.
 */
@Transactional(readOnly = true)
public interface GiKbJpaSecDeviceRepository extends JpaRepository<GiKbJpaSecDevice, GiKbJpaSecDevicePKey> {

	@Transactional
	@Modifying
	GiKbJpaSecDevice save(GiKbJpaSecDevice obj);

	/**
	 *	Argument-cored get database instance for compatibility with the current MSS code factory code base.
	 *
	 *		@param requiredSecUserId
	 *		@param requiredDevName
	 *
	 *		@return The retrieved entity, usually from the JPA cache, or null if no such entity exists.
	 */
	@Query("select r from GiKbJpaSecDevice r where r.requiredContainerSecUser.requiredSecUserId = :secUserId and r.pkey.requiredDevName = :devName")
	GiKbJpaSecDevice get(@Param("secUserId") UUID requiredSecUserId,
		@Param("devName") String requiredDevName);

	/**
	 *	GiKbSecDevicePKey based read method for object-cored access.
	 *
	 *		@param key The key of the entity to be read.
	 *
	 *		@return The entity read, usually from the JPA cache, or null if no such entity exists.
	 */
	default GiKbJpaSecDevice get(IGiKbSecDevicePKey key) {
		return( get(key.getRequiredSecUserId(), key.getRequiredDevName()));
	}

	// GiKbJpaSecDevice specified index readers

	/**
	 *	Read an entity using the columns of the GiKbSecDeviceByNameIdxKey as arguments.
	 *
	 *		@param requiredSecUserId
	 *		@param requiredDevName
	 *
	 *		@return The found entity, typically from the JPA cache, or null if no such entity exists.
	 */
	@Query("select r from GiKbJpaSecDevice r where r.requiredContainerSecUser.requiredSecUserId = :secUserId and r.pkey.requiredDevName = :devName")
	GiKbJpaSecDevice findByNameIdx(@Param("secUserId") UUID requiredSecUserId,
		@Param("devName") String requiredDevName);

	/**
	 *	GiKbSecDeviceByNameIdxKey entity reader convenience method for object-cored access.
	 *
	 *		@param key The GiKbSecDeviceByNameIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity, typically from the JPA cache, or null if no such entity exists.
	 */
	default GiKbJpaSecDevice findByNameIdx(IGiKbSecDeviceByNameIdxKey key) {
		return( findByNameIdx(key.getRequiredSecUserId(), key.getRequiredDevName()));
	}

	/**
	 *	Read zero or more entities into a List using the columns of the GiKbSecDeviceByUserIdxKey as arguments.
	 *
	 *		@param requiredSecUserId
	 *
	 *		@return List&lt;GiKbJpaSecDevice&gt; of the found entities, typically from the JPA cache, or an empty list if no such entities exist.
	 */
	@Query("select r from GiKbJpaSecDevice r where r.requiredContainerSecUser.requiredSecUserId = :secUserId")
	List<GiKbJpaSecDevice> findByUserIdx(@Param("secUserId") UUID requiredSecUserId);

	/**
	 *	GiKbSecDeviceByUserIdxKey entity list reader convenience method for object-cored access.
	 *
	 *		@param key The GiKbSecDeviceByUserIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty, typically populated from the JPA cache.
	 */
	default List<GiKbJpaSecDevice> findByUserIdx(IGiKbSecDeviceByUserIdxKey key) {
		return( findByUserIdx(key.getRequiredSecUserId()));
	}

	// GiKbJpaSecDevice specified delete-by-index methods

	/**
	 *	Argument-cored lock database entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredSecUserId
	 *		@param requiredDevName
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	@Transactional
	@Lock(LockModeType.WRITE)
	@Query("select r from GiKbJpaSecDevice r where r.requiredContainerSecUser.requiredSecUserId = :secUserId and r.pkey.requiredDevName = :devName")
	GiKbJpaSecDevice lockByIdIdx(@Param("secUserId") UUID requiredSecUserId,
		@Param("devName") String requiredDevName);

	/**
	 *	GiKbSecDeviceByIdIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	default GiKbJpaSecDevice lockByIdIdx(IGiKbSecDevicePKey key) {
		return( lockByIdIdx(key.getRequiredSecUserId(), key.getRequiredDevName()));
	}

	/**
	 *	Argument-cored lock database entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredSecUserId
	 *		@param requiredDevName
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	@Transactional
	@Lock(LockModeType.WRITE)
	@Query("select r from GiKbJpaSecDevice r where r.requiredContainerSecUser.requiredSecUserId = :secUserId and r.pkey.requiredDevName = :devName")
	GiKbJpaSecDevice lockByNameIdx(@Param("secUserId") UUID requiredSecUserId,
		@Param("devName") String requiredDevName);

	/**
	 *	GiKbSecDeviceByNameIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	default GiKbJpaSecDevice lockByNameIdx(IGiKbSecDeviceByNameIdxKey key) {
		return( lockByNameIdx(key.getRequiredSecUserId(), key.getRequiredDevName()));
	}

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredSecUserId
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional
	@Lock(LockModeType.WRITE)
	@Query("select r from GiKbJpaSecDevice r where r.requiredContainerSecUser.requiredSecUserId = :secUserId")
	List<GiKbJpaSecDevice> lockByUserIdx(@Param("secUserId") UUID requiredSecUserId);

	/**
	 *	GiKbSecDeviceByUserIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	default List<GiKbJpaSecDevice> lockByUserIdx(IGiKbSecDeviceByUserIdxKey key) {
		return( lockByUserIdx(key.getRequiredSecUserId()));
	}

	// GiKbJpaSecDevice specified delete-by-index methods

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredSecUserId
	 *		@param requiredDevName
	 */
	@Transactional
	@Modifying
	@Query("delete from GiKbJpaSecDevice r where r.requiredContainerSecUser.requiredSecUserId = :secUserId and r.pkey.requiredDevName = :devName")
	void deleteByIdIdx(@Param("secUserId") UUID requiredSecUserId,
		@Param("devName") String requiredDevName);

	/**
	 *	GiKbSecDeviceByIdIdxKey based lock method for object-cored access.
	 *
	 *		@param key The GiKbSecDeviceByIdIdxKey of the entity to be locked.
	 */
	default void deleteByIdIdx(IGiKbSecDevicePKey key) {
		deleteByIdIdx(key.getRequiredSecUserId(), key.getRequiredDevName());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredSecUserId
	 *		@param requiredDevName
	 */
	@Transactional
	@Modifying
	@Query("delete from GiKbJpaSecDevice r where r.requiredContainerSecUser.requiredSecUserId = :secUserId and r.pkey.requiredDevName = :devName")
	void deleteByNameIdx(@Param("secUserId") UUID requiredSecUserId,
		@Param("devName") String requiredDevName);

	/**
	 *	GiKbSecDeviceByNameIdxKey based lock method for object-cored access.
	 *
	 *		@param key The GiKbSecDeviceByNameIdxKey of the entity to be locked.
	 */
	default void deleteByNameIdx(IGiKbSecDeviceByNameIdxKey key) {
		deleteByNameIdx(key.getRequiredSecUserId(), key.getRequiredDevName());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredSecUserId
	 */
	@Transactional
	@Modifying
	@Query("delete from GiKbJpaSecDevice r where r.requiredContainerSecUser.requiredSecUserId = :secUserId")
	void deleteByUserIdx(@Param("secUserId") UUID requiredSecUserId);

	/**
	 *	GiKbSecDeviceByUserIdxKey based lock method for object-cored access.
	 *
	 *		@param key The GiKbSecDeviceByUserIdxKey of the entity to be locked.
	 */
	default void deleteByUserIdx(IGiKbSecDeviceByUserIdxKey key) {
		deleteByUserIdx(key.getRequiredSecUserId());
	}

}
