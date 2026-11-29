// Description: Java 25 Spring JPA Service for TSecGrpMemb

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
 *	Service for the GiKbTSecGrpMemb entities defined in server.markhome.giai.v1_1.gikb.gikb.jpa
 *	using the GiKbTSecGrpMembRepository to access them.
 */
@Service("gikb11JpaTSecGrpMembService")
public class GiKbJpaTSecGrpMembService {

	@Autowired
	@Qualifier("gikb11EntityManagerFactory")
	private LocalContainerEntityManagerFactoryBean gikb11EntityManagerFactory;

	@Autowired
	private GiKbJpaTSecGrpMembRepository gikb11TSecGrpMembRepository;

	/**
	 *	Create an entity, generating any database keys required along the way.
	 *
	 *		@param	data	The entity to be instantiated; must be a specific instance of GiKbJpaTSecGrpMemb, not a subclass.
	 *
	 *		@return The updated/created entity.
	 */
	@Transactional(propagation = Propagation.REQUIRED,rollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaTSecGrpMemb create(GiKbJpaTSecGrpMemb data) {
		final String S_ProcName = "create";
		if (data == null) {
			return( null );
		}
		long originalRequiredTSecGrpMembId = data.getPKey().getRequiredTSecGrpMembId();
		boolean generatedRequiredTSecGrpMembId = false;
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
		if( data.getRequiredTSecGroupId() < IGiKbTSecGrpMemb.TSECGROUPID_MIN_VALUE ) {
			throw new CFArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"getRequiredTSecGroupId()",
				data.getRequiredTSecGroupId(),
				IGiKbTSecGrpMemb.TSECGROUPID_MIN_VALUE );
		}
		if(data.getRequiredSecUserId() == null) {
			throw new CFNullArgumentException(getClass(),
				S_ProcName,
				0,
				"data.requiredSecUserId");
		}
		try {
			if(data.getPKey() != null && gikb11TSecGrpMembRepository.existsById((GiKbJpaTSecGrpMembPKey)data.getPKey())) {
				return( (GiKbJpaTSecGrpMemb)(gikb11TSecGrpMembRepository.findById((GiKbJpaTSecGrpMembPKey)(data.getPKey())).get()));
			}
			if (data.getRequiredRevision() <= 0) {
				data.setRequiredRevision(1);
			}
			LocalDateTime now = LocalDateTime.now();
			data.setCreatedAt(now);
			data.setUpdatedAt(now);
			return gikb11TSecGrpMembRepository.save(data);
		}
		catch(Exception ex) {
				if(generatedRequiredTSecGrpMembId) {
					data.setRequiredTSecGrpMembId(originalRequiredTSecGrpMembId);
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
	public GiKbJpaTSecGrpMemb update(GiKbJpaTSecGrpMemb data) {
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
		if( data.getRequiredTSecGroupId() < IGiKbTSecGrpMemb.TSECGROUPID_MIN_VALUE ) {
			throw new CFArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"getRequiredTSecGroupId()",
				data.getRequiredTSecGroupId(),
				IGiKbTSecGrpMemb.TSECGROUPID_MIN_VALUE );
		}
		if(data.getRequiredSecUserId() == null) {
			throw new CFNullArgumentException(getClass(),
				S_ProcName,
				0,
				"data.requiredSecUserId");
		}
		// Ensure the entity exists and that the revision matches
		GiKbJpaTSecGrpMemb existing = gikb11TSecGrpMembRepository.findById((GiKbJpaTSecGrpMembPKey)(data.getPKey()))
			.orElseThrow(() -> new CFCollisionDetectedException(getClass(), S_ProcName, data.getPKey()));
		if (existing.getRequiredRevision() != data.getRequiredRevision()) {
			throw new CFCollisionDetectedException(getClass(), S_ProcName, data.getPKey());
		}
		// Apply superior data relationships of GiKbTSecGrpMemb to existing object
		existing.setRequiredContainerGroup(data.getRequiredContainerGroup());
		existing.setRequiredParentUser(data.getRequiredParentUser());
		// Apply data columns of GiKbTSecGrpMemb to existing object
		existing.setRequiredTSecGroupId(data.getRequiredTSecGroupId());
		existing.setRequiredSecUserId(data.getRequiredSecUserId());
		// Update the audit columns
		data.setUpdatedAt(LocalDateTime.now());
		// Save the changes we've made
		return gikb11TSecGrpMembRepository.save(existing);
	}

	/**
	 *	Argument-cored find database instance for compatibility with the current MSS code factory code base.
	 *
	 *		@param requiredTenantId
	 *		@param requiredTSecGrpMembId
	 *
	 *		@return The retrieved entity, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaTSecGrpMemb find(@Param("tenantId") long requiredTenantId,
		@Param("tSecGrpMembId") long requiredTSecGrpMembId) {
		return( gikb11TSecGrpMembRepository.get(requiredTenantId,
			requiredTSecGrpMembId));
	}

	/**
	 *	IGiKbTSecGrpMembPKey based find method for object-cored access.
	 *
	 *		@param key The key of the entity to be find.
	 *
	 *		@return The entity find, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaTSecGrpMemb find(IGiKbTSecGrpMembPKey key) {
		return( gikb11TSecGrpMembRepository.get(key.getRequiredTenantId(), key.getRequiredTSecGrpMembId()));
	}

	/**
	 *	Retrieve all entities from the repository
	 *
	 *		@return The list of retrieved entities, which may be empty
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaTSecGrpMemb> findAll() {
		return( gikb11TSecGrpMembRepository.findAll() );
	}

	// GiKbTSecGrpMemb specified index finders

	/**
	 *	Find zero or more entities into a List using the columns of the IGiKbTSecGrpMembByTenantIdxKey as arguments.
	 *
	 *		@param requiredTenantId
	 *
	 *		@return List&lt;GiKbJpaTSecGrpMemb&gt; of the found entities, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaTSecGrpMemb> findByTenantIdx(@Param("tenantId") long requiredTenantId) {
		return( gikb11TSecGrpMembRepository.findByTenantIdx(requiredTenantId));
	}

	/**
	 *	IGiKbTSecGrpMembByTenantIdxKey entity list finder convenience method for object-cored access.
	 *
	 *		@param key The IGiKbTSecGrpMembByTenantIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaTSecGrpMemb> findByTenantIdx(IGiKbTSecGrpMembByTenantIdxKey key) {
		return( gikb11TSecGrpMembRepository.findByTenantIdx(key.getRequiredTenantId()));
	}

	/**
	 *	Find zero or more entities into a List using the columns of the IGiKbTSecGrpMembByGroupIdxKey as arguments.
	 *
	 *		@param requiredTenantId
	 *		@param requiredTSecGroupId
	 *
	 *		@return List&lt;GiKbJpaTSecGrpMemb&gt; of the found entities, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaTSecGrpMemb> findByGroupIdx(@Param("tenantId") long requiredTenantId,
		@Param("tSecGroupId") int requiredTSecGroupId) {
		return( gikb11TSecGrpMembRepository.findByGroupIdx(requiredTenantId,
			requiredTSecGroupId));
	}

	/**
	 *	IGiKbTSecGrpMembByGroupIdxKey entity list finder convenience method for object-cored access.
	 *
	 *		@param key The IGiKbTSecGrpMembByGroupIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaTSecGrpMemb> findByGroupIdx(IGiKbTSecGrpMembByGroupIdxKey key) {
		return( gikb11TSecGrpMembRepository.findByGroupIdx(key.getRequiredTenantId(), key.getRequiredTSecGroupId()));
	}

	/**
	 *	Find zero or more entities into a List using the columns of the IGiKbTSecGrpMembByUserIdxKey as arguments.
	 *
	 *		@param requiredSecUserId
	 *
	 *		@return List&lt;GiKbJpaTSecGrpMemb&gt; of the found entities, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaTSecGrpMemb> findByUserIdx(@Param("secUserId") UUID requiredSecUserId) {
		return( gikb11TSecGrpMembRepository.findByUserIdx(requiredSecUserId));
	}

	/**
	 *	IGiKbTSecGrpMembByUserIdxKey entity list finder convenience method for object-cored access.
	 *
	 *		@param key The IGiKbTSecGrpMembByUserIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaTSecGrpMemb> findByUserIdx(IGiKbTSecGrpMembByUserIdxKey key) {
		return( gikb11TSecGrpMembRepository.findByUserIdx(key.getRequiredSecUserId()));
	}

	/**
	 *	Find an entity using the columns of the IGiKbTSecGrpMembByUUserIdxKey as arguments.
	 *
	 *		@param requiredTenantId
	 *		@param requiredTSecGroupId
	 *		@param requiredSecUserId
	 *
	 *		@return The found entity, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaTSecGrpMemb findByUUserIdx(@Param("tenantId") long requiredTenantId,
		@Param("tSecGroupId") int requiredTSecGroupId,
		@Param("secUserId") UUID requiredSecUserId) {
		return( gikb11TSecGrpMembRepository.findByUUserIdx(requiredTenantId,
			requiredTSecGroupId,
			requiredSecUserId));
	}

	/**
	 *	IGiKbTSecGrpMembByUUserIdxKey entity finder convenience method for object-cored access.
	 *
	 *		@param key The IGiKbTSecGrpMembByUUserIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaTSecGrpMemb findByUUserIdx(IGiKbTSecGrpMembByUUserIdxKey key) {
		return( gikb11TSecGrpMembRepository.findByUUserIdx(key.getRequiredTenantId(), key.getRequiredTSecGroupId(), key.getRequiredSecUserId()));
	}

	// GiKbTSecGrpMemb specified lock-by-index methods

	/**
	 *	Argument-cored lock database entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredTenantId
	 *		@param requiredTSecGrpMembId
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaTSecGrpMemb lockByIdIdx(@Param("tenantId") long requiredTenantId,
		@Param("tSecGrpMembId") long requiredTSecGrpMembId) {
		return( gikb11TSecGrpMembRepository.lockByIdIdx(requiredTenantId,
			requiredTSecGrpMembId));
	}

	/**
	 *	IGiKbTSecGrpMembPKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaTSecGrpMemb lockByIdIdx(IGiKbTSecGrpMembPKey key) {
		return( gikb11TSecGrpMembRepository.lockByIdIdx(key.getRequiredTenantId(), key.getRequiredTSecGrpMembId()));
	}

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredTenantId
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaTSecGrpMemb> lockByTenantIdx(@Param("tenantId") long requiredTenantId) {
		return( gikb11TSecGrpMembRepository.lockByTenantIdx(requiredTenantId));
	}

	/**
	 *	IGiKbTSecGrpMembByTenantIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaTSecGrpMemb> lockByTenantIdx(IGiKbTSecGrpMembByTenantIdxKey key) {
		return( gikb11TSecGrpMembRepository.lockByTenantIdx(key.getRequiredTenantId()));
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
	public List<GiKbJpaTSecGrpMemb> lockByGroupIdx(@Param("tenantId") long requiredTenantId,
		@Param("tSecGroupId") int requiredTSecGroupId) {
		return( gikb11TSecGrpMembRepository.lockByGroupIdx(requiredTenantId,
			requiredTSecGroupId));
	}

	/**
	 *	IGiKbTSecGrpMembByGroupIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaTSecGrpMemb> lockByGroupIdx(IGiKbTSecGrpMembByGroupIdxKey key) {
		return( gikb11TSecGrpMembRepository.lockByGroupIdx(key.getRequiredTenantId(), key.getRequiredTSecGroupId()));
	}

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredSecUserId
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaTSecGrpMemb> lockByUserIdx(@Param("secUserId") UUID requiredSecUserId) {
		return( gikb11TSecGrpMembRepository.lockByUserIdx(requiredSecUserId));
	}

	/**
	 *	IGiKbTSecGrpMembByUserIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaTSecGrpMemb> lockByUserIdx(IGiKbTSecGrpMembByUserIdxKey key) {
		return( gikb11TSecGrpMembRepository.lockByUserIdx(key.getRequiredSecUserId()));
	}

	/**
	 *	Argument-cored lock database entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredTenantId
	 *		@param requiredTSecGroupId
	 *		@param requiredSecUserId
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaTSecGrpMemb lockByUUserIdx(@Param("tenantId") long requiredTenantId,
		@Param("tSecGroupId") int requiredTSecGroupId,
		@Param("secUserId") UUID requiredSecUserId) {
		return( gikb11TSecGrpMembRepository.lockByUUserIdx(requiredTenantId,
			requiredTSecGroupId,
			requiredSecUserId));
	}

	/**
	 *	IGiKbTSecGrpMembByUUserIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaTSecGrpMemb lockByUUserIdx(IGiKbTSecGrpMembByUUserIdxKey key) {
		return( gikb11TSecGrpMembRepository.lockByUUserIdx(key.getRequiredTenantId(), key.getRequiredTSecGroupId(), key.getRequiredSecUserId()));
	}

	// GiKbTSecGrpMemb specified delete-by-index methods

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredTenantId
	 *		@param requiredTSecGrpMembId
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByIdIdx(@Param("tenantId") long requiredTenantId,
		@Param("tSecGrpMembId") long requiredTSecGrpMembId) {
		gikb11TSecGrpMembRepository.deleteByIdIdx(requiredTenantId,
			requiredTSecGrpMembId);
	}

	/**
	 *	IGiKbTSecGrpMembByIdIdxKey based lock method for object-cored access.
	 *
	 *		@param key The IGiKbTSecGrpMembByIdIdxKey of the entity to be locked.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByIdIdx(IGiKbTSecGrpMembPKey key) {
		gikb11TSecGrpMembRepository.deleteByIdIdx(key.getRequiredTenantId(), key.getRequiredTSecGrpMembId());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredTenantId
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByTenantIdx(@Param("tenantId") long requiredTenantId) {
		gikb11TSecGrpMembRepository.deleteByTenantIdx(requiredTenantId);
	}

	/**
	 *	IGiKbTSecGrpMembByTenantIdxKey based lock method for object-cored access.
	 *
	 *		@param key The IGiKbTSecGrpMembByTenantIdxKey of the entity to be locked.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByTenantIdx(IGiKbTSecGrpMembByTenantIdxKey key) {
		gikb11TSecGrpMembRepository.deleteByTenantIdx(key.getRequiredTenantId());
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
		gikb11TSecGrpMembRepository.deleteByGroupIdx(requiredTenantId,
			requiredTSecGroupId);
	}

	/**
	 *	IGiKbTSecGrpMembByGroupIdxKey based lock method for object-cored access.
	 *
	 *		@param key The IGiKbTSecGrpMembByGroupIdxKey of the entity to be locked.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByGroupIdx(IGiKbTSecGrpMembByGroupIdxKey key) {
		gikb11TSecGrpMembRepository.deleteByGroupIdx(key.getRequiredTenantId(), key.getRequiredTSecGroupId());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredSecUserId
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByUserIdx(@Param("secUserId") UUID requiredSecUserId) {
		gikb11TSecGrpMembRepository.deleteByUserIdx(requiredSecUserId);
	}

	/**
	 *	IGiKbTSecGrpMembByUserIdxKey based lock method for object-cored access.
	 *
	 *		@param key The IGiKbTSecGrpMembByUserIdxKey of the entity to be locked.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByUserIdx(IGiKbTSecGrpMembByUserIdxKey key) {
		gikb11TSecGrpMembRepository.deleteByUserIdx(key.getRequiredSecUserId());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredTenantId
	 *		@param requiredTSecGroupId
	 *		@param requiredSecUserId
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByUUserIdx(@Param("tenantId") long requiredTenantId,
		@Param("tSecGroupId") int requiredTSecGroupId,
		@Param("secUserId") UUID requiredSecUserId) {
		gikb11TSecGrpMembRepository.deleteByUUserIdx(requiredTenantId,
			requiredTSecGroupId,
			requiredSecUserId);
	}

	/**
	 *	IGiKbTSecGrpMembByUUserIdxKey based lock method for object-cored access.
	 *
	 *		@param key The IGiKbTSecGrpMembByUUserIdxKey of the entity to be locked.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByUUserIdx(IGiKbTSecGrpMembByUUserIdxKey key) {
		gikb11TSecGrpMembRepository.deleteByUUserIdx(key.getRequiredTenantId(), key.getRequiredTSecGroupId(), key.getRequiredSecUserId());
	}

}
