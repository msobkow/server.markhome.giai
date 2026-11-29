// Description: Java 25 Spring JPA Service for TSecGrpInc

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
 *	Service for the GiKbTSecGrpInc entities defined in server.markhome.giai.v1_1.gikb.gikb.jpa
 *	using the GiKbTSecGrpIncRepository to access them.
 */
@Service("gikb11JpaTSecGrpIncService")
public class GiKbJpaTSecGrpIncService {

	@Autowired
	@Qualifier("gikb11EntityManagerFactory")
	private LocalContainerEntityManagerFactoryBean gikb11EntityManagerFactory;

	@Autowired
	private GiKbJpaTSecGrpIncRepository gikb11TSecGrpIncRepository;

	/**
	 *	Create an entity, generating any database keys required along the way.
	 *
	 *		@param	data	The entity to be instantiated; must be a specific instance of GiKbJpaTSecGrpInc, not a subclass.
	 *
	 *		@return The updated/created entity.
	 */
	@Transactional(propagation = Propagation.REQUIRED,rollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaTSecGrpInc create(GiKbJpaTSecGrpInc data) {
		final String S_ProcName = "create";
		if (data == null) {
			return( null );
		}
		long originalRequiredTSecGrpIncId = data.getPKey().getRequiredTSecGrpIncId();
		boolean generatedRequiredTSecGrpIncId = false;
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
		if (data.getRequiredContainerGroup() == null) {
			throw new CFUnresolvedRelationException(getClass(),
				S_ProcName,
				"Container",
				"Container",
				"data.requiredContainerGroup",
				"data.requiredContainerGroup",
				"TSecGroup",
				"TSecGroup",
				null);
		}
		if (data.getRequiredParentSubGroup() == null) {
			throw new CFUnresolvedRelationException(getClass(),
				S_ProcName,
				"Parent",
				"Parent",
				"data.requiredParentSubGroup",
				"data.requiredParentSubGroup",
				"TSecGroup",
				"TSecGroup",
				null);
		}
		if( data.getRequiredTSecGroupId() < IGiKbTSecGrpInc.TSECGROUPID_MIN_VALUE ) {
			throw new CFArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"getRequiredTSecGroupId()",
				data.getRequiredTSecGroupId(),
				IGiKbTSecGrpInc.TSECGROUPID_MIN_VALUE );
		}
		if( data.getRequiredIncludeGroupId() < IGiKbTSecGrpInc.INCLUDEGROUPID_MIN_VALUE ) {
			throw new CFArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"getRequiredIncludeGroupId()",
				data.getRequiredIncludeGroupId(),
				IGiKbTSecGrpInc.INCLUDEGROUPID_MIN_VALUE );
		}
		try {
			if(data.getPKey() != null && gikb11TSecGrpIncRepository.existsById((GiKbJpaTSecGrpIncPKey)data.getPKey())) {
				return( (GiKbJpaTSecGrpInc)(gikb11TSecGrpIncRepository.findById((GiKbJpaTSecGrpIncPKey)(data.getPKey())).get()));
			}
			if (data.getRequiredRevision() <= 0) {
				data.setRequiredRevision(1);
			}
			LocalDateTime now = LocalDateTime.now();
			data.setCreatedAt(now);
			data.setUpdatedAt(now);
			return gikb11TSecGrpIncRepository.save(data);
		}
		catch(Exception ex) {
				if(generatedRequiredTSecGrpIncId) {
					data.setRequiredTSecGrpIncId(originalRequiredTSecGrpIncId);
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
	public GiKbJpaTSecGrpInc update(GiKbJpaTSecGrpInc data) {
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
		if (data.getRequiredContainerGroup() == null) {
			throw new CFUnresolvedRelationException(getClass(),
				S_ProcName,
				"Container",
				"Container",
				"data.requiredContainerGroup",
				"data.requiredContainerGroup",
				"TSecGroup",
				"TSecGroup",
				null);
		}
		if (data.getRequiredParentSubGroup() == null) {
			throw new CFUnresolvedRelationException(getClass(),
				S_ProcName,
				"Parent",
				"Parent",
				"data.requiredParentSubGroup",
				"data.requiredParentSubGroup",
				"TSecGroup",
				"TSecGroup",
				null);
		}
		if( data.getRequiredTSecGroupId() < IGiKbTSecGrpInc.TSECGROUPID_MIN_VALUE ) {
			throw new CFArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"getRequiredTSecGroupId()",
				data.getRequiredTSecGroupId(),
				IGiKbTSecGrpInc.TSECGROUPID_MIN_VALUE );
		}
		if( data.getRequiredIncludeGroupId() < IGiKbTSecGrpInc.INCLUDEGROUPID_MIN_VALUE ) {
			throw new CFArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"getRequiredIncludeGroupId()",
				data.getRequiredIncludeGroupId(),
				IGiKbTSecGrpInc.INCLUDEGROUPID_MIN_VALUE );
		}
		// Ensure the entity exists and that the revision matches
		GiKbJpaTSecGrpInc existing = gikb11TSecGrpIncRepository.findById((GiKbJpaTSecGrpIncPKey)(data.getPKey()))
			.orElseThrow(() -> new CFCollisionDetectedException(getClass(), S_ProcName, data.getPKey()));
		if (existing.getRequiredRevision() != data.getRequiredRevision()) {
			throw new CFCollisionDetectedException(getClass(), S_ProcName, data.getPKey());
		}
		// Apply superior data relationships of GiKbTSecGrpInc to existing object
		existing.setRequiredContainerGroup(data.getRequiredContainerGroup());
		existing.setRequiredParentSubGroup(data.getRequiredParentSubGroup());
		// Apply data columns of GiKbTSecGrpInc to existing object
		existing.setRequiredTSecGroupId(data.getRequiredTSecGroupId());
		existing.setRequiredIncludeGroupId(data.getRequiredIncludeGroupId());
		// Update the audit columns
		data.setUpdatedAt(LocalDateTime.now());
		// Save the changes we've made
		return gikb11TSecGrpIncRepository.save(existing);
	}

	/**
	 *	Argument-cored find database instance for compatibility with the current MSS code factory code base.
	 *
	 *		@param requiredTenantId
	 *		@param requiredTSecGrpIncId
	 *
	 *		@return The retrieved entity, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaTSecGrpInc find(@Param("tenantId") long requiredTenantId,
		@Param("tSecGrpIncId") long requiredTSecGrpIncId) {
		return( gikb11TSecGrpIncRepository.get(requiredTenantId,
			requiredTSecGrpIncId));
	}

	/**
	 *	IGiKbTSecGrpIncPKey based find method for object-cored access.
	 *
	 *		@param key The key of the entity to be find.
	 *
	 *		@return The entity find, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaTSecGrpInc find(IGiKbTSecGrpIncPKey key) {
		return( gikb11TSecGrpIncRepository.get(key.getRequiredTenantId(), key.getRequiredTSecGrpIncId()));
	}

	/**
	 *	Retrieve all entities from the repository
	 *
	 *		@return The list of retrieved entities, which may be empty
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaTSecGrpInc> findAll() {
		return( gikb11TSecGrpIncRepository.findAll() );
	}

	// GiKbTSecGrpInc specified index finders

	/**
	 *	Find zero or more entities into a List using the columns of the IGiKbTSecGrpIncByTenantIdxKey as arguments.
	 *
	 *		@param requiredTenantId
	 *
	 *		@return List&lt;GiKbJpaTSecGrpInc&gt; of the found entities, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaTSecGrpInc> findByTenantIdx(@Param("tenantId") long requiredTenantId) {
		return( gikb11TSecGrpIncRepository.findByTenantIdx(requiredTenantId));
	}

	/**
	 *	IGiKbTSecGrpIncByTenantIdxKey entity list finder convenience method for object-cored access.
	 *
	 *		@param key The IGiKbTSecGrpIncByTenantIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaTSecGrpInc> findByTenantIdx(IGiKbTSecGrpIncByTenantIdxKey key) {
		return( gikb11TSecGrpIncRepository.findByTenantIdx(key.getRequiredTenantId()));
	}

	/**
	 *	Find zero or more entities into a List using the columns of the IGiKbTSecGrpIncByGroupIdxKey as arguments.
	 *
	 *		@param requiredTenantId
	 *		@param requiredTSecGroupId
	 *
	 *		@return List&lt;GiKbJpaTSecGrpInc&gt; of the found entities, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaTSecGrpInc> findByGroupIdx(@Param("tenantId") long requiredTenantId,
		@Param("tSecGroupId") int requiredTSecGroupId) {
		return( gikb11TSecGrpIncRepository.findByGroupIdx(requiredTenantId,
			requiredTSecGroupId));
	}

	/**
	 *	IGiKbTSecGrpIncByGroupIdxKey entity list finder convenience method for object-cored access.
	 *
	 *		@param key The IGiKbTSecGrpIncByGroupIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaTSecGrpInc> findByGroupIdx(IGiKbTSecGrpIncByGroupIdxKey key) {
		return( gikb11TSecGrpIncRepository.findByGroupIdx(key.getRequiredTenantId(), key.getRequiredTSecGroupId()));
	}

	/**
	 *	Find zero or more entities into a List using the columns of the IGiKbTSecGrpIncByIncludeIdxKey as arguments.
	 *
	 *		@param requiredTenantId
	 *		@param requiredIncludeGroupId
	 *
	 *		@return List&lt;GiKbJpaTSecGrpInc&gt; of the found entities, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaTSecGrpInc> findByIncludeIdx(@Param("tenantId") long requiredTenantId,
		@Param("includeGroupId") int requiredIncludeGroupId) {
		return( gikb11TSecGrpIncRepository.findByIncludeIdx(requiredTenantId,
			requiredIncludeGroupId));
	}

	/**
	 *	IGiKbTSecGrpIncByIncludeIdxKey entity list finder convenience method for object-cored access.
	 *
	 *		@param key The IGiKbTSecGrpIncByIncludeIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaTSecGrpInc> findByIncludeIdx(IGiKbTSecGrpIncByIncludeIdxKey key) {
		return( gikb11TSecGrpIncRepository.findByIncludeIdx(key.getRequiredTenantId(), key.getRequiredIncludeGroupId()));
	}

	/**
	 *	Find an entity using the columns of the IGiKbTSecGrpIncByUIncludeIdxKey as arguments.
	 *
	 *		@param requiredTenantId
	 *		@param requiredTSecGroupId
	 *		@param requiredIncludeGroupId
	 *
	 *		@return The found entity, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaTSecGrpInc findByUIncludeIdx(@Param("tenantId") long requiredTenantId,
		@Param("tSecGroupId") int requiredTSecGroupId,
		@Param("includeGroupId") int requiredIncludeGroupId) {
		return( gikb11TSecGrpIncRepository.findByUIncludeIdx(requiredTenantId,
			requiredTSecGroupId,
			requiredIncludeGroupId));
	}

	/**
	 *	IGiKbTSecGrpIncByUIncludeIdxKey entity finder convenience method for object-cored access.
	 *
	 *		@param key The IGiKbTSecGrpIncByUIncludeIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaTSecGrpInc findByUIncludeIdx(IGiKbTSecGrpIncByUIncludeIdxKey key) {
		return( gikb11TSecGrpIncRepository.findByUIncludeIdx(key.getRequiredTenantId(), key.getRequiredTSecGroupId(), key.getRequiredIncludeGroupId()));
	}

	// GiKbTSecGrpInc specified lock-by-index methods

	/**
	 *	Argument-cored lock database entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredTenantId
	 *		@param requiredTSecGrpIncId
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaTSecGrpInc lockByIdIdx(@Param("tenantId") long requiredTenantId,
		@Param("tSecGrpIncId") long requiredTSecGrpIncId) {
		return( gikb11TSecGrpIncRepository.lockByIdIdx(requiredTenantId,
			requiredTSecGrpIncId));
	}

	/**
	 *	IGiKbTSecGrpIncPKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaTSecGrpInc lockByIdIdx(IGiKbTSecGrpIncPKey key) {
		return( gikb11TSecGrpIncRepository.lockByIdIdx(key.getRequiredTenantId(), key.getRequiredTSecGrpIncId()));
	}

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredTenantId
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaTSecGrpInc> lockByTenantIdx(@Param("tenantId") long requiredTenantId) {
		return( gikb11TSecGrpIncRepository.lockByTenantIdx(requiredTenantId));
	}

	/**
	 *	IGiKbTSecGrpIncByTenantIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaTSecGrpInc> lockByTenantIdx(IGiKbTSecGrpIncByTenantIdxKey key) {
		return( gikb11TSecGrpIncRepository.lockByTenantIdx(key.getRequiredTenantId()));
	}

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredTenantId
	 *		@param requiredTSecGroupId
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaTSecGrpInc> lockByGroupIdx(@Param("tenantId") long requiredTenantId,
		@Param("tSecGroupId") int requiredTSecGroupId) {
		return( gikb11TSecGrpIncRepository.lockByGroupIdx(requiredTenantId,
			requiredTSecGroupId));
	}

	/**
	 *	IGiKbTSecGrpIncByGroupIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaTSecGrpInc> lockByGroupIdx(IGiKbTSecGrpIncByGroupIdxKey key) {
		return( gikb11TSecGrpIncRepository.lockByGroupIdx(key.getRequiredTenantId(), key.getRequiredTSecGroupId()));
	}

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredTenantId
	 *		@param requiredIncludeGroupId
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaTSecGrpInc> lockByIncludeIdx(@Param("tenantId") long requiredTenantId,
		@Param("includeGroupId") int requiredIncludeGroupId) {
		return( gikb11TSecGrpIncRepository.lockByIncludeIdx(requiredTenantId,
			requiredIncludeGroupId));
	}

	/**
	 *	IGiKbTSecGrpIncByIncludeIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaTSecGrpInc> lockByIncludeIdx(IGiKbTSecGrpIncByIncludeIdxKey key) {
		return( gikb11TSecGrpIncRepository.lockByIncludeIdx(key.getRequiredTenantId(), key.getRequiredIncludeGroupId()));
	}

	/**
	 *	Argument-cored lock database entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredTenantId
	 *		@param requiredTSecGroupId
	 *		@param requiredIncludeGroupId
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaTSecGrpInc lockByUIncludeIdx(@Param("tenantId") long requiredTenantId,
		@Param("tSecGroupId") int requiredTSecGroupId,
		@Param("includeGroupId") int requiredIncludeGroupId) {
		return( gikb11TSecGrpIncRepository.lockByUIncludeIdx(requiredTenantId,
			requiredTSecGroupId,
			requiredIncludeGroupId));
	}

	/**
	 *	IGiKbTSecGrpIncByUIncludeIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaTSecGrpInc lockByUIncludeIdx(IGiKbTSecGrpIncByUIncludeIdxKey key) {
		return( gikb11TSecGrpIncRepository.lockByUIncludeIdx(key.getRequiredTenantId(), key.getRequiredTSecGroupId(), key.getRequiredIncludeGroupId()));
	}

	// GiKbTSecGrpInc specified delete-by-index methods

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredTenantId
	 *		@param requiredTSecGrpIncId
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByIdIdx(@Param("tenantId") long requiredTenantId,
		@Param("tSecGrpIncId") long requiredTSecGrpIncId) {
		gikb11TSecGrpIncRepository.deleteByIdIdx(requiredTenantId,
			requiredTSecGrpIncId);
	}

	/**
	 *	IGiKbTSecGrpIncByIdIdxKey based lock method for object-cored access.
	 *
	 *		@param key The IGiKbTSecGrpIncByIdIdxKey of the entity to be locked.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByIdIdx(IGiKbTSecGrpIncPKey key) {
		gikb11TSecGrpIncRepository.deleteByIdIdx(key.getRequiredTenantId(), key.getRequiredTSecGrpIncId());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredTenantId
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByTenantIdx(@Param("tenantId") long requiredTenantId) {
		gikb11TSecGrpIncRepository.deleteByTenantIdx(requiredTenantId);
	}

	/**
	 *	IGiKbTSecGrpIncByTenantIdxKey based lock method for object-cored access.
	 *
	 *		@param key The IGiKbTSecGrpIncByTenantIdxKey of the entity to be locked.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByTenantIdx(IGiKbTSecGrpIncByTenantIdxKey key) {
		gikb11TSecGrpIncRepository.deleteByTenantIdx(key.getRequiredTenantId());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredTenantId
	 *		@param requiredTSecGroupId
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByGroupIdx(@Param("tenantId") long requiredTenantId,
		@Param("tSecGroupId") int requiredTSecGroupId) {
		gikb11TSecGrpIncRepository.deleteByGroupIdx(requiredTenantId,
			requiredTSecGroupId);
	}

	/**
	 *	IGiKbTSecGrpIncByGroupIdxKey based lock method for object-cored access.
	 *
	 *		@param key The IGiKbTSecGrpIncByGroupIdxKey of the entity to be locked.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByGroupIdx(IGiKbTSecGrpIncByGroupIdxKey key) {
		gikb11TSecGrpIncRepository.deleteByGroupIdx(key.getRequiredTenantId(), key.getRequiredTSecGroupId());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredTenantId
	 *		@param requiredIncludeGroupId
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByIncludeIdx(@Param("tenantId") long requiredTenantId,
		@Param("includeGroupId") int requiredIncludeGroupId) {
		gikb11TSecGrpIncRepository.deleteByIncludeIdx(requiredTenantId,
			requiredIncludeGroupId);
	}

	/**
	 *	IGiKbTSecGrpIncByIncludeIdxKey based lock method for object-cored access.
	 *
	 *		@param key The IGiKbTSecGrpIncByIncludeIdxKey of the entity to be locked.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByIncludeIdx(IGiKbTSecGrpIncByIncludeIdxKey key) {
		gikb11TSecGrpIncRepository.deleteByIncludeIdx(key.getRequiredTenantId(), key.getRequiredIncludeGroupId());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredTenantId
	 *		@param requiredTSecGroupId
	 *		@param requiredIncludeGroupId
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByUIncludeIdx(@Param("tenantId") long requiredTenantId,
		@Param("tSecGroupId") int requiredTSecGroupId,
		@Param("includeGroupId") int requiredIncludeGroupId) {
		gikb11TSecGrpIncRepository.deleteByUIncludeIdx(requiredTenantId,
			requiredTSecGroupId,
			requiredIncludeGroupId);
	}

	/**
	 *	IGiKbTSecGrpIncByUIncludeIdxKey based lock method for object-cored access.
	 *
	 *		@param key The IGiKbTSecGrpIncByUIncludeIdxKey of the entity to be locked.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByUIncludeIdx(IGiKbTSecGrpIncByUIncludeIdxKey key) {
		gikb11TSecGrpIncRepository.deleteByUIncludeIdx(key.getRequiredTenantId(), key.getRequiredTSecGroupId(), key.getRequiredIncludeGroupId());
	}

}
