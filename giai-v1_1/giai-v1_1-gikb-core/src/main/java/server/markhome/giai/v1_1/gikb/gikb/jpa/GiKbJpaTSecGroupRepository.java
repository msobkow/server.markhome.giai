// Description: Java 25 Spring JPA Repository for TSecGroup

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
 *	JpaRepository for the GiKbJpaTSecGroup entities defined in server.markhome.giai.v1_1.gikb.gikb.jpa.
 *	The manufactured repositories try to provide a rich, do-it-all interface to the JPA data store, with both object and argument-cored implementations of the interface defined.
 */
@Transactional(readOnly = true)
public interface GiKbJpaTSecGroupRepository extends JpaRepository<GiKbJpaTSecGroup, GiKbJpaTSecGroupPKey> {

	@Transactional
	@Modifying
	GiKbJpaTSecGroup save(GiKbJpaTSecGroup obj);

	/**
	 *	Argument-cored get database instance for compatibility with the current MSS code factory code base.
	 *
	 *		@param requiredTenantId
	 *		@param requiredTSecGroupId
	 *
	 *		@return The retrieved entity, usually from the JPA cache, or null if no such entity exists.
	 */
	@Query("select r from GiKbJpaTSecGroup r where r.requiredContainerTenant.requiredId = :tenantId and r.pkey.requiredTSecGroupId = :tSecGroupId")
	GiKbJpaTSecGroup get(@Param("tenantId") long requiredTenantId,
		@Param("tSecGroupId") int requiredTSecGroupId);

	/**
	 *	GiKbTSecGroupPKey based read method for object-cored access.
	 *
	 *		@param key The key of the entity to be read.
	 *
	 *		@return The entity read, usually from the JPA cache, or null if no such entity exists.
	 */
	default GiKbJpaTSecGroup get(IGiKbTSecGroupPKey key) {
		return( get(key.getRequiredTenantId(), key.getRequiredTSecGroupId()));
	}

	// GiKbJpaTSecGroup specified index readers

	/**
	 *	Read zero or more entities into a List using the columns of the GiKbTSecGroupByTenantIdxKey as arguments.
	 *
	 *		@param requiredTenantId
	 *
	 *		@return List&lt;GiKbJpaTSecGroup&gt; of the found entities, typically from the JPA cache, or an empty list if no such entities exist.
	 */
	@Query("select r from GiKbJpaTSecGroup r where r.requiredContainerTenant.requiredId = :tenantId")
	List<GiKbJpaTSecGroup> findByTenantIdx(@Param("tenantId") long requiredTenantId);

	/**
	 *	GiKbTSecGroupByTenantIdxKey entity list reader convenience method for object-cored access.
	 *
	 *		@param key The GiKbTSecGroupByTenantIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty, typically populated from the JPA cache.
	 */
	default List<GiKbJpaTSecGroup> findByTenantIdx(IGiKbTSecGroupByTenantIdxKey key) {
		return( findByTenantIdx(key.getRequiredTenantId()));
	}

	/**
	 *	Read zero or more entities into a List using the columns of the GiKbTSecGroupByTenantVisIdxKey as arguments.
	 *
	 *		@param requiredTenantId
	 *		@param requiredIsVisible
	 *
	 *		@return List&lt;GiKbJpaTSecGroup&gt; of the found entities, typically from the JPA cache, or an empty list if no such entities exist.
	 */
	@Query("select r from GiKbJpaTSecGroup r where r.requiredContainerTenant.requiredId = :tenantId and r.requiredIsVisible = :isVisible")
	List<GiKbJpaTSecGroup> findByTenantVisIdx(@Param("tenantId") long requiredTenantId,
		@Param("isVisible") boolean requiredIsVisible);

	/**
	 *	GiKbTSecGroupByTenantVisIdxKey entity list reader convenience method for object-cored access.
	 *
	 *		@param key The GiKbTSecGroupByTenantVisIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty, typically populated from the JPA cache.
	 */
	default List<GiKbJpaTSecGroup> findByTenantVisIdx(IGiKbTSecGroupByTenantVisIdxKey key) {
		return( findByTenantVisIdx(key.getRequiredTenantId(), key.getRequiredIsVisible()));
	}

	/**
	 *	Read an entity using the columns of the GiKbTSecGroupByUNameIdxKey as arguments.
	 *
	 *		@param requiredTenantId
	 *		@param requiredName
	 *
	 *		@return The found entity, typically from the JPA cache, or null if no such entity exists.
	 */
	@Query("select r from GiKbJpaTSecGroup r where r.requiredContainerTenant.requiredId = :tenantId and r.requiredName = :name")
	GiKbJpaTSecGroup findByUNameIdx(@Param("tenantId") long requiredTenantId,
		@Param("name") String requiredName);

	/**
	 *	GiKbTSecGroupByUNameIdxKey entity reader convenience method for object-cored access.
	 *
	 *		@param key The GiKbTSecGroupByUNameIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity, typically from the JPA cache, or null if no such entity exists.
	 */
	default GiKbJpaTSecGroup findByUNameIdx(IGiKbTSecGroupByUNameIdxKey key) {
		return( findByUNameIdx(key.getRequiredTenantId(), key.getRequiredName()));
	}

	// GiKbJpaTSecGroup specified delete-by-index methods

	/**
	 *	Argument-cored lock database entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredTenantId
	 *		@param requiredTSecGroupId
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	@Transactional
	@Lock(LockModeType.WRITE)
	@Query("select r from GiKbJpaTSecGroup r where r.requiredContainerTenant.requiredId = :tenantId and r.pkey.requiredTSecGroupId = :tSecGroupId")
	GiKbJpaTSecGroup lockByIdIdx(@Param("tenantId") long requiredTenantId,
		@Param("tSecGroupId") int requiredTSecGroupId);

	/**
	 *	GiKbTSecGroupByIdIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	default GiKbJpaTSecGroup lockByIdIdx(IGiKbTSecGroupPKey key) {
		return( lockByIdIdx(key.getRequiredTenantId(), key.getRequiredTSecGroupId()));
	}

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredTenantId
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional
	@Lock(LockModeType.WRITE)
	@Query("select r from GiKbJpaTSecGroup r where r.requiredContainerTenant.requiredId = :tenantId")
	List<GiKbJpaTSecGroup> lockByTenantIdx(@Param("tenantId") long requiredTenantId);

	/**
	 *	GiKbTSecGroupByTenantIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	default List<GiKbJpaTSecGroup> lockByTenantIdx(IGiKbTSecGroupByTenantIdxKey key) {
		return( lockByTenantIdx(key.getRequiredTenantId()));
	}

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredTenantId
	 *		@param requiredIsVisible
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional
	@Lock(LockModeType.WRITE)
	@Query("select r from GiKbJpaTSecGroup r where r.requiredContainerTenant.requiredId = :tenantId and r.requiredIsVisible = :isVisible")
	List<GiKbJpaTSecGroup> lockByTenantVisIdx(@Param("tenantId") long requiredTenantId,
		@Param("isVisible") boolean requiredIsVisible);

	/**
	 *	GiKbTSecGroupByTenantVisIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	default List<GiKbJpaTSecGroup> lockByTenantVisIdx(IGiKbTSecGroupByTenantVisIdxKey key) {
		return( lockByTenantVisIdx(key.getRequiredTenantId(), key.getRequiredIsVisible()));
	}

	/**
	 *	Argument-cored lock database entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredTenantId
	 *		@param requiredName
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	@Transactional
	@Lock(LockModeType.WRITE)
	@Query("select r from GiKbJpaTSecGroup r where r.requiredContainerTenant.requiredId = :tenantId and r.requiredName = :name")
	GiKbJpaTSecGroup lockByUNameIdx(@Param("tenantId") long requiredTenantId,
		@Param("name") String requiredName);

	/**
	 *	GiKbTSecGroupByUNameIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	default GiKbJpaTSecGroup lockByUNameIdx(IGiKbTSecGroupByUNameIdxKey key) {
		return( lockByUNameIdx(key.getRequiredTenantId(), key.getRequiredName()));
	}

	// GiKbJpaTSecGroup specified delete-by-index methods

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredTenantId
	 *		@param requiredTSecGroupId
	 */
	@Transactional
	@Modifying
	@Query("delete from GiKbJpaTSecGroup r where r.requiredContainerTenant.requiredId = :tenantId and r.pkey.requiredTSecGroupId = :tSecGroupId")
	void deleteByIdIdx(@Param("tenantId") long requiredTenantId,
		@Param("tSecGroupId") int requiredTSecGroupId);

	/**
	 *	GiKbTSecGroupByIdIdxKey based lock method for object-cored access.
	 *
	 *		@param key The GiKbTSecGroupByIdIdxKey of the entity to be locked.
	 */
	default void deleteByIdIdx(IGiKbTSecGroupPKey key) {
		deleteByIdIdx(key.getRequiredTenantId(), key.getRequiredTSecGroupId());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredTenantId
	 */
	@Transactional
	@Modifying
	@Query("delete from GiKbJpaTSecGroup r where r.requiredContainerTenant.requiredId = :tenantId")
	void deleteByTenantIdx(@Param("tenantId") long requiredTenantId);

	/**
	 *	GiKbTSecGroupByTenantIdxKey based lock method for object-cored access.
	 *
	 *		@param key The GiKbTSecGroupByTenantIdxKey of the entity to be locked.
	 */
	default void deleteByTenantIdx(IGiKbTSecGroupByTenantIdxKey key) {
		deleteByTenantIdx(key.getRequiredTenantId());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredTenantId
	 *		@param requiredIsVisible
	 */
	@Transactional
	@Modifying
	@Query("delete from GiKbJpaTSecGroup r where r.requiredContainerTenant.requiredId = :tenantId and r.requiredIsVisible = :isVisible")
	void deleteByTenantVisIdx(@Param("tenantId") long requiredTenantId,
		@Param("isVisible") boolean requiredIsVisible);

	/**
	 *	GiKbTSecGroupByTenantVisIdxKey based lock method for object-cored access.
	 *
	 *		@param key The GiKbTSecGroupByTenantVisIdxKey of the entity to be locked.
	 */
	default void deleteByTenantVisIdx(IGiKbTSecGroupByTenantVisIdxKey key) {
		deleteByTenantVisIdx(key.getRequiredTenantId(), key.getRequiredIsVisible());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredTenantId
	 *		@param requiredName
	 */
	@Transactional
	@Modifying
	@Query("delete from GiKbJpaTSecGroup r where r.requiredContainerTenant.requiredId = :tenantId and r.requiredName = :name")
	void deleteByUNameIdx(@Param("tenantId") long requiredTenantId,
		@Param("name") String requiredName);

	/**
	 *	GiKbTSecGroupByUNameIdxKey based lock method for object-cored access.
	 *
	 *		@param key The GiKbTSecGroupByUNameIdxKey of the entity to be locked.
	 */
	default void deleteByUNameIdx(IGiKbTSecGroupByUNameIdxKey key) {
		deleteByUNameIdx(key.getRequiredTenantId(), key.getRequiredName());
	}

}
