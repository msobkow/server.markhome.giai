// Description: Java 25 Spring JPA Service for SecClusRoleMemb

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
 *	Service for the SecureSecClusRoleMemb entities defined in server.markhome.giai.v1_1.secure.secure.jpa
 *	using the SecureSecClusRoleMembRepository to access them.
 */
@Service("secure11JpaSecClusRoleMembService")
public class SecureJpaSecClusRoleMembService {

	@Autowired
	@Qualifier("secure11EntityManagerFactory")
	private LocalContainerEntityManagerFactoryBean secure11EntityManagerFactory;

	@Autowired
	private SecureJpaSecClusRoleMembRepository secure11SecClusRoleMembRepository;

	/**
	 *	Create an entity, generating any database keys required along the way.
	 *
	 *		@param	data	The entity to be instantiated; must be a specific instance of SecureJpaSecClusRoleMemb, not a subclass.
	 *
	 *		@return The updated/created entity.
	 */
	@Transactional(propagation = Propagation.REQUIRED,rollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public SecureJpaSecClusRoleMemb create(SecureJpaSecClusRoleMemb data) {
		final String S_ProcName = "create";
		if (data == null) {
			return( null );
		}
		if (data.getRequiredContainerRole() == null) {
			throw new CFUnresolvedRelationException(getClass(),
				S_ProcName,
				"Container",
				"Container",
				"data.requiredContainerRole",
				"data.requiredContainerRole",
				"SecClusRole",
				"SecClusRole",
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
			if(data.getPKey() != null && secure11SecClusRoleMembRepository.existsById((SecureJpaSecClusRoleMembPKey)data.getPKey())) {
				return( (SecureJpaSecClusRoleMemb)(secure11SecClusRoleMembRepository.findById((SecureJpaSecClusRoleMembPKey)(data.getPKey())).get()));
			}
			if (data.getRequiredRevision() <= 0) {
				data.setRequiredRevision(1);
			}
			LocalDateTime now = LocalDateTime.now();
			data.setCreatedAt(now);
			data.setUpdatedAt(now);
			return secure11SecClusRoleMembRepository.save(data);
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
	public SecureJpaSecClusRoleMemb update(SecureJpaSecClusRoleMemb data) {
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
		if (data.getRequiredContainerRole() == null) {
			throw new CFUnresolvedRelationException(getClass(),
				S_ProcName,
				"Container",
				"Container",
				"data.requiredContainerRole",
				"data.requiredContainerRole",
				"SecClusRole",
				"SecClusRole",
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
		SecureJpaSecClusRoleMemb existing = secure11SecClusRoleMembRepository.findById((SecureJpaSecClusRoleMembPKey)(data.getPKey()))
			.orElseThrow(() -> new CFCollisionDetectedException(getClass(), S_ProcName, data.getPKey()));
		if (existing.getRequiredRevision() != data.getRequiredRevision()) {
			throw new CFCollisionDetectedException(getClass(), S_ProcName, data.getPKey());
		}
		// Apply superior data relationships of SecureSecClusRoleMemb to existing object
		// Apply data columns of SecureSecClusRoleMemb to existing object
		// Update the audit columns
		data.setUpdatedAt(LocalDateTime.now());
		// Save the changes we've made
		return secure11SecClusRoleMembRepository.save(existing);
	}

	/**
	 *	Argument-cored find database instance for compatibility with the current MSS code factory code base.
	 *
	 *		@param requiredSecClusRoleId
	 *		@param requiredLoginId
	 *
	 *		@return The retrieved entity, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public SecureJpaSecClusRoleMemb find(@Param("secClusRoleId") ICFKeyHash384 requiredSecClusRoleId,
		@Param("loginId") String requiredLoginId) {
		return( secure11SecClusRoleMembRepository.get(requiredSecClusRoleId,
			requiredLoginId));
	}

	/**
	 *	ISecureSecClusRoleMembPKey based find method for object-cored access.
	 *
	 *		@param key The key of the entity to be find.
	 *
	 *		@return The entity find, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public SecureJpaSecClusRoleMemb find(ISecureSecClusRoleMembPKey key) {
		return( secure11SecClusRoleMembRepository.get(key.getRequiredSecClusRoleId(), key.getRequiredLoginId()));
	}

	/**
	 *	Retrieve all entities from the repository
	 *
	 *		@return The list of retrieved entities, which may be empty
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public List<SecureJpaSecClusRoleMemb> findAll() {
		return( secure11SecClusRoleMembRepository.findAll() );
	}

	// SecureSecClusRoleMemb specified index finders

	/**
	 *	Find zero or more entities into a List using the columns of the ISecureSecClusRoleMembByClusRoleIdxKey as arguments.
	 *
	 *		@param requiredSecClusRoleId
	 *
	 *		@return List&lt;SecureJpaSecClusRoleMemb&gt; of the found entities, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public List<SecureJpaSecClusRoleMemb> findByClusRoleIdx(@Param("secClusRoleId") ICFKeyHash384 requiredSecClusRoleId) {
		return( secure11SecClusRoleMembRepository.findByClusRoleIdx(requiredSecClusRoleId));
	}

	/**
	 *	ISecureSecClusRoleMembByClusRoleIdxKey entity list finder convenience method for object-cored access.
	 *
	 *		@param key The ISecureSecClusRoleMembByClusRoleIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public List<SecureJpaSecClusRoleMemb> findByClusRoleIdx(ISecureSecClusRoleMembByClusRoleIdxKey key) {
		return( secure11SecClusRoleMembRepository.findByClusRoleIdx(key.getRequiredSecClusRoleId()));
	}

	/**
	 *	Find zero or more entities into a List using the columns of the ISecureSecClusRoleMembByLoginIdxKey as arguments.
	 *
	 *		@param requiredLoginId
	 *
	 *		@return List&lt;SecureJpaSecClusRoleMemb&gt; of the found entities, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public List<SecureJpaSecClusRoleMemb> findByLoginIdx(@Param("loginId") String requiredLoginId) {
		return( secure11SecClusRoleMembRepository.findByLoginIdx(requiredLoginId));
	}

	/**
	 *	ISecureSecClusRoleMembByLoginIdxKey entity list finder convenience method for object-cored access.
	 *
	 *		@param key The ISecureSecClusRoleMembByLoginIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public List<SecureJpaSecClusRoleMemb> findByLoginIdx(ISecureSecClusRoleMembByLoginIdxKey key) {
		return( secure11SecClusRoleMembRepository.findByLoginIdx(key.getRequiredLoginId()));
	}

	// SecureSecClusRoleMemb specified lock-by-index methods

	/**
	 *	Argument-cored lock database entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredSecClusRoleId
	 *		@param requiredLoginId
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public SecureJpaSecClusRoleMemb lockByIdIdx(@Param("secClusRoleId") ICFKeyHash384 requiredSecClusRoleId,
		@Param("loginId") String requiredLoginId) {
		return( secure11SecClusRoleMembRepository.lockByIdIdx(requiredSecClusRoleId,
			requiredLoginId));
	}

	/**
	 *	ISecureSecClusRoleMembPKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public SecureJpaSecClusRoleMemb lockByIdIdx(ISecureSecClusRoleMembPKey key) {
		return( secure11SecClusRoleMembRepository.lockByIdIdx(key.getRequiredSecClusRoleId(), key.getRequiredLoginId()));
	}

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredSecClusRoleId
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public List<SecureJpaSecClusRoleMemb> lockByClusRoleIdx(@Param("secClusRoleId") ICFKeyHash384 requiredSecClusRoleId) {
		return( secure11SecClusRoleMembRepository.lockByClusRoleIdx(requiredSecClusRoleId));
	}

	/**
	 *	ISecureSecClusRoleMembByClusRoleIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public List<SecureJpaSecClusRoleMemb> lockByClusRoleIdx(ISecureSecClusRoleMembByClusRoleIdxKey key) {
		return( secure11SecClusRoleMembRepository.lockByClusRoleIdx(key.getRequiredSecClusRoleId()));
	}

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredLoginId
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public List<SecureJpaSecClusRoleMemb> lockByLoginIdx(@Param("loginId") String requiredLoginId) {
		return( secure11SecClusRoleMembRepository.lockByLoginIdx(requiredLoginId));
	}

	/**
	 *	ISecureSecClusRoleMembByLoginIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public List<SecureJpaSecClusRoleMemb> lockByLoginIdx(ISecureSecClusRoleMembByLoginIdxKey key) {
		return( secure11SecClusRoleMembRepository.lockByLoginIdx(key.getRequiredLoginId()));
	}

	// SecureSecClusRoleMemb specified delete-by-index methods

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredSecClusRoleId
	 *		@param requiredLoginId
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public void deleteByIdIdx(@Param("secClusRoleId") ICFKeyHash384 requiredSecClusRoleId,
		@Param("loginId") String requiredLoginId) {
		secure11SecClusRoleMembRepository.deleteByIdIdx(requiredSecClusRoleId,
			requiredLoginId);
	}

	/**
	 *	ISecureSecClusRoleMembByIdIdxKey based lock method for object-cored access.
	 *
	 *		@param key The ISecureSecClusRoleMembByIdIdxKey of the entity to be locked.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public void deleteByIdIdx(ISecureSecClusRoleMembPKey key) {
		secure11SecClusRoleMembRepository.deleteByIdIdx(key.getRequiredSecClusRoleId(), key.getRequiredLoginId());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredSecClusRoleId
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public void deleteByClusRoleIdx(@Param("secClusRoleId") ICFKeyHash384 requiredSecClusRoleId) {
		secure11SecClusRoleMembRepository.deleteByClusRoleIdx(requiredSecClusRoleId);
	}

	/**
	 *	ISecureSecClusRoleMembByClusRoleIdxKey based lock method for object-cored access.
	 *
	 *		@param key The ISecureSecClusRoleMembByClusRoleIdxKey of the entity to be locked.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public void deleteByClusRoleIdx(ISecureSecClusRoleMembByClusRoleIdxKey key) {
		secure11SecClusRoleMembRepository.deleteByClusRoleIdx(key.getRequiredSecClusRoleId());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredLoginId
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public void deleteByLoginIdx(@Param("loginId") String requiredLoginId) {
		secure11SecClusRoleMembRepository.deleteByLoginIdx(requiredLoginId);
	}

	/**
	 *	ISecureSecClusRoleMembByLoginIdxKey based lock method for object-cored access.
	 *
	 *		@param key The ISecureSecClusRoleMembByLoginIdxKey of the entity to be locked.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public void deleteByLoginIdx(ISecureSecClusRoleMembByLoginIdxKey key) {
		secure11SecClusRoleMembRepository.deleteByLoginIdx(key.getRequiredLoginId());
	}

}
