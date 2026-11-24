// Description: Java 25 Spring JPA Repository for TopDomain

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

package server.markhome.giai.v1_1.internet.internet.jpa;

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
import server.markhome.giai.v1_1.internet.internet.*;

/**
 *	JpaRepository for the InterNetJpaTopDomain entities defined in server.markhome.giai.v1_1.internet.internet.jpa.
 *	The manufactured repositories try to provide a rich, do-it-all interface to the JPA data store, with both object and argument-cored implementations of the interface defined.
 */
@Transactional(readOnly = true)
public interface InterNetJpaTopDomainRepository extends JpaRepository<InterNetJpaTopDomain, $implCommaIJavaOptAtomType$> {

	@Transactional
	@Modifying
	InterNetJpaTopDomain save(InterNetJpaTopDomain obj);

	/**
	 *	Argument-cored get database instance for compatibility with the current MSS code factory code base.
	 *
	 *		@param requiredId
	 *
	 *		@return The retrieved entity, usually from the JPA cache, or null if no such entity exists.
	 */
	@Query("select r from InterNetJpaTopDomain r where r.requiredId = :id")
	InterNetJpaTopDomain get(@Param("id") ICFKeyHash256 requiredId);

	// InterNetJpaTopDomain specified index readers

	/**
	 *	Read zero or more entities into a List using the columns of the InterNetTopDomainByTenantIdxKey as arguments.
	 *
	 *		@param requiredTenantId
	 *
	 *		@return List&lt;InterNetJpaTopDomain&gt; of the found entities, typically from the JPA cache, or an empty list if no such entities exist.
	 */
	@Query("select r from InterNetJpaTopDomain r where r.requiredTenantId = :tenantId")
	List<InterNetJpaTopDomain> findByTenantIdx(@Param("tenantId") ICFKeyHash256 requiredTenantId);

	/**
	 *	InterNetTopDomainByTenantIdxKey entity list reader convenience method for object-cored access.
	 *
	 *		@param key The InterNetTopDomainByTenantIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty, typically populated from the JPA cache.
	 */
	default List<InterNetJpaTopDomain> findByTenantIdx(IInterNetTopDomainByTenantIdxKey key) {
		return( findByTenantIdx(key.getRequiredTenantId()));
	}

	/**
	 *	Read zero or more entities into a List using the columns of the InterNetTopDomainByTldIdxKey as arguments.
	 *
	 *		@param requiredTldId
	 *
	 *		@return List&lt;InterNetJpaTopDomain&gt; of the found entities, typically from the JPA cache, or an empty list if no such entities exist.
	 */
	@Query("select r from InterNetJpaTopDomain r where r.requiredContainerParentTld.requiredId = :tldId")
	List<InterNetJpaTopDomain> findByTldIdx(@Param("tldId") ICFKeyHash256 requiredTldId);

	/**
	 *	InterNetTopDomainByTldIdxKey entity list reader convenience method for object-cored access.
	 *
	 *		@param key The InterNetTopDomainByTldIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty, typically populated from the JPA cache.
	 */
	default List<InterNetJpaTopDomain> findByTldIdx(IInterNetTopDomainByTldIdxKey key) {
		return( findByTldIdx(key.getRequiredTldId()));
	}

	/**
	 *	Read an entity using the columns of the InterNetTopDomainByNameIdxKey as arguments.
	 *
	 *		@param requiredTldId
	 *		@param requiredName
	 *
	 *		@return The found entity, typically from the JPA cache, or null if no such entity exists.
	 */
	@Query("select r from InterNetJpaTopDomain r where r.requiredContainerParentTld.requiredId = :tldId and r.requiredName = :name")
	InterNetJpaTopDomain findByNameIdx(@Param("tldId") ICFKeyHash256 requiredTldId,
		@Param("name") String requiredName);

	/**
	 *	InterNetTopDomainByNameIdxKey entity reader convenience method for object-cored access.
	 *
	 *		@param key The InterNetTopDomainByNameIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity, typically from the JPA cache, or null if no such entity exists.
	 */
	default InterNetJpaTopDomain findByNameIdx(IInterNetTopDomainByNameIdxKey key) {
		return( findByNameIdx(key.getRequiredTldId(), key.getRequiredName()));
	}

	// InterNetJpaTopDomain specified delete-by-index methods

	/**
	 *	Argument-cored lock database entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredId
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	@Transactional
	@Lock(LockModeType.WRITE)
	@Query("select r from InterNetJpaTopDomain r where r.requiredId = :id")
	InterNetJpaTopDomain lockByIdIdx(@Param("id") ICFKeyHash256 requiredId);

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredTenantId
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional
	@Lock(LockModeType.WRITE)
	@Query("select r from InterNetJpaTopDomain r where r.requiredTenantId = :tenantId")
	List<InterNetJpaTopDomain> lockByTenantIdx(@Param("tenantId") ICFKeyHash256 requiredTenantId);

	/**
	 *	InterNetTopDomainByTenantIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	default List<InterNetJpaTopDomain> lockByTenantIdx(IInterNetTopDomainByTenantIdxKey key) {
		return( lockByTenantIdx(key.getRequiredTenantId()));
	}

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredTldId
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional
	@Lock(LockModeType.WRITE)
	@Query("select r from InterNetJpaTopDomain r where r.requiredContainerParentTld.requiredId = :tldId")
	List<InterNetJpaTopDomain> lockByTldIdx(@Param("tldId") ICFKeyHash256 requiredTldId);

	/**
	 *	InterNetTopDomainByTldIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	default List<InterNetJpaTopDomain> lockByTldIdx(IInterNetTopDomainByTldIdxKey key) {
		return( lockByTldIdx(key.getRequiredTldId()));
	}

	/**
	 *	Argument-cored lock database entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredTldId
	 *		@param requiredName
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	@Transactional
	@Lock(LockModeType.WRITE)
	@Query("select r from InterNetJpaTopDomain r where r.requiredContainerParentTld.requiredId = :tldId and r.requiredName = :name")
	InterNetJpaTopDomain lockByNameIdx(@Param("tldId") ICFKeyHash256 requiredTldId,
		@Param("name") String requiredName);

	/**
	 *	InterNetTopDomainByNameIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	default InterNetJpaTopDomain lockByNameIdx(IInterNetTopDomainByNameIdxKey key) {
		return( lockByNameIdx(key.getRequiredTldId(), key.getRequiredName()));
	}

	// InterNetJpaTopDomain specified delete-by-index methods

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredId
	 */
	@Transactional
	@Modifying
	@Query("delete from InterNetJpaTopDomain r where r.requiredId = :id")
	void deleteByIdIdx(@Param("id") ICFKeyHash256 requiredId);

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredTenantId
	 */
	@Transactional
	@Modifying
	@Query("delete from InterNetJpaTopDomain r where r.requiredTenantId = :tenantId")
	void deleteByTenantIdx(@Param("tenantId") ICFKeyHash256 requiredTenantId);

	/**
	 *	InterNetTopDomainByTenantIdxKey based lock method for object-cored access.
	 *
	 *		@param key The InterNetTopDomainByTenantIdxKey of the entity to be locked.
	 */
	default void deleteByTenantIdx(IInterNetTopDomainByTenantIdxKey key) {
		deleteByTenantIdx(key.getRequiredTenantId());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredTldId
	 */
	@Transactional
	@Modifying
	@Query("delete from InterNetJpaTopDomain r where r.requiredContainerParentTld.requiredId = :tldId")
	void deleteByTldIdx(@Param("tldId") ICFKeyHash256 requiredTldId);

	/**
	 *	InterNetTopDomainByTldIdxKey based lock method for object-cored access.
	 *
	 *		@param key The InterNetTopDomainByTldIdxKey of the entity to be locked.
	 */
	default void deleteByTldIdx(IInterNetTopDomainByTldIdxKey key) {
		deleteByTldIdx(key.getRequiredTldId());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredTldId
	 *		@param requiredName
	 */
	@Transactional
	@Modifying
	@Query("delete from InterNetJpaTopDomain r where r.requiredContainerParentTld.requiredId = :tldId and r.requiredName = :name")
	void deleteByNameIdx(@Param("tldId") ICFKeyHash256 requiredTldId,
		@Param("name") String requiredName);

	/**
	 *	InterNetTopDomainByNameIdxKey based lock method for object-cored access.
	 *
	 *		@param key The InterNetTopDomainByNameIdxKey of the entity to be locked.
	 */
	default void deleteByNameIdx(IInterNetTopDomainByNameIdxKey key) {
		deleteByNameIdx(key.getRequiredTldId(), key.getRequiredName());
	}

}
