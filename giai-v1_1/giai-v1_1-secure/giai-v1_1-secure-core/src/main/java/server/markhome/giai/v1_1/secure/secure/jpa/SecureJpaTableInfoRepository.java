// Description: Java 25 Spring JPA Repository for TableInfo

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
 *	JpaRepository for the SecureJpaTableInfo entities defined in server.markhome.giai.v1_1.secure.secure.jpa.
 *	The manufactured repositories try to provide a rich, do-it-all interface to the JPA data store, with both object and argument-cored implementations of the interface defined.
 */
@Transactional(readOnly = true)
public interface SecureJpaTableInfoRepository extends JpaRepository<SecureJpaTableInfo, $implCommaIJavaOptAtomType$> {

	@Transactional
	@Modifying
	SecureJpaTableInfo save(SecureJpaTableInfo obj);

	/**
	 *	Argument-cored get database instance for compatibility with the current MSS code factory code base.
	 *
	 *		@param requiredTableInfoId
	 *
	 *		@return The retrieved entity, usually from the JPA cache, or null if no such entity exists.
	 */
	@Query("select r from SecureJpaTableInfo r where r.requiredTableInfoId = :tableInfoId")
	SecureJpaTableInfo get(@Param("tableInfoId") int requiredTableInfoId);

	// SecureJpaTableInfo specified index readers

	/**
	 *	Read an entity using the columns of the SecureTableInfoByTableNameIdxKey as arguments.
	 *
	 *		@param requiredTableName
	 *
	 *		@return The found entity, typically from the JPA cache, or null if no such entity exists.
	 */
	@Query("select r from SecureJpaTableInfo r where r.requiredTableName = :tableName")
	SecureJpaTableInfo findByTableNameIdx(@Param("tableName") String requiredTableName);

	/**
	 *	SecureTableInfoByTableNameIdxKey entity reader convenience method for object-cored access.
	 *
	 *		@param key The SecureTableInfoByTableNameIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity, typically from the JPA cache, or null if no such entity exists.
	 */
	default SecureJpaTableInfo findByTableNameIdx(ISecureTableInfoByTableNameIdxKey key) {
		return( findByTableNameIdx(key.getRequiredTableName()));
	}

	/**
	 *	Read zero or more entities into a List using the columns of the SecureTableInfoBySuperNameIdxKey as arguments.
	 *
	 *		@param optionalSuperName
	 *
	 *		@return List&lt;SecureJpaTableInfo&gt; of the found entities, typically from the JPA cache, or an empty list if no such entities exist.
	 */
	@Query("select r from SecureJpaTableInfo r where r.optionalParentSuperRef.requiredTableName = :superName")
	List<SecureJpaTableInfo> findBySuperNameIdx(@Param("superName") String optionalSuperName);

	/**
	 *	SecureTableInfoBySuperNameIdxKey entity list reader convenience method for object-cored access.
	 *
	 *		@param key The SecureTableInfoBySuperNameIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty, typically populated from the JPA cache.
	 */
	default List<SecureJpaTableInfo> findBySuperNameIdx(ISecureTableInfoBySuperNameIdxKey key) {
		return( findBySuperNameIdx(key.getOptionalSuperName()));
	}

	/**
	 *	Read zero or more entities into a List using the columns of the SecureTableInfoBySchemaNameIdxKey as arguments.
	 *
	 *		@param requiredSchemaName
	 *
	 *		@return List&lt;SecureJpaTableInfo&gt; of the found entities, typically from the JPA cache, or an empty list if no such entities exist.
	 */
	@Query("select r from SecureJpaTableInfo r where r.requiredSchemaName = :schemaName")
	List<SecureJpaTableInfo> findBySchemaNameIdx(@Param("schemaName") String requiredSchemaName);

	/**
	 *	SecureTableInfoBySchemaNameIdxKey entity list reader convenience method for object-cored access.
	 *
	 *		@param key The SecureTableInfoBySchemaNameIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty, typically populated from the JPA cache.
	 */
	default List<SecureJpaTableInfo> findBySchemaNameIdx(ISecureTableInfoBySchemaNameIdxKey key) {
		return( findBySchemaNameIdx(key.getRequiredSchemaName()));
	}

	/**
	 *	Read an entity using the columns of the SecureTableInfoBySchemaBkCodeIdxKey as arguments.
	 *
	 *		@param requiredSchemaName
	 *		@param requiredBackingClassCode
	 *
	 *		@return The found entity, typically from the JPA cache, or null if no such entity exists.
	 */
	@Query("select r from SecureJpaTableInfo r where r.requiredSchemaName = :schemaName and r.requiredBackingClassCode = :backingClassCode")
	SecureJpaTableInfo findBySchemaBkCodeIdx(@Param("schemaName") String requiredSchemaName,
		@Param("backingClassCode") int requiredBackingClassCode);

	/**
	 *	SecureTableInfoBySchemaBkCodeIdxKey entity reader convenience method for object-cored access.
	 *
	 *		@param key The SecureTableInfoBySchemaBkCodeIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity, typically from the JPA cache, or null if no such entity exists.
	 */
	default SecureJpaTableInfo findBySchemaBkCodeIdx(ISecureTableInfoBySchemaBkCodeIdxKey key) {
		return( findBySchemaBkCodeIdx(key.getRequiredSchemaName(), key.getRequiredBackingClassCode()));
	}

	/**
	 *	Read an entity using the columns of the SecureTableInfoBySchemaRTCodeIdxKey as arguments.
	 *
	 *		@param requiredRuntimeClassCode
	 *
	 *		@return The found entity, typically from the JPA cache, or null if no such entity exists.
	 */
	@Query("select r from SecureJpaTableInfo r where r.requiredRuntimeClassCode = :runtimeClassCode")
	SecureJpaTableInfo findBySchemaRTCodeIdx(@Param("runtimeClassCode") int requiredRuntimeClassCode);

	/**
	 *	SecureTableInfoBySchemaRTCodeIdxKey entity reader convenience method for object-cored access.
	 *
	 *		@param key The SecureTableInfoBySchemaRTCodeIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity, typically from the JPA cache, or null if no such entity exists.
	 */
	default SecureJpaTableInfo findBySchemaRTCodeIdx(ISecureTableInfoBySchemaRTCodeIdxKey key) {
		return( findBySchemaRTCodeIdx(key.getRequiredRuntimeClassCode()));
	}

	// SecureJpaTableInfo specified delete-by-index methods

	/**
	 *	Argument-cored lock database entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredTableInfoId
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	@Transactional
	@Lock(LockModeType.WRITE)
	@Query("select r from SecureJpaTableInfo r where r.requiredTableInfoId = :tableInfoId")
	SecureJpaTableInfo lockByIdIdx(@Param("tableInfoId") int requiredTableInfoId);

	/**
	 *	Argument-cored lock database entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredTableName
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	@Transactional
	@Lock(LockModeType.WRITE)
	@Query("select r from SecureJpaTableInfo r where r.requiredTableName = :tableName")
	SecureJpaTableInfo lockByTableNameIdx(@Param("tableName") String requiredTableName);

	/**
	 *	SecureTableInfoByTableNameIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	default SecureJpaTableInfo lockByTableNameIdx(ISecureTableInfoByTableNameIdxKey key) {
		return( lockByTableNameIdx(key.getRequiredTableName()));
	}

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param optionalSuperName
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional
	@Lock(LockModeType.WRITE)
	@Query("select r from SecureJpaTableInfo r where r.optionalParentSuperRef.requiredTableName = :superName")
	List<SecureJpaTableInfo> lockBySuperNameIdx(@Param("superName") String optionalSuperName);

	/**
	 *	SecureTableInfoBySuperNameIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	default List<SecureJpaTableInfo> lockBySuperNameIdx(ISecureTableInfoBySuperNameIdxKey key) {
		return( lockBySuperNameIdx(key.getOptionalSuperName()));
	}

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredSchemaName
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional
	@Lock(LockModeType.WRITE)
	@Query("select r from SecureJpaTableInfo r where r.requiredSchemaName = :schemaName")
	List<SecureJpaTableInfo> lockBySchemaNameIdx(@Param("schemaName") String requiredSchemaName);

	/**
	 *	SecureTableInfoBySchemaNameIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	default List<SecureJpaTableInfo> lockBySchemaNameIdx(ISecureTableInfoBySchemaNameIdxKey key) {
		return( lockBySchemaNameIdx(key.getRequiredSchemaName()));
	}

	/**
	 *	Argument-cored lock database entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredSchemaName
	 *		@param requiredBackingClassCode
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	@Transactional
	@Lock(LockModeType.WRITE)
	@Query("select r from SecureJpaTableInfo r where r.requiredSchemaName = :schemaName and r.requiredBackingClassCode = :backingClassCode")
	SecureJpaTableInfo lockBySchemaBkCodeIdx(@Param("schemaName") String requiredSchemaName,
		@Param("backingClassCode") int requiredBackingClassCode);

	/**
	 *	SecureTableInfoBySchemaBkCodeIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	default SecureJpaTableInfo lockBySchemaBkCodeIdx(ISecureTableInfoBySchemaBkCodeIdxKey key) {
		return( lockBySchemaBkCodeIdx(key.getRequiredSchemaName(), key.getRequiredBackingClassCode()));
	}

	/**
	 *	Argument-cored lock database entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredRuntimeClassCode
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	@Transactional
	@Lock(LockModeType.WRITE)
	@Query("select r from SecureJpaTableInfo r where r.requiredRuntimeClassCode = :runtimeClassCode")
	SecureJpaTableInfo lockBySchemaRTCodeIdx(@Param("runtimeClassCode") int requiredRuntimeClassCode);

	/**
	 *	SecureTableInfoBySchemaRTCodeIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	default SecureJpaTableInfo lockBySchemaRTCodeIdx(ISecureTableInfoBySchemaRTCodeIdxKey key) {
		return( lockBySchemaRTCodeIdx(key.getRequiredRuntimeClassCode()));
	}

	// SecureJpaTableInfo specified delete-by-index methods

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredTableInfoId
	 */
	@Transactional
	@Modifying
	@Query("delete from SecureJpaTableInfo r where r.requiredTableInfoId = :tableInfoId")
	void deleteByIdIdx(@Param("tableInfoId") int requiredTableInfoId);

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredTableName
	 */
	@Transactional
	@Modifying
	@Query("delete from SecureJpaTableInfo r where r.requiredTableName = :tableName")
	void deleteByTableNameIdx(@Param("tableName") String requiredTableName);

	/**
	 *	SecureTableInfoByTableNameIdxKey based lock method for object-cored access.
	 *
	 *		@param key The SecureTableInfoByTableNameIdxKey of the entity to be locked.
	 */
	default void deleteByTableNameIdx(ISecureTableInfoByTableNameIdxKey key) {
		deleteByTableNameIdx(key.getRequiredTableName());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param optionalSuperName
	 */
	@Transactional
	@Modifying
	@Query("delete from SecureJpaTableInfo r where r.optionalParentSuperRef.requiredTableName = :superName")
	void deleteBySuperNameIdx(@Param("superName") String optionalSuperName);

	/**
	 *	SecureTableInfoBySuperNameIdxKey based lock method for object-cored access.
	 *
	 *		@param key The SecureTableInfoBySuperNameIdxKey of the entity to be locked.
	 */
	default void deleteBySuperNameIdx(ISecureTableInfoBySuperNameIdxKey key) {
		deleteBySuperNameIdx(key.getOptionalSuperName());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredSchemaName
	 */
	@Transactional
	@Modifying
	@Query("delete from SecureJpaTableInfo r where r.requiredSchemaName = :schemaName")
	void deleteBySchemaNameIdx(@Param("schemaName") String requiredSchemaName);

	/**
	 *	SecureTableInfoBySchemaNameIdxKey based lock method for object-cored access.
	 *
	 *		@param key The SecureTableInfoBySchemaNameIdxKey of the entity to be locked.
	 */
	default void deleteBySchemaNameIdx(ISecureTableInfoBySchemaNameIdxKey key) {
		deleteBySchemaNameIdx(key.getRequiredSchemaName());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredSchemaName
	 *		@param requiredBackingClassCode
	 */
	@Transactional
	@Modifying
	@Query("delete from SecureJpaTableInfo r where r.requiredSchemaName = :schemaName and r.requiredBackingClassCode = :backingClassCode")
	void deleteBySchemaBkCodeIdx(@Param("schemaName") String requiredSchemaName,
		@Param("backingClassCode") int requiredBackingClassCode);

	/**
	 *	SecureTableInfoBySchemaBkCodeIdxKey based lock method for object-cored access.
	 *
	 *		@param key The SecureTableInfoBySchemaBkCodeIdxKey of the entity to be locked.
	 */
	default void deleteBySchemaBkCodeIdx(ISecureTableInfoBySchemaBkCodeIdxKey key) {
		deleteBySchemaBkCodeIdx(key.getRequiredSchemaName(), key.getRequiredBackingClassCode());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredRuntimeClassCode
	 */
	@Transactional
	@Modifying
	@Query("delete from SecureJpaTableInfo r where r.requiredRuntimeClassCode = :runtimeClassCode")
	void deleteBySchemaRTCodeIdx(@Param("runtimeClassCode") int requiredRuntimeClassCode);

	/**
	 *	SecureTableInfoBySchemaRTCodeIdxKey based lock method for object-cored access.
	 *
	 *		@param key The SecureTableInfoBySchemaRTCodeIdxKey of the entity to be locked.
	 */
	default void deleteBySchemaRTCodeIdx(ISecureTableInfoBySchemaRTCodeIdxKey key) {
		deleteBySchemaRTCodeIdx(key.getRequiredRuntimeClassCode());
	}

}
