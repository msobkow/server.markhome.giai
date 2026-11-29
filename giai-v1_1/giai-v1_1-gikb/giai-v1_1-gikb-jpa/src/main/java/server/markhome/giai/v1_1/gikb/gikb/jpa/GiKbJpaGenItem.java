// Description: Java 25 JPA implementation of a GenItem entity definition object.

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
import jakarta.transaction.Transactional;
import org.apache.commons.codec.binaryCFCore64;
import org.apache.commons.text.StringEscapeUtils;
import server.markhome.cf.*;
import server.markhome.cf.dbutil.*;
import server.markhome.cf.CFXmlUtil;
import server.markhome.giai.v1_1.gikb.gikb.*;

@Entity
@Table(
	name = "kbgenitem", schema = "GiKb11",
	indexes = {
		@Index(name = "GenItemIdIdx", columnList = "TenantId, CartridgeId, ItemId", unique = true),
		@Index(name = "GenItemTenantIdx", columnList = "TenantId", unique = false),
		@Index(name = "GenItemCartIdx", columnList = "TenantId, CartridgeId", unique = false),
		@Index(name = "GenItemRuleTypeIdx", columnList = "RuleTypeId", unique = false),
		@Index(name = "GenItemToolSetIdx", columnList = "ToolSetId", unique = false),
		@Index(name = "GenItemScopeIdx", columnList = "ScopeDefId", unique = false),
		@Index(name = "GenItemGenDefIdx", columnList = "GenDefId", unique = false),
		@Index(name = "GenItemAlt", columnList = "safe_name, ToolSetId, ScopeDefId, GenDefId", unique = true),
		@Index(name = "GenItemGelExecutableIdx", columnList = "GelExecutableTenantId, GelExecutableGelCacheId, gelexec_id", unique = false),
		@Index(name = "GenItemProbeIdx", columnList = "ProbeTenantId, ProbeCartridgeId, ProbeGenItemId", unique = false),
		@Index(name = "GenItemTenantIdxTenant", columnList = "TenantIdTenant", unique = false),
		@Index(name = "GenItemCartIdxCartridge", columnList = "TenantIdCartridge, CartridgeIdCartridge", unique = false),
		@Index(name = "GenItemRuleTypeIdxRuleType", columnList = "RuleTypeIdRuleType", unique = false),
		@Index(name = "GenItemToolSetIdxToolSet", columnList = "ToolSetIdToolSet", unique = false),
		@Index(name = "GenItemScopeIdxScopeDef", columnList = "ScopeDefIdScopeDef", unique = false),
		@Index(name = "GenItemGenDefIdxGenDef", columnList = "GenDefIdGenDef", unique = false),
		@Index(name = "GenItemProbeIdxProbe", columnList = "ProbeTenantIdProbe, ProbeCartridgeIdProbe, ProbeGenItemIdProbe", unique = false)
	}
)
@Inheritance(strategy = InheritanceType.JOINED)
@DiscriminatorColumn(name = "class_code", discriminatorType = DiscriminatorType.INTEGER)
@DiscriminatorValue("43296")
@Transactional(Transactional.TxType.REQUIRED)
@PersistenceContext(unitName = "GiKbPU")
public class GiKbJpaGenItem
	implements Comparable<Object>,
		IGiKbGenItem,
		Serializable
{
	// Embedded id's are package-accessible so that the Repository can dereference the attributes of the primary key
	@AttributeOverrides({
		@AttributeOverride(name="TenantId", column = @Column( name="TenantId", nullable=false ) ),
		@AttributeOverride(name="CartridgeId", column = @Column( name="CartridgeId", nullable=false ) ),
		@AttributeOverride(name="ItemId", column = @Column( name="ItemId", nullable=false ) )
	})
	@EmbeddedId
	GiKbJpaGenItemPKey pkey = new GiKbJpaGenItemPKey();
	@ManyToOne(fetch=FetchType.LAZY, optional=false)
	@JoinColumn( name="TenantIdTenant", referencedColumnName="Id" )
	protected GiKbJpaTenant requiredOwnerTenant;
	@ManyToOne(fetch=FetchType.LAZY, optional=false)
	@JoinColumns({
		@JoinColumn( name="TenantId", referencedColumnName="TenantId" ),
		@JoinColumn( name="CartridgeId", referencedColumnName="Id" )
	})
	protected GiKbJpaRuleCart requiredContainerCartridge;
	protected int requiredRevision;

	@ManyToOne(fetch=FetchType.LAZY, optional=false)
	@JoinColumn( name="RuleTypeIdRuleType", referencedColumnName="Id" )
	protected GiKbJpaRuleType requiredLookupRuleType;
	@ManyToOne(fetch=FetchType.LAZY, optional=false)
	@JoinColumn( name="ToolSetIdToolSet", referencedColumnName="Id" )
	protected GiKbJpaToolSet requiredLookupToolSet;
	@ManyToOne(fetch=FetchType.LAZY, optional=true)
	@JoinColumn( name="ScopeDefIdScopeDef", referencedColumnName="Id" )
	protected GiKbJpaDefClass optionalLookupScopeDef;
	@ManyToOne(fetch=FetchType.LAZY, optional=false)
	@JoinColumn( name="GenDefIdGenDef", referencedColumnName="Id" )
	protected GiKbJpaDefClass requiredLookupGenDef;
	@ManyToOne(fetch=FetchType.LAZY, optional=true)
	@JoinColumns({
		@JoinColumn( name="ProbeTenantId", referencedColumnName="TenantId" ),
		@JoinColumn( name="ProbeCartridgeId", referencedColumnName="CartridgeId" ),
		@JoinColumn( name="ProbeGenItemId", referencedColumnName="ItemId" )
	})
	protected GiKbJpaGenItem optionalLookupProbe;
	@ManyToOne(fetch=FetchType.LAZY, optional=true)
	@JoinColumns({$declSchemaJpaSubservientRelationMemberJoinColumn$$declCommaSchemaJpaSubservientRelationMemberJoinColumn$$declCommaSchemaJpaSubservientRelationMemberJoinColumn$
	})
	protected GiKbJpaGelExecutable optionalComponentsGelExec;

	@Column( name="RuleTypeId", nullable=false )
	protected short requiredRuleTypeId;
	@Column( name="safe_name", nullable=false, length=127 )
	protected String requiredName;
	@Column( name="ToolSetId", nullable=false )
	protected short requiredToolSetId;
	@Column( name="ScopeDefId", nullable=true )
	protected Short optionalScopeDefId;
	@Column( name="GenDefId", nullable=false )
	protected short requiredGenDefId;
	@Column( name="GelExecutableTenantId", nullable=true )
	protected Long optionalGelExecutableTenantId;
	@Column( name="GelExecutableGelCacheId", nullable=true )
	protected Long optionalGelExecutableGelCacheId;
	@Column( name="gelexec_id", nullable=true )
	protected Long optionalGelExecutableId;
	@Column( name="ProbeTenantId", nullable=true )
	protected Long optionalProbeTenantId;
	@Column( name="ProbeCartridgeId", nullable=true )
	protected Long optionalProbeCartridgeId;
	@Column( name="ProbeGenItemId", nullable=true )
	protected Long optionalProbeGenItemId;

	public GiKbJpaGenItem() {
		pkey = new GiKbJpaGenItemPKey();
		requiredRuleTypeId = IGiKbPubGenItem.RULETYPEID_INIT_VALUE;
		requiredName = IGiKbPubGenItem.NAME_INIT_VALUE;
		requiredToolSetId = IGiKbPubGenItem.TOOLSETID_INIT_VALUE;
		optionalScopeDefId = null;
		requiredGenDefId = IGiKbPubGenItem.GENDEFID_INIT_VALUE;
		optionalGelExecutableTenantId = null;
		optionalGelExecutableGelCacheId = null;
		optionalGelExecutableId = null;
		optionalProbeTenantId = null;
		optionalProbeCartridgeId = null;
		optionalProbeGenItemId = null;
	}

	@Override
	public int getClassCode() {
		return( IGiKbGenItem.CLASS_CODE );
	}

	@Override
	public IGiKbTenant getRequiredOwnerTenant() {
		return(requiredOwnerTenant);
	}

	@Override
	public void setRequiredOwnerTenant(IGiKbTenant argObj) {
		if(argObj == null) {
			throw new CFNullArgumentException(getClass(), "setOwnerTenant", 1, "argObj");
		}
		else if (argObj instanceof GiKbJpaTenant) {
			requiredOwnerTenant = (GiKbJpaTenant)argObj;
			if (requiredOwnerTenant != null) {
				getPKey().setRequiredTenantId(requiredOwnerTenant.getRequiredId());
			}
			else {
			}
		}
		else {
			throw new CFUnsupportedClassException(getClass(), "setOwnerTenant", "argObj", argObj, "GiKbJpaTenant");
		}
	
	}

	@Override
	public void setRequiredOwnerTenant(IGiKbProtTenant argObj) {
		setRequiredOwnerTenant(argObj.getRequiredId());
	}

	@Override
	public void setRequiredOwnerTenant(IGiKbPubTenant argObj) {
		setRequiredOwnerTenant(argObj.getRequiredId());
	}

	@Override
	public void setRequiredOwnerTenant(long argTenantId) {
		IGiKbSchema targetBackingSchema = IGiKbSchema.getBackingGiKb();
		if (targetBackingSchema == null) {
			throw new CFNullArgumentException(getClass(), "setRequiredOwnerTenant", 0, "IGiKbSchema.getBackingGiKb()");
		}
		IGiKbTenantTable targetTable = targetBackingSchema.getTableTenant();
		if (targetTable == null) {
			throw new CFNullArgumentException(getClass(), "setRequiredOwnerTenant", 0, "IGiKbSchema.getBackingGiKb().getTableTenant()");
		}
		IGiKbTenant targetRec = targetTable.readDerivedByIdIdx(IGiKbSchema.getAuthorizationCallback().getEffectiveAuthorization(), argTenantId);
		setRequiredOwnerTenant(targetRec);
	}

	@Override
	public IGiKbRuleCart getRequiredContainerCartridge() {
		return(requiredContainerCartridge);
	}

	@Override
	public void setRequiredContainerCartridge(IGiKbRuleCart argObj) {
		if(argObj == null) {
			throw new CFNullArgumentException(getClass(), "setContainerCartridge", 1, "argObj");
		}
		else if (argObj instanceof GiKbJpaRuleCart) {
			requiredContainerCartridge = (GiKbJpaRuleCart)argObj;
			if (requiredContainerCartridge != null) {
				getPKey().setRequiredTenantId(requiredContainerCartridge.getRequiredTenantId());
				getPKey().setRequiredCartridgeId(requiredContainerCartridge.getRequiredId());
			}
			else {
			}
		}
		else {
			throw new CFUnsupportedClassException(getClass(), "setContainerCartridge", "argObj", argObj, "GiKbJpaRuleCart");
		}
	
	}

	@Override
	public void setRequiredContainerCartridge(IGiKbProtRuleCart argObj) {
		setRequiredContainerCartridge(argObj.getRequiredTenantId(),
			argObj.getRequiredId());
	}

	@Override
	public void setRequiredContainerCartridge(IGiKbPubRuleCart argObj) {
		setRequiredContainerCartridge(argObj.getRequiredTenantId(),
			argObj.getRequiredId());
	}

	@Override
	public void setRequiredContainerCartridge(long argTenantId,
		long argCartridgeId) {
		IGiKbSchema targetBackingSchema = IGiKbSchema.getBackingGiKb();
		if (targetBackingSchema == null) {
			throw new CFNullArgumentException(getClass(), "setRequiredContainerCartridge", 0, "IGiKbSchema.getBackingGiKb()");
		}
		IGiKbRuleCartTable targetTable = targetBackingSchema.getTableRuleCart();
		if (targetTable == null) {
			throw new CFNullArgumentException(getClass(), "setRequiredContainerCartridge", 0, "IGiKbSchema.getBackingGiKb().getTableRuleCart()");
		}
		IGiKbRuleCart targetRec = targetTable.readDerivedByIdIdx(IGiKbSchema.getAuthorizationCallback().getEffectiveAuthorization(), argTenantId, argCartridgeId);
		setRequiredContainerCartridge(targetRec);
	}

	@Override
	public IGiKbRuleType getRequiredLookupRuleType() {
		return(requiredLookupRuleType);
	}

	@Override
	public void setRequiredLookupRuleType(IGiKbRuleType argObj) {
		if(argObj == null) {
			throw new CFNullArgumentException(getClass(), "setLookupRuleType", 1, "argObj");
		}
		else if (argObj instanceof GiKbJpaRuleType) {
			requiredLookupRuleType = (GiKbJpaRuleType)argObj;
			if (requiredLookupRuleType != null) {
				getPKey().setRequiredRuleTypeId(requiredLookupRuleType.getRequiredId());
			}
			else {
			}
		}
		else {
			throw new CFUnsupportedClassException(getClass(), "setLookupRuleType", "argObj", argObj, "GiKbJpaRuleType");
		}
	}

	@Override
	public void setRequiredLookupRuleType(IGiKbProtRuleType argObj) {
		setRequiredLookupRuleType(argObj.getRequiredId());
	}

	@Override
	public void setRequiredLookupRuleType(IGiKbPubRuleType argObj) {
		setRequiredLookupRuleType(argObj.getRequiredId());
	}

	@Override
	public void setRequiredLookupRuleType(short argRuleTypeId) {
		IGiKbSchema targetBackingSchema = IGiKbSchema.getBackingGiKb();
		if (targetBackingSchema == null) {
			throw new CFNullArgumentException(getClass(), "setRequiredLookupRuleType", 0, "IGiKbSchema.getBackingGiKb()");
		}
		IGiKbRuleTypeTable targetTable = targetBackingSchema.getTableRuleType();
		if (targetTable == null) {
			throw new CFNullArgumentException(getClass(), "setRequiredLookupRuleType", 0, "IGiKbSchema.getBackingGiKb().getTableRuleType()");
		}
		IGiKbRuleType targetRec = targetTable.readDerived(IGiKbSchema.getAuthorizationCallback().getEffectiveAuthorization(), argRuleTypeId);
		setRequiredLookupRuleType(targetRec);
	}

	@Override
	public IGiKbToolSet getRequiredLookupToolSet() {
		return(requiredLookupToolSet);
	}

	@Override
	public void setRequiredLookupToolSet(IGiKbToolSet argObj) {
		if(argObj == null) {
			throw new CFNullArgumentException(getClass(), "setLookupToolSet", 1, "argObj");
		}
		else if (argObj instanceof GiKbJpaToolSet) {
			requiredLookupToolSet = (GiKbJpaToolSet)argObj;
			if (requiredLookupToolSet != null) {
				getPKey().setRequiredToolSetId(requiredLookupToolSet.getRequiredId());
			}
			else {
			}
		}
		else {
			throw new CFUnsupportedClassException(getClass(), "setLookupToolSet", "argObj", argObj, "GiKbJpaToolSet");
		}
	}

	@Override
	public void setRequiredLookupToolSet(IGiKbProtToolSet argObj) {
		setRequiredLookupToolSet(argObj.getRequiredId());
	}

	@Override
	public void setRequiredLookupToolSet(IGiKbPubToolSet argObj) {
		setRequiredLookupToolSet(argObj.getRequiredId());
	}

	@Override
	public void setRequiredLookupToolSet(short argToolSetId) {
		IGiKbSchema targetBackingSchema = IGiKbSchema.getBackingGiKb();
		if (targetBackingSchema == null) {
			throw new CFNullArgumentException(getClass(), "setRequiredLookupToolSet", 0, "IGiKbSchema.getBackingGiKb()");
		}
		IGiKbToolSetTable targetTable = targetBackingSchema.getTableToolSet();
		if (targetTable == null) {
			throw new CFNullArgumentException(getClass(), "setRequiredLookupToolSet", 0, "IGiKbSchema.getBackingGiKb().getTableToolSet()");
		}
		IGiKbToolSet targetRec = targetTable.readDerived(IGiKbSchema.getAuthorizationCallback().getEffectiveAuthorization(), argToolSetId);
		setRequiredLookupToolSet(targetRec);
	}

	@Override
	public IGiKbDefClass getOptionalLookupScopeDef() {
		return(optionalLookupScopeDef);
	}

	@Override
	public void setOptionalLookupScopeDef(IGiKbDefClass argObj) {
		if(argObj == null) {
			optionalLookupScopeDef = null;
		}
		else if (argObj instanceof GiKbJpaDefClass) {
			optionalLookupScopeDef = (GiKbJpaDefClass)argObj;
			if (optionalLookupScopeDef != null) {
				getPKey().setOptionalScopeDefId(optionalLookupScopeDef.getRequiredId());
			}
			else {
				getPKey().setOptionalScopeDefId(null);
			}
		}
		else {
			throw new CFUnsupportedClassException(getClass(), "setLookupScopeDef", "argObj", argObj, "GiKbJpaDefClass");
		}
	}

	@Override
	public void setOptionalLookupScopeDef(IGiKbProtDefClass argObj) {
		setOptionalLookupScopeDef(argObj.getRequiredId());
	}

	@Override
	public void setOptionalLookupScopeDef(IGiKbPubDefClass argObj) {
		setOptionalLookupScopeDef(argObj.getRequiredId());
	}

	@Override
	public void setOptionalLookupScopeDef(Short argScopeDefId) {
		IGiKbSchema targetBackingSchema = IGiKbSchema.getBackingGiKb();
		if (targetBackingSchema == null) {
			throw new CFNullArgumentException(getClass(), "setOptionalLookupScopeDef", 0, "IGiKbSchema.getBackingGiKb()");
		}
		IGiKbDefClassTable targetTable = targetBackingSchema.getTableDefClass();
		if (targetTable == null) {
			throw new CFNullArgumentException(getClass(), "setOptionalLookupScopeDef", 0, "IGiKbSchema.getBackingGiKb().getTableDefClass()");
		}
		IGiKbDefClass targetRec = targetTable.readDerived(IGiKbSchema.getAuthorizationCallback().getEffectiveAuthorization(), argScopeDefId);
		setOptionalLookupScopeDef(targetRec);
	}

	@Override
	public IGiKbDefClass getRequiredLookupGenDef() {
		return(requiredLookupGenDef);
	}

	@Override
	public void setRequiredLookupGenDef(IGiKbDefClass argObj) {
		if(argObj == null) {
			throw new CFNullArgumentException(getClass(), "setLookupGenDef", 1, "argObj");
		}
		else if (argObj instanceof GiKbJpaDefClass) {
			requiredLookupGenDef = (GiKbJpaDefClass)argObj;
			if (requiredLookupGenDef != null) {
				getPKey().setRequiredGenDefId(requiredLookupGenDef.getRequiredId());
			}
			else {
			}
		}
		else {
			throw new CFUnsupportedClassException(getClass(), "setLookupGenDef", "argObj", argObj, "GiKbJpaDefClass");
		}
	}

	@Override
	public void setRequiredLookupGenDef(IGiKbProtDefClass argObj) {
		setRequiredLookupGenDef(argObj.getRequiredId());
	}

	@Override
	public void setRequiredLookupGenDef(IGiKbPubDefClass argObj) {
		setRequiredLookupGenDef(argObj.getRequiredId());
	}

	@Override
	public void setRequiredLookupGenDef(short argGenDefId) {
		IGiKbSchema targetBackingSchema = IGiKbSchema.getBackingGiKb();
		if (targetBackingSchema == null) {
			throw new CFNullArgumentException(getClass(), "setRequiredLookupGenDef", 0, "IGiKbSchema.getBackingGiKb()");
		}
		IGiKbDefClassTable targetTable = targetBackingSchema.getTableDefClass();
		if (targetTable == null) {
			throw new CFNullArgumentException(getClass(), "setRequiredLookupGenDef", 0, "IGiKbSchema.getBackingGiKb().getTableDefClass()");
		}
		IGiKbDefClass targetRec = targetTable.readDerived(IGiKbSchema.getAuthorizationCallback().getEffectiveAuthorization(), argGenDefId);
		setRequiredLookupGenDef(targetRec);
	}

	@Override
	public IGiKbGenItem getOptionalLookupProbe() {
		return(optionalLookupProbe);
	}

	@Override
	public void setOptionalLookupProbe(IGiKbGenItem argObj) {
		if(argObj == null) {
			optionalLookupProbe = null;
		}
		else if (argObj instanceof GiKbJpaGenItem) {
			optionalLookupProbe = (GiKbJpaGenItem)argObj;
			if (optionalLookupProbe != null) {
				getPKey().setOptionalProbeTenantId(optionalLookupProbe.getRequiredTenantId());
				getPKey().setOptionalProbeCartridgeId(optionalLookupProbe.getRequiredCartridgeId());
				getPKey().setOptionalProbeGenItemId(optionalLookupProbe.getRequiredItemId());
			}
			else {
				getPKey().setOptionalProbeTenantId(null);
				getPKey().setOptionalProbeCartridgeId(null);
				getPKey().setOptionalProbeGenItemId(null);
			}
		}
		else {
			throw new CFUnsupportedClassException(getClass(), "setLookupProbe", "argObj", argObj, "GiKbJpaGenItem");
		}
	}

	@Override
	public void setOptionalLookupProbe(IGiKbProtGenItem argObj) {
		setOptionalLookupProbe(argObj.getRequiredTenantId(),
			argObj.getRequiredCartridgeId(),
			argObj.getRequiredItemId());
	}

	@Override
	public void setOptionalLookupProbe(IGiKbPubGenItem argObj) {
		setOptionalLookupProbe(argObj.getRequiredTenantId(),
			argObj.getRequiredCartridgeId(),
			argObj.getRequiredItemId());
	}

	@Override
	public void setOptionalLookupProbe(Long argProbeTenantId,
		Long argProbeCartridgeId,
		Long argProbeGenItemId) {
		IGiKbSchema targetBackingSchema = IGiKbSchema.getBackingGiKb();
		if (targetBackingSchema == null) {
			throw new CFNullArgumentException(getClass(), "setOptionalLookupProbe", 0, "IGiKbSchema.getBackingGiKb()");
		}
		IGiKbGenItemTable targetTable = targetBackingSchema.getTableGenItem();
		if (targetTable == null) {
			throw new CFNullArgumentException(getClass(), "setOptionalLookupProbe", 0, "IGiKbSchema.getBackingGiKb().getTableGenItem()");
		}
		IGiKbGenItem targetRec = targetTable.readDerived(IGiKbSchema.getAuthorizationCallback().getEffectiveAuthorization(), argProbeTenantId, argProbeCartridgeId, argProbeGenItemId);
		setOptionalLookupProbe(targetRec);
	}

	@Override
	public IGiKbGelExecutable getOptionalComponentsGelExec() {
		return(optionalComponentsGelExec);
	}

	@Override
	public IGiKbGenItemPKey getPKey() {
		return pkey;
	}

	@Override
	public void setPKey(IGiKbGenItemPKey pkey ) {
		if (pkey == null) {
			throw new CFNullArgumentException(getClass(), "setPKey", 1, "pkey");
		}
		else if (!(pkey instanceof GiKbJpaGenItemPKey)) {
			throw new CFUnsupportedClassException(getClass(), "setPKey", "pkey", pkey, "GiKbJpaGenItemPKey");
		}
		this.pkey = (GiKbJpaGenItemPKey)pkey;
	}

	@Override
	public long getRequiredTenantId() {
		return( pkey.getRequiredTenantId() );
	}

	@Override
	public void setRequiredTenantId( long requiredTenantId ) {
		pkey.setRequiredTenantId( requiredTenantId );
	}

	@Override
	public long getRequiredCartridgeId() {
		return( pkey.getRequiredCartridgeId() );
	}

	@Override
	public void setRequiredCartridgeId( long requiredCartridgeId ) {
		pkey.setRequiredCartridgeId( requiredCartridgeId );
	}

	@Override
	public long getRequiredItemId() {
		return( pkey.getRequiredItemId() );
	}

	@Override
	public void setRequiredItemId( long requiredItemId ) {
		pkey.setRequiredItemId( requiredItemId );
	}

	@Override
	public int getRequiredRevision() {
		return( requiredRevision );
	}

	@Override
	public void setRequiredRevision( int value ) {
		requiredRevision = value;
	}

	@Override
	public short getRequiredRuleTypeId() {
		return(requiredRuleTypeId);
	}

	@Override
	public void setRequiredRuleTypeId( short value ) {
		if( value < IGiKbPubGenItem.RULETYPEID_MIN_VALUE ) {
			throw new CFArgumentUnderflowException( getClass(),
				"setRequiredRuleTypeId",
				1,
				"value",
				value,
				IGiKbPubGenItem.RULETYPEID_MIN_VALUE );
		}
		if( value > IGiKbPubGenItem.RULETYPEID_MAX_VALUE ) {
			throw new CFArgumentOverflowException( getClass(),
				"setRequiredRuleTypeId",
				1,
				"value",
				value,
				IGiKbPubGenItem.RULETYPEID_MAX_VALUE );
		}
		requiredRuleTypeId = value;
	}

	@Override
	public String getRequiredName() {
		return(requiredName);
	}

	public void setRequiredName( String value ) {
		if( value == null ) {
			throw new CFNullArgumentException( getClass(),
				"setRequiredName",
				1,
				"value" );
		}
		else if( value.length() > 127 ) {
			throw new CFArgumentOverflowException( getClass(),
				"setRequiredName",
				1,
				"value.length()",
				value.length(),
				127 );
		}
		requiredName = value;
	}

	@Override
	public short getRequiredToolSetId() {
		return(requiredToolSetId);
	}

	@Override
	public void setRequiredToolSetId( short value ) {
		if( value < IGiKbPubGenItem.TOOLSETID_MIN_VALUE ) {
			throw new CFArgumentUnderflowException( getClass(),
				"setRequiredToolSetId",
				1,
				"value",
				value,
				IGiKbPubGenItem.TOOLSETID_MIN_VALUE );
		}
		if( value > IGiKbPubGenItem.TOOLSETID_MAX_VALUE ) {
			throw new CFArgumentOverflowException( getClass(),
				"setRequiredToolSetId",
				1,
				"value",
				value,
				IGiKbPubGenItem.TOOLSETID_MAX_VALUE );
		}
		requiredToolSetId = value;
	}

	@Override
	public Short getOptionalScopeDefId() {
		return(optionalScopeDefId);
	}

	@Override
	public void setOptionalScopeDefId( Short value ) {
		if( value < IGiKbPubGenItem.SCOPEDEFID_MIN_VALUE ) {
			throw new CFArgumentUnderflowException( getClass(),
				"setOptionalScopeDefId",
				1,
				"value",
				value,
				IGiKbPubGenItem.SCOPEDEFID_MIN_VALUE );
		}
		if( value > IGiKbPubGenItem.SCOPEDEFID_MAX_VALUE ) {
			throw new CFArgumentOverflowException( getClass(),
				"setOptionalScopeDefId",
				1,
				"value",
				value,
				IGiKbPubGenItem.SCOPEDEFID_MAX_VALUE );
		}
		optionalScopeDefId = value;
	}

	@Override
	public short getRequiredGenDefId() {
		return(requiredGenDefId);
	}

	@Override
	public void setRequiredGenDefId( short value ) {
		if( value < IGiKbPubGenItem.GENDEFID_MIN_VALUE ) {
			throw new CFArgumentUnderflowException( getClass(),
				"setRequiredGenDefId",
				1,
				"value",
				value,
				IGiKbPubGenItem.GENDEFID_MIN_VALUE );
		}
		if( value > IGiKbPubGenItem.GENDEFID_MAX_VALUE ) {
			throw new CFArgumentOverflowException( getClass(),
				"setRequiredGenDefId",
				1,
				"value",
				value,
				IGiKbPubGenItem.GENDEFID_MAX_VALUE );
		}
		requiredGenDefId = value;
	}

	@Override
	public Long getOptionalGelExecutableTenantId() {
		return(optionalGelExecutableTenantId);
	}

	@Override
	public void setOptionalGelExecutableTenantId( Long value ) {
		if( value < IGiKbPubGenItem.GELEXECUTABLETENANTID_MIN_VALUE ) {
			throw new CFArgumentUnderflowException( getClass(),
				"setOptionalGelExecutableTenantId",
				1,
				"value",
				value,
				IGiKbPubGenItem.GELEXECUTABLETENANTID_MIN_VALUE );
		}
		optionalGelExecutableTenantId = value;
	}

	@Override
	public Long getOptionalGelExecutableGelCacheId() {
		return(optionalGelExecutableGelCacheId);
	}

	@Override
	public void setOptionalGelExecutableGelCacheId( Long value ) {
		if( value < IGiKbPubGenItem.GELEXECUTABLEGELCACHEID_MIN_VALUE ) {
			throw new CFArgumentUnderflowException( getClass(),
				"setOptionalGelExecutableGelCacheId",
				1,
				"value",
				value,
				IGiKbPubGenItem.GELEXECUTABLEGELCACHEID_MIN_VALUE );
		}
		optionalGelExecutableGelCacheId = value;
	}

	@Override
	public Long getOptionalGelExecutableId() {
		return(optionalGelExecutableId);
	}

	@Override
	public void setOptionalGelExecutableId( Long value ) {
		if( value < IGiKbPubGenItem.GELEXECUTABLEID_MIN_VALUE ) {
			throw new CFArgumentUnderflowException( getClass(),
				"setOptionalGelExecutableId",
				1,
				"value",
				value,
				IGiKbPubGenItem.GELEXECUTABLEID_MIN_VALUE );
		}
		optionalGelExecutableId = value;
	}

	@Override
	public Long getOptionalProbeTenantId() {
		return(optionalProbeTenantId);
	}

	@Override
	public void setOptionalProbeTenantId( Long value ) {
		if( value < IGiKbPubGenItem.PROBETENANTID_MIN_VALUE ) {
			throw new CFArgumentUnderflowException( getClass(),
				"setOptionalProbeTenantId",
				1,
				"value",
				value,
				IGiKbPubGenItem.PROBETENANTID_MIN_VALUE );
		}
		optionalProbeTenantId = value;
	}

	@Override
	public Long getOptionalProbeCartridgeId() {
		return(optionalProbeCartridgeId);
	}

	@Override
	public void setOptionalProbeCartridgeId( Long value ) {
		if( value < IGiKbPubGenItem.PROBECARTRIDGEID_MIN_VALUE ) {
			throw new CFArgumentUnderflowException( getClass(),
				"setOptionalProbeCartridgeId",
				1,
				"value",
				value,
				IGiKbPubGenItem.PROBECARTRIDGEID_MIN_VALUE );
		}
		optionalProbeCartridgeId = value;
	}

	@Override
	public Long getOptionalProbeGenItemId() {
		return(optionalProbeGenItemId);
	}

	@Override
	public void setOptionalProbeGenItemId( Long value ) {
		if( value < IGiKbPubGenItem.PROBEGENITEMID_MIN_VALUE ) {
			throw new CFArgumentUnderflowException( getClass(),
				"setOptionalProbeGenItemId",
				1,
				"value",
				value,
				IGiKbPubGenItem.PROBEGENITEMID_MIN_VALUE );
		}
		if( value > IGiKbPubGenItem.PROBEGENITEMID_MAX_VALUE ) {
			throw new CFArgumentOverflowException( getClass(),
				"setOptionalProbeGenItemId",
				1,
				"value",
				value,
				IGiKbPubGenItem.PROBEGENITEMID_MAX_VALUE );
		}
		optionalProbeGenItemId = value;
	}

	@Override
	public boolean equals( Object obj ) {
		if (obj == null) {
			return( false );
		}
		else if (obj instanceof IGiKbGenItem) {
			IGiKbGenItem rhs = (IGiKbGenItem)obj;
			if( getRequiredTenantId() != rhs.getRequiredTenantId() ) {
				return( false );
			}
			if( getRequiredCartridgeId() != rhs.getRequiredCartridgeId() ) {
				return( false );
			}
			if( getRequiredItemId() != rhs.getRequiredItemId() ) {
				return( false );
			}
			if( getRequiredRuleTypeId() != rhs.getRequiredRuleTypeId() ) {
				return( false );
			}
			if( getRequiredName() != null ) {
				if( rhs.getRequiredName() != null ) {
					if( ! getRequiredName().equals( rhs.getRequiredName() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getRequiredName() != null ) {
					return( false );
				}
			}
			if( getRequiredToolSetId() != rhs.getRequiredToolSetId() ) {
				return( false );
			}
			if( getOptionalScopeDefId() != null ) {
				if( rhs.getOptionalScopeDefId() != null ) {
					if( ! getOptionalScopeDefId().equals( rhs.getOptionalScopeDefId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalScopeDefId() != null ) {
					return( false );
				}
			}
			if( getRequiredGenDefId() != rhs.getRequiredGenDefId() ) {
				return( false );
			}
			if( getOptionalGelExecutableTenantId() != null ) {
				if( rhs.getOptionalGelExecutableTenantId() != null ) {
					if( ! getOptionalGelExecutableTenantId().equals( rhs.getOptionalGelExecutableTenantId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalGelExecutableTenantId() != null ) {
					return( false );
				}
			}
			if( getOptionalGelExecutableGelCacheId() != null ) {
				if( rhs.getOptionalGelExecutableGelCacheId() != null ) {
					if( ! getOptionalGelExecutableGelCacheId().equals( rhs.getOptionalGelExecutableGelCacheId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalGelExecutableGelCacheId() != null ) {
					return( false );
				}
			}
			if( getOptionalGelExecutableId() != null ) {
				if( rhs.getOptionalGelExecutableId() != null ) {
					if( ! getOptionalGelExecutableId().equals( rhs.getOptionalGelExecutableId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalGelExecutableId() != null ) {
					return( false );
				}
			}
			if( getOptionalProbeTenantId() != null ) {
				if( rhs.getOptionalProbeTenantId() != null ) {
					if( ! getOptionalProbeTenantId().equals( rhs.getOptionalProbeTenantId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalProbeTenantId() != null ) {
					return( false );
				}
			}
			if( getOptionalProbeCartridgeId() != null ) {
				if( rhs.getOptionalProbeCartridgeId() != null ) {
					if( ! getOptionalProbeCartridgeId().equals( rhs.getOptionalProbeCartridgeId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalProbeCartridgeId() != null ) {
					return( false );
				}
			}
			if( getOptionalProbeGenItemId() != null ) {
				if( rhs.getOptionalProbeGenItemId() != null ) {
					if( ! getOptionalProbeGenItemId().equals( rhs.getOptionalProbeGenItemId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalProbeGenItemId() != null ) {
					return( false );
				}
			}
			return( true );
		}
		else if (obj instanceof IGiKbGenItemH) {
			IGiKbGenItemH rhs = (IGiKbGenItemH)obj;
			if( getRequiredTenantId() != rhs.getRequiredTenantId() ) {
				return( false );
			}
			if( getRequiredCartridgeId() != rhs.getRequiredCartridgeId() ) {
				return( false );
			}
			if( getRequiredItemId() != rhs.getRequiredItemId() ) {
				return( false );
			}
			if( getRequiredRuleTypeId() != rhs.getRequiredRuleTypeId() ) {
				return( false );
			}
			if( getRequiredName() != null ) {
				if( rhs.getRequiredName() != null ) {
					if( ! getRequiredName().equals( rhs.getRequiredName() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getRequiredName() != null ) {
					return( false );
				}
			}
			if( getRequiredToolSetId() != rhs.getRequiredToolSetId() ) {
				return( false );
			}
			if( getOptionalScopeDefId() != null ) {
				if( rhs.getOptionalScopeDefId() != null ) {
					if( ! getOptionalScopeDefId().equals( rhs.getOptionalScopeDefId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalScopeDefId() != null ) {
					return( false );
				}
			}
			if( getRequiredGenDefId() != rhs.getRequiredGenDefId() ) {
				return( false );
			}
			if( getOptionalGelExecutableTenantId() != null ) {
				if( rhs.getOptionalGelExecutableTenantId() != null ) {
					if( ! getOptionalGelExecutableTenantId().equals( rhs.getOptionalGelExecutableTenantId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalGelExecutableTenantId() != null ) {
					return( false );
				}
			}
			if( getOptionalGelExecutableGelCacheId() != null ) {
				if( rhs.getOptionalGelExecutableGelCacheId() != null ) {
					if( ! getOptionalGelExecutableGelCacheId().equals( rhs.getOptionalGelExecutableGelCacheId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalGelExecutableGelCacheId() != null ) {
					return( false );
				}
			}
			if( getOptionalGelExecutableId() != null ) {
				if( rhs.getOptionalGelExecutableId() != null ) {
					if( ! getOptionalGelExecutableId().equals( rhs.getOptionalGelExecutableId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalGelExecutableId() != null ) {
					return( false );
				}
			}
			if( getOptionalProbeTenantId() != null ) {
				if( rhs.getOptionalProbeTenantId() != null ) {
					if( ! getOptionalProbeTenantId().equals( rhs.getOptionalProbeTenantId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalProbeTenantId() != null ) {
					return( false );
				}
			}
			if( getOptionalProbeCartridgeId() != null ) {
				if( rhs.getOptionalProbeCartridgeId() != null ) {
					if( ! getOptionalProbeCartridgeId().equals( rhs.getOptionalProbeCartridgeId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalProbeCartridgeId() != null ) {
					return( false );
				}
			}
			if( getOptionalProbeGenItemId() != null ) {
				if( rhs.getOptionalProbeGenItemId() != null ) {
					if( ! getOptionalProbeGenItemId().equals( rhs.getOptionalProbeGenItemId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalProbeGenItemId() != null ) {
					return( false );
				}
			}
			return( true );
		}
		else if (obj instanceof IGiKbGenItemHPKey) {
			IGiKbGenItemHPKey rhs = (IGiKbGenItemHPKey)obj;
			if( getRequiredTenantId() != rhs.getRequiredTenantId() ) {
				return( false );
			}
			if( getRequiredCartridgeId() != rhs.getRequiredCartridgeId() ) {
				return( false );
			}
			if( getRequiredItemId() != rhs.getRequiredItemId() ) {
				return( false );
			}
			return( true );
		}
		else if (obj instanceof IGiKbGenItemByTenantIdxKey) {
			IGiKbGenItemByTenantIdxKey rhs = (IGiKbGenItemByTenantIdxKey)obj;
			if( getRequiredTenantId() != rhs.getRequiredTenantId() ) {
				return( false );
			}
			return( true );
		}
		else if (obj instanceof IGiKbGenItemByCartIdxKey) {
			IGiKbGenItemByCartIdxKey rhs = (IGiKbGenItemByCartIdxKey)obj;
			if( getRequiredTenantId() != rhs.getRequiredTenantId() ) {
				return( false );
			}
			if( getRequiredCartridgeId() != rhs.getRequiredCartridgeId() ) {
				return( false );
			}
			return( true );
		}
		else if (obj instanceof IGiKbGenItemByRuleTypeIdxKey) {
			IGiKbGenItemByRuleTypeIdxKey rhs = (IGiKbGenItemByRuleTypeIdxKey)obj;
			if( getRequiredRuleTypeId() != rhs.getRequiredRuleTypeId() ) {
				return( false );
			}
			return( true );
		}
		else if (obj instanceof IGiKbGenItemByToolSetIdxKey) {
			IGiKbGenItemByToolSetIdxKey rhs = (IGiKbGenItemByToolSetIdxKey)obj;
			if( getRequiredToolSetId() != rhs.getRequiredToolSetId() ) {
				return( false );
			}
			return( true );
		}
		else if (obj instanceof IGiKbGenItemByScopeIdxKey) {
			IGiKbGenItemByScopeIdxKey rhs = (IGiKbGenItemByScopeIdxKey)obj;
			if( getOptionalScopeDefId() != null ) {
				if( rhs.getOptionalScopeDefId() != null ) {
					if( ! getOptionalScopeDefId().equals( rhs.getOptionalScopeDefId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalScopeDefId() != null ) {
					return( false );
				}
			}
			return( true );
		}
		else if (obj instanceof IGiKbGenItemByGenDefIdxKey) {
			IGiKbGenItemByGenDefIdxKey rhs = (IGiKbGenItemByGenDefIdxKey)obj;
			if( getRequiredGenDefId() != rhs.getRequiredGenDefId() ) {
				return( false );
			}
			return( true );
		}
		else if (obj instanceof IGiKbGenItemByAltIdxKey) {
			IGiKbGenItemByAltIdxKey rhs = (IGiKbGenItemByAltIdxKey)obj;
			if( getRequiredName() != null ) {
				if( rhs.getRequiredName() != null ) {
					if( ! getRequiredName().equals( rhs.getRequiredName() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getRequiredName() != null ) {
					return( false );
				}
			}
			if( getRequiredToolSetId() != rhs.getRequiredToolSetId() ) {
				return( false );
			}
			if( getOptionalScopeDefId() != null ) {
				if( rhs.getOptionalScopeDefId() != null ) {
					if( ! getOptionalScopeDefId().equals( rhs.getOptionalScopeDefId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalScopeDefId() != null ) {
					return( false );
				}
			}
			if( getRequiredGenDefId() != rhs.getRequiredGenDefId() ) {
				return( false );
			}
			return( true );
		}
		else if (obj instanceof IGiKbGenItemByGelExecIdxKey) {
			IGiKbGenItemByGelExecIdxKey rhs = (IGiKbGenItemByGelExecIdxKey)obj;
			if( getOptionalGelExecutableTenantId() != null ) {
				if( rhs.getOptionalGelExecutableTenantId() != null ) {
					if( ! getOptionalGelExecutableTenantId().equals( rhs.getOptionalGelExecutableTenantId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalGelExecutableTenantId() != null ) {
					return( false );
				}
			}
			if( getOptionalGelExecutableGelCacheId() != null ) {
				if( rhs.getOptionalGelExecutableGelCacheId() != null ) {
					if( ! getOptionalGelExecutableGelCacheId().equals( rhs.getOptionalGelExecutableGelCacheId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalGelExecutableGelCacheId() != null ) {
					return( false );
				}
			}
			if( getOptionalGelExecutableId() != null ) {
				if( rhs.getOptionalGelExecutableId() != null ) {
					if( ! getOptionalGelExecutableId().equals( rhs.getOptionalGelExecutableId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalGelExecutableId() != null ) {
					return( false );
				}
			}
			return( true );
		}
		else if (obj instanceof IGiKbGenItemByProbeIdxKey) {
			IGiKbGenItemByProbeIdxKey rhs = (IGiKbGenItemByProbeIdxKey)obj;
			if( getOptionalProbeTenantId() != null ) {
				if( rhs.getOptionalProbeTenantId() != null ) {
					if( ! getOptionalProbeTenantId().equals( rhs.getOptionalProbeTenantId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalProbeTenantId() != null ) {
					return( false );
				}
			}
			if( getOptionalProbeCartridgeId() != null ) {
				if( rhs.getOptionalProbeCartridgeId() != null ) {
					if( ! getOptionalProbeCartridgeId().equals( rhs.getOptionalProbeCartridgeId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalProbeCartridgeId() != null ) {
					return( false );
				}
			}
			if( getOptionalProbeGenItemId() != null ) {
				if( rhs.getOptionalProbeGenItemId() != null ) {
					if( ! getOptionalProbeGenItemId().equals( rhs.getOptionalProbeGenItemId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalProbeGenItemId() != null ) {
					return( false );
				}
			}
			return( true );
		}
		else {
			return( false );
		}
	}

	@Override
	public int hashCode() {
		int hashCode = getPKey().hashCode();
		hashCode = hashCode + (int)( getRequiredTenantId() );
		hashCode = hashCode + (int)( getRequiredCartridgeId() );
		hashCode = hashCode + (int)( getRequiredItemId() );
		hashCode = ( hashCode * 0x10000 ) + getRequiredRuleTypeId();
		if( getRequiredName() != null ) {
			hashCode = hashCode + getRequiredName().hashCode();
		}
		hashCode = ( hashCode * 0x10000 ) + getRequiredToolSetId();
		if( getOptionalScopeDefId() != null ) {
			hashCode = ( hashCode * 0x10000 ) + getOptionalScopeDefId();
		}
		else {
			hashCode = (hashCode * 0x10000 );
		}
		hashCode = ( hashCode * 0x10000 ) + getRequiredGenDefId();
		if( getOptionalGelExecutableTenantId() != null ) {
			hashCode = hashCode + getOptionalGelExecutableTenantId().hashCode();
		}
		if( getOptionalGelExecutableGelCacheId() != null ) {
			hashCode = hashCode + getOptionalGelExecutableGelCacheId().hashCode();
		}
		if( getOptionalGelExecutableId() != null ) {
			hashCode = hashCode + getOptionalGelExecutableId().hashCode();
		}
		if( getOptionalProbeTenantId() != null ) {
			hashCode = hashCode + getOptionalProbeTenantId().hashCode();
		}
		if( getOptionalProbeCartridgeId() != null ) {
			hashCode = hashCode + getOptionalProbeCartridgeId().hashCode();
		}
		if( getOptionalProbeGenItemId() != null ) {
			hashCode = hashCode + getOptionalProbeGenItemId().hashCode();
		}
		return( hashCode & 0x7fffffff );
	}

	@Override
	public int compareTo( Object obj ) {
		int cmp;
		if (obj == null) {
			return( 1 );
		}
		else if (obj instanceof IGiKbGenItem) {
			IGiKbGenItem rhs = (IGiKbGenItem)obj;
			if (getPKey() == null) {
				if (rhs.getPKey() != null) {
					return( -1 );
				}
			}
			else {
				if (rhs.getPKey() == null) {
					return( 1 );
				}
				else {
					cmp = getPKey().compareTo(rhs.getPKey());
					if (cmp != 0) {
						return( cmp );
					}
				}
			}
			if( getRequiredRuleTypeId() < rhs.getRequiredRuleTypeId() ) {
				return( -1 );
			}
			else if( getRequiredRuleTypeId() > rhs.getRequiredRuleTypeId() ) {
				return( 1 );
			}
			if (getRequiredName() != null) {
				if (rhs.getRequiredName() != null) {
					cmp = getRequiredName().compareTo( rhs.getRequiredName() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else if (rhs.getRequiredName() != null) {
				return( -1 );
			}
			if( getRequiredToolSetId() < rhs.getRequiredToolSetId() ) {
				return( -1 );
			}
			else if( getRequiredToolSetId() > rhs.getRequiredToolSetId() ) {
				return( 1 );
			}
			if( getOptionalScopeDefId() != null ) {
				Short lhsScopeDefId = getOptionalScopeDefId();
				if( rhs.getOptionalScopeDefId() != null ) {
					Short rhsScopeDefId = rhs.getOptionalScopeDefId();
					cmp = lhsScopeDefId.compareTo( rhsScopeDefId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalScopeDefId() != null ) {
					return( -1 );
				}
			}
			if( getRequiredGenDefId() < rhs.getRequiredGenDefId() ) {
				return( -1 );
			}
			else if( getRequiredGenDefId() > rhs.getRequiredGenDefId() ) {
				return( 1 );
			}
			if( getOptionalGelExecutableTenantId() != null ) {
				Long lhsGelExecutableTenantId = getOptionalGelExecutableTenantId();
				if( rhs.getOptionalGelExecutableTenantId() != null ) {
					Long rhsGelExecutableTenantId = rhs.getOptionalGelExecutableTenantId();
					cmp = lhsGelExecutableTenantId.compareTo( rhsGelExecutableTenantId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalGelExecutableTenantId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalGelExecutableGelCacheId() != null ) {
				Long lhsGelExecutableGelCacheId = getOptionalGelExecutableGelCacheId();
				if( rhs.getOptionalGelExecutableGelCacheId() != null ) {
					Long rhsGelExecutableGelCacheId = rhs.getOptionalGelExecutableGelCacheId();
					cmp = lhsGelExecutableGelCacheId.compareTo( rhsGelExecutableGelCacheId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalGelExecutableGelCacheId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalGelExecutableId() != null ) {
				Long lhsGelExecutableId = getOptionalGelExecutableId();
				if( rhs.getOptionalGelExecutableId() != null ) {
					Long rhsGelExecutableId = rhs.getOptionalGelExecutableId();
					cmp = lhsGelExecutableId.compareTo( rhsGelExecutableId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalGelExecutableId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalProbeTenantId() != null ) {
				Long lhsProbeTenantId = getOptionalProbeTenantId();
				if( rhs.getOptionalProbeTenantId() != null ) {
					Long rhsProbeTenantId = rhs.getOptionalProbeTenantId();
					cmp = lhsProbeTenantId.compareTo( rhsProbeTenantId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalProbeTenantId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalProbeCartridgeId() != null ) {
				Long lhsProbeCartridgeId = getOptionalProbeCartridgeId();
				if( rhs.getOptionalProbeCartridgeId() != null ) {
					Long rhsProbeCartridgeId = rhs.getOptionalProbeCartridgeId();
					cmp = lhsProbeCartridgeId.compareTo( rhsProbeCartridgeId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalProbeCartridgeId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalProbeGenItemId() != null ) {
				Long lhsProbeGenItemId = getOptionalProbeGenItemId();
				if( rhs.getOptionalProbeGenItemId() != null ) {
					Long rhsProbeGenItemId = rhs.getOptionalProbeGenItemId();
					cmp = lhsProbeGenItemId.compareTo( rhsProbeGenItemId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalProbeGenItemId() != null ) {
					return( -1 );
				}
			}
			return( 0 );
		}
		else if (obj instanceof IGiKbGenItemHPKey) {
			IGiKbGenItemHPKey rhs = (IGiKbGenItemHPKey)obj;
			if( getRequiredTenantId() < rhs.getRequiredTenantId() ) {
				return( -1 );
			}
			else if( getRequiredTenantId() > rhs.getRequiredTenantId() ) {
				return( 1 );
			}
			if( getRequiredCartridgeId() < rhs.getRequiredCartridgeId() ) {
				return( -1 );
			}
			else if( getRequiredCartridgeId() > rhs.getRequiredCartridgeId() ) {
				return( 1 );
			}
			if( getRequiredItemId() < rhs.getRequiredItemId() ) {
				return( -1 );
			}
			else if( getRequiredItemId() > rhs.getRequiredItemId() ) {
				return( 1 );
			}
			return( 0 );
		}
		else if( obj instanceof IGiKbGenItemH ) {
			IGiKbGenItemH rhs = (IGiKbGenItemH)obj;
			if( getRequiredTenantId() < rhs.getRequiredTenantId() ) {
				return( -1 );
			}
			else if( getRequiredTenantId() > rhs.getRequiredTenantId() ) {
				return( 1 );
			}
			if( getRequiredCartridgeId() < rhs.getRequiredCartridgeId() ) {
				return( -1 );
			}
			else if( getRequiredCartridgeId() > rhs.getRequiredCartridgeId() ) {
				return( 1 );
			}
			if( getRequiredItemId() < rhs.getRequiredItemId() ) {
				return( -1 );
			}
			else if( getRequiredItemId() > rhs.getRequiredItemId() ) {
				return( 1 );
			}
			if( getRequiredRuleTypeId() < rhs.getRequiredRuleTypeId() ) {
				return( -1 );
			}
			else if( getRequiredRuleTypeId() > rhs.getRequiredRuleTypeId() ) {
				return( 1 );
			}
			if (getRequiredName() != null) {
				if (rhs.getRequiredName() != null) {
					cmp = getRequiredName().compareTo( rhs.getRequiredName() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else if (rhs.getRequiredName() != null) {
				return( -1 );
			}
			if( getRequiredToolSetId() < rhs.getRequiredToolSetId() ) {
				return( -1 );
			}
			else if( getRequiredToolSetId() > rhs.getRequiredToolSetId() ) {
				return( 1 );
			}
			if( getOptionalScopeDefId() != null ) {
				Short lhsScopeDefId = getOptionalScopeDefId();
				if( rhs.getOptionalScopeDefId() != null ) {
					Short rhsScopeDefId = rhs.getOptionalScopeDefId();
					cmp = lhsScopeDefId.compareTo( rhsScopeDefId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalScopeDefId() != null ) {
					return( -1 );
				}
			}
			if( getRequiredGenDefId() < rhs.getRequiredGenDefId() ) {
				return( -1 );
			}
			else if( getRequiredGenDefId() > rhs.getRequiredGenDefId() ) {
				return( 1 );
			}
			if( getOptionalGelExecutableTenantId() != null ) {
				Long lhsGelExecutableTenantId = getOptionalGelExecutableTenantId();
				if( rhs.getOptionalGelExecutableTenantId() != null ) {
					Long rhsGelExecutableTenantId = rhs.getOptionalGelExecutableTenantId();
					cmp = lhsGelExecutableTenantId.compareTo( rhsGelExecutableTenantId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalGelExecutableTenantId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalGelExecutableGelCacheId() != null ) {
				Long lhsGelExecutableGelCacheId = getOptionalGelExecutableGelCacheId();
				if( rhs.getOptionalGelExecutableGelCacheId() != null ) {
					Long rhsGelExecutableGelCacheId = rhs.getOptionalGelExecutableGelCacheId();
					cmp = lhsGelExecutableGelCacheId.compareTo( rhsGelExecutableGelCacheId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalGelExecutableGelCacheId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalGelExecutableId() != null ) {
				Long lhsGelExecutableId = getOptionalGelExecutableId();
				if( rhs.getOptionalGelExecutableId() != null ) {
					Long rhsGelExecutableId = rhs.getOptionalGelExecutableId();
					cmp = lhsGelExecutableId.compareTo( rhsGelExecutableId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalGelExecutableId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalProbeTenantId() != null ) {
				Long lhsProbeTenantId = getOptionalProbeTenantId();
				if( rhs.getOptionalProbeTenantId() != null ) {
					Long rhsProbeTenantId = rhs.getOptionalProbeTenantId();
					cmp = lhsProbeTenantId.compareTo( rhsProbeTenantId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalProbeTenantId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalProbeCartridgeId() != null ) {
				Long lhsProbeCartridgeId = getOptionalProbeCartridgeId();
				if( rhs.getOptionalProbeCartridgeId() != null ) {
					Long rhsProbeCartridgeId = rhs.getOptionalProbeCartridgeId();
					cmp = lhsProbeCartridgeId.compareTo( rhsProbeCartridgeId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalProbeCartridgeId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalProbeGenItemId() != null ) {
				Long lhsProbeGenItemId = getOptionalProbeGenItemId();
				if( rhs.getOptionalProbeGenItemId() != null ) {
					Long rhsProbeGenItemId = rhs.getOptionalProbeGenItemId();
					cmp = lhsProbeGenItemId.compareTo( rhsProbeGenItemId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalProbeGenItemId() != null ) {
					return( -1 );
				}
			}
			return( 0 );
		}
		else if (obj instanceof IGiKbGenItemByTenantIdxKey) {
			IGiKbGenItemByTenantIdxKey rhs = (IGiKbGenItemByTenantIdxKey)obj;
			if( getRequiredTenantId() < rhs.getRequiredTenantId() ) {
				return( -1 );
			}
			else if( getRequiredTenantId() > rhs.getRequiredTenantId() ) {
				return( 1 );
			}
			return( 0 );
		}
		else if (obj instanceof IGiKbGenItemByCartIdxKey) {
			IGiKbGenItemByCartIdxKey rhs = (IGiKbGenItemByCartIdxKey)obj;
			if( getRequiredTenantId() < rhs.getRequiredTenantId() ) {
				return( -1 );
			}
			else if( getRequiredTenantId() > rhs.getRequiredTenantId() ) {
				return( 1 );
			}
			if( getRequiredCartridgeId() < rhs.getRequiredCartridgeId() ) {
				return( -1 );
			}
			else if( getRequiredCartridgeId() > rhs.getRequiredCartridgeId() ) {
				return( 1 );
			}
			return( 0 );
		}
		else if (obj instanceof IGiKbGenItemByRuleTypeIdxKey) {
			IGiKbGenItemByRuleTypeIdxKey rhs = (IGiKbGenItemByRuleTypeIdxKey)obj;
			if( getRequiredRuleTypeId() < rhs.getRequiredRuleTypeId() ) {
				return( -1 );
			}
			else if( getRequiredRuleTypeId() > rhs.getRequiredRuleTypeId() ) {
				return( 1 );
			}
			return( 0 );
		}
		else if (obj instanceof IGiKbGenItemByToolSetIdxKey) {
			IGiKbGenItemByToolSetIdxKey rhs = (IGiKbGenItemByToolSetIdxKey)obj;
			if( getRequiredToolSetId() < rhs.getRequiredToolSetId() ) {
				return( -1 );
			}
			else if( getRequiredToolSetId() > rhs.getRequiredToolSetId() ) {
				return( 1 );
			}
			return( 0 );
		}
		else if (obj instanceof IGiKbGenItemByScopeIdxKey) {
			IGiKbGenItemByScopeIdxKey rhs = (IGiKbGenItemByScopeIdxKey)obj;
			if( getOptionalScopeDefId() != null ) {
				Short lhsScopeDefId = getOptionalScopeDefId();
				if( rhs.getOptionalScopeDefId() != null ) {
					Short rhsScopeDefId = rhs.getOptionalScopeDefId();
					cmp = lhsScopeDefId.compareTo( rhsScopeDefId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalScopeDefId() != null ) {
					return( -1 );
				}
			}
			return( 0 );
		}
		else if (obj instanceof IGiKbGenItemByGenDefIdxKey) {
			IGiKbGenItemByGenDefIdxKey rhs = (IGiKbGenItemByGenDefIdxKey)obj;
			if( getRequiredGenDefId() < rhs.getRequiredGenDefId() ) {
				return( -1 );
			}
			else if( getRequiredGenDefId() > rhs.getRequiredGenDefId() ) {
				return( 1 );
			}
			return( 0 );
		}
		else if (obj instanceof IGiKbGenItemByAltIdxKey) {
			IGiKbGenItemByAltIdxKey rhs = (IGiKbGenItemByAltIdxKey)obj;
			if (getRequiredName() != null) {
				if (rhs.getRequiredName() != null) {
					cmp = getRequiredName().compareTo( rhs.getRequiredName() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else if (rhs.getRequiredName() != null) {
				return( -1 );
			}
			if( getRequiredToolSetId() < rhs.getRequiredToolSetId() ) {
				return( -1 );
			}
			else if( getRequiredToolSetId() > rhs.getRequiredToolSetId() ) {
				return( 1 );
			}
			if( getOptionalScopeDefId() != null ) {
				Short lhsScopeDefId = getOptionalScopeDefId();
				if( rhs.getOptionalScopeDefId() != null ) {
					Short rhsScopeDefId = rhs.getOptionalScopeDefId();
					cmp = lhsScopeDefId.compareTo( rhsScopeDefId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalScopeDefId() != null ) {
					return( -1 );
				}
			}
			if( getRequiredGenDefId() < rhs.getRequiredGenDefId() ) {
				return( -1 );
			}
			else if( getRequiredGenDefId() > rhs.getRequiredGenDefId() ) {
				return( 1 );
			}
			return( 0 );
		}
		else if (obj instanceof IGiKbGenItemByGelExecIdxKey) {
			IGiKbGenItemByGelExecIdxKey rhs = (IGiKbGenItemByGelExecIdxKey)obj;
			if( getOptionalGelExecutableTenantId() != null ) {
				Long lhsGelExecutableTenantId = getOptionalGelExecutableTenantId();
				if( rhs.getOptionalGelExecutableTenantId() != null ) {
					Long rhsGelExecutableTenantId = rhs.getOptionalGelExecutableTenantId();
					cmp = lhsGelExecutableTenantId.compareTo( rhsGelExecutableTenantId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalGelExecutableTenantId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalGelExecutableGelCacheId() != null ) {
				Long lhsGelExecutableGelCacheId = getOptionalGelExecutableGelCacheId();
				if( rhs.getOptionalGelExecutableGelCacheId() != null ) {
					Long rhsGelExecutableGelCacheId = rhs.getOptionalGelExecutableGelCacheId();
					cmp = lhsGelExecutableGelCacheId.compareTo( rhsGelExecutableGelCacheId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalGelExecutableGelCacheId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalGelExecutableId() != null ) {
				Long lhsGelExecutableId = getOptionalGelExecutableId();
				if( rhs.getOptionalGelExecutableId() != null ) {
					Long rhsGelExecutableId = rhs.getOptionalGelExecutableId();
					cmp = lhsGelExecutableId.compareTo( rhsGelExecutableId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalGelExecutableId() != null ) {
					return( -1 );
				}
			}
			return( 0 );
		}
		else if (obj instanceof IGiKbGenItemByProbeIdxKey) {
			IGiKbGenItemByProbeIdxKey rhs = (IGiKbGenItemByProbeIdxKey)obj;
			if( getOptionalProbeTenantId() != null ) {
				Long lhsProbeTenantId = getOptionalProbeTenantId();
				if( rhs.getOptionalProbeTenantId() != null ) {
					Long rhsProbeTenantId = rhs.getOptionalProbeTenantId();
					cmp = lhsProbeTenantId.compareTo( rhsProbeTenantId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalProbeTenantId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalProbeCartridgeId() != null ) {
				Long lhsProbeCartridgeId = getOptionalProbeCartridgeId();
				if( rhs.getOptionalProbeCartridgeId() != null ) {
					Long rhsProbeCartridgeId = rhs.getOptionalProbeCartridgeId();
					cmp = lhsProbeCartridgeId.compareTo( rhsProbeCartridgeId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalProbeCartridgeId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalProbeGenItemId() != null ) {
				Long lhsProbeGenItemId = getOptionalProbeGenItemId();
				if( rhs.getOptionalProbeGenItemId() != null ) {
					Long rhsProbeGenItemId = rhs.getOptionalProbeGenItemId();
					cmp = lhsProbeGenItemId.compareTo( rhsProbeGenItemId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalProbeGenItemId() != null ) {
					return( -1 );
				}
			}
			return( 0 );
		}
		else {
			throw new CFUnsupportedClassException( getClass(),
				"compareTo",
				"obj",
				obj,
				null );
		}
	}

	@Override
	public void set( IGiKbGenItem src ) {
		setGenItem( src );
	}

	@Override
	public void setGenItem( IGiKbGenItem src ) {
		setRequiredOwnerTenant(src.getRequiredOwnerTenant());
		setRequiredContainerCartridge(src.getRequiredContainerCartridge());
		setRequiredTenantId(src.getRequiredTenantId());
		setRequiredCartridgeId(src.getRequiredCartridgeId());
		setRequiredItemId(src.getRequiredItemId());
		setRequiredRevision( src.getRequiredRevision() );
		setRequiredLookupRuleType(src.getRequiredLookupRuleType());
		setRequiredLookupToolSet(src.getRequiredLookupToolSet());
		setOptionalLookupScopeDef(src.getOptionalLookupScopeDef());
		setRequiredLookupGenDef(src.getRequiredLookupGenDef());
		setOptionalLookupProbe(src.getOptionalLookupProbe());
		setRequiredRuleTypeId(src.getRequiredRuleTypeId());
		setRequiredName(src.getRequiredName());
		setRequiredToolSetId(src.getRequiredToolSetId());
		setOptionalScopeDefId(src.getOptionalScopeDefId());
		setRequiredGenDefId(src.getRequiredGenDefId());
		setOptionalGelExecutableTenantId(src.getOptionalGelExecutableTenantId());
		setOptionalGelExecutableGelCacheId(src.getOptionalGelExecutableGelCacheId());
		setOptionalGelExecutableId(src.getOptionalGelExecutableId());
		setOptionalProbeTenantId(src.getOptionalProbeTenantId());
		setOptionalProbeCartridgeId(src.getOptionalProbeCartridgeId());
		setOptionalProbeGenItemId(src.getOptionalProbeGenItemId());
	}

	@Override
	public void set( IGiKbGenItemH src ) {
		setGenItem( src );
	}

	@Override
	public void setGenItem( IGiKbGenItemH src ) {
		setRequiredOwnerTenant(src.getRequiredTenantId());
		setRequiredContainerCartridge(src.getRequiredTenantId(),
			src.getRequiredCartridgeId());
		setRequiredTenantId(src.getRequiredTenantId());
		setRequiredCartridgeId(src.getRequiredCartridgeId());
		setRequiredItemId(src.getRequiredItemId());
		setRequiredLookupRuleType(src.getRequiredRuleTypeId());
		setRequiredLookupToolSet(src.getRequiredToolSetId());
		setOptionalLookupScopeDef(src.getOptionalScopeDefId());
		setRequiredLookupGenDef(src.getRequiredGenDefId());
		setOptionalLookupProbe(src.getOptionalProbeTenantId(),
			src.getOptionalProbeCartridgeId(),
			src.getOptionalProbeGenItemId());
		setRequiredRuleTypeId(src.getRequiredRuleTypeId());
		setRequiredName(src.getRequiredName());
		setRequiredToolSetId(src.getRequiredToolSetId());
		setOptionalScopeDefId(src.getOptionalScopeDefId());
		setRequiredGenDefId(src.getRequiredGenDefId());
		setOptionalGelExecutableTenantId(src.getOptionalGelExecutableTenantId());
		setOptionalGelExecutableGelCacheId(src.getOptionalGelExecutableGelCacheId());
		setOptionalGelExecutableId(src.getOptionalGelExecutableId());
		setOptionalProbeTenantId(src.getOptionalProbeTenantId());
		setOptionalProbeCartridgeId(src.getOptionalProbeCartridgeId());
		setOptionalProbeGenItemId(src.getOptionalProbeGenItemId());
	}

	@Override
	public String getXmlAttrFragment() {
		String ret = pkey.getXmlAttrFragment() 
			+ " classCode=\"" + getClassCode() + "\""
			+ " RequiredRevision=\"" + Integer.toString( getRequiredRevision() ) + "\""
			+ " RequiredTenantId=" + "\"" + Long.toString( getRequiredTenantId() ) + "\""
			+ " RequiredCartridgeId=" + "\"" + Long.toString( getRequiredCartridgeId() ) + "\""
			+ " RequiredItemId=" + "\"" + Long.toString( getRequiredItemId() ) + "\""
			+ " RequiredRuleTypeId=" + "\"" + Short.toString( getRequiredRuleTypeId() ) + "\""
			+ " RequiredName=" + "\"" + StringEscapeUtils.escapeXml11( getRequiredName() ) + "\""
			+ " RequiredToolSetId=" + "\"" + Short.toString( getRequiredToolSetId() ) + "\""
			+ " OptionalScopeDefId=" + ( ( getOptionalScopeDefId() == null ) ? "null" : "\"" + getOptionalScopeDefId().toString() + "\"" )
			+ " RequiredGenDefId=" + "\"" + Short.toString( getRequiredGenDefId() ) + "\""
			+ " OptionalGelExecutableTenantId=" + ( ( getOptionalGelExecutableTenantId() == null ) ? "null" : "\"" + getOptionalGelExecutableTenantId().toString() + "\"" )
			+ " OptionalGelExecutableGelCacheId=" + ( ( getOptionalGelExecutableGelCacheId() == null ) ? "null" : "\"" + getOptionalGelExecutableGelCacheId().toString() + "\"" )
			+ " OptionalGelExecutableId=" + ( ( getOptionalGelExecutableId() == null ) ? "null" : "\"" + getOptionalGelExecutableId().toString() + "\"" )
			+ " OptionalProbeTenantId=" + ( ( getOptionalProbeTenantId() == null ) ? "null" : "\"" + getOptionalProbeTenantId().toString() + "\"" )
			+ " OptionalProbeCartridgeId=" + ( ( getOptionalProbeCartridgeId() == null ) ? "null" : "\"" + getOptionalProbeCartridgeId().toString() + "\"" )
			+ " OptionalProbeGenItemId=" + ( ( getOptionalProbeGenItemId() == null ) ? "null" : "\"" + getOptionalProbeGenItemId().toString() + "\"" );
		return( ret );
	}

	@Override
	public String toString() {
		String ret = "<GiKbJpaGenItem" + getXmlAttrFragment() + "/>";
		return( ret );
	}
}
