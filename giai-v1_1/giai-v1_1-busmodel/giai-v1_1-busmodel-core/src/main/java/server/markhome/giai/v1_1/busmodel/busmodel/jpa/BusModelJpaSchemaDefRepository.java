// Description: Java 25 Spring JPA Repository for SchemaDef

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
 *	JpaRepository for the BusModelJpaSchemaDef entities defined in server.markhome.giai.v1_1.busmodel.busmodel.jpa.
 *	The manufactured repositories try to provide a rich, do-it-all interface to the JPA data store, with both object and argument-cored implementations of the interface defined.
 */
@Transactional(readOnly = true)
public interface BusModelJpaSchemaDefRepository extends JpaRepository<BusModelJpaSchemaDef, $implCommaIJavaOptAtomType$> {

	@Transactional
	@Modifying
	BusModelJpaSchemaDef save(BusModelJpaSchemaDef obj);

	/**
	 *	Argument-cored get database instance for compatibility with the current MSS code factory code base.
	 *
	 *		@param requiredId
	 *
	 *		@return The retrieved entity, usually from the JPA cache, or null if no such entity exists.
	 */
	@Query("select r from BusModelJpaScope r where r.requiredId = :id")
	BusModelJpaSchemaDef get(@Param("id") ICFKeyHash384 requiredId);

	// BusModelJpaScope specified index readers

	/**
	 *	Read zero or more entities into a List using the columns of the BusModelScopeByTenantIdxKey as arguments.
	 *
	 *		@param requiredTenantId
	 *
	 *		@return List&lt;BusModelJpaSchemaDef&gt; of the found entities, typically from the JPA cache, or an empty list if no such entities exist.
	 */
	@Query("select r from BusModelJpaScope r where r.requiredTenantId = :tenantId")
	List<BusModelJpaSchemaDef> findByTenantIdx(@Param("tenantId") ICFKeyHash384 requiredTenantId);

	/**
	 *	BusModelScopeByTenantIdxKey entity list reader convenience method for object-cored access.
	 *
	 *		@param key The BusModelScopeByTenantIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty, typically populated from the JPA cache.
	 */
	default List<BusModelJpaSchemaDef> findByTenantIdx(IBusModelScopeByTenantIdxKey key) {
		return( findByTenantIdx(key.getRequiredTenantId()));
	}

	// BusModelJpaSchemaDef specified index readers

	/**
	 *	Read zero or more entities into a List using the columns of the BusModelSchemaDefByCTenantIdxKey as arguments.
	 *
	 *		@param requiredCTenantId
	 *
	 *		@return List&lt;BusModelJpaSchemaDef&gt; of the found entities, typically from the JPA cache, or an empty list if no such entities exist.
	 */
	@Query("select r from BusModelJpaSchemaDef r where r.requiredCTenantId = :cTenantId")
	List<BusModelJpaSchemaDef> findByCTenantIdx(@Param("cTenantId") ICFKeyHash384 requiredCTenantId);

	/**
	 *	BusModelSchemaDefByCTenantIdxKey entity list reader convenience method for object-cored access.
	 *
	 *		@param key The BusModelSchemaDefByCTenantIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty, typically populated from the JPA cache.
	 */
	default List<BusModelJpaSchemaDef> findByCTenantIdx(IBusModelSchemaDefByCTenantIdxKey key) {
		return( findByCTenantIdx(key.getRequiredCTenantId()));
	}

	/**
	 *	Read zero or more entities into a List using the columns of the BusModelSchemaDefByMinorVersionIdxKey as arguments.
	 *
	 *		@param requiredMinorVersionId
	 *
	 *		@return List&lt;BusModelJpaSchemaDef&gt; of the found entities, typically from the JPA cache, or an empty list if no such entities exist.
	 */
	@Query("select r from BusModelJpaSchemaDef r where r.requiredMinorVersionId = :minorVersionId")
	List<BusModelJpaSchemaDef> findByMinorVersionIdx(@Param("minorVersionId") ICFKeyHash384 requiredMinorVersionId);

	/**
	 *	BusModelSchemaDefByMinorVersionIdxKey entity list reader convenience method for object-cored access.
	 *
	 *		@param key The BusModelSchemaDefByMinorVersionIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty, typically populated from the JPA cache.
	 */
	default List<BusModelJpaSchemaDef> findByMinorVersionIdx(IBusModelSchemaDefByMinorVersionIdxKey key) {
		return( findByMinorVersionIdx(key.getRequiredMinorVersionId()));
	}

	/**
	 *	Read an entity using the columns of the BusModelSchemaDefByUNameIdxKey as arguments.
	 *
	 *		@param requiredMinorVersionId
	 *		@param requiredName
	 *
	 *		@return The found entity, typically from the JPA cache, or null if no such entity exists.
	 */
	@Query("select r from BusModelJpaSchemaDef r where r.requiredMinorVersionId = :minorVersionId and r.requiredName = :name")
	BusModelJpaSchemaDef findByUNameIdx(@Param("minorVersionId") ICFKeyHash384 requiredMinorVersionId,
		@Param("name") String requiredName);

	/**
	 *	BusModelSchemaDefByUNameIdxKey entity reader convenience method for object-cored access.
	 *
	 *		@param key The BusModelSchemaDefByUNameIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity, typically from the JPA cache, or null if no such entity exists.
	 */
	default BusModelJpaSchemaDef findByUNameIdx(IBusModelSchemaDefByUNameIdxKey key) {
		return( findByUNameIdx(key.getRequiredMinorVersionId(), key.getRequiredName()));
	}

	/**
	 *	Read zero or more entities into a List using the columns of the BusModelSchemaDefByAuthEMailIdxKey as arguments.
	 *
	 *		@param requiredCTenantId
	 *		@param requiredAuthorEMail
	 *
	 *		@return List&lt;BusModelJpaSchemaDef&gt; of the found entities, typically from the JPA cache, or an empty list if no such entities exist.
	 */
	@Query("select r from BusModelJpaSchemaDef r where r.requiredCTenantId = :cTenantId and r.requiredAuthorEMail = :authorEMail")
	List<BusModelJpaSchemaDef> findByAuthEMailIdx(@Param("cTenantId") ICFKeyHash384 requiredCTenantId,
		@Param("authorEMail") String requiredAuthorEMail);

	/**
	 *	BusModelSchemaDefByAuthEMailIdxKey entity list reader convenience method for object-cored access.
	 *
	 *		@param key The BusModelSchemaDefByAuthEMailIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty, typically populated from the JPA cache.
	 */
	default List<BusModelJpaSchemaDef> findByAuthEMailIdx(IBusModelSchemaDefByAuthEMailIdxKey key) {
		return( findByAuthEMailIdx(key.getRequiredCTenantId(), key.getRequiredAuthorEMail()));
	}

	/**
	 *	Read zero or more entities into a List using the columns of the BusModelSchemaDefByProjectURLIdxKey as arguments.
	 *
	 *		@param requiredCTenantId
	 *		@param requiredProjectURL
	 *
	 *		@return List&lt;BusModelJpaSchemaDef&gt; of the found entities, typically from the JPA cache, or an empty list if no such entities exist.
	 */
	@Query("select r from BusModelJpaSchemaDef r where r.requiredCTenantId = :cTenantId and r.requiredProjectURL = :projectURL")
	List<BusModelJpaSchemaDef> findByProjectURLIdx(@Param("cTenantId") ICFKeyHash384 requiredCTenantId,
		@Param("projectURL") String requiredProjectURL);

	/**
	 *	BusModelSchemaDefByProjectURLIdxKey entity list reader convenience method for object-cored access.
	 *
	 *		@param key The BusModelSchemaDefByProjectURLIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty, typically populated from the JPA cache.
	 */
	default List<BusModelJpaSchemaDef> findByProjectURLIdx(IBusModelSchemaDefByProjectURLIdxKey key) {
		return( findByProjectURLIdx(key.getRequiredCTenantId(), key.getRequiredProjectURL()));
	}

	/**
	 *	Read an entity using the columns of the BusModelSchemaDefByPubURIIdxKey as arguments.
	 *
	 *		@param requiredCTenantId
	 *		@param requiredPublishURI
	 *
	 *		@return The found entity, typically from the JPA cache, or null if no such entity exists.
	 */
	@Query("select r from BusModelJpaSchemaDef r where r.requiredCTenantId = :cTenantId and r.requiredPublishURI = :publishURI")
	BusModelJpaSchemaDef findByPubURIIdx(@Param("cTenantId") ICFKeyHash384 requiredCTenantId,
		@Param("publishURI") String requiredPublishURI);

	/**
	 *	BusModelSchemaDefByPubURIIdxKey entity reader convenience method for object-cored access.
	 *
	 *		@param key The BusModelSchemaDefByPubURIIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity, typically from the JPA cache, or null if no such entity exists.
	 */
	default BusModelJpaSchemaDef findByPubURIIdx(IBusModelSchemaDefByPubURIIdxKey key) {
		return( findByPubURIIdx(key.getRequiredCTenantId(), key.getRequiredPublishURI()));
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
	BusModelJpaSchemaDef lockByIdIdx(@Param("id") ICFKeyHash384 requiredId);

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
	List<BusModelJpaSchemaDef> lockByTenantIdx(@Param("tenantId") ICFKeyHash384 requiredTenantId);

	/**
	 *	BusModelScopeByTenantIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	default List<BusModelJpaSchemaDef> lockByTenantIdx(IBusModelScopeByTenantIdxKey key) {
		return( lockByTenantIdx(key.getRequiredTenantId()));
	}

	// BusModelJpaSchemaDef specified delete-by-index methods

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredCTenantId
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional
	@Lock(LockModeType.WRITE)
	@Query("select r from BusModelJpaSchemaDef r where r.requiredCTenantId = :cTenantId")
	List<BusModelJpaSchemaDef> lockByCTenantIdx(@Param("cTenantId") ICFKeyHash384 requiredCTenantId);

	/**
	 *	BusModelSchemaDefByCTenantIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	default List<BusModelJpaSchemaDef> lockByCTenantIdx(IBusModelSchemaDefByCTenantIdxKey key) {
		return( lockByCTenantIdx(key.getRequiredCTenantId()));
	}

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredMinorVersionId
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional
	@Lock(LockModeType.WRITE)
	@Query("select r from BusModelJpaSchemaDef r where r.requiredMinorVersionId = :minorVersionId")
	List<BusModelJpaSchemaDef> lockByMinorVersionIdx(@Param("minorVersionId") ICFKeyHash384 requiredMinorVersionId);

	/**
	 *	BusModelSchemaDefByMinorVersionIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	default List<BusModelJpaSchemaDef> lockByMinorVersionIdx(IBusModelSchemaDefByMinorVersionIdxKey key) {
		return( lockByMinorVersionIdx(key.getRequiredMinorVersionId()));
	}

	/**
	 *	Argument-cored lock database entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredMinorVersionId
	 *		@param requiredName
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	@Transactional
	@Lock(LockModeType.WRITE)
	@Query("select r from BusModelJpaSchemaDef r where r.requiredMinorVersionId = :minorVersionId and r.requiredName = :name")
	BusModelJpaSchemaDef lockByUNameIdx(@Param("minorVersionId") ICFKeyHash384 requiredMinorVersionId,
		@Param("name") String requiredName);

	/**
	 *	BusModelSchemaDefByUNameIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	default BusModelJpaSchemaDef lockByUNameIdx(IBusModelSchemaDefByUNameIdxKey key) {
		return( lockByUNameIdx(key.getRequiredMinorVersionId(), key.getRequiredName()));
	}

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredCTenantId
	 *		@param requiredAuthorEMail
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional
	@Lock(LockModeType.WRITE)
	@Query("select r from BusModelJpaSchemaDef r where r.requiredCTenantId = :cTenantId and r.requiredAuthorEMail = :authorEMail")
	List<BusModelJpaSchemaDef> lockByAuthEMailIdx(@Param("cTenantId") ICFKeyHash384 requiredCTenantId,
		@Param("authorEMail") String requiredAuthorEMail);

	/**
	 *	BusModelSchemaDefByAuthEMailIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	default List<BusModelJpaSchemaDef> lockByAuthEMailIdx(IBusModelSchemaDefByAuthEMailIdxKey key) {
		return( lockByAuthEMailIdx(key.getRequiredCTenantId(), key.getRequiredAuthorEMail()));
	}

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredCTenantId
	 *		@param requiredProjectURL
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional
	@Lock(LockModeType.WRITE)
	@Query("select r from BusModelJpaSchemaDef r where r.requiredCTenantId = :cTenantId and r.requiredProjectURL = :projectURL")
	List<BusModelJpaSchemaDef> lockByProjectURLIdx(@Param("cTenantId") ICFKeyHash384 requiredCTenantId,
		@Param("projectURL") String requiredProjectURL);

	/**
	 *	BusModelSchemaDefByProjectURLIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	default List<BusModelJpaSchemaDef> lockByProjectURLIdx(IBusModelSchemaDefByProjectURLIdxKey key) {
		return( lockByProjectURLIdx(key.getRequiredCTenantId(), key.getRequiredProjectURL()));
	}

	/**
	 *	Argument-cored lock database entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredCTenantId
	 *		@param requiredPublishURI
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	@Transactional
	@Lock(LockModeType.WRITE)
	@Query("select r from BusModelJpaSchemaDef r where r.requiredCTenantId = :cTenantId and r.requiredPublishURI = :publishURI")
	BusModelJpaSchemaDef lockByPubURIIdx(@Param("cTenantId") ICFKeyHash384 requiredCTenantId,
		@Param("publishURI") String requiredPublishURI);

	/**
	 *	BusModelSchemaDefByPubURIIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	default BusModelJpaSchemaDef lockByPubURIIdx(IBusModelSchemaDefByPubURIIdxKey key) {
		return( lockByPubURIIdx(key.getRequiredCTenantId(), key.getRequiredPublishURI()));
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

	// BusModelJpaSchemaDef specified delete-by-index methods

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredCTenantId
	 */
	@Transactional
	@Modifying
	@Query("delete from BusModelJpaSchemaDef r where r.requiredCTenantId = :cTenantId")
	void deleteByCTenantIdx(@Param("cTenantId") ICFKeyHash384 requiredCTenantId);

	/**
	 *	BusModelSchemaDefByCTenantIdxKey based lock method for object-cored access.
	 *
	 *		@param key The BusModelSchemaDefByCTenantIdxKey of the entity to be locked.
	 */
	default void deleteByCTenantIdx(IBusModelSchemaDefByCTenantIdxKey key) {
		deleteByCTenantIdx(key.getRequiredCTenantId());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredMinorVersionId
	 */
	@Transactional
	@Modifying
	@Query("delete from BusModelJpaSchemaDef r where r.requiredMinorVersionId = :minorVersionId")
	void deleteByMinorVersionIdx(@Param("minorVersionId") ICFKeyHash384 requiredMinorVersionId);

	/**
	 *	BusModelSchemaDefByMinorVersionIdxKey based lock method for object-cored access.
	 *
	 *		@param key The BusModelSchemaDefByMinorVersionIdxKey of the entity to be locked.
	 */
	default void deleteByMinorVersionIdx(IBusModelSchemaDefByMinorVersionIdxKey key) {
		deleteByMinorVersionIdx(key.getRequiredMinorVersionId());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredMinorVersionId
	 *		@param requiredName
	 */
	@Transactional
	@Modifying
	@Query("delete from BusModelJpaSchemaDef r where r.requiredMinorVersionId = :minorVersionId and r.requiredName = :name")
	void deleteByUNameIdx(@Param("minorVersionId") ICFKeyHash384 requiredMinorVersionId,
		@Param("name") String requiredName);

	/**
	 *	BusModelSchemaDefByUNameIdxKey based lock method for object-cored access.
	 *
	 *		@param key The BusModelSchemaDefByUNameIdxKey of the entity to be locked.
	 */
	default void deleteByUNameIdx(IBusModelSchemaDefByUNameIdxKey key) {
		deleteByUNameIdx(key.getRequiredMinorVersionId(), key.getRequiredName());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredCTenantId
	 *		@param requiredAuthorEMail
	 */
	@Transactional
	@Modifying
	@Query("delete from BusModelJpaSchemaDef r where r.requiredCTenantId = :cTenantId and r.requiredAuthorEMail = :authorEMail")
	void deleteByAuthEMailIdx(@Param("cTenantId") ICFKeyHash384 requiredCTenantId,
		@Param("authorEMail") String requiredAuthorEMail);

	/**
	 *	BusModelSchemaDefByAuthEMailIdxKey based lock method for object-cored access.
	 *
	 *		@param key The BusModelSchemaDefByAuthEMailIdxKey of the entity to be locked.
	 */
	default void deleteByAuthEMailIdx(IBusModelSchemaDefByAuthEMailIdxKey key) {
		deleteByAuthEMailIdx(key.getRequiredCTenantId(), key.getRequiredAuthorEMail());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredCTenantId
	 *		@param requiredProjectURL
	 */
	@Transactional
	@Modifying
	@Query("delete from BusModelJpaSchemaDef r where r.requiredCTenantId = :cTenantId and r.requiredProjectURL = :projectURL")
	void deleteByProjectURLIdx(@Param("cTenantId") ICFKeyHash384 requiredCTenantId,
		@Param("projectURL") String requiredProjectURL);

	/**
	 *	BusModelSchemaDefByProjectURLIdxKey based lock method for object-cored access.
	 *
	 *		@param key The BusModelSchemaDefByProjectURLIdxKey of the entity to be locked.
	 */
	default void deleteByProjectURLIdx(IBusModelSchemaDefByProjectURLIdxKey key) {
		deleteByProjectURLIdx(key.getRequiredCTenantId(), key.getRequiredProjectURL());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredCTenantId
	 *		@param requiredPublishURI
	 */
	@Transactional
	@Modifying
	@Query("delete from BusModelJpaSchemaDef r where r.requiredCTenantId = :cTenantId and r.requiredPublishURI = :publishURI")
	void deleteByPubURIIdx(@Param("cTenantId") ICFKeyHash384 requiredCTenantId,
		@Param("publishURI") String requiredPublishURI);

	/**
	 *	BusModelSchemaDefByPubURIIdxKey based lock method for object-cored access.
	 *
	 *		@param key The BusModelSchemaDefByPubURIIdxKey of the entity to be locked.
	 */
	default void deleteByPubURIIdx(IBusModelSchemaDefByPubURIIdxKey key) {
		deleteByPubURIIdx(key.getRequiredCTenantId(), key.getRequiredPublishURI());
	}

}
