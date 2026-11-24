// Description: Java 25 Spring JPA Repository for RuleCart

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
 *	JpaRepository for the GiKbJpaRuleCart entities defined in server.markhome.giai.v1_1.gikb.gikb.jpa.
 *	The manufactured repositories try to provide a rich, do-it-all interface to the JPA data store, with both object and argument-cored implementations of the interface defined.
 */
@Transactional(readOnly = true)
public interface GiKbJpaRuleCartRepository extends JpaRepository<GiKbJpaRuleCart, GiKbJpaRuleCartPKey> {

	@Transactional
	@Modifying
	GiKbJpaRuleCart save(GiKbJpaRuleCart obj);

	/**
	 *	Argument-cored get database instance for compatibility with the current MSS code factory code base.
	 *
	 *		@param requiredTenantId
	 *		@param requiredId
	 *
	 *		@return The retrieved entity, usually from the JPA cache, or null if no such entity exists.
	 */
	@Query("select r from GiKbJpaRuleCart r where r.requiredContainerTenant.requiredId = :tenantId and r.pkey.requiredId = :id")
	GiKbJpaRuleCart get(@Param("tenantId") long requiredTenantId,
		@Param("id") long requiredId);

	/**
	 *	GiKbRuleCartPKey based read method for object-cored access.
	 *
	 *		@param key The key of the entity to be read.
	 *
	 *		@return The entity read, usually from the JPA cache, or null if no such entity exists.
	 */
	default GiKbJpaRuleCart get(IGiKbRuleCartPKey key) {
		return( get(key.getRequiredTenantId(), key.getRequiredId()));
	}

	// GiKbJpaRuleCart specified index readers

	/**
	 *	Read zero or more entities into a List using the columns of the GiKbRuleCartByTenantIdxKey as arguments.
	 *
	 *		@param requiredTenantId
	 *
	 *		@return List&lt;GiKbJpaRuleCart&gt; of the found entities, typically from the JPA cache, or an empty list if no such entities exist.
	 */
	@Query("select r from GiKbJpaRuleCart r where r.requiredContainerTenant.requiredId = :tenantId")
	List<GiKbJpaRuleCart> findByTenantIdx(@Param("tenantId") long requiredTenantId);

	/**
	 *	GiKbRuleCartByTenantIdxKey entity list reader convenience method for object-cored access.
	 *
	 *		@param key The GiKbRuleCartByTenantIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty, typically populated from the JPA cache.
	 */
	default List<GiKbJpaRuleCart> findByTenantIdx(IGiKbRuleCartByTenantIdxKey key) {
		return( findByTenantIdx(key.getRequiredTenantId()));
	}

	/**
	 *	Read an entity using the columns of the GiKbRuleCartByNameIdxKey as arguments.
	 *
	 *		@param requiredTenantId
	 *		@param requiredName
	 *
	 *		@return The found entity, typically from the JPA cache, or null if no such entity exists.
	 */
	@Query("select r from GiKbJpaRuleCart r where r.requiredContainerTenant.requiredId = :tenantId and r.requiredName = :name")
	GiKbJpaRuleCart findByNameIdx(@Param("tenantId") long requiredTenantId,
		@Param("name") String requiredName);

	/**
	 *	GiKbRuleCartByNameIdxKey entity reader convenience method for object-cored access.
	 *
	 *		@param key The GiKbRuleCartByNameIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity, typically from the JPA cache, or null if no such entity exists.
	 */
	default GiKbJpaRuleCart findByNameIdx(IGiKbRuleCartByNameIdxKey key) {
		return( findByNameIdx(key.getRequiredTenantId(), key.getRequiredName()));
	}

	// GiKbJpaRuleCart specified delete-by-index methods

	/**
	 *	Argument-cored lock database entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredTenantId
	 *		@param requiredId
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	@Transactional
	@Lock(LockModeType.WRITE)
	@Query("select r from GiKbJpaRuleCart r where r.requiredContainerTenant.requiredId = :tenantId and r.pkey.requiredId = :id")
	GiKbJpaRuleCart lockByIdIdx(@Param("tenantId") long requiredTenantId,
		@Param("id") long requiredId);

	/**
	 *	GiKbRuleCartByIdIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	default GiKbJpaRuleCart lockByIdIdx(IGiKbRuleCartPKey key) {
		return( lockByIdIdx(key.getRequiredTenantId(), key.getRequiredId()));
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
	@Query("select r from GiKbJpaRuleCart r where r.requiredContainerTenant.requiredId = :tenantId")
	List<GiKbJpaRuleCart> lockByTenantIdx(@Param("tenantId") long requiredTenantId);

	/**
	 *	GiKbRuleCartByTenantIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	default List<GiKbJpaRuleCart> lockByTenantIdx(IGiKbRuleCartByTenantIdxKey key) {
		return( lockByTenantIdx(key.getRequiredTenantId()));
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
	@Query("select r from GiKbJpaRuleCart r where r.requiredContainerTenant.requiredId = :tenantId and r.requiredName = :name")
	GiKbJpaRuleCart lockByNameIdx(@Param("tenantId") long requiredTenantId,
		@Param("name") String requiredName);

	/**
	 *	GiKbRuleCartByNameIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	default GiKbJpaRuleCart lockByNameIdx(IGiKbRuleCartByNameIdxKey key) {
		return( lockByNameIdx(key.getRequiredTenantId(), key.getRequiredName()));
	}

	// GiKbJpaRuleCart specified delete-by-index methods

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredTenantId
	 *		@param requiredId
	 */
	@Transactional
	@Modifying
	@Query("delete from GiKbJpaRuleCart r where r.requiredContainerTenant.requiredId = :tenantId and r.pkey.requiredId = :id")
	void deleteByIdIdx(@Param("tenantId") long requiredTenantId,
		@Param("id") long requiredId);

	/**
	 *	GiKbRuleCartByIdIdxKey based lock method for object-cored access.
	 *
	 *		@param key The GiKbRuleCartByIdIdxKey of the entity to be locked.
	 */
	default void deleteByIdIdx(IGiKbRuleCartPKey key) {
		deleteByIdIdx(key.getRequiredTenantId(), key.getRequiredId());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredTenantId
	 */
	@Transactional
	@Modifying
	@Query("delete from GiKbJpaRuleCart r where r.requiredContainerTenant.requiredId = :tenantId")
	void deleteByTenantIdx(@Param("tenantId") long requiredTenantId);

	/**
	 *	GiKbRuleCartByTenantIdxKey based lock method for object-cored access.
	 *
	 *		@param key The GiKbRuleCartByTenantIdxKey of the entity to be locked.
	 */
	default void deleteByTenantIdx(IGiKbRuleCartByTenantIdxKey key) {
		deleteByTenantIdx(key.getRequiredTenantId());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredTenantId
	 *		@param requiredName
	 */
	@Transactional
	@Modifying
	@Query("delete from GiKbJpaRuleCart r where r.requiredContainerTenant.requiredId = :tenantId and r.requiredName = :name")
	void deleteByNameIdx(@Param("tenantId") long requiredTenantId,
		@Param("name") String requiredName);

	/**
	 *	GiKbRuleCartByNameIdxKey based lock method for object-cored access.
	 *
	 *		@param key The GiKbRuleCartByNameIdxKey of the entity to be locked.
	 */
	default void deleteByNameIdx(IGiKbRuleCartByNameIdxKey key) {
		deleteByNameIdx(key.getRequiredTenantId(), key.getRequiredName());
	}

}
