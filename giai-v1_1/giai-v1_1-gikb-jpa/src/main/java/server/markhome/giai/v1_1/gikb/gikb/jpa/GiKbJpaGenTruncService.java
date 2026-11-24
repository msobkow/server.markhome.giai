// Description: Java 25 Spring JPA Service for GenTrunc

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
 *	Service for the GiKbGenTrunc entities defined in server.markhome.giai.v1_1.gikb.gikb.jpa
 *	using the GiKbGenTruncRepository to access them.
 */
@Service("gikb11JpaGenTruncService")
public class GiKbJpaGenTruncService {

	@Autowired
	@Qualifier("gikb11EntityManagerFactory")
	private LocalContainerEntityManagerFactoryBean gikb11EntityManagerFactory;

	@Autowired
	private GiKbJpaGenTruncRepository gikb11GenTruncRepository;

	/**
	 *	Create an entity, generating any database keys required along the way.
	 *
	 *		@param	data	The entity to be instantiated; must be a specific instance of GiKbJpaGenTrunc, not a subclass.
	 *
	 *		@return The updated/created entity.
	 */
	@Transactional(propagation = Propagation.REQUIRED,rollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaGenTrunc create(GiKbJpaGenTrunc data) {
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
		if( data.getRequiredTruncateAt() < IGiKbGenTrunc.TRUNCATEAT_MIN_VALUE ) {
			throw new CFArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"getRequiredTruncateAt()",
				data.getRequiredTruncateAt(),
				IGiKbGenTrunc.TRUNCATEAT_MIN_VALUE );
		}
		if( data.getRequiredTruncateAt() > IGiKbGenTrunc.TRUNCATEAT_MAX_VALUE ) {
			throw new CFArgumentOverflowException( getClass(),
				S_ProcName,
				0,
				"getRequiredTruncateAt()",
				data.getRequiredTruncateAt(),
				IGiKbGenTrunc.TRUNCATEAT_MAX_VALUE );
		}
		try {
			if(data.getPKey() != null && gikb11GenTruncRepository.existsById((GiKbJpaGenItemPKey)data.getPKey())) {
				return( (GiKbJpaGenTrunc)(gikb11GenTruncRepository.findById((GiKbJpaGenItemPKey)(data.getPKey())).get()));
			}
			if (data.getRequiredRevision() <= 0) {
				data.setRequiredRevision(1);
			}
			return gikb11GenTruncRepository.save(data);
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
	public GiKbJpaGenTrunc update(GiKbJpaGenTrunc data) {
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
		if( data.getRequiredTruncateAt() < IGiKbGenTrunc.TRUNCATEAT_MIN_VALUE ) {
			throw new CFArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"getRequiredTruncateAt()",
				data.getRequiredTruncateAt(),
				IGiKbGenTrunc.TRUNCATEAT_MIN_VALUE );
		}
		if( data.getRequiredTruncateAt() > IGiKbGenTrunc.TRUNCATEAT_MAX_VALUE ) {
			throw new CFArgumentOverflowException( getClass(),
				S_ProcName,
				0,
				"getRequiredTruncateAt()",
				data.getRequiredTruncateAt(),
				IGiKbGenTrunc.TRUNCATEAT_MAX_VALUE );
		}
		// Ensure the entity exists and that the revision matches
		GiKbJpaGenTrunc existing = gikb11GenTruncRepository.findById((GiKbJpaGenItemPKey)(data.getPKey()))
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
		// Apply superior data relationships of GiKbGenTrunc to existing object
		// Apply data columns of GiKbGenTrunc to existing object
		existing.setRequiredTruncateAt(data.getRequiredTruncateAt());
		// Save the changes we've made
		return gikb11GenTruncRepository.save(existing);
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
	public GiKbJpaGenTrunc find(@Param("tenantId") long requiredTenantId,
		@Param("cartridgeId") long requiredCartridgeId,
		@Param("itemId") long requiredItemId) {
		return( gikb11GenTruncRepository.get(requiredTenantId,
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
	public GiKbJpaGenTrunc find(IGiKbGenItemPKey key) {
		return( gikb11GenTruncRepository.get(key.getRequiredTenantId(), key.getRequiredCartridgeId(), key.getRequiredItemId()));
	}

	/**
	 *	Retrieve all entities from the repository
	 *
	 *		@return The list of retrieved entities, which may be empty
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaGenTrunc> findAll() {
		return( gikb11GenTruncRepository.findAll() );
	}

	// GiKbGenItem specified index finders

	/**
	 *	Find zero or more entities into a List using the columns of the IGiKbGenItemByTenantIdxKey as arguments.
	 *
	 *		@param requiredTenantId
	 *
	 *		@return List&lt;GiKbJpaGenTrunc&gt; of the found entities, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaGenTrunc> findByTenantIdx(@Param("tenantId") long requiredTenantId) {
		return( gikb11GenTruncRepository.findByTenantIdx(requiredTenantId));
	}

	/**
	 *	IGiKbGenItemByTenantIdxKey entity list finder convenience method for object-cored access.
	 *
	 *		@param key The IGiKbGenItemByTenantIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaGenTrunc> findByTenantIdx(IGiKbGenItemByTenantIdxKey key) {
		return( gikb11GenTruncRepository.findByTenantIdx(key.getRequiredTenantId()));
	}

	/**
	 *	Find zero or more entities into a List using the columns of the IGiKbGenItemByCartIdxKey as arguments.
	 *
	 *		@param requiredTenantId
	 *		@param requiredCartridgeId
	 *
	 *		@return List&lt;GiKbJpaGenTrunc&gt; of the found entities, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaGenTrunc> findByCartIdx(@Param("tenantId") long requiredTenantId,
		@Param("cartridgeId") long requiredCartridgeId) {
		return( gikb11GenTruncRepository.findByCartIdx(requiredTenantId,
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
	public List<GiKbJpaGenTrunc> findByCartIdx(IGiKbGenItemByCartIdxKey key) {
		return( gikb11GenTruncRepository.findByCartIdx(key.getRequiredTenantId(), key.getRequiredCartridgeId()));
	}

	/**
	 *	Find zero or more entities into a List using the columns of the IGiKbGenItemByRuleTypeIdxKey as arguments.
	 *
	 *		@param requiredRuleTypeId
	 *
	 *		@return List&lt;GiKbJpaGenTrunc&gt; of the found entities, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaGenTrunc> findByRuleTypeIdx(@Param("ruleTypeId") short requiredRuleTypeId) {
		return( gikb11GenTruncRepository.findByRuleTypeIdx(requiredRuleTypeId));
	}

	/**
	 *	IGiKbGenItemByRuleTypeIdxKey entity list finder convenience method for object-cored access.
	 *
	 *		@param key The IGiKbGenItemByRuleTypeIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaGenTrunc> findByRuleTypeIdx(IGiKbGenItemByRuleTypeIdxKey key) {
		return( gikb11GenTruncRepository.findByRuleTypeIdx(key.getRequiredRuleTypeId()));
	}

	/**
	 *	Find zero or more entities into a List using the columns of the IGiKbGenItemByToolSetIdxKey as arguments.
	 *
	 *		@param requiredToolSetId
	 *
	 *		@return List&lt;GiKbJpaGenTrunc&gt; of the found entities, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaGenTrunc> findByToolSetIdx(@Param("toolSetId") short requiredToolSetId) {
		return( gikb11GenTruncRepository.findByToolSetIdx(requiredToolSetId));
	}

	/**
	 *	IGiKbGenItemByToolSetIdxKey entity list finder convenience method for object-cored access.
	 *
	 *		@param key The IGiKbGenItemByToolSetIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaGenTrunc> findByToolSetIdx(IGiKbGenItemByToolSetIdxKey key) {
		return( gikb11GenTruncRepository.findByToolSetIdx(key.getRequiredToolSetId()));
	}

	/**
	 *	Find zero or more entities into a List using the columns of the IGiKbGenItemByScopeIdxKey as arguments.
	 *
	 *		@param optionalScopeDefId
	 *
	 *		@return List&lt;GiKbJpaGenTrunc&gt; of the found entities, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaGenTrunc> findByScopeIdx(@Param("scopeDefId") Short optionalScopeDefId) {
		return( gikb11GenTruncRepository.findByScopeIdx(optionalScopeDefId));
	}

	/**
	 *	IGiKbGenItemByScopeIdxKey entity list finder convenience method for object-cored access.
	 *
	 *		@param key The IGiKbGenItemByScopeIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaGenTrunc> findByScopeIdx(IGiKbGenItemByScopeIdxKey key) {
		return( gikb11GenTruncRepository.findByScopeIdx(key.getOptionalScopeDefId()));
	}

	/**
	 *	Find zero or more entities into a List using the columns of the IGiKbGenItemByGenDefIdxKey as arguments.
	 *
	 *		@param requiredGenDefId
	 *
	 *		@return List&lt;GiKbJpaGenTrunc&gt; of the found entities, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaGenTrunc> findByGenDefIdx(@Param("genDefId") short requiredGenDefId) {
		return( gikb11GenTruncRepository.findByGenDefIdx(requiredGenDefId));
	}

	/**
	 *	IGiKbGenItemByGenDefIdxKey entity list finder convenience method for object-cored access.
	 *
	 *		@param key The IGiKbGenItemByGenDefIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaGenTrunc> findByGenDefIdx(IGiKbGenItemByGenDefIdxKey key) {
		return( gikb11GenTruncRepository.findByGenDefIdx(key.getRequiredGenDefId()));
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
	public GiKbJpaGenTrunc findByAltIdx(@Param("name") String requiredName,
		@Param("toolSetId") short requiredToolSetId,
		@Param("scopeDefId") Short optionalScopeDefId,
		@Param("genDefId") short requiredGenDefId) {
		return( gikb11GenTruncRepository.findByAltIdx(requiredName,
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
	public GiKbJpaGenTrunc findByAltIdx(IGiKbGenItemByAltIdxKey key) {
		return( gikb11GenTruncRepository.findByAltIdx(key.getRequiredName(), key.getRequiredToolSetId(), key.getOptionalScopeDefId(), key.getRequiredGenDefId()));
	}

	/**
	 *	Find zero or more entities into a List using the columns of the IGiKbGenItemByGelExecIdxKey as arguments.
	 *
	 *		@param optionalGelExecutableTenantId
	 *		@param optionalGelExecutableGelCacheId
	 *		@param optionalGelExecutableId
	 *
	 *		@return List&lt;GiKbJpaGenTrunc&gt; of the found entities, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaGenTrunc> findByGelExecIdx(@Param("gelExecutableTenantId") Long optionalGelExecutableTenantId,
		@Param("gelExecutableGelCacheId") Long optionalGelExecutableGelCacheId,
		@Param("gelExecutableId") Long optionalGelExecutableId) {
		return( gikb11GenTruncRepository.findByGelExecIdx(optionalGelExecutableTenantId,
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
	public List<GiKbJpaGenTrunc> findByGelExecIdx(IGiKbGenItemByGelExecIdxKey key) {
		return( gikb11GenTruncRepository.findByGelExecIdx(key.getOptionalGelExecutableTenantId(), key.getOptionalGelExecutableGelCacheId(), key.getOptionalGelExecutableId()));
	}

	/**
	 *	Find zero or more entities into a List using the columns of the IGiKbGenItemByProbeIdxKey as arguments.
	 *
	 *		@param optionalProbeTenantId
	 *		@param optionalProbeCartridgeId
	 *		@param optionalProbeGenItemId
	 *
	 *		@return List&lt;GiKbJpaGenTrunc&gt; of the found entities, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaGenTrunc> findByProbeIdx(@Param("probeTenantId") Long optionalProbeTenantId,
		@Param("probeCartridgeId") Long optionalProbeCartridgeId,
		@Param("probeGenItemId") Long optionalProbeGenItemId) {
		return( gikb11GenTruncRepository.findByProbeIdx(optionalProbeTenantId,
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
	public List<GiKbJpaGenTrunc> findByProbeIdx(IGiKbGenItemByProbeIdxKey key) {
		return( gikb11GenTruncRepository.findByProbeIdx(key.getOptionalProbeTenantId(), key.getOptionalProbeCartridgeId(), key.getOptionalProbeGenItemId()));
	}

	// GiKbGenRule specified index finders

	/**
	 *	Find zero or more entities into a List using the columns of the IGiKbGenRuleByBodyIdxKey as arguments.
	 *
	 *		@param optionalBodyTenantId
	 *		@param optionalBodyGelCacheId
	 *		@param optionalBodyGelId
	 *
	 *		@return List&lt;GiKbJpaGenTrunc&gt; of the found entities, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaGenTrunc> findByBodyIdx(@Param("bodyTenantId") Long optionalBodyTenantId,
		@Param("bodyGelCacheId") Long optionalBodyGelCacheId,
		@Param("bodyGelId") Long optionalBodyGelId) {
		return( gikb11GenTruncRepository.findByBodyIdx(optionalBodyTenantId,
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
	public List<GiKbJpaGenTrunc> findByBodyIdx(IGiKbGenRuleByBodyIdxKey key) {
		return( gikb11GenTruncRepository.findByBodyIdx(key.getOptionalBodyTenantId(), key.getOptionalBodyGelCacheId(), key.getOptionalBodyGelId()));
	}

	// GiKbGenTrunc specified index finders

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
	public GiKbJpaGenTrunc lockByItemIdIdx(@Param("tenantId") long requiredTenantId,
		@Param("cartridgeId") long requiredCartridgeId,
		@Param("itemId") long requiredItemId) {
		return( gikb11GenTruncRepository.lockByItemIdIdx(requiredTenantId,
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
	public GiKbJpaGenTrunc lockByItemIdIdx(IGiKbGenItemPKey key) {
		return( gikb11GenTruncRepository.lockByItemIdIdx(key.getRequiredTenantId(), key.getRequiredCartridgeId(), key.getRequiredItemId()));
	}

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredTenantId
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaGenTrunc> lockByTenantIdx(@Param("tenantId") long requiredTenantId) {
		return( gikb11GenTruncRepository.lockByTenantIdx(requiredTenantId));
	}

	/**
	 *	IGiKbGenItemByTenantIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaGenTrunc> lockByTenantIdx(IGiKbGenItemByTenantIdxKey key) {
		return( gikb11GenTruncRepository.lockByTenantIdx(key.getRequiredTenantId()));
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
	public List<GiKbJpaGenTrunc> lockByCartIdx(@Param("tenantId") long requiredTenantId,
		@Param("cartridgeId") long requiredCartridgeId) {
		return( gikb11GenTruncRepository.lockByCartIdx(requiredTenantId,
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
	public List<GiKbJpaGenTrunc> lockByCartIdx(IGiKbGenItemByCartIdxKey key) {
		return( gikb11GenTruncRepository.lockByCartIdx(key.getRequiredTenantId(), key.getRequiredCartridgeId()));
	}

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredRuleTypeId
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaGenTrunc> lockByRuleTypeIdx(@Param("ruleTypeId") short requiredRuleTypeId) {
		return( gikb11GenTruncRepository.lockByRuleTypeIdx(requiredRuleTypeId));
	}

	/**
	 *	IGiKbGenItemByRuleTypeIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaGenTrunc> lockByRuleTypeIdx(IGiKbGenItemByRuleTypeIdxKey key) {
		return( gikb11GenTruncRepository.lockByRuleTypeIdx(key.getRequiredRuleTypeId()));
	}

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredToolSetId
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaGenTrunc> lockByToolSetIdx(@Param("toolSetId") short requiredToolSetId) {
		return( gikb11GenTruncRepository.lockByToolSetIdx(requiredToolSetId));
	}

	/**
	 *	IGiKbGenItemByToolSetIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaGenTrunc> lockByToolSetIdx(IGiKbGenItemByToolSetIdxKey key) {
		return( gikb11GenTruncRepository.lockByToolSetIdx(key.getRequiredToolSetId()));
	}

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param optionalScopeDefId
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaGenTrunc> lockByScopeIdx(@Param("scopeDefId") Short optionalScopeDefId) {
		return( gikb11GenTruncRepository.lockByScopeIdx(optionalScopeDefId));
	}

	/**
	 *	IGiKbGenItemByScopeIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaGenTrunc> lockByScopeIdx(IGiKbGenItemByScopeIdxKey key) {
		return( gikb11GenTruncRepository.lockByScopeIdx(key.getOptionalScopeDefId()));
	}

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredGenDefId
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaGenTrunc> lockByGenDefIdx(@Param("genDefId") short requiredGenDefId) {
		return( gikb11GenTruncRepository.lockByGenDefIdx(requiredGenDefId));
	}

	/**
	 *	IGiKbGenItemByGenDefIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaGenTrunc> lockByGenDefIdx(IGiKbGenItemByGenDefIdxKey key) {
		return( gikb11GenTruncRepository.lockByGenDefIdx(key.getRequiredGenDefId()));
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
	public GiKbJpaGenTrunc lockByAltIdx(@Param("name") String requiredName,
		@Param("toolSetId") short requiredToolSetId,
		@Param("scopeDefId") Short optionalScopeDefId,
		@Param("genDefId") short requiredGenDefId) {
		return( gikb11GenTruncRepository.lockByAltIdx(requiredName,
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
	public GiKbJpaGenTrunc lockByAltIdx(IGiKbGenItemByAltIdxKey key) {
		return( gikb11GenTruncRepository.lockByAltIdx(key.getRequiredName(), key.getRequiredToolSetId(), key.getOptionalScopeDefId(), key.getRequiredGenDefId()));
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
	public List<GiKbJpaGenTrunc> lockByGelExecIdx(@Param("gelExecutableTenantId") Long optionalGelExecutableTenantId,
		@Param("gelExecutableGelCacheId") Long optionalGelExecutableGelCacheId,
		@Param("gelExecutableId") Long optionalGelExecutableId) {
		return( gikb11GenTruncRepository.lockByGelExecIdx(optionalGelExecutableTenantId,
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
	public List<GiKbJpaGenTrunc> lockByGelExecIdx(IGiKbGenItemByGelExecIdxKey key) {
		return( gikb11GenTruncRepository.lockByGelExecIdx(key.getOptionalGelExecutableTenantId(), key.getOptionalGelExecutableGelCacheId(), key.getOptionalGelExecutableId()));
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
	public List<GiKbJpaGenTrunc> lockByProbeIdx(@Param("probeTenantId") Long optionalProbeTenantId,
		@Param("probeCartridgeId") Long optionalProbeCartridgeId,
		@Param("probeGenItemId") Long optionalProbeGenItemId) {
		return( gikb11GenTruncRepository.lockByProbeIdx(optionalProbeTenantId,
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
	public List<GiKbJpaGenTrunc> lockByProbeIdx(IGiKbGenItemByProbeIdxKey key) {
		return( gikb11GenTruncRepository.lockByProbeIdx(key.getOptionalProbeTenantId(), key.getOptionalProbeCartridgeId(), key.getOptionalProbeGenItemId()));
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
	public List<GiKbJpaGenTrunc> lockByBodyIdx(@Param("bodyTenantId") Long optionalBodyTenantId,
		@Param("bodyGelCacheId") Long optionalBodyGelCacheId,
		@Param("bodyGelId") Long optionalBodyGelId) {
		return( gikb11GenTruncRepository.lockByBodyIdx(optionalBodyTenantId,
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
	public List<GiKbJpaGenTrunc> lockByBodyIdx(IGiKbGenRuleByBodyIdxKey key) {
		return( gikb11GenTruncRepository.lockByBodyIdx(key.getOptionalBodyTenantId(), key.getOptionalBodyGelCacheId(), key.getOptionalBodyGelId()));
	}

	// GiKbGenTrunc specified lock-by-index methods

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
		gikb11GenTruncRepository.deleteByItemIdIdx(requiredTenantId,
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
		gikb11GenTruncRepository.deleteByItemIdIdx(key.getRequiredTenantId(), key.getRequiredCartridgeId(), key.getRequiredItemId());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredTenantId
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByTenantIdx(@Param("tenantId") long requiredTenantId) {
		gikb11GenTruncRepository.deleteByTenantIdx(requiredTenantId);
	}

	/**
	 *	IGiKbGenItemByTenantIdxKey based lock method for object-cored access.
	 *
	 *		@param key The IGiKbGenItemByTenantIdxKey of the entity to be locked.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByTenantIdx(IGiKbGenItemByTenantIdxKey key) {
		gikb11GenTruncRepository.deleteByTenantIdx(key.getRequiredTenantId());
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
		gikb11GenTruncRepository.deleteByCartIdx(requiredTenantId,
			requiredCartridgeId);
	}

	/**
	 *	IGiKbGenItemByCartIdxKey based lock method for object-cored access.
	 *
	 *		@param key The IGiKbGenItemByCartIdxKey of the entity to be locked.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByCartIdx(IGiKbGenItemByCartIdxKey key) {
		gikb11GenTruncRepository.deleteByCartIdx(key.getRequiredTenantId(), key.getRequiredCartridgeId());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredRuleTypeId
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByRuleTypeIdx(@Param("ruleTypeId") short requiredRuleTypeId) {
		gikb11GenTruncRepository.deleteByRuleTypeIdx(requiredRuleTypeId);
	}

	/**
	 *	IGiKbGenItemByRuleTypeIdxKey based lock method for object-cored access.
	 *
	 *		@param key The IGiKbGenItemByRuleTypeIdxKey of the entity to be locked.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByRuleTypeIdx(IGiKbGenItemByRuleTypeIdxKey key) {
		gikb11GenTruncRepository.deleteByRuleTypeIdx(key.getRequiredRuleTypeId());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredToolSetId
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByToolSetIdx(@Param("toolSetId") short requiredToolSetId) {
		gikb11GenTruncRepository.deleteByToolSetIdx(requiredToolSetId);
	}

	/**
	 *	IGiKbGenItemByToolSetIdxKey based lock method for object-cored access.
	 *
	 *		@param key The IGiKbGenItemByToolSetIdxKey of the entity to be locked.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByToolSetIdx(IGiKbGenItemByToolSetIdxKey key) {
		gikb11GenTruncRepository.deleteByToolSetIdx(key.getRequiredToolSetId());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param optionalScopeDefId
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByScopeIdx(@Param("scopeDefId") Short optionalScopeDefId) {
		gikb11GenTruncRepository.deleteByScopeIdx(optionalScopeDefId);
	}

	/**
	 *	IGiKbGenItemByScopeIdxKey based lock method for object-cored access.
	 *
	 *		@param key The IGiKbGenItemByScopeIdxKey of the entity to be locked.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByScopeIdx(IGiKbGenItemByScopeIdxKey key) {
		gikb11GenTruncRepository.deleteByScopeIdx(key.getOptionalScopeDefId());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredGenDefId
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByGenDefIdx(@Param("genDefId") short requiredGenDefId) {
		gikb11GenTruncRepository.deleteByGenDefIdx(requiredGenDefId);
	}

	/**
	 *	IGiKbGenItemByGenDefIdxKey based lock method for object-cored access.
	 *
	 *		@param key The IGiKbGenItemByGenDefIdxKey of the entity to be locked.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByGenDefIdx(IGiKbGenItemByGenDefIdxKey key) {
		gikb11GenTruncRepository.deleteByGenDefIdx(key.getRequiredGenDefId());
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
		gikb11GenTruncRepository.deleteByAltIdx(requiredName,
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
		gikb11GenTruncRepository.deleteByAltIdx(key.getRequiredName(), key.getRequiredToolSetId(), key.getOptionalScopeDefId(), key.getRequiredGenDefId());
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
		gikb11GenTruncRepository.deleteByGelExecIdx(optionalGelExecutableTenantId,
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
		gikb11GenTruncRepository.deleteByGelExecIdx(key.getOptionalGelExecutableTenantId(), key.getOptionalGelExecutableGelCacheId(), key.getOptionalGelExecutableId());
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
		gikb11GenTruncRepository.deleteByProbeIdx(optionalProbeTenantId,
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
		gikb11GenTruncRepository.deleteByProbeIdx(key.getOptionalProbeTenantId(), key.getOptionalProbeCartridgeId(), key.getOptionalProbeGenItemId());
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
		gikb11GenTruncRepository.deleteByBodyIdx(optionalBodyTenantId,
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
		gikb11GenTruncRepository.deleteByBodyIdx(key.getOptionalBodyTenantId(), key.getOptionalBodyGelCacheId(), key.getOptionalBodyGelId());
	}

	// GiKbGenTrunc specified delete-by-index methods

}
