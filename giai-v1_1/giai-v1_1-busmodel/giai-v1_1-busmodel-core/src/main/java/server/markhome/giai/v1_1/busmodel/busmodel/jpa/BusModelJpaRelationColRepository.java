// Description: Java 25 Spring JPA Repository for RelationCol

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
 *	JpaRepository for the BusModelJpaRelationCol entities defined in server.markhome.giai.v1_1.busmodel.busmodel.jpa.
 *	The manufactured repositories try to provide a rich, do-it-all interface to the JPA data store, with both object and argument-cored implementations of the interface defined.
 */
@Transactional(readOnly = true)
public interface BusModelJpaRelationColRepository extends JpaRepository<BusModelJpaRelationCol, $implCommaIJavaOptAtomType$> {

	@Transactional
	@Modifying
	BusModelJpaRelationCol save(BusModelJpaRelationCol obj);

	/**
	 *	Argument-cored get database instance for compatibility with the current MSS code factory code base.
	 *
	 *		@param requiredId
	 *
	 *		@return The retrieved entity, usually from the JPA cache, or null if no such entity exists.
	 */
	@Query("select r from BusModelJpaRelationCol r where r.requiredId = :id")
	BusModelJpaRelationCol get(@Param("id") ICFKeyHash384 requiredId);

	// BusModelJpaRelationCol specified index readers

	/**
	 *	Read an entity using the columns of the BusModelRelationColByUNameIdxKey as arguments.
	 *
	 *		@param requiredRelationId
	 *		@param requiredName
	 *
	 *		@return The found entity, typically from the JPA cache, or null if no such entity exists.
	 */
	@Query("select r from BusModelJpaRelationCol r where r.requiredContainerRelation.requiredId = :relationId and r.requiredName = :name")
	BusModelJpaRelationCol findByUNameIdx(@Param("relationId") ICFKeyHash384 requiredRelationId,
		@Param("name") String requiredName);

	/**
	 *	BusModelRelationColByUNameIdxKey entity reader convenience method for object-cored access.
	 *
	 *		@param key The BusModelRelationColByUNameIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity, typically from the JPA cache, or null if no such entity exists.
	 */
	default BusModelJpaRelationCol findByUNameIdx(IBusModelRelationColByUNameIdxKey key) {
		return( findByUNameIdx(key.getRequiredRelationId(), key.getRequiredName()));
	}

	/**
	 *	Read zero or more entities into a List using the columns of the BusModelRelationColByRelationIdxKey as arguments.
	 *
	 *		@param requiredRelationId
	 *
	 *		@return List&lt;BusModelJpaRelationCol&gt; of the found entities, typically from the JPA cache, or an empty list if no such entities exist.
	 */
	@Query("select r from BusModelJpaRelationCol r where r.requiredContainerRelation.requiredId = :relationId")
	List<BusModelJpaRelationCol> findByRelationIdx(@Param("relationId") ICFKeyHash384 requiredRelationId);

	/**
	 *	BusModelRelationColByRelationIdxKey entity list reader convenience method for object-cored access.
	 *
	 *		@param key The BusModelRelationColByRelationIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty, typically populated from the JPA cache.
	 */
	default List<BusModelJpaRelationCol> findByRelationIdx(IBusModelRelationColByRelationIdxKey key) {
		return( findByRelationIdx(key.getRequiredRelationId()));
	}

	/**
	 *	Read zero or more entities into a List using the columns of the BusModelRelationColByDefSchemaIdxKey as arguments.
	 *
	 *		@param optionalDefSchemaId
	 *
	 *		@return List&lt;BusModelJpaRelationCol&gt; of the found entities, typically from the JPA cache, or an empty list if no such entities exist.
	 */
	@Query("select r from BusModelJpaRelationCol r where r.optionalLookupDefSchema.requiredId = :defSchemaId")
	List<BusModelJpaRelationCol> findByDefSchemaIdx(@Param("defSchemaId") ICFKeyHash384 optionalDefSchemaId);

	/**
	 *	BusModelRelationColByDefSchemaIdxKey entity list reader convenience method for object-cored access.
	 *
	 *		@param key The BusModelRelationColByDefSchemaIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty, typically populated from the JPA cache.
	 */
	default List<BusModelJpaRelationCol> findByDefSchemaIdx(IBusModelRelationColByDefSchemaIdxKey key) {
		return( findByDefSchemaIdx(key.getOptionalDefSchemaId()));
	}

	/**
	 *	Read zero or more entities into a List using the columns of the BusModelRelationColByFromColIdxKey as arguments.
	 *
	 *		@param requiredFromColId
	 *
	 *		@return List&lt;BusModelJpaRelationCol&gt; of the found entities, typically from the JPA cache, or an empty list if no such entities exist.
	 */
	@Query("select r from BusModelJpaRelationCol r where r.requiredLookupFromCol.requiredId = :fromColId")
	List<BusModelJpaRelationCol> findByFromColIdx(@Param("fromColId") ICFKeyHash384 requiredFromColId);

	/**
	 *	BusModelRelationColByFromColIdxKey entity list reader convenience method for object-cored access.
	 *
	 *		@param key The BusModelRelationColByFromColIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty, typically populated from the JPA cache.
	 */
	default List<BusModelJpaRelationCol> findByFromColIdx(IBusModelRelationColByFromColIdxKey key) {
		return( findByFromColIdx(key.getRequiredFromColId()));
	}

	/**
	 *	Read zero or more entities into a List using the columns of the BusModelRelationColByToColIdxKey as arguments.
	 *
	 *		@param requiredToColId
	 *
	 *		@return List&lt;BusModelJpaRelationCol&gt; of the found entities, typically from the JPA cache, or an empty list if no such entities exist.
	 */
	@Query("select r from BusModelJpaRelationCol r where r.requiredLookupToCol.requiredId = :toColId")
	List<BusModelJpaRelationCol> findByToColIdx(@Param("toColId") ICFKeyHash384 requiredToColId);

	/**
	 *	BusModelRelationColByToColIdxKey entity list reader convenience method for object-cored access.
	 *
	 *		@param key The BusModelRelationColByToColIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty, typically populated from the JPA cache.
	 */
	default List<BusModelJpaRelationCol> findByToColIdx(IBusModelRelationColByToColIdxKey key) {
		return( findByToColIdx(key.getRequiredToColId()));
	}

	/**
	 *	Read zero or more entities into a List using the columns of the BusModelRelationColByPrevIdxKey as arguments.
	 *
	 *		@param optionalPrevId
	 *
	 *		@return List&lt;BusModelJpaRelationCol&gt; of the found entities, typically from the JPA cache, or an empty list if no such entities exist.
	 */
	@Query("select r from BusModelJpaRelationCol r where r.optionalLookupPrev.requiredId = :prevId")
	List<BusModelJpaRelationCol> findByPrevIdx(@Param("prevId") ICFKeyHash384 optionalPrevId);

	/**
	 *	BusModelRelationColByPrevIdxKey entity list reader convenience method for object-cored access.
	 *
	 *		@param key The BusModelRelationColByPrevIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty, typically populated from the JPA cache.
	 */
	default List<BusModelJpaRelationCol> findByPrevIdx(IBusModelRelationColByPrevIdxKey key) {
		return( findByPrevIdx(key.getOptionalPrevId()));
	}

	/**
	 *	Read zero or more entities into a List using the columns of the BusModelRelationColByNextIdxKey as arguments.
	 *
	 *		@param optionalNextId
	 *
	 *		@return List&lt;BusModelJpaRelationCol&gt; of the found entities, typically from the JPA cache, or an empty list if no such entities exist.
	 */
	@Query("select r from BusModelJpaRelationCol r where r.optionalLookupNext.requiredId = :nextId")
	List<BusModelJpaRelationCol> findByNextIdx(@Param("nextId") ICFKeyHash384 optionalNextId);

	/**
	 *	BusModelRelationColByNextIdxKey entity list reader convenience method for object-cored access.
	 *
	 *		@param key The BusModelRelationColByNextIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty, typically populated from the JPA cache.
	 */
	default List<BusModelJpaRelationCol> findByNextIdx(IBusModelRelationColByNextIdxKey key) {
		return( findByNextIdx(key.getOptionalNextId()));
	}

	/**
	 *	Read zero or more entities into a List using the columns of the BusModelRelationColByRelPrevIdxKey as arguments.
	 *
	 *		@param requiredRelationId
	 *		@param optionalPrevId
	 *
	 *		@return List&lt;BusModelJpaRelationCol&gt; of the found entities, typically from the JPA cache, or an empty list if no such entities exist.
	 */
	@Query("select r from BusModelJpaRelationCol r where r.requiredContainerRelation.requiredId = :relationId and r.optionalLookupPrev.requiredId = :prevId")
	List<BusModelJpaRelationCol> findByRelPrevIdx(@Param("relationId") ICFKeyHash384 requiredRelationId,
		@Param("prevId") ICFKeyHash384 optionalPrevId);

	/**
	 *	BusModelRelationColByRelPrevIdxKey entity list reader convenience method for object-cored access.
	 *
	 *		@param key The BusModelRelationColByRelPrevIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty, typically populated from the JPA cache.
	 */
	default List<BusModelJpaRelationCol> findByRelPrevIdx(IBusModelRelationColByRelPrevIdxKey key) {
		return( findByRelPrevIdx(key.getRequiredRelationId(), key.getOptionalPrevId()));
	}

	/**
	 *	Read zero or more entities into a List using the columns of the BusModelRelationColByRelNextIdxKey as arguments.
	 *
	 *		@param requiredRelationId
	 *		@param optionalNextId
	 *
	 *		@return List&lt;BusModelJpaRelationCol&gt; of the found entities, typically from the JPA cache, or an empty list if no such entities exist.
	 */
	@Query("select r from BusModelJpaRelationCol r where r.requiredContainerRelation.requiredId = :relationId and r.optionalLookupNext.requiredId = :nextId")
	List<BusModelJpaRelationCol> findByRelNextIdx(@Param("relationId") ICFKeyHash384 requiredRelationId,
		@Param("nextId") ICFKeyHash384 optionalNextId);

	/**
	 *	BusModelRelationColByRelNextIdxKey entity list reader convenience method for object-cored access.
	 *
	 *		@param key The BusModelRelationColByRelNextIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty, typically populated from the JPA cache.
	 */
	default List<BusModelJpaRelationCol> findByRelNextIdx(IBusModelRelationColByRelNextIdxKey key) {
		return( findByRelNextIdx(key.getRequiredRelationId(), key.getOptionalNextId()));
	}

	// BusModelJpaRelationCol specified delete-by-index methods

	/**
	 *	Argument-cored lock database entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredId
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	@Transactional
	@Lock(LockModeType.WRITE)
	@Query("select r from BusModelJpaRelationCol r where r.requiredId = :id")
	BusModelJpaRelationCol lockByIdIdx(@Param("id") ICFKeyHash384 requiredId);

	/**
	 *	Argument-cored lock database entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredRelationId
	 *		@param requiredName
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	@Transactional
	@Lock(LockModeType.WRITE)
	@Query("select r from BusModelJpaRelationCol r where r.requiredContainerRelation.requiredId = :relationId and r.requiredName = :name")
	BusModelJpaRelationCol lockByUNameIdx(@Param("relationId") ICFKeyHash384 requiredRelationId,
		@Param("name") String requiredName);

	/**
	 *	BusModelRelationColByUNameIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	default BusModelJpaRelationCol lockByUNameIdx(IBusModelRelationColByUNameIdxKey key) {
		return( lockByUNameIdx(key.getRequiredRelationId(), key.getRequiredName()));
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
	@Query("select r from BusModelJpaRelationCol r where r.requiredContainerRelation.requiredId = :relationId")
	List<BusModelJpaRelationCol> lockByRelationIdx(@Param("relationId") ICFKeyHash384 requiredRelationId);

	/**
	 *	BusModelRelationColByRelationIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	default List<BusModelJpaRelationCol> lockByRelationIdx(IBusModelRelationColByRelationIdxKey key) {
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
	@Query("select r from BusModelJpaRelationCol r where r.optionalLookupDefSchema.requiredId = :defSchemaId")
	List<BusModelJpaRelationCol> lockByDefSchemaIdx(@Param("defSchemaId") ICFKeyHash384 optionalDefSchemaId);

	/**
	 *	BusModelRelationColByDefSchemaIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	default List<BusModelJpaRelationCol> lockByDefSchemaIdx(IBusModelRelationColByDefSchemaIdxKey key) {
		return( lockByDefSchemaIdx(key.getOptionalDefSchemaId()));
	}

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredFromColId
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional
	@Lock(LockModeType.WRITE)
	@Query("select r from BusModelJpaRelationCol r where r.requiredLookupFromCol.requiredId = :fromColId")
	List<BusModelJpaRelationCol> lockByFromColIdx(@Param("fromColId") ICFKeyHash384 requiredFromColId);

	/**
	 *	BusModelRelationColByFromColIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	default List<BusModelJpaRelationCol> lockByFromColIdx(IBusModelRelationColByFromColIdxKey key) {
		return( lockByFromColIdx(key.getRequiredFromColId()));
	}

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredToColId
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional
	@Lock(LockModeType.WRITE)
	@Query("select r from BusModelJpaRelationCol r where r.requiredLookupToCol.requiredId = :toColId")
	List<BusModelJpaRelationCol> lockByToColIdx(@Param("toColId") ICFKeyHash384 requiredToColId);

	/**
	 *	BusModelRelationColByToColIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	default List<BusModelJpaRelationCol> lockByToColIdx(IBusModelRelationColByToColIdxKey key) {
		return( lockByToColIdx(key.getRequiredToColId()));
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
	@Query("select r from BusModelJpaRelationCol r where r.optionalLookupPrev.requiredId = :prevId")
	List<BusModelJpaRelationCol> lockByPrevIdx(@Param("prevId") ICFKeyHash384 optionalPrevId);

	/**
	 *	BusModelRelationColByPrevIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	default List<BusModelJpaRelationCol> lockByPrevIdx(IBusModelRelationColByPrevIdxKey key) {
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
	@Query("select r from BusModelJpaRelationCol r where r.optionalLookupNext.requiredId = :nextId")
	List<BusModelJpaRelationCol> lockByNextIdx(@Param("nextId") ICFKeyHash384 optionalNextId);

	/**
	 *	BusModelRelationColByNextIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	default List<BusModelJpaRelationCol> lockByNextIdx(IBusModelRelationColByNextIdxKey key) {
		return( lockByNextIdx(key.getOptionalNextId()));
	}

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredRelationId
	 *		@param optionalPrevId
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional
	@Lock(LockModeType.WRITE)
	@Query("select r from BusModelJpaRelationCol r where r.requiredContainerRelation.requiredId = :relationId and r.optionalLookupPrev.requiredId = :prevId")
	List<BusModelJpaRelationCol> lockByRelPrevIdx(@Param("relationId") ICFKeyHash384 requiredRelationId,
		@Param("prevId") ICFKeyHash384 optionalPrevId);

	/**
	 *	BusModelRelationColByRelPrevIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	default List<BusModelJpaRelationCol> lockByRelPrevIdx(IBusModelRelationColByRelPrevIdxKey key) {
		return( lockByRelPrevIdx(key.getRequiredRelationId(), key.getOptionalPrevId()));
	}

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredRelationId
	 *		@param optionalNextId
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional
	@Lock(LockModeType.WRITE)
	@Query("select r from BusModelJpaRelationCol r where r.requiredContainerRelation.requiredId = :relationId and r.optionalLookupNext.requiredId = :nextId")
	List<BusModelJpaRelationCol> lockByRelNextIdx(@Param("relationId") ICFKeyHash384 requiredRelationId,
		@Param("nextId") ICFKeyHash384 optionalNextId);

	/**
	 *	BusModelRelationColByRelNextIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	default List<BusModelJpaRelationCol> lockByRelNextIdx(IBusModelRelationColByRelNextIdxKey key) {
		return( lockByRelNextIdx(key.getRequiredRelationId(), key.getOptionalNextId()));
	}

	// BusModelJpaRelationCol specified delete-by-index methods

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredId
	 */
	@Transactional
	@Modifying
	@Query("delete from BusModelJpaRelationCol r where r.requiredId = :id")
	void deleteByIdIdx(@Param("id") ICFKeyHash384 requiredId);

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredRelationId
	 *		@param requiredName
	 */
	@Transactional
	@Modifying
	@Query("delete from BusModelJpaRelationCol r where r.requiredContainerRelation.requiredId = :relationId and r.requiredName = :name")
	void deleteByUNameIdx(@Param("relationId") ICFKeyHash384 requiredRelationId,
		@Param("name") String requiredName);

	/**
	 *	BusModelRelationColByUNameIdxKey based lock method for object-cored access.
	 *
	 *		@param key The BusModelRelationColByUNameIdxKey of the entity to be locked.
	 */
	default void deleteByUNameIdx(IBusModelRelationColByUNameIdxKey key) {
		deleteByUNameIdx(key.getRequiredRelationId(), key.getRequiredName());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredRelationId
	 */
	@Transactional
	@Modifying
	@Query("delete from BusModelJpaRelationCol r where r.requiredContainerRelation.requiredId = :relationId")
	void deleteByRelationIdx(@Param("relationId") ICFKeyHash384 requiredRelationId);

	/**
	 *	BusModelRelationColByRelationIdxKey based lock method for object-cored access.
	 *
	 *		@param key The BusModelRelationColByRelationIdxKey of the entity to be locked.
	 */
	default void deleteByRelationIdx(IBusModelRelationColByRelationIdxKey key) {
		deleteByRelationIdx(key.getRequiredRelationId());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param optionalDefSchemaId
	 */
	@Transactional
	@Modifying
	@Query("delete from BusModelJpaRelationCol r where r.optionalLookupDefSchema.requiredId = :defSchemaId")
	void deleteByDefSchemaIdx(@Param("defSchemaId") ICFKeyHash384 optionalDefSchemaId);

	/**
	 *	BusModelRelationColByDefSchemaIdxKey based lock method for object-cored access.
	 *
	 *		@param key The BusModelRelationColByDefSchemaIdxKey of the entity to be locked.
	 */
	default void deleteByDefSchemaIdx(IBusModelRelationColByDefSchemaIdxKey key) {
		deleteByDefSchemaIdx(key.getOptionalDefSchemaId());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredFromColId
	 */
	@Transactional
	@Modifying
	@Query("delete from BusModelJpaRelationCol r where r.requiredLookupFromCol.requiredId = :fromColId")
	void deleteByFromColIdx(@Param("fromColId") ICFKeyHash384 requiredFromColId);

	/**
	 *	BusModelRelationColByFromColIdxKey based lock method for object-cored access.
	 *
	 *		@param key The BusModelRelationColByFromColIdxKey of the entity to be locked.
	 */
	default void deleteByFromColIdx(IBusModelRelationColByFromColIdxKey key) {
		deleteByFromColIdx(key.getRequiredFromColId());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredToColId
	 */
	@Transactional
	@Modifying
	@Query("delete from BusModelJpaRelationCol r where r.requiredLookupToCol.requiredId = :toColId")
	void deleteByToColIdx(@Param("toColId") ICFKeyHash384 requiredToColId);

	/**
	 *	BusModelRelationColByToColIdxKey based lock method for object-cored access.
	 *
	 *		@param key The BusModelRelationColByToColIdxKey of the entity to be locked.
	 */
	default void deleteByToColIdx(IBusModelRelationColByToColIdxKey key) {
		deleteByToColIdx(key.getRequiredToColId());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param optionalPrevId
	 */
	@Transactional
	@Modifying
	@Query("delete from BusModelJpaRelationCol r where r.optionalLookupPrev.requiredId = :prevId")
	void deleteByPrevIdx(@Param("prevId") ICFKeyHash384 optionalPrevId);

	/**
	 *	BusModelRelationColByPrevIdxKey based lock method for object-cored access.
	 *
	 *		@param key The BusModelRelationColByPrevIdxKey of the entity to be locked.
	 */
	default void deleteByPrevIdx(IBusModelRelationColByPrevIdxKey key) {
		deleteByPrevIdx(key.getOptionalPrevId());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param optionalNextId
	 */
	@Transactional
	@Modifying
	@Query("delete from BusModelJpaRelationCol r where r.optionalLookupNext.requiredId = :nextId")
	void deleteByNextIdx(@Param("nextId") ICFKeyHash384 optionalNextId);

	/**
	 *	BusModelRelationColByNextIdxKey based lock method for object-cored access.
	 *
	 *		@param key The BusModelRelationColByNextIdxKey of the entity to be locked.
	 */
	default void deleteByNextIdx(IBusModelRelationColByNextIdxKey key) {
		deleteByNextIdx(key.getOptionalNextId());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredRelationId
	 *		@param optionalPrevId
	 */
	@Transactional
	@Modifying
	@Query("delete from BusModelJpaRelationCol r where r.requiredContainerRelation.requiredId = :relationId and r.optionalLookupPrev.requiredId = :prevId")
	void deleteByRelPrevIdx(@Param("relationId") ICFKeyHash384 requiredRelationId,
		@Param("prevId") ICFKeyHash384 optionalPrevId);

	/**
	 *	BusModelRelationColByRelPrevIdxKey based lock method for object-cored access.
	 *
	 *		@param key The BusModelRelationColByRelPrevIdxKey of the entity to be locked.
	 */
	default void deleteByRelPrevIdx(IBusModelRelationColByRelPrevIdxKey key) {
		deleteByRelPrevIdx(key.getRequiredRelationId(), key.getOptionalPrevId());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredRelationId
	 *		@param optionalNextId
	 */
	@Transactional
	@Modifying
	@Query("delete from BusModelJpaRelationCol r where r.requiredContainerRelation.requiredId = :relationId and r.optionalLookupNext.requiredId = :nextId")
	void deleteByRelNextIdx(@Param("relationId") ICFKeyHash384 requiredRelationId,
		@Param("nextId") ICFKeyHash384 optionalNextId);

	/**
	 *	BusModelRelationColByRelNextIdxKey based lock method for object-cored access.
	 *
	 *		@param key The BusModelRelationColByRelNextIdxKey of the entity to be locked.
	 */
	default void deleteByRelNextIdx(IBusModelRelationColByRelNextIdxKey key) {
		deleteByRelNextIdx(key.getRequiredRelationId(), key.getOptionalNextId());
	}

}
