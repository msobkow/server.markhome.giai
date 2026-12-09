// Description: Java 25 Spring JPA Repository for ISOCtryCcy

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
 *	JpaRepository for the SecureJpaISOCtryCcy entities defined in server.markhome.giai.v1_1.secure.secure.jpa.
 *	The manufactured repositories try to provide a rich, do-it-all interface to the JPA data store, with both object and argument-cored implementations of the interface defined.
 */
@Transactional(readOnly = true)
public interface SecureJpaISOCtryCcyRepository extends JpaRepository<SecureJpaISOCtryCcy, SecureJpaISOCtryCcyPKey> {

	@Transactional
	@Modifying
	SecureJpaISOCtryCcy save(SecureJpaISOCtryCcy obj);

	/**
	 *	Argument-cored get database instance for compatibility with the current MSS code factory code base.
	 *
	 *		@param requiredISOCtryId
	 *		@param requiredISOCcyId
	 *
	 *		@return The retrieved entity, usually from the JPA cache, or null if no such entity exists.
	 */
	@Query("select r from SecureJpaISOCtryCcy r where r.requiredContainerCtry.requiredISOCtryId = :iSOCtryId and r.requiredParentCcy.requiredISOCcyId = :iSOCcyId")
	SecureJpaISOCtryCcy get(@Param("iSOCtryId") short requiredISOCtryId,
		@Param("iSOCcyId") short requiredISOCcyId);

	/**
	 *	SecureISOCtryCcyPKey based read method for object-cored access.
	 *
	 *		@param key The key of the entity to be read.
	 *
	 *		@return The entity read, usually from the JPA cache, or null if no such entity exists.
	 */
	default SecureJpaISOCtryCcy get(ISecureISOCtryCcyPKey key) {
		return( get(key.getRequiredISOCtryId(), key.getRequiredISOCcyId()));
	}

	// SecureJpaISOCtryCcy specified index readers

	/**
	 *	Read zero or more entities into a List using the columns of the SecureISOCtryCcyByCtryIdxKey as arguments.
	 *
	 *		@param requiredISOCtryId
	 *
	 *		@return List&lt;SecureJpaISOCtryCcy&gt; of the found entities, typically from the JPA cache, or an empty list if no such entities exist.
	 */
	@Query("select r from SecureJpaISOCtryCcy r where r.requiredContainerCtry.requiredISOCtryId = :iSOCtryId")
	List<SecureJpaISOCtryCcy> findByCtryIdx(@Param("iSOCtryId") short requiredISOCtryId);

	/**
	 *	SecureISOCtryCcyByCtryIdxKey entity list reader convenience method for object-cored access.
	 *
	 *		@param key The SecureISOCtryCcyByCtryIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty, typically populated from the JPA cache.
	 */
	default List<SecureJpaISOCtryCcy> findByCtryIdx(ISecureISOCtryCcyByCtryIdxKey key) {
		return( findByCtryIdx(key.getRequiredISOCtryId()));
	}

	/**
	 *	Read zero or more entities into a List using the columns of the SecureISOCtryCcyByCcyIdxKey as arguments.
	 *
	 *		@param requiredISOCcyId
	 *
	 *		@return List&lt;SecureJpaISOCtryCcy&gt; of the found entities, typically from the JPA cache, or an empty list if no such entities exist.
	 */
	@Query("select r from SecureJpaISOCtryCcy r where r.requiredParentCcy.requiredISOCcyId = :iSOCcyId")
	List<SecureJpaISOCtryCcy> findByCcyIdx(@Param("iSOCcyId") short requiredISOCcyId);

	/**
	 *	SecureISOCtryCcyByCcyIdxKey entity list reader convenience method for object-cored access.
	 *
	 *		@param key The SecureISOCtryCcyByCcyIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty, typically populated from the JPA cache.
	 */
	default List<SecureJpaISOCtryCcy> findByCcyIdx(ISecureISOCtryCcyByCcyIdxKey key) {
		return( findByCcyIdx(key.getRequiredISOCcyId()));
	}

	// SecureJpaISOCtryCcy specified delete-by-index methods

	/**
	 *	Argument-cored lock database entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredISOCtryId
	 *		@param requiredISOCcyId
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	@Transactional
	@Lock(LockModeType.WRITE)
	@Query("select r from SecureJpaISOCtryCcy r where r.requiredContainerCtry.requiredISOCtryId = :iSOCtryId and r.requiredParentCcy.requiredISOCcyId = :iSOCcyId")
	SecureJpaISOCtryCcy lockByIdIdx(@Param("iSOCtryId") short requiredISOCtryId,
		@Param("iSOCcyId") short requiredISOCcyId);

	/**
	 *	SecureISOCtryCcyByIdIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	default SecureJpaISOCtryCcy lockByIdIdx(ISecureISOCtryCcyPKey key) {
		return( lockByIdIdx(key.getRequiredISOCtryId(), key.getRequiredISOCcyId()));
	}

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredISOCtryId
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional
	@Lock(LockModeType.WRITE)
	@Query("select r from SecureJpaISOCtryCcy r where r.requiredContainerCtry.requiredISOCtryId = :iSOCtryId")
	List<SecureJpaISOCtryCcy> lockByCtryIdx(@Param("iSOCtryId") short requiredISOCtryId);

	/**
	 *	SecureISOCtryCcyByCtryIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	default List<SecureJpaISOCtryCcy> lockByCtryIdx(ISecureISOCtryCcyByCtryIdxKey key) {
		return( lockByCtryIdx(key.getRequiredISOCtryId()));
	}

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredISOCcyId
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional
	@Lock(LockModeType.WRITE)
	@Query("select r from SecureJpaISOCtryCcy r where r.requiredParentCcy.requiredISOCcyId = :iSOCcyId")
	List<SecureJpaISOCtryCcy> lockByCcyIdx(@Param("iSOCcyId") short requiredISOCcyId);

	/**
	 *	SecureISOCtryCcyByCcyIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	default List<SecureJpaISOCtryCcy> lockByCcyIdx(ISecureISOCtryCcyByCcyIdxKey key) {
		return( lockByCcyIdx(key.getRequiredISOCcyId()));
	}

	// SecureJpaISOCtryCcy specified delete-by-index methods

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredISOCtryId
	 *		@param requiredISOCcyId
	 */
	@Transactional
	@Modifying
	@Query("delete from SecureJpaISOCtryCcy r where r.requiredContainerCtry.requiredISOCtryId = :iSOCtryId and r.requiredParentCcy.requiredISOCcyId = :iSOCcyId")
	void deleteByIdIdx(@Param("iSOCtryId") short requiredISOCtryId,
		@Param("iSOCcyId") short requiredISOCcyId);

	/**
	 *	SecureISOCtryCcyByIdIdxKey based lock method for object-cored access.
	 *
	 *		@param key The SecureISOCtryCcyByIdIdxKey of the entity to be locked.
	 */
	default void deleteByIdIdx(ISecureISOCtryCcyPKey key) {
		deleteByIdIdx(key.getRequiredISOCtryId(), key.getRequiredISOCcyId());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredISOCtryId
	 */
	@Transactional
	@Modifying
	@Query("delete from SecureJpaISOCtryCcy r where r.requiredContainerCtry.requiredISOCtryId = :iSOCtryId")
	void deleteByCtryIdx(@Param("iSOCtryId") short requiredISOCtryId);

	/**
	 *	SecureISOCtryCcyByCtryIdxKey based lock method for object-cored access.
	 *
	 *		@param key The SecureISOCtryCcyByCtryIdxKey of the entity to be locked.
	 */
	default void deleteByCtryIdx(ISecureISOCtryCcyByCtryIdxKey key) {
		deleteByCtryIdx(key.getRequiredISOCtryId());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredISOCcyId
	 */
	@Transactional
	@Modifying
	@Query("delete from SecureJpaISOCtryCcy r where r.requiredParentCcy.requiredISOCcyId = :iSOCcyId")
	void deleteByCcyIdx(@Param("iSOCcyId") short requiredISOCcyId);

	/**
	 *	SecureISOCtryCcyByCcyIdxKey based lock method for object-cored access.
	 *
	 *		@param key The SecureISOCtryCcyByCcyIdxKey of the entity to be locked.
	 */
	default void deleteByCcyIdx(ISecureISOCtryCcyByCcyIdxKey key) {
		deleteByCcyIdx(key.getRequiredISOCcyId());
	}

}
