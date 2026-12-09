// Description: Java 25 Spring JPA Repository for IndexCol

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
 *	JpaRepository for the BusModelJpaIndexCol entities defined in server.markhome.giai.v1_1.busmodel.busmodel.jpa.
 *	The manufactured repositories try to provide a rich, do-it-all interface to the JPA data store, with both object and argument-cored implementations of the interface defined.
 */
@Transactional(readOnly = true)
public interface BusModelJpaIndexColRepository extends JpaRepository<BusModelJpaIndexCol, $implCommaIJavaOptAtomType$> {

	@Transactional
	@Modifying
	BusModelJpaIndexCol save(BusModelJpaIndexCol obj);

	/**
	 *	Argument-cored get database instance for compatibility with the current MSS code factory code base.
	 *
	 *		@param requiredId
	 *
	 *		@return The retrieved entity, usually from the JPA cache, or null if no such entity exists.
	 */
	@Query("select r from BusModelJpaIndexCol r where r.requiredId = :id")
	BusModelJpaIndexCol get(@Param("id") ICFKeyHash384 requiredId);

	// BusModelJpaIndexCol specified index readers

	/**
	 *	Read an entity using the columns of the BusModelIndexColByUNameIdxKey as arguments.
	 *
	 *		@param requiredIndexId
	 *		@param requiredName
	 *
	 *		@return The found entity, typically from the JPA cache, or null if no such entity exists.
	 */
	@Query("select r from BusModelJpaIndexCol r where r.requiredContainerIndex.requiredId = :indexId and r.requiredName = :name")
	BusModelJpaIndexCol findByUNameIdx(@Param("indexId") ICFKeyHash384 requiredIndexId,
		@Param("name") String requiredName);

	/**
	 *	BusModelIndexColByUNameIdxKey entity reader convenience method for object-cored access.
	 *
	 *		@param key The BusModelIndexColByUNameIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity, typically from the JPA cache, or null if no such entity exists.
	 */
	default BusModelJpaIndexCol findByUNameIdx(IBusModelIndexColByUNameIdxKey key) {
		return( findByUNameIdx(key.getRequiredIndexId(), key.getRequiredName()));
	}

	/**
	 *	Read zero or more entities into a List using the columns of the BusModelIndexColByIndexIdxKey as arguments.
	 *
	 *		@param requiredIndexId
	 *
	 *		@return List&lt;BusModelJpaIndexCol&gt; of the found entities, typically from the JPA cache, or an empty list if no such entities exist.
	 */
	@Query("select r from BusModelJpaIndexCol r where r.requiredContainerIndex.requiredId = :indexId")
	List<BusModelJpaIndexCol> findByIndexIdx(@Param("indexId") ICFKeyHash384 requiredIndexId);

	/**
	 *	BusModelIndexColByIndexIdxKey entity list reader convenience method for object-cored access.
	 *
	 *		@param key The BusModelIndexColByIndexIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty, typically populated from the JPA cache.
	 */
	default List<BusModelJpaIndexCol> findByIndexIdx(IBusModelIndexColByIndexIdxKey key) {
		return( findByIndexIdx(key.getRequiredIndexId()));
	}

	/**
	 *	Read zero or more entities into a List using the columns of the BusModelIndexColByDefSchemaIdxKey as arguments.
	 *
	 *		@param optionalDefSchemaId
	 *
	 *		@return List&lt;BusModelJpaIndexCol&gt; of the found entities, typically from the JPA cache, or an empty list if no such entities exist.
	 */
	@Query("select r from BusModelJpaIndexCol r where r.optionalLookupDefSchema.requiredId = :defSchemaId")
	List<BusModelJpaIndexCol> findByDefSchemaIdx(@Param("defSchemaId") ICFKeyHash384 optionalDefSchemaId);

	/**
	 *	BusModelIndexColByDefSchemaIdxKey entity list reader convenience method for object-cored access.
	 *
	 *		@param key The BusModelIndexColByDefSchemaIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty, typically populated from the JPA cache.
	 */
	default List<BusModelJpaIndexCol> findByDefSchemaIdx(IBusModelIndexColByDefSchemaIdxKey key) {
		return( findByDefSchemaIdx(key.getOptionalDefSchemaId()));
	}

	/**
	 *	Read zero or more entities into a List using the columns of the BusModelIndexColByColIdxKey as arguments.
	 *
	 *		@param requiredColumnId
	 *
	 *		@return List&lt;BusModelJpaIndexCol&gt; of the found entities, typically from the JPA cache, or an empty list if no such entities exist.
	 */
	@Query("select r from BusModelJpaIndexCol r where r.requiredLookupColumn.requiredId = :columnId")
	List<BusModelJpaIndexCol> findByColIdx(@Param("columnId") ICFKeyHash384 requiredColumnId);

	/**
	 *	BusModelIndexColByColIdxKey entity list reader convenience method for object-cored access.
	 *
	 *		@param key The BusModelIndexColByColIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty, typically populated from the JPA cache.
	 */
	default List<BusModelJpaIndexCol> findByColIdx(IBusModelIndexColByColIdxKey key) {
		return( findByColIdx(key.getRequiredColumnId()));
	}

	/**
	 *	Read zero or more entities into a List using the columns of the BusModelIndexColByPrevIdxKey as arguments.
	 *
	 *		@param optionalPrevId
	 *
	 *		@return List&lt;BusModelJpaIndexCol&gt; of the found entities, typically from the JPA cache, or an empty list if no such entities exist.
	 */
	@Query("select r from BusModelJpaIndexCol r where r.optionalLookupPrev.requiredId = :prevId")
	List<BusModelJpaIndexCol> findByPrevIdx(@Param("prevId") ICFKeyHash384 optionalPrevId);

	/**
	 *	BusModelIndexColByPrevIdxKey entity list reader convenience method for object-cored access.
	 *
	 *		@param key The BusModelIndexColByPrevIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty, typically populated from the JPA cache.
	 */
	default List<BusModelJpaIndexCol> findByPrevIdx(IBusModelIndexColByPrevIdxKey key) {
		return( findByPrevIdx(key.getOptionalPrevId()));
	}

	/**
	 *	Read zero or more entities into a List using the columns of the BusModelIndexColByNextIdxKey as arguments.
	 *
	 *		@param optionalNextId
	 *
	 *		@return List&lt;BusModelJpaIndexCol&gt; of the found entities, typically from the JPA cache, or an empty list if no such entities exist.
	 */
	@Query("select r from BusModelJpaIndexCol r where r.optionalLookupNext.requiredId = :nextId")
	List<BusModelJpaIndexCol> findByNextIdx(@Param("nextId") ICFKeyHash384 optionalNextId);

	/**
	 *	BusModelIndexColByNextIdxKey entity list reader convenience method for object-cored access.
	 *
	 *		@param key The BusModelIndexColByNextIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty, typically populated from the JPA cache.
	 */
	default List<BusModelJpaIndexCol> findByNextIdx(IBusModelIndexColByNextIdxKey key) {
		return( findByNextIdx(key.getOptionalNextId()));
	}

	/**
	 *	Read zero or more entities into a List using the columns of the BusModelIndexColByIdxPrevIdxKey as arguments.
	 *
	 *		@param requiredIndexId
	 *		@param optionalPrevId
	 *
	 *		@return List&lt;BusModelJpaIndexCol&gt; of the found entities, typically from the JPA cache, or an empty list if no such entities exist.
	 */
	@Query("select r from BusModelJpaIndexCol r where r.requiredContainerIndex.requiredId = :indexId and r.optionalLookupPrev.requiredId = :prevId")
	List<BusModelJpaIndexCol> findByIdxPrevIdx(@Param("indexId") ICFKeyHash384 requiredIndexId,
		@Param("prevId") ICFKeyHash384 optionalPrevId);

	/**
	 *	BusModelIndexColByIdxPrevIdxKey entity list reader convenience method for object-cored access.
	 *
	 *		@param key The BusModelIndexColByIdxPrevIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty, typically populated from the JPA cache.
	 */
	default List<BusModelJpaIndexCol> findByIdxPrevIdx(IBusModelIndexColByIdxPrevIdxKey key) {
		return( findByIdxPrevIdx(key.getRequiredIndexId(), key.getOptionalPrevId()));
	}

	/**
	 *	Read zero or more entities into a List using the columns of the BusModelIndexColByIdxNextIdxKey as arguments.
	 *
	 *		@param requiredIndexId
	 *		@param optionalNextId
	 *
	 *		@return List&lt;BusModelJpaIndexCol&gt; of the found entities, typically from the JPA cache, or an empty list if no such entities exist.
	 */
	@Query("select r from BusModelJpaIndexCol r where r.requiredContainerIndex.requiredId = :indexId and r.optionalLookupNext.requiredId = :nextId")
	List<BusModelJpaIndexCol> findByIdxNextIdx(@Param("indexId") ICFKeyHash384 requiredIndexId,
		@Param("nextId") ICFKeyHash384 optionalNextId);

	/**
	 *	BusModelIndexColByIdxNextIdxKey entity list reader convenience method for object-cored access.
	 *
	 *		@param key The BusModelIndexColByIdxNextIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty, typically populated from the JPA cache.
	 */
	default List<BusModelJpaIndexCol> findByIdxNextIdx(IBusModelIndexColByIdxNextIdxKey key) {
		return( findByIdxNextIdx(key.getRequiredIndexId(), key.getOptionalNextId()));
	}

	// BusModelJpaIndexCol specified delete-by-index methods

	/**
	 *	Argument-cored lock database entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredId
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	@Transactional
	@Lock(LockModeType.WRITE)
	@Query("select r from BusModelJpaIndexCol r where r.requiredId = :id")
	BusModelJpaIndexCol lockByIdIdx(@Param("id") ICFKeyHash384 requiredId);

	/**
	 *	Argument-cored lock database entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredIndexId
	 *		@param requiredName
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	@Transactional
	@Lock(LockModeType.WRITE)
	@Query("select r from BusModelJpaIndexCol r where r.requiredContainerIndex.requiredId = :indexId and r.requiredName = :name")
	BusModelJpaIndexCol lockByUNameIdx(@Param("indexId") ICFKeyHash384 requiredIndexId,
		@Param("name") String requiredName);

	/**
	 *	BusModelIndexColByUNameIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	default BusModelJpaIndexCol lockByUNameIdx(IBusModelIndexColByUNameIdxKey key) {
		return( lockByUNameIdx(key.getRequiredIndexId(), key.getRequiredName()));
	}

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredIndexId
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional
	@Lock(LockModeType.WRITE)
	@Query("select r from BusModelJpaIndexCol r where r.requiredContainerIndex.requiredId = :indexId")
	List<BusModelJpaIndexCol> lockByIndexIdx(@Param("indexId") ICFKeyHash384 requiredIndexId);

	/**
	 *	BusModelIndexColByIndexIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	default List<BusModelJpaIndexCol> lockByIndexIdx(IBusModelIndexColByIndexIdxKey key) {
		return( lockByIndexIdx(key.getRequiredIndexId()));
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
	@Query("select r from BusModelJpaIndexCol r where r.optionalLookupDefSchema.requiredId = :defSchemaId")
	List<BusModelJpaIndexCol> lockByDefSchemaIdx(@Param("defSchemaId") ICFKeyHash384 optionalDefSchemaId);

	/**
	 *	BusModelIndexColByDefSchemaIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	default List<BusModelJpaIndexCol> lockByDefSchemaIdx(IBusModelIndexColByDefSchemaIdxKey key) {
		return( lockByDefSchemaIdx(key.getOptionalDefSchemaId()));
	}

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredColumnId
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional
	@Lock(LockModeType.WRITE)
	@Query("select r from BusModelJpaIndexCol r where r.requiredLookupColumn.requiredId = :columnId")
	List<BusModelJpaIndexCol> lockByColIdx(@Param("columnId") ICFKeyHash384 requiredColumnId);

	/**
	 *	BusModelIndexColByColIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	default List<BusModelJpaIndexCol> lockByColIdx(IBusModelIndexColByColIdxKey key) {
		return( lockByColIdx(key.getRequiredColumnId()));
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
	@Query("select r from BusModelJpaIndexCol r where r.optionalLookupPrev.requiredId = :prevId")
	List<BusModelJpaIndexCol> lockByPrevIdx(@Param("prevId") ICFKeyHash384 optionalPrevId);

	/**
	 *	BusModelIndexColByPrevIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	default List<BusModelJpaIndexCol> lockByPrevIdx(IBusModelIndexColByPrevIdxKey key) {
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
	@Query("select r from BusModelJpaIndexCol r where r.optionalLookupNext.requiredId = :nextId")
	List<BusModelJpaIndexCol> lockByNextIdx(@Param("nextId") ICFKeyHash384 optionalNextId);

	/**
	 *	BusModelIndexColByNextIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	default List<BusModelJpaIndexCol> lockByNextIdx(IBusModelIndexColByNextIdxKey key) {
		return( lockByNextIdx(key.getOptionalNextId()));
	}

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredIndexId
	 *		@param optionalPrevId
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional
	@Lock(LockModeType.WRITE)
	@Query("select r from BusModelJpaIndexCol r where r.requiredContainerIndex.requiredId = :indexId and r.optionalLookupPrev.requiredId = :prevId")
	List<BusModelJpaIndexCol> lockByIdxPrevIdx(@Param("indexId") ICFKeyHash384 requiredIndexId,
		@Param("prevId") ICFKeyHash384 optionalPrevId);

	/**
	 *	BusModelIndexColByIdxPrevIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	default List<BusModelJpaIndexCol> lockByIdxPrevIdx(IBusModelIndexColByIdxPrevIdxKey key) {
		return( lockByIdxPrevIdx(key.getRequiredIndexId(), key.getOptionalPrevId()));
	}

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredIndexId
	 *		@param optionalNextId
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional
	@Lock(LockModeType.WRITE)
	@Query("select r from BusModelJpaIndexCol r where r.requiredContainerIndex.requiredId = :indexId and r.optionalLookupNext.requiredId = :nextId")
	List<BusModelJpaIndexCol> lockByIdxNextIdx(@Param("indexId") ICFKeyHash384 requiredIndexId,
		@Param("nextId") ICFKeyHash384 optionalNextId);

	/**
	 *	BusModelIndexColByIdxNextIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	default List<BusModelJpaIndexCol> lockByIdxNextIdx(IBusModelIndexColByIdxNextIdxKey key) {
		return( lockByIdxNextIdx(key.getRequiredIndexId(), key.getOptionalNextId()));
	}

	// BusModelJpaIndexCol specified delete-by-index methods

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredId
	 */
	@Transactional
	@Modifying
	@Query("delete from BusModelJpaIndexCol r where r.requiredId = :id")
	void deleteByIdIdx(@Param("id") ICFKeyHash384 requiredId);

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredIndexId
	 *		@param requiredName
	 */
	@Transactional
	@Modifying
	@Query("delete from BusModelJpaIndexCol r where r.requiredContainerIndex.requiredId = :indexId and r.requiredName = :name")
	void deleteByUNameIdx(@Param("indexId") ICFKeyHash384 requiredIndexId,
		@Param("name") String requiredName);

	/**
	 *	BusModelIndexColByUNameIdxKey based lock method for object-cored access.
	 *
	 *		@param key The BusModelIndexColByUNameIdxKey of the entity to be locked.
	 */
	default void deleteByUNameIdx(IBusModelIndexColByUNameIdxKey key) {
		deleteByUNameIdx(key.getRequiredIndexId(), key.getRequiredName());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredIndexId
	 */
	@Transactional
	@Modifying
	@Query("delete from BusModelJpaIndexCol r where r.requiredContainerIndex.requiredId = :indexId")
	void deleteByIndexIdx(@Param("indexId") ICFKeyHash384 requiredIndexId);

	/**
	 *	BusModelIndexColByIndexIdxKey based lock method for object-cored access.
	 *
	 *		@param key The BusModelIndexColByIndexIdxKey of the entity to be locked.
	 */
	default void deleteByIndexIdx(IBusModelIndexColByIndexIdxKey key) {
		deleteByIndexIdx(key.getRequiredIndexId());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param optionalDefSchemaId
	 */
	@Transactional
	@Modifying
	@Query("delete from BusModelJpaIndexCol r where r.optionalLookupDefSchema.requiredId = :defSchemaId")
	void deleteByDefSchemaIdx(@Param("defSchemaId") ICFKeyHash384 optionalDefSchemaId);

	/**
	 *	BusModelIndexColByDefSchemaIdxKey based lock method for object-cored access.
	 *
	 *		@param key The BusModelIndexColByDefSchemaIdxKey of the entity to be locked.
	 */
	default void deleteByDefSchemaIdx(IBusModelIndexColByDefSchemaIdxKey key) {
		deleteByDefSchemaIdx(key.getOptionalDefSchemaId());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredColumnId
	 */
	@Transactional
	@Modifying
	@Query("delete from BusModelJpaIndexCol r where r.requiredLookupColumn.requiredId = :columnId")
	void deleteByColIdx(@Param("columnId") ICFKeyHash384 requiredColumnId);

	/**
	 *	BusModelIndexColByColIdxKey based lock method for object-cored access.
	 *
	 *		@param key The BusModelIndexColByColIdxKey of the entity to be locked.
	 */
	default void deleteByColIdx(IBusModelIndexColByColIdxKey key) {
		deleteByColIdx(key.getRequiredColumnId());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param optionalPrevId
	 */
	@Transactional
	@Modifying
	@Query("delete from BusModelJpaIndexCol r where r.optionalLookupPrev.requiredId = :prevId")
	void deleteByPrevIdx(@Param("prevId") ICFKeyHash384 optionalPrevId);

	/**
	 *	BusModelIndexColByPrevIdxKey based lock method for object-cored access.
	 *
	 *		@param key The BusModelIndexColByPrevIdxKey of the entity to be locked.
	 */
	default void deleteByPrevIdx(IBusModelIndexColByPrevIdxKey key) {
		deleteByPrevIdx(key.getOptionalPrevId());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param optionalNextId
	 */
	@Transactional
	@Modifying
	@Query("delete from BusModelJpaIndexCol r where r.optionalLookupNext.requiredId = :nextId")
	void deleteByNextIdx(@Param("nextId") ICFKeyHash384 optionalNextId);

	/**
	 *	BusModelIndexColByNextIdxKey based lock method for object-cored access.
	 *
	 *		@param key The BusModelIndexColByNextIdxKey of the entity to be locked.
	 */
	default void deleteByNextIdx(IBusModelIndexColByNextIdxKey key) {
		deleteByNextIdx(key.getOptionalNextId());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredIndexId
	 *		@param optionalPrevId
	 */
	@Transactional
	@Modifying
	@Query("delete from BusModelJpaIndexCol r where r.requiredContainerIndex.requiredId = :indexId and r.optionalLookupPrev.requiredId = :prevId")
	void deleteByIdxPrevIdx(@Param("indexId") ICFKeyHash384 requiredIndexId,
		@Param("prevId") ICFKeyHash384 optionalPrevId);

	/**
	 *	BusModelIndexColByIdxPrevIdxKey based lock method for object-cored access.
	 *
	 *		@param key The BusModelIndexColByIdxPrevIdxKey of the entity to be locked.
	 */
	default void deleteByIdxPrevIdx(IBusModelIndexColByIdxPrevIdxKey key) {
		deleteByIdxPrevIdx(key.getRequiredIndexId(), key.getOptionalPrevId());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredIndexId
	 *		@param optionalNextId
	 */
	@Transactional
	@Modifying
	@Query("delete from BusModelJpaIndexCol r where r.requiredContainerIndex.requiredId = :indexId and r.optionalLookupNext.requiredId = :nextId")
	void deleteByIdxNextIdx(@Param("indexId") ICFKeyHash384 requiredIndexId,
		@Param("nextId") ICFKeyHash384 optionalNextId);

	/**
	 *	BusModelIndexColByIdxNextIdxKey based lock method for object-cored access.
	 *
	 *		@param key The BusModelIndexColByIdxNextIdxKey of the entity to be locked.
	 */
	default void deleteByIdxNextIdx(IBusModelIndexColByIdxNextIdxKey key) {
		deleteByIdxNextIdx(key.getRequiredIndexId(), key.getOptionalNextId());
	}

}
