// Description: Java 25 Spring JPA Service for SecApp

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
 *	Service for the GiKbSecApp entities defined in server.markhome.giai.v1_1.gikb.gikb.jpa
 *	using the GiKbSecAppRepository to access them.
 */
@Service("gikb11JpaSecAppService")
public class GiKbJpaSecAppService {

	@Autowired
	@Qualifier("gikb11EntityManagerFactory")
	private LocalContainerEntityManagerFactoryBean gikb11EntityManagerFactory;

	@Autowired
	private GiKbJpaSecAppRepository gikb11SecAppRepository;

	/**
	 *	Create an entity, generating any database keys required along the way.
	 *
	 *		@param	data	The entity to be instantiated; must be a specific instance of GiKbJpaSecApp, not a subclass.
	 *
	 *		@return The updated/created entity.
	 */
	@Transactional(propagation = Propagation.REQUIRED,rollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaSecApp create(GiKbJpaSecApp data) {
		final String S_ProcName = "create";
		if (data == null) {
			return( null );
		}
		int originalRequiredSecAppId = data.getPKey().getRequiredSecAppId();
		boolean generatedRequiredSecAppId = false;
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
		if(data.getRequiredJEEMountName() == null) {
			throw new CFNullArgumentException(getClass(),
				S_ProcName,
				0,
				"data.requiredJEEMountName");
		}
		try {
			if(data.getPKey() != null && gikb11SecAppRepository.existsById((GiKbJpaSecAppPKey)data.getPKey())) {
				return( (GiKbJpaSecApp)(gikb11SecAppRepository.findById((GiKbJpaSecAppPKey)(data.getPKey())).get()));
			}
			if (data.getRequiredRevision() <= 0) {
				data.setRequiredRevision(1);
			}
			LocalDateTime now = LocalDateTime.now();
			data.setCreatedAt(now);
			data.setUpdatedAt(now);
			return gikb11SecAppRepository.save(data);
		}
		catch(Exception ex) {
				if(generatedRequiredSecAppId) {
					data.setRequiredSecAppId(originalRequiredSecAppId);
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
	public GiKbJpaSecApp update(GiKbJpaSecApp data) {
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
		if(data.getRequiredJEEMountName() == null) {
			throw new CFNullArgumentException(getClass(),
				S_ProcName,
				0,
				"data.requiredJEEMountName");
		}
		// Ensure the entity exists and that the revision matches
		GiKbJpaSecApp existing = gikb11SecAppRepository.findById((GiKbJpaSecAppPKey)(data.getPKey()))
			.orElseThrow(() -> new CFCollisionDetectedException(getClass(), S_ProcName, data.getPKey()));
		if (existing.getRequiredRevision() != data.getRequiredRevision()) {
			throw new CFCollisionDetectedException(getClass(), S_ProcName, data.getPKey());
		}
		// Apply superior data relationships of GiKbSecApp to existing object
		// Apply data columns of GiKbSecApp to existing object
		existing.setRequiredJEEMountName(data.getRequiredJEEMountName());
		// Update the audit columns
		data.setUpdatedAt(LocalDateTime.now());
		// Save the changes we've made
		return gikb11SecAppRepository.save(existing);
	}

	/**
	 *	Argument-cored find database instance for compatibility with the current MSS code factory code base.
	 *
	 *		@param requiredClusterId
	 *		@param requiredSecAppId
	 *
	 *		@return The retrieved entity, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaSecApp find(@Param("clusterId") long requiredClusterId,
		@Param("secAppId") int requiredSecAppId) {
		return( gikb11SecAppRepository.get(requiredClusterId,
			requiredSecAppId));
	}

	/**
	 *	IGiKbSecAppPKey based find method for object-cored access.
	 *
	 *		@param key The key of the entity to be find.
	 *
	 *		@return The entity find, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaSecApp find(IGiKbSecAppPKey key) {
		return( gikb11SecAppRepository.get(key.getRequiredClusterId(), key.getRequiredSecAppId()));
	}

	/**
	 *	Retrieve all entities from the repository
	 *
	 *		@return The list of retrieved entities, which may be empty
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaSecApp> findAll() {
		return( gikb11SecAppRepository.findAll() );
	}

	// GiKbSecApp specified index finders

	/**
	 *	Find zero or more entities into a List using the columns of the IGiKbSecAppByClusterIdxKey as arguments.
	 *
	 *		@param requiredClusterId
	 *
	 *		@return List&lt;GiKbJpaSecApp&gt; of the found entities, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaSecApp> findByClusterIdx(@Param("clusterId") long requiredClusterId) {
		return( gikb11SecAppRepository.findByClusterIdx(requiredClusterId));
	}

	/**
	 *	IGiKbSecAppByClusterIdxKey entity list finder convenience method for object-cored access.
	 *
	 *		@param key The IGiKbSecAppByClusterIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaSecApp> findByClusterIdx(IGiKbSecAppByClusterIdxKey key) {
		return( gikb11SecAppRepository.findByClusterIdx(key.getRequiredClusterId()));
	}

	/**
	 *	Find an entity using the columns of the IGiKbSecAppByUJEEMountIdxKey as arguments.
	 *
	 *		@param requiredClusterId
	 *		@param requiredJEEMountName
	 *
	 *		@return The found entity, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaSecApp findByUJEEMountIdx(@Param("clusterId") long requiredClusterId,
		@Param("jEEMountName") String requiredJEEMountName) {
		return( gikb11SecAppRepository.findByUJEEMountIdx(requiredClusterId,
			requiredJEEMountName));
	}

	/**
	 *	IGiKbSecAppByUJEEMountIdxKey entity finder convenience method for object-cored access.
	 *
	 *		@param key The IGiKbSecAppByUJEEMountIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaSecApp findByUJEEMountIdx(IGiKbSecAppByUJEEMountIdxKey key) {
		return( gikb11SecAppRepository.findByUJEEMountIdx(key.getRequiredClusterId(), key.getRequiredJEEMountName()));
	}

	// GiKbSecApp specified lock-by-index methods

	/**
	 *	Argument-cored lock database entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredClusterId
	 *		@param requiredSecAppId
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaSecApp lockByIdIdx(@Param("clusterId") long requiredClusterId,
		@Param("secAppId") int requiredSecAppId) {
		return( gikb11SecAppRepository.lockByIdIdx(requiredClusterId,
			requiredSecAppId));
	}

	/**
	 *	IGiKbSecAppPKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaSecApp lockByIdIdx(IGiKbSecAppPKey key) {
		return( gikb11SecAppRepository.lockByIdIdx(key.getRequiredClusterId(), key.getRequiredSecAppId()));
	}

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredClusterId
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaSecApp> lockByClusterIdx(@Param("clusterId") long requiredClusterId) {
		return( gikb11SecAppRepository.lockByClusterIdx(requiredClusterId));
	}

	/**
	 *	IGiKbSecAppByClusterIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaSecApp> lockByClusterIdx(IGiKbSecAppByClusterIdxKey key) {
		return( gikb11SecAppRepository.lockByClusterIdx(key.getRequiredClusterId()));
	}

	/**
	 *	Argument-cored lock database entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredClusterId
	 *		@param requiredJEEMountName
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaSecApp lockByUJEEMountIdx(@Param("clusterId") long requiredClusterId,
		@Param("jEEMountName") String requiredJEEMountName) {
		return( gikb11SecAppRepository.lockByUJEEMountIdx(requiredClusterId,
			requiredJEEMountName));
	}

	/**
	 *	IGiKbSecAppByUJEEMountIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaSecApp lockByUJEEMountIdx(IGiKbSecAppByUJEEMountIdxKey key) {
		return( gikb11SecAppRepository.lockByUJEEMountIdx(key.getRequiredClusterId(), key.getRequiredJEEMountName()));
	}

	// GiKbSecApp specified delete-by-index methods

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredClusterId
	 *		@param requiredSecAppId
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByIdIdx(@Param("clusterId") long requiredClusterId,
		@Param("secAppId") int requiredSecAppId) {
		gikb11SecAppRepository.deleteByIdIdx(requiredClusterId,
			requiredSecAppId);
	}

	/**
	 *	IGiKbSecAppByIdIdxKey based lock method for object-cored access.
	 *
	 *		@param key The IGiKbSecAppByIdIdxKey of the entity to be locked.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByIdIdx(IGiKbSecAppPKey key) {
		gikb11SecAppRepository.deleteByIdIdx(key.getRequiredClusterId(), key.getRequiredSecAppId());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredClusterId
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByClusterIdx(@Param("clusterId") long requiredClusterId) {
		gikb11SecAppRepository.deleteByClusterIdx(requiredClusterId);
	}

	/**
	 *	IGiKbSecAppByClusterIdxKey based lock method for object-cored access.
	 *
	 *		@param key The IGiKbSecAppByClusterIdxKey of the entity to be locked.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByClusterIdx(IGiKbSecAppByClusterIdxKey key) {
		gikb11SecAppRepository.deleteByClusterIdx(key.getRequiredClusterId());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredClusterId
	 *		@param requiredJEEMountName
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByUJEEMountIdx(@Param("clusterId") long requiredClusterId,
		@Param("jEEMountName") String requiredJEEMountName) {
		gikb11SecAppRepository.deleteByUJEEMountIdx(requiredClusterId,
			requiredJEEMountName);
	}

	/**
	 *	IGiKbSecAppByUJEEMountIdxKey based lock method for object-cored access.
	 *
	 *		@param key The IGiKbSecAppByUJEEMountIdxKey of the entity to be locked.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByUJEEMountIdx(IGiKbSecAppByUJEEMountIdxKey key) {
		gikb11SecAppRepository.deleteByUJEEMountIdx(key.getRequiredClusterId(), key.getRequiredJEEMountName());
	}

}
