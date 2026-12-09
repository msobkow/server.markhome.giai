// Description: Java 25 Spring JPA Repository for TopProject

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
 *	JpaRepository for the InterNetJpaTopProject entities defined in server.markhome.giai.v1_1.internet.internet.jpa.
 *	The manufactured repositories try to provide a rich, do-it-all interface to the JPA data store, with both object and argument-cored implementations of the interface defined.
 */
@Transactional(readOnly = true)
public interface InterNetJpaTopProjectRepository extends JpaRepository<InterNetJpaTopProject, $implCommaIJavaOptAtomType$> {

	@Transactional
	@Modifying
	InterNetJpaTopProject save(InterNetJpaTopProject obj);

	/**
	 *	Argument-cored get database instance for compatibility with the current MSS code factory code base.
	 *
	 *		@param requiredId
	 *
	 *		@return The retrieved entity, usually from the JPA cache, or null if no such entity exists.
	 */
	@Query("select r from InterNetJpaTopProject r where r.requiredId = :id")
	InterNetJpaTopProject get(@Param("id") ICFKeyHash384 requiredId);

	// InterNetJpaTopProject specified index readers

	/**
	 *	Read zero or more entities into a List using the columns of the InterNetTopProjectByTenantIdxKey as arguments.
	 *
	 *		@param requiredTenantId
	 *
	 *		@return List&lt;InterNetJpaTopProject&gt; of the found entities, typically from the JPA cache, or an empty list if no such entities exist.
	 */
	@Query("select r from InterNetJpaTopProject r where r.requiredTenantId = :tenantId")
	List<InterNetJpaTopProject> findByTenantIdx(@Param("tenantId") ICFKeyHash384 requiredTenantId);

	/**
	 *	InterNetTopProjectByTenantIdxKey entity list reader convenience method for object-cored access.
	 *
	 *		@param key The InterNetTopProjectByTenantIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty, typically populated from the JPA cache.
	 */
	default List<InterNetJpaTopProject> findByTenantIdx(IInterNetTopProjectByTenantIdxKey key) {
		return( findByTenantIdx(key.getRequiredTenantId()));
	}

	/**
	 *	Read zero or more entities into a List using the columns of the InterNetTopProjectByTopDomainIdxKey as arguments.
	 *
	 *		@param requiredTopDomainId
	 *
	 *		@return List&lt;InterNetJpaTopProject&gt; of the found entities, typically from the JPA cache, or an empty list if no such entities exist.
	 */
	@Query("select r from InterNetJpaTopProject r where r.requiredContainerParentSDom.requiredId = :topDomainId")
	List<InterNetJpaTopProject> findByTopDomainIdx(@Param("topDomainId") ICFKeyHash384 requiredTopDomainId);

	/**
	 *	InterNetTopProjectByTopDomainIdxKey entity list reader convenience method for object-cored access.
	 *
	 *		@param key The InterNetTopProjectByTopDomainIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty, typically populated from the JPA cache.
	 */
	default List<InterNetJpaTopProject> findByTopDomainIdx(IInterNetTopProjectByTopDomainIdxKey key) {
		return( findByTopDomainIdx(key.getRequiredTopDomainId()));
	}

	/**
	 *	Read an entity using the columns of the InterNetTopProjectByNameIdxKey as arguments.
	 *
	 *		@param requiredTopDomainId
	 *		@param requiredName
	 *
	 *		@return The found entity, typically from the JPA cache, or null if no such entity exists.
	 */
	@Query("select r from InterNetJpaTopProject r where r.requiredContainerParentSDom.requiredId = :topDomainId and r.requiredName = :name")
	InterNetJpaTopProject findByNameIdx(@Param("topDomainId") ICFKeyHash384 requiredTopDomainId,
		@Param("name") String requiredName);

	/**
	 *	InterNetTopProjectByNameIdxKey entity reader convenience method for object-cored access.
	 *
	 *		@param key The InterNetTopProjectByNameIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity, typically from the JPA cache, or null if no such entity exists.
	 */
	default InterNetJpaTopProject findByNameIdx(IInterNetTopProjectByNameIdxKey key) {
		return( findByNameIdx(key.getRequiredTopDomainId(), key.getRequiredName()));
	}

	// InterNetJpaTopProject specified delete-by-index methods

	/**
	 *	Argument-cored lock database entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredId
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	@Transactional
	@Lock(LockModeType.WRITE)
	@Query("select r from InterNetJpaTopProject r where r.requiredId = :id")
	InterNetJpaTopProject lockByIdIdx(@Param("id") ICFKeyHash384 requiredId);

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredTenantId
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional
	@Lock(LockModeType.WRITE)
	@Query("select r from InterNetJpaTopProject r where r.requiredTenantId = :tenantId")
	List<InterNetJpaTopProject> lockByTenantIdx(@Param("tenantId") ICFKeyHash384 requiredTenantId);

	/**
	 *	InterNetTopProjectByTenantIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	default List<InterNetJpaTopProject> lockByTenantIdx(IInterNetTopProjectByTenantIdxKey key) {
		return( lockByTenantIdx(key.getRequiredTenantId()));
	}

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredTopDomainId
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional
	@Lock(LockModeType.WRITE)
	@Query("select r from InterNetJpaTopProject r where r.requiredContainerParentSDom.requiredId = :topDomainId")
	List<InterNetJpaTopProject> lockByTopDomainIdx(@Param("topDomainId") ICFKeyHash384 requiredTopDomainId);

	/**
	 *	InterNetTopProjectByTopDomainIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	default List<InterNetJpaTopProject> lockByTopDomainIdx(IInterNetTopProjectByTopDomainIdxKey key) {
		return( lockByTopDomainIdx(key.getRequiredTopDomainId()));
	}

	/**
	 *	Argument-cored lock database entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredTopDomainId
	 *		@param requiredName
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	@Transactional
	@Lock(LockModeType.WRITE)
	@Query("select r from InterNetJpaTopProject r where r.requiredContainerParentSDom.requiredId = :topDomainId and r.requiredName = :name")
	InterNetJpaTopProject lockByNameIdx(@Param("topDomainId") ICFKeyHash384 requiredTopDomainId,
		@Param("name") String requiredName);

	/**
	 *	InterNetTopProjectByNameIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	default InterNetJpaTopProject lockByNameIdx(IInterNetTopProjectByNameIdxKey key) {
		return( lockByNameIdx(key.getRequiredTopDomainId(), key.getRequiredName()));
	}

	// InterNetJpaTopProject specified delete-by-index methods

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredId
	 */
	@Transactional
	@Modifying
	@Query("delete from InterNetJpaTopProject r where r.requiredId = :id")
	void deleteByIdIdx(@Param("id") ICFKeyHash384 requiredId);

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredTenantId
	 */
	@Transactional
	@Modifying
	@Query("delete from InterNetJpaTopProject r where r.requiredTenantId = :tenantId")
	void deleteByTenantIdx(@Param("tenantId") ICFKeyHash384 requiredTenantId);

	/**
	 *	InterNetTopProjectByTenantIdxKey based lock method for object-cored access.
	 *
	 *		@param key The InterNetTopProjectByTenantIdxKey of the entity to be locked.
	 */
	default void deleteByTenantIdx(IInterNetTopProjectByTenantIdxKey key) {
		deleteByTenantIdx(key.getRequiredTenantId());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredTopDomainId
	 */
	@Transactional
	@Modifying
	@Query("delete from InterNetJpaTopProject r where r.requiredContainerParentSDom.requiredId = :topDomainId")
	void deleteByTopDomainIdx(@Param("topDomainId") ICFKeyHash384 requiredTopDomainId);

	/**
	 *	InterNetTopProjectByTopDomainIdxKey based lock method for object-cored access.
	 *
	 *		@param key The InterNetTopProjectByTopDomainIdxKey of the entity to be locked.
	 */
	default void deleteByTopDomainIdx(IInterNetTopProjectByTopDomainIdxKey key) {
		deleteByTopDomainIdx(key.getRequiredTopDomainId());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredTopDomainId
	 *		@param requiredName
	 */
	@Transactional
	@Modifying
	@Query("delete from InterNetJpaTopProject r where r.requiredContainerParentSDom.requiredId = :topDomainId and r.requiredName = :name")
	void deleteByNameIdx(@Param("topDomainId") ICFKeyHash384 requiredTopDomainId,
		@Param("name") String requiredName);

	/**
	 *	InterNetTopProjectByNameIdxKey based lock method for object-cored access.
	 *
	 *		@param key The InterNetTopProjectByNameIdxKey of the entity to be locked.
	 */
	default void deleteByNameIdx(IInterNetTopProjectByNameIdxKey key) {
		deleteByNameIdx(key.getRequiredTopDomainId(), key.getRequiredName());
	}

}
