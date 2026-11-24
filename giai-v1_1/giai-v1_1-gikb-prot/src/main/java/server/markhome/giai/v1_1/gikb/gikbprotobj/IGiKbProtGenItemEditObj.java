// Description: Java 25 Protected Instance Edit Object interface for GiKb GenItem.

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

package server.markhome.giai.v1_1.gikb.gikbprotobj;

import java.math.*;
import java.sql.*;
import java.text.*;
import java.time.*;
import java.util.*;
import org.apache.commons.codec.binaryCFCore64;
import org.apache.commons.text.StringEscapeUtils;
import server.markhome.cf.*;
import server.markhome.cf.dbutil.*;

import server.markhome.giai.v1_1.gikb.gikbpub.*;
import server.markhome.giai.v1_1.gikb.gikbprot.*;
import server.markhome.giai.v1_1.gikb.gikbpubobj.*;

public interface IGiKbProtGenItemEditObj
	extends IGiKbProtGenItemObj
{
	/*
	 *	Get the original for this edition as the base type for the class hierarchy.
	 *
	 *	@return The original, non-modifiable instance as a base IGiKbProtGenItemObj.
	 */
	IGiKbProtGenItemObj getOrig();

	/*
	 *	Get the original for this edition cast as the specified type.
	 *
	 *	@return The original, non-modifiable instance cast to a IGiKbProtGenItemObj.
	 */
	IGiKbProtGenItemObj getOrigAsGenItem();

	/*
	 *	create() may return a different instance than the
	 *	one used to invoke the operation.  All future references
	 *	should be to the returned instance, not the original
	 *	invoker.  You should lose all references to the original
	 *	invoker.
	 *
	 *	@return The created instance.
	 */
	IGiKbProtGenItemObj create();

	/*
	 *	Update the instance.
	 */
	IGiKbProtGenItemEditObj update();

	/*
	 *	Delete the instance.
	 */
	IGiKbProtGenItemEditObj deleteInstance();

	/**
	 *	Get the IGiKbProtTenantObj instance referenced by the Tenant key.
	 *
	 *	@return	The IGiKbProtTenantObj instance referenced by the Tenant key.
	 */
	IGiKbProtTenantObj getRequiredOwnerTenant();

	/**
	 *	Get the required IGiKbProtTenantObj instance referenced by the Tenant key.
	 *
	 *	@return	The required IGiKbProtTenantObj instance referenced by the Tenant key.
	 */
	IGiKbProtTenantObj getRequiredOwnerTenant( boolean forceRead );

	/**
	 *	Set the IGiKbProtTenantObj instance referenced by the Tenant key.
	 *
	 *	@param	value	the IGiKbProtTenantObj instance to be referenced by the Tenant key.
	 */
	void setRequiredOwnerTenant( IGiKbProtTenantObj value );

	/**
	 *	Get the IGiKbProtRuleCartObj instance referenced by the Cartridge key.
	 *
	 *	@return	The IGiKbProtRuleCartObj instance referenced by the Cartridge key.
	 */
	IGiKbProtRuleCartObj getRequiredContainerCartridge();

	/**
	 *	Get the required IGiKbProtRuleCartObj instance referenced by the Cartridge key.
	 *
	 *	@return	The required IGiKbProtRuleCartObj instance referenced by the Cartridge key.
	 */
	IGiKbProtRuleCartObj getRequiredContainerCartridge( boolean forceRead );

	/**
	 *	Set the IGiKbProtRuleCartObj instance referenced by the Cartridge key.
	 *
	 *	@param	value	the IGiKbProtRuleCartObj instance to be referenced by the Cartridge key.
	 */
	void setRequiredContainerCartridge( IGiKbProtRuleCartObj value );

	/**
	 *	Get the IGiKbProtRuleTypeObj instance referenced by the RuleType key.
	 *
	 *	@return	The IGiKbProtRuleTypeObj instance referenced by the RuleType key.
	 */
	IGiKbProtRuleTypeObj getRequiredLookupRuleType();

	/**
	 *	Get the required IGiKbProtRuleTypeObj instance referenced by the RuleType key.
	 *
	 *	@return	The required IGiKbProtRuleTypeObj instance referenced by the RuleType key.
	 */
	IGiKbProtRuleTypeObj getRequiredLookupRuleType( boolean forceRead );

	/**
	 *	Set the IGiKbProtRuleTypeObj instance referenced by the RuleType key.
	 *
	 *	@param	value	the IGiKbProtRuleTypeObj instance to be referenced by the RuleType key.
	 */
	void setRequiredLookupRuleType( IGiKbProtRuleTypeObj value );

	/**
	 *	Get the IGiKbProtToolSetObj instance referenced by the ToolSet key.
	 *
	 *	@return	The IGiKbProtToolSetObj instance referenced by the ToolSet key.
	 */
	IGiKbProtToolSetObj getRequiredLookupToolSet();

	/**
	 *	Get the required IGiKbProtToolSetObj instance referenced by the ToolSet key.
	 *
	 *	@return	The required IGiKbProtToolSetObj instance referenced by the ToolSet key.
	 */
	IGiKbProtToolSetObj getRequiredLookupToolSet( boolean forceRead );

	/**
	 *	Set the IGiKbProtToolSetObj instance referenced by the ToolSet key.
	 *
	 *	@param	value	the IGiKbProtToolSetObj instance to be referenced by the ToolSet key.
	 */
	void setRequiredLookupToolSet( IGiKbProtToolSetObj value );

	/**
	 *	Get the IGiKbProtDefClassObj instance referenced by the ScopeDef key.
	 *
	 *	@return	The IGiKbProtDefClassObj instance referenced by the ScopeDef key.
	 */
	IGiKbProtDefClassObj getOptionalLookupScopeDef();

	/**
	 *	Get the optional IGiKbProtDefClassObj instance referenced by the ScopeDef key.
	 *
	 *	@return	The optional IGiKbProtDefClassObj instance referenced by the ScopeDef key.
	 */
	IGiKbProtDefClassObj getOptionalLookupScopeDef( boolean forceRead );

	/**
	 *	Set the IGiKbProtDefClassObj instance referenced by the ScopeDef key.
	 *
	 *	@param	value	the IGiKbProtDefClassObj instance to be referenced by the ScopeDef key.
	 */
	void setOptionalLookupScopeDef( IGiKbProtDefClassObj value );

	/**
	 *	Get the IGiKbProtDefClassObj instance referenced by the GenDef key.
	 *
	 *	@return	The IGiKbProtDefClassObj instance referenced by the GenDef key.
	 */
	IGiKbProtDefClassObj getRequiredLookupGenDef();

	/**
	 *	Get the required IGiKbProtDefClassObj instance referenced by the GenDef key.
	 *
	 *	@return	The required IGiKbProtDefClassObj instance referenced by the GenDef key.
	 */
	IGiKbProtDefClassObj getRequiredLookupGenDef( boolean forceRead );

	/**
	 *	Set the IGiKbProtDefClassObj instance referenced by the GenDef key.
	 *
	 *	@param	value	the IGiKbProtDefClassObj instance to be referenced by the GenDef key.
	 */
	void setRequiredLookupGenDef( IGiKbProtDefClassObj value );

	/**
	 *	Get the IGiKbProtGelExecutableObj instance referenced by the GelExec key.
	 *
	 *	@return	The IGiKbProtGelExecutableObj instance referenced by the GelExec key.
	 */
	IGiKbProtGelExecutableObj getOptionalComponentsGelExec();

	/**
	 *	Get the optional IGiKbProtGelExecutableObj instance referenced by the GelExec key.
	 *
	 *	@return	The optional IGiKbProtGelExecutableObj instance referenced by the GelExec key.
	 */
	IGiKbProtGelExecutableObj getOptionalComponentsGelExec( boolean forceRead );

	/**
	 *	Get the IGiKbProtGenItemObj instance referenced by the Probe key.
	 *
	 *	@return	The IGiKbProtGenItemObj instance referenced by the Probe key.
	 */
	IGiKbProtGenItemObj getOptionalLookupProbe();

	/**
	 *	Get the optional IGiKbProtGenItemObj instance referenced by the Probe key.
	 *
	 *	@return	The optional IGiKbProtGenItemObj instance referenced by the Probe key.
	 */
	IGiKbProtGenItemObj getOptionalLookupProbe( boolean forceRead );

	/**
	 *	Set the IGiKbProtGenItemObj instance referenced by the Probe key.
	 *
	 *	@param	value	the IGiKbProtGenItemObj instance to be referenced by the Probe key.
	 */
	void setOptionalLookupProbe( IGiKbProtGenItemObj value );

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
