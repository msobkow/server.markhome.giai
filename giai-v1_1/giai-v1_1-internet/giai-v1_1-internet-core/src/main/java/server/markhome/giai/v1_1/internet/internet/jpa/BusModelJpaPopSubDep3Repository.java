// Description: Java 25 Spring JPA Repository for PopSubDep3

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
 *	JpaRepository for the BusModelJpaPopSubDep3 entities defined in server.markhome.giai.v1_1.internet.internet.jpa.
 *	The manufactured repositories try to provide a rich, do-it-all interface to the JPA data store, with both object and argument-cored implementations of the interface defined.
 */
@Transactional(readOnly = true)
public interface BusModelJpaPopSubDep3Repository extends JpaRepository<BusModelJpaPopSubDep3, $implCommaIJavaOptAtomType$> {

	@Transactional
	@Modifying
	BusModelJpaPopSubDep3 save(BusModelJpaPopSubDep3 obj);

	/**
	 *	Argument-cored get database instance for compatibility with the current MSS code factory code base.
	 *
	 *		@param requiredId
	 *
	 *		@return The retrieved entity, usually from the JPA cache, or null if no such entity exists.
	 */
	@Query("select r from BusModelJpaScope r where r.requiredId = :id")
	BusModelJpaPopSubDep3 get(@Param("id") ICFKeyHash256 requiredId);

	// BusModelJpaScope specified index readers

	/**
	 *	Read zero or more entities into a List using the columns of the BusModelScopeByTenantIdxKey as arguments.
	 *
	 *		@param requiredTenantId
	 *
	 *		@return List&lt;BusModelJpaPopSubDep3&gt; of the found entities, typically from the JPA cache, or an empty list if no such entities exist.
	 */
	@Query("select r from BusModelJpaScope r where r.requiredTenantId = :tenantId")
	List<BusModelJpaPopSubDep3> findByTenantIdx(@Param("tenantId") ICFKeyHash256 requiredTenantId);

	/**
	 *	BusModelScopeByTenantIdxKey entity list reader convenience method for object-cored access.
	 *
	 *		@param key The BusModelScopeByTenantIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty, typically populated from the JPA cache.
	 */
	default List<BusModelJpaPopSubDep3> findByTenantIdx(IBusModelScopeByTenantIdxKey key) {
		return( findByTenantIdx(key.getRequiredTenantId()));
	}

	// BusModelJpaPopDep specified index readers

	/**
	 *	Read zero or more entities into a List using the columns of the BusModelPopDepByRelationIdxKey as arguments.
	 *
	 *		@param requiredRelationId
	 *
	 *		@return List&lt;BusModelJpaPopSubDep3&gt; of the found entities, typically from the JPA cache, or an empty list if no such entities exist.
	 */
	@Query("select r from BusModelJpaPopDep r where r.requiredLookupRelation.requiredId = :relationId")
	List<BusModelJpaPopSubDep3> findByRelationIdx(@Param("relationId") ICFKeyHash256 requiredRelationId);

	/**
	 *	BusModelPopDepByRelationIdxKey entity list reader convenience method for object-cored access.
	 *
	 *		@param key The BusModelPopDepByRelationIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty, typically populated from the JPA cache.
	 */
	default List<BusModelJpaPopSubDep3> findByRelationIdx(IBusModelPopDepByRelationIdxKey key) {
		return( findByRelationIdx(key.getRequiredRelationId()));
	}

	/**
	 *	Read zero or more entities into a List using the columns of the BusModelPopDepByDefSchemaIdxKey as arguments.
	 *
	 *		@param optionalDefSchemaId
	 *
	 *		@return List&lt;BusModelJpaPopSubDep3&gt; of the found entities, typically from the JPA cache, or an empty list if no such entities exist.
	 */
	@Query("select r from BusModelJpaPopDep r where r.optionalLookupDefSchema.requiredId = :defSchemaId")
	List<BusModelJpaPopSubDep3> findByDefSchemaIdx(@Param("defSchemaId") ICFKeyHash256 optionalDefSchemaId);

	/**
	 *	BusModelPopDepByDefSchemaIdxKey entity list reader convenience method for object-cored access.
	 *
	 *		@param key The BusModelPopDepByDefSchemaIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty, typically populated from the JPA cache.
	 */
	default List<BusModelJpaPopSubDep3> findByDefSchemaIdx(IBusModelPopDepByDefSchemaIdxKey key) {
		return( findByDefSchemaIdx(key.getOptionalDefSchemaId()));
	}

	// BusModelJpaPopSubDep3 specified index readers

	/**
	 *	Read zero or more entities into a List using the columns of the BusModelPopSubDep3ByPopSubDep2IdxKey as arguments.
	 *
	 *		@param requiredPopSubDep2Id
	 *
	 *		@return List&lt;BusModelJpaPopSubDep3&gt; of the found entities, typically from the JPA cache, or an empty list if no such entities exist.
	 */
	@Query("select r from BusModelJpaPopSubDep3 r where r.requiredContainerPopSubDep2.requiredId = :popSubDep2Id")
	List<BusModelJpaPopSubDep3> findByPopSubDep2Idx(@Param("popSubDep2Id") ICFKeyHash256 requiredPopSubDep2Id);

	/**
	 *	BusModelPopSubDep3ByPopSubDep2IdxKey entity list reader convenience method for object-cored access.
	 *
	 *		@param key The BusModelPopSubDep3ByPopSubDep2IdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty, typically populated from the JPA cache.
	 */
	default List<BusModelJpaPopSubDep3> findByPopSubDep2Idx(IBusModelPopSubDep3ByPopSubDep2IdxKey key) {
		return( findByPopSubDep2Idx(key.getRequiredPopSubDep2Id()));
	}

	/**
	 *	Read an entity using the columns of the BusModelPopSubDep3ByUNameIdxKey as arguments.
	 *
	 *		@param requiredPopSubDep2Id
	 *		@param requiredName
	 *
	 *		@return The found entity, typically from the JPA cache, or null if no such entity exists.
	 */
	@Query("select r from BusModelJpaPopSubDep3 r where r.requiredContainerPopSubDep2.requiredId = :popSubDep2Id and r.requiredName = :name")
	BusModelJpaPopSubDep3 findByUNameIdx(@Param("popSubDep2Id") ICFKeyHash256 requiredPopSubDep2Id,
		@Param("name") String requiredName);

	/**
	 *	BusModelPopSubDep3ByUNameIdxKey entity reader convenience method for object-cored access.
	 *
	 *		@param key The BusModelPopSubDep3ByUNameIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity, typically from the JPA cache, or null if no such entity exists.
	 */
	default BusModelJpaPopSubDep3 findByUNameIdx(IBusModelPopSubDep3ByUNameIdxKey key) {
		return( findByUNameIdx(key.getRequiredPopSubDep2Id(), key.getRequiredName()));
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
	BusModelJpaPopSubDep3 lockByIdIdx(@Param("id") ICFKeyHash256 requiredId);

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
	List<BusModelJpaPopSubDep3> lockByTenantIdx(@Param("tenantId") ICFKeyHash256 requiredTenantId);

	/**
	 *	BusModelScopeByTenantIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	default List<BusModelJpaPopSubDep3> lockByTenantIdx(IBusModelScopeByTenantIdxKey key) {
		return( lockByTenantIdx(key.getRequiredTenantId()));
	}

	// BusModelJpaPopDep specified delete-by-index methods

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredRelationId
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional
	@Lock(LockModeType.WRITE)
	@Query("select r from BusModelJpaPopDep r where r.requiredLookupRelation.requiredId = :relationId")
	List<BusModelJpaPopSubDep3> lockByRelationIdx(@Param("relationId") ICFKeyHash256 requiredRelationId);

	/**
	 *	BusModelPopDepByRelationIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	default List<BusModelJpaPopSubDep3> lockByRelationIdx(IBusModelPopDepByRelationIdxKey key) {
		return( lockByRelationIdx(key.getRequiredRelationId()));
	}

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param optionalDefSchemaId
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional
	@Lock(LockModeType.WRITE)
	@Query("select r from BusModelJpaPopDep r where r.optionalLookupDefSchema.requiredId = :defSchemaId")
	List<BusModelJpaPopSubDep3> lockByDefSchemaIdx(@Param("defSchemaId") ICFKeyHash256 optionalDefSchemaId);

	/**
	 *	BusModelPopDepByDefSchemaIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	default List<BusModelJpaPopSubDep3> lockByDefSchemaIdx(IBusModelPopDepByDefSchemaIdxKey key) {
		return( lockByDefSchemaIdx(key.getOptionalDefSchemaId()));
	}

	// BusModelJpaPopSubDep3 specified delete-by-index methods

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredPopSubDep2Id
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional
	@Lock(LockModeType.WRITE)
	@Query("select r from BusModelJpaPopSubDep3 r where r.requiredContainerPopSubDep2.requiredId = :popSubDep2Id")
	List<BusModelJpaPopSubDep3> lockByPopSubDep2Idx(@Param("popSubDep2Id") ICFKeyHash256 requiredPopSubDep2Id);

	/**
	 *	BusModelPopSubDep3ByPopSubDep2IdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	default List<BusModelJpaPopSubDep3> lockByPopSubDep2Idx(IBusModelPopSubDep3ByPopSubDep2IdxKey key) {
		return( lockByPopSubDep2Idx(key.getRequiredPopSubDep2Id()));
	}

	/**
	 *	Argument-cored lock database entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredPopSubDep2Id
	 *		@param requiredName
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	@Transactional
	@Lock(LockModeType.WRITE)
	@Query("select r from BusModelJpaPopSubDep3 r where r.requiredContainerPopSubDep2.requiredId = :popSubDep2Id and r.requiredName = :name")
	BusModelJpaPopSubDep3 lockByUNameIdx(@Param("popSubDep2Id") ICFKeyHash256 requiredPopSubDep2Id,
		@Param("name") String requiredName);

	/**
	 *	BusModelPopSubDep3ByUNameIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	default BusModelJpaPopSubDep3 lockByUNameIdx(IBusModelPopSubDep3ByUNameIdxKey key) {
		return( lockByUNameIdx(key.getRequiredPopSubDep2Id(), key.getRequiredName()));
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

	// BusModelJpaPopDep specified delete-by-index methods

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredRelationId
	 */
	@Transactional
	@Modifying
	@Query("delete from BusModelJpaPopDep r where r.requiredLookupRelation.requiredId = :relationId")
	void deleteByRelationIdx(@Param("relationId") ICFKeyHash256 requiredRelationId);

	/**
	 *	BusModelPopDepByRelationIdxKey based lock method for object-cored access.
	 *
	 *		@param key The BusModelPopDepByRelationIdxKey of the entity to be locked.
	 */
	default void deleteByRelationIdx(IBusModelPopDepByRelationIdxKey key) {
		deleteByRelationIdx(key.getRequiredRelationId());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param optionalDefSchemaId
	 */
	@Transactional
	@Modifying
	@Query("delete from BusModelJpaPopDep r where r.optionalLookupDefSchema.requiredId = :defSchemaId")
	void deleteByDefSchemaIdx(@Param("defSchemaId") ICFKeyHash256 optionalDefSchemaId);

	/**
	 *	BusModelPopDepByDefSchemaIdxKey based lock method for object-cored access.
	 *
	 *		@param key The BusModelPopDepByDefSchemaIdxKey of the entity to be locked.
	 */
	default void deleteByDefSchemaIdx(IBusModelPopDepByDefSchemaIdxKey key) {
		deleteByDefSchemaIdx(key.getOptionalDefSchemaId());
	}

	// BusModelJpaPopSubDep3 specified delete-by-index methods

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredPopSubDep2Id
	 */
	@Transactional
	@Modifying
	@Query("delete from BusModelJpaPopSubDep3 r where r.requiredContainerPopSubDep2.requiredId = :popSubDep2Id")
	void deleteByPopSubDep2Idx(@Param("popSubDep2Id") ICFKeyHash256 requiredPopSubDep2Id);

	/**
	 *	BusModelPopSubDep3ByPopSubDep2IdxKey based lock method for object-cored access.
	 *
	 *		@param key The BusModelPopSubDep3ByPopSubDep2IdxKey of the entity to be locked.
	 */
	default void deleteByPopSubDep2Idx(IBusModelPopSubDep3ByPopSubDep2IdxKey key) {
		deleteByPopSubDep2Idx(key.getRequiredPopSubDep2Id());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredPopSubDep2Id
	 *		@param requiredName
	 */
	@Transactional
	@Modifying
	@Query("delete from BusModelJpaPopSubDep3 r where r.requiredContainerPopSubDep2.requiredId = :popSubDep2Id and r.requiredName = :name")
	void deleteByUNameIdx(@Param("popSubDep2Id") ICFKeyHash256 requiredPopSubDep2Id,
		@Param("name") String requiredName);

	/**
	 *	BusModelPopSubDep3ByUNameIdxKey based lock method for object-cored access.
	 *
	 *		@param key The BusModelPopSubDep3ByUNameIdxKey of the entity to be locked.
	 */
	default void deleteByUNameIdx(IBusModelPopSubDep3ByUNameIdxKey key) {
		deleteByUNameIdx(key.getRequiredPopSubDep2Id(), key.getRequiredName());
	}

}
