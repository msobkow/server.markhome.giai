// Description: Java 25 Spring JPA Service for GelSwitchLimb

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
 *	Service for the GiKbGelSwitchLimb entities defined in server.markhome.giai.v1_1.gikb.gikb.jpa
 *	using the GiKbGelSwitchLimbRepository to access them.
 */
@Service("gikb11JpaGelSwitchLimbService")
public class GiKbJpaGelSwitchLimbService {

	@Autowired
	@Qualifier("gikb11EntityManagerFactory")
	private LocalContainerEntityManagerFactoryBean gikb11EntityManagerFactory;

	@Autowired
	private GiKbJpaGelSwitchLimbRepository gikb11GelSwitchLimbRepository;

	/**
	 *	Create an entity, generating any database keys required along the way.
	 *
	 *		@param	data	The entity to be instantiated; must be a specific instance of GiKbJpaGelSwitchLimb, not a subclass.
	 *
	 *		@return The updated/created entity.
	 */
	@Transactional(propagation = Propagation.REQUIRED,rollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaGelSwitchLimb create(GiKbJpaGelSwitchLimb data) {
		final String S_ProcName = "create";
		if (data == null) {
			return( null );
		}
		if (data.getRequiredParentSwitch() == null) {
			throw new CFUnresolvedRelationException(getClass(),
				S_ProcName,
				"Parent",
				"Parent",
				"data.requiredParentSwitch",
				"data.requiredParentSwitch",
				"GelSwitch",
				"GelSwitch",
				null);
		}
		if (data.getRequiredOwnerTenant() == null) {
			throw new CFUnresolvedRelationException(getClass(),
				S_ProcName,
				"Owner",
				"Owner",
				"data.requiredOwnerTenant",
				"data.requiredOwnerTenant",
				"Tenant",
				"Tenant",
				null);
		}
		if(data.getRequiredLimbExpansion() == null) {
			throw new CFNullArgumentException(getClass(),
				S_ProcName,
				0,
				"data.requiredLimbExpansion");
		}
		try {
			if(data.getPKey() != null && gikb11GelSwitchLimbRepository.existsById((GiKbJpaGelSwitchLimbPKey)data.getPKey())) {
				return( (GiKbJpaGelSwitchLimb)(gikb11GelSwitchLimbRepository.findById((GiKbJpaGelSwitchLimbPKey)(data.getPKey())).get()));
			}
			if (data.getRequiredRevision() <= 0) {
				data.setRequiredRevision(1);
			}
			return gikb11GelSwitchLimbRepository.save(data);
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
	@Transactional(propagation = Propagation.REQUIRED,rollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaGelSwitchLimb update(GiKbJpaGelSwitchLimb data) {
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
		if (data.getRequiredParentSwitch() == null) {
			throw new CFUnresolvedRelationException(getClass(),
				S_ProcName,
				"Parent",
				"Parent",
				"data.requiredParentSwitch",
				"data.requiredParentSwitch",
				"GelSwitch",
				"GelSwitch",
				null);
		}
		if (data.getRequiredOwnerTenant() == null) {
			throw new CFUnresolvedRelationException(getClass(),
				S_ProcName,
				"Owner",
				"Owner",
				"data.requiredOwnerTenant",
				"data.requiredOwnerTenant",
				"Tenant",
				"Tenant",
				null);
		}
		if(data.getRequiredLimbExpansion() == null) {
			throw new CFNullArgumentException(getClass(),
				S_ProcName,
				0,
				"data.requiredLimbExpansion");
		}
		// Ensure the entity exists and that the revision matches
		GiKbJpaGelSwitchLimb existing = gikb11GelSwitchLimbRepository.findById((GiKbJpaGelSwitchLimbPKey)(data.getPKey()))
			.orElseThrow(() -> new CFCollisionDetectedException(getClass(), S_ProcName, data.getPKey()));
		if (existing.getRequiredRevision() != data.getRequiredRevision()) {
			throw new CFCollisionDetectedException(getClass(), S_ProcName, data.getPKey());
		}
		// Apply superior data relationships of GiKbGelSwitchLimb to existing object
		// Apply data columns of GiKbGelSwitchLimb to existing object
		existing.setRequiredLimbExpansion(data.getRequiredLimbExpansion());
		// Save the changes we've made
		return gikb11GelSwitchLimbRepository.save(existing);
	}

	/**
	 *	Argument-cored find database instance for compatibility with the current MSS code factory code base.
	 *
	 *		@param requiredTenantId
	 *		@param requiredGelCacheId
	 *		@param requiredGelInstId
	 *		@param requiredLimbName
	 *
	 *		@return The retrieved entity, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaGelSwitchLimb find(@Param("tenantId") long requiredTenantId,
		@Param("gelCacheId") long requiredGelCacheId,
		@Param("gelInstId") long requiredGelInstId,
		@Param("limbName") String requiredLimbName) {
		return( gikb11GelSwitchLimbRepository.get(requiredTenantId,
			requiredGelCacheId,
			requiredGelInstId,
			requiredLimbName));
	}

	/**
	 *	IGiKbGelSwitchLimbPKey based find method for object-cored access.
	 *
	 *		@param key The key of the entity to be find.
	 *
	 *		@return The entity find, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaGelSwitchLimb find(IGiKbGelSwitchLimbPKey key) {
		return( gikb11GelSwitchLimbRepository.get(key.getRequiredTenantId(), key.getRequiredGelCacheId(), key.getRequiredGelInstId(), key.getRequiredLimbName()));
	}

	/**
	 *	Retrieve all entities from the repository
	 *
	 *		@return The list of retrieved entities, which may be empty
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaGelSwitchLimb> findAll() {
		return( gikb11GelSwitchLimbRepository.findAll() );
	}

	// GiKbGelSwitchLimb specified index finders

	/**
	 *	Find zero or more entities into a List using the columns of the IGiKbGelSwitchLimbByTenantIdxKey as arguments.
	 *
	 *		@param requiredTenantId
	 *
	 *		@return List&lt;GiKbJpaGelSwitchLimb&gt; of the found entities, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaGelSwitchLimb> findByTenantIdx(@Param("tenantId") long requiredTenantId) {
		return( gikb11GelSwitchLimbRepository.findByTenantIdx(requiredTenantId));
	}

	/**
	 *	IGiKbGelSwitchLimbByTenantIdxKey entity list finder convenience method for object-cored access.
	 *
	 *		@param key The IGiKbGelSwitchLimbByTenantIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaGelSwitchLimb> findByTenantIdx(IGiKbGelSwitchLimbByTenantIdxKey key) {
		return( gikb11GelSwitchLimbRepository.findByTenantIdx(key.getRequiredTenantId()));
	}

	/**
	 *	Find zero or more entities into a List using the columns of the IGiKbGelSwitchLimbBySwitchIdxKey as arguments.
	 *
	 *		@param requiredTenantId
	 *		@param requiredGelCacheId
	 *		@param requiredGelInstId
	 *
	 *		@return List&lt;GiKbJpaGelSwitchLimb&gt; of the found entities, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaGelSwitchLimb> findBySwitchIdx(@Param("tenantId") long requiredTenantId,
		@Param("gelCacheId") long requiredGelCacheId,
		@Param("gelInstId") long requiredGelInstId) {
		return( gikb11GelSwitchLimbRepository.findBySwitchIdx(requiredTenantId,
			requiredGelCacheId,
			requiredGelInstId));
	}

	/**
	 *	IGiKbGelSwitchLimbBySwitchIdxKey entity list finder convenience method for object-cored access.
	 *
	 *		@param key The IGiKbGelSwitchLimbBySwitchIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaGelSwitchLimb> findBySwitchIdx(IGiKbGelSwitchLimbBySwitchIdxKey key) {
		return( gikb11GelSwitchLimbRepository.findBySwitchIdx(key.getRequiredTenantId(), key.getRequiredGelCacheId(), key.getRequiredGelInstId()));
	}

	// GiKbGelSwitchLimb specified lock-by-index methods

	/**
	 *	Argument-cored lock database entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredTenantId
	 *		@param requiredGelCacheId
	 *		@param requiredGelInstId
	 *		@param requiredLimbName
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaGelSwitchLimb lockByPIdx(@Param("tenantId") long requiredTenantId,
		@Param("gelCacheId") long requiredGelCacheId,
		@Param("gelInstId") long requiredGelInstId,
		@Param("limbName") String requiredLimbName) {
		return( gikb11GelSwitchLimbRepository.lockByPIdx(requiredTenantId,
			requiredGelCacheId,
			requiredGelInstId,
			requiredLimbName));
	}

	/**
	 *	IGiKbGelSwitchLimbPKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaGelSwitchLimb lockByPIdx(IGiKbGelSwitchLimbPKey key) {
		return( gikb11GelSwitchLimbRepository.lockByPIdx(key.getRequiredTenantId(), key.getRequiredGelCacheId(), key.getRequiredGelInstId(), key.getRequiredLimbName()));
	}

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredTenantId
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaGelSwitchLimb> lockByTenantIdx(@Param("tenantId") long requiredTenantId) {
		return( gikb11GelSwitchLimbRepository.lockByTenantIdx(requiredTenantId));
	}

	/**
	 *	IGiKbGelSwitchLimbByTenantIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaGelSwitchLimb> lockByTenantIdx(IGiKbGelSwitchLimbByTenantIdxKey key) {
		return( gikb11GelSwitchLimbRepository.lockByTenantIdx(key.getRequiredTenantId()));
	}

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredTenantId
	 *		@param requiredGelCacheId
	 *		@param requiredGelInstId
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaGelSwitchLimb> lockBySwitchIdx(@Param("tenantId") long requiredTenantId,
		@Param("gelCacheId") long requiredGelCacheId,
		@Param("gelInstId") long requiredGelInstId) {
		return( gikb11GelSwitchLimbRepository.lockBySwitchIdx(requiredTenantId,
			requiredGelCacheId,
			requiredGelInstId));
	}

	/**
	 *	IGiKbGelSwitchLimbBySwitchIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaGelSwitchLimb> lockBySwitchIdx(IGiKbGelSwitchLimbBySwitchIdxKey key) {
		return( gikb11GelSwitchLimbRepository.lockBySwitchIdx(key.getRequiredTenantId(), key.getRequiredGelCacheId(), key.getRequiredGelInstId()));
	}

	// GiKbGelSwitchLimb specified delete-by-index methods

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredTenantId
	 *		@param requiredGelCacheId
	 *		@param requiredGelInstId
	 *		@param requiredLimbName
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByPIdx(@Param("tenantId") long requiredTenantId,
		@Param("gelCacheId") long requiredGelCacheId,
		@Param("gelInstId") long requiredGelInstId,
		@Param("limbName") String requiredLimbName) {
		gikb11GelSwitchLimbRepository.deleteByPIdx(requiredTenantId,
			requiredGelCacheId,
			requiredGelInstId,
			requiredLimbName);
	}

	/**
	 *	IGiKbGelSwitchLimbByPIdxKey based lock method for object-cored access.
	 *
	 *		@param key The IGiKbGelSwitchLimbByPIdxKey of the entity to be locked.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByPIdx(IGiKbGelSwitchLimbPKey key) {
		gikb11GelSwitchLimbRepository.deleteByPIdx(key.getRequiredTenantId(), key.getRequiredGelCacheId(), key.getRequiredGelInstId(), key.getRequiredLimbName());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredTenantId
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByTenantIdx(@Param("tenantId") long requiredTenantId) {
		gikb11GelSwitchLimbRepository.deleteByTenantIdx(requiredTenantId);
	}

	/**
	 *	IGiKbGelSwitchLimbByTenantIdxKey based lock method for object-cored access.
	 *
	 *		@param key The IGiKbGelSwitchLimbByTenantIdxKey of the entity to be locked.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByTenantIdx(IGiKbGelSwitchLimbByTenantIdxKey key) {
		gikb11GelSwitchLimbRepository.deleteByTenantIdx(key.getRequiredTenantId());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredTenantId
	 *		@param requiredGelCacheId
	 *		@param requiredGelInstId
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteBySwitchIdx(@Param("tenantId") long requiredTenantId,
		@Param("gelCacheId") long requiredGelCacheId,
		@Param("gelInstId") long requiredGelInstId) {
		gikb11GelSwitchLimbRepository.deleteBySwitchIdx(requiredTenantId,
			requiredGelCacheId,
			requiredGelInstId);
	}

	/**
	 *	IGiKbGelSwitchLimbBySwitchIdxKey based lock method for object-cored access.
	 *
	 *		@param key The IGiKbGelSwitchLimbBySwitchIdxKey of the entity to be locked.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteBySwitchIdx(IGiKbGelSwitchLimbBySwitchIdxKey key) {
		gikb11GelSwitchLimbRepository.deleteBySwitchIdx(key.getRequiredTenantId(), key.getRequiredGelCacheId(), key.getRequiredGelInstId());
	}

}
