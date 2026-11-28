// Description: Java 25 Spring JPA Repository for DelSubDep3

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
 *	JpaRepository for the BusModelJpaDelSubDep3 entities defined in server.markhome.giai.v1_1.internet.internet.jpa.
 *	The manufactured repositories try to provide a rich, do-it-all interface to the JPA data store, with both object and argument-cored implementations of the interface defined.
 */
@Transactional(readOnly = true)
public interface BusModelJpaDelSubDep3Repository extends JpaRepository<BusModelJpaDelSubDep3, $implCommaIJavaOptAtomType$> {

	@Transactional
	@Modifying
	BusModelJpaDelSubDep3 save(BusModelJpaDelSubDep3 obj);

	/**
	 *	Argument-cored get database instance for compatibility with the current MSS code factory code base.
	 *
	 *		@param requiredId
	 *
	 *		@return The retrieved entity, usually from the JPA cache, or null if no such entity exists.
	 */
	@Query("select r from BusModelJpaScope r where r.requiredId = :id")
	BusModelJpaDelSubDep3 get(@Param("id") ICFKeyHash256 requiredId);

	// BusModelJpaScope specified index readers

	/**
	 *	Read zero or more entities into a List using the columns of the BusModelScopeByTenantIdxKey as arguments.
	 *
	 *		@param requiredTenantId
	 *
	 *		@return List&lt;BusModelJpaDelSubDep3&gt; of the found entities, typically from the JPA cache, or an empty list if no such entities exist.
	 */
	@Query("select r from BusModelJpaScope r where r.requiredTenantId = :tenantId")
	List<BusModelJpaDelSubDep3> findByTenantIdx(@Param("tenantId") ICFKeyHash256 requiredTenantId);

	/**
	 *	BusModelScopeByTenantIdxKey entity list reader convenience method for object-cored access.
	 *
	 *		@param key The BusModelScopeByTenantIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty, typically populated from the JPA cache.
	 */
	default List<BusModelJpaDelSubDep3> findByTenantIdx(IBusModelScopeByTenantIdxKey key) {
		return( findByTenantIdx(key.getRequiredTenantId()));
	}

	// BusModelJpaDelDep specified index readers

	/**
	 *	Read zero or more entities into a List using the columns of the BusModelDelDepByDefSchemaIdxKey as arguments.
	 *
	 *		@param optionalDefSchemaId
	 *
	 *		@return List&lt;BusModelJpaDelSubDep3&gt; of the found entities, typically from the JPA cache, or an empty list if no such entities exist.
	 */
	@Query("select r from BusModelJpaDelDep r where r.optionalLookupDefSchema.requiredId = :defSchemaId")
	List<BusModelJpaDelSubDep3> findByDefSchemaIdx(@Param("defSchemaId") ICFKeyHash256 optionalDefSchemaId);

	/**
	 *	BusModelDelDepByDefSchemaIdxKey entity list reader convenience method for object-cored access.
	 *
	 *		@param key The BusModelDelDepByDefSchemaIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty, typically populated from the JPA cache.
	 */
	default List<BusModelJpaDelSubDep3> findByDefSchemaIdx(IBusModelDelDepByDefSchemaIdxKey key) {
		return( findByDefSchemaIdx(key.getOptionalDefSchemaId()));
	}

	/**
	 *	Read zero or more entities into a List using the columns of the BusModelDelDepByDelDepIdxKey as arguments.
	 *
	 *		@param requiredRelationId
	 *
	 *		@return List&lt;BusModelJpaDelSubDep3&gt; of the found entities, typically from the JPA cache, or an empty list if no such entities exist.
	 */
	@Query("select r from BusModelJpaDelDep r where r.requiredLookupRelation.requiredId = :relationId")
	List<BusModelJpaDelSubDep3> findByDelDepIdx(@Param("relationId") ICFKeyHash256 requiredRelationId);

	/**
	 *	BusModelDelDepByDelDepIdxKey entity list reader convenience method for object-cored access.
	 *
	 *		@param key The BusModelDelDepByDelDepIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty, typically populated from the JPA cache.
	 */
	default List<BusModelJpaDelSubDep3> findByDelDepIdx(IBusModelDelDepByDelDepIdxKey key) {
		return( findByDelDepIdx(key.getRequiredRelationId()));
	}

	// BusModelJpaDelSubDep3 specified index readers

	/**
	 *	Read zero or more entities into a List using the columns of the BusModelDelSubDep3ByDelSubDep2IdxKey as arguments.
	 *
	 *		@param requiredDelSubDep2Id
	 *
	 *		@return List&lt;BusModelJpaDelSubDep3&gt; of the found entities, typically from the JPA cache, or an empty list if no such entities exist.
	 */
	@Query("select r from BusModelJpaDelSubDep3 r where r.requiredContainerDelSubDep2.requiredId = :delSubDep2Id")
	List<BusModelJpaDelSubDep3> findByDelSubDep2Idx(@Param("delSubDep2Id") ICFKeyHash256 requiredDelSubDep2Id);

	/**
	 *	BusModelDelSubDep3ByDelSubDep2IdxKey entity list reader convenience method for object-cored access.
	 *
	 *		@param key The BusModelDelSubDep3ByDelSubDep2IdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty, typically populated from the JPA cache.
	 */
	default List<BusModelJpaDelSubDep3> findByDelSubDep2Idx(IBusModelDelSubDep3ByDelSubDep2IdxKey key) {
		return( findByDelSubDep2Idx(key.getRequiredDelSubDep2Id()));
	}

	/**
	 *	Read an entity using the columns of the BusModelDelSubDep3ByUNameIdxKey as arguments.
	 *
	 *		@param requiredDelSubDep2Id
	 *		@param requiredName
	 *
	 *		@return The found entity, typically from the JPA cache, or null if no such entity exists.
	 */
	@Query("select r from BusModelJpaDelSubDep3 r where r.requiredContainerDelSubDep2.requiredId = :delSubDep2Id and r.requiredName = :name")
	BusModelJpaDelSubDep3 findByUNameIdx(@Param("delSubDep2Id") ICFKeyHash256 requiredDelSubDep2Id,
		@Param("name") String requiredName);

	/**
	 *	BusModelDelSubDep3ByUNameIdxKey entity reader convenience method for object-cored access.
	 *
	 *		@param key The BusModelDelSubDep3ByUNameIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity, typically from the JPA cache, or null if no such entity exists.
	 */
	default BusModelJpaDelSubDep3 findByUNameIdx(IBusModelDelSubDep3ByUNameIdxKey key) {
		return( findByUNameIdx(key.getRequiredDelSubDep2Id(), key.getRequiredName()));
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
	BusModelJpaDelSubDep3 lockByIdIdx(@Param("id") ICFKeyHash256 requiredId);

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
	List<BusModelJpaDelSubDep3> lockByTenantIdx(@Param("tenantId") ICFKeyHash256 requiredTenantId);

	/**
	 *	BusModelScopeByTenantIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	default List<BusModelJpaDelSubDep3> lockByTenantIdx(IBusModelScopeByTenantIdxKey key) {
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
	List<BusModelJpaDelSubDep3> lockByDefSchemaIdx(@Param("defSchemaId") ICFKeyHash256 optionalDefSchemaId);

	/**
	 *	BusModelDelDepByDefSchemaIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	default List<BusModelJpaDelSubDep3> lockByDefSchemaIdx(IBusModelDelDepByDefSchemaIdxKey key) {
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
	List<BusModelJpaDelSubDep3> lockByDelDepIdx(@Param("relationId") ICFKeyHash256 requiredRelationId);

	/**
	 *	BusModelDelDepByDelDepIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	default List<BusModelJpaDelSubDep3> lockByDelDepIdx(IBusModelDelDepByDelDepIdxKey key) {
		return( lockByDelDepIdx(key.getRequiredRelationId()));
	}

	// BusModelJpaDelSubDep3 specified delete-by-index methods

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredDelSubDep2Id
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional
	@Lock(LockModeType.WRITE)
	@Query("select r from BusModelJpaDelSubDep3 r where r.requiredContainerDelSubDep2.requiredId = :delSubDep2Id")
	List<BusModelJpaDelSubDep3> lockByDelSubDep2Idx(@Param("delSubDep2Id") ICFKeyHash256 requiredDelSubDep2Id);

	/**
	 *	BusModelDelSubDep3ByDelSubDep2IdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	default List<BusModelJpaDelSubDep3> lockByDelSubDep2Idx(IBusModelDelSubDep3ByDelSubDep2IdxKey key) {
		return( lockByDelSubDep2Idx(key.getRequiredDelSubDep2Id()));
	}

	/**
	 *	Argument-cored lock database entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredDelSubDep2Id
	 *		@param requiredName
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	@Transactional
	@Lock(LockModeType.WRITE)
	@Query("select r from BusModelJpaDelSubDep3 r where r.requiredContainerDelSubDep2.requiredId = :delSubDep2Id and r.requiredName = :name")
	BusModelJpaDelSubDep3 lockByUNameIdx(@Param("delSubDep2Id") ICFKeyHash256 requiredDelSubDep2Id,
		@Param("name") String requiredName);

	/**
	 *	BusModelDelSubDep3ByUNameIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	default BusModelJpaDelSubDep3 lockByUNameIdx(IBusModelDelSubDep3ByUNameIdxKey key) {
		return( lockByUNameIdx(key.getRequiredDelSubDep2Id(), key.getRequiredName()));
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

	// BusModelJpaDelSubDep3 specified delete-by-index methods

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredDelSubDep2Id
	 */
	@Transactional
	@Modifying
	@Query("delete from BusModelJpaDelSubDep3 r where r.requiredContainerDelSubDep2.requiredId = :delSubDep2Id")
	void deleteByDelSubDep2Idx(@Param("delSubDep2Id") ICFKeyHash256 requiredDelSubDep2Id);

	/**
	 *	BusModelDelSubDep3ByDelSubDep2IdxKey based lock method for object-cored access.
	 *
	 *		@param key The BusModelDelSubDep3ByDelSubDep2IdxKey of the entity to be locked.
	 */
	default void deleteByDelSubDep2Idx(IBusModelDelSubDep3ByDelSubDep2IdxKey key) {
		deleteByDelSubDep2Idx(key.getRequiredDelSubDep2Id());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredDelSubDep2Id
	 *		@param requiredName
	 */
	@Transactional
	@Modifying
	@Query("delete from BusModelJpaDelSubDep3 r where r.requiredContainerDelSubDep2.requiredId = :delSubDep2Id and r.requiredName = :name")
	void deleteByUNameIdx(@Param("delSubDep2Id") ICFKeyHash256 requiredDelSubDep2Id,
		@Param("name") String requiredName);

	/**
	 *	BusModelDelSubDep3ByUNameIdxKey based lock method for object-cored access.
	 *
	 *		@param key The BusModelDelSubDep3ByUNameIdxKey of the entity to be locked.
	 */
	default void deleteByUNameIdx(IBusModelDelSubDep3ByUNameIdxKey key) {
		deleteByUNameIdx(key.getRequiredDelSubDep2Id(), key.getRequiredName());
	}

}
