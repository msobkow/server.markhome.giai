// Description: Java 25 Spring JPA Service for SecClusRole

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
 *	Service for the SecureSecClusRole entities defined in server.markhome.giai.v1_1.secure.secure.jpa
 *	using the SecureSecClusRoleRepository to access them.
 */
@Service("secure11JpaSecClusRoleService")
public class SecureJpaSecClusRoleService {

	@Autowired
	@Qualifier("secure11EntityManagerFactory")
	private LocalContainerEntityManagerFactoryBean secure11EntityManagerFactory;

	@Autowired
	private SecureJpaSecClusRoleRepository secure11SecClusRoleRepository;

	/**
	 *	Create an entity, generating any database keys required along the way.
	 *
	 *		@param	data	The entity to be instantiated; must be a specific instance of SecureJpaSecClusRole, not a subclass.
	 *
	 *		@return The updated/created entity.
	 */
	@Transactional(propagation = Propagation.REQUIRED,rollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public SecureJpaSecClusRole create(SecureJpaSecClusRole data) {
		final String S_ProcName = "create";
		if (data == null) {
			return( null );
		}
		ICFKeyHash384 originalRequiredSecClusRoleId = data.getRequiredSecClusRoleId();
		boolean generatedRequiredSecClusRoleId = false;
		if (data.getRequiredOwnerCluster() == null) {
			throw new CFUnresolvedRelationException(getClass(),
				S_ProcName,
				"Owner",
				"Owner",
				"data.requiredOwnerCluster",
				"data.requiredOwnerCluster",
				"Cluster",
				"Cluster",
				null);
		}
		if (data.getRequiredContainerSysRole() == null) {
			throw new CFUnresolvedRelationException(getClass(),
				S_ProcName,
				"Container",
				"Container",
				"data.requiredContainerSysRole",
				"data.requiredContainerSysRole",
				"SecSysGrp",
				"SecSysGrp",
				null);
		}
		if(data.getRequiredClusterId() == null || data.getRequiredClusterId().isNull()) {
			throw new CFNullArgumentException(getClass(),
				S_ProcName,
				0,
				"data.requiredClusterId");
		}
		if(data.getRequiredName() == null) {
			throw new CFNullArgumentException(getClass(),
				S_ProcName,
				0,
				"data.requiredName");
		}
		try {
			if(data.getPKey() != null && !data.getPKey().isNull() && secure11SecClusRoleRepository.existsById(($implCommaIJavaOptAtomType$)data.getPKey())) {
				return( (SecureJpaSecClusRole)(secure11SecClusRoleRepository.findById(($implCommaIJavaOptAtomType$)(data.getPKey())).get()));
			}
			if (data.getRequiredRevision() <= 0) {
				data.setRequiredRevision(1);
			}
			if (data.getRequiredSecClusRoleId() == null || data.getRequiredSecClusRoleId().isNull()) {
				data.setRequiredSecClusRoleId(new CFDbKeyHash384(0));
				generatedRequiredSecClusRoleId = true;
			}
			LocalDateTime now = LocalDateTime.now();
			data.setCreatedAt(now);
			data.setUpdatedAt(now);
			return secure11SecClusRoleRepository.save(data);
		}
		catch(Exception ex) {
				if(generatedRequiredSecClusRoleId) {
					data.setRequiredSecClusRoleId(originalRequiredSecClusRoleId);
				}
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
	public SecureJpaSecClusRole update(SecureJpaSecClusRole data) {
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
		if (data.getRequiredOwnerCluster() == null) {
			throw new CFUnresolvedRelationException(getClass(),
				S_ProcName,
				"Owner",
				"Owner",
				"data.requiredOwnerCluster",
				"data.requiredOwnerCluster",
				"Cluster",
				"Cluster",
				null);
		}
		if (data.getRequiredContainerSysRole() == null) {
			throw new CFUnresolvedRelationException(getClass(),
				S_ProcName,
				"Container",
				"Container",
				"data.requiredContainerSysRole",
				"data.requiredContainerSysRole",
				"SecSysGrp",
				"SecSysGrp",
				null);
		}
		if(data.getRequiredClusterId() == null || data.getRequiredClusterId().isNull()) {
			throw new CFNullArgumentException(getClass(),
				S_ProcName,
				0,
				"data.requiredClusterId");
		}
		if(data.getRequiredName() == null) {
			throw new CFNullArgumentException(getClass(),
				S_ProcName,
				0,
				"data.requiredName");
		}
		// Ensure the entity exists and that the revision matches
		SecureJpaSecClusRole existing = secure11SecClusRoleRepository.findById(($implCommaIJavaOptAtomType$)(data.getPKey()))
			.orElseThrow(() -> new CFCollisionDetectedException(getClass(), S_ProcName, data.getPKey()));
		if (existing.getRequiredRevision() != data.getRequiredRevision()) {
			throw new CFCollisionDetectedException(getClass(), S_ProcName, data.getPKey());
		}
		// Apply superior data relationships of SecureSecClusRole to existing object
		existing.setRequiredOwnerCluster(data.getRequiredOwnerCluster());
		existing.setRequiredContainerSysRole(data.getRequiredContainerSysRole());
		// Apply data columns of SecureSecClusRole to existing object
		existing.setRequiredClusterId(data.getRequiredClusterId());
		existing.setRequiredName(data.getRequiredName());
		// Update the audit columns
		data.setUpdatedAt(LocalDateTime.now());
		// Save the changes we've made
		return secure11SecClusRoleRepository.save(existing);
	}

	/**
	 *	Argument-cored find database instance for compatibility with the current MSS code factory code base.
	 *
	 *		@param requiredSecClusRoleId
	 *
	 *		@return The retrieved entity, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public SecureJpaSecClusRole find(@Param("secClusRoleId") ICFKeyHash384 requiredSecClusRoleId) {
		return( secure11SecClusRoleRepository.get(requiredSecClusRoleId));
	}

	/**
	 *	Retrieve all entities from the repository
	 *
	 *		@return The list of retrieved entities, which may be empty
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public List<SecureJpaSecClusRole> findAll() {
		return( secure11SecClusRoleRepository.findAll() );
	}

	// SecureSecClusRole specified index finders

	/**
	 *	Find zero or more entities into a List using the columns of the ISecureSecClusRoleByClusterIdxKey as arguments.
	 *
	 *		@param requiredClusterId
	 *
	 *		@return List&lt;SecureJpaSecClusRole&gt; of the found entities, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public List<SecureJpaSecClusRole> findByClusterIdx(@Param("clusterId") ICFKeyHash384 requiredClusterId) {
		return( secure11SecClusRoleRepository.findByClusterIdx(requiredClusterId));
	}

	/**
	 *	ISecureSecClusRoleByClusterIdxKey entity list finder convenience method for object-cored access.
	 *
	 *		@param key The ISecureSecClusRoleByClusterIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public List<SecureJpaSecClusRole> findByClusterIdx(ISecureSecClusRoleByClusterIdxKey key) {
		return( secure11SecClusRoleRepository.findByClusterIdx(key.getRequiredClusterId()));
	}

	/**
	 *	Find zero or more entities into a List using the columns of the ISecureSecClusRoleByNameIdxKey as arguments.
	 *
	 *		@param requiredName
	 *
	 *		@return List&lt;SecureJpaSecClusRole&gt; of the found entities, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public List<SecureJpaSecClusRole> findByNameIdx(@Param("name") String requiredName) {
		return( secure11SecClusRoleRepository.findByNameIdx(requiredName));
	}

	/**
	 *	ISecureSecClusRoleByNameIdxKey entity list finder convenience method for object-cored access.
	 *
	 *		@param key The ISecureSecClusRoleByNameIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public List<SecureJpaSecClusRole> findByNameIdx(ISecureSecClusRoleByNameIdxKey key) {
		return( secure11SecClusRoleRepository.findByNameIdx(key.getRequiredName()));
	}

	/**
	 *	Find an entity using the columns of the ISecureSecClusRoleByUNameIdxKey as arguments.
	 *
	 *		@param requiredClusterId
	 *		@param requiredName
	 *
	 *		@return The found entity, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public SecureJpaSecClusRole findByUNameIdx(@Param("clusterId") ICFKeyHash384 requiredClusterId,
		@Param("name") String requiredName) {
		return( secure11SecClusRoleRepository.findByUNameIdx(requiredClusterId,
			requiredName));
	}

	/**
	 *	ISecureSecClusRoleByUNameIdxKey entity finder convenience method for object-cored access.
	 *
	 *		@param key The ISecureSecClusRoleByUNameIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public SecureJpaSecClusRole findByUNameIdx(ISecureSecClusRoleByUNameIdxKey key) {
		return( secure11SecClusRoleRepository.findByUNameIdx(key.getRequiredClusterId(), key.getRequiredName()));
	}

	// SecureSecClusRole specified lock-by-index methods

	/**
	 *	Argument-cored lock database entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredSecClusRoleId
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public SecureJpaSecClusRole lockByIdIdx(@Param("secClusRoleId") ICFKeyHash384 requiredSecClusRoleId) {
		return( secure11SecClusRoleRepository.lockByIdIdx(requiredSecClusRoleId));
	}

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredClusterId
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public List<SecureJpaSecClusRole> lockByClusterIdx(@Param("clusterId") ICFKeyHash384 requiredClusterId) {
		return( secure11SecClusRoleRepository.lockByClusterIdx(requiredClusterId));
	}

	/**
	 *	ISecureSecClusRoleByClusterIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public List<SecureJpaSecClusRole> lockByClusterIdx(ISecureSecClusRoleByClusterIdxKey key) {
		return( secure11SecClusRoleRepository.lockByClusterIdx(key.getRequiredClusterId()));
	}

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredName
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public List<SecureJpaSecClusRole> lockByNameIdx(@Param("name") String requiredName) {
		return( secure11SecClusRoleRepository.lockByNameIdx(requiredName));
	}

	/**
	 *	ISecureSecClusRoleByNameIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public List<SecureJpaSecClusRole> lockByNameIdx(ISecureSecClusRoleByNameIdxKey key) {
		return( secure11SecClusRoleRepository.lockByNameIdx(key.getRequiredName()));
	}

	/**
	 *	Argument-cored lock database entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredClusterId
	 *		@param requiredName
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public SecureJpaSecClusRole lockByUNameIdx(@Param("clusterId") ICFKeyHash384 requiredClusterId,
		@Param("name") String requiredName) {
		return( secure11SecClusRoleRepository.lockByUNameIdx(requiredClusterId,
			requiredName));
	}

	/**
	 *	ISecureSecClusRoleByUNameIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public SecureJpaSecClusRole lockByUNameIdx(ISecureSecClusRoleByUNameIdxKey key) {
		return( secure11SecClusRoleRepository.lockByUNameIdx(key.getRequiredClusterId(), key.getRequiredName()));
	}

	// SecureSecClusRole specified delete-by-index methods

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredSecClusRoleId
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public void deleteByIdIdx(@Param("secClusRoleId") ICFKeyHash384 requiredSecClusRoleId) {
		secure11SecClusRoleRepository.deleteByIdIdx(requiredSecClusRoleId);
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredClusterId
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public void deleteByClusterIdx(@Param("clusterId") ICFKeyHash384 requiredClusterId) {
		secure11SecClusRoleRepository.deleteByClusterIdx(requiredClusterId);
	}

	/**
	 *	ISecureSecClusRoleByClusterIdxKey based lock method for object-cored access.
	 *
	 *		@param key The ISecureSecClusRoleByClusterIdxKey of the entity to be locked.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public void deleteByClusterIdx(ISecureSecClusRoleByClusterIdxKey key) {
		secure11SecClusRoleRepository.deleteByClusterIdx(key.getRequiredClusterId());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredName
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public void deleteByNameIdx(@Param("name") String requiredName) {
		secure11SecClusRoleRepository.deleteByNameIdx(requiredName);
	}

	/**
	 *	ISecureSecClusRoleByNameIdxKey based lock method for object-cored access.
	 *
	 *		@param key The ISecureSecClusRoleByNameIdxKey of the entity to be locked.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public void deleteByNameIdx(ISecureSecClusRoleByNameIdxKey key) {
		secure11SecClusRoleRepository.deleteByNameIdx(key.getRequiredName());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredClusterId
	 *		@param requiredName
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public void deleteByUNameIdx(@Param("clusterId") ICFKeyHash384 requiredClusterId,
		@Param("name") String requiredName) {
		secure11SecClusRoleRepository.deleteByUNameIdx(requiredClusterId,
			requiredName);
	}

	/**
	 *	ISecureSecClusRoleByUNameIdxKey based lock method for object-cored access.
	 *
	 *		@param key The ISecureSecClusRoleByUNameIdxKey of the entity to be locked.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public void deleteByUNameIdx(ISecureSecClusRoleByUNameIdxKey key) {
		secure11SecClusRoleRepository.deleteByUNameIdx(key.getRequiredClusterId(), key.getRequiredName());
	}

}
