// Description: Java 25 Spring JPA Service for SecGroup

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
 *	Service for the GiKbSecGroup entities defined in server.markhome.giai.v1_1.gikb.gikb.jpa
 *	using the GiKbSecGroupRepository to access them.
 */
@Service("gikb11JpaSecGroupService")
public class GiKbJpaSecGroupService {

	@Autowired
	@Qualifier("gikb11EntityManagerFactory")
	private LocalContainerEntityManagerFactoryBean gikb11EntityManagerFactory;

	@Autowired
	private GiKbJpaSecGroupRepository gikb11SecGroupRepository;

	/**
	 *	Create an entity, generating any database keys required along the way.
	 *
	 *		@param	data	The entity to be instantiated; must be a specific instance of GiKbJpaSecGroup, not a subclass.
	 *
	 *		@return The updated/created entity.
	 */
	@Transactional(propagation = Propagation.REQUIRED,rollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaSecGroup create(GiKbJpaSecGroup data) {
		final String S_ProcName = "create";
		if (data == null) {
			return( null );
		}
		int originalRequiredSecGroupId = data.getPKey().getRequiredSecGroupId();
		boolean generatedRequiredSecGroupId = false;
		if (data.getRequiredContainerCluster() == null) {
			throw new CFUnresolvedRelationException(getClass(),
				S_ProcName,
				"Container",
				"Container",
				"data.requiredContainerCluster",
				"data.requiredContainerCluster",
				"Cluster",
				"Cluster",
				null);
		}
		if(data.getRequiredName() == null) {
			throw new CFNullArgumentException(getClass(),
				S_ProcName,
				0,
				"data.requiredName");
		}
		try {
			if(data.getPKey() != null && gikb11SecGroupRepository.existsById((GiKbJpaSecGroupPKey)data.getPKey())) {
				return( (GiKbJpaSecGroup)(gikb11SecGroupRepository.findById((GiKbJpaSecGroupPKey)(data.getPKey())).get()));
			}
			if (data.getRequiredRevision() <= 0) {
				data.setRequiredRevision(1);
			}
			LocalDateTime now = LocalDateTime.now();
			data.setCreatedAt(now);
			data.setUpdatedAt(now);
			return gikb11SecGroupRepository.save(data);
		}
		catch(Exception ex) {
				if(generatedRequiredSecGroupId) {
					data.setRequiredSecGroupId(originalRequiredSecGroupId);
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
	public GiKbJpaSecGroup update(GiKbJpaSecGroup data) {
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
		if (data.getRequiredContainerCluster() == null) {
			throw new CFUnresolvedRelationException(getClass(),
				S_ProcName,
				"Container",
				"Container",
				"data.requiredContainerCluster",
				"data.requiredContainerCluster",
				"Cluster",
				"Cluster",
				null);
		}
		if(data.getRequiredName() == null) {
			throw new CFNullArgumentException(getClass(),
				S_ProcName,
				0,
				"data.requiredName");
		}
		// Ensure the entity exists and that the revision matches
		GiKbJpaSecGroup existing = gikb11SecGroupRepository.findById((GiKbJpaSecGroupPKey)(data.getPKey()))
			.orElseThrow(() -> new CFCollisionDetectedException(getClass(), S_ProcName, data.getPKey()));
		if (existing.getRequiredRevision() != data.getRequiredRevision()) {
			throw new CFCollisionDetectedException(getClass(), S_ProcName, data.getPKey());
		}
		// Apply superior data relationships of GiKbSecGroup to existing object
		// Apply data columns of GiKbSecGroup to existing object
		existing.setRequiredName(data.getRequiredName());
		existing.setRequiredIsVisible(data.getRequiredIsVisible());
		// Update the audit columns
		data.setUpdatedAt(LocalDateTime.now());
		// Save the changes we've made
		return gikb11SecGroupRepository.save(existing);
	}

	/**
	 *	Argument-cored find database instance for compatibility with the current MSS code factory code base.
	 *
	 *		@param requiredClusterId
	 *		@param requiredSecGroupId
	 *
	 *		@return The retrieved entity, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaSecGroup find(@Param("clusterId") long requiredClusterId,
		@Param("secGroupId") int requiredSecGroupId) {
		return( gikb11SecGroupRepository.get(requiredClusterId,
			requiredSecGroupId));
	}

	/**
	 *	IGiKbSecGroupPKey based find method for object-cored access.
	 *
	 *		@param key The key of the entity to be find.
	 *
	 *		@return The entity find, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaSecGroup find(IGiKbSecGroupPKey key) {
		return( gikb11SecGroupRepository.get(key.getRequiredClusterId(), key.getRequiredSecGroupId()));
	}

	/**
	 *	Retrieve all entities from the repository
	 *
	 *		@return The list of retrieved entities, which may be empty
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaSecGroup> findAll() {
		return( gikb11SecGroupRepository.findAll() );
	}

	// GiKbSecGroup specified index finders

	/**
	 *	Find zero or more entities into a List using the columns of the IGiKbSecGroupByClusterIdxKey as arguments.
	 *
	 *		@param requiredClusterId
	 *
	 *		@return List&lt;GiKbJpaSecGroup&gt; of the found entities, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaSecGroup> findByClusterIdx(@Param("clusterId") long requiredClusterId) {
		return( gikb11SecGroupRepository.findByClusterIdx(requiredClusterId));
	}

	/**
	 *	IGiKbSecGroupByClusterIdxKey entity list finder convenience method for object-cored access.
	 *
	 *		@param key The IGiKbSecGroupByClusterIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaSecGroup> findByClusterIdx(IGiKbSecGroupByClusterIdxKey key) {
		return( gikb11SecGroupRepository.findByClusterIdx(key.getRequiredClusterId()));
	}

	/**
	 *	Find zero or more entities into a List using the columns of the IGiKbSecGroupByClusterVisIdxKey as arguments.
	 *
	 *		@param requiredClusterId
	 *		@param requiredIsVisible
	 *
	 *		@return List&lt;GiKbJpaSecGroup&gt; of the found entities, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaSecGroup> findByClusterVisIdx(@Param("clusterId") long requiredClusterId,
		@Param("isVisible") boolean requiredIsVisible) {
		return( gikb11SecGroupRepository.findByClusterVisIdx(requiredClusterId,
			requiredIsVisible));
	}

	/**
	 *	IGiKbSecGroupByClusterVisIdxKey entity list finder convenience method for object-cored access.
	 *
	 *		@param key The IGiKbSecGroupByClusterVisIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaSecGroup> findByClusterVisIdx(IGiKbSecGroupByClusterVisIdxKey key) {
		return( gikb11SecGroupRepository.findByClusterVisIdx(key.getRequiredClusterId(), key.getRequiredIsVisible()));
	}

	/**
	 *	Find an entity using the columns of the IGiKbSecGroupByUNameIdxKey as arguments.
	 *
	 *		@param requiredClusterId
	 *		@param requiredName
	 *
	 *		@return The found entity, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaSecGroup findByUNameIdx(@Param("clusterId") long requiredClusterId,
		@Param("name") String requiredName) {
		return( gikb11SecGroupRepository.findByUNameIdx(requiredClusterId,
			requiredName));
	}

	/**
	 *	IGiKbSecGroupByUNameIdxKey entity finder convenience method for object-cored access.
	 *
	 *		@param key The IGiKbSecGroupByUNameIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaSecGroup findByUNameIdx(IGiKbSecGroupByUNameIdxKey key) {
		return( gikb11SecGroupRepository.findByUNameIdx(key.getRequiredClusterId(), key.getRequiredName()));
	}

	// GiKbSecGroup specified lock-by-index methods

	/**
	 *	Argument-cored lock database entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredClusterId
	 *		@param requiredSecGroupId
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaSecGroup lockByIdIdx(@Param("clusterId") long requiredClusterId,
		@Param("secGroupId") int requiredSecGroupId) {
		return( gikb11SecGroupRepository.lockByIdIdx(requiredClusterId,
			requiredSecGroupId));
	}

	/**
	 *	IGiKbSecGroupPKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaSecGroup lockByIdIdx(IGiKbSecGroupPKey key) {
		return( gikb11SecGroupRepository.lockByIdIdx(key.getRequiredClusterId(), key.getRequiredSecGroupId()));
	}

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredClusterId
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaSecGroup> lockByClusterIdx(@Param("clusterId") long requiredClusterId) {
		return( gikb11SecGroupRepository.lockByClusterIdx(requiredClusterId));
	}

	/**
	 *	IGiKbSecGroupByClusterIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaSecGroup> lockByClusterIdx(IGiKbSecGroupByClusterIdxKey key) {
		return( gikb11SecGroupRepository.lockByClusterIdx(key.getRequiredClusterId()));
	}

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredClusterId
	 *		@param requiredIsVisible
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaSecGroup> lockByClusterVisIdx(@Param("clusterId") long requiredClusterId,
		@Param("isVisible") boolean requiredIsVisible) {
		return( gikb11SecGroupRepository.lockByClusterVisIdx(requiredClusterId,
			requiredIsVisible));
	}

	/**
	 *	IGiKbSecGroupByClusterVisIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaSecGroup> lockByClusterVisIdx(IGiKbSecGroupByClusterVisIdxKey key) {
		return( gikb11SecGroupRepository.lockByClusterVisIdx(key.getRequiredClusterId(), key.getRequiredIsVisible()));
	}

	/**
	 *	Argument-cored lock database entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredClusterId
	 *		@param requiredName
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaSecGroup lockByUNameIdx(@Param("clusterId") long requiredClusterId,
		@Param("name") String requiredName) {
		return( gikb11SecGroupRepository.lockByUNameIdx(requiredClusterId,
			requiredName));
	}

	/**
	 *	IGiKbSecGroupByUNameIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaSecGroup lockByUNameIdx(IGiKbSecGroupByUNameIdxKey key) {
		return( gikb11SecGroupRepository.lockByUNameIdx(key.getRequiredClusterId(), key.getRequiredName()));
	}

	// GiKbSecGroup specified delete-by-index methods

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredClusterId
	 *		@param requiredSecGroupId
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByIdIdx(@Param("clusterId") long requiredClusterId,
		@Param("secGroupId") int requiredSecGroupId) {
		gikb11SecGroupRepository.deleteByIdIdx(requiredClusterId,
			requiredSecGroupId);
	}

	/**
	 *	IGiKbSecGroupByIdIdxKey based lock method for object-cored access.
	 *
	 *		@param key The IGiKbSecGroupByIdIdxKey of the entity to be locked.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByIdIdx(IGiKbSecGroupPKey key) {
		gikb11SecGroupRepository.deleteByIdIdx(key.getRequiredClusterId(), key.getRequiredSecGroupId());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredClusterId
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByClusterIdx(@Param("clusterId") long requiredClusterId) {
		gikb11SecGroupRepository.deleteByClusterIdx(requiredClusterId);
	}

	/**
	 *	IGiKbSecGroupByClusterIdxKey based lock method for object-cored access.
	 *
	 *		@param key The IGiKbSecGroupByClusterIdxKey of the entity to be locked.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByClusterIdx(IGiKbSecGroupByClusterIdxKey key) {
		gikb11SecGroupRepository.deleteByClusterIdx(key.getRequiredClusterId());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredClusterId
	 *		@param requiredIsVisible
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByClusterVisIdx(@Param("clusterId") long requiredClusterId,
		@Param("isVisible") boolean requiredIsVisible) {
		gikb11SecGroupRepository.deleteByClusterVisIdx(requiredClusterId,
			requiredIsVisible);
	}

	/**
	 *	IGiKbSecGroupByClusterVisIdxKey based lock method for object-cored access.
	 *
	 *		@param key The IGiKbSecGroupByClusterVisIdxKey of the entity to be locked.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByClusterVisIdx(IGiKbSecGroupByClusterVisIdxKey key) {
		gikb11SecGroupRepository.deleteByClusterVisIdx(key.getRequiredClusterId(), key.getRequiredIsVisible());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredClusterId
	 *		@param requiredName
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByUNameIdx(@Param("clusterId") long requiredClusterId,
		@Param("name") String requiredName) {
		gikb11SecGroupRepository.deleteByUNameIdx(requiredClusterId,
			requiredName);
	}

	/**
	 *	IGiKbSecGroupByUNameIdxKey based lock method for object-cored access.
	 *
	 *		@param key The IGiKbSecGroupByUNameIdxKey of the entity to be locked.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByUNameIdx(IGiKbSecGroupByUNameIdxKey key) {
		gikb11SecGroupRepository.deleteByUNameIdx(key.getRequiredClusterId(), key.getRequiredName());
	}

}
