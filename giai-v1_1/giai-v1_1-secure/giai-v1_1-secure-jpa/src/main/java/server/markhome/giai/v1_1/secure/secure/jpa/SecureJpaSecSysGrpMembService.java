// Description: Java 25 Spring JPA Service for SecSysGrpMemb

/*
 *	server.markhome.giai.Secure
 *
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow
 *	
 *	Guided Intelligence Architecture Implementation 1.1 Secure - Security Services
 *	
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow mark.sobkow@gmail.com
 *	
 *	These files are part of Guided Intelligence Architecture Implementation Security Services.
 *	
 *	Licensed under the Apache License, Version 2.0 (the "License"); you may not use this
 *	file except in compliance with the License.  You may obtain a copy of the License at
 *	
 *	http://www.apache.org/licenses/LICENSE-2.0
 *	
 *	Yorkton Code Fractal Security Services is distributed in the hope that it will be useful,
 *	but WITHOUT ANY WARRANTY; without even the implied warranty of MERCHANTABILITY
 *	or FITNESS FOR A PARTICULAR PURPOSE express or implied unless required by
 *	Canadian Software Standards or International Law or Treaties.
 *	
 *	See the License for the specific language governing permissions and limitations under
 *	the License.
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

/**
 *	Service for the SecureSecSysGrpMemb entities defined in server.markhome.giai.v1_1.secure.secure.jpa
 *	using the SecureSecSysGrpMembRepository to access them.
 */
@Service("secure11JpaSecSysGrpMembService")
public class SecureJpaSecSysGrpMembService {

	@Autowired
	@Qualifier("secure11EntityManagerFactory")
	private LocalContainerEntityManagerFactoryBean secure11EntityManagerFactory;

	@Autowired
	private SecureJpaSecSysGrpMembRepository secure11SecSysGrpMembRepository;

	/**
	 *	Create an entity, generating any database keys required along the way.
	 *
	 *		@param	data	The entity to be instantiated; must be a specific instance of SecureJpaSecSysGrpMemb, not a subclass.
	 *
	 *		@return The updated/created entity.
	 */
	@Transactional(propagation = Propagation.REQUIRED,rollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public SecureJpaSecSysGrpMemb create(SecureJpaSecSysGrpMemb data) {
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
				"SecSysGrp",
				"SecSysGrp",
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
			if(data.getPKey() != null && secure11SecSysGrpMembRepository.existsById((SecureJpaSecSysGrpMembPKey)data.getPKey())) {
				return( (SecureJpaSecSysGrpMemb)(secure11SecSysGrpMembRepository.findById((SecureJpaSecSysGrpMembPKey)(data.getPKey())).get()));
			}
			if (data.getRequiredRevision() <= 0) {
				data.setRequiredRevision(1);
			}
			LocalDateTime now = LocalDateTime.now();
			data.setCreatedAt(now);
			data.setUpdatedAt(now);
			return secure11SecSysGrpMembRepository.save(data);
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
	public SecureJpaSecSysGrpMemb update(SecureJpaSecSysGrpMemb data) {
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
				"SecSysGrp",
				"SecSysGrp",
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
		SecureJpaSecSysGrpMemb existing = secure11SecSysGrpMembRepository.findById((SecureJpaSecSysGrpMembPKey)(data.getPKey()))
			.orElseThrow(() -> new CFCollisionDetectedException(getClass(), S_ProcName, data.getPKey()));
		if (existing.getRequiredRevision() != data.getRequiredRevision()) {
			throw new CFCollisionDetectedException(getClass(), S_ProcName, data.getPKey());
		}
		// Apply superior data relationships of SecureSecSysGrpMemb to existing object
		// Apply data columns of SecureSecSysGrpMemb to existing object
		// Update the audit columns
		data.setUpdatedAt(LocalDateTime.now());
		// Save the changes we've made
		return secure11SecSysGrpMembRepository.save(existing);
	}

	/**
	 *	Argument-cored find database instance for compatibility with the current MSS code factory code base.
	 *
	 *		@param requiredSecSysGrpId
	 *		@param requiredLoginId
	 *
	 *		@return The retrieved entity, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public SecureJpaSecSysGrpMemb find(@Param("secSysGrpId") ICFKeyHash256 requiredSecSysGrpId,
		@Param("loginId") String requiredLoginId) {
		return( secure11SecSysGrpMembRepository.get(requiredSecSysGrpId,
			requiredLoginId));
	}

	/**
	 *	ISecureSecSysGrpMembPKey based find method for object-cored access.
	 *
	 *		@param key The key of the entity to be find.
	 *
	 *		@return The entity find, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public SecureJpaSecSysGrpMemb find(ISecureSecSysGrpMembPKey key) {
		return( secure11SecSysGrpMembRepository.get(key.getRequiredSecSysGrpId(), key.getRequiredLoginId()));
	}

	/**
	 *	Retrieve all entities from the repository
	 *
	 *		@return The list of retrieved entities, which may be empty
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public List<SecureJpaSecSysGrpMemb> findAll() {
		return( secure11SecSysGrpMembRepository.findAll() );
	}

	// SecureSecSysGrpMemb specified index finders

	/**
	 *	Find zero or more entities into a List using the columns of the ISecureSecSysGrpMembBySysGrpIdxKey as arguments.
	 *
	 *		@param requiredSecSysGrpId
	 *
	 *		@return List&lt;SecureJpaSecSysGrpMemb&gt; of the found entities, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public List<SecureJpaSecSysGrpMemb> findBySysGrpIdx(@Param("secSysGrpId") ICFKeyHash256 requiredSecSysGrpId) {
		return( secure11SecSysGrpMembRepository.findBySysGrpIdx(requiredSecSysGrpId));
	}

	/**
	 *	ISecureSecSysGrpMembBySysGrpIdxKey entity list finder convenience method for object-cored access.
	 *
	 *		@param key The ISecureSecSysGrpMembBySysGrpIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public List<SecureJpaSecSysGrpMemb> findBySysGrpIdx(ISecureSecSysGrpMembBySysGrpIdxKey key) {
		return( secure11SecSysGrpMembRepository.findBySysGrpIdx(key.getRequiredSecSysGrpId()));
	}

	/**
	 *	Find zero or more entities into a List using the columns of the ISecureSecSysGrpMembByLoginIdxKey as arguments.
	 *
	 *		@param requiredLoginId
	 *
	 *		@return List&lt;SecureJpaSecSysGrpMemb&gt; of the found entities, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public List<SecureJpaSecSysGrpMemb> findByLoginIdx(@Param("loginId") String requiredLoginId) {
		return( secure11SecSysGrpMembRepository.findByLoginIdx(requiredLoginId));
	}

	/**
	 *	ISecureSecSysGrpMembByLoginIdxKey entity list finder convenience method for object-cored access.
	 *
	 *		@param key The ISecureSecSysGrpMembByLoginIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public List<SecureJpaSecSysGrpMemb> findByLoginIdx(ISecureSecSysGrpMembByLoginIdxKey key) {
		return( secure11SecSysGrpMembRepository.findByLoginIdx(key.getRequiredLoginId()));
	}

	// SecureSecSysGrpMemb specified lock-by-index methods

	/**
	 *	Argument-cored lock database entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredSecSysGrpId
	 *		@param requiredLoginId
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public SecureJpaSecSysGrpMemb lockByIdIdx(@Param("secSysGrpId") ICFKeyHash256 requiredSecSysGrpId,
		@Param("loginId") String requiredLoginId) {
		return( secure11SecSysGrpMembRepository.lockByIdIdx(requiredSecSysGrpId,
			requiredLoginId));
	}

	/**
	 *	ISecureSecSysGrpMembPKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public SecureJpaSecSysGrpMemb lockByIdIdx(ISecureSecSysGrpMembPKey key) {
		return( secure11SecSysGrpMembRepository.lockByIdIdx(key.getRequiredSecSysGrpId(), key.getRequiredLoginId()));
	}

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredSecSysGrpId
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public List<SecureJpaSecSysGrpMemb> lockBySysGrpIdx(@Param("secSysGrpId") ICFKeyHash256 requiredSecSysGrpId) {
		return( secure11SecSysGrpMembRepository.lockBySysGrpIdx(requiredSecSysGrpId));
	}

	/**
	 *	ISecureSecSysGrpMembBySysGrpIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public List<SecureJpaSecSysGrpMemb> lockBySysGrpIdx(ISecureSecSysGrpMembBySysGrpIdxKey key) {
		return( secure11SecSysGrpMembRepository.lockBySysGrpIdx(key.getRequiredSecSysGrpId()));
	}

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredLoginId
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public List<SecureJpaSecSysGrpMemb> lockByLoginIdx(@Param("loginId") String requiredLoginId) {
		return( secure11SecSysGrpMembRepository.lockByLoginIdx(requiredLoginId));
	}

	/**
	 *	ISecureSecSysGrpMembByLoginIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public List<SecureJpaSecSysGrpMemb> lockByLoginIdx(ISecureSecSysGrpMembByLoginIdxKey key) {
		return( secure11SecSysGrpMembRepository.lockByLoginIdx(key.getRequiredLoginId()));
	}

	// SecureSecSysGrpMemb specified delete-by-index methods

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredSecSysGrpId
	 *		@param requiredLoginId
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public void deleteByIdIdx(@Param("secSysGrpId") ICFKeyHash256 requiredSecSysGrpId,
		@Param("loginId") String requiredLoginId) {
		secure11SecSysGrpMembRepository.deleteByIdIdx(requiredSecSysGrpId,
			requiredLoginId);
	}

	/**
	 *	ISecureSecSysGrpMembByIdIdxKey based lock method for object-cored access.
	 *
	 *		@param key The ISecureSecSysGrpMembByIdIdxKey of the entity to be locked.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public void deleteByIdIdx(ISecureSecSysGrpMembPKey key) {
		secure11SecSysGrpMembRepository.deleteByIdIdx(key.getRequiredSecSysGrpId(), key.getRequiredLoginId());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredSecSysGrpId
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public void deleteBySysGrpIdx(@Param("secSysGrpId") ICFKeyHash256 requiredSecSysGrpId) {
		secure11SecSysGrpMembRepository.deleteBySysGrpIdx(requiredSecSysGrpId);
	}

	/**
	 *	ISecureSecSysGrpMembBySysGrpIdxKey based lock method for object-cored access.
	 *
	 *		@param key The ISecureSecSysGrpMembBySysGrpIdxKey of the entity to be locked.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public void deleteBySysGrpIdx(ISecureSecSysGrpMembBySysGrpIdxKey key) {
		secure11SecSysGrpMembRepository.deleteBySysGrpIdx(key.getRequiredSecSysGrpId());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredLoginId
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public void deleteByLoginIdx(@Param("loginId") String requiredLoginId) {
		secure11SecSysGrpMembRepository.deleteByLoginIdx(requiredLoginId);
	}

	/**
	 *	ISecureSecSysGrpMembByLoginIdxKey based lock method for object-cored access.
	 *
	 *		@param key The ISecureSecSysGrpMembByLoginIdxKey of the entity to be locked.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public void deleteByLoginIdx(ISecureSecSysGrpMembByLoginIdxKey key) {
		secure11SecSysGrpMembRepository.deleteByLoginIdx(key.getRequiredLoginId());
	}

}
