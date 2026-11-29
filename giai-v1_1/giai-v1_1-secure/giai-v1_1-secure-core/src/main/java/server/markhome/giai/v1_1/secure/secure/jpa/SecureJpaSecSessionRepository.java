// Description: Java 25 Spring JPA Repository for SecSession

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

package server.markhome.giai.v1_1.secure.secure.jpa;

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
import server.markhome.giai.v1_1.secure.secure.*;

/**
 *	JpaRepository for the SecureJpaSecSession entities defined in server.markhome.giai.v1_1.secure.secure.jpa.
 *	The manufactured repositories try to provide a rich, do-it-all interface to the JPA data store, with both object and argument-cored implementations of the interface defined.
 */
@Transactional(readOnly = true)
public interface SecureJpaSecSessionRepository extends JpaRepository<SecureJpaSecSession, $implCommaIJavaOptAtomType$> {

	@Transactional
	@Modifying
	SecureJpaSecSession save(SecureJpaSecSession obj);

	/**
	 *	Argument-cored get database instance for compatibility with the current MSS code factory code base.
	 *
	 *		@param requiredSecSessionId
	 *
	 *		@return The retrieved entity, usually from the JPA cache, or null if no such entity exists.
	 */
	@Query("select r from SecureJpaSecSession r where r.requiredSecSessionId = :secSessionId")
	SecureJpaSecSession get(@Param("secSessionId") ICFKeyHash256 requiredSecSessionId);

	// SecureJpaSecSession specified index readers

	/**
	 *	Read zero or more entities into a List using the columns of the SecureSecSessionBySecUserIdxKey as arguments.
	 *
	 *		@param requiredSecUserId
	 *
	 *		@return List&lt;SecureJpaSecSession&gt; of the found entities, typically from the JPA cache, or an empty list if no such entities exist.
	 */
	@Query("select r from SecureJpaSecSession r where r.requiredContainerSecUser.requiredSecUserId = :secUserId")
	List<SecureJpaSecSession> findBySecUserIdx(@Param("secUserId") ICFKeyHash256 requiredSecUserId);

	/**
	 *	SecureSecSessionBySecUserIdxKey entity list reader convenience method for object-cored access.
	 *
	 *		@param key The SecureSecSessionBySecUserIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty, typically populated from the JPA cache.
	 */
	default List<SecureJpaSecSession> findBySecUserIdx(ISecureSecSessionBySecUserIdxKey key) {
		return( findBySecUserIdx(key.getRequiredSecUserId()));
	}

	/**
	 *	Read an entity using the columns of the SecureSecSessionByStartIdxKey as arguments.
	 *
	 *		@param requiredSecUserId
	 *		@param requiredStart
	 *
	 *		@return The found entity, typically from the JPA cache, or null if no such entity exists.
	 */
	@Query("select r from SecureJpaSecSession r where r.requiredContainerSecUser.requiredSecUserId = :secUserId and r.requiredStart = :start")
	SecureJpaSecSession findByStartIdx(@Param("secUserId") ICFKeyHash256 requiredSecUserId,
		@Param("start") LocalDateTime requiredStart);

	/**
	 *	SecureSecSessionByStartIdxKey entity reader convenience method for object-cored access.
	 *
	 *		@param key The SecureSecSessionByStartIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity, typically from the JPA cache, or null if no such entity exists.
	 */
	default SecureJpaSecSession findByStartIdx(ISecureSecSessionByStartIdxKey key) {
		return( findByStartIdx(key.getRequiredSecUserId(), key.getRequiredStart()));
	}

	/**
	 *	Read zero or more entities into a List using the columns of the SecureSecSessionByFinishIdxKey as arguments.
	 *
	 *		@param requiredSecUserId
	 *		@param optionalFinish
	 *
	 *		@return List&lt;SecureJpaSecSession&gt; of the found entities, typically from the JPA cache, or an empty list if no such entities exist.
	 */
	@Query("select r from SecureJpaSecSession r where r.requiredContainerSecUser.requiredSecUserId = :secUserId and r.optionalFinish = :finish")
	List<SecureJpaSecSession> findByFinishIdx(@Param("secUserId") ICFKeyHash256 requiredSecUserId,
		@Param("finish") LocalDateTime optionalFinish);

	/**
	 *	SecureSecSessionByFinishIdxKey entity list reader convenience method for object-cored access.
	 *
	 *		@param key The SecureSecSessionByFinishIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty, typically populated from the JPA cache.
	 */
	default List<SecureJpaSecSession> findByFinishIdx(ISecureSecSessionByFinishIdxKey key) {
		return( findByFinishIdx(key.getRequiredSecUserId(), key.getOptionalFinish()));
	}

	/**
	 *	Read zero or more entities into a List using the columns of the SecureSecSessionBySecProxyIdxKey as arguments.
	 *
	 *		@param optionalSecProxyId
	 *
	 *		@return List&lt;SecureJpaSecSession&gt; of the found entities, typically from the JPA cache, or an empty list if no such entities exist.
	 */
	@Query("select r from SecureJpaSecSession r where r.requiredParentSecProxy.requiredSecUserId = :secProxyId")
	List<SecureJpaSecSession> findBySecProxyIdx(@Param("secProxyId") ICFKeyHash256 optionalSecProxyId);

	/**
	 *	SecureSecSessionBySecProxyIdxKey entity list reader convenience method for object-cored access.
	 *
	 *		@param key The SecureSecSessionBySecProxyIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty, typically populated from the JPA cache.
	 */
	default List<SecureJpaSecSession> findBySecProxyIdx(ISecureSecSessionBySecProxyIdxKey key) {
		return( findBySecProxyIdx(key.getOptionalSecProxyId()));
	}

	// SecureJpaSecSession specified delete-by-index methods

	/**
	 *	Argument-cored lock database entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredSecSessionId
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	@Transactional
	@Lock(LockModeType.WRITE)
	@Query("select r from SecureJpaSecSession r where r.requiredSecSessionId = :secSessionId")
	SecureJpaSecSession lockByIdIdx(@Param("secSessionId") ICFKeyHash256 requiredSecSessionId);

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredSecUserId
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional
	@Lock(LockModeType.WRITE)
	@Query("select r from SecureJpaSecSession r where r.requiredContainerSecUser.requiredSecUserId = :secUserId")
	List<SecureJpaSecSession> lockBySecUserIdx(@Param("secUserId") ICFKeyHash256 requiredSecUserId);

	/**
	 *	SecureSecSessionBySecUserIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	default List<SecureJpaSecSession> lockBySecUserIdx(ISecureSecSessionBySecUserIdxKey key) {
		return( lockBySecUserIdx(key.getRequiredSecUserId()));
	}

	/**
	 *	Argument-cored lock database entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredSecUserId
	 *		@param requiredStart
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	@Transactional
	@Lock(LockModeType.WRITE)
	@Query("select r from SecureJpaSecSession r where r.requiredContainerSecUser.requiredSecUserId = :secUserId and r.requiredStart = :start")
	SecureJpaSecSession lockByStartIdx(@Param("secUserId") ICFKeyHash256 requiredSecUserId,
		@Param("start") LocalDateTime requiredStart);

	/**
	 *	SecureSecSessionByStartIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	default SecureJpaSecSession lockByStartIdx(ISecureSecSessionByStartIdxKey key) {
		return( lockByStartIdx(key.getRequiredSecUserId(), key.getRequiredStart()));
	}

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredSecUserId
	 *		@param optionalFinish
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional
	@Lock(LockModeType.WRITE)
	@Query("select r from SecureJpaSecSession r where r.requiredContainerSecUser.requiredSecUserId = :secUserId and r.optionalFinish = :finish")
	List<SecureJpaSecSession> lockByFinishIdx(@Param("secUserId") ICFKeyHash256 requiredSecUserId,
		@Param("finish") LocalDateTime optionalFinish);

	/**
	 *	SecureSecSessionByFinishIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	default List<SecureJpaSecSession> lockByFinishIdx(ISecureSecSessionByFinishIdxKey key) {
		return( lockByFinishIdx(key.getRequiredSecUserId(), key.getOptionalFinish()));
	}

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param optionalSecProxyId
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional
	@Lock(LockModeType.WRITE)
	@Query("select r from SecureJpaSecSession r where r.requiredParentSecProxy.requiredSecUserId = :secProxyId")
	List<SecureJpaSecSession> lockBySecProxyIdx(@Param("secProxyId") ICFKeyHash256 optionalSecProxyId);

	/**
	 *	SecureSecSessionBySecProxyIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	default List<SecureJpaSecSession> lockBySecProxyIdx(ISecureSecSessionBySecProxyIdxKey key) {
		return( lockBySecProxyIdx(key.getOptionalSecProxyId()));
	}

	// SecureJpaSecSession specified delete-by-index methods

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredSecSessionId
	 */
	@Transactional
	@Modifying
	@Query("delete from SecureJpaSecSession r where r.requiredSecSessionId = :secSessionId")
	void deleteByIdIdx(@Param("secSessionId") ICFKeyHash256 requiredSecSessionId);

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredSecUserId
	 */
	@Transactional
	@Modifying
	@Query("delete from SecureJpaSecSession r where r.requiredContainerSecUser.requiredSecUserId = :secUserId")
	void deleteBySecUserIdx(@Param("secUserId") ICFKeyHash256 requiredSecUserId);

	/**
	 *	SecureSecSessionBySecUserIdxKey based lock method for object-cored access.
	 *
	 *		@param key The SecureSecSessionBySecUserIdxKey of the entity to be locked.
	 */
	default void deleteBySecUserIdx(ISecureSecSessionBySecUserIdxKey key) {
		deleteBySecUserIdx(key.getRequiredSecUserId());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredSecUserId
	 *		@param requiredStart
	 */
	@Transactional
	@Modifying
	@Query("delete from SecureJpaSecSession r where r.requiredContainerSecUser.requiredSecUserId = :secUserId and r.requiredStart = :start")
	void deleteByStartIdx(@Param("secUserId") ICFKeyHash256 requiredSecUserId,
		@Param("start") LocalDateTime requiredStart);

	/**
	 *	SecureSecSessionByStartIdxKey based lock method for object-cored access.
	 *
	 *		@param key The SecureSecSessionByStartIdxKey of the entity to be locked.
	 */
	default void deleteByStartIdx(ISecureSecSessionByStartIdxKey key) {
		deleteByStartIdx(key.getRequiredSecUserId(), key.getRequiredStart());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredSecUserId
	 *		@param optionalFinish
	 */
	@Transactional
	@Modifying
	@Query("delete from SecureJpaSecSession r where r.requiredContainerSecUser.requiredSecUserId = :secUserId and r.optionalFinish = :finish")
	void deleteByFinishIdx(@Param("secUserId") ICFKeyHash256 requiredSecUserId,
		@Param("finish") LocalDateTime optionalFinish);

	/**
	 *	SecureSecSessionByFinishIdxKey based lock method for object-cored access.
	 *
	 *		@param key The SecureSecSessionByFinishIdxKey of the entity to be locked.
	 */
	default void deleteByFinishIdx(ISecureSecSessionByFinishIdxKey key) {
		deleteByFinishIdx(key.getRequiredSecUserId(), key.getOptionalFinish());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param optionalSecProxyId
	 */
	@Transactional
	@Modifying
	@Query("delete from SecureJpaSecSession r where r.requiredParentSecProxy.requiredSecUserId = :secProxyId")
	void deleteBySecProxyIdx(@Param("secProxyId") ICFKeyHash256 optionalSecProxyId);

	/**
	 *	SecureSecSessionBySecProxyIdxKey based lock method for object-cored access.
	 *
	 *		@param key The SecureSecSessionBySecProxyIdxKey of the entity to be locked.
	 */
	default void deleteBySecProxyIdx(ISecureSecSessionBySecProxyIdxKey key) {
		deleteBySecProxyIdx(key.getOptionalSecProxyId());
	}

}
