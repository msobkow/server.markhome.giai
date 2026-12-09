// Description: Java 25 Spring JPA Repository for MinorVersion

/*
 *	com.tournamenthouse.mms.MovMemSys
 *
 *	Copyright (c) 2021-2027 Robert Pomedli rpomedli@tournamenthouse.com
 *	
 *	Tournamenthouse International Movement Memory System (MMS) 1.1
 *	
 *	This file and related directories are part of The Tournamenthouse International
 *	Movement Memory System, Version 1.1.
 *	
 *	This file and related directories consist of proprietary software copyright
 *	and owned by Robert Pomedli of Tournamenthouse.com headquartered in Orleans,
 *	Ontario, Canada, and produced in accordance with Canadian Legal requirements.
 *	
 *	All rights reserved. You may not possess, review, reference, or use this
 *	file or the subdirectories below unless authorized in writing by Robert Pomedli.
 *	
 *	Unless required by applicable law or agreed to in writing, software
 *	distributed under the License is distributed on an "AS IS" BASIS,
 *	WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied,
 *	unless required by the Canadian Legal System or international Treaties that
 *	Canada has signed on to.
 *	
 *	See the License for the specific language governing permissions and
 *	limitations under the License.
 *	
 *	This project incorporates and requires the giai-core 1.1 services from Mark
 *	Stephen Sobkow's projects:
 *	
 *		git clone git://github.com/msobkow/server.markhome.giai.giai-core.git
 *	
 *	Tournamenthouse International and Robert Pomedli are granted a Commercial Distribution
 *	License for giai-core by Mark Stephen Sobkow effective 2026-12-01T00:00:00Z as described
 *	by the sample license included with this project source, allowing them to distribute
 *	modified versions of the giai-core source code if they so require.
 *	
 */

package server.markhome.giai.v1_1.internet.internet.jpa;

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
import server.markhome.giai.v1_1.internet.internet.*;

/**
 *	JpaRepository for the InterNetJpaMinorVersion entities defined in server.markhome.giai.v1_1.internet.internet.jpa.
 *	The manufactured repositories try to provide a rich, do-it-all interface to the JPA data store, with both object and argument-cored implementations of the interface defined.
 */
@Transactional(readOnly = true)
public interface InterNetJpaMinorVersionRepository extends JpaRepository<InterNetJpaMinorVersion, $implCommaIJavaOptAtomType$> {

	@Transactional
	@Modifying
	InterNetJpaMinorVersion save(InterNetJpaMinorVersion obj);

	/**
	 *	Argument-cored get database instance for compatibility with the current MSS code factory code base.
	 *
	 *		@param requiredId
	 *
	 *		@return The retrieved entity, usually from the JPA cache, or null if no such entity exists.
	 */
	@Query("select r from InterNetJpaMinorVersion r where r.requiredId = :id")
	InterNetJpaMinorVersion get(@Param("id") ICFKeyHash384 requiredId);

	// InterNetJpaMinorVersion specified index readers

	/**
	 *	Read zero or more entities into a List using the columns of the InterNetMinorVersionByTenantIdxKey as arguments.
	 *
	 *		@param requiredTenantId
	 *
	 *		@return List&lt;InterNetJpaMinorVersion&gt; of the found entities, typically from the JPA cache, or an empty list if no such entities exist.
	 */
	@Query("select r from InterNetJpaMinorVersion r where r.requiredTenantId = :tenantId")
	List<InterNetJpaMinorVersion> findByTenantIdx(@Param("tenantId") ICFKeyHash384 requiredTenantId);

	/**
	 *	InterNetMinorVersionByTenantIdxKey entity list reader convenience method for object-cored access.
	 *
	 *		@param key The InterNetMinorVersionByTenantIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty, typically populated from the JPA cache.
	 */
	default List<InterNetJpaMinorVersion> findByTenantIdx(IInterNetMinorVersionByTenantIdxKey key) {
		return( findByTenantIdx(key.getRequiredTenantId()));
	}

	/**
	 *	Read zero or more entities into a List using the columns of the InterNetMinorVersionByMajorVerIdxKey as arguments.
	 *
	 *		@param requiredMajorVersionId
	 *
	 *		@return List&lt;InterNetJpaMinorVersion&gt; of the found entities, typically from the JPA cache, or an empty list if no such entities exist.
	 */
	@Query("select r from InterNetJpaMinorVersion r where r.requiredContainerParentMajVer.requiredId = :majorVersionId")
	List<InterNetJpaMinorVersion> findByMajorVerIdx(@Param("majorVersionId") ICFKeyHash384 requiredMajorVersionId);

	/**
	 *	InterNetMinorVersionByMajorVerIdxKey entity list reader convenience method for object-cored access.
	 *
	 *		@param key The InterNetMinorVersionByMajorVerIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty, typically populated from the JPA cache.
	 */
	default List<InterNetJpaMinorVersion> findByMajorVerIdx(IInterNetMinorVersionByMajorVerIdxKey key) {
		return( findByMajorVerIdx(key.getRequiredMajorVersionId()));
	}

	/**
	 *	Read an entity using the columns of the InterNetMinorVersionByNameIdxKey as arguments.
	 *
	 *		@param requiredMajorVersionId
	 *		@param requiredName
	 *
	 *		@return The found entity, typically from the JPA cache, or null if no such entity exists.
	 */
	@Query("select r from InterNetJpaMinorVersion r where r.requiredContainerParentMajVer.requiredId = :majorVersionId and r.requiredName = :name")
	InterNetJpaMinorVersion findByNameIdx(@Param("majorVersionId") ICFKeyHash384 requiredMajorVersionId,
		@Param("name") String requiredName);

	/**
	 *	InterNetMinorVersionByNameIdxKey entity reader convenience method for object-cored access.
	 *
	 *		@param key The InterNetMinorVersionByNameIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity, typically from the JPA cache, or null if no such entity exists.
	 */
	default InterNetJpaMinorVersion findByNameIdx(IInterNetMinorVersionByNameIdxKey key) {
		return( findByNameIdx(key.getRequiredMajorVersionId(), key.getRequiredName()));
	}

	// InterNetJpaMinorVersion specified delete-by-index methods

	/**
	 *	Argument-cored lock database entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredId
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	@Transactional
	@Lock(LockModeType.WRITE)
	@Query("select r from InterNetJpaMinorVersion r where r.requiredId = :id")
	InterNetJpaMinorVersion lockByIdIdx(@Param("id") ICFKeyHash384 requiredId);

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredTenantId
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional
	@Lock(LockModeType.WRITE)
	@Query("select r from InterNetJpaMinorVersion r where r.requiredTenantId = :tenantId")
	List<InterNetJpaMinorVersion> lockByTenantIdx(@Param("tenantId") ICFKeyHash384 requiredTenantId);

	/**
	 *	InterNetMinorVersionByTenantIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	default List<InterNetJpaMinorVersion> lockByTenantIdx(IInterNetMinorVersionByTenantIdxKey key) {
		return( lockByTenantIdx(key.getRequiredTenantId()));
	}

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredMajorVersionId
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional
	@Lock(LockModeType.WRITE)
	@Query("select r from InterNetJpaMinorVersion r where r.requiredContainerParentMajVer.requiredId = :majorVersionId")
	List<InterNetJpaMinorVersion> lockByMajorVerIdx(@Param("majorVersionId") ICFKeyHash384 requiredMajorVersionId);

	/**
	 *	InterNetMinorVersionByMajorVerIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	default List<InterNetJpaMinorVersion> lockByMajorVerIdx(IInterNetMinorVersionByMajorVerIdxKey key) {
		return( lockByMajorVerIdx(key.getRequiredMajorVersionId()));
	}

	/**
	 *	Argument-cored lock database entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredMajorVersionId
	 *		@param requiredName
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	@Transactional
	@Lock(LockModeType.WRITE)
	@Query("select r from InterNetJpaMinorVersion r where r.requiredContainerParentMajVer.requiredId = :majorVersionId and r.requiredName = :name")
	InterNetJpaMinorVersion lockByNameIdx(@Param("majorVersionId") ICFKeyHash384 requiredMajorVersionId,
		@Param("name") String requiredName);

	/**
	 *	InterNetMinorVersionByNameIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	default InterNetJpaMinorVersion lockByNameIdx(IInterNetMinorVersionByNameIdxKey key) {
		return( lockByNameIdx(key.getRequiredMajorVersionId(), key.getRequiredName()));
	}

	// InterNetJpaMinorVersion specified delete-by-index methods

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredId
	 */
	@Transactional
	@Modifying
	@Query("delete from InterNetJpaMinorVersion r where r.requiredId = :id")
	void deleteByIdIdx(@Param("id") ICFKeyHash384 requiredId);

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredTenantId
	 */
	@Transactional
	@Modifying
	@Query("delete from InterNetJpaMinorVersion r where r.requiredTenantId = :tenantId")
	void deleteByTenantIdx(@Param("tenantId") ICFKeyHash384 requiredTenantId);

	/**
	 *	InterNetMinorVersionByTenantIdxKey based lock method for object-cored access.
	 *
	 *		@param key The InterNetMinorVersionByTenantIdxKey of the entity to be locked.
	 */
	default void deleteByTenantIdx(IInterNetMinorVersionByTenantIdxKey key) {
		deleteByTenantIdx(key.getRequiredTenantId());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredMajorVersionId
	 */
	@Transactional
	@Modifying
	@Query("delete from InterNetJpaMinorVersion r where r.requiredContainerParentMajVer.requiredId = :majorVersionId")
	void deleteByMajorVerIdx(@Param("majorVersionId") ICFKeyHash384 requiredMajorVersionId);

	/**
	 *	InterNetMinorVersionByMajorVerIdxKey based lock method for object-cored access.
	 *
	 *		@param key The InterNetMinorVersionByMajorVerIdxKey of the entity to be locked.
	 */
	default void deleteByMajorVerIdx(IInterNetMinorVersionByMajorVerIdxKey key) {
		deleteByMajorVerIdx(key.getRequiredMajorVersionId());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredMajorVersionId
	 *		@param requiredName
	 */
	@Transactional
	@Modifying
	@Query("delete from InterNetJpaMinorVersion r where r.requiredContainerParentMajVer.requiredId = :majorVersionId and r.requiredName = :name")
	void deleteByNameIdx(@Param("majorVersionId") ICFKeyHash384 requiredMajorVersionId,
		@Param("name") String requiredName);

	/**
	 *	InterNetMinorVersionByNameIdxKey based lock method for object-cored access.
	 *
	 *		@param key The InterNetMinorVersionByNameIdxKey of the entity to be locked.
	 */
	default void deleteByNameIdx(IInterNetMinorVersionByNameIdxKey key) {
		deleteByNameIdx(key.getRequiredMajorVersionId(), key.getRequiredName());
	}

}
