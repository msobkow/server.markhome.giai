// Description: Java 25 Spring JPA Repository for TableTweak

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
 *	JpaRepository for the BusModelJpaTableTweak entities defined in server.markhome.giai.v1_1.internet.internet.jpa.
 *	The manufactured repositories try to provide a rich, do-it-all interface to the JPA data store, with both object and argument-cored implementations of the interface defined.
 */
@Transactional(readOnly = true)
public interface BusModelJpaTableTweakRepository extends JpaRepository<BusModelJpaTableTweak, $implCommaIJavaOptAtomType$> {

	@Transactional
	@Modifying
	BusModelJpaTableTweak save(BusModelJpaTableTweak obj);

	/**
	 *	Argument-cored get database instance for compatibility with the current MSS code factory code base.
	 *
	 *		@param requiredId
	 *
	 *		@return The retrieved entity, usually from the JPA cache, or null if no such entity exists.
	 */
	@Query("select r from BusModelJpaTweak r where r.requiredId = :id")
	BusModelJpaTableTweak get(@Param("id") ICFKeyHash256 requiredId);

	// BusModelJpaTweak specified index readers

	/**
	 *	Read an entity using the columns of the BusModelTweakByUNameIdxKey as arguments.
	 *
	 *		@param requiredScopeId
	 *		@param requiredName
	 *
	 *		@return The found entity, typically from the JPA cache, or null if no such entity exists.
	 */
	@Query("select r from BusModelJpaTweak r where r.requiredContainerScopeDef.requiredId = :scopeId and r.requiredName = :name")
	BusModelJpaTableTweak findByUNameIdx(@Param("scopeId") ICFKeyHash256 requiredScopeId,
		@Param("name") String requiredName);

	/**
	 *	BusModelTweakByUNameIdxKey entity reader convenience method for object-cored access.
	 *
	 *		@param key The BusModelTweakByUNameIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity, typically from the JPA cache, or null if no such entity exists.
	 */
	default BusModelJpaTableTweak findByUNameIdx(IBusModelTweakByUNameIdxKey key) {
		return( findByUNameIdx(key.getRequiredScopeId(), key.getRequiredName()));
	}

	/**
	 *	Read zero or more entities into a List using the columns of the BusModelTweakByValTentIdxKey as arguments.
	 *
	 *		@param requiredTenantId
	 *
	 *		@return List&lt;BusModelJpaTableTweak&gt; of the found entities, typically from the JPA cache, or an empty list if no such entities exist.
	 */
	@Query("select r from BusModelJpaTweak r where r.requiredTenantId = :tenantId")
	List<BusModelJpaTableTweak> findByValTentIdx(@Param("tenantId") ICFKeyHash256 requiredTenantId);

	/**
	 *	BusModelTweakByValTentIdxKey entity list reader convenience method for object-cored access.
	 *
	 *		@param key The BusModelTweakByValTentIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty, typically populated from the JPA cache.
	 */
	default List<BusModelJpaTableTweak> findByValTentIdx(IBusModelTweakByValTentIdxKey key) {
		return( findByValTentIdx(key.getRequiredTenantId()));
	}

	/**
	 *	Read zero or more entities into a List using the columns of the BusModelTweakByScopeIdxKey as arguments.
	 *
	 *		@param requiredScopeId
	 *
	 *		@return List&lt;BusModelJpaTableTweak&gt; of the found entities, typically from the JPA cache, or an empty list if no such entities exist.
	 */
	@Query("select r from BusModelJpaTweak r where r.requiredContainerScopeDef.requiredId = :scopeId")
	List<BusModelJpaTableTweak> findByScopeIdx(@Param("scopeId") ICFKeyHash256 requiredScopeId);

	/**
	 *	BusModelTweakByScopeIdxKey entity list reader convenience method for object-cored access.
	 *
	 *		@param key The BusModelTweakByScopeIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty, typically populated from the JPA cache.
	 */
	default List<BusModelJpaTableTweak> findByScopeIdx(IBusModelTweakByScopeIdxKey key) {
		return( findByScopeIdx(key.getRequiredScopeId()));
	}

	/**
	 *	Read zero or more entities into a List using the columns of the BusModelTweakByDefSchemaIdxKey as arguments.
	 *
	 *		@param optionalDefSchemaId
	 *
	 *		@return List&lt;BusModelJpaTableTweak&gt; of the found entities, typically from the JPA cache, or an empty list if no such entities exist.
	 */
	@Query("select r from BusModelJpaTweak r where r.optionalLookupDefSchema.requiredId = :defSchemaId")
	List<BusModelJpaTableTweak> findByDefSchemaIdx(@Param("defSchemaId") ICFKeyHash256 optionalDefSchemaId);

	/**
	 *	BusModelTweakByDefSchemaIdxKey entity list reader convenience method for object-cored access.
	 *
	 *		@param key The BusModelTweakByDefSchemaIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty, typically populated from the JPA cache.
	 */
	default List<BusModelJpaTableTweak> findByDefSchemaIdx(IBusModelTweakByDefSchemaIdxKey key) {
		return( findByDefSchemaIdx(key.getOptionalDefSchemaId()));
	}

	/**
	 *	Read an entity using the columns of the BusModelTweakByUDefIdxKey as arguments.
	 *
	 *		@param requiredTenantId
	 *		@param requiredScopeId
	 *		@param optionalDefSchemaTenantId
	 *		@param optionalDefSchemaId
	 *		@param requiredName
	 *
	 *		@return The found entity, typically from the JPA cache, or null if no such entity exists.
	 */
	@Query("select r from BusModelJpaTweak r where r.requiredTenantId = :tenantId and r.requiredContainerScopeDef.requiredId = :scopeId and r.optionalDefSchemaTenantId = :defSchemaTenantId and r.optionalLookupDefSchema.requiredId = :defSchemaId and r.requiredName = :name")
	BusModelJpaTableTweak findByUDefIdx(@Param("tenantId") ICFKeyHash256 requiredTenantId,
		@Param("scopeId") ICFKeyHash256 requiredScopeId,
		@Param("defSchemaTenantId") ICFKeyHash256 optionalDefSchemaTenantId,
		@Param("defSchemaId") ICFKeyHash256 optionalDefSchemaId,
		@Param("name") String requiredName);

	/**
	 *	BusModelTweakByUDefIdxKey entity reader convenience method for object-cored access.
	 *
	 *		@param key The BusModelTweakByUDefIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity, typically from the JPA cache, or null if no such entity exists.
	 */
	default BusModelJpaTableTweak findByUDefIdx(IBusModelTweakByUDefIdxKey key) {
		return( findByUDefIdx(key.getRequiredTenantId(), key.getRequiredScopeId(), key.getOptionalDefSchemaTenantId(), key.getOptionalDefSchemaId(), key.getRequiredName()));
	}

	// BusModelJpaTableTweak specified index readers

	/**
	 *	Read zero or more entities into a List using the columns of the BusModelTableTweakByTableIdxKey as arguments.
	 *
	 *		@param requiredTableId
	 *
	 *		@return List&lt;BusModelJpaTableTweak&gt; of the found entities, typically from the JPA cache, or an empty list if no such entities exist.
	 */
	@Query("select r from BusModelJpaTableTweak r where r.requiredContainerTableDef.requiredId = :tableId")
	List<BusModelJpaTableTweak> findByTableIdx(@Param("tableId") ICFKeyHash256 requiredTableId);

	/**
	 *	BusModelTableTweakByTableIdxKey entity list reader convenience method for object-cored access.
	 *
	 *		@param key The BusModelTableTweakByTableIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty, typically populated from the JPA cache.
	 */
	default List<BusModelJpaTableTweak> findByTableIdx(IBusModelTableTweakByTableIdxKey key) {
		return( findByTableIdx(key.getRequiredTableId()));
	}

	// BusModelJpaTweak specified delete-by-index methods

	/**
	 *	Argument-cored lock database entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredId
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	@Transactional
	@Lock(LockModeType.WRITE)
	@Query("select r from BusModelJpaTweak r where r.requiredId = :id")
	BusModelJpaTableTweak lockByIdIdx(@Param("id") ICFKeyHash256 requiredId);

	/**
	 *	Argument-cored lock database entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredScopeId
	 *		@param requiredName
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	@Transactional
	@Lock(LockModeType.WRITE)
	@Query("select r from BusModelJpaTweak r where r.requiredContainerScopeDef.requiredId = :scopeId and r.requiredName = :name")
	BusModelJpaTableTweak lockByUNameIdx(@Param("scopeId") ICFKeyHash256 requiredScopeId,
		@Param("name") String requiredName);

	/**
	 *	BusModelTweakByUNameIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	default BusModelJpaTableTweak lockByUNameIdx(IBusModelTweakByUNameIdxKey key) {
		return( lockByUNameIdx(key.getRequiredScopeId(), key.getRequiredName()));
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
	@Query("select r from BusModelJpaTweak r where r.requiredTenantId = :tenantId")
	List<BusModelJpaTableTweak> lockByValTentIdx(@Param("tenantId") ICFKeyHash256 requiredTenantId);

	/**
	 *	BusModelTweakByValTentIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	default List<BusModelJpaTableTweak> lockByValTentIdx(IBusModelTweakByValTentIdxKey key) {
		return( lockByValTentIdx(key.getRequiredTenantId()));
	}

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredScopeId
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional
	@Lock(LockModeType.WRITE)
	@Query("select r from BusModelJpaTweak r where r.requiredContainerScopeDef.requiredId = :scopeId")
	List<BusModelJpaTableTweak> lockByScopeIdx(@Param("scopeId") ICFKeyHash256 requiredScopeId);

	/**
	 *	BusModelTweakByScopeIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	default List<BusModelJpaTableTweak> lockByScopeIdx(IBusModelTweakByScopeIdxKey key) {
		return( lockByScopeIdx(key.getRequiredScopeId()));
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
	@Query("select r from BusModelJpaTweak r where r.optionalLookupDefSchema.requiredId = :defSchemaId")
	List<BusModelJpaTableTweak> lockByDefSchemaIdx(@Param("defSchemaId") ICFKeyHash256 optionalDefSchemaId);

	/**
	 *	BusModelTweakByDefSchemaIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	default List<BusModelJpaTableTweak> lockByDefSchemaIdx(IBusModelTweakByDefSchemaIdxKey key) {
		return( lockByDefSchemaIdx(key.getOptionalDefSchemaId()));
	}

	/**
	 *	Argument-cored lock database entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredTenantId
	 *		@param requiredScopeId
	 *		@param optionalDefSchemaTenantId
	 *		@param optionalDefSchemaId
	 *		@param requiredName
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	@Transactional
	@Lock(LockModeType.WRITE)
	@Query("select r from BusModelJpaTweak r where r.requiredTenantId = :tenantId and r.requiredContainerScopeDef.requiredId = :scopeId and r.optionalDefSchemaTenantId = :defSchemaTenantId and r.optionalLookupDefSchema.requiredId = :defSchemaId and r.requiredName = :name")
	BusModelJpaTableTweak lockByUDefIdx(@Param("tenantId") ICFKeyHash256 requiredTenantId,
		@Param("scopeId") ICFKeyHash256 requiredScopeId,
		@Param("defSchemaTenantId") ICFKeyHash256 optionalDefSchemaTenantId,
		@Param("defSchemaId") ICFKeyHash256 optionalDefSchemaId,
		@Param("name") String requiredName);

	/**
	 *	BusModelTweakByUDefIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	default BusModelJpaTableTweak lockByUDefIdx(IBusModelTweakByUDefIdxKey key) {
		return( lockByUDefIdx(key.getRequiredTenantId(), key.getRequiredScopeId(), key.getOptionalDefSchemaTenantId(), key.getOptionalDefSchemaId(), key.getRequiredName()));
	}

	// BusModelJpaTableTweak specified delete-by-index methods

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredTableId
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional
	@Lock(LockModeType.WRITE)
	@Query("select r from BusModelJpaTableTweak r where r.requiredContainerTableDef.requiredId = :tableId")
	List<BusModelJpaTableTweak> lockByTableIdx(@Param("tableId") ICFKeyHash256 requiredTableId);

	/**
	 *	BusModelTableTweakByTableIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	default List<BusModelJpaTableTweak> lockByTableIdx(IBusModelTableTweakByTableIdxKey key) {
		return( lockByTableIdx(key.getRequiredTableId()));
	}

	// BusModelJpaTweak specified delete-by-index methods

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredId
	 */
	@Transactional
	@Modifying
	@Query("delete from BusModelJpaTweak r where r.requiredId = :id")
	void deleteByIdIdx(@Param("id") ICFKeyHash256 requiredId);

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredScopeId
	 *		@param requiredName
	 */
	@Transactional
	@Modifying
	@Query("delete from BusModelJpaTweak r where r.requiredContainerScopeDef.requiredId = :scopeId and r.requiredName = :name")
	void deleteByUNameIdx(@Param("scopeId") ICFKeyHash256 requiredScopeId,
		@Param("name") String requiredName);

	/**
	 *	BusModelTweakByUNameIdxKey based lock method for object-cored access.
	 *
	 *		@param key The BusModelTweakByUNameIdxKey of the entity to be locked.
	 */
	default void deleteByUNameIdx(IBusModelTweakByUNameIdxKey key) {
		deleteByUNameIdx(key.getRequiredScopeId(), key.getRequiredName());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredTenantId
	 */
	@Transactional
	@Modifying
	@Query("delete from BusModelJpaTweak r where r.requiredTenantId = :tenantId")
	void deleteByValTentIdx(@Param("tenantId") ICFKeyHash256 requiredTenantId);

	/**
	 *	BusModelTweakByValTentIdxKey based lock method for object-cored access.
	 *
	 *		@param key The BusModelTweakByValTentIdxKey of the entity to be locked.
	 */
	default void deleteByValTentIdx(IBusModelTweakByValTentIdxKey key) {
		deleteByValTentIdx(key.getRequiredTenantId());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredScopeId
	 */
	@Transactional
	@Modifying
	@Query("delete from BusModelJpaTweak r where r.requiredContainerScopeDef.requiredId = :scopeId")
	void deleteByScopeIdx(@Param("scopeId") ICFKeyHash256 requiredScopeId);

	/**
	 *	BusModelTweakByScopeIdxKey based lock method for object-cored access.
	 *
	 *		@param key The BusModelTweakByScopeIdxKey of the entity to be locked.
	 */
	default void deleteByScopeIdx(IBusModelTweakByScopeIdxKey key) {
		deleteByScopeIdx(key.getRequiredScopeId());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param optionalDefSchemaId
	 */
	@Transactional
	@Modifying
	@Query("delete from BusModelJpaTweak r where r.optionalLookupDefSchema.requiredId = :defSchemaId")
	void deleteByDefSchemaIdx(@Param("defSchemaId") ICFKeyHash256 optionalDefSchemaId);

	/**
	 *	BusModelTweakByDefSchemaIdxKey based lock method for object-cored access.
	 *
	 *		@param key The BusModelTweakByDefSchemaIdxKey of the entity to be locked.
	 */
	default void deleteByDefSchemaIdx(IBusModelTweakByDefSchemaIdxKey key) {
		deleteByDefSchemaIdx(key.getOptionalDefSchemaId());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredTenantId
	 *		@param requiredScopeId
	 *		@param optionalDefSchemaTenantId
	 *		@param optionalDefSchemaId
	 *		@param requiredName
	 */
	@Transactional
	@Modifying
	@Query("delete from BusModelJpaTweak r where r.requiredTenantId = :tenantId and r.requiredContainerScopeDef.requiredId = :scopeId and r.optionalDefSchemaTenantId = :defSchemaTenantId and r.optionalLookupDefSchema.requiredId = :defSchemaId and r.requiredName = :name")
	void deleteByUDefIdx(@Param("tenantId") ICFKeyHash256 requiredTenantId,
		@Param("scopeId") ICFKeyHash256 requiredScopeId,
		@Param("defSchemaTenantId") ICFKeyHash256 optionalDefSchemaTenantId,
		@Param("defSchemaId") ICFKeyHash256 optionalDefSchemaId,
		@Param("name") String requiredName);

	/**
	 *	BusModelTweakByUDefIdxKey based lock method for object-cored access.
	 *
	 *		@param key The BusModelTweakByUDefIdxKey of the entity to be locked.
	 */
	default void deleteByUDefIdx(IBusModelTweakByUDefIdxKey key) {
		deleteByUDefIdx(key.getRequiredTenantId(), key.getRequiredScopeId(), key.getOptionalDefSchemaTenantId(), key.getOptionalDefSchemaId(), key.getRequiredName());
	}

	// BusModelJpaTableTweak specified delete-by-index methods

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredTableId
	 */
	@Transactional
	@Modifying
	@Query("delete from BusModelJpaTableTweak r where r.requiredContainerTableDef.requiredId = :tableId")
	void deleteByTableIdx(@Param("tableId") ICFKeyHash256 requiredTableId);

	/**
	 *	BusModelTableTweakByTableIdxKey based lock method for object-cored access.
	 *
	 *		@param key The BusModelTableTweakByTableIdxKey of the entity to be locked.
	 */
	default void deleteByTableIdx(IBusModelTableTweakByTableIdxKey key) {
		deleteByTableIdx(key.getRequiredTableId());
	}

}
