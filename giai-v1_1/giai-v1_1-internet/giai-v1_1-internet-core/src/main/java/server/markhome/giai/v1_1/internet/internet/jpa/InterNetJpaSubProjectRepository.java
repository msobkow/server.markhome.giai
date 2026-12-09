// Description: Java 25 Spring JPA Repository for SubProject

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
 *	JpaRepository for the InterNetJpaSubProject entities defined in server.markhome.giai.v1_1.internet.internet.jpa.
 *	The manufactured repositories try to provide a rich, do-it-all interface to the JPA data store, with both object and argument-cored implementations of the interface defined.
 */
@Transactional(readOnly = true)
public interface InterNetJpaSubProjectRepository extends JpaRepository<InterNetJpaSubProject, $implCommaIJavaOptAtomType$> {

	@Transactional
	@Modifying
	InterNetJpaSubProject save(InterNetJpaSubProject obj);

	/**
	 *	Argument-cored get database instance for compatibility with the current MSS code factory code base.
	 *
	 *		@param requiredId
	 *
	 *		@return The retrieved entity, usually from the JPA cache, or null if no such entity exists.
	 */
	@Query("select r from InterNetJpaSubProject r where r.requiredId = :id")
	InterNetJpaSubProject get(@Param("id") ICFKeyHash384 requiredId);

	// InterNetJpaSubProject specified index readers

	/**
	 *	Read zero or more entities into a List using the columns of the InterNetSubProjectByTenantIdxKey as arguments.
	 *
	 *		@param requiredTenantId
	 *
	 *		@return List&lt;InterNetJpaSubProject&gt; of the found entities, typically from the JPA cache, or an empty list if no such entities exist.
	 */
	@Query("select r from InterNetJpaSubProject r where r.requiredTenantId = :tenantId")
	List<InterNetJpaSubProject> findByTenantIdx(@Param("tenantId") ICFKeyHash384 requiredTenantId);

	/**
	 *	InterNetSubProjectByTenantIdxKey entity list reader convenience method for object-cored access.
	 *
	 *		@param key The InterNetSubProjectByTenantIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty, typically populated from the JPA cache.
	 */
	default List<InterNetJpaSubProject> findByTenantIdx(IInterNetSubProjectByTenantIdxKey key) {
		return( findByTenantIdx(key.getRequiredTenantId()));
	}

	/**
	 *	Read zero or more entities into a List using the columns of the InterNetSubProjectByTopProjectIdxKey as arguments.
	 *
	 *		@param requiredTopProjectId
	 *
	 *		@return List&lt;InterNetJpaSubProject&gt; of the found entities, typically from the JPA cache, or an empty list if no such entities exist.
	 */
	@Query("select r from InterNetJpaSubProject r where r.requiredContainerParentTPrj.requiredId = :topProjectId")
	List<InterNetJpaSubProject> findByTopProjectIdx(@Param("topProjectId") ICFKeyHash384 requiredTopProjectId);

	/**
	 *	InterNetSubProjectByTopProjectIdxKey entity list reader convenience method for object-cored access.
	 *
	 *		@param key The InterNetSubProjectByTopProjectIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty, typically populated from the JPA cache.
	 */
	default List<InterNetJpaSubProject> findByTopProjectIdx(IInterNetSubProjectByTopProjectIdxKey key) {
		return( findByTopProjectIdx(key.getRequiredTopProjectId()));
	}

	/**
	 *	Read an entity using the columns of the InterNetSubProjectByNameIdxKey as arguments.
	 *
	 *		@param requiredTopProjectId
	 *		@param requiredName
	 *
	 *		@return The found entity, typically from the JPA cache, or null if no such entity exists.
	 */
	@Query("select r from InterNetJpaSubProject r where r.requiredContainerParentTPrj.requiredId = :topProjectId and r.requiredName = :name")
	InterNetJpaSubProject findByNameIdx(@Param("topProjectId") ICFKeyHash384 requiredTopProjectId,
		@Param("name") String requiredName);

	/**
	 *	InterNetSubProjectByNameIdxKey entity reader convenience method for object-cored access.
	 *
	 *		@param key The InterNetSubProjectByNameIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity, typically from the JPA cache, or null if no such entity exists.
	 */
	default InterNetJpaSubProject findByNameIdx(IInterNetSubProjectByNameIdxKey key) {
		return( findByNameIdx(key.getRequiredTopProjectId(), key.getRequiredName()));
	}

	// InterNetJpaSubProject specified delete-by-index methods

	/**
	 *	Argument-cored lock database entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredId
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	@Transactional
	@Lock(LockModeType.WRITE)
	@Query("select r from InterNetJpaSubProject r where r.requiredId = :id")
	InterNetJpaSubProject lockByIdIdx(@Param("id") ICFKeyHash384 requiredId);

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredTenantId
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional
	@Lock(LockModeType.WRITE)
	@Query("select r from InterNetJpaSubProject r where r.requiredTenantId = :tenantId")
	List<InterNetJpaSubProject> lockByTenantIdx(@Param("tenantId") ICFKeyHash384 requiredTenantId);

	/**
	 *	InterNetSubProjectByTenantIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	default List<InterNetJpaSubProject> lockByTenantIdx(IInterNetSubProjectByTenantIdxKey key) {
		return( lockByTenantIdx(key.getRequiredTenantId()));
	}

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredTopProjectId
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional
	@Lock(LockModeType.WRITE)
	@Query("select r from InterNetJpaSubProject r where r.requiredContainerParentTPrj.requiredId = :topProjectId")
	List<InterNetJpaSubProject> lockByTopProjectIdx(@Param("topProjectId") ICFKeyHash384 requiredTopProjectId);

	/**
	 *	InterNetSubProjectByTopProjectIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	default List<InterNetJpaSubProject> lockByTopProjectIdx(IInterNetSubProjectByTopProjectIdxKey key) {
		return( lockByTopProjectIdx(key.getRequiredTopProjectId()));
	}

	/**
	 *	Argument-cored lock database entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredTopProjectId
	 *		@param requiredName
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	@Transactional
	@Lock(LockModeType.WRITE)
	@Query("select r from InterNetJpaSubProject r where r.requiredContainerParentTPrj.requiredId = :topProjectId and r.requiredName = :name")
	InterNetJpaSubProject lockByNameIdx(@Param("topProjectId") ICFKeyHash384 requiredTopProjectId,
		@Param("name") String requiredName);

	/**
	 *	InterNetSubProjectByNameIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	default InterNetJpaSubProject lockByNameIdx(IInterNetSubProjectByNameIdxKey key) {
		return( lockByNameIdx(key.getRequiredTopProjectId(), key.getRequiredName()));
	}

	// InterNetJpaSubProject specified delete-by-index methods

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredId
	 */
	@Transactional
	@Modifying
	@Query("delete from InterNetJpaSubProject r where r.requiredId = :id")
	void deleteByIdIdx(@Param("id") ICFKeyHash384 requiredId);

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredTenantId
	 */
	@Transactional
	@Modifying
	@Query("delete from InterNetJpaSubProject r where r.requiredTenantId = :tenantId")
	void deleteByTenantIdx(@Param("tenantId") ICFKeyHash384 requiredTenantId);

	/**
	 *	InterNetSubProjectByTenantIdxKey based lock method for object-cored access.
	 *
	 *		@param key The InterNetSubProjectByTenantIdxKey of the entity to be locked.
	 */
	default void deleteByTenantIdx(IInterNetSubProjectByTenantIdxKey key) {
		deleteByTenantIdx(key.getRequiredTenantId());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredTopProjectId
	 */
	@Transactional
	@Modifying
	@Query("delete from InterNetJpaSubProject r where r.requiredContainerParentTPrj.requiredId = :topProjectId")
	void deleteByTopProjectIdx(@Param("topProjectId") ICFKeyHash384 requiredTopProjectId);

	/**
	 *	InterNetSubProjectByTopProjectIdxKey based lock method for object-cored access.
	 *
	 *		@param key The InterNetSubProjectByTopProjectIdxKey of the entity to be locked.
	 */
	default void deleteByTopProjectIdx(IInterNetSubProjectByTopProjectIdxKey key) {
		deleteByTopProjectIdx(key.getRequiredTopProjectId());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredTopProjectId
	 *		@param requiredName
	 */
	@Transactional
	@Modifying
	@Query("delete from InterNetJpaSubProject r where r.requiredContainerParentTPrj.requiredId = :topProjectId and r.requiredName = :name")
	void deleteByNameIdx(@Param("topProjectId") ICFKeyHash384 requiredTopProjectId,
		@Param("name") String requiredName);

	/**
	 *	InterNetSubProjectByNameIdxKey based lock method for object-cored access.
	 *
	 *		@param key The InterNetSubProjectByNameIdxKey of the entity to be locked.
	 */
	default void deleteByNameIdx(IInterNetSubProjectByNameIdxKey key) {
		deleteByNameIdx(key.getRequiredTopProjectId(), key.getRequiredName());
	}

}
