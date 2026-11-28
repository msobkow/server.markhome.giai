// Description: Java 25 Spring JPA Repository for MajorVersion

/*
 *	server.markhome.giai.InterNet
 *
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow
 *	
 *	Guided Intelligence Architecture Implementation Internet Essentials
 *	
 *	This file is part of Guided Intelligence Architecture Implementation.
 *	
 *	Licensed under the Apache License, Version 2.0 (the "License"); you may not use this
 *	file except in compliance with the License.  You may obtain a copy of the License at
 *	
 *	http://www.apache.org/licenses/LICENSE-2.0
 *	
 *	Guided Intelligence Architecture Implementation InterNet Essentials is distributed in
 *	the hope that it will be useful, but WITHOUT ANY WARRANTY; without even the implied
 *	warranty of MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE express or implied unless
 *	required by Canadian Software Standards or International Law or Treaties.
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

/**
 *	JpaRepository for the InterNetJpaMajorVersion entities defined in server.markhome.giai.v1_1.secure.secure.jpa.
 *	The manufactured repositories try to provide a rich, do-it-all interface to the JPA data store, with both object and argument-cored implementations of the interface defined.
 */
@Transactional(readOnly = true)
public interface InterNetJpaMajorVersionRepository extends JpaRepository<InterNetJpaMajorVersion, $implCommaIJavaOptAtomType$> {

	@Transactional
	@Modifying
	InterNetJpaMajorVersion save(InterNetJpaMajorVersion obj);

	/**
	 *	Argument-cored get database instance for compatibility with the current MSS code factory code base.
	 *
	 *		@param requiredId
	 *
	 *		@return The retrieved entity, usually from the JPA cache, or null if no such entity exists.
	 */
	@Query("select r from InterNetJpaMajorVersion r where r.requiredId = :id")
	InterNetJpaMajorVersion get(@Param("id") ICFKeyHash256 requiredId);

	// InterNetJpaMajorVersion specified index readers

	/**
	 *	Read zero or more entities into a List using the columns of the InterNetMajorVersionByTenantIdxKey as arguments.
	 *
	 *		@param requiredTenantId
	 *
	 *		@return List&lt;InterNetJpaMajorVersion&gt; of the found entities, typically from the JPA cache, or an empty list if no such entities exist.
	 */
	@Query("select r from InterNetJpaMajorVersion r where r.requiredTenantId = :tenantId")
	List<InterNetJpaMajorVersion> findByTenantIdx(@Param("tenantId") ICFKeyHash256 requiredTenantId);

	/**
	 *	InterNetMajorVersionByTenantIdxKey entity list reader convenience method for object-cored access.
	 *
	 *		@param key The InterNetMajorVersionByTenantIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty, typically populated from the JPA cache.
	 */
	default List<InterNetJpaMajorVersion> findByTenantIdx(IInterNetMajorVersionByTenantIdxKey key) {
		return( findByTenantIdx(key.getRequiredTenantId()));
	}

	/**
	 *	Read zero or more entities into a List using the columns of the InterNetMajorVersionBySubProjectIdxKey as arguments.
	 *
	 *		@param requiredSubProjectId
	 *
	 *		@return List&lt;InterNetJpaMajorVersion&gt; of the found entities, typically from the JPA cache, or an empty list if no such entities exist.
	 */
	@Query("select r from InterNetJpaMajorVersion r where r.requiredContainerParentSPrj.requiredId = :subProjectId")
	List<InterNetJpaMajorVersion> findBySubProjectIdx(@Param("subProjectId") ICFKeyHash256 requiredSubProjectId);

	/**
	 *	InterNetMajorVersionBySubProjectIdxKey entity list reader convenience method for object-cored access.
	 *
	 *		@param key The InterNetMajorVersionBySubProjectIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty, typically populated from the JPA cache.
	 */
	default List<InterNetJpaMajorVersion> findBySubProjectIdx(IInterNetMajorVersionBySubProjectIdxKey key) {
		return( findBySubProjectIdx(key.getRequiredSubProjectId()));
	}

	/**
	 *	Read an entity using the columns of the InterNetMajorVersionByNameIdxKey as arguments.
	 *
	 *		@param requiredSubProjectId
	 *		@param requiredName
	 *
	 *		@return The found entity, typically from the JPA cache, or null if no such entity exists.
	 */
	@Query("select r from InterNetJpaMajorVersion r where r.requiredContainerParentSPrj.requiredId = :subProjectId and r.requiredName = :name")
	InterNetJpaMajorVersion findByNameIdx(@Param("subProjectId") ICFKeyHash256 requiredSubProjectId,
		@Param("name") String requiredName);

	/**
	 *	InterNetMajorVersionByNameIdxKey entity reader convenience method for object-cored access.
	 *
	 *		@param key The InterNetMajorVersionByNameIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity, typically from the JPA cache, or null if no such entity exists.
	 */
	default InterNetJpaMajorVersion findByNameIdx(IInterNetMajorVersionByNameIdxKey key) {
		return( findByNameIdx(key.getRequiredSubProjectId(), key.getRequiredName()));
	}

	// InterNetJpaMajorVersion specified delete-by-index methods

	/**
	 *	Argument-cored lock database entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredId
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	@Transactional
	@Lock(LockModeType.WRITE)
	@Query("select r from InterNetJpaMajorVersion r where r.requiredId = :id")
	InterNetJpaMajorVersion lockByIdIdx(@Param("id") ICFKeyHash256 requiredId);

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredTenantId
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional
	@Lock(LockModeType.WRITE)
	@Query("select r from InterNetJpaMajorVersion r where r.requiredTenantId = :tenantId")
	List<InterNetJpaMajorVersion> lockByTenantIdx(@Param("tenantId") ICFKeyHash256 requiredTenantId);

	/**
	 *	InterNetMajorVersionByTenantIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	default List<InterNetJpaMajorVersion> lockByTenantIdx(IInterNetMajorVersionByTenantIdxKey key) {
		return( lockByTenantIdx(key.getRequiredTenantId()));
	}

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredSubProjectId
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional
	@Lock(LockModeType.WRITE)
	@Query("select r from InterNetJpaMajorVersion r where r.requiredContainerParentSPrj.requiredId = :subProjectId")
	List<InterNetJpaMajorVersion> lockBySubProjectIdx(@Param("subProjectId") ICFKeyHash256 requiredSubProjectId);

	/**
	 *	InterNetMajorVersionBySubProjectIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	default List<InterNetJpaMajorVersion> lockBySubProjectIdx(IInterNetMajorVersionBySubProjectIdxKey key) {
		return( lockBySubProjectIdx(key.getRequiredSubProjectId()));
	}

	/**
	 *	Argument-cored lock database entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredSubProjectId
	 *		@param requiredName
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	@Transactional
	@Lock(LockModeType.WRITE)
	@Query("select r from InterNetJpaMajorVersion r where r.requiredContainerParentSPrj.requiredId = :subProjectId and r.requiredName = :name")
	InterNetJpaMajorVersion lockByNameIdx(@Param("subProjectId") ICFKeyHash256 requiredSubProjectId,
		@Param("name") String requiredName);

	/**
	 *	InterNetMajorVersionByNameIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	default InterNetJpaMajorVersion lockByNameIdx(IInterNetMajorVersionByNameIdxKey key) {
		return( lockByNameIdx(key.getRequiredSubProjectId(), key.getRequiredName()));
	}

	// InterNetJpaMajorVersion specified delete-by-index methods

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredId
	 */
	@Transactional
	@Modifying
	@Query("delete from InterNetJpaMajorVersion r where r.requiredId = :id")
	void deleteByIdIdx(@Param("id") ICFKeyHash256 requiredId);

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredTenantId
	 */
	@Transactional
	@Modifying
	@Query("delete from InterNetJpaMajorVersion r where r.requiredTenantId = :tenantId")
	void deleteByTenantIdx(@Param("tenantId") ICFKeyHash256 requiredTenantId);

	/**
	 *	InterNetMajorVersionByTenantIdxKey based lock method for object-cored access.
	 *
	 *		@param key The InterNetMajorVersionByTenantIdxKey of the entity to be locked.
	 */
	default void deleteByTenantIdx(IInterNetMajorVersionByTenantIdxKey key) {
		deleteByTenantIdx(key.getRequiredTenantId());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredSubProjectId
	 */
	@Transactional
	@Modifying
	@Query("delete from InterNetJpaMajorVersion r where r.requiredContainerParentSPrj.requiredId = :subProjectId")
	void deleteBySubProjectIdx(@Param("subProjectId") ICFKeyHash256 requiredSubProjectId);

	/**
	 *	InterNetMajorVersionBySubProjectIdxKey based lock method for object-cored access.
	 *
	 *		@param key The InterNetMajorVersionBySubProjectIdxKey of the entity to be locked.
	 */
	default void deleteBySubProjectIdx(IInterNetMajorVersionBySubProjectIdxKey key) {
		deleteBySubProjectIdx(key.getRequiredSubProjectId());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredSubProjectId
	 *		@param requiredName
	 */
	@Transactional
	@Modifying
	@Query("delete from InterNetJpaMajorVersion r where r.requiredContainerParentSPrj.requiredId = :subProjectId and r.requiredName = :name")
	void deleteByNameIdx(@Param("subProjectId") ICFKeyHash256 requiredSubProjectId,
		@Param("name") String requiredName);

	/**
	 *	InterNetMajorVersionByNameIdxKey based lock method for object-cored access.
	 *
	 *		@param key The InterNetMajorVersionByNameIdxKey of the entity to be locked.
	 */
	default void deleteByNameIdx(IInterNetMajorVersionByNameIdxKey key) {
		deleteByNameIdx(key.getRequiredSubProjectId(), key.getRequiredName());
	}

}
