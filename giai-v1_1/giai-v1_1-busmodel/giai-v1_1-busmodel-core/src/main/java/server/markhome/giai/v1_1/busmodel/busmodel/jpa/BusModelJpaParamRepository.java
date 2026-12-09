// Description: Java 25 Spring JPA Repository for Param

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
 *	JpaRepository for the BusModelJpaParam entities defined in server.markhome.giai.v1_1.busmodel.busmodel.jpa.
 *	The manufactured repositories try to provide a rich, do-it-all interface to the JPA data store, with both object and argument-cored implementations of the interface defined.
 */
@Transactional(readOnly = true)
public interface BusModelJpaParamRepository extends JpaRepository<BusModelJpaParam, $implCommaIJavaOptAtomType$> {

	@Transactional
	@Modifying
	BusModelJpaParam save(BusModelJpaParam obj);

	/**
	 *	Argument-cored get database instance for compatibility with the current MSS code factory code base.
	 *
	 *		@param requiredId
	 *
	 *		@return The retrieved entity, usually from the JPA cache, or null if no such entity exists.
	 */
	@Query("select r from BusModelJpaParam r where r.requiredId = :id")
	BusModelJpaParam get(@Param("id") ICFKeyHash384 requiredId);

	// BusModelJpaParam specified index readers

	/**
	 *	Read an entity using the columns of the BusModelParamByUNameIdxKey as arguments.
	 *
	 *		@param requiredServerMethodId
	 *		@param requiredName
	 *
	 *		@return The found entity, typically from the JPA cache, or null if no such entity exists.
	 */
	@Query("select r from BusModelJpaParam r where r.requiredContainerServerMeth.requiredId = :serverMethodId and r.requiredName = :name")
	BusModelJpaParam findByUNameIdx(@Param("serverMethodId") ICFKeyHash384 requiredServerMethodId,
		@Param("name") String requiredName);

	/**
	 *	BusModelParamByUNameIdxKey entity reader convenience method for object-cored access.
	 *
	 *		@param key The BusModelParamByUNameIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity, typically from the JPA cache, or null if no such entity exists.
	 */
	default BusModelJpaParam findByUNameIdx(IBusModelParamByUNameIdxKey key) {
		return( findByUNameIdx(key.getRequiredServerMethodId(), key.getRequiredName()));
	}

	/**
	 *	Read zero or more entities into a List using the columns of the BusModelParamByServerMethodIdxKey as arguments.
	 *
	 *		@param requiredServerMethodId
	 *
	 *		@return List&lt;BusModelJpaParam&gt; of the found entities, typically from the JPA cache, or an empty list if no such entities exist.
	 */
	@Query("select r from BusModelJpaParam r where r.requiredContainerServerMeth.requiredId = :serverMethodId")
	List<BusModelJpaParam> findByServerMethodIdx(@Param("serverMethodId") ICFKeyHash384 requiredServerMethodId);

	/**
	 *	BusModelParamByServerMethodIdxKey entity list reader convenience method for object-cored access.
	 *
	 *		@param key The BusModelParamByServerMethodIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty, typically populated from the JPA cache.
	 */
	default List<BusModelJpaParam> findByServerMethodIdx(IBusModelParamByServerMethodIdxKey key) {
		return( findByServerMethodIdx(key.getRequiredServerMethodId()));
	}

	/**
	 *	Read zero or more entities into a List using the columns of the BusModelParamByDefSchemaIdxKey as arguments.
	 *
	 *		@param optionalDefSchemaId
	 *
	 *		@return List&lt;BusModelJpaParam&gt; of the found entities, typically from the JPA cache, or an empty list if no such entities exist.
	 */
	@Query("select r from BusModelJpaParam r where r.optionalLookupDefSchema.requiredId = :defSchemaId")
	List<BusModelJpaParam> findByDefSchemaIdx(@Param("defSchemaId") ICFKeyHash384 optionalDefSchemaId);

	/**
	 *	BusModelParamByDefSchemaIdxKey entity list reader convenience method for object-cored access.
	 *
	 *		@param key The BusModelParamByDefSchemaIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty, typically populated from the JPA cache.
	 */
	default List<BusModelJpaParam> findByDefSchemaIdx(IBusModelParamByDefSchemaIdxKey key) {
		return( findByDefSchemaIdx(key.getOptionalDefSchemaId()));
	}

	/**
	 *	Read zero or more entities into a List using the columns of the BusModelParamByServerTypeIdxKey as arguments.
	 *
	 *		@param optionalTypeId
	 *
	 *		@return List&lt;BusModelJpaParam&gt; of the found entities, typically from the JPA cache, or an empty list if no such entities exist.
	 */
	@Query("select r from BusModelJpaParam r where r.requiredLookupType.requiredId = :typeId")
	List<BusModelJpaParam> findByServerTypeIdx(@Param("typeId") ICFKeyHash384 optionalTypeId);

	/**
	 *	BusModelParamByServerTypeIdxKey entity list reader convenience method for object-cored access.
	 *
	 *		@param key The BusModelParamByServerTypeIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty, typically populated from the JPA cache.
	 */
	default List<BusModelJpaParam> findByServerTypeIdx(IBusModelParamByServerTypeIdxKey key) {
		return( findByServerTypeIdx(key.getOptionalTypeId()));
	}

	/**
	 *	Read zero or more entities into a List using the columns of the BusModelParamByPrevIdxKey as arguments.
	 *
	 *		@param optionalPrevId
	 *
	 *		@return List&lt;BusModelJpaParam&gt; of the found entities, typically from the JPA cache, or an empty list if no such entities exist.
	 */
	@Query("select r from BusModelJpaParam r where r.optionalLookupPrev.requiredId = :prevId")
	List<BusModelJpaParam> findByPrevIdx(@Param("prevId") ICFKeyHash384 optionalPrevId);

	/**
	 *	BusModelParamByPrevIdxKey entity list reader convenience method for object-cored access.
	 *
	 *		@param key The BusModelParamByPrevIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty, typically populated from the JPA cache.
	 */
	default List<BusModelJpaParam> findByPrevIdx(IBusModelParamByPrevIdxKey key) {
		return( findByPrevIdx(key.getOptionalPrevId()));
	}

	/**
	 *	Read zero or more entities into a List using the columns of the BusModelParamByNextIdxKey as arguments.
	 *
	 *		@param optionalNextId
	 *
	 *		@return List&lt;BusModelJpaParam&gt; of the found entities, typically from the JPA cache, or an empty list if no such entities exist.
	 */
	@Query("select r from BusModelJpaParam r where r.optionalLookupNext.requiredId = :nextId")
	List<BusModelJpaParam> findByNextIdx(@Param("nextId") ICFKeyHash384 optionalNextId);

	/**
	 *	BusModelParamByNextIdxKey entity list reader convenience method for object-cored access.
	 *
	 *		@param key The BusModelParamByNextIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty, typically populated from the JPA cache.
	 */
	default List<BusModelJpaParam> findByNextIdx(IBusModelParamByNextIdxKey key) {
		return( findByNextIdx(key.getOptionalNextId()));
	}

	/**
	 *	Read zero or more entities into a List using the columns of the BusModelParamByContPrevIdxKey as arguments.
	 *
	 *		@param requiredServerMethodId
	 *		@param optionalPrevId
	 *
	 *		@return List&lt;BusModelJpaParam&gt; of the found entities, typically from the JPA cache, or an empty list if no such entities exist.
	 */
	@Query("select r from BusModelJpaParam r where r.requiredContainerServerMeth.requiredId = :serverMethodId and r.optionalLookupPrev.requiredId = :prevId")
	List<BusModelJpaParam> findByContPrevIdx(@Param("serverMethodId") ICFKeyHash384 requiredServerMethodId,
		@Param("prevId") ICFKeyHash384 optionalPrevId);

	/**
	 *	BusModelParamByContPrevIdxKey entity list reader convenience method for object-cored access.
	 *
	 *		@param key The BusModelParamByContPrevIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty, typically populated from the JPA cache.
	 */
	default List<BusModelJpaParam> findByContPrevIdx(IBusModelParamByContPrevIdxKey key) {
		return( findByContPrevIdx(key.getRequiredServerMethodId(), key.getOptionalPrevId()));
	}

	/**
	 *	Read zero or more entities into a List using the columns of the BusModelParamByContNextIdxKey as arguments.
	 *
	 *		@param requiredServerMethodId
	 *		@param optionalNextId
	 *
	 *		@return List&lt;BusModelJpaParam&gt; of the found entities, typically from the JPA cache, or an empty list if no such entities exist.
	 */
	@Query("select r from BusModelJpaParam r where r.requiredContainerServerMeth.requiredId = :serverMethodId and r.optionalLookupNext.requiredId = :nextId")
	List<BusModelJpaParam> findByContNextIdx(@Param("serverMethodId") ICFKeyHash384 requiredServerMethodId,
		@Param("nextId") ICFKeyHash384 optionalNextId);

	/**
	 *	BusModelParamByContNextIdxKey entity list reader convenience method for object-cored access.
	 *
	 *		@param key The BusModelParamByContNextIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty, typically populated from the JPA cache.
	 */
	default List<BusModelJpaParam> findByContNextIdx(IBusModelParamByContNextIdxKey key) {
		return( findByContNextIdx(key.getRequiredServerMethodId(), key.getOptionalNextId()));
	}

	// BusModelJpaParam specified delete-by-index methods

	/**
	 *	Argument-cored lock database entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredId
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	@Transactional
	@Lock(LockModeType.WRITE)
	@Query("select r from BusModelJpaParam r where r.requiredId = :id")
	BusModelJpaParam lockByIdIdx(@Param("id") ICFKeyHash384 requiredId);

	/**
	 *	Argument-cored lock database entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredServerMethodId
	 *		@param requiredName
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	@Transactional
	@Lock(LockModeType.WRITE)
	@Query("select r from BusModelJpaParam r where r.requiredContainerServerMeth.requiredId = :serverMethodId and r.requiredName = :name")
	BusModelJpaParam lockByUNameIdx(@Param("serverMethodId") ICFKeyHash384 requiredServerMethodId,
		@Param("name") String requiredName);

	/**
	 *	BusModelParamByUNameIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	default BusModelJpaParam lockByUNameIdx(IBusModelParamByUNameIdxKey key) {
		return( lockByUNameIdx(key.getRequiredServerMethodId(), key.getRequiredName()));
	}

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredServerMethodId
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional
	@Lock(LockModeType.WRITE)
	@Query("select r from BusModelJpaParam r where r.requiredContainerServerMeth.requiredId = :serverMethodId")
	List<BusModelJpaParam> lockByServerMethodIdx(@Param("serverMethodId") ICFKeyHash384 requiredServerMethodId);

	/**
	 *	BusModelParamByServerMethodIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	default List<BusModelJpaParam> lockByServerMethodIdx(IBusModelParamByServerMethodIdxKey key) {
		return( lockByServerMethodIdx(key.getRequiredServerMethodId()));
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
	@Query("select r from BusModelJpaParam r where r.optionalLookupDefSchema.requiredId = :defSchemaId")
	List<BusModelJpaParam> lockByDefSchemaIdx(@Param("defSchemaId") ICFKeyHash384 optionalDefSchemaId);

	/**
	 *	BusModelParamByDefSchemaIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	default List<BusModelJpaParam> lockByDefSchemaIdx(IBusModelParamByDefSchemaIdxKey key) {
		return( lockByDefSchemaIdx(key.getOptionalDefSchemaId()));
	}

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param optionalTypeId
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional
	@Lock(LockModeType.WRITE)
	@Query("select r from BusModelJpaParam r where r.requiredLookupType.requiredId = :typeId")
	List<BusModelJpaParam> lockByServerTypeIdx(@Param("typeId") ICFKeyHash384 optionalTypeId);

	/**
	 *	BusModelParamByServerTypeIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	default List<BusModelJpaParam> lockByServerTypeIdx(IBusModelParamByServerTypeIdxKey key) {
		return( lockByServerTypeIdx(key.getOptionalTypeId()));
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
	@Query("select r from BusModelJpaParam r where r.optionalLookupPrev.requiredId = :prevId")
	List<BusModelJpaParam> lockByPrevIdx(@Param("prevId") ICFKeyHash384 optionalPrevId);

	/**
	 *	BusModelParamByPrevIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	default List<BusModelJpaParam> lockByPrevIdx(IBusModelParamByPrevIdxKey key) {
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
	@Query("select r from BusModelJpaParam r where r.optionalLookupNext.requiredId = :nextId")
	List<BusModelJpaParam> lockByNextIdx(@Param("nextId") ICFKeyHash384 optionalNextId);

	/**
	 *	BusModelParamByNextIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	default List<BusModelJpaParam> lockByNextIdx(IBusModelParamByNextIdxKey key) {
		return( lockByNextIdx(key.getOptionalNextId()));
	}

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredServerMethodId
	 *		@param optionalPrevId
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional
	@Lock(LockModeType.WRITE)
	@Query("select r from BusModelJpaParam r where r.requiredContainerServerMeth.requiredId = :serverMethodId and r.optionalLookupPrev.requiredId = :prevId")
	List<BusModelJpaParam> lockByContPrevIdx(@Param("serverMethodId") ICFKeyHash384 requiredServerMethodId,
		@Param("prevId") ICFKeyHash384 optionalPrevId);

	/**
	 *	BusModelParamByContPrevIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	default List<BusModelJpaParam> lockByContPrevIdx(IBusModelParamByContPrevIdxKey key) {
		return( lockByContPrevIdx(key.getRequiredServerMethodId(), key.getOptionalPrevId()));
	}

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredServerMethodId
	 *		@param optionalNextId
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional
	@Lock(LockModeType.WRITE)
	@Query("select r from BusModelJpaParam r where r.requiredContainerServerMeth.requiredId = :serverMethodId and r.optionalLookupNext.requiredId = :nextId")
	List<BusModelJpaParam> lockByContNextIdx(@Param("serverMethodId") ICFKeyHash384 requiredServerMethodId,
		@Param("nextId") ICFKeyHash384 optionalNextId);

	/**
	 *	BusModelParamByContNextIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	default List<BusModelJpaParam> lockByContNextIdx(IBusModelParamByContNextIdxKey key) {
		return( lockByContNextIdx(key.getRequiredServerMethodId(), key.getOptionalNextId()));
	}

	// BusModelJpaParam specified delete-by-index methods

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredId
	 */
	@Transactional
	@Modifying
	@Query("delete from BusModelJpaParam r where r.requiredId = :id")
	void deleteByIdIdx(@Param("id") ICFKeyHash384 requiredId);

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredServerMethodId
	 *		@param requiredName
	 */
	@Transactional
	@Modifying
	@Query("delete from BusModelJpaParam r where r.requiredContainerServerMeth.requiredId = :serverMethodId and r.requiredName = :name")
	void deleteByUNameIdx(@Param("serverMethodId") ICFKeyHash384 requiredServerMethodId,
		@Param("name") String requiredName);

	/**
	 *	BusModelParamByUNameIdxKey based lock method for object-cored access.
	 *
	 *		@param key The BusModelParamByUNameIdxKey of the entity to be locked.
	 */
	default void deleteByUNameIdx(IBusModelParamByUNameIdxKey key) {
		deleteByUNameIdx(key.getRequiredServerMethodId(), key.getRequiredName());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredServerMethodId
	 */
	@Transactional
	@Modifying
	@Query("delete from BusModelJpaParam r where r.requiredContainerServerMeth.requiredId = :serverMethodId")
	void deleteByServerMethodIdx(@Param("serverMethodId") ICFKeyHash384 requiredServerMethodId);

	/**
	 *	BusModelParamByServerMethodIdxKey based lock method for object-cored access.
	 *
	 *		@param key The BusModelParamByServerMethodIdxKey of the entity to be locked.
	 */
	default void deleteByServerMethodIdx(IBusModelParamByServerMethodIdxKey key) {
		deleteByServerMethodIdx(key.getRequiredServerMethodId());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param optionalDefSchemaId
	 */
	@Transactional
	@Modifying
	@Query("delete from BusModelJpaParam r where r.optionalLookupDefSchema.requiredId = :defSchemaId")
	void deleteByDefSchemaIdx(@Param("defSchemaId") ICFKeyHash384 optionalDefSchemaId);

	/**
	 *	BusModelParamByDefSchemaIdxKey based lock method for object-cored access.
	 *
	 *		@param key The BusModelParamByDefSchemaIdxKey of the entity to be locked.
	 */
	default void deleteByDefSchemaIdx(IBusModelParamByDefSchemaIdxKey key) {
		deleteByDefSchemaIdx(key.getOptionalDefSchemaId());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param optionalTypeId
	 */
	@Transactional
	@Modifying
	@Query("delete from BusModelJpaParam r where r.requiredLookupType.requiredId = :typeId")
	void deleteByServerTypeIdx(@Param("typeId") ICFKeyHash384 optionalTypeId);

	/**
	 *	BusModelParamByServerTypeIdxKey based lock method for object-cored access.
	 *
	 *		@param key The BusModelParamByServerTypeIdxKey of the entity to be locked.
	 */
	default void deleteByServerTypeIdx(IBusModelParamByServerTypeIdxKey key) {
		deleteByServerTypeIdx(key.getOptionalTypeId());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param optionalPrevId
	 */
	@Transactional
	@Modifying
	@Query("delete from BusModelJpaParam r where r.optionalLookupPrev.requiredId = :prevId")
	void deleteByPrevIdx(@Param("prevId") ICFKeyHash384 optionalPrevId);

	/**
	 *	BusModelParamByPrevIdxKey based lock method for object-cored access.
	 *
	 *		@param key The BusModelParamByPrevIdxKey of the entity to be locked.
	 */
	default void deleteByPrevIdx(IBusModelParamByPrevIdxKey key) {
		deleteByPrevIdx(key.getOptionalPrevId());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param optionalNextId
	 */
	@Transactional
	@Modifying
	@Query("delete from BusModelJpaParam r where r.optionalLookupNext.requiredId = :nextId")
	void deleteByNextIdx(@Param("nextId") ICFKeyHash384 optionalNextId);

	/**
	 *	BusModelParamByNextIdxKey based lock method for object-cored access.
	 *
	 *		@param key The BusModelParamByNextIdxKey of the entity to be locked.
	 */
	default void deleteByNextIdx(IBusModelParamByNextIdxKey key) {
		deleteByNextIdx(key.getOptionalNextId());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredServerMethodId
	 *		@param optionalPrevId
	 */
	@Transactional
	@Modifying
	@Query("delete from BusModelJpaParam r where r.requiredContainerServerMeth.requiredId = :serverMethodId and r.optionalLookupPrev.requiredId = :prevId")
	void deleteByContPrevIdx(@Param("serverMethodId") ICFKeyHash384 requiredServerMethodId,
		@Param("prevId") ICFKeyHash384 optionalPrevId);

	/**
	 *	BusModelParamByContPrevIdxKey based lock method for object-cored access.
	 *
	 *		@param key The BusModelParamByContPrevIdxKey of the entity to be locked.
	 */
	default void deleteByContPrevIdx(IBusModelParamByContPrevIdxKey key) {
		deleteByContPrevIdx(key.getRequiredServerMethodId(), key.getOptionalPrevId());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredServerMethodId
	 *		@param optionalNextId
	 */
	@Transactional
	@Modifying
	@Query("delete from BusModelJpaParam r where r.requiredContainerServerMeth.requiredId = :serverMethodId and r.optionalLookupNext.requiredId = :nextId")
	void deleteByContNextIdx(@Param("serverMethodId") ICFKeyHash384 requiredServerMethodId,
		@Param("nextId") ICFKeyHash384 optionalNextId);

	/**
	 *	BusModelParamByContNextIdxKey based lock method for object-cored access.
	 *
	 *		@param key The BusModelParamByContNextIdxKey of the entity to be locked.
	 */
	default void deleteByContNextIdx(IBusModelParamByContNextIdxKey key) {
		deleteByContNextIdx(key.getRequiredServerMethodId(), key.getOptionalNextId());
	}

}
