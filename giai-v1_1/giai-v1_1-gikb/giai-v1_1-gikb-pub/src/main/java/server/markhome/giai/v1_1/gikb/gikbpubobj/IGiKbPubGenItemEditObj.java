// Description: Java 25 Public Instance Edit Object interface for GiKb GenItem.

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

package server.markhome.giai.v1_1.gikb.gikbpubobj;

import java.math.*;
import java.sql.*;
import java.text.*;
import java.time.*;
import java.util.*;
import org.apache.commons.codec.binaryCFCore64;
import org.apache.commons.text.StringEscapeUtils;
import server.markhome.cf.*;
import server.markhome.cf.dbutil.*;
import org.apache.commons.text.StringEscapeUtils;

import server.markhome.giai.v1_1.gikb.gikbpub.*;

public interface IGiKbPubGenItemEditObj
	extends IGiKbPubGenItemObj
{
	/*
	 *	Get the original for this edition as the base type for the class hierarchy.
	 *
	 *	@return The original, non-modifiable instance as a base IGiKbPubGenItemObj.
	 */
	IGiKbPubGenItemObj getOrig();

	/*
	 *	Get the original for this edition cast as the specified type.
	 *
	 *	@return The original, non-modifiable instance cast to a IGiKbPubGenItemObj.
	 */
	IGiKbPubGenItemObj getOrigAsGenItem();

	/*
	 *	create() may return a different instance than the
	 *	one used to invoke the operation.  All future references
	 *	should be to the returned instance, not the original
	 *	invoker.  You should lose all references to the original
	 *	invoker.
	 *
	 *	@return The created instance.
	 */
	IGiKbPubGenItemObj create();

	/*
	 *	Update the instance.
	 */
	IGiKbPubGenItemEditObj update();

	/*
	 *	Delete the instance.
	 */
	IGiKbPubGenItemEditObj deleteInstance();

	/**
	 *	Get the IGiKbPubTenantObj instance referenced by the Tenant key.
	 *
	 *	@return	The IGiKbPubTenantObj instance referenced by the Tenant key.
	 */
	IGiKbPubTenantObj getRequiredOwnerTenant();

	/**
	 *	Get the required IGiKbPubTenantObj instance referenced by the Tenant key.
	 *
	 *	@return	The required IGiKbPubTenantObj instance referenced by the Tenant key.
	 */
	IGiKbPubTenantObj getRequiredOwnerTenant( boolean forceRead );

	/**
	 *	Set the IGiKbPubTenantObj instance referenced by the Tenant key.
	 *
	 *	@param	value	the IGiKbPubTenantObj instance to be referenced by the Tenant key.
	 */
	void setRequiredOwnerTenant( IGiKbPubTenantObj value );

	/**
	 *	Get the IGiKbPubRuleCartObj instance referenced by the Cartridge key.
	 *
	 *	@return	The IGiKbPubRuleCartObj instance referenced by the Cartridge key.
	 */
	IGiKbPubRuleCartObj getRequiredContainerCartridge();

	/**
	 *	Get the required IGiKbPubRuleCartObj instance referenced by the Cartridge key.
	 *
	 *	@return	The required IGiKbPubRuleCartObj instance referenced by the Cartridge key.
	 */
	IGiKbPubRuleCartObj getRequiredContainerCartridge( boolean forceRead );

	/**
	 *	Set the IGiKbPubRuleCartObj instance referenced by the Cartridge key.
	 *
	 *	@param	value	the IGiKbPubRuleCartObj instance to be referenced by the Cartridge key.
	 */
	void setRequiredContainerCartridge( IGiKbPubRuleCartObj value );

	/**
	 *	Get the IGiKbPubRuleTypeObj instance referenced by the RuleType key.
	 *
	 *	@return	The IGiKbPubRuleTypeObj instance referenced by the RuleType key.
	 */
	IGiKbPubRuleTypeObj getRequiredLookupRuleType();

	/**
	 *	Get the required IGiKbPubRuleTypeObj instance referenced by the RuleType key.
	 *
	 *	@return	The required IGiKbPubRuleTypeObj instance referenced by the RuleType key.
	 */
	IGiKbPubRuleTypeObj getRequiredLookupRuleType( boolean forceRead );

	/**
	 *	Set the IGiKbPubRuleTypeObj instance referenced by the RuleType key.
	 *
	 *	@param	value	the IGiKbPubRuleTypeObj instance to be referenced by the RuleType key.
	 */
	void setRequiredLookupRuleType( IGiKbPubRuleTypeObj value );

	/**
	 *	Get the IGiKbPubToolSetObj instance referenced by the ToolSet key.
	 *
	 *	@return	The IGiKbPubToolSetObj instance referenced by the ToolSet key.
	 */
	IGiKbPubToolSetObj getRequiredLookupToolSet();

	/**
	 *	Get the required IGiKbPubToolSetObj instance referenced by the ToolSet key.
	 *
	 *	@return	The required IGiKbPubToolSetObj instance referenced by the ToolSet key.
	 */
	IGiKbPubToolSetObj getRequiredLookupToolSet( boolean forceRead );

	/**
	 *	Set the IGiKbPubToolSetObj instance referenced by the ToolSet key.
	 *
	 *	@param	value	the IGiKbPubToolSetObj instance to be referenced by the ToolSet key.
	 */
	void setRequiredLookupToolSet( IGiKbPubToolSetObj value );

	/**
	 *	Get the IGiKbPubDefClassObj instance referenced by the ScopeDef key.
	 *
	 *	@return	The IGiKbPubDefClassObj instance referenced by the ScopeDef key.
	 */
	IGiKbPubDefClassObj getOptionalLookupScopeDef();

	/**
	 *	Get the optional IGiKbPubDefClassObj instance referenced by the ScopeDef key.
	 *
	 *	@return	The optional IGiKbPubDefClassObj instance referenced by the ScopeDef key.
	 */
	IGiKbPubDefClassObj getOptionalLookupScopeDef( boolean forceRead );

	/**
	 *	Set the IGiKbPubDefClassObj instance referenced by the ScopeDef key.
	 *
	 *	@param	value	the IGiKbPubDefClassObj instance to be referenced by the ScopeDef key.
	 */
	void setOptionalLookupScopeDef( IGiKbPubDefClassObj value );

	/**
	 *	Get the IGiKbPubDefClassObj instance referenced by the GenDef key.
	 *
	 *	@return	The IGiKbPubDefClassObj instance referenced by the GenDef key.
	 */
	IGiKbPubDefClassObj getRequiredLookupGenDef();

	/**
	 *	Get the required IGiKbPubDefClassObj instance referenced by the GenDef key.
	 *
	 *	@return	The required IGiKbPubDefClassObj instance referenced by the GenDef key.
	 */
	IGiKbPubDefClassObj getRequiredLookupGenDef( boolean forceRead );

	/**
	 *	Set the IGiKbPubDefClassObj instance referenced by the GenDef key.
	 *
	 *	@param	value	the IGiKbPubDefClassObj instance to be referenced by the GenDef key.
	 */
	void setRequiredLookupGenDef( IGiKbPubDefClassObj value );

	/**
	 *	Get the IGiKbPubGelExecutableObj instance referenced by the GelExec key.
	 *
	 *	@return	The IGiKbPubGelExecutableObj instance referenced by the GelExec key.
	 */
	IGiKbPubGelExecutableObj getOptionalComponentsGelExec();

	/**
	 *	Get the optional IGiKbPubGelExecutableObj instance referenced by the GelExec key.
	 *
	 *	@return	The optional IGiKbPubGelExecutableObj instance referenced by the GelExec key.
	 */
	IGiKbPubGelExecutableObj getOptionalComponentsGelExec( boolean forceRead );

	/**
	 *	Get the IGiKbPubGenItemObj instance referenced by the Probe key.
	 *
	 *	@return	The IGiKbPubGenItemObj instance referenced by the Probe key.
	 */
	IGiKbPubGenItemObj getOptionalLookupProbe();

	/**
	 *	Get the optional IGiKbPubGenItemObj instance referenced by the Probe key.
	 *
	 *	@return	The optional IGiKbPubGenItemObj instance referenced by the Probe key.
	 */
	IGiKbPubGenItemObj getOptionalLookupProbe( boolean forceRead );

	/**
	 *	Set the IGiKbPubGenItemObj instance referenced by the Probe key.
	 *
	 *	@param	value	the IGiKbPubGenItemObj instance to be referenced by the Probe key.
	 */
	void setOptionalLookupProbe( IGiKbPubGenItemObj value );

	/**
	 *	Get the required long attribute TenantId.
	 *
	 *	@return	The required long attribute TenantId.
	 */
	long getRequiredTenantId();

	/**
	 *	Get the required long attribute CartridgeId.
	 *
	 *	@return	The required long attribute CartridgeId.
	 */
	long getRequiredCartridgeId();

	/**
	 *	Get the required long attribute ItemId.
	 *
	 *	@return	The required long attribute ItemId.
	 */
	long getRequiredItemId();

	/**
	 *	Set the required long attribute ItemId.
	 *
	 *	@param value The required long attribute ItemId value to be applied.
	 */
	void setRequiredItemId(long value);

	/**
	 *	Get the required short attribute RuleTypeId.
	 *
	 *	@return	The required short attribute RuleTypeId.
	 */
	short getRequiredRuleTypeId();

	/**
	 *	Get the required String attribute Name.
	 *
	 *	@return	The required String attribute Name.
	 */
	String getRequiredName();

	/**
	 *	Set the required String attribute Name.
	 *
	 *	@param value The required String attribute Name value to be applied.
	 */
	void setRequiredName(String value);

	/**
	 *	Get the required short attribute ToolSetId.
	 *
	 *	@return	The required short attribute ToolSetId.
	 */
	short getRequiredToolSetId();

	/**
	 *	Get the optional Short attribute ScopeDefId.
	 *
	 *	@return	The optional Short attribute ScopeDefId.
	 */
	Short getOptionalScopeDefId();

	/**
	 *	Get the required short attribute GenDefId.
	 *
	 *	@return	The required short attribute GenDefId.
	 */
	short getRequiredGenDefId();

	/**
	 *	Get the optional Long attribute GelExecutableTenantId.
	 *
	 *	@return	The optional Long attribute GelExecutableTenantId.
	 */
	Long getOptionalGelExecutableTenantId();

	/**
	 *	Set the optional Long attribute GelExecutableTenantId.
	 *
	 *	@param value The optional Long attribute GelExecutableTenantId value to be applied.
	 */
	void setOptionalGelExecutableTenantId(Long value);

	/**
	 *	Get the optional Long attribute GelExecutableGelCacheId.
	 *
	 *	@return	The optional Long attribute GelExecutableGelCacheId.
	 */
	Long getOptionalGelExecutableGelCacheId();

	/**
	 *	Set the optional Long attribute GelExecutableGelCacheId.
	 *
	 *	@param value The optional Long attribute GelExecutableGelCacheId value to be applied.
	 */
	void setOptionalGelExecutableGelCacheId(Long value);

	/**
	 *	Get the optional Long attribute GelExecutableId.
	 *
	 *	@return	The optional Long attribute GelExecutableId.
	 */
	Long getOptionalGelExecutableId();

	/**
	 *	Set the optional Long attribute GelExecutableId.
	 *
	 *	@param value The optional Long attribute GelExecutableId value to be applied.
	 */
	void setOptionalGelExecutableId(Long value);

	/**
	 *	Get the optional Long attribute ProbeTenantId.
	 *
	 *	@return	The optional Long attribute ProbeTenantId.
	 */
	Long getOptionalProbeTenantId();

	/**
	 *	Get the optional Long attribute ProbeCartridgeId.
	 *
	 *	@return	The optional Long attribute ProbeCartridgeId.
	 */
	Long getOptionalProbeCartridgeId();

	/**
	 *	Get the optional Long attribute ProbeGenItemId.
	 *
	 *	@return	The optional Long attribute ProbeGenItemId.
	 */
	Long getOptionalProbeGenItemId();

	public void copyRecToOrig();
	public void copyOrigToRec();

}
