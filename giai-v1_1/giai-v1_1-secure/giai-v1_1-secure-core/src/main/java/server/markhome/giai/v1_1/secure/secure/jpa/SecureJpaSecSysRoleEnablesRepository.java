// Description: Java 25 Spring JPA Repository for SecSysRoleEnables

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
 *	JpaRepository for the SecureJpaSecSysRoleEnables entities defined in server.markhome.giai.v1_1.secure.secure.jpa.
 *	The manufactured repositories try to provide a rich, do-it-all interface to the JPA data store, with both object and argument-cored implementations of the interface defined.
 */
@Transactional(readOnly = true)
public interface SecureJpaSecSysRoleEnablesRepository extends JpaRepository<SecureJpaSecSysRoleEnables, SecureJpaSecSysRoleEnablesPKey> {

	@Transactional
	@Modifying
	SecureJpaSecSysRoleEnables save(SecureJpaSecSysRoleEnables obj);

	/**
	 *	Argument-cored get database instance for compatibility with the current MSS code factory code base.
	 *
	 *		@param requiredSecSysRoleId
	 *		@param requiredEnableName
	 *
	 *		@return The retrieved entity, usually from the JPA cache, or null if no such entity exists.
	 */
	@Query("select r from SecureJpaSecSysRoleEnables r where r.requiredContainerSysRole.requiredSecSysRoleId = :secSysRoleId and r.requiredParentEnableGroup.requiredName = :enableName")
	SecureJpaSecSysRoleEnables get(@Param("secSysRoleId") ICFKeyHash384 requiredSecSysRoleId,
		@Param("enableName") String requiredEnableName);

	/**
	 *	SecureSecSysRoleEnablesPKey based read method for object-cored access.
	 *
	 *		@param key The key of the entity to be read.
	 *
	 *		@return The entity read, usually from the JPA cache, or null if no such entity exists.
	 */
	default SecureJpaSecSysRoleEnables get(ISecureSecSysRoleEnablesPKey key) {
		return( get(key.getRequiredSecSysRoleId(), key.getRequiredEnableName()));
	}

	// SecureJpaSecSysRoleEnables specified index readers

	/**
	 *	Read zero or more entities into a List using the columns of the SecureSecSysRoleEnablesBySysRoleIdxKey as arguments.
	 *
	 *		@param requiredSecSysRoleId
	 *
	 *		@return List&lt;SecureJpaSecSysRoleEnables&gt; of the found entities, typically from the JPA cache, or an empty list if no such entities exist.
	 */
	@Query("select r from SecureJpaSecSysRoleEnables r where r.requiredContainerSysRole.requiredSecSysRoleId = :secSysRoleId")
	List<SecureJpaSecSysRoleEnables> findBySysRoleIdx(@Param("secSysRoleId") ICFKeyHash384 requiredSecSysRoleId);

	/**
	 *	SecureSecSysRoleEnablesBySysRoleIdxKey entity list reader convenience method for object-cored access.
	 *
	 *		@param key The SecureSecSysRoleEnablesBySysRoleIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty, typically populated from the JPA cache.
	 */
	default List<SecureJpaSecSysRoleEnables> findBySysRoleIdx(ISecureSecSysRoleEnablesBySysRoleIdxKey key) {
		return( findBySysRoleIdx(key.getRequiredSecSysRoleId()));
	}

	/**
	 *	Read zero or more entities into a List using the columns of the SecureSecSysRoleEnablesByNameIdxKey as arguments.
	 *
	 *		@param requiredEnableName
	 *
	 *		@return List&lt;SecureJpaSecSysRoleEnables&gt; of the found entities, typically from the JPA cache, or an empty list if no such entities exist.
	 */
	@Query("select r from SecureJpaSecSysRoleEnables r where r.requiredParentEnableGroup.requiredName = :enableName")
	List<SecureJpaSecSysRoleEnables> findByNameIdx(@Param("enableName") String requiredEnableName);

	/**
	 *	SecureSecSysRoleEnablesByNameIdxKey entity list reader convenience method for object-cored access.
	 *
	 *		@param key The SecureSecSysRoleEnablesByNameIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty, typically populated from the JPA cache.
	 */
	default List<SecureJpaSecSysRoleEnables> findByNameIdx(ISecureSecSysRoleEnablesByNameIdxKey key) {
		return( findByNameIdx(key.getRequiredEnableName()));
	}

	// SecureJpaSecSysRoleEnables specified delete-by-index methods

	/**
	 *	Argument-cored lock database entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredSecSysRoleId
	 *		@param requiredEnableName
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	@Transactional
	@Lock(LockModeType.WRITE)
	@Query("select r from SecureJpaSecSysRoleEnables r where r.requiredContainerSysRole.requiredSecSysRoleId = :secSysRoleId and r.requiredParentEnableGroup.requiredName = :enableName")
	SecureJpaSecSysRoleEnables lockByIdIdx(@Param("secSysRoleId") ICFKeyHash384 requiredSecSysRoleId,
		@Param("enableName") String requiredEnableName);

	/**
	 *	SecureSecSysRoleEnablesByIdIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	default SecureJpaSecSysRoleEnables lockByIdIdx(ISecureSecSysRoleEnablesPKey key) {
		return( lockByIdIdx(key.getRequiredSecSysRoleId(), key.getRequiredEnableName()));
	}

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredSecSysRoleId
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional
	@Lock(LockModeType.WRITE)
	@Query("select r from SecureJpaSecSysRoleEnables r where r.requiredContainerSysRole.requiredSecSysRoleId = :secSysRoleId")
	List<SecureJpaSecSysRoleEnables> lockBySysRoleIdx(@Param("secSysRoleId") ICFKeyHash384 requiredSecSysRoleId);

	/**
	 *	SecureSecSysRoleEnablesBySysRoleIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	default List<SecureJpaSecSysRoleEnables> lockBySysRoleIdx(ISecureSecSysRoleEnablesBySysRoleIdxKey key) {
		return( lockBySysRoleIdx(key.getRequiredSecSysRoleId()));
	}

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredEnableName
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional
	@Lock(LockModeType.WRITE)
	@Query("select r from SecureJpaSecSysRoleEnables r where r.requiredParentEnableGroup.requiredName = :enableName")
	List<SecureJpaSecSysRoleEnables> lockByNameIdx(@Param("enableName") String requiredEnableName);

	/**
	 *	SecureSecSysRoleEnablesByNameIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	default List<SecureJpaSecSysRoleEnables> lockByNameIdx(ISecureSecSysRoleEnablesByNameIdxKey key) {
		return( lockByNameIdx(key.getRequiredEnableName()));
	}

	// SecureJpaSecSysRoleEnables specified delete-by-index methods

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredSecSysRoleId
	 *		@param requiredEnableName
	 */
	@Transactional
	@Modifying
	@Query("delete from SecureJpaSecSysRoleEnables r where r.requiredContainerSysRole.requiredSecSysRoleId = :secSysRoleId and r.requiredParentEnableGroup.requiredName = :enableName")
	void deleteByIdIdx(@Param("secSysRoleId") ICFKeyHash384 requiredSecSysRoleId,
		@Param("enableName") String requiredEnableName);

	/**
	 *	SecureSecSysRoleEnablesByIdIdxKey based lock method for object-cored access.
	 *
	 *		@param key The SecureSecSysRoleEnablesByIdIdxKey of the entity to be locked.
	 */
	default void deleteByIdIdx(ISecureSecSysRoleEnablesPKey key) {
		deleteByIdIdx(key.getRequiredSecSysRoleId(), key.getRequiredEnableName());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredSecSysRoleId
	 */
	@Transactional
	@Modifying
	@Query("delete from SecureJpaSecSysRoleEnables r where r.requiredContainerSysRole.requiredSecSysRoleId = :secSysRoleId")
	void deleteBySysRoleIdx(@Param("secSysRoleId") ICFKeyHash384 requiredSecSysRoleId);

	/**
	 *	SecureSecSysRoleEnablesBySysRoleIdxKey based lock method for object-cored access.
	 *
	 *		@param key The SecureSecSysRoleEnablesBySysRoleIdxKey of the entity to be locked.
	 */
	default void deleteBySysRoleIdx(ISecureSecSysRoleEnablesBySysRoleIdxKey key) {
		deleteBySysRoleIdx(key.getRequiredSecSysRoleId());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredEnableName
	 */
	@Transactional
	@Modifying
	@Query("delete from SecureJpaSecSysRoleEnables r where r.requiredParentEnableGroup.requiredName = :enableName")
	void deleteByNameIdx(@Param("enableName") String requiredEnableName);

	/**
	 *	SecureSecSysRoleEnablesByNameIdxKey based lock method for object-cored access.
	 *
	 *		@param key The SecureSecSysRoleEnablesByNameIdxKey of the entity to be locked.
	 */
	default void deleteByNameIdx(ISecureSecSysRoleEnablesByNameIdxKey key) {
		deleteByNameIdx(key.getRequiredEnableName());
	}

}
