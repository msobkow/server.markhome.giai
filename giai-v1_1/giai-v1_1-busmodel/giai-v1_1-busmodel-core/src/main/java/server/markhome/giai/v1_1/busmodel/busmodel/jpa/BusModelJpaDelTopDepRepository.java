// Description: Java 25 Spring JPA Repository for DelTopDep

/*
 *	server.markhome.giai.BusModel
 *
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow
 *	
 *	server.markhome.giai.busmodel - Guided Intelligence Architecture Implementation v1.1.42 BusModel - Business Model
 *	
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow (mark.sobkow@gmail.com)
 *	
 *	Licensed under the GNU General Public License, Version 3.0 or later with classpath exception, or under a Commercial License
 *	purchased from Mark Stephen Sobkow by contacting him at mark.sobkow@gmail.com and negotiating terms to cover your legal
 *	requirements for your product and tool development plans, arrange payment using Canadian legal currency transfer facilities,
 *	and receive your customized Commercial License granting permission to extend and enhance the GNU GPL 3.0 or later licensed
 *	code base that comprises the Guided Intelligence Business Model definition and implementation.
 *	
 *	In the event that you purchase a Commercial Development License, your License will be terminated if your organization distributes the application source
 *	code externally, allows external users to access the resulting applications, or the organization is rebranded, merged, or restructured, or if you violate
 *	International or Canadian Legal Restrictions on Software Development and Deployment.
 *	
 *	In the event that you purchase a Commercial Distribution License, your License will be terminated if your oganization is rebranded, merged, or restructured.
 *	
 *	In the event that you purchase a Transferrable Commercial License, your License is only terminated if your organization develops or produces illegal software
 *	tools and technologies according to International Treaty Law, or Laws of the Country of Canada, in accordance with the legal restrictions on Canadian Application
 *	Source Code Development, Deployment, and Distribution.
 *	
 *	Any one of these Licenses comprises your organization's "License". You may not use these files nor derive variations of them except in compliance with the
 *	License or Commercial License applicable to the source code files in question.
 *	
 *	Samples of the Commercial License permission grants are available at the following URL.  You should also have received samples of the commercial licenses with
 *	this module of application code or configuration and driver data.
 *	
 *		https://msobkow.github.io/mark-stephen-sobkows-licenses/
 *		file:sample-giai-v1_1-ethical-development-license.txt
 *		file:sample-giai-v1_1-ethical-deployment-license.txt
 *		file:sample-giai-v1_1-ethical-distribution-license.txt
 *		file:sample-giai-v1_1-transferrable-ethical-license.txt
 *	
 *	but do not actually grant any permissions to your organization as they have not yet been negotiated for, paid for, or delivered to your organization; they are
 *	only examples of what permissions the Commercial Licenses grant.
 *	
 *	You may obtain a copy of the General Public License at:
 *	
 *		http://gnu.org/
 *	
 *	Unless required by applicable law or agreed to in writing, software distributed under the Licenses is distributed on an "AS IS" BASIS, WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND,
 *	either express or implied, unless required by International Law and Treaty Agreements with Canada as a Signatory as interpreted by the International Criminal Court, the Canadian
 *	Constition, the Canadian Charter of Rights, or Canadian Federal Law as interpreted by our Supreme Court of Canada.  See the Licenses for the specific language governing permissions
 *	and limitations under the Licenses.
 *	
 *	If you wish to modify and use this code without publishing your changes, or integrate it with proprietary code, please contact Mark Stephen Sobkow
 *	for a commercial license at mark.sobkow@gmail.com.
 *	
 *	SPDX-License-Identifier: GPL-3.0-or-later
 *	SPDX-License-Identifier: LicenseRef-sample-giai-v1_1-ethical-development-license
 *	SPDX-License-Identifier: LicenseRef-sample-giai-v1_1-ethical-deployment-license
 *	SPDX-License-Identifier: LicenseRef-sample-giai-v1_1-ethical-distribution-license
 *	SPDX-License-Identifier: LicenseRef-sample-giai-v1_1-transferrable-ethical-license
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
import server.markhome.giai.v1_1.fractal.gikb.*;
import server.markhome.giai.v1_1.busmodel.busmodel.*;

/**
 *	JpaRepository for the BusModelJpaDelTopDep entities defined in server.markhome.giai.v1_1.busmodel.busmodel.jpa.
 *	The manufactured repositories try to provide a rich, do-it-all interface to the JPA data store, with both object and argument-cored implementations of the interface defined.
 */
@Transactional(readOnly = true)
public interface BusModelJpaDelTopDepRepository extends JpaRepository<BusModelJpaDelTopDep, $implCommaIJavaOptAtomType$> {

	@Transactional
	@Modifying
	BusModelJpaDelTopDep save(BusModelJpaDelTopDep obj);

	/**
	 *	Argument-cored get database instance for compatibility with the current MSS code factory code base.
	 *
	 *		@param requiredId
	 *
	 *		@return The retrieved entity, usually from the JPA cache, or null if no such entity exists.
	 */
	@Query("select r from BusModelJpaScope r where r.requiredId = :id")
	BusModelJpaDelTopDep get(@Param("id") ICFKeyHash384 requiredId);

	// BusModelJpaScope specified index readers

	/**
	 *	Read zero or more entities into a List using the columns of the BusModelScopeByTenantIdxKey as arguments.
	 *
	 *		@param requiredTenantId
	 *
	 *		@return List&lt;BusModelJpaDelTopDep&gt; of the found entities, typically from the JPA cache, or an empty list if no such entities exist.
	 */
	@Query("select r from BusModelJpaScope r where r.requiredTenantId = :tenantId")
	List<BusModelJpaDelTopDep> findByTenantIdx(@Param("tenantId") ICFKeyHash384 requiredTenantId);

	/**
	 *	BusModelScopeByTenantIdxKey entity list reader convenience method for object-cored access.
	 *
	 *		@param key The BusModelScopeByTenantIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty, typically populated from the JPA cache.
	 */
	default List<BusModelJpaDelTopDep> findByTenantIdx(IBusModelScopeByTenantIdxKey key) {
		return( findByTenantIdx(key.getRequiredTenantId()));
	}

	// BusModelJpaDelDep specified index readers

	/**
	 *	Read zero or more entities into a List using the columns of the BusModelDelDepByDefSchemaIdxKey as arguments.
	 *
	 *		@param optionalDefSchemaId
	 *
	 *		@return List&lt;BusModelJpaDelTopDep&gt; of the found entities, typically from the JPA cache, or an empty list if no such entities exist.
	 */
	@Query("select r from BusModelJpaDelDep r where r.optionalLookupDefSchema.requiredId = :defSchemaId")
	List<BusModelJpaDelTopDep> findByDefSchemaIdx(@Param("defSchemaId") ICFKeyHash384 optionalDefSchemaId);

	/**
	 *	BusModelDelDepByDefSchemaIdxKey entity list reader convenience method for object-cored access.
	 *
	 *		@param key The BusModelDelDepByDefSchemaIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty, typically populated from the JPA cache.
	 */
	default List<BusModelJpaDelTopDep> findByDefSchemaIdx(IBusModelDelDepByDefSchemaIdxKey key) {
		return( findByDefSchemaIdx(key.getOptionalDefSchemaId()));
	}

	/**
	 *	Read zero or more entities into a List using the columns of the BusModelDelDepByDelDepIdxKey as arguments.
	 *
	 *		@param requiredRelationId
	 *
	 *		@return List&lt;BusModelJpaDelTopDep&gt; of the found entities, typically from the JPA cache, or an empty list if no such entities exist.
	 */
	@Query("select r from BusModelJpaDelDep r where r.requiredLookupRelation.requiredId = :relationId")
	List<BusModelJpaDelTopDep> findByDelDepIdx(@Param("relationId") ICFKeyHash384 requiredRelationId);

	/**
	 *	BusModelDelDepByDelDepIdxKey entity list reader convenience method for object-cored access.
	 *
	 *		@param key The BusModelDelDepByDelDepIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty, typically populated from the JPA cache.
	 */
	default List<BusModelJpaDelTopDep> findByDelDepIdx(IBusModelDelDepByDelDepIdxKey key) {
		return( findByDelDepIdx(key.getRequiredRelationId()));
	}

	// BusModelJpaDelTopDep specified index readers

	/**
	 *	Read zero or more entities into a List using the columns of the BusModelDelTopDepByDelTopDepTblIdxKey as arguments.
	 *
	 *		@param requiredTableId
	 *
	 *		@return List&lt;BusModelJpaDelTopDep&gt; of the found entities, typically from the JPA cache, or an empty list if no such entities exist.
	 */
	@Query("select r from BusModelJpaDelTopDep r where r.requiredContainerTable.requiredId = :tableId")
	List<BusModelJpaDelTopDep> findByDelTopDepTblIdx(@Param("tableId") ICFKeyHash384 requiredTableId);

	/**
	 *	BusModelDelTopDepByDelTopDepTblIdxKey entity list reader convenience method for object-cored access.
	 *
	 *		@param key The BusModelDelTopDepByDelTopDepTblIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty, typically populated from the JPA cache.
	 */
	default List<BusModelJpaDelTopDep> findByDelTopDepTblIdx(IBusModelDelTopDepByDelTopDepTblIdxKey key) {
		return( findByDelTopDepTblIdx(key.getRequiredTableId()));
	}

	/**
	 *	Read an entity using the columns of the BusModelDelTopDepByUNameIdxKey as arguments.
	 *
	 *		@param requiredTableId
	 *		@param requiredName
	 *
	 *		@return The found entity, typically from the JPA cache, or null if no such entity exists.
	 */
	@Query("select r from BusModelJpaDelTopDep r where r.requiredContainerTable.requiredId = :tableId and r.requiredName = :name")
	BusModelJpaDelTopDep findByUNameIdx(@Param("tableId") ICFKeyHash384 requiredTableId,
		@Param("name") String requiredName);

	/**
	 *	BusModelDelTopDepByUNameIdxKey entity reader convenience method for object-cored access.
	 *
	 *		@param key The BusModelDelTopDepByUNameIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity, typically from the JPA cache, or null if no such entity exists.
	 */
	default BusModelJpaDelTopDep findByUNameIdx(IBusModelDelTopDepByUNameIdxKey key) {
		return( findByUNameIdx(key.getRequiredTableId(), key.getRequiredName()));
	}

	/**
	 *	Read zero or more entities into a List using the columns of the BusModelDelTopDepByPrevIdxKey as arguments.
	 *
	 *		@param optionalPrevId
	 *
	 *		@return List&lt;BusModelJpaDelTopDep&gt; of the found entities, typically from the JPA cache, or an empty list if no such entities exist.
	 */
	@Query("select r from BusModelJpaDelTopDep r where r.optionalLookupPrev.requiredId = :prevId")
	List<BusModelJpaDelTopDep> findByPrevIdx(@Param("prevId") ICFKeyHash384 optionalPrevId);

	/**
	 *	BusModelDelTopDepByPrevIdxKey entity list reader convenience method for object-cored access.
	 *
	 *		@param key The BusModelDelTopDepByPrevIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty, typically populated from the JPA cache.
	 */
	default List<BusModelJpaDelTopDep> findByPrevIdx(IBusModelDelTopDepByPrevIdxKey key) {
		return( findByPrevIdx(key.getOptionalPrevId()));
	}

	/**
	 *	Read zero or more entities into a List using the columns of the BusModelDelTopDepByNextIdxKey as arguments.
	 *
	 *		@param optionalNextId
	 *
	 *		@return List&lt;BusModelJpaDelTopDep&gt; of the found entities, typically from the JPA cache, or an empty list if no such entities exist.
	 */
	@Query("select r from BusModelJpaDelTopDep r where r.optionalLookupNext.requiredId = :nextId")
	List<BusModelJpaDelTopDep> findByNextIdx(@Param("nextId") ICFKeyHash384 optionalNextId);

	/**
	 *	BusModelDelTopDepByNextIdxKey entity list reader convenience method for object-cored access.
	 *
	 *		@param key The BusModelDelTopDepByNextIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty, typically populated from the JPA cache.
	 */
	default List<BusModelJpaDelTopDep> findByNextIdx(IBusModelDelTopDepByNextIdxKey key) {
		return( findByNextIdx(key.getOptionalNextId()));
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
	BusModelJpaDelTopDep lockByIdIdx(@Param("id") ICFKeyHash384 requiredId);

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
	List<BusModelJpaDelTopDep> lockByTenantIdx(@Param("tenantId") ICFKeyHash384 requiredTenantId);

	/**
	 *	BusModelScopeByTenantIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	default List<BusModelJpaDelTopDep> lockByTenantIdx(IBusModelScopeByTenantIdxKey key) {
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
	List<BusModelJpaDelTopDep> lockByDefSchemaIdx(@Param("defSchemaId") ICFKeyHash384 optionalDefSchemaId);

	/**
	 *	BusModelDelDepByDefSchemaIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	default List<BusModelJpaDelTopDep> lockByDefSchemaIdx(IBusModelDelDepByDefSchemaIdxKey key) {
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
	List<BusModelJpaDelTopDep> lockByDelDepIdx(@Param("relationId") ICFKeyHash384 requiredRelationId);

	/**
	 *	BusModelDelDepByDelDepIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	default List<BusModelJpaDelTopDep> lockByDelDepIdx(IBusModelDelDepByDelDepIdxKey key) {
		return( lockByDelDepIdx(key.getRequiredRelationId()));
	}

	// BusModelJpaDelTopDep specified delete-by-index methods

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredTableId
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional
	@Lock(LockModeType.WRITE)
	@Query("select r from BusModelJpaDelTopDep r where r.requiredContainerTable.requiredId = :tableId")
	List<BusModelJpaDelTopDep> lockByDelTopDepTblIdx(@Param("tableId") ICFKeyHash384 requiredTableId);

	/**
	 *	BusModelDelTopDepByDelTopDepTblIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	default List<BusModelJpaDelTopDep> lockByDelTopDepTblIdx(IBusModelDelTopDepByDelTopDepTblIdxKey key) {
		return( lockByDelTopDepTblIdx(key.getRequiredTableId()));
	}

	/**
	 *	Argument-cored lock database entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredTableId
	 *		@param requiredName
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	@Transactional
	@Lock(LockModeType.WRITE)
	@Query("select r from BusModelJpaDelTopDep r where r.requiredContainerTable.requiredId = :tableId and r.requiredName = :name")
	BusModelJpaDelTopDep lockByUNameIdx(@Param("tableId") ICFKeyHash384 requiredTableId,
		@Param("name") String requiredName);

	/**
	 *	BusModelDelTopDepByUNameIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	default BusModelJpaDelTopDep lockByUNameIdx(IBusModelDelTopDepByUNameIdxKey key) {
		return( lockByUNameIdx(key.getRequiredTableId(), key.getRequiredName()));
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
	@Query("select r from BusModelJpaDelTopDep r where r.optionalLookupPrev.requiredId = :prevId")
	List<BusModelJpaDelTopDep> lockByPrevIdx(@Param("prevId") ICFKeyHash384 optionalPrevId);

	/**
	 *	BusModelDelTopDepByPrevIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	default List<BusModelJpaDelTopDep> lockByPrevIdx(IBusModelDelTopDepByPrevIdxKey key) {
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
	@Query("select r from BusModelJpaDelTopDep r where r.optionalLookupNext.requiredId = :nextId")
	List<BusModelJpaDelTopDep> lockByNextIdx(@Param("nextId") ICFKeyHash384 optionalNextId);

	/**
	 *	BusModelDelTopDepByNextIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	default List<BusModelJpaDelTopDep> lockByNextIdx(IBusModelDelTopDepByNextIdxKey key) {
		return( lockByNextIdx(key.getOptionalNextId()));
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
	void deleteByIdIdx(@Param("id") ICFKeyHash384 requiredId);

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredTenantId
	 */
	@Transactional
	@Modifying
	@Query("delete from BusModelJpaScope r where r.requiredTenantId = :tenantId")
	void deleteByTenantIdx(@Param("tenantId") ICFKeyHash384 requiredTenantId);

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
	void deleteByDefSchemaIdx(@Param("defSchemaId") ICFKeyHash384 optionalDefSchemaId);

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
	void deleteByDelDepIdx(@Param("relationId") ICFKeyHash384 requiredRelationId);

	/**
	 *	BusModelDelDepByDelDepIdxKey based lock method for object-cored access.
	 *
	 *		@param key The BusModelDelDepByDelDepIdxKey of the entity to be locked.
	 */
	default void deleteByDelDepIdx(IBusModelDelDepByDelDepIdxKey key) {
		deleteByDelDepIdx(key.getRequiredRelationId());
	}

	// BusModelJpaDelTopDep specified delete-by-index methods

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredTableId
	 */
	@Transactional
	@Modifying
	@Query("delete from BusModelJpaDelTopDep r where r.requiredContainerTable.requiredId = :tableId")
	void deleteByDelTopDepTblIdx(@Param("tableId") ICFKeyHash384 requiredTableId);

	/**
	 *	BusModelDelTopDepByDelTopDepTblIdxKey based lock method for object-cored access.
	 *
	 *		@param key The BusModelDelTopDepByDelTopDepTblIdxKey of the entity to be locked.
	 */
	default void deleteByDelTopDepTblIdx(IBusModelDelTopDepByDelTopDepTblIdxKey key) {
		deleteByDelTopDepTblIdx(key.getRequiredTableId());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredTableId
	 *		@param requiredName
	 */
	@Transactional
	@Modifying
	@Query("delete from BusModelJpaDelTopDep r where r.requiredContainerTable.requiredId = :tableId and r.requiredName = :name")
	void deleteByUNameIdx(@Param("tableId") ICFKeyHash384 requiredTableId,
		@Param("name") String requiredName);

	/**
	 *	BusModelDelTopDepByUNameIdxKey based lock method for object-cored access.
	 *
	 *		@param key The BusModelDelTopDepByUNameIdxKey of the entity to be locked.
	 */
	default void deleteByUNameIdx(IBusModelDelTopDepByUNameIdxKey key) {
		deleteByUNameIdx(key.getRequiredTableId(), key.getRequiredName());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param optionalPrevId
	 */
	@Transactional
	@Modifying
	@Query("delete from BusModelJpaDelTopDep r where r.optionalLookupPrev.requiredId = :prevId")
	void deleteByPrevIdx(@Param("prevId") ICFKeyHash384 optionalPrevId);

	/**
	 *	BusModelDelTopDepByPrevIdxKey based lock method for object-cored access.
	 *
	 *		@param key The BusModelDelTopDepByPrevIdxKey of the entity to be locked.
	 */
	default void deleteByPrevIdx(IBusModelDelTopDepByPrevIdxKey key) {
		deleteByPrevIdx(key.getOptionalPrevId());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param optionalNextId
	 */
	@Transactional
	@Modifying
	@Query("delete from BusModelJpaDelTopDep r where r.optionalLookupNext.requiredId = :nextId")
	void deleteByNextIdx(@Param("nextId") ICFKeyHash384 optionalNextId);

	/**
	 *	BusModelDelTopDepByNextIdxKey based lock method for object-cored access.
	 *
	 *		@param key The BusModelDelTopDepByNextIdxKey of the entity to be locked.
	 */
	default void deleteByNextIdx(IBusModelDelTopDepByNextIdxKey key) {
		deleteByNextIdx(key.getOptionalNextId());
	}

}
