// Description: Java 25 Spring JPA Service for SecClusGrpMemb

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
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.orm.jpa.LocalContainerEntityManagerFactoryBean;
import server.markhome.giai.v1_1.secure.secure.*;
import server.markhome.giai.v1_1.internet.internet.*;
import server.markhome.giai.v1_1.secure.secure.*;

/**
 *	Service for the SecureSecClusGrpMemb entities defined in server.markhome.giai.v1_1.secure.secure.jpa
 *	using the SecureSecClusGrpMembRepository to access them.
 */
@Service("secure11JpaSecClusGrpMembService")
public class SecureJpaSecClusGrpMembService {

	@Autowired
	@Qualifier("secure11EntityManagerFactory")
	private LocalContainerEntityManagerFactoryBean secure11EntityManagerFactory;

	@Autowired
	private SecureJpaSecClusGrpMembRepository secure11SecClusGrpMembRepository;

	/**
	 *	Create an entity, generating any database keys required along the way.
	 *
	 *		@param	data	The entity to be instantiated; must be a specific instance of SecureJpaSecClusGrpMemb, not a subclass.
	 *
	 *		@return The updated/created entity.
	 */
	@Transactional(propagation = Propagation.REQUIRED,rollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public SecureJpaSecClusGrpMemb create(SecureJpaSecClusGrpMemb data) {
		final String S_ProcName = "create";
		if (data == null) {
			return( null );
		}
		if (data.getRequiredContainerGroup() == null) {
			throw new CFUnresolvedRelationException(getClass(),
				S_ProcName,
				"Container",
				"Container",
				"data.requiredContainerGroup",
				"data.requiredContainerGroup",
				"SecClusGrp",
				"SecClusGrp",
				null);
		}
		if (data.getRequiredParentUser() == null) {
			throw new CFUnresolvedRelationException(getClass(),
				S_ProcName,
				"Parent",
				"Parent",
				"data.requiredParentUser",
				"data.requiredParentUser",
				"SecUser",
				"SecUser",
				null);
		}
		try {
			if(data.getPKey() != null && secure11SecClusGrpMembRepository.existsById((SecureJpaSecClusGrpMembPKey)data.getPKey())) {
				return( (SecureJpaSecClusGrpMemb)(secure11SecClusGrpMembRepository.findById((SecureJpaSecClusGrpMembPKey)(data.getPKey())).get()));
			}
			if (data.getRequiredRevision() <= 0) {
				data.setRequiredRevision(1);
			}
			LocalDateTime now = LocalDateTime.now();
			data.setCreatedAt(now);
			data.setUpdatedAt(now);
			return secure11SecClusGrpMembRepository.save(data);
		}
		catch(Exception ex) {
			throw new CFDbException(getClass(),
				S_ProcName,
				ex);
		}
	}

	/**
	 *	Update an existing entity.
	 *
	 *		@param	data	The entity to be updated.
	 *
	 *		@return The updated entity.
	 */
	@Transactional(propagation = Propagation.REQUIRED,rollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public SecureJpaSecClusGrpMemb update(SecureJpaSecClusGrpMemb data) {
		final String S_ProcName = "update";
		if (data == null) {
			return( null );
		}
		if (data.getPKey() == null) {
			throw new CFNullArgumentException(getClass(),
				S_ProcName,
				0,
				"data.getPKey()");
		}
		if (data.getRequiredContainerGroup() == null) {
			throw new CFUnresolvedRelationException(getClass(),
				S_ProcName,
				"Container",
				"Container",
				"data.requiredContainerGroup",
				"data.requiredContainerGroup",
				"SecClusGrp",
				"SecClusGrp",
				null);
		}
		if (data.getRequiredParentUser() == null) {
			throw new CFUnresolvedRelationException(getClass(),
				S_ProcName,
				"Parent",
				"Parent",
				"data.requiredParentUser",
				"data.requiredParentUser",
				"SecUser",
				"SecUser",
				null);
		}
		// Ensure the entity exists and that the revision matches
		SecureJpaSecClusGrpMemb existing = secure11SecClusGrpMembRepository.findById((SecureJpaSecClusGrpMembPKey)(data.getPKey()))
			.orElseThrow(() -> new CFCollisionDetectedException(getClass(), S_ProcName, data.getPKey()));
		if (existing.getRequiredRevision() != data.getRequiredRevision()) {
			throw new CFCollisionDetectedException(getClass(), S_ProcName, data.getPKey());
		}
		// Apply superior data relationships of SecureSecClusGrpMemb to existing object
		// Apply data columns of SecureSecClusGrpMemb to existing object
		// Update the audit columns
		data.setUpdatedAt(LocalDateTime.now());
		// Save the changes we've made
		return secure11SecClusGrpMembRepository.save(existing);
	}

	/**
	 *	Argument-cored find database instance for compatibility with the current MSS code factory code base.
	 *
	 *		@param requiredSecClusGrpId
	 *		@param requiredLoginId
	 *
	 *		@return The retrieved entity, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public SecureJpaSecClusGrpMemb find(@Param("secClusGrpId") ICFKeyHash384 requiredSecClusGrpId,
		@Param("loginId") String requiredLoginId) {
		return( secure11SecClusGrpMembRepository.get(requiredSecClusGrpId,
			requiredLoginId));
	}

	/**
	 *	ISecureSecClusGrpMembPKey based find method for object-cored access.
	 *
	 *		@param key The key of the entity to be find.
	 *
	 *		@return The entity find, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public SecureJpaSecClusGrpMemb find(ISecureSecClusGrpMembPKey key) {
		return( secure11SecClusGrpMembRepository.get(key.getRequiredSecClusGrpId(), key.getRequiredLoginId()));
	}

	/**
	 *	Retrieve all entities from the repository
	 *
	 *		@return The list of retrieved entities, which may be empty
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public List<SecureJpaSecClusGrpMemb> findAll() {
		return( secure11SecClusGrpMembRepository.findAll() );
	}

	// SecureSecClusGrpMemb specified index finders

	/**
	 *	Find zero or more entities into a List using the columns of the ISecureSecClusGrpMembByClusGrpIdxKey as arguments.
	 *
	 *		@param requiredSecClusGrpId
	 *
	 *		@return List&lt;SecureJpaSecClusGrpMemb&gt; of the found entities, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public List<SecureJpaSecClusGrpMemb> findByClusGrpIdx(@Param("secClusGrpId") ICFKeyHash384 requiredSecClusGrpId) {
		return( secure11SecClusGrpMembRepository.findByClusGrpIdx(requiredSecClusGrpId));
	}

	/**
	 *	ISecureSecClusGrpMembByClusGrpIdxKey entity list finder convenience method for object-cored access.
	 *
	 *		@param key The ISecureSecClusGrpMembByClusGrpIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public List<SecureJpaSecClusGrpMemb> findByClusGrpIdx(ISecureSecClusGrpMembByClusGrpIdxKey key) {
		return( secure11SecClusGrpMembRepository.findByClusGrpIdx(key.getRequiredSecClusGrpId()));
	}

	/**
	 *	Find zero or more entities into a List using the columns of the ISecureSecClusGrpMembByLoginIdxKey as arguments.
	 *
	 *		@param requiredLoginId
	 *
	 *		@return List&lt;SecureJpaSecClusGrpMemb&gt; of the found entities, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public List<SecureJpaSecClusGrpMemb> findByLoginIdx(@Param("loginId") String requiredLoginId) {
		return( secure11SecClusGrpMembRepository.findByLoginIdx(requiredLoginId));
	}

	/**
	 *	ISecureSecClusGrpMembByLoginIdxKey entity list finder convenience method for object-cored access.
	 *
	 *		@param key The ISecureSecClusGrpMembByLoginIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public List<SecureJpaSecClusGrpMemb> findByLoginIdx(ISecureSecClusGrpMembByLoginIdxKey key) {
		return( secure11SecClusGrpMembRepository.findByLoginIdx(key.getRequiredLoginId()));
	}

	// SecureSecClusGrpMemb specified lock-by-index methods

	/**
	 *	Argument-cored lock database entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredSecClusGrpId
	 *		@param requiredLoginId
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public SecureJpaSecClusGrpMemb lockByIdIdx(@Param("secClusGrpId") ICFKeyHash384 requiredSecClusGrpId,
		@Param("loginId") String requiredLoginId) {
		return( secure11SecClusGrpMembRepository.lockByIdIdx(requiredSecClusGrpId,
			requiredLoginId));
	}

	/**
	 *	ISecureSecClusGrpMembPKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public SecureJpaSecClusGrpMemb lockByIdIdx(ISecureSecClusGrpMembPKey key) {
		return( secure11SecClusGrpMembRepository.lockByIdIdx(key.getRequiredSecClusGrpId(), key.getRequiredLoginId()));
	}

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredSecClusGrpId
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public List<SecureJpaSecClusGrpMemb> lockByClusGrpIdx(@Param("secClusGrpId") ICFKeyHash384 requiredSecClusGrpId) {
		return( secure11SecClusGrpMembRepository.lockByClusGrpIdx(requiredSecClusGrpId));
	}

	/**
	 *	ISecureSecClusGrpMembByClusGrpIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public List<SecureJpaSecClusGrpMemb> lockByClusGrpIdx(ISecureSecClusGrpMembByClusGrpIdxKey key) {
		return( secure11SecClusGrpMembRepository.lockByClusGrpIdx(key.getRequiredSecClusGrpId()));
	}

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredLoginId
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public List<SecureJpaSecClusGrpMemb> lockByLoginIdx(@Param("loginId") String requiredLoginId) {
		return( secure11SecClusGrpMembRepository.lockByLoginIdx(requiredLoginId));
	}

	/**
	 *	ISecureSecClusGrpMembByLoginIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public List<SecureJpaSecClusGrpMemb> lockByLoginIdx(ISecureSecClusGrpMembByLoginIdxKey key) {
		return( secure11SecClusGrpMembRepository.lockByLoginIdx(key.getRequiredLoginId()));
	}

	// SecureSecClusGrpMemb specified delete-by-index methods

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredSecClusGrpId
	 *		@param requiredLoginId
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public void deleteByIdIdx(@Param("secClusGrpId") ICFKeyHash384 requiredSecClusGrpId,
		@Param("loginId") String requiredLoginId) {
		secure11SecClusGrpMembRepository.deleteByIdIdx(requiredSecClusGrpId,
			requiredLoginId);
	}

	/**
	 *	ISecureSecClusGrpMembByIdIdxKey based lock method for object-cored access.
	 *
	 *		@param key The ISecureSecClusGrpMembByIdIdxKey of the entity to be locked.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public void deleteByIdIdx(ISecureSecClusGrpMembPKey key) {
		secure11SecClusGrpMembRepository.deleteByIdIdx(key.getRequiredSecClusGrpId(), key.getRequiredLoginId());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredSecClusGrpId
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public void deleteByClusGrpIdx(@Param("secClusGrpId") ICFKeyHash384 requiredSecClusGrpId) {
		secure11SecClusGrpMembRepository.deleteByClusGrpIdx(requiredSecClusGrpId);
	}

	/**
	 *	ISecureSecClusGrpMembByClusGrpIdxKey based lock method for object-cored access.
	 *
	 *		@param key The ISecureSecClusGrpMembByClusGrpIdxKey of the entity to be locked.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public void deleteByClusGrpIdx(ISecureSecClusGrpMembByClusGrpIdxKey key) {
		secure11SecClusGrpMembRepository.deleteByClusGrpIdx(key.getRequiredSecClusGrpId());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredLoginId
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public void deleteByLoginIdx(@Param("loginId") String requiredLoginId) {
		secure11SecClusGrpMembRepository.deleteByLoginIdx(requiredLoginId);
	}

	/**
	 *	ISecureSecClusGrpMembByLoginIdxKey based lock method for object-cored access.
	 *
	 *		@param key The ISecureSecClusGrpMembByLoginIdxKey of the entity to be locked.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public void deleteByLoginIdx(ISecureSecClusGrpMembByLoginIdxKey key) {
		secure11SecClusGrpMembRepository.deleteByLoginIdx(key.getRequiredLoginId());
	}

}
