// Description: Java 25 Spring JPA Service for HostNode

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
 *	Service for the GiKbHostNode entities defined in server.markhome.giai.v1_1.gikb.gikb.jpa
 *	using the GiKbHostNodeRepository to access them.
 */
@Service("gikb11JpaHostNodeService")
public class GiKbJpaHostNodeService {

	@Autowired
	@Qualifier("gikb11EntityManagerFactory")
	private LocalContainerEntityManagerFactoryBean gikb11EntityManagerFactory;

	@Autowired
	private GiKbJpaHostNodeRepository gikb11HostNodeRepository;

	/**
	 *	Create an entity, generating any database keys required along the way.
	 *
	 *		@param	data	The entity to be instantiated; must be a specific instance of GiKbJpaHostNode, not a subclass.
	 *
	 *		@return The updated/created entity.
	 */
	@Transactional(propagation = Propagation.REQUIRED,rollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaHostNode create(GiKbJpaHostNode data) {
		final String S_ProcName = "create";
		if (data == null) {
			return( null );
		}
		long originalRequiredHostNodeId = data.getPKey().getRequiredHostNodeId();
		boolean generatedRequiredHostNodeId = false;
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
		if(data.getRequiredDescription() == null) {
			throw new CFNullArgumentException(getClass(),
				S_ProcName,
				0,
				"data.requiredDescription");
		}
		if(data.getRequiredHostName() == null) {
			throw new CFNullArgumentException(getClass(),
				S_ProcName,
				0,
				"data.requiredHostName");
		}
		try {
			if(data.getPKey() != null && gikb11HostNodeRepository.existsById((GiKbJpaHostNodePKey)data.getPKey())) {
				return( (GiKbJpaHostNode)(gikb11HostNodeRepository.findById((GiKbJpaHostNodePKey)(data.getPKey())).get()));
			}
			if (data.getRequiredRevision() <= 0) {
				data.setRequiredRevision(1);
			}
			LocalDateTime now = LocalDateTime.now();
			data.setCreatedAt(now);
			data.setUpdatedAt(now);
			return gikb11HostNodeRepository.save(data);
		}
		catch(Exception ex) {
				if(generatedRequiredHostNodeId) {
					data.setRequiredHostNodeId(originalRequiredHostNodeId);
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
	public GiKbJpaHostNode update(GiKbJpaHostNode data) {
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
		if(data.getRequiredDescription() == null) {
			throw new CFNullArgumentException(getClass(),
				S_ProcName,
				0,
				"data.requiredDescription");
		}
		if(data.getRequiredHostName() == null) {
			throw new CFNullArgumentException(getClass(),
				S_ProcName,
				0,
				"data.requiredHostName");
		}
		// Ensure the entity exists and that the revision matches
		GiKbJpaHostNode existing = gikb11HostNodeRepository.findById((GiKbJpaHostNodePKey)(data.getPKey()))
			.orElseThrow(() -> new CFCollisionDetectedException(getClass(), S_ProcName, data.getPKey()));
		if (existing.getRequiredRevision() != data.getRequiredRevision()) {
			throw new CFCollisionDetectedException(getClass(), S_ProcName, data.getPKey());
		}
		// Apply superior data relationships of GiKbHostNode to existing object
		// Apply data columns of GiKbHostNode to existing object
		existing.setRequiredDescription(data.getRequiredDescription());
		existing.setRequiredHostName(data.getRequiredHostName());
		// Update the audit columns
		data.setUpdatedAt(LocalDateTime.now());
		// Save the changes we've made
		return gikb11HostNodeRepository.save(existing);
	}

	/**
	 *	Argument-cored find database instance for compatibility with the current MSS code factory code base.
	 *
	 *		@param requiredClusterId
	 *		@param requiredHostNodeId
	 *
	 *		@return The retrieved entity, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaHostNode find(@Param("clusterId") long requiredClusterId,
		@Param("hostNodeId") long requiredHostNodeId) {
		return( gikb11HostNodeRepository.get(requiredClusterId,
			requiredHostNodeId));
	}

	/**
	 *	IGiKbHostNodePKey based find method for object-cored access.
	 *
	 *		@param key The key of the entity to be find.
	 *
	 *		@return The entity find, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaHostNode find(IGiKbHostNodePKey key) {
		return( gikb11HostNodeRepository.get(key.getRequiredClusterId(), key.getRequiredHostNodeId()));
	}

	/**
	 *	Retrieve all entities from the repository
	 *
	 *		@return The list of retrieved entities, which may be empty
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaHostNode> findAll() {
		return( gikb11HostNodeRepository.findAll() );
	}

	// GiKbHostNode specified index finders

	/**
	 *	Find zero or more entities into a List using the columns of the IGiKbHostNodeByClusterIdxKey as arguments.
	 *
	 *		@param requiredClusterId
	 *
	 *		@return List&lt;GiKbJpaHostNode&gt; of the found entities, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaHostNode> findByClusterIdx(@Param("clusterId") long requiredClusterId) {
		return( gikb11HostNodeRepository.findByClusterIdx(requiredClusterId));
	}

	/**
	 *	IGiKbHostNodeByClusterIdxKey entity list finder convenience method for object-cored access.
	 *
	 *		@param key The IGiKbHostNodeByClusterIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaHostNode> findByClusterIdx(IGiKbHostNodeByClusterIdxKey key) {
		return( gikb11HostNodeRepository.findByClusterIdx(key.getRequiredClusterId()));
	}

	/**
	 *	Find an entity using the columns of the IGiKbHostNodeByUDescrIdxKey as arguments.
	 *
	 *		@param requiredClusterId
	 *		@param requiredDescription
	 *
	 *		@return The found entity, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaHostNode findByUDescrIdx(@Param("clusterId") long requiredClusterId,
		@Param("description") String requiredDescription) {
		return( gikb11HostNodeRepository.findByUDescrIdx(requiredClusterId,
			requiredDescription));
	}

	/**
	 *	IGiKbHostNodeByUDescrIdxKey entity finder convenience method for object-cored access.
	 *
	 *		@param key The IGiKbHostNodeByUDescrIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaHostNode findByUDescrIdx(IGiKbHostNodeByUDescrIdxKey key) {
		return( gikb11HostNodeRepository.findByUDescrIdx(key.getRequiredClusterId(), key.getRequiredDescription()));
	}

	/**
	 *	Find an entity using the columns of the IGiKbHostNodeByHostNameIdxKey as arguments.
	 *
	 *		@param requiredClusterId
	 *		@param requiredHostName
	 *
	 *		@return The found entity, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaHostNode findByHostNameIdx(@Param("clusterId") long requiredClusterId,
		@Param("hostName") String requiredHostName) {
		return( gikb11HostNodeRepository.findByHostNameIdx(requiredClusterId,
			requiredHostName));
	}

	/**
	 *	IGiKbHostNodeByHostNameIdxKey entity finder convenience method for object-cored access.
	 *
	 *		@param key The IGiKbHostNodeByHostNameIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaHostNode findByHostNameIdx(IGiKbHostNodeByHostNameIdxKey key) {
		return( gikb11HostNodeRepository.findByHostNameIdx(key.getRequiredClusterId(), key.getRequiredHostName()));
	}

	// GiKbHostNode specified lock-by-index methods

	/**
	 *	Argument-cored lock database entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredClusterId
	 *		@param requiredHostNodeId
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaHostNode lockByIdIdx(@Param("clusterId") long requiredClusterId,
		@Param("hostNodeId") long requiredHostNodeId) {
		return( gikb11HostNodeRepository.lockByIdIdx(requiredClusterId,
			requiredHostNodeId));
	}

	/**
	 *	IGiKbHostNodePKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaHostNode lockByIdIdx(IGiKbHostNodePKey key) {
		return( gikb11HostNodeRepository.lockByIdIdx(key.getRequiredClusterId(), key.getRequiredHostNodeId()));
	}

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredClusterId
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaHostNode> lockByClusterIdx(@Param("clusterId") long requiredClusterId) {
		return( gikb11HostNodeRepository.lockByClusterIdx(requiredClusterId));
	}

	/**
	 *	IGiKbHostNodeByClusterIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaHostNode> lockByClusterIdx(IGiKbHostNodeByClusterIdxKey key) {
		return( gikb11HostNodeRepository.lockByClusterIdx(key.getRequiredClusterId()));
	}

	/**
	 *	Argument-cored lock database entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredClusterId
	 *		@param requiredDescription
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaHostNode lockByUDescrIdx(@Param("clusterId") long requiredClusterId,
		@Param("description") String requiredDescription) {
		return( gikb11HostNodeRepository.lockByUDescrIdx(requiredClusterId,
			requiredDescription));
	}

	/**
	 *	IGiKbHostNodeByUDescrIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaHostNode lockByUDescrIdx(IGiKbHostNodeByUDescrIdxKey key) {
		return( gikb11HostNodeRepository.lockByUDescrIdx(key.getRequiredClusterId(), key.getRequiredDescription()));
	}

	/**
	 *	Argument-cored lock database entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredClusterId
	 *		@param requiredHostName
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaHostNode lockByHostNameIdx(@Param("clusterId") long requiredClusterId,
		@Param("hostName") String requiredHostName) {
		return( gikb11HostNodeRepository.lockByHostNameIdx(requiredClusterId,
			requiredHostName));
	}

	/**
	 *	IGiKbHostNodeByHostNameIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaHostNode lockByHostNameIdx(IGiKbHostNodeByHostNameIdxKey key) {
		return( gikb11HostNodeRepository.lockByHostNameIdx(key.getRequiredClusterId(), key.getRequiredHostName()));
	}

	// GiKbHostNode specified delete-by-index methods

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredClusterId
	 *		@param requiredHostNodeId
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByIdIdx(@Param("clusterId") long requiredClusterId,
		@Param("hostNodeId") long requiredHostNodeId) {
		gikb11HostNodeRepository.deleteByIdIdx(requiredClusterId,
			requiredHostNodeId);
	}

	/**
	 *	IGiKbHostNodeByIdIdxKey based lock method for object-cored access.
	 *
	 *		@param key The IGiKbHostNodeByIdIdxKey of the entity to be locked.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByIdIdx(IGiKbHostNodePKey key) {
		gikb11HostNodeRepository.deleteByIdIdx(key.getRequiredClusterId(), key.getRequiredHostNodeId());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredClusterId
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByClusterIdx(@Param("clusterId") long requiredClusterId) {
		gikb11HostNodeRepository.deleteByClusterIdx(requiredClusterId);
	}

	/**
	 *	IGiKbHostNodeByClusterIdxKey based lock method for object-cored access.
	 *
	 *		@param key The IGiKbHostNodeByClusterIdxKey of the entity to be locked.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByClusterIdx(IGiKbHostNodeByClusterIdxKey key) {
		gikb11HostNodeRepository.deleteByClusterIdx(key.getRequiredClusterId());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredClusterId
	 *		@param requiredDescription
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByUDescrIdx(@Param("clusterId") long requiredClusterId,
		@Param("description") String requiredDescription) {
		gikb11HostNodeRepository.deleteByUDescrIdx(requiredClusterId,
			requiredDescription);
	}

	/**
	 *	IGiKbHostNodeByUDescrIdxKey based lock method for object-cored access.
	 *
	 *		@param key The IGiKbHostNodeByUDescrIdxKey of the entity to be locked.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByUDescrIdx(IGiKbHostNodeByUDescrIdxKey key) {
		gikb11HostNodeRepository.deleteByUDescrIdx(key.getRequiredClusterId(), key.getRequiredDescription());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredClusterId
	 *		@param requiredHostName
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByHostNameIdx(@Param("clusterId") long requiredClusterId,
		@Param("hostName") String requiredHostName) {
		gikb11HostNodeRepository.deleteByHostNameIdx(requiredClusterId,
			requiredHostName);
	}

	/**
	 *	IGiKbHostNodeByHostNameIdxKey based lock method for object-cored access.
	 *
	 *		@param key The IGiKbHostNodeByHostNameIdxKey of the entity to be locked.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByHostNameIdx(IGiKbHostNodeByHostNameIdxKey key) {
		gikb11HostNodeRepository.deleteByHostNameIdx(key.getRequiredClusterId(), key.getRequiredHostName());
	}

}
