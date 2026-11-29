// Description: Java 25 Spring JPA Service for GenFile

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
 *	Service for the GiKbGenFile entities defined in server.markhome.giai.v1_1.gikb.gikb.jpa
 *	using the GiKbGenFileRepository to access them.
 */
@Service("gikb11JpaGenFileService")
public class GiKbJpaGenFileService {

	@Autowired
	@Qualifier("gikb11EntityManagerFactory")
	private LocalContainerEntityManagerFactoryBean gikb11EntityManagerFactory;

	@Autowired
	private GiKbJpaGenFileRepository gikb11GenFileRepository;

	/**
	 *	Create an entity, generating any database keys required along the way.
	 *
	 *		@param	data	The entity to be instantiated; must be a specific instance of GiKbJpaGenFile, not a subclass.
	 *
	 *		@return The updated/created entity.
	 */
	@Transactional(propagation = Propagation.REQUIRED,rollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaGenFile create(GiKbJpaGenFile data) {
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
		if(data.getRequiredDefinedNear() == null) {
			throw new CFNullArgumentException(getClass(),
				S_ProcName,
				0,
				"data.requiredDefinedNear");
		}
		if(data.getRequiredBody() == null) {
			throw new CFNullArgumentException(getClass(),
				S_ProcName,
				0,
				"data.requiredBody");
		}
		if( data.getOptionalBodyTenantId() != null && data.getOptionalBodyTenantId().compareTo(IGiKbGenRule.BODYTENANTID_MIN_VALUE) < 0) {
			throw new CFArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"getOptionalBodyTenantId()",
				data.getOptionalBodyTenantId(),
				IGiKbGenRule.BODYTENANTID_MIN_VALUE );
		}
		if( data.getOptionalBodyGelCacheId() != null && data.getOptionalBodyGelCacheId().compareTo(IGiKbGenRule.BODYGELCACHEID_MIN_VALUE) < 0) {
			throw new CFArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"getOptionalBodyGelCacheId()",
				data.getOptionalBodyGelCacheId(),
				IGiKbGenRule.BODYGELCACHEID_MIN_VALUE );
		}
		if( data.getOptionalBodyGelId() != null && data.getOptionalBodyGelId().compareTo(IGiKbGenRule.BODYGELID_MIN_VALUE) < 0) {
			throw new CFArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"getOptionalBodyGelId()",
				data.getOptionalBodyGelId(),
				IGiKbGenRule.BODYGELID_MIN_VALUE );
		}
		if( data.getOptionalSourceBundleTenantId() != null && data.getOptionalSourceBundleTenantId().compareTo(IGiKbGenFile.SOURCEBUNDLETENANTID_MIN_VALUE) < 0) {
			throw new CFArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"getOptionalSourceBundleTenantId()",
				data.getOptionalSourceBundleTenantId(),
				IGiKbGenFile.SOURCEBUNDLETENANTID_MIN_VALUE );
		}
		if( data.getOptionalSourceBundleGelCacheId() != null && data.getOptionalSourceBundleGelCacheId().compareTo(IGiKbGenFile.SOURCEBUNDLEGELCACHEID_MIN_VALUE) < 0) {
			throw new CFArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"getOptionalSourceBundleGelCacheId()",
				data.getOptionalSourceBundleGelCacheId(),
				IGiKbGenFile.SOURCEBUNDLEGELCACHEID_MIN_VALUE );
		}
		if( data.getOptionalSourceBundleGelId() != null && data.getOptionalSourceBundleGelId().compareTo(IGiKbGenFile.SOURCEBUNDLEGELID_MIN_VALUE) < 0) {
			throw new CFArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"getOptionalSourceBundleGelId()",
				data.getOptionalSourceBundleGelId(),
				IGiKbGenFile.SOURCEBUNDLEGELID_MIN_VALUE );
		}
		if( data.getOptionalModuleNameTenantId() != null && data.getOptionalModuleNameTenantId().compareTo(IGiKbGenFile.MODULENAMETENANTID_MIN_VALUE) < 0) {
			throw new CFArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"getOptionalModuleNameTenantId()",
				data.getOptionalModuleNameTenantId(),
				IGiKbGenFile.MODULENAMETENANTID_MIN_VALUE );
		}
		if( data.getOptionalModuleNameGelCacheId() != null && data.getOptionalModuleNameGelCacheId().compareTo(IGiKbGenFile.MODULENAMEGELCACHEID_MIN_VALUE) < 0) {
			throw new CFArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"getOptionalModuleNameGelCacheId()",
				data.getOptionalModuleNameGelCacheId(),
				IGiKbGenFile.MODULENAMEGELCACHEID_MIN_VALUE );
		}
		if( data.getOptionalModuleNameGelId() != null && data.getOptionalModuleNameGelId().compareTo(IGiKbGenFile.MODULENAMEGELID_MIN_VALUE) < 0) {
			throw new CFArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"getOptionalModuleNameGelId()",
				data.getOptionalModuleNameGelId(),
				IGiKbGenFile.MODULENAMEGELID_MIN_VALUE );
		}
		if( data.getOptionalBasePackageTenantId() != null && data.getOptionalBasePackageTenantId().compareTo(IGiKbGenFile.BASEPACKAGETENANTID_MIN_VALUE) < 0) {
			throw new CFArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"getOptionalBasePackageTenantId()",
				data.getOptionalBasePackageTenantId(),
				IGiKbGenFile.BASEPACKAGETENANTID_MIN_VALUE );
		}
		if( data.getOptionalBasePackageGelCacheId() != null && data.getOptionalBasePackageGelCacheId().compareTo(IGiKbGenFile.BASEPACKAGEGELCACHEID_MIN_VALUE) < 0) {
			throw new CFArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"getOptionalBasePackageGelCacheId()",
				data.getOptionalBasePackageGelCacheId(),
				IGiKbGenFile.BASEPACKAGEGELCACHEID_MIN_VALUE );
		}
		if( data.getOptionalBasePackageGelId() != null && data.getOptionalBasePackageGelId().compareTo(IGiKbGenFile.BASEPACKAGEGELID_MIN_VALUE) < 0) {
			throw new CFArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"getOptionalBasePackageGelId()",
				data.getOptionalBasePackageGelId(),
				IGiKbGenFile.BASEPACKAGEGELID_MIN_VALUE );
		}
		if( data.getOptionalSubPackageTenantId() != null && data.getOptionalSubPackageTenantId().compareTo(IGiKbGenFile.SUBPACKAGETENANTID_MIN_VALUE) < 0) {
			throw new CFArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"getOptionalSubPackageTenantId()",
				data.getOptionalSubPackageTenantId(),
				IGiKbGenFile.SUBPACKAGETENANTID_MIN_VALUE );
		}
		if( data.getOptionalSubPackageGelCacheId() != null && data.getOptionalSubPackageGelCacheId().compareTo(IGiKbGenFile.SUBPACKAGEGELCACHEID_MIN_VALUE) < 0) {
			throw new CFArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"getOptionalSubPackageGelCacheId()",
				data.getOptionalSubPackageGelCacheId(),
				IGiKbGenFile.SUBPACKAGEGELCACHEID_MIN_VALUE );
		}
		if( data.getOptionalSubPackageGelId() != null && data.getOptionalSubPackageGelId().compareTo(IGiKbGenFile.SUBPACKAGEGELID_MIN_VALUE) < 0) {
			throw new CFArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"getOptionalSubPackageGelId()",
				data.getOptionalSubPackageGelId(),
				IGiKbGenFile.SUBPACKAGEGELID_MIN_VALUE );
		}
		if( data.getOptionalExpansionClassNameTenantId() != null && data.getOptionalExpansionClassNameTenantId().compareTo(IGiKbGenFile.EXPANSIONCLASSNAMETENANTID_MIN_VALUE) < 0) {
			throw new CFArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"getOptionalExpansionClassNameTenantId()",
				data.getOptionalExpansionClassNameTenantId(),
				IGiKbGenFile.EXPANSIONCLASSNAMETENANTID_MIN_VALUE );
		}
		if( data.getOptionalExpansionClassNameGelCacheId() != null && data.getOptionalExpansionClassNameGelCacheId().compareTo(IGiKbGenFile.EXPANSIONCLASSNAMEGELCACHEID_MIN_VALUE) < 0) {
			throw new CFArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"getOptionalExpansionClassNameGelCacheId()",
				data.getOptionalExpansionClassNameGelCacheId(),
				IGiKbGenFile.EXPANSIONCLASSNAMEGELCACHEID_MIN_VALUE );
		}
		if( data.getOptionalExpansionClassNameGelId() != null && data.getOptionalExpansionClassNameGelId().compareTo(IGiKbGenFile.EXPANSIONCLASSNAMEGELID_MIN_VALUE) < 0) {
			throw new CFArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"getOptionalExpansionClassNameGelId()",
				data.getOptionalExpansionClassNameGelId(),
				IGiKbGenFile.EXPANSIONCLASSNAMEGELID_MIN_VALUE );
		}
		if( data.getOptionalExpansionKeyNameTenantId() != null && data.getOptionalExpansionKeyNameTenantId().compareTo(IGiKbGenFile.EXPANSIONKEYNAMETENANTID_MIN_VALUE) < 0) {
			throw new CFArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"getOptionalExpansionKeyNameTenantId()",
				data.getOptionalExpansionKeyNameTenantId(),
				IGiKbGenFile.EXPANSIONKEYNAMETENANTID_MIN_VALUE );
		}
		if( data.getOptionalExpansionKeyNameGelCacheId() != null && data.getOptionalExpansionKeyNameGelCacheId().compareTo(IGiKbGenFile.EXPANSIONKEYNAMEGELCACHEID_MIN_VALUE) < 0) {
			throw new CFArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"getOptionalExpansionKeyNameGelCacheId()",
				data.getOptionalExpansionKeyNameGelCacheId(),
				IGiKbGenFile.EXPANSIONKEYNAMEGELCACHEID_MIN_VALUE );
		}
		if( data.getOptionalExpansionKeyNameGelId() != null && data.getOptionalExpansionKeyNameGelId().compareTo(IGiKbGenFile.EXPANSIONKEYNAMEGELID_MIN_VALUE) < 0) {
			throw new CFArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"getOptionalExpansionKeyNameGelId()",
				data.getOptionalExpansionKeyNameGelId(),
				IGiKbGenFile.EXPANSIONKEYNAMEGELID_MIN_VALUE );
		}
		if( data.getOptionalExpansionFileNameTenantId() != null && data.getOptionalExpansionFileNameTenantId().compareTo(IGiKbGenFile.EXPANSIONFILENAMETENANTID_MIN_VALUE) < 0) {
			throw new CFArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"getOptionalExpansionFileNameTenantId()",
				data.getOptionalExpansionFileNameTenantId(),
				IGiKbGenFile.EXPANSIONFILENAMETENANTID_MIN_VALUE );
		}
		if( data.getOptionalExpansionFileNameGelCacheId() != null && data.getOptionalExpansionFileNameGelCacheId().compareTo(IGiKbGenFile.EXPANSIONFILENAMEGELCACHEID_MIN_VALUE) < 0) {
			throw new CFArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"getOptionalExpansionFileNameGelCacheId()",
				data.getOptionalExpansionFileNameGelCacheId(),
				IGiKbGenFile.EXPANSIONFILENAMEGELCACHEID_MIN_VALUE );
		}
		if( data.getOptionalExpansionFileNameGelId() != null && data.getOptionalExpansionFileNameGelId().compareTo(IGiKbGenFile.EXPANSIONFILENAMEGELID_MIN_VALUE) < 0) {
			throw new CFArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"getOptionalExpansionFileNameGelId()",
				data.getOptionalExpansionFileNameGelId(),
				IGiKbGenFile.EXPANSIONFILENAMEGELID_MIN_VALUE );
		}
		try {
			if(data.getPKey() != null && gikb11GenFileRepository.existsById((GiKbJpaGenItemPKey)data.getPKey())) {
				return( (GiKbJpaGenFile)(gikb11GenFileRepository.findById((GiKbJpaGenItemPKey)(data.getPKey())).get()));
			}
			if (data.getRequiredRevision() <= 0) {
				data.setRequiredRevision(1);
			}
			return gikb11GenFileRepository.save(data);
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
	public GiKbJpaGenFile update(GiKbJpaGenFile data) {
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
		if(data.getRequiredDefinedNear() == null) {
			throw new CFNullArgumentException(getClass(),
				S_ProcName,
				0,
				"data.requiredDefinedNear");
		}
		if(data.getRequiredBody() == null) {
			throw new CFNullArgumentException(getClass(),
				S_ProcName,
				0,
				"data.requiredBody");
		}
		if( data.getOptionalBodyTenantId() != null && data.getOptionalBodyTenantId().compareTo(IGiKbGenRule.BODYTENANTID_MIN_VALUE) < 0) {
			throw new CFArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"getOptionalBodyTenantId()",
				data.getOptionalBodyTenantId(),
				IGiKbGenRule.BODYTENANTID_MIN_VALUE );
		}
		if( data.getOptionalBodyGelCacheId() != null && data.getOptionalBodyGelCacheId().compareTo(IGiKbGenRule.BODYGELCACHEID_MIN_VALUE) < 0) {
			throw new CFArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"getOptionalBodyGelCacheId()",
				data.getOptionalBodyGelCacheId(),
				IGiKbGenRule.BODYGELCACHEID_MIN_VALUE );
		}
		if( data.getOptionalBodyGelId() != null && data.getOptionalBodyGelId().compareTo(IGiKbGenRule.BODYGELID_MIN_VALUE) < 0) {
			throw new CFArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"getOptionalBodyGelId()",
				data.getOptionalBodyGelId(),
				IGiKbGenRule.BODYGELID_MIN_VALUE );
		}
		if( data.getOptionalSourceBundleTenantId() != null && data.getOptionalSourceBundleTenantId().compareTo(IGiKbGenFile.SOURCEBUNDLETENANTID_MIN_VALUE) < 0) {
			throw new CFArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"getOptionalSourceBundleTenantId()",
				data.getOptionalSourceBundleTenantId(),
				IGiKbGenFile.SOURCEBUNDLETENANTID_MIN_VALUE );
		}
		if( data.getOptionalSourceBundleGelCacheId() != null && data.getOptionalSourceBundleGelCacheId().compareTo(IGiKbGenFile.SOURCEBUNDLEGELCACHEID_MIN_VALUE) < 0) {
			throw new CFArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"getOptionalSourceBundleGelCacheId()",
				data.getOptionalSourceBundleGelCacheId(),
				IGiKbGenFile.SOURCEBUNDLEGELCACHEID_MIN_VALUE );
		}
		if( data.getOptionalSourceBundleGelId() != null && data.getOptionalSourceBundleGelId().compareTo(IGiKbGenFile.SOURCEBUNDLEGELID_MIN_VALUE) < 0) {
			throw new CFArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"getOptionalSourceBundleGelId()",
				data.getOptionalSourceBundleGelId(),
				IGiKbGenFile.SOURCEBUNDLEGELID_MIN_VALUE );
		}
		if( data.getOptionalModuleNameTenantId() != null && data.getOptionalModuleNameTenantId().compareTo(IGiKbGenFile.MODULENAMETENANTID_MIN_VALUE) < 0) {
			throw new CFArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"getOptionalModuleNameTenantId()",
				data.getOptionalModuleNameTenantId(),
				IGiKbGenFile.MODULENAMETENANTID_MIN_VALUE );
		}
		if( data.getOptionalModuleNameGelCacheId() != null && data.getOptionalModuleNameGelCacheId().compareTo(IGiKbGenFile.MODULENAMEGELCACHEID_MIN_VALUE) < 0) {
			throw new CFArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"getOptionalModuleNameGelCacheId()",
				data.getOptionalModuleNameGelCacheId(),
				IGiKbGenFile.MODULENAMEGELCACHEID_MIN_VALUE );
		}
		if( data.getOptionalModuleNameGelId() != null && data.getOptionalModuleNameGelId().compareTo(IGiKbGenFile.MODULENAMEGELID_MIN_VALUE) < 0) {
			throw new CFArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"getOptionalModuleNameGelId()",
				data.getOptionalModuleNameGelId(),
				IGiKbGenFile.MODULENAMEGELID_MIN_VALUE );
		}
		if( data.getOptionalBasePackageTenantId() != null && data.getOptionalBasePackageTenantId().compareTo(IGiKbGenFile.BASEPACKAGETENANTID_MIN_VALUE) < 0) {
			throw new CFArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"getOptionalBasePackageTenantId()",
				data.getOptionalBasePackageTenantId(),
				IGiKbGenFile.BASEPACKAGETENANTID_MIN_VALUE );
		}
		if( data.getOptionalBasePackageGelCacheId() != null && data.getOptionalBasePackageGelCacheId().compareTo(IGiKbGenFile.BASEPACKAGEGELCACHEID_MIN_VALUE) < 0) {
			throw new CFArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"getOptionalBasePackageGelCacheId()",
				data.getOptionalBasePackageGelCacheId(),
				IGiKbGenFile.BASEPACKAGEGELCACHEID_MIN_VALUE );
		}
		if( data.getOptionalBasePackageGelId() != null && data.getOptionalBasePackageGelId().compareTo(IGiKbGenFile.BASEPACKAGEGELID_MIN_VALUE) < 0) {
			throw new CFArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"getOptionalBasePackageGelId()",
				data.getOptionalBasePackageGelId(),
				IGiKbGenFile.BASEPACKAGEGELID_MIN_VALUE );
		}
		if( data.getOptionalSubPackageTenantId() != null && data.getOptionalSubPackageTenantId().compareTo(IGiKbGenFile.SUBPACKAGETENANTID_MIN_VALUE) < 0) {
			throw new CFArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"getOptionalSubPackageTenantId()",
				data.getOptionalSubPackageTenantId(),
				IGiKbGenFile.SUBPACKAGETENANTID_MIN_VALUE );
		}
		if( data.getOptionalSubPackageGelCacheId() != null && data.getOptionalSubPackageGelCacheId().compareTo(IGiKbGenFile.SUBPACKAGEGELCACHEID_MIN_VALUE) < 0) {
			throw new CFArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"getOptionalSubPackageGelCacheId()",
				data.getOptionalSubPackageGelCacheId(),
				IGiKbGenFile.SUBPACKAGEGELCACHEID_MIN_VALUE );
		}
		if( data.getOptionalSubPackageGelId() != null && data.getOptionalSubPackageGelId().compareTo(IGiKbGenFile.SUBPACKAGEGELID_MIN_VALUE) < 0) {
			throw new CFArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"getOptionalSubPackageGelId()",
				data.getOptionalSubPackageGelId(),
				IGiKbGenFile.SUBPACKAGEGELID_MIN_VALUE );
		}
		if( data.getOptionalExpansionClassNameTenantId() != null && data.getOptionalExpansionClassNameTenantId().compareTo(IGiKbGenFile.EXPANSIONCLASSNAMETENANTID_MIN_VALUE) < 0) {
			throw new CFArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"getOptionalExpansionClassNameTenantId()",
				data.getOptionalExpansionClassNameTenantId(),
				IGiKbGenFile.EXPANSIONCLASSNAMETENANTID_MIN_VALUE );
		}
		if( data.getOptionalExpansionClassNameGelCacheId() != null && data.getOptionalExpansionClassNameGelCacheId().compareTo(IGiKbGenFile.EXPANSIONCLASSNAMEGELCACHEID_MIN_VALUE) < 0) {
			throw new CFArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"getOptionalExpansionClassNameGelCacheId()",
				data.getOptionalExpansionClassNameGelCacheId(),
				IGiKbGenFile.EXPANSIONCLASSNAMEGELCACHEID_MIN_VALUE );
		}
		if( data.getOptionalExpansionClassNameGelId() != null && data.getOptionalExpansionClassNameGelId().compareTo(IGiKbGenFile.EXPANSIONCLASSNAMEGELID_MIN_VALUE) < 0) {
			throw new CFArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"getOptionalExpansionClassNameGelId()",
				data.getOptionalExpansionClassNameGelId(),
				IGiKbGenFile.EXPANSIONCLASSNAMEGELID_MIN_VALUE );
		}
		if( data.getOptionalExpansionKeyNameTenantId() != null && data.getOptionalExpansionKeyNameTenantId().compareTo(IGiKbGenFile.EXPANSIONKEYNAMETENANTID_MIN_VALUE) < 0) {
			throw new CFArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"getOptionalExpansionKeyNameTenantId()",
				data.getOptionalExpansionKeyNameTenantId(),
				IGiKbGenFile.EXPANSIONKEYNAMETENANTID_MIN_VALUE );
		}
		if( data.getOptionalExpansionKeyNameGelCacheId() != null && data.getOptionalExpansionKeyNameGelCacheId().compareTo(IGiKbGenFile.EXPANSIONKEYNAMEGELCACHEID_MIN_VALUE) < 0) {
			throw new CFArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"getOptionalExpansionKeyNameGelCacheId()",
				data.getOptionalExpansionKeyNameGelCacheId(),
				IGiKbGenFile.EXPANSIONKEYNAMEGELCACHEID_MIN_VALUE );
		}
		if( data.getOptionalExpansionKeyNameGelId() != null && data.getOptionalExpansionKeyNameGelId().compareTo(IGiKbGenFile.EXPANSIONKEYNAMEGELID_MIN_VALUE) < 0) {
			throw new CFArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"getOptionalExpansionKeyNameGelId()",
				data.getOptionalExpansionKeyNameGelId(),
				IGiKbGenFile.EXPANSIONKEYNAMEGELID_MIN_VALUE );
		}
		if( data.getOptionalExpansionFileNameTenantId() != null && data.getOptionalExpansionFileNameTenantId().compareTo(IGiKbGenFile.EXPANSIONFILENAMETENANTID_MIN_VALUE) < 0) {
			throw new CFArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"getOptionalExpansionFileNameTenantId()",
				data.getOptionalExpansionFileNameTenantId(),
				IGiKbGenFile.EXPANSIONFILENAMETENANTID_MIN_VALUE );
		}
		if( data.getOptionalExpansionFileNameGelCacheId() != null && data.getOptionalExpansionFileNameGelCacheId().compareTo(IGiKbGenFile.EXPANSIONFILENAMEGELCACHEID_MIN_VALUE) < 0) {
			throw new CFArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"getOptionalExpansionFileNameGelCacheId()",
				data.getOptionalExpansionFileNameGelCacheId(),
				IGiKbGenFile.EXPANSIONFILENAMEGELCACHEID_MIN_VALUE );
		}
		if( data.getOptionalExpansionFileNameGelId() != null && data.getOptionalExpansionFileNameGelId().compareTo(IGiKbGenFile.EXPANSIONFILENAMEGELID_MIN_VALUE) < 0) {
			throw new CFArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"getOptionalExpansionFileNameGelId()",
				data.getOptionalExpansionFileNameGelId(),
				IGiKbGenFile.EXPANSIONFILENAMEGELID_MIN_VALUE );
		}
		// Ensure the entity exists and that the revision matches
		GiKbJpaGenFile existing = gikb11GenFileRepository.findById((GiKbJpaGenItemPKey)(data.getPKey()))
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
		// Apply superior data relationships of GiKbGenRule to existing object
		// Apply data columns of GiKbGenRule to existing object
		existing.setRequiredDefinedNear(data.getRequiredDefinedNear());
		existing.setRequiredBody(data.getRequiredBody());
		existing.setOptionalBodyTenantId(data.getOptionalBodyTenantId());
		existing.setOptionalBodyGelCacheId(data.getOptionalBodyGelCacheId());
		existing.setOptionalBodyGelId(data.getOptionalBodyGelId());
		// Apply superior data relationships of GiKbGenFile to existing object
		// Apply data columns of GiKbGenFile to existing object
		existing.setOptionalGenerateOnce(data.getOptionalGenerateOnce());
		existing.setOptionalSourceBundle(data.getOptionalSourceBundle());
		existing.setOptionalSourceBundleTenantId(data.getOptionalSourceBundleTenantId());
		existing.setOptionalSourceBundleGelCacheId(data.getOptionalSourceBundleGelCacheId());
		existing.setOptionalSourceBundleGelId(data.getOptionalSourceBundleGelId());
		existing.setOptionalModuleName(data.getOptionalModuleName());
		existing.setOptionalModuleNameTenantId(data.getOptionalModuleNameTenantId());
		existing.setOptionalModuleNameGelCacheId(data.getOptionalModuleNameGelCacheId());
		existing.setOptionalModuleNameGelId(data.getOptionalModuleNameGelId());
		existing.setOptionalBasePackageName(data.getOptionalBasePackageName());
		existing.setOptionalBasePackageTenantId(data.getOptionalBasePackageTenantId());
		existing.setOptionalBasePackageGelCacheId(data.getOptionalBasePackageGelCacheId());
		existing.setOptionalBasePackageGelId(data.getOptionalBasePackageGelId());
		existing.setOptionalSubPackageName(data.getOptionalSubPackageName());
		existing.setOptionalSubPackageTenantId(data.getOptionalSubPackageTenantId());
		existing.setOptionalSubPackageGelCacheId(data.getOptionalSubPackageGelCacheId());
		existing.setOptionalSubPackageGelId(data.getOptionalSubPackageGelId());
		existing.setOptionalExpansionClassName(data.getOptionalExpansionClassName());
		existing.setOptionalExpansionClassNameTenantId(data.getOptionalExpansionClassNameTenantId());
		existing.setOptionalExpansionClassNameGelCacheId(data.getOptionalExpansionClassNameGelCacheId());
		existing.setOptionalExpansionClassNameGelId(data.getOptionalExpansionClassNameGelId());
		existing.setOptionalExpansionKeyName(data.getOptionalExpansionKeyName());
		existing.setOptionalExpansionKeyNameTenantId(data.getOptionalExpansionKeyNameTenantId());
		existing.setOptionalExpansionKeyNameGelCacheId(data.getOptionalExpansionKeyNameGelCacheId());
		existing.setOptionalExpansionKeyNameGelId(data.getOptionalExpansionKeyNameGelId());
		existing.setOptionalExpansionFileName(data.getOptionalExpansionFileName());
		existing.setOptionalExpansionFileNameTenantId(data.getOptionalExpansionFileNameTenantId());
		existing.setOptionalExpansionFileNameGelCacheId(data.getOptionalExpansionFileNameGelCacheId());
		existing.setOptionalExpansionFileNameGelId(data.getOptionalExpansionFileNameGelId());
		// Save the changes we've made
		return gikb11GenFileRepository.save(existing);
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
	public GiKbJpaGenFile find(@Param("tenantId") long requiredTenantId,
		@Param("cartridgeId") long requiredCartridgeId,
		@Param("itemId") long requiredItemId) {
		return( gikb11GenFileRepository.get(requiredTenantId,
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
	public GiKbJpaGenFile find(IGiKbGenItemPKey key) {
		return( gikb11GenFileRepository.get(key.getRequiredTenantId(), key.getRequiredCartridgeId(), key.getRequiredItemId()));
	}

	/**
	 *	Retrieve all entities from the repository
	 *
	 *		@return The list of retrieved entities, which may be empty
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaGenFile> findAll() {
		return( gikb11GenFileRepository.findAll() );
	}

	// GiKbGenItem specified index finders

	/**
	 *	Find zero or more entities into a List using the columns of the IGiKbGenItemByTenantIdxKey as arguments.
	 *
	 *		@param requiredTenantId
	 *
	 *		@return List&lt;GiKbJpaGenFile&gt; of the found entities, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaGenFile> findByTenantIdx(@Param("tenantId") long requiredTenantId) {
		return( gikb11GenFileRepository.findByTenantIdx(requiredTenantId));
	}

	/**
	 *	IGiKbGenItemByTenantIdxKey entity list finder convenience method for object-cored access.
	 *
	 *		@param key The IGiKbGenItemByTenantIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaGenFile> findByTenantIdx(IGiKbGenItemByTenantIdxKey key) {
		return( gikb11GenFileRepository.findByTenantIdx(key.getRequiredTenantId()));
	}

	/**
	 *	Find zero or more entities into a List using the columns of the IGiKbGenItemByCartIdxKey as arguments.
	 *
	 *		@param requiredTenantId
	 *		@param requiredCartridgeId
	 *
	 *		@return List&lt;GiKbJpaGenFile&gt; of the found entities, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaGenFile> findByCartIdx(@Param("tenantId") long requiredTenantId,
		@Param("cartridgeId") long requiredCartridgeId) {
		return( gikb11GenFileRepository.findByCartIdx(requiredTenantId,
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
	public List<GiKbJpaGenFile> findByCartIdx(IGiKbGenItemByCartIdxKey key) {
		return( gikb11GenFileRepository.findByCartIdx(key.getRequiredTenantId(), key.getRequiredCartridgeId()));
	}

	/**
	 *	Find zero or more entities into a List using the columns of the IGiKbGenItemByRuleTypeIdxKey as arguments.
	 *
	 *		@param requiredRuleTypeId
	 *
	 *		@return List&lt;GiKbJpaGenFile&gt; of the found entities, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaGenFile> findByRuleTypeIdx(@Param("ruleTypeId") short requiredRuleTypeId) {
		return( gikb11GenFileRepository.findByRuleTypeIdx(requiredRuleTypeId));
	}

	/**
	 *	IGiKbGenItemByRuleTypeIdxKey entity list finder convenience method for object-cored access.
	 *
	 *		@param key The IGiKbGenItemByRuleTypeIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaGenFile> findByRuleTypeIdx(IGiKbGenItemByRuleTypeIdxKey key) {
		return( gikb11GenFileRepository.findByRuleTypeIdx(key.getRequiredRuleTypeId()));
	}

	/**
	 *	Find zero or more entities into a List using the columns of the IGiKbGenItemByToolSetIdxKey as arguments.
	 *
	 *		@param requiredToolSetId
	 *
	 *		@return List&lt;GiKbJpaGenFile&gt; of the found entities, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaGenFile> findByToolSetIdx(@Param("toolSetId") short requiredToolSetId) {
		return( gikb11GenFileRepository.findByToolSetIdx(requiredToolSetId));
	}

	/**
	 *	IGiKbGenItemByToolSetIdxKey entity list finder convenience method for object-cored access.
	 *
	 *		@param key The IGiKbGenItemByToolSetIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaGenFile> findByToolSetIdx(IGiKbGenItemByToolSetIdxKey key) {
		return( gikb11GenFileRepository.findByToolSetIdx(key.getRequiredToolSetId()));
	}

	/**
	 *	Find zero or more entities into a List using the columns of the IGiKbGenItemByScopeIdxKey as arguments.
	 *
	 *		@param optionalScopeDefId
	 *
	 *		@return List&lt;GiKbJpaGenFile&gt; of the found entities, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaGenFile> findByScopeIdx(@Param("scopeDefId") Short optionalScopeDefId) {
		return( gikb11GenFileRepository.findByScopeIdx(optionalScopeDefId));
	}

	/**
	 *	IGiKbGenItemByScopeIdxKey entity list finder convenience method for object-cored access.
	 *
	 *		@param key The IGiKbGenItemByScopeIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaGenFile> findByScopeIdx(IGiKbGenItemByScopeIdxKey key) {
		return( gikb11GenFileRepository.findByScopeIdx(key.getOptionalScopeDefId()));
	}

	/**
	 *	Find zero or more entities into a List using the columns of the IGiKbGenItemByGenDefIdxKey as arguments.
	 *
	 *		@param requiredGenDefId
	 *
	 *		@return List&lt;GiKbJpaGenFile&gt; of the found entities, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaGenFile> findByGenDefIdx(@Param("genDefId") short requiredGenDefId) {
		return( gikb11GenFileRepository.findByGenDefIdx(requiredGenDefId));
	}

	/**
	 *	IGiKbGenItemByGenDefIdxKey entity list finder convenience method for object-cored access.
	 *
	 *		@param key The IGiKbGenItemByGenDefIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaGenFile> findByGenDefIdx(IGiKbGenItemByGenDefIdxKey key) {
		return( gikb11GenFileRepository.findByGenDefIdx(key.getRequiredGenDefId()));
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
	public GiKbJpaGenFile findByAltIdx(@Param("name") String requiredName,
		@Param("toolSetId") short requiredToolSetId,
		@Param("scopeDefId") Short optionalScopeDefId,
		@Param("genDefId") short requiredGenDefId) {
		return( gikb11GenFileRepository.findByAltIdx(requiredName,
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
	public GiKbJpaGenFile findByAltIdx(IGiKbGenItemByAltIdxKey key) {
		return( gikb11GenFileRepository.findByAltIdx(key.getRequiredName(), key.getRequiredToolSetId(), key.getOptionalScopeDefId(), key.getRequiredGenDefId()));
	}

	/**
	 *	Find zero or more entities into a List using the columns of the IGiKbGenItemByGelExecIdxKey as arguments.
	 *
	 *		@param optionalGelExecutableTenantId
	 *		@param optionalGelExecutableGelCacheId
	 *		@param optionalGelExecutableId
	 *
	 *		@return List&lt;GiKbJpaGenFile&gt; of the found entities, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaGenFile> findByGelExecIdx(@Param("gelExecutableTenantId") Long optionalGelExecutableTenantId,
		@Param("gelExecutableGelCacheId") Long optionalGelExecutableGelCacheId,
		@Param("gelExecutableId") Long optionalGelExecutableId) {
		return( gikb11GenFileRepository.findByGelExecIdx(optionalGelExecutableTenantId,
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
	public List<GiKbJpaGenFile> findByGelExecIdx(IGiKbGenItemByGelExecIdxKey key) {
		return( gikb11GenFileRepository.findByGelExecIdx(key.getOptionalGelExecutableTenantId(), key.getOptionalGelExecutableGelCacheId(), key.getOptionalGelExecutableId()));
	}

	/**
	 *	Find zero or more entities into a List using the columns of the IGiKbGenItemByProbeIdxKey as arguments.
	 *
	 *		@param optionalProbeTenantId
	 *		@param optionalProbeCartridgeId
	 *		@param optionalProbeGenItemId
	 *
	 *		@return List&lt;GiKbJpaGenFile&gt; of the found entities, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaGenFile> findByProbeIdx(@Param("probeTenantId") Long optionalProbeTenantId,
		@Param("probeCartridgeId") Long optionalProbeCartridgeId,
		@Param("probeGenItemId") Long optionalProbeGenItemId) {
		return( gikb11GenFileRepository.findByProbeIdx(optionalProbeTenantId,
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
	public List<GiKbJpaGenFile> findByProbeIdx(IGiKbGenItemByProbeIdxKey key) {
		return( gikb11GenFileRepository.findByProbeIdx(key.getOptionalProbeTenantId(), key.getOptionalProbeCartridgeId(), key.getOptionalProbeGenItemId()));
	}

	// GiKbGenRule specified index finders

	/**
	 *	Find zero or more entities into a List using the columns of the IGiKbGenRuleByBodyIdxKey as arguments.
	 *
	 *		@param optionalBodyTenantId
	 *		@param optionalBodyGelCacheId
	 *		@param optionalBodyGelId
	 *
	 *		@return List&lt;GiKbJpaGenFile&gt; of the found entities, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaGenFile> findByBodyIdx(@Param("bodyTenantId") Long optionalBodyTenantId,
		@Param("bodyGelCacheId") Long optionalBodyGelCacheId,
		@Param("bodyGelId") Long optionalBodyGelId) {
		return( gikb11GenFileRepository.findByBodyIdx(optionalBodyTenantId,
			optionalBodyGelCacheId,
			optionalBodyGelId));
	}

	/**
	 *	IGiKbGenRuleByBodyIdxKey entity list finder convenience method for object-cored access.
	 *
	 *		@param key The IGiKbGenRuleByBodyIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaGenFile> findByBodyIdx(IGiKbGenRuleByBodyIdxKey key) {
		return( gikb11GenFileRepository.findByBodyIdx(key.getOptionalBodyTenantId(), key.getOptionalBodyGelCacheId(), key.getOptionalBodyGelId()));
	}

	// GiKbGenFile specified index finders

	/**
	 *	Find zero or more entities into a List using the columns of the IGiKbGenFileByXSrcBundleKey as arguments.
	 *
	 *		@param optionalSourceBundleTenantId
	 *		@param optionalSourceBundleGelCacheId
	 *		@param optionalSourceBundleGelId
	 *
	 *		@return List&lt;GiKbJpaGenFile&gt; of the found entities, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaGenFile> findByXSrcBundle(@Param("sourceBundleTenantId") Long optionalSourceBundleTenantId,
		@Param("sourceBundleGelCacheId") Long optionalSourceBundleGelCacheId,
		@Param("sourceBundleGelId") Long optionalSourceBundleGelId) {
		return( gikb11GenFileRepository.findByXSrcBundle(optionalSourceBundleTenantId,
			optionalSourceBundleGelCacheId,
			optionalSourceBundleGelId));
	}

	/**
	 *	IGiKbGenFileByXSrcBundleKey entity list finder convenience method for object-cored access.
	 *
	 *		@param key The IGiKbGenFileByXSrcBundleKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaGenFile> findByXSrcBundle(IGiKbGenFileByXSrcBundleKey key) {
		return( gikb11GenFileRepository.findByXSrcBundle(key.getOptionalSourceBundleTenantId(), key.getOptionalSourceBundleGelCacheId(), key.getOptionalSourceBundleGelId()));
	}

	/**
	 *	Find zero or more entities into a List using the columns of the IGiKbGenFileByXModNameKey as arguments.
	 *
	 *		@param optionalModuleNameTenantId
	 *		@param optionalModuleNameGelCacheId
	 *		@param optionalModuleNameGelId
	 *
	 *		@return List&lt;GiKbJpaGenFile&gt; of the found entities, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaGenFile> findByXModName(@Param("moduleNameTenantId") Long optionalModuleNameTenantId,
		@Param("moduleNameGelCacheId") Long optionalModuleNameGelCacheId,
		@Param("moduleNameGelId") Long optionalModuleNameGelId) {
		return( gikb11GenFileRepository.findByXModName(optionalModuleNameTenantId,
			optionalModuleNameGelCacheId,
			optionalModuleNameGelId));
	}

	/**
	 *	IGiKbGenFileByXModNameKey entity list finder convenience method for object-cored access.
	 *
	 *		@param key The IGiKbGenFileByXModNameKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaGenFile> findByXModName(IGiKbGenFileByXModNameKey key) {
		return( gikb11GenFileRepository.findByXModName(key.getOptionalModuleNameTenantId(), key.getOptionalModuleNameGelCacheId(), key.getOptionalModuleNameGelId()));
	}

	/**
	 *	Find zero or more entities into a List using the columns of the IGiKbGenFileByXBasePkgKey as arguments.
	 *
	 *		@param optionalBasePackageTenantId
	 *		@param optionalBasePackageGelCacheId
	 *		@param optionalBasePackageGelId
	 *
	 *		@return List&lt;GiKbJpaGenFile&gt; of the found entities, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaGenFile> findByXBasePkg(@Param("basePackageTenantId") Long optionalBasePackageTenantId,
		@Param("basePackageGelCacheId") Long optionalBasePackageGelCacheId,
		@Param("basePackageGelId") Long optionalBasePackageGelId) {
		return( gikb11GenFileRepository.findByXBasePkg(optionalBasePackageTenantId,
			optionalBasePackageGelCacheId,
			optionalBasePackageGelId));
	}

	/**
	 *	IGiKbGenFileByXBasePkgKey entity list finder convenience method for object-cored access.
	 *
	 *		@param key The IGiKbGenFileByXBasePkgKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaGenFile> findByXBasePkg(IGiKbGenFileByXBasePkgKey key) {
		return( gikb11GenFileRepository.findByXBasePkg(key.getOptionalBasePackageTenantId(), key.getOptionalBasePackageGelCacheId(), key.getOptionalBasePackageGelId()));
	}

	/**
	 *	Find zero or more entities into a List using the columns of the IGiKbGenFileByXSubPkgKey as arguments.
	 *
	 *		@param optionalSubPackageTenantId
	 *		@param optionalSubPackageGelCacheId
	 *		@param optionalSubPackageGelId
	 *
	 *		@return List&lt;GiKbJpaGenFile&gt; of the found entities, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaGenFile> findByXSubPkg(@Param("subPackageTenantId") Long optionalSubPackageTenantId,
		@Param("subPackageGelCacheId") Long optionalSubPackageGelCacheId,
		@Param("subPackageGelId") Long optionalSubPackageGelId) {
		return( gikb11GenFileRepository.findByXSubPkg(optionalSubPackageTenantId,
			optionalSubPackageGelCacheId,
			optionalSubPackageGelId));
	}

	/**
	 *	IGiKbGenFileByXSubPkgKey entity list finder convenience method for object-cored access.
	 *
	 *		@param key The IGiKbGenFileByXSubPkgKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaGenFile> findByXSubPkg(IGiKbGenFileByXSubPkgKey key) {
		return( gikb11GenFileRepository.findByXSubPkg(key.getOptionalSubPackageTenantId(), key.getOptionalSubPackageGelCacheId(), key.getOptionalSubPackageGelId()));
	}

	/**
	 *	Find zero or more entities into a List using the columns of the IGiKbGenFileByXExpClsNameKey as arguments.
	 *
	 *		@param optionalExpansionClassNameTenantId
	 *		@param optionalExpansionClassNameGelCacheId
	 *		@param optionalExpansionClassNameGelId
	 *
	 *		@return List&lt;GiKbJpaGenFile&gt; of the found entities, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaGenFile> findByXExpClsName(@Param("expansionClassNameTenantId") Long optionalExpansionClassNameTenantId,
		@Param("expansionClassNameGelCacheId") Long optionalExpansionClassNameGelCacheId,
		@Param("expansionClassNameGelId") Long optionalExpansionClassNameGelId) {
		return( gikb11GenFileRepository.findByXExpClsName(optionalExpansionClassNameTenantId,
			optionalExpansionClassNameGelCacheId,
			optionalExpansionClassNameGelId));
	}

	/**
	 *	IGiKbGenFileByXExpClsNameKey entity list finder convenience method for object-cored access.
	 *
	 *		@param key The IGiKbGenFileByXExpClsNameKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaGenFile> findByXExpClsName(IGiKbGenFileByXExpClsNameKey key) {
		return( gikb11GenFileRepository.findByXExpClsName(key.getOptionalExpansionClassNameTenantId(), key.getOptionalExpansionClassNameGelCacheId(), key.getOptionalExpansionClassNameGelId()));
	}

	/**
	 *	Find zero or more entities into a List using the columns of the IGiKbGenFileByXExpKeyNameKey as arguments.
	 *
	 *		@param optionalExpansionKeyNameTenantId
	 *		@param optionalExpansionKeyNameGelCacheId
	 *		@param optionalExpansionKeyNameGelId
	 *
	 *		@return List&lt;GiKbJpaGenFile&gt; of the found entities, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaGenFile> findByXExpKeyName(@Param("expansionKeyNameTenantId") Long optionalExpansionKeyNameTenantId,
		@Param("expansionKeyNameGelCacheId") Long optionalExpansionKeyNameGelCacheId,
		@Param("expansionKeyNameGelId") Long optionalExpansionKeyNameGelId) {
		return( gikb11GenFileRepository.findByXExpKeyName(optionalExpansionKeyNameTenantId,
			optionalExpansionKeyNameGelCacheId,
			optionalExpansionKeyNameGelId));
	}

	/**
	 *	IGiKbGenFileByXExpKeyNameKey entity list finder convenience method for object-cored access.
	 *
	 *		@param key The IGiKbGenFileByXExpKeyNameKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaGenFile> findByXExpKeyName(IGiKbGenFileByXExpKeyNameKey key) {
		return( gikb11GenFileRepository.findByXExpKeyName(key.getOptionalExpansionKeyNameTenantId(), key.getOptionalExpansionKeyNameGelCacheId(), key.getOptionalExpansionKeyNameGelId()));
	}

	/**
	 *	Find zero or more entities into a List using the columns of the IGiKbGenFileByXExpFileNameKey as arguments.
	 *
	 *		@param optionalExpansionFileNameTenantId
	 *		@param optionalExpansionFileNameGelCacheId
	 *		@param optionalExpansionFileNameGelId
	 *
	 *		@return List&lt;GiKbJpaGenFile&gt; of the found entities, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaGenFile> findByXExpFileName(@Param("expansionFileNameTenantId") Long optionalExpansionFileNameTenantId,
		@Param("expansionFileNameGelCacheId") Long optionalExpansionFileNameGelCacheId,
		@Param("expansionFileNameGelId") Long optionalExpansionFileNameGelId) {
		return( gikb11GenFileRepository.findByXExpFileName(optionalExpansionFileNameTenantId,
			optionalExpansionFileNameGelCacheId,
			optionalExpansionFileNameGelId));
	}

	/**
	 *	IGiKbGenFileByXExpFileNameKey entity list finder convenience method for object-cored access.
	 *
	 *		@param key The IGiKbGenFileByXExpFileNameKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaGenFile> findByXExpFileName(IGiKbGenFileByXExpFileNameKey key) {
		return( gikb11GenFileRepository.findByXExpFileName(key.getOptionalExpansionFileNameTenantId(), key.getOptionalExpansionFileNameGelCacheId(), key.getOptionalExpansionFileNameGelId()));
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
	public GiKbJpaGenFile lockByItemIdIdx(@Param("tenantId") long requiredTenantId,
		@Param("cartridgeId") long requiredCartridgeId,
		@Param("itemId") long requiredItemId) {
		return( gikb11GenFileRepository.lockByItemIdIdx(requiredTenantId,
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
	public GiKbJpaGenFile lockByItemIdIdx(IGiKbGenItemPKey key) {
		return( gikb11GenFileRepository.lockByItemIdIdx(key.getRequiredTenantId(), key.getRequiredCartridgeId(), key.getRequiredItemId()));
	}

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredTenantId
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaGenFile> lockByTenantIdx(@Param("tenantId") long requiredTenantId) {
		return( gikb11GenFileRepository.lockByTenantIdx(requiredTenantId));
	}

	/**
	 *	IGiKbGenItemByTenantIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaGenFile> lockByTenantIdx(IGiKbGenItemByTenantIdxKey key) {
		return( gikb11GenFileRepository.lockByTenantIdx(key.getRequiredTenantId()));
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
	public List<GiKbJpaGenFile> lockByCartIdx(@Param("tenantId") long requiredTenantId,
		@Param("cartridgeId") long requiredCartridgeId) {
		return( gikb11GenFileRepository.lockByCartIdx(requiredTenantId,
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
	public List<GiKbJpaGenFile> lockByCartIdx(IGiKbGenItemByCartIdxKey key) {
		return( gikb11GenFileRepository.lockByCartIdx(key.getRequiredTenantId(), key.getRequiredCartridgeId()));
	}

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredRuleTypeId
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaGenFile> lockByRuleTypeIdx(@Param("ruleTypeId") short requiredRuleTypeId) {
		return( gikb11GenFileRepository.lockByRuleTypeIdx(requiredRuleTypeId));
	}

	/**
	 *	IGiKbGenItemByRuleTypeIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaGenFile> lockByRuleTypeIdx(IGiKbGenItemByRuleTypeIdxKey key) {
		return( gikb11GenFileRepository.lockByRuleTypeIdx(key.getRequiredRuleTypeId()));
	}

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredToolSetId
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaGenFile> lockByToolSetIdx(@Param("toolSetId") short requiredToolSetId) {
		return( gikb11GenFileRepository.lockByToolSetIdx(requiredToolSetId));
	}

	/**
	 *	IGiKbGenItemByToolSetIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaGenFile> lockByToolSetIdx(IGiKbGenItemByToolSetIdxKey key) {
		return( gikb11GenFileRepository.lockByToolSetIdx(key.getRequiredToolSetId()));
	}

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param optionalScopeDefId
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaGenFile> lockByScopeIdx(@Param("scopeDefId") Short optionalScopeDefId) {
		return( gikb11GenFileRepository.lockByScopeIdx(optionalScopeDefId));
	}

	/**
	 *	IGiKbGenItemByScopeIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaGenFile> lockByScopeIdx(IGiKbGenItemByScopeIdxKey key) {
		return( gikb11GenFileRepository.lockByScopeIdx(key.getOptionalScopeDefId()));
	}

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredGenDefId
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaGenFile> lockByGenDefIdx(@Param("genDefId") short requiredGenDefId) {
		return( gikb11GenFileRepository.lockByGenDefIdx(requiredGenDefId));
	}

	/**
	 *	IGiKbGenItemByGenDefIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaGenFile> lockByGenDefIdx(IGiKbGenItemByGenDefIdxKey key) {
		return( gikb11GenFileRepository.lockByGenDefIdx(key.getRequiredGenDefId()));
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
	public GiKbJpaGenFile lockByAltIdx(@Param("name") String requiredName,
		@Param("toolSetId") short requiredToolSetId,
		@Param("scopeDefId") Short optionalScopeDefId,
		@Param("genDefId") short requiredGenDefId) {
		return( gikb11GenFileRepository.lockByAltIdx(requiredName,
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
	public GiKbJpaGenFile lockByAltIdx(IGiKbGenItemByAltIdxKey key) {
		return( gikb11GenFileRepository.lockByAltIdx(key.getRequiredName(), key.getRequiredToolSetId(), key.getOptionalScopeDefId(), key.getRequiredGenDefId()));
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
	public List<GiKbJpaGenFile> lockByGelExecIdx(@Param("gelExecutableTenantId") Long optionalGelExecutableTenantId,
		@Param("gelExecutableGelCacheId") Long optionalGelExecutableGelCacheId,
		@Param("gelExecutableId") Long optionalGelExecutableId) {
		return( gikb11GenFileRepository.lockByGelExecIdx(optionalGelExecutableTenantId,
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
	public List<GiKbJpaGenFile> lockByGelExecIdx(IGiKbGenItemByGelExecIdxKey key) {
		return( gikb11GenFileRepository.lockByGelExecIdx(key.getOptionalGelExecutableTenantId(), key.getOptionalGelExecutableGelCacheId(), key.getOptionalGelExecutableId()));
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
	public List<GiKbJpaGenFile> lockByProbeIdx(@Param("probeTenantId") Long optionalProbeTenantId,
		@Param("probeCartridgeId") Long optionalProbeCartridgeId,
		@Param("probeGenItemId") Long optionalProbeGenItemId) {
		return( gikb11GenFileRepository.lockByProbeIdx(optionalProbeTenantId,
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
	public List<GiKbJpaGenFile> lockByProbeIdx(IGiKbGenItemByProbeIdxKey key) {
		return( gikb11GenFileRepository.lockByProbeIdx(key.getOptionalProbeTenantId(), key.getOptionalProbeCartridgeId(), key.getOptionalProbeGenItemId()));
	}

	// GiKbGenRule specified lock-by-index methods

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param optionalBodyTenantId
	 *		@param optionalBodyGelCacheId
	 *		@param optionalBodyGelId
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaGenFile> lockByBodyIdx(@Param("bodyTenantId") Long optionalBodyTenantId,
		@Param("bodyGelCacheId") Long optionalBodyGelCacheId,
		@Param("bodyGelId") Long optionalBodyGelId) {
		return( gikb11GenFileRepository.lockByBodyIdx(optionalBodyTenantId,
			optionalBodyGelCacheId,
			optionalBodyGelId));
	}

	/**
	 *	IGiKbGenRuleByBodyIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaGenFile> lockByBodyIdx(IGiKbGenRuleByBodyIdxKey key) {
		return( gikb11GenFileRepository.lockByBodyIdx(key.getOptionalBodyTenantId(), key.getOptionalBodyGelCacheId(), key.getOptionalBodyGelId()));
	}

	// GiKbGenFile specified lock-by-index methods

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param optionalSourceBundleTenantId
	 *		@param optionalSourceBundleGelCacheId
	 *		@param optionalSourceBundleGelId
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaGenFile> lockByXSrcBundle(@Param("sourceBundleTenantId") Long optionalSourceBundleTenantId,
		@Param("sourceBundleGelCacheId") Long optionalSourceBundleGelCacheId,
		@Param("sourceBundleGelId") Long optionalSourceBundleGelId) {
		return( gikb11GenFileRepository.lockByXSrcBundle(optionalSourceBundleTenantId,
			optionalSourceBundleGelCacheId,
			optionalSourceBundleGelId));
	}

	/**
	 *	IGiKbGenFileByXSrcBundleKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaGenFile> lockByXSrcBundle(IGiKbGenFileByXSrcBundleKey key) {
		return( gikb11GenFileRepository.lockByXSrcBundle(key.getOptionalSourceBundleTenantId(), key.getOptionalSourceBundleGelCacheId(), key.getOptionalSourceBundleGelId()));
	}

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param optionalModuleNameTenantId
	 *		@param optionalModuleNameGelCacheId
	 *		@param optionalModuleNameGelId
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaGenFile> lockByXModName(@Param("moduleNameTenantId") Long optionalModuleNameTenantId,
		@Param("moduleNameGelCacheId") Long optionalModuleNameGelCacheId,
		@Param("moduleNameGelId") Long optionalModuleNameGelId) {
		return( gikb11GenFileRepository.lockByXModName(optionalModuleNameTenantId,
			optionalModuleNameGelCacheId,
			optionalModuleNameGelId));
	}

	/**
	 *	IGiKbGenFileByXModNameKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaGenFile> lockByXModName(IGiKbGenFileByXModNameKey key) {
		return( gikb11GenFileRepository.lockByXModName(key.getOptionalModuleNameTenantId(), key.getOptionalModuleNameGelCacheId(), key.getOptionalModuleNameGelId()));
	}

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param optionalBasePackageTenantId
	 *		@param optionalBasePackageGelCacheId
	 *		@param optionalBasePackageGelId
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaGenFile> lockByXBasePkg(@Param("basePackageTenantId") Long optionalBasePackageTenantId,
		@Param("basePackageGelCacheId") Long optionalBasePackageGelCacheId,
		@Param("basePackageGelId") Long optionalBasePackageGelId) {
		return( gikb11GenFileRepository.lockByXBasePkg(optionalBasePackageTenantId,
			optionalBasePackageGelCacheId,
			optionalBasePackageGelId));
	}

	/**
	 *	IGiKbGenFileByXBasePkgKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaGenFile> lockByXBasePkg(IGiKbGenFileByXBasePkgKey key) {
		return( gikb11GenFileRepository.lockByXBasePkg(key.getOptionalBasePackageTenantId(), key.getOptionalBasePackageGelCacheId(), key.getOptionalBasePackageGelId()));
	}

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param optionalSubPackageTenantId
	 *		@param optionalSubPackageGelCacheId
	 *		@param optionalSubPackageGelId
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaGenFile> lockByXSubPkg(@Param("subPackageTenantId") Long optionalSubPackageTenantId,
		@Param("subPackageGelCacheId") Long optionalSubPackageGelCacheId,
		@Param("subPackageGelId") Long optionalSubPackageGelId) {
		return( gikb11GenFileRepository.lockByXSubPkg(optionalSubPackageTenantId,
			optionalSubPackageGelCacheId,
			optionalSubPackageGelId));
	}

	/**
	 *	IGiKbGenFileByXSubPkgKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaGenFile> lockByXSubPkg(IGiKbGenFileByXSubPkgKey key) {
		return( gikb11GenFileRepository.lockByXSubPkg(key.getOptionalSubPackageTenantId(), key.getOptionalSubPackageGelCacheId(), key.getOptionalSubPackageGelId()));
	}

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param optionalExpansionClassNameTenantId
	 *		@param optionalExpansionClassNameGelCacheId
	 *		@param optionalExpansionClassNameGelId
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaGenFile> lockByXExpClsName(@Param("expansionClassNameTenantId") Long optionalExpansionClassNameTenantId,
		@Param("expansionClassNameGelCacheId") Long optionalExpansionClassNameGelCacheId,
		@Param("expansionClassNameGelId") Long optionalExpansionClassNameGelId) {
		return( gikb11GenFileRepository.lockByXExpClsName(optionalExpansionClassNameTenantId,
			optionalExpansionClassNameGelCacheId,
			optionalExpansionClassNameGelId));
	}

	/**
	 *	IGiKbGenFileByXExpClsNameKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaGenFile> lockByXExpClsName(IGiKbGenFileByXExpClsNameKey key) {
		return( gikb11GenFileRepository.lockByXExpClsName(key.getOptionalExpansionClassNameTenantId(), key.getOptionalExpansionClassNameGelCacheId(), key.getOptionalExpansionClassNameGelId()));
	}

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param optionalExpansionKeyNameTenantId
	 *		@param optionalExpansionKeyNameGelCacheId
	 *		@param optionalExpansionKeyNameGelId
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaGenFile> lockByXExpKeyName(@Param("expansionKeyNameTenantId") Long optionalExpansionKeyNameTenantId,
		@Param("expansionKeyNameGelCacheId") Long optionalExpansionKeyNameGelCacheId,
		@Param("expansionKeyNameGelId") Long optionalExpansionKeyNameGelId) {
		return( gikb11GenFileRepository.lockByXExpKeyName(optionalExpansionKeyNameTenantId,
			optionalExpansionKeyNameGelCacheId,
			optionalExpansionKeyNameGelId));
	}

	/**
	 *	IGiKbGenFileByXExpKeyNameKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaGenFile> lockByXExpKeyName(IGiKbGenFileByXExpKeyNameKey key) {
		return( gikb11GenFileRepository.lockByXExpKeyName(key.getOptionalExpansionKeyNameTenantId(), key.getOptionalExpansionKeyNameGelCacheId(), key.getOptionalExpansionKeyNameGelId()));
	}

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param optionalExpansionFileNameTenantId
	 *		@param optionalExpansionFileNameGelCacheId
	 *		@param optionalExpansionFileNameGelId
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaGenFile> lockByXExpFileName(@Param("expansionFileNameTenantId") Long optionalExpansionFileNameTenantId,
		@Param("expansionFileNameGelCacheId") Long optionalExpansionFileNameGelCacheId,
		@Param("expansionFileNameGelId") Long optionalExpansionFileNameGelId) {
		return( gikb11GenFileRepository.lockByXExpFileName(optionalExpansionFileNameTenantId,
			optionalExpansionFileNameGelCacheId,
			optionalExpansionFileNameGelId));
	}

	/**
	 *	IGiKbGenFileByXExpFileNameKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaGenFile> lockByXExpFileName(IGiKbGenFileByXExpFileNameKey key) {
		return( gikb11GenFileRepository.lockByXExpFileName(key.getOptionalExpansionFileNameTenantId(), key.getOptionalExpansionFileNameGelCacheId(), key.getOptionalExpansionFileNameGelId()));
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
		gikb11GenFileRepository.deleteByItemIdIdx(requiredTenantId,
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
		gikb11GenFileRepository.deleteByItemIdIdx(key.getRequiredTenantId(), key.getRequiredCartridgeId(), key.getRequiredItemId());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredTenantId
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByTenantIdx(@Param("tenantId") long requiredTenantId) {
		gikb11GenFileRepository.deleteByTenantIdx(requiredTenantId);
	}

	/**
	 *	IGiKbGenItemByTenantIdxKey based lock method for object-cored access.
	 *
	 *		@param key The IGiKbGenItemByTenantIdxKey of the entity to be locked.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByTenantIdx(IGiKbGenItemByTenantIdxKey key) {
		gikb11GenFileRepository.deleteByTenantIdx(key.getRequiredTenantId());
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
		gikb11GenFileRepository.deleteByCartIdx(requiredTenantId,
			requiredCartridgeId);
	}

	/**
	 *	IGiKbGenItemByCartIdxKey based lock method for object-cored access.
	 *
	 *		@param key The IGiKbGenItemByCartIdxKey of the entity to be locked.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByCartIdx(IGiKbGenItemByCartIdxKey key) {
		gikb11GenFileRepository.deleteByCartIdx(key.getRequiredTenantId(), key.getRequiredCartridgeId());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredRuleTypeId
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByRuleTypeIdx(@Param("ruleTypeId") short requiredRuleTypeId) {
		gikb11GenFileRepository.deleteByRuleTypeIdx(requiredRuleTypeId);
	}

	/**
	 *	IGiKbGenItemByRuleTypeIdxKey based lock method for object-cored access.
	 *
	 *		@param key The IGiKbGenItemByRuleTypeIdxKey of the entity to be locked.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByRuleTypeIdx(IGiKbGenItemByRuleTypeIdxKey key) {
		gikb11GenFileRepository.deleteByRuleTypeIdx(key.getRequiredRuleTypeId());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredToolSetId
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByToolSetIdx(@Param("toolSetId") short requiredToolSetId) {
		gikb11GenFileRepository.deleteByToolSetIdx(requiredToolSetId);
	}

	/**
	 *	IGiKbGenItemByToolSetIdxKey based lock method for object-cored access.
	 *
	 *		@param key The IGiKbGenItemByToolSetIdxKey of the entity to be locked.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByToolSetIdx(IGiKbGenItemByToolSetIdxKey key) {
		gikb11GenFileRepository.deleteByToolSetIdx(key.getRequiredToolSetId());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param optionalScopeDefId
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByScopeIdx(@Param("scopeDefId") Short optionalScopeDefId) {
		gikb11GenFileRepository.deleteByScopeIdx(optionalScopeDefId);
	}

	/**
	 *	IGiKbGenItemByScopeIdxKey based lock method for object-cored access.
	 *
	 *		@param key The IGiKbGenItemByScopeIdxKey of the entity to be locked.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByScopeIdx(IGiKbGenItemByScopeIdxKey key) {
		gikb11GenFileRepository.deleteByScopeIdx(key.getOptionalScopeDefId());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredGenDefId
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByGenDefIdx(@Param("genDefId") short requiredGenDefId) {
		gikb11GenFileRepository.deleteByGenDefIdx(requiredGenDefId);
	}

	/**
	 *	IGiKbGenItemByGenDefIdxKey based lock method for object-cored access.
	 *
	 *		@param key The IGiKbGenItemByGenDefIdxKey of the entity to be locked.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByGenDefIdx(IGiKbGenItemByGenDefIdxKey key) {
		gikb11GenFileRepository.deleteByGenDefIdx(key.getRequiredGenDefId());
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
		gikb11GenFileRepository.deleteByAltIdx(requiredName,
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
		gikb11GenFileRepository.deleteByAltIdx(key.getRequiredName(), key.getRequiredToolSetId(), key.getOptionalScopeDefId(), key.getRequiredGenDefId());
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
		gikb11GenFileRepository.deleteByGelExecIdx(optionalGelExecutableTenantId,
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
		gikb11GenFileRepository.deleteByGelExecIdx(key.getOptionalGelExecutableTenantId(), key.getOptionalGelExecutableGelCacheId(), key.getOptionalGelExecutableId());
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
		gikb11GenFileRepository.deleteByProbeIdx(optionalProbeTenantId,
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
		gikb11GenFileRepository.deleteByProbeIdx(key.getOptionalProbeTenantId(), key.getOptionalProbeCartridgeId(), key.getOptionalProbeGenItemId());
	}

	// GiKbGenRule specified delete-by-index methods

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param optionalBodyTenantId
	 *		@param optionalBodyGelCacheId
	 *		@param optionalBodyGelId
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByBodyIdx(@Param("bodyTenantId") Long optionalBodyTenantId,
		@Param("bodyGelCacheId") Long optionalBodyGelCacheId,
		@Param("bodyGelId") Long optionalBodyGelId) {
		gikb11GenFileRepository.deleteByBodyIdx(optionalBodyTenantId,
			optionalBodyGelCacheId,
			optionalBodyGelId);
	}

	/**
	 *	IGiKbGenRuleByBodyIdxKey based lock method for object-cored access.
	 *
	 *		@param key The IGiKbGenRuleByBodyIdxKey of the entity to be locked.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByBodyIdx(IGiKbGenRuleByBodyIdxKey key) {
		gikb11GenFileRepository.deleteByBodyIdx(key.getOptionalBodyTenantId(), key.getOptionalBodyGelCacheId(), key.getOptionalBodyGelId());
	}

	// GiKbGenFile specified delete-by-index methods

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param optionalSourceBundleTenantId
	 *		@param optionalSourceBundleGelCacheId
	 *		@param optionalSourceBundleGelId
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByXSrcBundle(@Param("sourceBundleTenantId") Long optionalSourceBundleTenantId,
		@Param("sourceBundleGelCacheId") Long optionalSourceBundleGelCacheId,
		@Param("sourceBundleGelId") Long optionalSourceBundleGelId) {
		gikb11GenFileRepository.deleteByXSrcBundle(optionalSourceBundleTenantId,
			optionalSourceBundleGelCacheId,
			optionalSourceBundleGelId);
	}

	/**
	 *	IGiKbGenFileByXSrcBundleKey based lock method for object-cored access.
	 *
	 *		@param key The IGiKbGenFileByXSrcBundleKey of the entity to be locked.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByXSrcBundle(IGiKbGenFileByXSrcBundleKey key) {
		gikb11GenFileRepository.deleteByXSrcBundle(key.getOptionalSourceBundleTenantId(), key.getOptionalSourceBundleGelCacheId(), key.getOptionalSourceBundleGelId());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param optionalModuleNameTenantId
	 *		@param optionalModuleNameGelCacheId
	 *		@param optionalModuleNameGelId
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByXModName(@Param("moduleNameTenantId") Long optionalModuleNameTenantId,
		@Param("moduleNameGelCacheId") Long optionalModuleNameGelCacheId,
		@Param("moduleNameGelId") Long optionalModuleNameGelId) {
		gikb11GenFileRepository.deleteByXModName(optionalModuleNameTenantId,
			optionalModuleNameGelCacheId,
			optionalModuleNameGelId);
	}

	/**
	 *	IGiKbGenFileByXModNameKey based lock method for object-cored access.
	 *
	 *		@param key The IGiKbGenFileByXModNameKey of the entity to be locked.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByXModName(IGiKbGenFileByXModNameKey key) {
		gikb11GenFileRepository.deleteByXModName(key.getOptionalModuleNameTenantId(), key.getOptionalModuleNameGelCacheId(), key.getOptionalModuleNameGelId());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param optionalBasePackageTenantId
	 *		@param optionalBasePackageGelCacheId
	 *		@param optionalBasePackageGelId
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByXBasePkg(@Param("basePackageTenantId") Long optionalBasePackageTenantId,
		@Param("basePackageGelCacheId") Long optionalBasePackageGelCacheId,
		@Param("basePackageGelId") Long optionalBasePackageGelId) {
		gikb11GenFileRepository.deleteByXBasePkg(optionalBasePackageTenantId,
			optionalBasePackageGelCacheId,
			optionalBasePackageGelId);
	}

	/**
	 *	IGiKbGenFileByXBasePkgKey based lock method for object-cored access.
	 *
	 *		@param key The IGiKbGenFileByXBasePkgKey of the entity to be locked.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByXBasePkg(IGiKbGenFileByXBasePkgKey key) {
		gikb11GenFileRepository.deleteByXBasePkg(key.getOptionalBasePackageTenantId(), key.getOptionalBasePackageGelCacheId(), key.getOptionalBasePackageGelId());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param optionalSubPackageTenantId
	 *		@param optionalSubPackageGelCacheId
	 *		@param optionalSubPackageGelId
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByXSubPkg(@Param("subPackageTenantId") Long optionalSubPackageTenantId,
		@Param("subPackageGelCacheId") Long optionalSubPackageGelCacheId,
		@Param("subPackageGelId") Long optionalSubPackageGelId) {
		gikb11GenFileRepository.deleteByXSubPkg(optionalSubPackageTenantId,
			optionalSubPackageGelCacheId,
			optionalSubPackageGelId);
	}

	/**
	 *	IGiKbGenFileByXSubPkgKey based lock method for object-cored access.
	 *
	 *		@param key The IGiKbGenFileByXSubPkgKey of the entity to be locked.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByXSubPkg(IGiKbGenFileByXSubPkgKey key) {
		gikb11GenFileRepository.deleteByXSubPkg(key.getOptionalSubPackageTenantId(), key.getOptionalSubPackageGelCacheId(), key.getOptionalSubPackageGelId());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param optionalExpansionClassNameTenantId
	 *		@param optionalExpansionClassNameGelCacheId
	 *		@param optionalExpansionClassNameGelId
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByXExpClsName(@Param("expansionClassNameTenantId") Long optionalExpansionClassNameTenantId,
		@Param("expansionClassNameGelCacheId") Long optionalExpansionClassNameGelCacheId,
		@Param("expansionClassNameGelId") Long optionalExpansionClassNameGelId) {
		gikb11GenFileRepository.deleteByXExpClsName(optionalExpansionClassNameTenantId,
			optionalExpansionClassNameGelCacheId,
			optionalExpansionClassNameGelId);
	}

	/**
	 *	IGiKbGenFileByXExpClsNameKey based lock method for object-cored access.
	 *
	 *		@param key The IGiKbGenFileByXExpClsNameKey of the entity to be locked.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByXExpClsName(IGiKbGenFileByXExpClsNameKey key) {
		gikb11GenFileRepository.deleteByXExpClsName(key.getOptionalExpansionClassNameTenantId(), key.getOptionalExpansionClassNameGelCacheId(), key.getOptionalExpansionClassNameGelId());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param optionalExpansionKeyNameTenantId
	 *		@param optionalExpansionKeyNameGelCacheId
	 *		@param optionalExpansionKeyNameGelId
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByXExpKeyName(@Param("expansionKeyNameTenantId") Long optionalExpansionKeyNameTenantId,
		@Param("expansionKeyNameGelCacheId") Long optionalExpansionKeyNameGelCacheId,
		@Param("expansionKeyNameGelId") Long optionalExpansionKeyNameGelId) {
		gikb11GenFileRepository.deleteByXExpKeyName(optionalExpansionKeyNameTenantId,
			optionalExpansionKeyNameGelCacheId,
			optionalExpansionKeyNameGelId);
	}

	/**
	 *	IGiKbGenFileByXExpKeyNameKey based lock method for object-cored access.
	 *
	 *		@param key The IGiKbGenFileByXExpKeyNameKey of the entity to be locked.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByXExpKeyName(IGiKbGenFileByXExpKeyNameKey key) {
		gikb11GenFileRepository.deleteByXExpKeyName(key.getOptionalExpansionKeyNameTenantId(), key.getOptionalExpansionKeyNameGelCacheId(), key.getOptionalExpansionKeyNameGelId());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param optionalExpansionFileNameTenantId
	 *		@param optionalExpansionFileNameGelCacheId
	 *		@param optionalExpansionFileNameGelId
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByXExpFileName(@Param("expansionFileNameTenantId") Long optionalExpansionFileNameTenantId,
		@Param("expansionFileNameGelCacheId") Long optionalExpansionFileNameGelCacheId,
		@Param("expansionFileNameGelId") Long optionalExpansionFileNameGelId) {
		gikb11GenFileRepository.deleteByXExpFileName(optionalExpansionFileNameTenantId,
			optionalExpansionFileNameGelCacheId,
			optionalExpansionFileNameGelId);
	}

	/**
	 *	IGiKbGenFileByXExpFileNameKey based lock method for object-cored access.
	 *
	 *		@param key The IGiKbGenFileByXExpFileNameKey of the entity to be locked.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByXExpFileName(IGiKbGenFileByXExpFileNameKey key) {
		gikb11GenFileRepository.deleteByXExpFileName(key.getOptionalExpansionFileNameTenantId(), key.getOptionalExpansionFileNameGelCacheId(), key.getOptionalExpansionFileNameGelId());
	}

}
