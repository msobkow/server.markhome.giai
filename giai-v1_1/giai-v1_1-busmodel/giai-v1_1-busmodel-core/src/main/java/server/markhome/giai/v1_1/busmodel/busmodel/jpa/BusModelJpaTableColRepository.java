// Description: Java 25 Spring JPA Repository for TableCol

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
 *	JpaRepository for the BusModelJpaTableCol entities defined in server.markhome.giai.v1_1.busmodel.busmodel.jpa.
 *	The manufactured repositories try to provide a rich, do-it-all interface to the JPA data store, with both object and argument-cored implementations of the interface defined.
 */
@Transactional(readOnly = true)
public interface BusModelJpaTableColRepository extends JpaRepository<BusModelJpaTableCol, $implCommaIJavaOptAtomType$> {

	@Transactional
	@Modifying
	BusModelJpaTableCol save(BusModelJpaTableCol obj);

	/**
	 *	Argument-cored get database instance for compatibility with the current MSS code factory code base.
	 *
	 *		@param requiredId
	 *
	 *		@return The retrieved entity, usually from the JPA cache, or null if no such entity exists.
	 */
	@Query("select r from BusModelJpaValue r where r.requiredId = :id")
	BusModelJpaTableCol get(@Param("id") ICFKeyHash256 requiredId);

	// BusModelJpaValue specified index readers

	/**
	 *	Read an entity using the columns of the BusModelValueByUNameIdxKey as arguments.
	 *
	 *		@param requiredScopeId
	 *		@param requiredName
	 *
	 *		@return The found entity, typically from the JPA cache, or null if no such entity exists.
	 */
	@Query("select r from BusModelJpaValue r where r.requiredContainerScope.requiredId = :scopeId and r.requiredName = :name")
	BusModelJpaTableCol findByUNameIdx(@Param("scopeId") ICFKeyHash256 requiredScopeId,
		@Param("name") String requiredName);

	/**
	 *	BusModelValueByUNameIdxKey entity reader convenience method for object-cored access.
	 *
	 *		@param key The BusModelValueByUNameIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity, typically from the JPA cache, or null if no such entity exists.
	 */
	default BusModelJpaTableCol findByUNameIdx(IBusModelValueByUNameIdxKey key) {
		return( findByUNameIdx(key.getRequiredScopeId(), key.getRequiredName()));
	}

	/**
	 *	Read zero or more entities into a List using the columns of the BusModelValueByScopeIdxKey as arguments.
	 *
	 *		@param requiredScopeId
	 *
	 *		@return List&lt;BusModelJpaTableCol&gt; of the found entities, typically from the JPA cache, or an empty list if no such entities exist.
	 */
	@Query("select r from BusModelJpaValue r where r.requiredContainerScope.requiredId = :scopeId")
	List<BusModelJpaTableCol> findByScopeIdx(@Param("scopeId") ICFKeyHash256 requiredScopeId);

	/**
	 *	BusModelValueByScopeIdxKey entity list reader convenience method for object-cored access.
	 *
	 *		@param key The BusModelValueByScopeIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty, typically populated from the JPA cache.
	 */
	default List<BusModelJpaTableCol> findByScopeIdx(IBusModelValueByScopeIdxKey key) {
		return( findByScopeIdx(key.getRequiredScopeId()));
	}

	/**
	 *	Read zero or more entities into a List using the columns of the BusModelValueByDefSchemaIdxKey as arguments.
	 *
	 *		@param optionalDefSchemaId
	 *
	 *		@return List&lt;BusModelJpaTableCol&gt; of the found entities, typically from the JPA cache, or an empty list if no such entities exist.
	 */
	@Query("select r from BusModelJpaValue r where r.optionalLookupDefSchema.requiredId = :defSchemaId")
	List<BusModelJpaTableCol> findByDefSchemaIdx(@Param("defSchemaId") ICFKeyHash256 optionalDefSchemaId);

	/**
	 *	BusModelValueByDefSchemaIdxKey entity list reader convenience method for object-cored access.
	 *
	 *		@param key The BusModelValueByDefSchemaIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty, typically populated from the JPA cache.
	 */
	default List<BusModelJpaTableCol> findByDefSchemaIdx(IBusModelValueByDefSchemaIdxKey key) {
		return( findByDefSchemaIdx(key.getOptionalDefSchemaId()));
	}

	/**
	 *	Read zero or more entities into a List using the columns of the BusModelValueByPrevIdxKey as arguments.
	 *
	 *		@param optionalPrevId
	 *
	 *		@return List&lt;BusModelJpaTableCol&gt; of the found entities, typically from the JPA cache, or an empty list if no such entities exist.
	 */
	@Query("select r from BusModelJpaValue r where r.optionalLookupPrev.requiredId = :prevId")
	List<BusModelJpaTableCol> findByPrevIdx(@Param("prevId") ICFKeyHash256 optionalPrevId);

	/**
	 *	BusModelValueByPrevIdxKey entity list reader convenience method for object-cored access.
	 *
	 *		@param key The BusModelValueByPrevIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty, typically populated from the JPA cache.
	 */
	default List<BusModelJpaTableCol> findByPrevIdx(IBusModelValueByPrevIdxKey key) {
		return( findByPrevIdx(key.getOptionalPrevId()));
	}

	/**
	 *	Read zero or more entities into a List using the columns of the BusModelValueByNextIdxKey as arguments.
	 *
	 *		@param optionalNextId
	 *
	 *		@return List&lt;BusModelJpaTableCol&gt; of the found entities, typically from the JPA cache, or an empty list if no such entities exist.
	 */
	@Query("select r from BusModelJpaValue r where r.optionalLookupNext.requiredId = :nextId")
	List<BusModelJpaTableCol> findByNextIdx(@Param("nextId") ICFKeyHash256 optionalNextId);

	/**
	 *	BusModelValueByNextIdxKey entity list reader convenience method for object-cored access.
	 *
	 *		@param key The BusModelValueByNextIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty, typically populated from the JPA cache.
	 */
	default List<BusModelJpaTableCol> findByNextIdx(IBusModelValueByNextIdxKey key) {
		return( findByNextIdx(key.getOptionalNextId()));
	}

	/**
	 *	Read zero or more entities into a List using the columns of the BusModelValueByContPrevIdxKey as arguments.
	 *
	 *		@param requiredScopeId
	 *		@param optionalPrevId
	 *
	 *		@return List&lt;BusModelJpaTableCol&gt; of the found entities, typically from the JPA cache, or an empty list if no such entities exist.
	 */
	@Query("select r from BusModelJpaValue r where r.requiredContainerScope.requiredId = :scopeId and r.optionalLookupPrev.requiredId = :prevId")
	List<BusModelJpaTableCol> findByContPrevIdx(@Param("scopeId") ICFKeyHash256 requiredScopeId,
		@Param("prevId") ICFKeyHash256 optionalPrevId);

	/**
	 *	BusModelValueByContPrevIdxKey entity list reader convenience method for object-cored access.
	 *
	 *		@param key The BusModelValueByContPrevIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty, typically populated from the JPA cache.
	 */
	default List<BusModelJpaTableCol> findByContPrevIdx(IBusModelValueByContPrevIdxKey key) {
		return( findByContPrevIdx(key.getRequiredScopeId(), key.getOptionalPrevId()));
	}

	/**
	 *	Read zero or more entities into a List using the columns of the BusModelValueByContNextIdxKey as arguments.
	 *
	 *		@param requiredScopeId
	 *		@param optionalNextId
	 *
	 *		@return List&lt;BusModelJpaTableCol&gt; of the found entities, typically from the JPA cache, or an empty list if no such entities exist.
	 */
	@Query("select r from BusModelJpaValue r where r.requiredContainerScope.requiredId = :scopeId and r.optionalLookupNext.requiredId = :nextId")
	List<BusModelJpaTableCol> findByContNextIdx(@Param("scopeId") ICFKeyHash256 requiredScopeId,
		@Param("nextId") ICFKeyHash256 optionalNextId);

	/**
	 *	BusModelValueByContNextIdxKey entity list reader convenience method for object-cored access.
	 *
	 *		@param key The BusModelValueByContNextIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty, typically populated from the JPA cache.
	 */
	default List<BusModelJpaTableCol> findByContNextIdx(IBusModelValueByContNextIdxKey key) {
		return( findByContNextIdx(key.getRequiredScopeId(), key.getOptionalNextId()));
	}

	// BusModelJpaTableCol specified index readers

	/**
	 *	Read zero or more entities into a List using the columns of the BusModelTableColByTableIdxKey as arguments.
	 *
	 *		@param requiredTableId
	 *
	 *		@return List&lt;BusModelJpaTableCol&gt; of the found entities, typically from the JPA cache, or an empty list if no such entities exist.
	 */
	@Query("select r from BusModelJpaTableCol r where r.requiredContainerTable.requiredId = :tableId")
	List<BusModelJpaTableCol> findByTableIdx(@Param("tableId") ICFKeyHash256 requiredTableId);

	/**
	 *	BusModelTableColByTableIdxKey entity list reader convenience method for object-cored access.
	 *
	 *		@param key The BusModelTableColByTableIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty, typically populated from the JPA cache.
	 */
	default List<BusModelJpaTableCol> findByTableIdx(IBusModelTableColByTableIdxKey key) {
		return( findByTableIdx(key.getRequiredTableId()));
	}

	/**
	 *	Read zero or more entities into a List using the columns of the BusModelTableColByDataIdxKey as arguments.
	 *
	 *		@param optionalDataId
	 *
	 *		@return List&lt;BusModelJpaTableCol&gt; of the found entities, typically from the JPA cache, or an empty list if no such entities exist.
	 */
	@Query("select r from BusModelJpaTableCol r where r.requiredParentDataType.requiredId = :dataId")
	List<BusModelJpaTableCol> findByDataIdx(@Param("dataId") ICFKeyHash256 optionalDataId);

	/**
	 *	BusModelTableColByDataIdxKey entity list reader convenience method for object-cored access.
	 *
	 *		@param key The BusModelTableColByDataIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty, typically populated from the JPA cache.
	 */
	default List<BusModelJpaTableCol> findByDataIdx(IBusModelTableColByDataIdxKey key) {
		return( findByDataIdx(key.getOptionalDataId()));
	}

	// BusModelJpaValue specified delete-by-index methods

	/**
	 *	Argument-cored lock database entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredId
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	@Transactional
	@Lock(LockModeType.WRITE)
	@Query("select r from BusModelJpaValue r where r.requiredId = :id")
	BusModelJpaTableCol lockByIdIdx(@Param("id") ICFKeyHash256 requiredId);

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
	@Query("select r from BusModelJpaValue r where r.requiredContainerScope.requiredId = :scopeId and r.requiredName = :name")
	BusModelJpaTableCol lockByUNameIdx(@Param("scopeId") ICFKeyHash256 requiredScopeId,
		@Param("name") String requiredName);

	/**
	 *	BusModelValueByUNameIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	default BusModelJpaTableCol lockByUNameIdx(IBusModelValueByUNameIdxKey key) {
		return( lockByUNameIdx(key.getRequiredScopeId(), key.getRequiredName()));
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
	@Query("select r from BusModelJpaValue r where r.requiredContainerScope.requiredId = :scopeId")
	List<BusModelJpaTableCol> lockByScopeIdx(@Param("scopeId") ICFKeyHash256 requiredScopeId);

	/**
	 *	BusModelValueByScopeIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	default List<BusModelJpaTableCol> lockByScopeIdx(IBusModelValueByScopeIdxKey key) {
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
	@Query("select r from BusModelJpaValue r where r.optionalLookupDefSchema.requiredId = :defSchemaId")
	List<BusModelJpaTableCol> lockByDefSchemaIdx(@Param("defSchemaId") ICFKeyHash256 optionalDefSchemaId);

	/**
	 *	BusModelValueByDefSchemaIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	default List<BusModelJpaTableCol> lockByDefSchemaIdx(IBusModelValueByDefSchemaIdxKey key) {
		return( lockByDefSchemaIdx(key.getOptionalDefSchemaId()));
	}

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param optionalPrevId
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional
	@Lock(LockModeType.WRITE)
	@Query("select r from BusModelJpaValue r where r.optionalLookupPrev.requiredId = :prevId")
	List<BusModelJpaTableCol> lockByPrevIdx(@Param("prevId") ICFKeyHash256 optionalPrevId);

	/**
	 *	BusModelValueByPrevIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	default List<BusModelJpaTableCol> lockByPrevIdx(IBusModelValueByPrevIdxKey key) {
		return( lockByPrevIdx(key.getOptionalPrevId()));
	}

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param optionalNextId
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional
	@Lock(LockModeType.WRITE)
	@Query("select r from BusModelJpaValue r where r.optionalLookupNext.requiredId = :nextId")
	List<BusModelJpaTableCol> lockByNextIdx(@Param("nextId") ICFKeyHash256 optionalNextId);

	/**
	 *	BusModelValueByNextIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	default List<BusModelJpaTableCol> lockByNextIdx(IBusModelValueByNextIdxKey key) {
		return( lockByNextIdx(key.getOptionalNextId()));
	}

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredScopeId
	 *		@param optionalPrevId
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional
	@Lock(LockModeType.WRITE)
	@Query("select r from BusModelJpaValue r where r.requiredContainerScope.requiredId = :scopeId and r.optionalLookupPrev.requiredId = :prevId")
	List<BusModelJpaTableCol> lockByContPrevIdx(@Param("scopeId") ICFKeyHash256 requiredScopeId,
		@Param("prevId") ICFKeyHash256 optionalPrevId);

	/**
	 *	BusModelValueByContPrevIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	default List<BusModelJpaTableCol> lockByContPrevIdx(IBusModelValueByContPrevIdxKey key) {
		return( lockByContPrevIdx(key.getRequiredScopeId(), key.getOptionalPrevId()));
	}

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredScopeId
	 *		@param optionalNextId
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional
	@Lock(LockModeType.WRITE)
	@Query("select r from BusModelJpaValue r where r.requiredContainerScope.requiredId = :scopeId and r.optionalLookupNext.requiredId = :nextId")
	List<BusModelJpaTableCol> lockByContNextIdx(@Param("scopeId") ICFKeyHash256 requiredScopeId,
		@Param("nextId") ICFKeyHash256 optionalNextId);

	/**
	 *	BusModelValueByContNextIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	default List<BusModelJpaTableCol> lockByContNextIdx(IBusModelValueByContNextIdxKey key) {
		return( lockByContNextIdx(key.getRequiredScopeId(), key.getOptionalNextId()));
	}

	// BusModelJpaTableCol specified delete-by-index methods

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredTableId
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional
	@Lock(LockModeType.WRITE)
	@Query("select r from BusModelJpaTableCol r where r.requiredContainerTable.requiredId = :tableId")
	List<BusModelJpaTableCol> lockByTableIdx(@Param("tableId") ICFKeyHash256 requiredTableId);

	/**
	 *	BusModelTableColByTableIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	default List<BusModelJpaTableCol> lockByTableIdx(IBusModelTableColByTableIdxKey key) {
		return( lockByTableIdx(key.getRequiredTableId()));
	}

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param optionalDataId
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional
	@Lock(LockModeType.WRITE)
	@Query("select r from BusModelJpaTableCol r where r.requiredParentDataType.requiredId = :dataId")
	List<BusModelJpaTableCol> lockByDataIdx(@Param("dataId") ICFKeyHash256 optionalDataId);

	/**
	 *	BusModelTableColByDataIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	default List<BusModelJpaTableCol> lockByDataIdx(IBusModelTableColByDataIdxKey key) {
		return( lockByDataIdx(key.getOptionalDataId()));
	}

	// BusModelJpaValue specified delete-by-index methods

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredId
	 */
	@Transactional
	@Modifying
	@Query("delete from BusModelJpaValue r where r.requiredId = :id")
	void deleteByIdIdx(@Param("id") ICFKeyHash256 requiredId);

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredScopeId
	 *		@param requiredName
	 */
	@Transactional
	@Modifying
	@Query("delete from BusModelJpaValue r where r.requiredContainerScope.requiredId = :scopeId and r.requiredName = :name")
	void deleteByUNameIdx(@Param("scopeId") ICFKeyHash256 requiredScopeId,
		@Param("name") String requiredName);

	/**
	 *	BusModelValueByUNameIdxKey based lock method for object-cored access.
	 *
	 *		@param key The BusModelValueByUNameIdxKey of the entity to be locked.
	 */
	default void deleteByUNameIdx(IBusModelValueByUNameIdxKey key) {
		deleteByUNameIdx(key.getRequiredScopeId(), key.getRequiredName());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredScopeId
	 */
	@Transactional
	@Modifying
	@Query("delete from BusModelJpaValue r where r.requiredContainerScope.requiredId = :scopeId")
	void deleteByScopeIdx(@Param("scopeId") ICFKeyHash256 requiredScopeId);

	/**
	 *	BusModelValueByScopeIdxKey based lock method for object-cored access.
	 *
	 *		@param key The BusModelValueByScopeIdxKey of the entity to be locked.
	 */
	default void deleteByScopeIdx(IBusModelValueByScopeIdxKey key) {
		deleteByScopeIdx(key.getRequiredScopeId());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param optionalDefSchemaId
	 */
	@Transactional
	@Modifying
	@Query("delete from BusModelJpaValue r where r.optionalLookupDefSchema.requiredId = :defSchemaId")
	void deleteByDefSchemaIdx(@Param("defSchemaId") ICFKeyHash256 optionalDefSchemaId);

	/**
	 *	BusModelValueByDefSchemaIdxKey based lock method for object-cored access.
	 *
	 *		@param key The BusModelValueByDefSchemaIdxKey of the entity to be locked.
	 */
	default void deleteByDefSchemaIdx(IBusModelValueByDefSchemaIdxKey key) {
		deleteByDefSchemaIdx(key.getOptionalDefSchemaId());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param optionalPrevId
	 */
	@Transactional
	@Modifying
	@Query("delete from BusModelJpaValue r where r.optionalLookupPrev.requiredId = :prevId")
	void deleteByPrevIdx(@Param("prevId") ICFKeyHash256 optionalPrevId);

	/**
	 *	BusModelValueByPrevIdxKey based lock method for object-cored access.
	 *
	 *		@param key The BusModelValueByPrevIdxKey of the entity to be locked.
	 */
	default void deleteByPrevIdx(IBusModelValueByPrevIdxKey key) {
		deleteByPrevIdx(key.getOptionalPrevId());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param optionalNextId
	 */
	@Transactional
	@Modifying
	@Query("delete from BusModelJpaValue r where r.optionalLookupNext.requiredId = :nextId")
	void deleteByNextIdx(@Param("nextId") ICFKeyHash256 optionalNextId);

	/**
	 *	BusModelValueByNextIdxKey based lock method for object-cored access.
	 *
	 *		@param key The BusModelValueByNextIdxKey of the entity to be locked.
	 */
	default void deleteByNextIdx(IBusModelValueByNextIdxKey key) {
		deleteByNextIdx(key.getOptionalNextId());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredScopeId
	 *		@param optionalPrevId
	 */
	@Transactional
	@Modifying
	@Query("delete from BusModelJpaValue r where r.requiredContainerScope.requiredId = :scopeId and r.optionalLookupPrev.requiredId = :prevId")
	void deleteByContPrevIdx(@Param("scopeId") ICFKeyHash256 requiredScopeId,
		@Param("prevId") ICFKeyHash256 optionalPrevId);

	/**
	 *	BusModelValueByContPrevIdxKey based lock method for object-cored access.
	 *
	 *		@param key The BusModelValueByContPrevIdxKey of the entity to be locked.
	 */
	default void deleteByContPrevIdx(IBusModelValueByContPrevIdxKey key) {
		deleteByContPrevIdx(key.getRequiredScopeId(), key.getOptionalPrevId());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredScopeId
	 *		@param optionalNextId
	 */
	@Transactional
	@Modifying
	@Query("delete from BusModelJpaValue r where r.requiredContainerScope.requiredId = :scopeId and r.optionalLookupNext.requiredId = :nextId")
	void deleteByContNextIdx(@Param("scopeId") ICFKeyHash256 requiredScopeId,
		@Param("nextId") ICFKeyHash256 optionalNextId);

	/**
	 *	BusModelValueByContNextIdxKey based lock method for object-cored access.
	 *
	 *		@param key The BusModelValueByContNextIdxKey of the entity to be locked.
	 */
	default void deleteByContNextIdx(IBusModelValueByContNextIdxKey key) {
		deleteByContNextIdx(key.getRequiredScopeId(), key.getOptionalNextId());
	}

	// BusModelJpaTableCol specified delete-by-index methods

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredTableId
	 */
	@Transactional
	@Modifying
	@Query("delete from BusModelJpaTableCol r where r.requiredContainerTable.requiredId = :tableId")
	void deleteByTableIdx(@Param("tableId") ICFKeyHash256 requiredTableId);

	/**
	 *	BusModelTableColByTableIdxKey based lock method for object-cored access.
	 *
	 *		@param key The BusModelTableColByTableIdxKey of the entity to be locked.
	 */
	default void deleteByTableIdx(IBusModelTableColByTableIdxKey key) {
		deleteByTableIdx(key.getRequiredTableId());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param optionalDataId
	 */
	@Transactional
	@Modifying
	@Query("delete from BusModelJpaTableCol r where r.requiredParentDataType.requiredId = :dataId")
	void deleteByDataIdx(@Param("dataId") ICFKeyHash256 optionalDataId);

	/**
	 *	BusModelTableColByDataIdxKey based lock method for object-cored access.
	 *
	 *		@param key The BusModelTableColByDataIdxKey of the entity to be locked.
	 */
	default void deleteByDataIdx(IBusModelTableColByDataIdxKey key) {
		deleteByDataIdx(key.getOptionalDataId());
	}

}
