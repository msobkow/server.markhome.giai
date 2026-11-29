// Description: Java 25 Spring JPA Service for HostNode

/*
 *	server.markhome.giai.GiKb
 *
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow
 *	
 *	server.markhome.giai.gikb - Guided Intelligence Architecture Implementation v1.1.42 GiKB - Guided Intelligence Knowledge Base
 *	
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow (mark.sobkow@gmail.com)
 *	
 *	Licensed under the GNU General Public License, Version 3.0 or later with classpath exception, or under a Commercial License
 *	purchased from Mark Stephen Sobkow by contacting him at mark.sobkow@gmail.com and negotiating terms to cover your legal
 *	requirements for your product and tool development plans, arrange payment using Canadian legal currency transfer facilities,
 *	and receive your customized Commercial License granting permission to extend and enhance the GNU GPL 3.0 or later licensed
 *	code base that comprises the Guided Intelligence Knowledge Base definition and implementation.
 *	
 *	In the event that you purchase a Commercial Development License, your License will be terminated if your organization distributes the application source
 *	code externally, allows external users to access the resulting applications, or the organization is rebranded, merged, or restructured, or if you violate
 *	International or Canadian Legal Restrictions on Software Development and Deployment.
 *	
 *	In the event that you purchase a Commercial Distribution License, your License will be terminated if your oganization is rebranded, merged, or restructured.
 *	
 *	In the event that you purchase a Transferrable Commercial License, your License is only terminated if your organization develops or produces illegal software
 *	tools and technologies according to International Treaty Law, or Laws of the Country of Canada, in accordance with the legal restrictions on Canadian Application
 *	Source Code Development, Deployment, and Distribution.
 *	
 *	Any one of these Licenses comprises your organization's "License". You may not use these files nor derive variations of them except in compliance with the
 *	License or Commercial License applicable to the source code files in question.
 *	
 *	Samples of the Commercial License permission grants are available at the following URL.  You should also have received samples of the commercial licenses with
 *	this module of application code or configuration and driver data.
 *	
 *		https://msobkow.github.io/mark-stephen-sobkows-licenses/
 *		file:sample-giai-v1_1-ethical-development-license.txt
 *		file:sample-giai-v1_1-ethical-deployment-license.txt
 *		file:sample-giai-v1_1-ethical-distribution-license.txt
 *		file:sample-giai-v1_1-transferrable-ethical-license.txt
 *	
 *	but do not actually grant any permissions to your organization as they have not yet been negotiated for, paid for, or delivered to your organization; they are
 *	only examples of what permissions the Commercial Licenses grant.
 *	
 *	You may obtain a copy of the General Public License at:
 *	
 *		http://gnu.org/
 *	
 *	Unless required by applicable law or agreed to in writing, software distributed under the Licenses is distributed on an "AS IS" BASIS, WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND,
 *	either express or implied, unless required by International Law and Treaty Agreements with Canada as a Signatory as interpreted by the International Criminal Court, the Canadian
 *	Constition, the Canadian Charter of Rights, or Canadian Federal Law as interpreted by our Supreme Court of Canada.  See the Licenses for the specific language governing permissions
 *	and limitations under the Licenses.
 *	
 *	If you wish to modify and use this code without publishing your changes, or integrate it with proprietary code, please contact Mark Stephen Sobkow
 *	for a commercial license at mark.sobkow@gmail.com.
 *	
 *	SPDX-License-Identifier: GPL-3.0-or-later
 *	SPDX-License-Identifier: LicenseRef-sample-giai-v1_1-ethical-development-license
 *	SPDX-License-Identifier: LicenseRef-sample-giai-v1_1-ethical-deployment-license
 *	SPDX-License-Identifier: LicenseRef-sample-giai-v1_1-ethical-distribution-license
 *	SPDX-License-Identifier: LicenseRef-sample-giai-v1_1-transferrable-ethical-license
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
