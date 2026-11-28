// Description: Java 25 Spring JPA Service for SecGrpMemb

/*
 *	server.markhome.giai.GiKb
 *
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow
 *	
 *	Guided Intelligence Architecture Implementation 1.1 Fractal GiKb
 *	
 *	Copyright 2016-2027 Mark Stephen Sobkow
 *	
 *	This file is part of the Guided Intelligence Architecture Implementation 1.1 Fractal GiKb.
 *	
 *	Guided Intelligence Architecture Implementation Fractal GiKb is available under dual commercial
 *	license from Mark Stephen Sobkow, or under the terms of the GNU General Public License, Version 3
 *	or later with classpath exception.
 *	
 *	Yorkton Code Fractal GiKb is free software: you can redistribute it and/or
 *	modify it under the terms of the GNU General Public License as published by the Free
 *	Software Foundation, either version 3 of the License, or (at your option) any later version.
 *	
 *	Guided Intelligence Architecture Implementation Fractal GiKb is distributed in the hope that it will be useful,
 *	but WITHOUT ANY WARRANTY; without even the implied warranty of MERCHANTABILITY or FITNESS FOR A
 *	PARTICULAR PURPOSE express or implied unless required by Canadian Software Standards or
 *	International Law and Treaties.
 *	
 *	You should have received a copy of the GNU General Public License along with
 *	Guided Intelligence Architecture Implementation Fractal GiKb.  If not, see https://www.gnu.org/licenses/.
 *	
 *	If you wish to modify and use this code without publishing your changes,
 *	or integrate it with proprietary code, please contact Mark Stephen Sobkow
 *	for a commercial license at mark.sobkow@gmail.com
 */

package server.markhome.giai.v1_1.gikb.gikb.jpa;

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
import server.markhome.giai.v1_1.gikb.gikb.*;

/**
 *	Service for the GiKbSecGrpMemb entities defined in server.markhome.giai.v1_1.gikb.gikb.jpa
 *	using the GiKbSecGrpMembRepository to access them.
 */
@Service("gikb11JpaSecGrpMembService")
public class GiKbJpaSecGrpMembService {

	@Autowired
	@Qualifier("gikb11EntityManagerFactory")
	private LocalContainerEntityManagerFactoryBean gikb11EntityManagerFactory;

	@Autowired
	private GiKbJpaSecGrpMembRepository gikb11SecGrpMembRepository;

	/**
	 *	Create an entity, generating any database keys required along the way.
	 *
	 *		@param	data	The entity to be instantiated; must be a specific instance of GiKbJpaSecGrpMemb, not a subclass.
	 *
	 *		@return The updated/created entity.
	 */
	@Transactional(propagation = Propagation.REQUIRED,rollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaSecGrpMemb create(GiKbJpaSecGrpMemb data) {
		final String S_ProcName = "create";
		if (data == null) {
			return( null );
		}
		long originalRequiredSecGrpMembId = data.getPKey().getRequiredSecGrpMembId();
		boolean generatedRequiredSecGrpMembId = false;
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
		if (data.getRequiredContainerGroup() == null) {
			throw new CFUnresolvedRelationException(getClass(),
				S_ProcName,
				"Container",
				"Container",
				"data.requiredContainerGroup",
				"data.requiredContainerGroup",
				"SecGroup",
				"SecGroup",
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
		if( data.getRequiredSecGroupId() < IGiKbSecGrpMemb.SECGROUPID_MIN_VALUE ) {
			throw new CFArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"getRequiredSecGroupId()",
				data.getRequiredSecGroupId(),
				IGiKbSecGrpMemb.SECGROUPID_MIN_VALUE );
		}
		if(data.getRequiredSecUserId() == null) {
			throw new CFNullArgumentException(getClass(),
				S_ProcName,
				0,
				"data.requiredSecUserId");
		}
		try {
			if(data.getPKey() != null && gikb11SecGrpMembRepository.existsById((GiKbJpaSecGrpMembPKey)data.getPKey())) {
				return( (GiKbJpaSecGrpMemb)(gikb11SecGrpMembRepository.findById((GiKbJpaSecGrpMembPKey)(data.getPKey())).get()));
			}
			if (data.getRequiredRevision() <= 0) {
				data.setRequiredRevision(1);
			}
			LocalDateTime now = LocalDateTime.now();
			data.setCreatedAt(now);
			data.setUpdatedAt(now);
			return gikb11SecGrpMembRepository.save(data);
		}
		catch(Exception ex) {
				if(generatedRequiredSecGrpMembId) {
					data.setRequiredSecGrpMembId(originalRequiredSecGrpMembId);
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
	@Transactional(propagation = Propagation.REQUIRED,rollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaSecGrpMemb update(GiKbJpaSecGrpMemb data) {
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
		if (data.getRequiredContainerGroup() == null) {
			throw new CFUnresolvedRelationException(getClass(),
				S_ProcName,
				"Container",
				"Container",
				"data.requiredContainerGroup",
				"data.requiredContainerGroup",
				"SecGroup",
				"SecGroup",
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
		if( data.getRequiredSecGroupId() < IGiKbSecGrpMemb.SECGROUPID_MIN_VALUE ) {
			throw new CFArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"getRequiredSecGroupId()",
				data.getRequiredSecGroupId(),
				IGiKbSecGrpMemb.SECGROUPID_MIN_VALUE );
		}
		if(data.getRequiredSecUserId() == null) {
			throw new CFNullArgumentException(getClass(),
				S_ProcName,
				0,
				"data.requiredSecUserId");
		}
		// Ensure the entity exists and that the revision matches
		GiKbJpaSecGrpMemb existing = gikb11SecGrpMembRepository.findById((GiKbJpaSecGrpMembPKey)(data.getPKey()))
			.orElseThrow(() -> new CFCollisionDetectedException(getClass(), S_ProcName, data.getPKey()));
		if (existing.getRequiredRevision() != data.getRequiredRevision()) {
			throw new CFCollisionDetectedException(getClass(), S_ProcName, data.getPKey());
		}
		// Apply superior data relationships of GiKbSecGrpMemb to existing object
		existing.setRequiredContainerGroup(data.getRequiredContainerGroup());
		existing.setRequiredParentUser(data.getRequiredParentUser());
		// Apply data columns of GiKbSecGrpMemb to existing object
		existing.setRequiredSecGroupId(data.getRequiredSecGroupId());
		existing.setRequiredSecUserId(data.getRequiredSecUserId());
		// Update the audit columns
		data.setUpdatedAt(LocalDateTime.now());
		// Save the changes we've made
		return gikb11SecGrpMembRepository.save(existing);
	}

	/**
	 *	Argument-cored find database instance for compatibility with the current MSS code factory code base.
	 *
	 *		@param requiredClusterId
	 *		@param requiredSecGrpMembId
	 *
	 *		@return The retrieved entity, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaSecGrpMemb find(@Param("clusterId") long requiredClusterId,
		@Param("secGrpMembId") long requiredSecGrpMembId) {
		return( gikb11SecGrpMembRepository.get(requiredClusterId,
			requiredSecGrpMembId));
	}

	/**
	 *	IGiKbSecGrpMembPKey based find method for object-cored access.
	 *
	 *		@param key The key of the entity to be find.
	 *
	 *		@return The entity find, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaSecGrpMemb find(IGiKbSecGrpMembPKey key) {
		return( gikb11SecGrpMembRepository.get(key.getRequiredClusterId(), key.getRequiredSecGrpMembId()));
	}

	/**
	 *	Retrieve all entities from the repository
	 *
	 *		@return The list of retrieved entities, which may be empty
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaSecGrpMemb> findAll() {
		return( gikb11SecGrpMembRepository.findAll() );
	}

	// GiKbSecGrpMemb specified index finders

	/**
	 *	Find zero or more entities into a List using the columns of the IGiKbSecGrpMembByClusterIdxKey as arguments.
	 *
	 *		@param requiredClusterId
	 *
	 *		@return List&lt;GiKbJpaSecGrpMemb&gt; of the found entities, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaSecGrpMemb> findByClusterIdx(@Param("clusterId") long requiredClusterId) {
		return( gikb11SecGrpMembRepository.findByClusterIdx(requiredClusterId));
	}

	/**
	 *	IGiKbSecGrpMembByClusterIdxKey entity list finder convenience method for object-cored access.
	 *
	 *		@param key The IGiKbSecGrpMembByClusterIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaSecGrpMemb> findByClusterIdx(IGiKbSecGrpMembByClusterIdxKey key) {
		return( gikb11SecGrpMembRepository.findByClusterIdx(key.getRequiredClusterId()));
	}

	/**
	 *	Find zero or more entities into a List using the columns of the IGiKbSecGrpMembByGroupIdxKey as arguments.
	 *
	 *		@param requiredClusterId
	 *		@param requiredSecGroupId
	 *
	 *		@return List&lt;GiKbJpaSecGrpMemb&gt; of the found entities, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaSecGrpMemb> findByGroupIdx(@Param("clusterId") long requiredClusterId,
		@Param("secGroupId") int requiredSecGroupId) {
		return( gikb11SecGrpMembRepository.findByGroupIdx(requiredClusterId,
			requiredSecGroupId));
	}

	/**
	 *	IGiKbSecGrpMembByGroupIdxKey entity list finder convenience method for object-cored access.
	 *
	 *		@param key The IGiKbSecGrpMembByGroupIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaSecGrpMemb> findByGroupIdx(IGiKbSecGrpMembByGroupIdxKey key) {
		return( gikb11SecGrpMembRepository.findByGroupIdx(key.getRequiredClusterId(), key.getRequiredSecGroupId()));
	}

	/**
	 *	Find zero or more entities into a List using the columns of the IGiKbSecGrpMembByUserIdxKey as arguments.
	 *
	 *		@param requiredSecUserId
	 *
	 *		@return List&lt;GiKbJpaSecGrpMemb&gt; of the found entities, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaSecGrpMemb> findByUserIdx(@Param("secUserId") UUID requiredSecUserId) {
		return( gikb11SecGrpMembRepository.findByUserIdx(requiredSecUserId));
	}

	/**
	 *	IGiKbSecGrpMembByUserIdxKey entity list finder convenience method for object-cored access.
	 *
	 *		@param key The IGiKbSecGrpMembByUserIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaSecGrpMemb> findByUserIdx(IGiKbSecGrpMembByUserIdxKey key) {
		return( gikb11SecGrpMembRepository.findByUserIdx(key.getRequiredSecUserId()));
	}

	/**
	 *	Find an entity using the columns of the IGiKbSecGrpMembByUUserIdxKey as arguments.
	 *
	 *		@param requiredClusterId
	 *		@param requiredSecGroupId
	 *		@param requiredSecUserId
	 *
	 *		@return The found entity, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaSecGrpMemb findByUUserIdx(@Param("clusterId") long requiredClusterId,
		@Param("secGroupId") int requiredSecGroupId,
		@Param("secUserId") UUID requiredSecUserId) {
		return( gikb11SecGrpMembRepository.findByUUserIdx(requiredClusterId,
			requiredSecGroupId,
			requiredSecUserId));
	}

	/**
	 *	IGiKbSecGrpMembByUUserIdxKey entity finder convenience method for object-cored access.
	 *
	 *		@param key The IGiKbSecGrpMembByUUserIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaSecGrpMemb findByUUserIdx(IGiKbSecGrpMembByUUserIdxKey key) {
		return( gikb11SecGrpMembRepository.findByUUserIdx(key.getRequiredClusterId(), key.getRequiredSecGroupId(), key.getRequiredSecUserId()));
	}

	// GiKbSecGrpMemb specified lock-by-index methods

	/**
	 *	Argument-cored lock database entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredClusterId
	 *		@param requiredSecGrpMembId
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaSecGrpMemb lockByIdIdx(@Param("clusterId") long requiredClusterId,
		@Param("secGrpMembId") long requiredSecGrpMembId) {
		return( gikb11SecGrpMembRepository.lockByIdIdx(requiredClusterId,
			requiredSecGrpMembId));
	}

	/**
	 *	IGiKbSecGrpMembPKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaSecGrpMemb lockByIdIdx(IGiKbSecGrpMembPKey key) {
		return( gikb11SecGrpMembRepository.lockByIdIdx(key.getRequiredClusterId(), key.getRequiredSecGrpMembId()));
	}

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredClusterId
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaSecGrpMemb> lockByClusterIdx(@Param("clusterId") long requiredClusterId) {
		return( gikb11SecGrpMembRepository.lockByClusterIdx(requiredClusterId));
	}

	/**
	 *	IGiKbSecGrpMembByClusterIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaSecGrpMemb> lockByClusterIdx(IGiKbSecGrpMembByClusterIdxKey key) {
		return( gikb11SecGrpMembRepository.lockByClusterIdx(key.getRequiredClusterId()));
	}

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredClusterId
	 *		@param requiredSecGroupId
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaSecGrpMemb> lockByGroupIdx(@Param("clusterId") long requiredClusterId,
		@Param("secGroupId") int requiredSecGroupId) {
		return( gikb11SecGrpMembRepository.lockByGroupIdx(requiredClusterId,
			requiredSecGroupId));
	}

	/**
	 *	IGiKbSecGrpMembByGroupIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaSecGrpMemb> lockByGroupIdx(IGiKbSecGrpMembByGroupIdxKey key) {
		return( gikb11SecGrpMembRepository.lockByGroupIdx(key.getRequiredClusterId(), key.getRequiredSecGroupId()));
	}

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredSecUserId
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaSecGrpMemb> lockByUserIdx(@Param("secUserId") UUID requiredSecUserId) {
		return( gikb11SecGrpMembRepository.lockByUserIdx(requiredSecUserId));
	}

	/**
	 *	IGiKbSecGrpMembByUserIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaSecGrpMemb> lockByUserIdx(IGiKbSecGrpMembByUserIdxKey key) {
		return( gikb11SecGrpMembRepository.lockByUserIdx(key.getRequiredSecUserId()));
	}

	/**
	 *	Argument-cored lock database entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredClusterId
	 *		@param requiredSecGroupId
	 *		@param requiredSecUserId
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaSecGrpMemb lockByUUserIdx(@Param("clusterId") long requiredClusterId,
		@Param("secGroupId") int requiredSecGroupId,
		@Param("secUserId") UUID requiredSecUserId) {
		return( gikb11SecGrpMembRepository.lockByUUserIdx(requiredClusterId,
			requiredSecGroupId,
			requiredSecUserId));
	}

	/**
	 *	IGiKbSecGrpMembByUUserIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaSecGrpMemb lockByUUserIdx(IGiKbSecGrpMembByUUserIdxKey key) {
		return( gikb11SecGrpMembRepository.lockByUUserIdx(key.getRequiredClusterId(), key.getRequiredSecGroupId(), key.getRequiredSecUserId()));
	}

	// GiKbSecGrpMemb specified delete-by-index methods

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredClusterId
	 *		@param requiredSecGrpMembId
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByIdIdx(@Param("clusterId") long requiredClusterId,
		@Param("secGrpMembId") long requiredSecGrpMembId) {
		gikb11SecGrpMembRepository.deleteByIdIdx(requiredClusterId,
			requiredSecGrpMembId);
	}

	/**
	 *	IGiKbSecGrpMembByIdIdxKey based lock method for object-cored access.
	 *
	 *		@param key The IGiKbSecGrpMembByIdIdxKey of the entity to be locked.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByIdIdx(IGiKbSecGrpMembPKey key) {
		gikb11SecGrpMembRepository.deleteByIdIdx(key.getRequiredClusterId(), key.getRequiredSecGrpMembId());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredClusterId
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByClusterIdx(@Param("clusterId") long requiredClusterId) {
		gikb11SecGrpMembRepository.deleteByClusterIdx(requiredClusterId);
	}

	/**
	 *	IGiKbSecGrpMembByClusterIdxKey based lock method for object-cored access.
	 *
	 *		@param key The IGiKbSecGrpMembByClusterIdxKey of the entity to be locked.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByClusterIdx(IGiKbSecGrpMembByClusterIdxKey key) {
		gikb11SecGrpMembRepository.deleteByClusterIdx(key.getRequiredClusterId());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredClusterId
	 *		@param requiredSecGroupId
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByGroupIdx(@Param("clusterId") long requiredClusterId,
		@Param("secGroupId") int requiredSecGroupId) {
		gikb11SecGrpMembRepository.deleteByGroupIdx(requiredClusterId,
			requiredSecGroupId);
	}

	/**
	 *	IGiKbSecGrpMembByGroupIdxKey based lock method for object-cored access.
	 *
	 *		@param key The IGiKbSecGrpMembByGroupIdxKey of the entity to be locked.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByGroupIdx(IGiKbSecGrpMembByGroupIdxKey key) {
		gikb11SecGrpMembRepository.deleteByGroupIdx(key.getRequiredClusterId(), key.getRequiredSecGroupId());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredSecUserId
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByUserIdx(@Param("secUserId") UUID requiredSecUserId) {
		gikb11SecGrpMembRepository.deleteByUserIdx(requiredSecUserId);
	}

	/**
	 *	IGiKbSecGrpMembByUserIdxKey based lock method for object-cored access.
	 *
	 *		@param key The IGiKbSecGrpMembByUserIdxKey of the entity to be locked.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByUserIdx(IGiKbSecGrpMembByUserIdxKey key) {
		gikb11SecGrpMembRepository.deleteByUserIdx(key.getRequiredSecUserId());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredClusterId
	 *		@param requiredSecGroupId
	 *		@param requiredSecUserId
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByUUserIdx(@Param("clusterId") long requiredClusterId,
		@Param("secGroupId") int requiredSecGroupId,
		@Param("secUserId") UUID requiredSecUserId) {
		gikb11SecGrpMembRepository.deleteByUUserIdx(requiredClusterId,
			requiredSecGroupId,
			requiredSecUserId);
	}

	/**
	 *	IGiKbSecGrpMembByUUserIdxKey based lock method for object-cored access.
	 *
	 *		@param key The IGiKbSecGrpMembByUUserIdxKey of the entity to be locked.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByUUserIdx(IGiKbSecGrpMembByUUserIdxKey key) {
		gikb11SecGrpMembRepository.deleteByUUserIdx(key.getRequiredClusterId(), key.getRequiredSecGroupId(), key.getRequiredSecUserId());
	}

}
