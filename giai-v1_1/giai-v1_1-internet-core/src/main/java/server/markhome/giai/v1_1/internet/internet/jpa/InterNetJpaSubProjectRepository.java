// Description: Java 25 Spring JPA Repository for SubProject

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
 *	JpaRepository for the InterNetJpaSubProject entities defined in server.markhome.giai.v1_1.internet.internet.jpa.
 *	The manufactured repositories try to provide a rich, do-it-all interface to the JPA data store, with both object and argument-cored implementations of the interface defined.
 */
@Transactional(readOnly = true)
public interface InterNetJpaSubProjectRepository extends JpaRepository<InterNetJpaSubProject, $implCommaIJavaOptAtomType$> {

	@Transactional
	@Modifying
	InterNetJpaSubProject save(InterNetJpaSubProject obj);

	/**
	 *	Argument-cored get database instance for compatibility with the current MSS code factory code base.
	 *
	 *		@param requiredId
	 *
	 *		@return The retrieved entity, usually from the JPA cache, or null if no such entity exists.
	 */
	@Query("select r from InterNetJpaSubProject r where r.requiredId = :id")
	InterNetJpaSubProject get(@Param("id") ICFKeyHash256 requiredId);

	// InterNetJpaSubProject specified index readers

	/**
	 *	Read zero or more entities into a List using the columns of the InterNetSubProjectByTenantIdxKey as arguments.
	 *
	 *		@param requiredTenantId
	 *
	 *		@return List&lt;InterNetJpaSubProject&gt; of the found entities, typically from the JPA cache, or an empty list if no such entities exist.
	 */
	@Query("select r from InterNetJpaSubProject r where r.requiredTenantId = :tenantId")
	List<InterNetJpaSubProject> findByTenantIdx(@Param("tenantId") ICFKeyHash256 requiredTenantId);

	/**
	 *	InterNetSubProjectByTenantIdxKey entity list reader convenience method for object-cored access.
	 *
	 *		@param key The InterNetSubProjectByTenantIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty, typically populated from the JPA cache.
	 */
	default List<InterNetJpaSubProject> findByTenantIdx(IInterNetSubProjectByTenantIdxKey key) {
		return( findByTenantIdx(key.getRequiredTenantId()));
	}

	/**
	 *	Read zero or more entities into a List using the columns of the InterNetSubProjectByTopProjectIdxKey as arguments.
	 *
	 *		@param requiredTopProjectId
	 *
	 *		@return List&lt;InterNetJpaSubProject&gt; of the found entities, typically from the JPA cache, or an empty list if no such entities exist.
	 */
	@Query("select r from InterNetJpaSubProject r where r.requiredContainerParentTPrj.requiredId = :topProjectId")
	List<InterNetJpaSubProject> findByTopProjectIdx(@Param("topProjectId") ICFKeyHash256 requiredTopProjectId);

	/**
	 *	InterNetSubProjectByTopProjectIdxKey entity list reader convenience method for object-cored access.
	 *
	 *		@param key The InterNetSubProjectByTopProjectIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty, typically populated from the JPA cache.
	 */
	default List<InterNetJpaSubProject> findByTopProjectIdx(IInterNetSubProjectByTopProjectIdxKey key) {
		return( findByTopProjectIdx(key.getRequiredTopProjectId()));
	}

	/**
	 *	Read an entity using the columns of the InterNetSubProjectByNameIdxKey as arguments.
	 *
	 *		@param requiredTopProjectId
	 *		@param requiredName
	 *
	 *		@return The found entity, typically from the JPA cache, or null if no such entity exists.
	 */
	@Query("select r from InterNetJpaSubProject r where r.requiredContainerParentTPrj.requiredId = :topProjectId and r.requiredName = :name")
	InterNetJpaSubProject findByNameIdx(@Param("topProjectId") ICFKeyHash256 requiredTopProjectId,
		@Param("name") String requiredName);

	/**
	 *	InterNetSubProjectByNameIdxKey entity reader convenience method for object-cored access.
	 *
	 *		@param key The InterNetSubProjectByNameIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity, typically from the JPA cache, or null if no such entity exists.
	 */
	default InterNetJpaSubProject findByNameIdx(IInterNetSubProjectByNameIdxKey key) {
		return( findByNameIdx(key.getRequiredTopProjectId(), key.getRequiredName()));
	}

	// InterNetJpaSubProject specified delete-by-index methods

	/**
	 *	Argument-cored lock database entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredId
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	@Transactional
	@Lock(LockModeType.WRITE)
	@Query("select r from InterNetJpaSubProject r where r.requiredId = :id")
	InterNetJpaSubProject lockByIdIdx(@Param("id") ICFKeyHash256 requiredId);

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredTenantId
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional
	@Lock(LockModeType.WRITE)
	@Query("select r from InterNetJpaSubProject r where r.requiredTenantId = :tenantId")
	List<InterNetJpaSubProject> lockByTenantIdx(@Param("tenantId") ICFKeyHash256 requiredTenantId);

	/**
	 *	InterNetSubProjectByTenantIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	default List<InterNetJpaSubProject> lockByTenantIdx(IInterNetSubProjectByTenantIdxKey key) {
		return( lockByTenantIdx(key.getRequiredTenantId()));
	}

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredTopProjectId
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional
	@Lock(LockModeType.WRITE)
	@Query("select r from InterNetJpaSubProject r where r.requiredContainerParentTPrj.requiredId = :topProjectId")
	List<InterNetJpaSubProject> lockByTopProjectIdx(@Param("topProjectId") ICFKeyHash256 requiredTopProjectId);

	/**
	 *	InterNetSubProjectByTopProjectIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	default List<InterNetJpaSubProject> lockByTopProjectIdx(IInterNetSubProjectByTopProjectIdxKey key) {
		return( lockByTopProjectIdx(key.getRequiredTopProjectId()));
	}

	/**
	 *	Argument-cored lock database entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredTopProjectId
	 *		@param requiredName
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	@Transactional
	@Lock(LockModeType.WRITE)
	@Query("select r from InterNetJpaSubProject r where r.requiredContainerParentTPrj.requiredId = :topProjectId and r.requiredName = :name")
	InterNetJpaSubProject lockByNameIdx(@Param("topProjectId") ICFKeyHash256 requiredTopProjectId,
		@Param("name") String requiredName);

	/**
	 *	InterNetSubProjectByNameIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	default InterNetJpaSubProject lockByNameIdx(IInterNetSubProjectByNameIdxKey key) {
		return( lockByNameIdx(key.getRequiredTopProjectId(), key.getRequiredName()));
	}

	// InterNetJpaSubProject specified delete-by-index methods

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredId
	 */
	@Transactional
	@Modifying
	@Query("delete from InterNetJpaSubProject r where r.requiredId = :id")
	void deleteByIdIdx(@Param("id") ICFKeyHash256 requiredId);

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredTenantId
	 */
	@Transactional
	@Modifying
	@Query("delete from InterNetJpaSubProject r where r.requiredTenantId = :tenantId")
	void deleteByTenantIdx(@Param("tenantId") ICFKeyHash256 requiredTenantId);

	/**
	 *	InterNetSubProjectByTenantIdxKey based lock method for object-cored access.
	 *
	 *		@param key The InterNetSubProjectByTenantIdxKey of the entity to be locked.
	 */
	default void deleteByTenantIdx(IInterNetSubProjectByTenantIdxKey key) {
		deleteByTenantIdx(key.getRequiredTenantId());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredTopProjectId
	 */
	@Transactional
	@Modifying
	@Query("delete from InterNetJpaSubProject r where r.requiredContainerParentTPrj.requiredId = :topProjectId")
	void deleteByTopProjectIdx(@Param("topProjectId") ICFKeyHash256 requiredTopProjectId);

	/**
	 *	InterNetSubProjectByTopProjectIdxKey based lock method for object-cored access.
	 *
	 *		@param key The InterNetSubProjectByTopProjectIdxKey of the entity to be locked.
	 */
	default void deleteByTopProjectIdx(IInterNetSubProjectByTopProjectIdxKey key) {
		deleteByTopProjectIdx(key.getRequiredTopProjectId());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredTopProjectId
	 *		@param requiredName
	 */
	@Transactional
	@Modifying
	@Query("delete from InterNetJpaSubProject r where r.requiredContainerParentTPrj.requiredId = :topProjectId and r.requiredName = :name")
	void deleteByNameIdx(@Param("topProjectId") ICFKeyHash256 requiredTopProjectId,
		@Param("name") String requiredName);

	/**
	 *	InterNetSubProjectByNameIdxKey based lock method for object-cored access.
	 *
	 *		@param key The InterNetSubProjectByNameIdxKey of the entity to be locked.
	 */
	default void deleteByNameIdx(IInterNetSubProjectByNameIdxKey key) {
		deleteByNameIdx(key.getRequiredTopProjectId(), key.getRequiredName());
	}

}
