// Description: Java 25 Spring JPA Repository for DelSubDep2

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

package server.markhome.giai.v1_1.busmodel.busmodel.jpa;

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
import server.markhome.giai.v1_1.busmodel.busmodel.*;

/**
 *	JpaRepository for the BusModelJpaDelSubDep2 entities defined in server.markhome.giai.v1_1.internet.internet.jpa.
 *	The manufactured repositories try to provide a rich, do-it-all interface to the JPA data store, with both object and argument-cored implementations of the interface defined.
 */
@Transactional(readOnly = true)
public interface BusModelJpaDelSubDep2Repository extends JpaRepository<BusModelJpaDelSubDep2, $implCommaIJavaOptAtomType$> {

	@Transactional
	@Modifying
	BusModelJpaDelSubDep2 save(BusModelJpaDelSubDep2 obj);

	/**
	 *	Argument-cored get database instance for compatibility with the current MSS code factory code base.
	 *
	 *		@param requiredId
	 *
	 *		@return The retrieved entity, usually from the JPA cache, or null if no such entity exists.
	 */
	@Query("select r from BusModelJpaScope r where r.requiredId = :id")
	BusModelJpaDelSubDep2 get(@Param("id") ICFKeyHash256 requiredId);

	// BusModelJpaScope specified index readers

	/**
	 *	Read zero or more entities into a List using the columns of the BusModelScopeByTenantIdxKey as arguments.
	 *
	 *		@param requiredTenantId
	 *
	 *		@return List&lt;BusModelJpaDelSubDep2&gt; of the found entities, typically from the JPA cache, or an empty list if no such entities exist.
	 */
	@Query("select r from BusModelJpaScope r where r.requiredTenantId = :tenantId")
	List<BusModelJpaDelSubDep2> findByTenantIdx(@Param("tenantId") ICFKeyHash256 requiredTenantId);

	/**
	 *	BusModelScopeByTenantIdxKey entity list reader convenience method for object-cored access.
	 *
	 *		@param key The BusModelScopeByTenantIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty, typically populated from the JPA cache.
	 */
	default List<BusModelJpaDelSubDep2> findByTenantIdx(IBusModelScopeByTenantIdxKey key) {
		return( findByTenantIdx(key.getRequiredTenantId()));
	}

	// BusModelJpaDelDep specified index readers

	/**
	 *	Read zero or more entities into a List using the columns of the BusModelDelDepByDefSchemaIdxKey as arguments.
	 *
	 *		@param optionalDefSchemaId
	 *
	 *		@return List&lt;BusModelJpaDelSubDep2&gt; of the found entities, typically from the JPA cache, or an empty list if no such entities exist.
	 */
	@Query("select r from BusModelJpaDelDep r where r.optionalLookupDefSchema.requiredId = :defSchemaId")
	List<BusModelJpaDelSubDep2> findByDefSchemaIdx(@Param("defSchemaId") ICFKeyHash256 optionalDefSchemaId);

	/**
	 *	BusModelDelDepByDefSchemaIdxKey entity list reader convenience method for object-cored access.
	 *
	 *		@param key The BusModelDelDepByDefSchemaIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty, typically populated from the JPA cache.
	 */
	default List<BusModelJpaDelSubDep2> findByDefSchemaIdx(IBusModelDelDepByDefSchemaIdxKey key) {
		return( findByDefSchemaIdx(key.getOptionalDefSchemaId()));
	}

	/**
	 *	Read zero or more entities into a List using the columns of the BusModelDelDepByDelDepIdxKey as arguments.
	 *
	 *		@param requiredRelationId
	 *
	 *		@return List&lt;BusModelJpaDelSubDep2&gt; of the found entities, typically from the JPA cache, or an empty list if no such entities exist.
	 */
	@Query("select r from BusModelJpaDelDep r where r.requiredLookupRelation.requiredId = :relationId")
	List<BusModelJpaDelSubDep2> findByDelDepIdx(@Param("relationId") ICFKeyHash256 requiredRelationId);

	/**
	 *	BusModelDelDepByDelDepIdxKey entity list reader convenience method for object-cored access.
	 *
	 *		@param key The BusModelDelDepByDelDepIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty, typically populated from the JPA cache.
	 */
	default List<BusModelJpaDelSubDep2> findByDelDepIdx(IBusModelDelDepByDelDepIdxKey key) {
		return( findByDelDepIdx(key.getRequiredRelationId()));
	}

	// BusModelJpaDelSubDep2 specified index readers

	/**
	 *	Read zero or more entities into a List using the columns of the BusModelDelSubDep2ByContDelDep1IdxKey as arguments.
	 *
	 *		@param requiredDelSubDep1Id
	 *
	 *		@return List&lt;BusModelJpaDelSubDep2&gt; of the found entities, typically from the JPA cache, or an empty list if no such entities exist.
	 */
	@Query("select r from BusModelJpaDelSubDep2 r where r.requiredContainerDelSubDep1.requiredId = :delSubDep1Id")
	List<BusModelJpaDelSubDep2> findByContDelDep1Idx(@Param("delSubDep1Id") ICFKeyHash256 requiredDelSubDep1Id);

	/**
	 *	BusModelDelSubDep2ByContDelDep1IdxKey entity list reader convenience method for object-cored access.
	 *
	 *		@param key The BusModelDelSubDep2ByContDelDep1IdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty, typically populated from the JPA cache.
	 */
	default List<BusModelJpaDelSubDep2> findByContDelDep1Idx(IBusModelDelSubDep2ByContDelDep1IdxKey key) {
		return( findByContDelDep1Idx(key.getRequiredDelSubDep1Id()));
	}

	/**
	 *	Read an entity using the columns of the BusModelDelSubDep2ByUNameIdxKey as arguments.
	 *
	 *		@param requiredDelSubDep1Id
	 *		@param requiredName
	 *
	 *		@return The found entity, typically from the JPA cache, or null if no such entity exists.
	 */
	@Query("select r from BusModelJpaDelSubDep2 r where r.requiredContainerDelSubDep1.requiredId = :delSubDep1Id and r.requiredName = :name")
	BusModelJpaDelSubDep2 findByUNameIdx(@Param("delSubDep1Id") ICFKeyHash256 requiredDelSubDep1Id,
		@Param("name") String requiredName);

	/**
	 *	BusModelDelSubDep2ByUNameIdxKey entity reader convenience method for object-cored access.
	 *
	 *		@param key The BusModelDelSubDep2ByUNameIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity, typically from the JPA cache, or null if no such entity exists.
	 */
	default BusModelJpaDelSubDep2 findByUNameIdx(IBusModelDelSubDep2ByUNameIdxKey key) {
		return( findByUNameIdx(key.getRequiredDelSubDep1Id(), key.getRequiredName()));
	}

	// BusModelJpaScope specified delete-by-index methods

	/**
	 *	Argument-cored lock database entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredId
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	@Transactional
	@Lock(LockModeType.WRITE)
	@Query("select r from BusModelJpaScope r where r.requiredId = :id")
	BusModelJpaDelSubDep2 lockByIdIdx(@Param("id") ICFKeyHash256 requiredId);

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredTenantId
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional
	@Lock(LockModeType.WRITE)
	@Query("select r from BusModelJpaScope r where r.requiredTenantId = :tenantId")
	List<BusModelJpaDelSubDep2> lockByTenantIdx(@Param("tenantId") ICFKeyHash256 requiredTenantId);

	/**
	 *	BusModelScopeByTenantIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	default List<BusModelJpaDelSubDep2> lockByTenantIdx(IBusModelScopeByTenantIdxKey key) {
		return( lockByTenantIdx(key.getRequiredTenantId()));
	}

	// BusModelJpaDelDep specified delete-by-index methods

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param optionalDefSchemaId
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional
	@Lock(LockModeType.WRITE)
	@Query("select r from BusModelJpaDelDep r where r.optionalLookupDefSchema.requiredId = :defSchemaId")
	List<BusModelJpaDelSubDep2> lockByDefSchemaIdx(@Param("defSchemaId") ICFKeyHash256 optionalDefSchemaId);

	/**
	 *	BusModelDelDepByDefSchemaIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	default List<BusModelJpaDelSubDep2> lockByDefSchemaIdx(IBusModelDelDepByDefSchemaIdxKey key) {
		return( lockByDefSchemaIdx(key.getOptionalDefSchemaId()));
	}

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredRelationId
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional
	@Lock(LockModeType.WRITE)
	@Query("select r from BusModelJpaDelDep r where r.requiredLookupRelation.requiredId = :relationId")
	List<BusModelJpaDelSubDep2> lockByDelDepIdx(@Param("relationId") ICFKeyHash256 requiredRelationId);

	/**
	 *	BusModelDelDepByDelDepIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	default List<BusModelJpaDelSubDep2> lockByDelDepIdx(IBusModelDelDepByDelDepIdxKey key) {
		return( lockByDelDepIdx(key.getRequiredRelationId()));
	}

	// BusModelJpaDelSubDep2 specified delete-by-index methods

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredDelSubDep1Id
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional
	@Lock(LockModeType.WRITE)
	@Query("select r from BusModelJpaDelSubDep2 r where r.requiredContainerDelSubDep1.requiredId = :delSubDep1Id")
	List<BusModelJpaDelSubDep2> lockByContDelDep1Idx(@Param("delSubDep1Id") ICFKeyHash256 requiredDelSubDep1Id);

	/**
	 *	BusModelDelSubDep2ByContDelDep1IdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	default List<BusModelJpaDelSubDep2> lockByContDelDep1Idx(IBusModelDelSubDep2ByContDelDep1IdxKey key) {
		return( lockByContDelDep1Idx(key.getRequiredDelSubDep1Id()));
	}

	/**
	 *	Argument-cored lock database entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredDelSubDep1Id
	 *		@param requiredName
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	@Transactional
	@Lock(LockModeType.WRITE)
	@Query("select r from BusModelJpaDelSubDep2 r where r.requiredContainerDelSubDep1.requiredId = :delSubDep1Id and r.requiredName = :name")
	BusModelJpaDelSubDep2 lockByUNameIdx(@Param("delSubDep1Id") ICFKeyHash256 requiredDelSubDep1Id,
		@Param("name") String requiredName);

	/**
	 *	BusModelDelSubDep2ByUNameIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	default BusModelJpaDelSubDep2 lockByUNameIdx(IBusModelDelSubDep2ByUNameIdxKey key) {
		return( lockByUNameIdx(key.getRequiredDelSubDep1Id(), key.getRequiredName()));
	}

	// BusModelJpaScope specified delete-by-index methods

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredId
	 */
	@Transactional
	@Modifying
	@Query("delete from BusModelJpaScope r where r.requiredId = :id")
	void deleteByIdIdx(@Param("id") ICFKeyHash256 requiredId);

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredTenantId
	 */
	@Transactional
	@Modifying
	@Query("delete from BusModelJpaScope r where r.requiredTenantId = :tenantId")
	void deleteByTenantIdx(@Param("tenantId") ICFKeyHash256 requiredTenantId);

	/**
	 *	BusModelScopeByTenantIdxKey based lock method for object-cored access.
	 *
	 *		@param key The BusModelScopeByTenantIdxKey of the entity to be locked.
	 */
	default void deleteByTenantIdx(IBusModelScopeByTenantIdxKey key) {
		deleteByTenantIdx(key.getRequiredTenantId());
	}

	// BusModelJpaDelDep specified delete-by-index methods

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param optionalDefSchemaId
	 */
	@Transactional
	@Modifying
	@Query("delete from BusModelJpaDelDep r where r.optionalLookupDefSchema.requiredId = :defSchemaId")
	void deleteByDefSchemaIdx(@Param("defSchemaId") ICFKeyHash256 optionalDefSchemaId);

	/**
	 *	BusModelDelDepByDefSchemaIdxKey based lock method for object-cored access.
	 *
	 *		@param key The BusModelDelDepByDefSchemaIdxKey of the entity to be locked.
	 */
	default void deleteByDefSchemaIdx(IBusModelDelDepByDefSchemaIdxKey key) {
		deleteByDefSchemaIdx(key.getOptionalDefSchemaId());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredRelationId
	 */
	@Transactional
	@Modifying
	@Query("delete from BusModelJpaDelDep r where r.requiredLookupRelation.requiredId = :relationId")
	void deleteByDelDepIdx(@Param("relationId") ICFKeyHash256 requiredRelationId);

	/**
	 *	BusModelDelDepByDelDepIdxKey based lock method for object-cored access.
	 *
	 *		@param key The BusModelDelDepByDelDepIdxKey of the entity to be locked.
	 */
	default void deleteByDelDepIdx(IBusModelDelDepByDelDepIdxKey key) {
		deleteByDelDepIdx(key.getRequiredRelationId());
	}

	// BusModelJpaDelSubDep2 specified delete-by-index methods

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredDelSubDep1Id
	 */
	@Transactional
	@Modifying
	@Query("delete from BusModelJpaDelSubDep2 r where r.requiredContainerDelSubDep1.requiredId = :delSubDep1Id")
	void deleteByContDelDep1Idx(@Param("delSubDep1Id") ICFKeyHash256 requiredDelSubDep1Id);

	/**
	 *	BusModelDelSubDep2ByContDelDep1IdxKey based lock method for object-cored access.
	 *
	 *		@param key The BusModelDelSubDep2ByContDelDep1IdxKey of the entity to be locked.
	 */
	default void deleteByContDelDep1Idx(IBusModelDelSubDep2ByContDelDep1IdxKey key) {
		deleteByContDelDep1Idx(key.getRequiredDelSubDep1Id());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredDelSubDep1Id
	 *		@param requiredName
	 */
	@Transactional
	@Modifying
	@Query("delete from BusModelJpaDelSubDep2 r where r.requiredContainerDelSubDep1.requiredId = :delSubDep1Id and r.requiredName = :name")
	void deleteByUNameIdx(@Param("delSubDep1Id") ICFKeyHash256 requiredDelSubDep1Id,
		@Param("name") String requiredName);

	/**
	 *	BusModelDelSubDep2ByUNameIdxKey based lock method for object-cored access.
	 *
	 *		@param key The BusModelDelSubDep2ByUNameIdxKey of the entity to be locked.
	 */
	default void deleteByUNameIdx(IBusModelDelSubDep2ByUNameIdxKey key) {
		deleteByUNameIdx(key.getRequiredDelSubDep1Id(), key.getRequiredName());
	}

}
