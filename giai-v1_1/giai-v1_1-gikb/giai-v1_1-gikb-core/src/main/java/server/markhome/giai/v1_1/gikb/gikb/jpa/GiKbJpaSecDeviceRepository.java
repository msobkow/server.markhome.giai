// Description: Java 25 Spring JPA Repository for SecDevice

/*
 *	server.markhome.giai.GiKb
 *
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow
 *	
 *	server.markhome.giai.gikb - Guided Intelligence Architecture Implementation v1.1.42 GiKB - Guided Intelligence Knowledge Base
 *	
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow (mark.sobkow@gmail.com)
 *	
 *	Licensed under the GNU General Public License, Version 3.0 or later with classpath exception, or under a Commercial License
 *	purchased from Mark Stephen Sobkow by contacting him at mark.sobkow@gmail.com and negotiating terms to cover your legal
 *	requirements for your product and tool development plans, arrange payment using Canadian legal currency transfer facilities,
 *	and receive your customized Commercial License granting permission to extend and enhance the GNU GPL 3.0 or later licensed
 *	code base that comprises the Guided Intelligence Knowledge Base definition and implementation.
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

package server.markhome.giai.v1_1.gikb.gikb.jpa;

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
import server.markhome.giai.v1_1.gikb.gikb.*;

/**
 *	JpaRepository for the GiKbJpaSecDevice entities defined in server.markhome.giai.v1_1.gikb.gikb.jpa.
 *	The manufactured repositories try to provide a rich, do-it-all interface to the JPA data store, with both object and argument-cored implementations of the interface defined.
 */
@Transactional(readOnly = true)
public interface GiKbJpaSecDeviceRepository extends JpaRepository<GiKbJpaSecDevice, GiKbJpaSecDevicePKey> {

	@Transactional
	@Modifying
	GiKbJpaSecDevice save(GiKbJpaSecDevice obj);

	/**
	 *	Argument-cored get database instance for compatibility with the current MSS code factory code base.
	 *
	 *		@param requiredSecUserId
	 *		@param requiredDevName
	 *
	 *		@return The retrieved entity, usually from the JPA cache, or null if no such entity exists.
	 */
	@Query("select r from GiKbJpaSecDevice r where r.requiredContainerSecUser.requiredSecUserId = :secUserId and r.pkey.requiredDevName = :devName")
	GiKbJpaSecDevice get(@Param("secUserId") UUID requiredSecUserId,
		@Param("devName") String requiredDevName);

	/**
	 *	GiKbSecDevicePKey based read method for object-cored access.
	 *
	 *		@param key The key of the entity to be read.
	 *
	 *		@return The entity read, usually from the JPA cache, or null if no such entity exists.
	 */
	default GiKbJpaSecDevice get(IGiKbSecDevicePKey key) {
		return( get(key.getRequiredSecUserId(), key.getRequiredDevName()));
	}

	// GiKbJpaSecDevice specified index readers

	/**
	 *	Read an entity using the columns of the GiKbSecDeviceByNameIdxKey as arguments.
	 *
	 *		@param requiredSecUserId
	 *		@param requiredDevName
	 *
	 *		@return The found entity, typically from the JPA cache, or null if no such entity exists.
	 */
	@Query("select r from GiKbJpaSecDevice r where r.requiredContainerSecUser.requiredSecUserId = :secUserId and r.pkey.requiredDevName = :devName")
	GiKbJpaSecDevice findByNameIdx(@Param("secUserId") UUID requiredSecUserId,
		@Param("devName") String requiredDevName);

	/**
	 *	GiKbSecDeviceByNameIdxKey entity reader convenience method for object-cored access.
	 *
	 *		@param key The GiKbSecDeviceByNameIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity, typically from the JPA cache, or null if no such entity exists.
	 */
	default GiKbJpaSecDevice findByNameIdx(IGiKbSecDeviceByNameIdxKey key) {
		return( findByNameIdx(key.getRequiredSecUserId(), key.getRequiredDevName()));
	}

	/**
	 *	Read zero or more entities into a List using the columns of the GiKbSecDeviceByUserIdxKey as arguments.
	 *
	 *		@param requiredSecUserId
	 *
	 *		@return List&lt;GiKbJpaSecDevice&gt; of the found entities, typically from the JPA cache, or an empty list if no such entities exist.
	 */
	@Query("select r from GiKbJpaSecDevice r where r.requiredContainerSecUser.requiredSecUserId = :secUserId")
	List<GiKbJpaSecDevice> findByUserIdx(@Param("secUserId") UUID requiredSecUserId);

	/**
	 *	GiKbSecDeviceByUserIdxKey entity list reader convenience method for object-cored access.
	 *
	 *		@param key The GiKbSecDeviceByUserIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty, typically populated from the JPA cache.
	 */
	default List<GiKbJpaSecDevice> findByUserIdx(IGiKbSecDeviceByUserIdxKey key) {
		return( findByUserIdx(key.getRequiredSecUserId()));
	}

	// GiKbJpaSecDevice specified delete-by-index methods

	/**
	 *	Argument-cored lock database entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredSecUserId
	 *		@param requiredDevName
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	@Transactional
	@Lock(LockModeType.WRITE)
	@Query("select r from GiKbJpaSecDevice r where r.requiredContainerSecUser.requiredSecUserId = :secUserId and r.pkey.requiredDevName = :devName")
	GiKbJpaSecDevice lockByIdIdx(@Param("secUserId") UUID requiredSecUserId,
		@Param("devName") String requiredDevName);

	/**
	 *	GiKbSecDeviceByIdIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	default GiKbJpaSecDevice lockByIdIdx(IGiKbSecDevicePKey key) {
		return( lockByIdIdx(key.getRequiredSecUserId(), key.getRequiredDevName()));
	}

	/**
	 *	Argument-cored lock database entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredSecUserId
	 *		@param requiredDevName
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	@Transactional
	@Lock(LockModeType.WRITE)
	@Query("select r from GiKbJpaSecDevice r where r.requiredContainerSecUser.requiredSecUserId = :secUserId and r.pkey.requiredDevName = :devName")
	GiKbJpaSecDevice lockByNameIdx(@Param("secUserId") UUID requiredSecUserId,
		@Param("devName") String requiredDevName);

	/**
	 *	GiKbSecDeviceByNameIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	default GiKbJpaSecDevice lockByNameIdx(IGiKbSecDeviceByNameIdxKey key) {
		return( lockByNameIdx(key.getRequiredSecUserId(), key.getRequiredDevName()));
	}

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredSecUserId
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional
	@Lock(LockModeType.WRITE)
	@Query("select r from GiKbJpaSecDevice r where r.requiredContainerSecUser.requiredSecUserId = :secUserId")
	List<GiKbJpaSecDevice> lockByUserIdx(@Param("secUserId") UUID requiredSecUserId);

	/**
	 *	GiKbSecDeviceByUserIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	default List<GiKbJpaSecDevice> lockByUserIdx(IGiKbSecDeviceByUserIdxKey key) {
		return( lockByUserIdx(key.getRequiredSecUserId()));
	}

	// GiKbJpaSecDevice specified delete-by-index methods

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredSecUserId
	 *		@param requiredDevName
	 */
	@Transactional
	@Modifying
	@Query("delete from GiKbJpaSecDevice r where r.requiredContainerSecUser.requiredSecUserId = :secUserId and r.pkey.requiredDevName = :devName")
	void deleteByIdIdx(@Param("secUserId") UUID requiredSecUserId,
		@Param("devName") String requiredDevName);

	/**
	 *	GiKbSecDeviceByIdIdxKey based lock method for object-cored access.
	 *
	 *		@param key The GiKbSecDeviceByIdIdxKey of the entity to be locked.
	 */
	default void deleteByIdIdx(IGiKbSecDevicePKey key) {
		deleteByIdIdx(key.getRequiredSecUserId(), key.getRequiredDevName());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredSecUserId
	 *		@param requiredDevName
	 */
	@Transactional
	@Modifying
	@Query("delete from GiKbJpaSecDevice r where r.requiredContainerSecUser.requiredSecUserId = :secUserId and r.pkey.requiredDevName = :devName")
	void deleteByNameIdx(@Param("secUserId") UUID requiredSecUserId,
		@Param("devName") String requiredDevName);

	/**
	 *	GiKbSecDeviceByNameIdxKey based lock method for object-cored access.
	 *
	 *		@param key The GiKbSecDeviceByNameIdxKey of the entity to be locked.
	 */
	default void deleteByNameIdx(IGiKbSecDeviceByNameIdxKey key) {
		deleteByNameIdx(key.getRequiredSecUserId(), key.getRequiredDevName());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredSecUserId
	 */
	@Transactional
	@Modifying
	@Query("delete from GiKbJpaSecDevice r where r.requiredContainerSecUser.requiredSecUserId = :secUserId")
	void deleteByUserIdx(@Param("secUserId") UUID requiredSecUserId);

	/**
	 *	GiKbSecDeviceByUserIdxKey based lock method for object-cored access.
	 *
	 *		@param key The GiKbSecDeviceByUserIdxKey of the entity to be locked.
	 */
	default void deleteByUserIdx(IGiKbSecDeviceByUserIdxKey key) {
		deleteByUserIdx(key.getRequiredSecUserId());
	}

}
