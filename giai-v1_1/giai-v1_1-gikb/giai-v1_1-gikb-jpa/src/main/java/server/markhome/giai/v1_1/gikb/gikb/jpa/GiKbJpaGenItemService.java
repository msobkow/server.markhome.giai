// Description: Java 25 Spring JPA Service for GenItem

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
 *	Service for the GiKbGenItem entities defined in server.markhome.giai.v1_1.gikb.gikb.jpa
 *	using the GiKbGenItemRepository to access them.
 */
@Service("gikb11JpaGenItemService")
public class GiKbJpaGenItemService {

	@Autowired
	@Qualifier("gikb11EntityManagerFactory")
	private LocalContainerEntityManagerFactoryBean gikb11EntityManagerFactory;

	@Autowired
	private GiKbJpaGenItemRepository gikb11GenItemRepository;

	/**
	 *	Create an entity, generating any database keys required along the way.
	 *
	 *		@param	data	The entity to be instantiated; must be a specific instance of GiKbJpaGenItem, not a subclass.
	 *
	 *		@return The updated/created entity.
	 */
	@Transactional(propagation = Propagation.REQUIRED,rollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaGenItem create(GiKbJpaGenItem data) {
		final String S_ProcName = "create";
		if (data == null) {
			return( null );
		}
		long originalRequiredItemId = data.getPKey().getRequiredItemId();
		boolean generatedRequiredItemId = false;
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
		if (data.getRequiredContainerCartridge() == null) {
			throw new CFUnresolvedRelationException(getClass(),
				S_ProcName,
				"Container",
				"Container",
				"data.requiredContainerCartridge",
				"data.requiredContainerCartridge",
				"RuleCart",
				"RuleCart",
				null);
		}
		if (data.getRequiredLookupRuleType() == null) {
			throw new CFUnresolvedRelationException(getClass(),
				S_ProcName,
				"Lookup",
				"Lookup",
				"data.requiredLookupRuleType",
				"data.requiredLookupRuleType",
				"RuleType",
				"RuleType",
				null);
		}
		if (data.getRequiredLookupToolSet() == null) {
			throw new CFUnresolvedRelationException(getClass(),
				S_ProcName,
				"Lookup",
				"Lookup",
				"data.requiredLookupToolSet",
				"data.requiredLookupToolSet",
				"ToolSet",
				"ToolSet",
				null);
		}
		if (data.getRequiredLookupGenDef() == null) {
			throw new CFUnresolvedRelationException(getClass(),
				S_ProcName,
				"Lookup",
				"Lookup",
				"data.requiredLookupGenDef",
				"data.requiredLookupGenDef",
				"DefClass",
				"DefClass",
				null);
		}
		if( data.getRequiredRuleTypeId() < IGiKbGenItem.RULETYPEID_MIN_VALUE ) {
			throw new CFArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"getRequiredRuleTypeId()",
				data.getRequiredRuleTypeId(),
				IGiKbGenItem.RULETYPEID_MIN_VALUE );
		}
		if( data.getRequiredRuleTypeId() > IGiKbGenItem.RULETYPEID_MAX_VALUE ) {
			throw new CFArgumentOverflowException( getClass(),
				S_ProcName,
				0,
				"getRequiredRuleTypeId()",
				data.getRequiredRuleTypeId(),
				IGiKbGenItem.RULETYPEID_MAX_VALUE );
		}
		if(data.getRequiredName() == null) {
			throw new CFNullArgumentException(getClass(),
				S_ProcName,
				0,
				"data.requiredName");
		}
		if( data.getRequiredToolSetId() < IGiKbGenItem.TOOLSETID_MIN_VALUE ) {
			throw new CFArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"getRequiredToolSetId()",
				data.getRequiredToolSetId(),
				IGiKbGenItem.TOOLSETID_MIN_VALUE );
		}
		if( data.getRequiredToolSetId() > IGiKbGenItem.TOOLSETID_MAX_VALUE ) {
			throw new CFArgumentOverflowException( getClass(),
				S_ProcName,
				0,
				"getRequiredToolSetId()",
				data.getRequiredToolSetId(),
				IGiKbGenItem.TOOLSETID_MAX_VALUE );
		}
		if( data.getOptionalScopeDefId() != null && data.getOptionalScopeDefId().compareTo(IGiKbGenItem.SCOPEDEFID_MIN_VALUE) < 0) {
			throw new CFArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"getOptionalScopeDefId()",
				data.getOptionalScopeDefId(),
				IGiKbGenItem.SCOPEDEFID_MIN_VALUE );
		}
		if( data.getOptionalScopeDefId() != null && data.getOptionalScopeDefId().compareTo(IGiKbGenItem.SCOPEDEFID_MAX_VALUE) > 0) {
			throw new CFArgumentOverflowException( getClass(),
				S_ProcName,
				0,
				"getOptionalScopeDefId()",
				data.getOptionalScopeDefId(),
				IGiKbGenItem.SCOPEDEFID_MAX_VALUE );
		}
		if( data.getRequiredGenDefId() < IGiKbGenItem.GENDEFID_MIN_VALUE ) {
			throw new CFArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"getRequiredGenDefId()",
				data.getRequiredGenDefId(),
				IGiKbGenItem.GENDEFID_MIN_VALUE );
		}
		if( data.getRequiredGenDefId() > IGiKbGenItem.GENDEFID_MAX_VALUE ) {
			throw new CFArgumentOverflowException( getClass(),
				S_ProcName,
				0,
				"getRequiredGenDefId()",
				data.getRequiredGenDefId(),
				IGiKbGenItem.GENDEFID_MAX_VALUE );
		}
		if( data.getOptionalGelExecutableTenantId() != null && data.getOptionalGelExecutableTenantId().compareTo(IGiKbGenItem.GELEXECUTABLETENANTID_MIN_VALUE) < 0) {
			throw new CFArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"getOptionalGelExecutableTenantId()",
				data.getOptionalGelExecutableTenantId(),
				IGiKbGenItem.GELEXECUTABLETENANTID_MIN_VALUE );
		}
		if( data.getOptionalGelExecutableGelCacheId() != null && data.getOptionalGelExecutableGelCacheId().compareTo(IGiKbGenItem.GELEXECUTABLEGELCACHEID_MIN_VALUE) < 0) {
			throw new CFArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"getOptionalGelExecutableGelCacheId()",
				data.getOptionalGelExecutableGelCacheId(),
				IGiKbGenItem.GELEXECUTABLEGELCACHEID_MIN_VALUE );
		}
		if( data.getOptionalGelExecutableId() != null && data.getOptionalGelExecutableId().compareTo(IGiKbGenItem.GELEXECUTABLEID_MIN_VALUE) < 0) {
			throw new CFArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"getOptionalGelExecutableId()",
				data.getOptionalGelExecutableId(),
				IGiKbGenItem.GELEXECUTABLEID_MIN_VALUE );
		}
		if( data.getOptionalProbeTenantId() != null && data.getOptionalProbeTenantId().compareTo(IGiKbGenItem.PROBETENANTID_MIN_VALUE) < 0) {
			throw new CFArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"getOptionalProbeTenantId()",
				data.getOptionalProbeTenantId(),
				IGiKbGenItem.PROBETENANTID_MIN_VALUE );
		}
		if( data.getOptionalProbeCartridgeId() != null && data.getOptionalProbeCartridgeId().compareTo(IGiKbGenItem.PROBECARTRIDGEID_MIN_VALUE) < 0) {
			throw new CFArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"getOptionalProbeCartridgeId()",
				data.getOptionalProbeCartridgeId(),
				IGiKbGenItem.PROBECARTRIDGEID_MIN_VALUE );
		}
		if( data.getOptionalProbeGenItemId() != null && data.getOptionalProbeGenItemId().compareTo(IGiKbGenItem.PROBEGENITEMID_MIN_VALUE) < 0) {
			throw new CFArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"getOptionalProbeGenItemId()",
				data.getOptionalProbeGenItemId(),
				IGiKbGenItem.PROBEGENITEMID_MIN_VALUE );
		}
		if( data.getOptionalProbeGenItemId() != null && data.getOptionalProbeGenItemId().compareTo(IGiKbGenItem.PROBEGENITEMID_MAX_VALUE) > 0) {
			throw new CFArgumentOverflowException( getClass(),
				S_ProcName,
				0,
				"getOptionalProbeGenItemId()",
				data.getOptionalProbeGenItemId(),
				IGiKbGenItem.PROBEGENITEMID_MAX_VALUE );
		}
		try {
			if(data.getPKey() != null && gikb11GenItemRepository.existsById((GiKbJpaGenItemPKey)data.getPKey())) {
				return( (GiKbJpaGenItem)(gikb11GenItemRepository.findById((GiKbJpaGenItemPKey)(data.getPKey())).get()));
			}
			if (data.getRequiredRevision() <= 0) {
				data.setRequiredRevision(1);
			}
			return gikb11GenItemRepository.save(data);
		}
		catch(Exception ex) {
				if(generatedRequiredItemId) {
					data.setRequiredItemId(originalRequiredItemId);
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
	public GiKbJpaGenItem update(GiKbJpaGenItem data) {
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
		if (data.getRequiredContainerCartridge() == null) {
			throw new CFUnresolvedRelationException(getClass(),
				S_ProcName,
				"Container",
				"Container",
				"data.requiredContainerCartridge",
				"data.requiredContainerCartridge",
				"RuleCart",
				"RuleCart",
				null);
		}
		if (data.getRequiredLookupRuleType() == null) {
			throw new CFUnresolvedRelationException(getClass(),
				S_ProcName,
				"Lookup",
				"Lookup",
				"data.requiredLookupRuleType",
				"data.requiredLookupRuleType",
				"RuleType",
				"RuleType",
				null);
		}
		if (data.getRequiredLookupToolSet() == null) {
			throw new CFUnresolvedRelationException(getClass(),
				S_ProcName,
				"Lookup",
				"Lookup",
				"data.requiredLookupToolSet",
				"data.requiredLookupToolSet",
				"ToolSet",
				"ToolSet",
				null);
		}
		if (data.getRequiredLookupGenDef() == null) {
			throw new CFUnresolvedRelationException(getClass(),
				S_ProcName,
				"Lookup",
				"Lookup",
				"data.requiredLookupGenDef",
				"data.requiredLookupGenDef",
				"DefClass",
				"DefClass",
				null);
		}
		if( data.getRequiredRuleTypeId() < IGiKbGenItem.RULETYPEID_MIN_VALUE ) {
			throw new CFArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"getRequiredRuleTypeId()",
				data.getRequiredRuleTypeId(),
				IGiKbGenItem.RULETYPEID_MIN_VALUE );
		}
		if( data.getRequiredRuleTypeId() > IGiKbGenItem.RULETYPEID_MAX_VALUE ) {
			throw new CFArgumentOverflowException( getClass(),
				S_ProcName,
				0,
				"getRequiredRuleTypeId()",
				data.getRequiredRuleTypeId(),
				IGiKbGenItem.RULETYPEID_MAX_VALUE );
		}
		if(data.getRequiredName() == null) {
			throw new CFNullArgumentException(getClass(),
				S_ProcName,
				0,
				"data.requiredName");
		}
		if( data.getRequiredToolSetId() < IGiKbGenItem.TOOLSETID_MIN_VALUE ) {
			throw new CFArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"getRequiredToolSetId()",
				data.getRequiredToolSetId(),
				IGiKbGenItem.TOOLSETID_MIN_VALUE );
		}
		if( data.getRequiredToolSetId() > IGiKbGenItem.TOOLSETID_MAX_VALUE ) {
			throw new CFArgumentOverflowException( getClass(),
				S_ProcName,
				0,
				"getRequiredToolSetId()",
				data.getRequiredToolSetId(),
				IGiKbGenItem.TOOLSETID_MAX_VALUE );
		}
		if( data.getOptionalScopeDefId() != null && data.getOptionalScopeDefId().compareTo(IGiKbGenItem.SCOPEDEFID_MIN_VALUE) < 0) {
			throw new CFArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"getOptionalScopeDefId()",
				data.getOptionalScopeDefId(),
				IGiKbGenItem.SCOPEDEFID_MIN_VALUE );
		}
		if( data.getOptionalScopeDefId() != null && data.getOptionalScopeDefId().compareTo(IGiKbGenItem.SCOPEDEFID_MAX_VALUE) > 0) {
			throw new CFArgumentOverflowException( getClass(),
				S_ProcName,
				0,
				"getOptionalScopeDefId()",
				data.getOptionalScopeDefId(),
				IGiKbGenItem.SCOPEDEFID_MAX_VALUE );
		}
		if( data.getRequiredGenDefId() < IGiKbGenItem.GENDEFID_MIN_VALUE ) {
			throw new CFArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"getRequiredGenDefId()",
				data.getRequiredGenDefId(),
				IGiKbGenItem.GENDEFID_MIN_VALUE );
		}
		if( data.getRequiredGenDefId() > IGiKbGenItem.GENDEFID_MAX_VALUE ) {
			throw new CFArgumentOverflowException( getClass(),
				S_ProcName,
				0,
				"getRequiredGenDefId()",
				data.getRequiredGenDefId(),
				IGiKbGenItem.GENDEFID_MAX_VALUE );
		}
		if( data.getOptionalGelExecutableTenantId() != null && data.getOptionalGelExecutableTenantId().compareTo(IGiKbGenItem.GELEXECUTABLETENANTID_MIN_VALUE) < 0) {
			throw new CFArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"getOptionalGelExecutableTenantId()",
				data.getOptionalGelExecutableTenantId(),
				IGiKbGenItem.GELEXECUTABLETENANTID_MIN_VALUE );
		}
		if( data.getOptionalGelExecutableGelCacheId() != null && data.getOptionalGelExecutableGelCacheId().compareTo(IGiKbGenItem.GELEXECUTABLEGELCACHEID_MIN_VALUE) < 0) {
			throw new CFArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"getOptionalGelExecutableGelCacheId()",
				data.getOptionalGelExecutableGelCacheId(),
				IGiKbGenItem.GELEXECUTABLEGELCACHEID_MIN_VALUE );
		}
		if( data.getOptionalGelExecutableId() != null && data.getOptionalGelExecutableId().compareTo(IGiKbGenItem.GELEXECUTABLEID_MIN_VALUE) < 0) {
			throw new CFArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"getOptionalGelExecutableId()",
				data.getOptionalGelExecutableId(),
				IGiKbGenItem.GELEXECUTABLEID_MIN_VALUE );
		}
		if( data.getOptionalProbeTenantId() != null && data.getOptionalProbeTenantId().compareTo(IGiKbGenItem.PROBETENANTID_MIN_VALUE) < 0) {
			throw new CFArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"getOptionalProbeTenantId()",
				data.getOptionalProbeTenantId(),
				IGiKbGenItem.PROBETENANTID_MIN_VALUE );
		}
		if( data.getOptionalProbeCartridgeId() != null && data.getOptionalProbeCartridgeId().compareTo(IGiKbGenItem.PROBECARTRIDGEID_MIN_VALUE) < 0) {
			throw new CFArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"getOptionalProbeCartridgeId()",
				data.getOptionalProbeCartridgeId(),
				IGiKbGenItem.PROBECARTRIDGEID_MIN_VALUE );
		}
		if( data.getOptionalProbeGenItemId() != null && data.getOptionalProbeGenItemId().compareTo(IGiKbGenItem.PROBEGENITEMID_MIN_VALUE) < 0) {
			throw new CFArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"getOptionalProbeGenItemId()",
				data.getOptionalProbeGenItemId(),
				IGiKbGenItem.PROBEGENITEMID_MIN_VALUE );
		}
		if( data.getOptionalProbeGenItemId() != null && data.getOptionalProbeGenItemId().compareTo(IGiKbGenItem.PROBEGENITEMID_MAX_VALUE) > 0) {
			throw new CFArgumentOverflowException( getClass(),
				S_ProcName,
				0,
				"getOptionalProbeGenItemId()",
				data.getOptionalProbeGenItemId(),
				IGiKbGenItem.PROBEGENITEMID_MAX_VALUE );
		}
		// Ensure the entity exists and that the revision matches
		GiKbJpaGenItem existing = gikb11GenItemRepository.findById((GiKbJpaGenItemPKey)(data.getPKey()))
			.orElseThrow(() -> new CFCollisionDetectedException(getClass(), S_ProcName, data.getPKey()));
		if (existing.getRequiredRevision() != data.getRequiredRevision()) {
			throw new CFCollisionDetectedException(getClass(), S_ProcName, data.getPKey());
		}
		// Apply superior data relationships of GiKbGenItem to existing object
		existing.setRequiredLookupRuleType(data.getRequiredLookupRuleType());
		existing.setRequiredLookupToolSet(data.getRequiredLookupToolSet());
		existing.setOptionalLookupScopeDef(data.getOptionalLookupScopeDef());
		existing.setRequiredLookupGenDef(data.getRequiredLookupGenDef());
		existing.setOptionalLookupProbe(data.getOptionalLookupProbe());
		// Apply data columns of GiKbGenItem to existing object
		existing.setRequiredRuleTypeId(data.getRequiredRuleTypeId());
		existing.setRequiredName(data.getRequiredName());
		existing.setRequiredToolSetId(data.getRequiredToolSetId());
		existing.setOptionalScopeDefId(data.getOptionalScopeDefId());
		existing.setRequiredGenDefId(data.getRequiredGenDefId());
		existing.setOptionalGelExecutableTenantId(data.getOptionalGelExecutableTenantId());
		existing.setOptionalGelExecutableGelCacheId(data.getOptionalGelExecutableGelCacheId());
		existing.setOptionalGelExecutableId(data.getOptionalGelExecutableId());
		existing.setOptionalProbeTenantId(data.getOptionalProbeTenantId());
		existing.setOptionalProbeCartridgeId(data.getOptionalProbeCartridgeId());
		existing.setOptionalProbeGenItemId(data.getOptionalProbeGenItemId());
		// Save the changes we've made
		return gikb11GenItemRepository.save(existing);
	}

	/**
	 *	Argument-cored find database instance for compatibility with the current MSS code factory code base.
	 *
	 *		@param requiredTenantId
	 *		@param requiredCartridgeId
	 *		@param requiredItemId
	 *
	 *		@return The retrieved entity, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaGenItem find(@Param("tenantId") long requiredTenantId,
		@Param("cartridgeId") long requiredCartridgeId,
		@Param("itemId") long requiredItemId) {
		return( gikb11GenItemRepository.get(requiredTenantId,
			requiredCartridgeId,
			requiredItemId));
	}

	/**
	 *	IGiKbGenItemPKey based find method for object-cored access.
	 *
	 *		@param key The key of the entity to be find.
	 *
	 *		@return The entity find, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaGenItem find(IGiKbGenItemPKey key) {
		return( gikb11GenItemRepository.get(key.getRequiredTenantId(), key.getRequiredCartridgeId(), key.getRequiredItemId()));
	}

	/**
	 *	Retrieve all entities from the repository
	 *
	 *		@return The list of retrieved entities, which may be empty
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaGenItem> findAll() {
		return( gikb11GenItemRepository.findAll() );
	}

	// GiKbGenItem specified index finders

	/**
	 *	Find zero or more entities into a List using the columns of the IGiKbGenItemByTenantIdxKey as arguments.
	 *
	 *		@param requiredTenantId
	 *
	 *		@return List&lt;GiKbJpaGenItem&gt; of the found entities, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaGenItem> findByTenantIdx(@Param("tenantId") long requiredTenantId) {
		return( gikb11GenItemRepository.findByTenantIdx(requiredTenantId));
	}

	/**
	 *	IGiKbGenItemByTenantIdxKey entity list finder convenience method for object-cored access.
	 *
	 *		@param key The IGiKbGenItemByTenantIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaGenItem> findByTenantIdx(IGiKbGenItemByTenantIdxKey key) {
		return( gikb11GenItemRepository.findByTenantIdx(key.getRequiredTenantId()));
	}

	/**
	 *	Find zero or more entities into a List using the columns of the IGiKbGenItemByCartIdxKey as arguments.
	 *
	 *		@param requiredTenantId
	 *		@param requiredCartridgeId
	 *
	 *		@return List&lt;GiKbJpaGenItem&gt; of the found entities, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaGenItem> findByCartIdx(@Param("tenantId") long requiredTenantId,
		@Param("cartridgeId") long requiredCartridgeId) {
		return( gikb11GenItemRepository.findByCartIdx(requiredTenantId,
			requiredCartridgeId));
	}

	/**
	 *	IGiKbGenItemByCartIdxKey entity list finder convenience method for object-cored access.
	 *
	 *		@param key The IGiKbGenItemByCartIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaGenItem> findByCartIdx(IGiKbGenItemByCartIdxKey key) {
		return( gikb11GenItemRepository.findByCartIdx(key.getRequiredTenantId(), key.getRequiredCartridgeId()));
	}

	/**
	 *	Find zero or more entities into a List using the columns of the IGiKbGenItemByRuleTypeIdxKey as arguments.
	 *
	 *		@param requiredRuleTypeId
	 *
	 *		@return List&lt;GiKbJpaGenItem&gt; of the found entities, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaGenItem> findByRuleTypeIdx(@Param("ruleTypeId") short requiredRuleTypeId) {
		return( gikb11GenItemRepository.findByRuleTypeIdx(requiredRuleTypeId));
	}

	/**
	 *	IGiKbGenItemByRuleTypeIdxKey entity list finder convenience method for object-cored access.
	 *
	 *		@param key The IGiKbGenItemByRuleTypeIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaGenItem> findByRuleTypeIdx(IGiKbGenItemByRuleTypeIdxKey key) {
		return( gikb11GenItemRepository.findByRuleTypeIdx(key.getRequiredRuleTypeId()));
	}

	/**
	 *	Find zero or more entities into a List using the columns of the IGiKbGenItemByToolSetIdxKey as arguments.
	 *
	 *		@param requiredToolSetId
	 *
	 *		@return List&lt;GiKbJpaGenItem&gt; of the found entities, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaGenItem> findByToolSetIdx(@Param("toolSetId") short requiredToolSetId) {
		return( gikb11GenItemRepository.findByToolSetIdx(requiredToolSetId));
	}

	/**
	 *	IGiKbGenItemByToolSetIdxKey entity list finder convenience method for object-cored access.
	 *
	 *		@param key The IGiKbGenItemByToolSetIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaGenItem> findByToolSetIdx(IGiKbGenItemByToolSetIdxKey key) {
		return( gikb11GenItemRepository.findByToolSetIdx(key.getRequiredToolSetId()));
	}

	/**
	 *	Find zero or more entities into a List using the columns of the IGiKbGenItemByScopeIdxKey as arguments.
	 *
	 *		@param optionalScopeDefId
	 *
	 *		@return List&lt;GiKbJpaGenItem&gt; of the found entities, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaGenItem> findByScopeIdx(@Param("scopeDefId") Short optionalScopeDefId) {
		return( gikb11GenItemRepository.findByScopeIdx(optionalScopeDefId));
	}

	/**
	 *	IGiKbGenItemByScopeIdxKey entity list finder convenience method for object-cored access.
	 *
	 *		@param key The IGiKbGenItemByScopeIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaGenItem> findByScopeIdx(IGiKbGenItemByScopeIdxKey key) {
		return( gikb11GenItemRepository.findByScopeIdx(key.getOptionalScopeDefId()));
	}

	/**
	 *	Find zero or more entities into a List using the columns of the IGiKbGenItemByGenDefIdxKey as arguments.
	 *
	 *		@param requiredGenDefId
	 *
	 *		@return List&lt;GiKbJpaGenItem&gt; of the found entities, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaGenItem> findByGenDefIdx(@Param("genDefId") short requiredGenDefId) {
		return( gikb11GenItemRepository.findByGenDefIdx(requiredGenDefId));
	}

	/**
	 *	IGiKbGenItemByGenDefIdxKey entity list finder convenience method for object-cored access.
	 *
	 *		@param key The IGiKbGenItemByGenDefIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaGenItem> findByGenDefIdx(IGiKbGenItemByGenDefIdxKey key) {
		return( gikb11GenItemRepository.findByGenDefIdx(key.getRequiredGenDefId()));
	}

	/**
	 *	Find an entity using the columns of the IGiKbGenItemByAltIdxKey as arguments.
	 *
	 *		@param requiredName
	 *		@param requiredToolSetId
	 *		@param optionalScopeDefId
	 *		@param requiredGenDefId
	 *
	 *		@return The found entity, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaGenItem findByAltIdx(@Param("name") String requiredName,
		@Param("toolSetId") short requiredToolSetId,
		@Param("scopeDefId") Short optionalScopeDefId,
		@Param("genDefId") short requiredGenDefId) {
		return( gikb11GenItemRepository.findByAltIdx(requiredName,
			requiredToolSetId,
			optionalScopeDefId,
			requiredGenDefId));
	}

	/**
	 *	IGiKbGenItemByAltIdxKey entity finder convenience method for object-cored access.
	 *
	 *		@param key The IGiKbGenItemByAltIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaGenItem findByAltIdx(IGiKbGenItemByAltIdxKey key) {
		return( gikb11GenItemRepository.findByAltIdx(key.getRequiredName(), key.getRequiredToolSetId(), key.getOptionalScopeDefId(), key.getRequiredGenDefId()));
	}

	/**
	 *	Find zero or more entities into a List using the columns of the IGiKbGenItemByGelExecIdxKey as arguments.
	 *
	 *		@param optionalGelExecutableTenantId
	 *		@param optionalGelExecutableGelCacheId
	 *		@param optionalGelExecutableId
	 *
	 *		@return List&lt;GiKbJpaGenItem&gt; of the found entities, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaGenItem> findByGelExecIdx(@Param("gelExecutableTenantId") Long optionalGelExecutableTenantId,
		@Param("gelExecutableGelCacheId") Long optionalGelExecutableGelCacheId,
		@Param("gelExecutableId") Long optionalGelExecutableId) {
		return( gikb11GenItemRepository.findByGelExecIdx(optionalGelExecutableTenantId,
			optionalGelExecutableGelCacheId,
			optionalGelExecutableId));
	}

	/**
	 *	IGiKbGenItemByGelExecIdxKey entity list finder convenience method for object-cored access.
	 *
	 *		@param key The IGiKbGenItemByGelExecIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaGenItem> findByGelExecIdx(IGiKbGenItemByGelExecIdxKey key) {
		return( gikb11GenItemRepository.findByGelExecIdx(key.getOptionalGelExecutableTenantId(), key.getOptionalGelExecutableGelCacheId(), key.getOptionalGelExecutableId()));
	}

	/**
	 *	Find zero or more entities into a List using the columns of the IGiKbGenItemByProbeIdxKey as arguments.
	 *
	 *		@param optionalProbeTenantId
	 *		@param optionalProbeCartridgeId
	 *		@param optionalProbeGenItemId
	 *
	 *		@return List&lt;GiKbJpaGenItem&gt; of the found entities, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaGenItem> findByProbeIdx(@Param("probeTenantId") Long optionalProbeTenantId,
		@Param("probeCartridgeId") Long optionalProbeCartridgeId,
		@Param("probeGenItemId") Long optionalProbeGenItemId) {
		return( gikb11GenItemRepository.findByProbeIdx(optionalProbeTenantId,
			optionalProbeCartridgeId,
			optionalProbeGenItemId));
	}

	/**
	 *	IGiKbGenItemByProbeIdxKey entity list finder convenience method for object-cored access.
	 *
	 *		@param key The IGiKbGenItemByProbeIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaGenItem> findByProbeIdx(IGiKbGenItemByProbeIdxKey key) {
		return( gikb11GenItemRepository.findByProbeIdx(key.getOptionalProbeTenantId(), key.getOptionalProbeCartridgeId(), key.getOptionalProbeGenItemId()));
	}

	// GiKbGenItem specified lock-by-index methods

	/**
	 *	Argument-cored lock database entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredTenantId
	 *		@param requiredCartridgeId
	 *		@param requiredItemId
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaGenItem lockByItemIdIdx(@Param("tenantId") long requiredTenantId,
		@Param("cartridgeId") long requiredCartridgeId,
		@Param("itemId") long requiredItemId) {
		return( gikb11GenItemRepository.lockByItemIdIdx(requiredTenantId,
			requiredCartridgeId,
			requiredItemId));
	}

	/**
	 *	IGiKbGenItemPKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaGenItem lockByItemIdIdx(IGiKbGenItemPKey key) {
		return( gikb11GenItemRepository.lockByItemIdIdx(key.getRequiredTenantId(), key.getRequiredCartridgeId(), key.getRequiredItemId()));
	}

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredTenantId
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaGenItem> lockByTenantIdx(@Param("tenantId") long requiredTenantId) {
		return( gikb11GenItemRepository.lockByTenantIdx(requiredTenantId));
	}

	/**
	 *	IGiKbGenItemByTenantIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaGenItem> lockByTenantIdx(IGiKbGenItemByTenantIdxKey key) {
		return( gikb11GenItemRepository.lockByTenantIdx(key.getRequiredTenantId()));
	}

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredTenantId
	 *		@param requiredCartridgeId
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaGenItem> lockByCartIdx(@Param("tenantId") long requiredTenantId,
		@Param("cartridgeId") long requiredCartridgeId) {
		return( gikb11GenItemRepository.lockByCartIdx(requiredTenantId,
			requiredCartridgeId));
	}

	/**
	 *	IGiKbGenItemByCartIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaGenItem> lockByCartIdx(IGiKbGenItemByCartIdxKey key) {
		return( gikb11GenItemRepository.lockByCartIdx(key.getRequiredTenantId(), key.getRequiredCartridgeId()));
	}

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredRuleTypeId
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaGenItem> lockByRuleTypeIdx(@Param("ruleTypeId") short requiredRuleTypeId) {
		return( gikb11GenItemRepository.lockByRuleTypeIdx(requiredRuleTypeId));
	}

	/**
	 *	IGiKbGenItemByRuleTypeIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaGenItem> lockByRuleTypeIdx(IGiKbGenItemByRuleTypeIdxKey key) {
		return( gikb11GenItemRepository.lockByRuleTypeIdx(key.getRequiredRuleTypeId()));
	}

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredToolSetId
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaGenItem> lockByToolSetIdx(@Param("toolSetId") short requiredToolSetId) {
		return( gikb11GenItemRepository.lockByToolSetIdx(requiredToolSetId));
	}

	/**
	 *	IGiKbGenItemByToolSetIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaGenItem> lockByToolSetIdx(IGiKbGenItemByToolSetIdxKey key) {
		return( gikb11GenItemRepository.lockByToolSetIdx(key.getRequiredToolSetId()));
	}

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param optionalScopeDefId
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaGenItem> lockByScopeIdx(@Param("scopeDefId") Short optionalScopeDefId) {
		return( gikb11GenItemRepository.lockByScopeIdx(optionalScopeDefId));
	}

	/**
	 *	IGiKbGenItemByScopeIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaGenItem> lockByScopeIdx(IGiKbGenItemByScopeIdxKey key) {
		return( gikb11GenItemRepository.lockByScopeIdx(key.getOptionalScopeDefId()));
	}

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredGenDefId
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaGenItem> lockByGenDefIdx(@Param("genDefId") short requiredGenDefId) {
		return( gikb11GenItemRepository.lockByGenDefIdx(requiredGenDefId));
	}

	/**
	 *	IGiKbGenItemByGenDefIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaGenItem> lockByGenDefIdx(IGiKbGenItemByGenDefIdxKey key) {
		return( gikb11GenItemRepository.lockByGenDefIdx(key.getRequiredGenDefId()));
	}

	/**
	 *	Argument-cored lock database entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredName
	 *		@param requiredToolSetId
	 *		@param optionalScopeDefId
	 *		@param requiredGenDefId
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaGenItem lockByAltIdx(@Param("name") String requiredName,
		@Param("toolSetId") short requiredToolSetId,
		@Param("scopeDefId") Short optionalScopeDefId,
		@Param("genDefId") short requiredGenDefId) {
		return( gikb11GenItemRepository.lockByAltIdx(requiredName,
			requiredToolSetId,
			optionalScopeDefId,
			requiredGenDefId));
	}

	/**
	 *	IGiKbGenItemByAltIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaGenItem lockByAltIdx(IGiKbGenItemByAltIdxKey key) {
		return( gikb11GenItemRepository.lockByAltIdx(key.getRequiredName(), key.getRequiredToolSetId(), key.getOptionalScopeDefId(), key.getRequiredGenDefId()));
	}

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param optionalGelExecutableTenantId
	 *		@param optionalGelExecutableGelCacheId
	 *		@param optionalGelExecutableId
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaGenItem> lockByGelExecIdx(@Param("gelExecutableTenantId") Long optionalGelExecutableTenantId,
		@Param("gelExecutableGelCacheId") Long optionalGelExecutableGelCacheId,
		@Param("gelExecutableId") Long optionalGelExecutableId) {
		return( gikb11GenItemRepository.lockByGelExecIdx(optionalGelExecutableTenantId,
			optionalGelExecutableGelCacheId,
			optionalGelExecutableId));
	}

	/**
	 *	IGiKbGenItemByGelExecIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaGenItem> lockByGelExecIdx(IGiKbGenItemByGelExecIdxKey key) {
		return( gikb11GenItemRepository.lockByGelExecIdx(key.getOptionalGelExecutableTenantId(), key.getOptionalGelExecutableGelCacheId(), key.getOptionalGelExecutableId()));
	}

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param optionalProbeTenantId
	 *		@param optionalProbeCartridgeId
	 *		@param optionalProbeGenItemId
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaGenItem> lockByProbeIdx(@Param("probeTenantId") Long optionalProbeTenantId,
		@Param("probeCartridgeId") Long optionalProbeCartridgeId,
		@Param("probeGenItemId") Long optionalProbeGenItemId) {
		return( gikb11GenItemRepository.lockByProbeIdx(optionalProbeTenantId,
			optionalProbeCartridgeId,
			optionalProbeGenItemId));
	}

	/**
	 *	IGiKbGenItemByProbeIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaGenItem> lockByProbeIdx(IGiKbGenItemByProbeIdxKey key) {
		return( gikb11GenItemRepository.lockByProbeIdx(key.getOptionalProbeTenantId(), key.getOptionalProbeCartridgeId(), key.getOptionalProbeGenItemId()));
	}

	// GiKbGenItem specified delete-by-index methods

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredTenantId
	 *		@param requiredCartridgeId
	 *		@param requiredItemId
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByItemIdIdx(@Param("tenantId") long requiredTenantId,
		@Param("cartridgeId") long requiredCartridgeId,
		@Param("itemId") long requiredItemId) {
		gikb11GenItemRepository.deleteByItemIdIdx(requiredTenantId,
			requiredCartridgeId,
			requiredItemId);
	}

	/**
	 *	IGiKbGenItemByItemIdIdxKey based lock method for object-cored access.
	 *
	 *		@param key The IGiKbGenItemByItemIdIdxKey of the entity to be locked.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByItemIdIdx(IGiKbGenItemPKey key) {
		gikb11GenItemRepository.deleteByItemIdIdx(key.getRequiredTenantId(), key.getRequiredCartridgeId(), key.getRequiredItemId());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredTenantId
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByTenantIdx(@Param("tenantId") long requiredTenantId) {
		gikb11GenItemRepository.deleteByTenantIdx(requiredTenantId);
	}

	/**
	 *	IGiKbGenItemByTenantIdxKey based lock method for object-cored access.
	 *
	 *		@param key The IGiKbGenItemByTenantIdxKey of the entity to be locked.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByTenantIdx(IGiKbGenItemByTenantIdxKey key) {
		gikb11GenItemRepository.deleteByTenantIdx(key.getRequiredTenantId());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredTenantId
	 *		@param requiredCartridgeId
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByCartIdx(@Param("tenantId") long requiredTenantId,
		@Param("cartridgeId") long requiredCartridgeId) {
		gikb11GenItemRepository.deleteByCartIdx(requiredTenantId,
			requiredCartridgeId);
	}

	/**
	 *	IGiKbGenItemByCartIdxKey based lock method for object-cored access.
	 *
	 *		@param key The IGiKbGenItemByCartIdxKey of the entity to be locked.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByCartIdx(IGiKbGenItemByCartIdxKey key) {
		gikb11GenItemRepository.deleteByCartIdx(key.getRequiredTenantId(), key.getRequiredCartridgeId());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredRuleTypeId
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByRuleTypeIdx(@Param("ruleTypeId") short requiredRuleTypeId) {
		gikb11GenItemRepository.deleteByRuleTypeIdx(requiredRuleTypeId);
	}

	/**
	 *	IGiKbGenItemByRuleTypeIdxKey based lock method for object-cored access.
	 *
	 *		@param key The IGiKbGenItemByRuleTypeIdxKey of the entity to be locked.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByRuleTypeIdx(IGiKbGenItemByRuleTypeIdxKey key) {
		gikb11GenItemRepository.deleteByRuleTypeIdx(key.getRequiredRuleTypeId());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredToolSetId
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByToolSetIdx(@Param("toolSetId") short requiredToolSetId) {
		gikb11GenItemRepository.deleteByToolSetIdx(requiredToolSetId);
	}

	/**
	 *	IGiKbGenItemByToolSetIdxKey based lock method for object-cored access.
	 *
	 *		@param key The IGiKbGenItemByToolSetIdxKey of the entity to be locked.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByToolSetIdx(IGiKbGenItemByToolSetIdxKey key) {
		gikb11GenItemRepository.deleteByToolSetIdx(key.getRequiredToolSetId());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param optionalScopeDefId
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByScopeIdx(@Param("scopeDefId") Short optionalScopeDefId) {
		gikb11GenItemRepository.deleteByScopeIdx(optionalScopeDefId);
	}

	/**
	 *	IGiKbGenItemByScopeIdxKey based lock method for object-cored access.
	 *
	 *		@param key The IGiKbGenItemByScopeIdxKey of the entity to be locked.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByScopeIdx(IGiKbGenItemByScopeIdxKey key) {
		gikb11GenItemRepository.deleteByScopeIdx(key.getOptionalScopeDefId());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredGenDefId
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByGenDefIdx(@Param("genDefId") short requiredGenDefId) {
		gikb11GenItemRepository.deleteByGenDefIdx(requiredGenDefId);
	}

	/**
	 *	IGiKbGenItemByGenDefIdxKey based lock method for object-cored access.
	 *
	 *		@param key The IGiKbGenItemByGenDefIdxKey of the entity to be locked.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByGenDefIdx(IGiKbGenItemByGenDefIdxKey key) {
		gikb11GenItemRepository.deleteByGenDefIdx(key.getRequiredGenDefId());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredName
	 *		@param requiredToolSetId
	 *		@param optionalScopeDefId
	 *		@param requiredGenDefId
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByAltIdx(@Param("name") String requiredName,
		@Param("toolSetId") short requiredToolSetId,
		@Param("scopeDefId") Short optionalScopeDefId,
		@Param("genDefId") short requiredGenDefId) {
		gikb11GenItemRepository.deleteByAltIdx(requiredName,
			requiredToolSetId,
			optionalScopeDefId,
			requiredGenDefId);
	}

	/**
	 *	IGiKbGenItemByAltIdxKey based lock method for object-cored access.
	 *
	 *		@param key The IGiKbGenItemByAltIdxKey of the entity to be locked.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByAltIdx(IGiKbGenItemByAltIdxKey key) {
		gikb11GenItemRepository.deleteByAltIdx(key.getRequiredName(), key.getRequiredToolSetId(), key.getOptionalScopeDefId(), key.getRequiredGenDefId());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param optionalGelExecutableTenantId
	 *		@param optionalGelExecutableGelCacheId
	 *		@param optionalGelExecutableId
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByGelExecIdx(@Param("gelExecutableTenantId") Long optionalGelExecutableTenantId,
		@Param("gelExecutableGelCacheId") Long optionalGelExecutableGelCacheId,
		@Param("gelExecutableId") Long optionalGelExecutableId) {
		gikb11GenItemRepository.deleteByGelExecIdx(optionalGelExecutableTenantId,
			optionalGelExecutableGelCacheId,
			optionalGelExecutableId);
	}

	/**
	 *	IGiKbGenItemByGelExecIdxKey based lock method for object-cored access.
	 *
	 *		@param key The IGiKbGenItemByGelExecIdxKey of the entity to be locked.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByGelExecIdx(IGiKbGenItemByGelExecIdxKey key) {
		gikb11GenItemRepository.deleteByGelExecIdx(key.getOptionalGelExecutableTenantId(), key.getOptionalGelExecutableGelCacheId(), key.getOptionalGelExecutableId());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param optionalProbeTenantId
	 *		@param optionalProbeCartridgeId
	 *		@param optionalProbeGenItemId
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByProbeIdx(@Param("probeTenantId") Long optionalProbeTenantId,
		@Param("probeCartridgeId") Long optionalProbeCartridgeId,
		@Param("probeGenItemId") Long optionalProbeGenItemId) {
		gikb11GenItemRepository.deleteByProbeIdx(optionalProbeTenantId,
			optionalProbeCartridgeId,
			optionalProbeGenItemId);
	}

	/**
	 *	IGiKbGenItemByProbeIdxKey based lock method for object-cored access.
	 *
	 *		@param key The IGiKbGenItemByProbeIdxKey of the entity to be locked.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByProbeIdx(IGiKbGenItemByProbeIdxKey key) {
		gikb11GenItemRepository.deleteByProbeIdx(key.getOptionalProbeTenantId(), key.getOptionalProbeCartridgeId(), key.getOptionalProbeGenItemId());
	}

}
