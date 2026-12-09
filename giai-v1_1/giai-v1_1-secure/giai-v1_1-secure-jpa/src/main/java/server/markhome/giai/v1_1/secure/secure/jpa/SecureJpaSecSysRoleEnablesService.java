// Description: Java 25 Spring JPA Service for SecSysRoleEnables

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
 *	Service for the SecureSecSysRoleEnables entities defined in server.markhome.giai.v1_1.secure.secure.jpa
 *	using the SecureSecSysRoleEnablesRepository to access them.
 */
@Service("secure11JpaSecSysRoleEnablesService")
public class SecureJpaSecSysRoleEnablesService {

	@Autowired
	@Qualifier("secure11EntityManagerFactory")
	private LocalContainerEntityManagerFactoryBean secure11EntityManagerFactory;

	@Autowired
	private SecureJpaSecSysRoleEnablesRepository secure11SecSysRoleEnablesRepository;

	/**
	 *	Create an entity, generating any database keys required along the way.
	 *
	 *		@param	data	The entity to be instantiated; must be a specific instance of SecureJpaSecSysRoleEnables, not a subclass.
	 *
	 *		@return The updated/created entity.
	 */
	@Transactional(propagation = Propagation.REQUIRED,rollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public SecureJpaSecSysRoleEnables create(SecureJpaSecSysRoleEnables data) {
		final String S_ProcName = "create";
		if (data == null) {
			return( null );
		}
		if (data.getRequiredContainerSysRole() == null) {
			throw new CFUnresolvedRelationException(getClass(),
				S_ProcName,
				"Container",
				"Container",
				"data.requiredContainerSysRole",
				"data.requiredContainerSysRole",
				"SecSysRole",
				"SecSysRole",
				null);
		}
		if (data.getRequiredParentEnableGroup() == null) {
			throw new CFUnresolvedRelationException(getClass(),
				S_ProcName,
				"Parent",
				"Parent",
				"data.requiredParentEnableGroup",
				"data.requiredParentEnableGroup",
				"SecSysGrp",
				"SecSysGrp",
				null);
		}
		try {
			if(data.getPKey() != null && secure11SecSysRoleEnablesRepository.existsById((SecureJpaSecSysRoleEnablesPKey)data.getPKey())) {
				return( (SecureJpaSecSysRoleEnables)(secure11SecSysRoleEnablesRepository.findById((SecureJpaSecSysRoleEnablesPKey)(data.getPKey())).get()));
			}
			if (data.getRequiredRevision() <= 0) {
				data.setRequiredRevision(1);
			}
			LocalDateTime now = LocalDateTime.now();
			data.setCreatedAt(now);
			data.setUpdatedAt(now);
			return secure11SecSysRoleEnablesRepository.save(data);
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
	public SecureJpaSecSysRoleEnables update(SecureJpaSecSysRoleEnables data) {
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
		if (data.getRequiredContainerSysRole() == null) {
			throw new CFUnresolvedRelationException(getClass(),
				S_ProcName,
				"Container",
				"Container",
				"data.requiredContainerSysRole",
				"data.requiredContainerSysRole",
				"SecSysRole",
				"SecSysRole",
				null);
		}
		if (data.getRequiredParentEnableGroup() == null) {
			throw new CFUnresolvedRelationException(getClass(),
				S_ProcName,
				"Parent",
				"Parent",
				"data.requiredParentEnableGroup",
				"data.requiredParentEnableGroup",
				"SecSysGrp",
				"SecSysGrp",
				null);
		}
		// Ensure the entity exists and that the revision matches
		SecureJpaSecSysRoleEnables existing = secure11SecSysRoleEnablesRepository.findById((SecureJpaSecSysRoleEnablesPKey)(data.getPKey()))
			.orElseThrow(() -> new CFCollisionDetectedException(getClass(), S_ProcName, data.getPKey()));
		if (existing.getRequiredRevision() != data.getRequiredRevision()) {
			throw new CFCollisionDetectedException(getClass(), S_ProcName, data.getPKey());
		}
		// Apply superior data relationships of SecureSecSysRoleEnables to existing object
		// Apply data columns of SecureSecSysRoleEnables to existing object
		// Update the audit columns
		data.setUpdatedAt(LocalDateTime.now());
		// Save the changes we've made
		return secure11SecSysRoleEnablesRepository.save(existing);
	}

	/**
	 *	Argument-cored find database instance for compatibility with the current MSS code factory code base.
	 *
	 *		@param requiredSecSysRoleId
	 *		@param requiredEnableName
	 *
	 *		@return The retrieved entity, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public SecureJpaSecSysRoleEnables find(@Param("secSysRoleId") ICFKeyHash384 requiredSecSysRoleId,
		@Param("enableName") String requiredEnableName) {
		return( secure11SecSysRoleEnablesRepository.get(requiredSecSysRoleId,
			requiredEnableName));
	}

	/**
	 *	ISecureSecSysRoleEnablesPKey based find method for object-cored access.
	 *
	 *		@param key The key of the entity to be find.
	 *
	 *		@return The entity find, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public SecureJpaSecSysRoleEnables find(ISecureSecSysRoleEnablesPKey key) {
		return( secure11SecSysRoleEnablesRepository.get(key.getRequiredSecSysRoleId(), key.getRequiredEnableName()));
	}

	/**
	 *	Retrieve all entities from the repository
	 *
	 *		@return The list of retrieved entities, which may be empty
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public List<SecureJpaSecSysRoleEnables> findAll() {
		return( secure11SecSysRoleEnablesRepository.findAll() );
	}

	// SecureSecSysRoleEnables specified index finders

	/**
	 *	Find zero or more entities into a List using the columns of the ISecureSecSysRoleEnablesBySysRoleIdxKey as arguments.
	 *
	 *		@param requiredSecSysRoleId
	 *
	 *		@return List&lt;SecureJpaSecSysRoleEnables&gt; of the found entities, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public List<SecureJpaSecSysRoleEnables> findBySysRoleIdx(@Param("secSysRoleId") ICFKeyHash384 requiredSecSysRoleId) {
		return( secure11SecSysRoleEnablesRepository.findBySysRoleIdx(requiredSecSysRoleId));
	}

	/**
	 *	ISecureSecSysRoleEnablesBySysRoleIdxKey entity list finder convenience method for object-cored access.
	 *
	 *		@param key The ISecureSecSysRoleEnablesBySysRoleIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public List<SecureJpaSecSysRoleEnables> findBySysRoleIdx(ISecureSecSysRoleEnablesBySysRoleIdxKey key) {
		return( secure11SecSysRoleEnablesRepository.findBySysRoleIdx(key.getRequiredSecSysRoleId()));
	}

	/**
	 *	Find zero or more entities into a List using the columns of the ISecureSecSysRoleEnablesByNameIdxKey as arguments.
	 *
	 *		@param requiredEnableName
	 *
	 *		@return List&lt;SecureJpaSecSysRoleEnables&gt; of the found entities, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public List<SecureJpaSecSysRoleEnables> findByNameIdx(@Param("enableName") String requiredEnableName) {
		return( secure11SecSysRoleEnablesRepository.findByNameIdx(requiredEnableName));
	}

	/**
	 *	ISecureSecSysRoleEnablesByNameIdxKey entity list finder convenience method for object-cored access.
	 *
	 *		@param key The ISecureSecSysRoleEnablesByNameIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public List<SecureJpaSecSysRoleEnables> findByNameIdx(ISecureSecSysRoleEnablesByNameIdxKey key) {
		return( secure11SecSysRoleEnablesRepository.findByNameIdx(key.getRequiredEnableName()));
	}

	// SecureSecSysRoleEnables specified lock-by-index methods

	/**
	 *	Argument-cored lock database entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredSecSysRoleId
	 *		@param requiredEnableName
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public SecureJpaSecSysRoleEnables lockByIdIdx(@Param("secSysRoleId") ICFKeyHash384 requiredSecSysRoleId,
		@Param("enableName") String requiredEnableName) {
		return( secure11SecSysRoleEnablesRepository.lockByIdIdx(requiredSecSysRoleId,
			requiredEnableName));
	}

	/**
	 *	ISecureSecSysRoleEnablesPKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public SecureJpaSecSysRoleEnables lockByIdIdx(ISecureSecSysRoleEnablesPKey key) {
		return( secure11SecSysRoleEnablesRepository.lockByIdIdx(key.getRequiredSecSysRoleId(), key.getRequiredEnableName()));
	}

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredSecSysRoleId
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public List<SecureJpaSecSysRoleEnables> lockBySysRoleIdx(@Param("secSysRoleId") ICFKeyHash384 requiredSecSysRoleId) {
		return( secure11SecSysRoleEnablesRepository.lockBySysRoleIdx(requiredSecSysRoleId));
	}

	/**
	 *	ISecureSecSysRoleEnablesBySysRoleIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public List<SecureJpaSecSysRoleEnables> lockBySysRoleIdx(ISecureSecSysRoleEnablesBySysRoleIdxKey key) {
		return( secure11SecSysRoleEnablesRepository.lockBySysRoleIdx(key.getRequiredSecSysRoleId()));
	}

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredEnableName
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public List<SecureJpaSecSysRoleEnables> lockByNameIdx(@Param("enableName") String requiredEnableName) {
		return( secure11SecSysRoleEnablesRepository.lockByNameIdx(requiredEnableName));
	}

	/**
	 *	ISecureSecSysRoleEnablesByNameIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public List<SecureJpaSecSysRoleEnables> lockByNameIdx(ISecureSecSysRoleEnablesByNameIdxKey key) {
		return( secure11SecSysRoleEnablesRepository.lockByNameIdx(key.getRequiredEnableName()));
	}

	// SecureSecSysRoleEnables specified delete-by-index methods

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredSecSysRoleId
	 *		@param requiredEnableName
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public void deleteByIdIdx(@Param("secSysRoleId") ICFKeyHash384 requiredSecSysRoleId,
		@Param("enableName") String requiredEnableName) {
		secure11SecSysRoleEnablesRepository.deleteByIdIdx(requiredSecSysRoleId,
			requiredEnableName);
	}

	/**
	 *	ISecureSecSysRoleEnablesByIdIdxKey based lock method for object-cored access.
	 *
	 *		@param key The ISecureSecSysRoleEnablesByIdIdxKey of the entity to be locked.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public void deleteByIdIdx(ISecureSecSysRoleEnablesPKey key) {
		secure11SecSysRoleEnablesRepository.deleteByIdIdx(key.getRequiredSecSysRoleId(), key.getRequiredEnableName());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredSecSysRoleId
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public void deleteBySysRoleIdx(@Param("secSysRoleId") ICFKeyHash384 requiredSecSysRoleId) {
		secure11SecSysRoleEnablesRepository.deleteBySysRoleIdx(requiredSecSysRoleId);
	}

	/**
	 *	ISecureSecSysRoleEnablesBySysRoleIdxKey based lock method for object-cored access.
	 *
	 *		@param key The ISecureSecSysRoleEnablesBySysRoleIdxKey of the entity to be locked.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public void deleteBySysRoleIdx(ISecureSecSysRoleEnablesBySysRoleIdxKey key) {
		secure11SecSysRoleEnablesRepository.deleteBySysRoleIdx(key.getRequiredSecSysRoleId());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredEnableName
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public void deleteByNameIdx(@Param("enableName") String requiredEnableName) {
		secure11SecSysRoleEnablesRepository.deleteByNameIdx(requiredEnableName);
	}

	/**
	 *	ISecureSecSysRoleEnablesByNameIdxKey based lock method for object-cored access.
	 *
	 *		@param key The ISecureSecSysRoleEnablesByNameIdxKey of the entity to be locked.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public void deleteByNameIdx(ISecureSecSysRoleEnablesByNameIdxKey key) {
		secure11SecSysRoleEnablesRepository.deleteByNameIdx(key.getRequiredEnableName());
	}

}
