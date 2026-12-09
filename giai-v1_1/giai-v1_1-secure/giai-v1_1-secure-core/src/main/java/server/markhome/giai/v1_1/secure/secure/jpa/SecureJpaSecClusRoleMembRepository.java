// Description: Java 25 Spring JPA Repository for SecClusRoleMemb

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
 *	JpaRepository for the SecureJpaSecClusRoleMemb entities defined in server.markhome.giai.v1_1.secure.secure.jpa.
 *	The manufactured repositories try to provide a rich, do-it-all interface to the JPA data store, with both object and argument-cored implementations of the interface defined.
 */
@Transactional(readOnly = true)
public interface SecureJpaSecClusRoleMembRepository extends JpaRepository<SecureJpaSecClusRoleMemb, SecureJpaSecClusRoleMembPKey> {

	@Transactional
	@Modifying
	SecureJpaSecClusRoleMemb save(SecureJpaSecClusRoleMemb obj);

	/**
	 *	Argument-cored get database instance for compatibility with the current MSS code factory code base.
	 *
	 *		@param requiredSecClusRoleId
	 *		@param requiredLoginId
	 *
	 *		@return The retrieved entity, usually from the JPA cache, or null if no such entity exists.
	 */
	@Query("select r from SecureJpaSecClusRoleMemb r where r.requiredContainerRole.requiredSecClusRoleId = :secClusRoleId and r.requiredParentUser.requiredLoginId = :loginId")
	SecureJpaSecClusRoleMemb get(@Param("secClusRoleId") ICFKeyHash384 requiredSecClusRoleId,
		@Param("loginId") String requiredLoginId);

	/**
	 *	SecureSecClusRoleMembPKey based read method for object-cored access.
	 *
	 *		@param key The key of the entity to be read.
	 *
	 *		@return The entity read, usually from the JPA cache, or null if no such entity exists.
	 */
	default SecureJpaSecClusRoleMemb get(ISecureSecClusRoleMembPKey key) {
		return( get(key.getRequiredSecClusRoleId(), key.getRequiredLoginId()));
	}

	// SecureJpaSecClusRoleMemb specified index readers

	/**
	 *	Read zero or more entities into a List using the columns of the SecureSecClusRoleMembByClusRoleIdxKey as arguments.
	 *
	 *		@param requiredSecClusRoleId
	 *
	 *		@return List&lt;SecureJpaSecClusRoleMemb&gt; of the found entities, typically from the JPA cache, or an empty list if no such entities exist.
	 */
	@Query("select r from SecureJpaSecClusRoleMemb r where r.requiredContainerRole.requiredSecClusRoleId = :secClusRoleId")
	List<SecureJpaSecClusRoleMemb> findByClusRoleIdx(@Param("secClusRoleId") ICFKeyHash384 requiredSecClusRoleId);

	/**
	 *	SecureSecClusRoleMembByClusRoleIdxKey entity list reader convenience method for object-cored access.
	 *
	 *		@param key The SecureSecClusRoleMembByClusRoleIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty, typically populated from the JPA cache.
	 */
	default List<SecureJpaSecClusRoleMemb> findByClusRoleIdx(ISecureSecClusRoleMembByClusRoleIdxKey key) {
		return( findByClusRoleIdx(key.getRequiredSecClusRoleId()));
	}

	/**
	 *	Read zero or more entities into a List using the columns of the SecureSecClusRoleMembByLoginIdxKey as arguments.
	 *
	 *		@param requiredLoginId
	 *
	 *		@return List&lt;SecureJpaSecClusRoleMemb&gt; of the found entities, typically from the JPA cache, or an empty list if no such entities exist.
	 */
	@Query("select r from SecureJpaSecClusRoleMemb r where r.requiredParentUser.requiredLoginId = :loginId")
	List<SecureJpaSecClusRoleMemb> findByLoginIdx(@Param("loginId") String requiredLoginId);

	/**
	 *	SecureSecClusRoleMembByLoginIdxKey entity list reader convenience method for object-cored access.
	 *
	 *		@param key The SecureSecClusRoleMembByLoginIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty, typically populated from the JPA cache.
	 */
	default List<SecureJpaSecClusRoleMemb> findByLoginIdx(ISecureSecClusRoleMembByLoginIdxKey key) {
		return( findByLoginIdx(key.getRequiredLoginId()));
	}

	// SecureJpaSecClusRoleMemb specified delete-by-index methods

	/**
	 *	Argument-cored lock database entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredSecClusRoleId
	 *		@param requiredLoginId
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	@Transactional
	@Lock(LockModeType.WRITE)
	@Query("select r from SecureJpaSecClusRoleMemb r where r.requiredContainerRole.requiredSecClusRoleId = :secClusRoleId and r.requiredParentUser.requiredLoginId = :loginId")
	SecureJpaSecClusRoleMemb lockByIdIdx(@Param("secClusRoleId") ICFKeyHash384 requiredSecClusRoleId,
		@Param("loginId") String requiredLoginId);

	/**
	 *	SecureSecClusRoleMembByIdIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	default SecureJpaSecClusRoleMemb lockByIdIdx(ISecureSecClusRoleMembPKey key) {
		return( lockByIdIdx(key.getRequiredSecClusRoleId(), key.getRequiredLoginId()));
	}

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredSecClusRoleId
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional
	@Lock(LockModeType.WRITE)
	@Query("select r from SecureJpaSecClusRoleMemb r where r.requiredContainerRole.requiredSecClusRoleId = :secClusRoleId")
	List<SecureJpaSecClusRoleMemb> lockByClusRoleIdx(@Param("secClusRoleId") ICFKeyHash384 requiredSecClusRoleId);

	/**
	 *	SecureSecClusRoleMembByClusRoleIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	default List<SecureJpaSecClusRoleMemb> lockByClusRoleIdx(ISecureSecClusRoleMembByClusRoleIdxKey key) {
		return( lockByClusRoleIdx(key.getRequiredSecClusRoleId()));
	}

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredLoginId
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional
	@Lock(LockModeType.WRITE)
	@Query("select r from SecureJpaSecClusRoleMemb r where r.requiredParentUser.requiredLoginId = :loginId")
	List<SecureJpaSecClusRoleMemb> lockByLoginIdx(@Param("loginId") String requiredLoginId);

	/**
	 *	SecureSecClusRoleMembByLoginIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	default List<SecureJpaSecClusRoleMemb> lockByLoginIdx(ISecureSecClusRoleMembByLoginIdxKey key) {
		return( lockByLoginIdx(key.getRequiredLoginId()));
	}

	// SecureJpaSecClusRoleMemb specified delete-by-index methods

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredSecClusRoleId
	 *		@param requiredLoginId
	 */
	@Transactional
	@Modifying
	@Query("delete from SecureJpaSecClusRoleMemb r where r.requiredContainerRole.requiredSecClusRoleId = :secClusRoleId and r.requiredParentUser.requiredLoginId = :loginId")
	void deleteByIdIdx(@Param("secClusRoleId") ICFKeyHash384 requiredSecClusRoleId,
		@Param("loginId") String requiredLoginId);

	/**
	 *	SecureSecClusRoleMembByIdIdxKey based lock method for object-cored access.
	 *
	 *		@param key The SecureSecClusRoleMembByIdIdxKey of the entity to be locked.
	 */
	default void deleteByIdIdx(ISecureSecClusRoleMembPKey key) {
		deleteByIdIdx(key.getRequiredSecClusRoleId(), key.getRequiredLoginId());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredSecClusRoleId
	 */
	@Transactional
	@Modifying
	@Query("delete from SecureJpaSecClusRoleMemb r where r.requiredContainerRole.requiredSecClusRoleId = :secClusRoleId")
	void deleteByClusRoleIdx(@Param("secClusRoleId") ICFKeyHash384 requiredSecClusRoleId);

	/**
	 *	SecureSecClusRoleMembByClusRoleIdxKey based lock method for object-cored access.
	 *
	 *		@param key The SecureSecClusRoleMembByClusRoleIdxKey of the entity to be locked.
	 */
	default void deleteByClusRoleIdx(ISecureSecClusRoleMembByClusRoleIdxKey key) {
		deleteByClusRoleIdx(key.getRequiredSecClusRoleId());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredLoginId
	 */
	@Transactional
	@Modifying
	@Query("delete from SecureJpaSecClusRoleMemb r where r.requiredParentUser.requiredLoginId = :loginId")
	void deleteByLoginIdx(@Param("loginId") String requiredLoginId);

	/**
	 *	SecureSecClusRoleMembByLoginIdxKey based lock method for object-cored access.
	 *
	 *		@param key The SecureSecClusRoleMembByLoginIdxKey of the entity to be locked.
	 */
	default void deleteByLoginIdx(ISecureSecClusRoleMembByLoginIdxKey key) {
		deleteByLoginIdx(key.getRequiredLoginId());
	}

}
