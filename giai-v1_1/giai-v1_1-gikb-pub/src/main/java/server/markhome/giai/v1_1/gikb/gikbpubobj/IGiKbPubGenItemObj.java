// Description: Java 25 Object interface for GiKbPub GenItem.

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
import server.markhome.giai.v1_1.gikb.gikbpub.*;

public interface IGiKbPubGenItemObj
	extends ICFAnyObj
{
	/**
	 *	Initially, the class code for an object is IGiKbPubGenItem.CLASS_CODE, but the Obj layer relies on class code translation to map those
	 *	backing store entities to a runtime set of front-facing classcodes that the clients download and use when talking to the server implementing this code base.
	 *
	 *	@return The runtime class code used by this object. Only after the system is fully booted are these values stable and reliable.
	 */
	int getClassCode();
	/**
	 *	Realise this instance of a GenItem.
	 *
	 *	@return	GiKbPubGenItemObj instance which should be subsequently referenced.
	 */
	IGiKbPubGenItemObj realise();

	/**
	 *	Forget this instance from the cache.
	 *	<p>
	 *	This method should only be invoked by implementation internals.
	 */
	void forget();

	/**
	 *	Re-read this instance by it's primary key.
	 *
	 *	@return	IGiKbPubGenItemObj the reference to the cached or read (realised) instance.
	 */
	IGiKbPubGenItemObj read();

	/**
	 *	Re-read this instance by it's primary key.
	 *
	 *	@return	IGiKbPubGenItemObj the reference to the cached or read (realised) instance.
	 */
	IGiKbPubGenItemObj read( boolean forceRead );

	/**
	 *	Initialize and return a locked edition of this GenItem instance.
	 *
	 *	@return	The newly locked IGiKbPubGenItemEditObj edition of this instance.
	 */
	IGiKbPubGenItemEditObj beginEdit();

	/**
	 *	End this edition of this GenItem instance.
	 *
	 *	@throws	CFNotSupportedException if you try to end a read-only view.
	 */
	void endEdit();

	/**
	 *	Get the current edition of this GenItem instance.
	 *
	 *	@return	The IGiKbPubGenItemEditObj edition of this instance.
	 */
	IGiKbPubGenItemEditObj getEdit();

	/**
	 *	Get the current edition of this GenItem instance as a IGiKbPubGenItemEditObj.
	 *
	 *	@return	The IGiKbPubGenItemEditObj edition of this instance.
	 */
	IGiKbPubGenItemEditObj getEditAsGenItem();

	/**
	 *	Get the IGiKbPubGenItemTableObj table cache which manages this instance.
	 *
	 *	@return	IGiKbPubGenItemTableObj table cache which manages this instance.
	 */
	IGiKbPubGenItemTableObj getGenItemTable();

	/**
	 *	Get the IGiKbPubSchemaObj schema cache which manages this instance.
	 *
	 *	@return	IGiKbPubSchemaObj schema cache which manages this instance.
	 */
	IGiKbPubSchemaObj getSchema();

	/**
	 *	Set the IGiKbPubSchemaObj schema cache which manages this instance.
	 *	Should only be used to install overloads of the buff implementation wired specifically to a transport implementation
	 *	that eventually hits a server running a JPA backend.
	 *
	 *	@param schema	IGiKbPubSchemaObj schema cache which manages this instance.
	 */
	void setSchema(IGiKbPubSchemaObj schema);

	/**
	 *	Get the IGiKbPubGenItem instance which currently backs this instance.
	 *	<p>
	 *	This value <i>will</i> change for read-only instances, so you should
	 *	not hold on to the value as a reference anywhere outside the current call stack.
	 *
	 *	@return	IGiKbPubGenItem instance which currently backs this object.
	 */
	IGiKbPubGenItem getRec();

	/**
	 *	Internal use only.
	 */
	void setRec( IGiKbPubGenItem value );

	/**
	 *	Get the IGiKbPubGenItem instance which currently backs this instance.
	 *	<p>
	 *	This value <i>will</i> change for read-only instances, so you should
	 *	not hold on to the value as a reference anywhere outside the current call stack.
	 *
	 *	@return	IGiKbPubGenItem instance which currently backs this object.
	 */
	IGiKbPubGenItem getGenItemRec();

	/**
	 *	Get the primary key of this instance.
	 *
	 *	@return	IGiKbPubGenItemPKey primary key for this instance.
	 */
	IGiKbPubGenItemPKey getPKey();

	/**
	 *	Set the primary key of this instance.
	 *	<p>
	 *	This method should only be invoked by implementation internals.
	 *
	 *	@param IGiKbPubGenItemPKey primary key value for this instance.
	 */
	void setPKey( IGiKbPubGenItemPKey value );

	/**
	 *	Is this a new instance?
	 *
	 *	@return	True if this is a new instance, otherwise false if it has
	 *		been read, locked, or created.
	 */
	boolean getIsNew();

	/**
	 *	Indicate whether this is a new instance.
	 *	<p>
	 *	This method should only be used by implementation internals.
	 *
	 *	@param	True if this is a new instance, otherwise false.
	 */
	void setIsNew( boolean value );

	/**
	 *	Get the required IGiKbPubTenantObj instance referenced by the Tenant key.
	 *
	 *	@return	The required IGiKbPubTenantObj instance referenced by the Tenant key.
	 */
	IGiKbPubTenantObj getRequiredOwnerTenant();

	/**
	 *	Get the required IGiKbPubTenantObj instance referenced by the Tenant key.
	 *
	 *	@return	The required IGiKbPubTenantObj instance referenced by the Tenant key.
	 */
	IGiKbPubTenantObj getRequiredOwnerTenant( boolean forceRead );

	/**
	 *	Get the required IGiKbPubRuleCartObj instance referenced by the Cartridge key.
	 *
	 *	@return	The required IGiKbPubRuleCartObj instance referenced by the Cartridge key.
	 */
	IGiKbPubRuleCartObj getRequiredContainerCartridge();

	/**
	 *	Get the required IGiKbPubRuleCartObj instance referenced by the Cartridge key.
	 *
	 *	@return	The required IGiKbPubRuleCartObj instance referenced by the Cartridge key.
	 */
	IGiKbPubRuleCartObj getRequiredContainerCartridge( boolean forceRead );

	/**
	 *	Get the required IGiKbPubRuleTypeObj instance referenced by the RuleType key.
	 *
	 *	@return	The required IGiKbPubRuleTypeObj instance referenced by the RuleType key.
	 */
	IGiKbPubRuleTypeObj getRequiredLookupRuleType();

	/**
	 *	Get the required IGiKbPubRuleTypeObj instance referenced by the RuleType key.
	 *
	 *	@return	The required IGiKbPubRuleTypeObj instance referenced by the RuleType key.
	 */
	IGiKbPubRuleTypeObj getRequiredLookupRuleType( boolean forceRead );

	/**
	 *	Get the required IGiKbPubToolSetObj instance referenced by the ToolSet key.
	 *
	 *	@return	The required IGiKbPubToolSetObj instance referenced by the ToolSet key.
	 */
	IGiKbPubToolSetObj getRequiredLookupToolSet();

	/**
	 *	Get the required IGiKbPubToolSetObj instance referenced by the ToolSet key.
	 *
	 *	@return	The required IGiKbPubToolSetObj instance referenced by the ToolSet key.
	 */
	IGiKbPubToolSetObj getRequiredLookupToolSet( boolean forceRead );

	/**
	 *	Get the optional IGiKbPubDefClassObj instance referenced by the ScopeDef key.
	 *
	 *	@return	The optional IGiKbPubDefClassObj instance referenced by the ScopeDef key.
	 */
	IGiKbPubDefClassObj getOptionalLookupScopeDef();

	/**
	 *	Get the optional IGiKbPubDefClassObj instance referenced by the ScopeDef key.
	 *
	 *	@return	The optional IGiKbPubDefClassObj instance referenced by the ScopeDef key.
	 */
	IGiKbPubDefClassObj getOptionalLookupScopeDef( boolean forceRead );

	/**
	 *	Get the required IGiKbPubDefClassObj instance referenced by the GenDef key.
	 *
	 *	@return	The required IGiKbPubDefClassObj instance referenced by the GenDef key.
	 */
	IGiKbPubDefClassObj getRequiredLookupGenDef();

	/**
	 *	Get the required IGiKbPubDefClassObj instance referenced by the GenDef key.
	 *
	 *	@return	The required IGiKbPubDefClassObj instance referenced by the GenDef key.
	 */
	IGiKbPubDefClassObj getRequiredLookupGenDef( boolean forceRead );

	/**
	 *	Get the optional IGiKbPubGelExecutableObj instance referenced by the GelExec key.
	 *
	 *	@return	The optional IGiKbPubGelExecutableObj instance referenced by the GelExec key.
	 */
	IGiKbPubGelExecutableObj getOptionalComponentsGelExec();

	/**
	 *	Get the optional IGiKbPubGelExecutableObj instance referenced by the GelExec key.
	 *
	 *	@return	The optional IGiKbPubGelExecutableObj instance referenced by the GelExec key.
	 */
	IGiKbPubGelExecutableObj getOptionalComponentsGelExec( boolean forceRead );

	/**
	 *	Get the optional IGiKbPubGenItemObj instance referenced by the Probe key.
	 *
	 *	@return	The optional IGiKbPubGenItemObj instance referenced by the Probe key.
	 */
	IGiKbPubGenItemObj getOptionalLookupProbe();

	/**
	 *	Get the optional IGiKbPubGenItemObj instance referenced by the Probe key.
	 *
	 *	@return	The optional IGiKbPubGenItemObj instance referenced by the Probe key.
	 */
	IGiKbPubGenItemObj getOptionalLookupProbe( boolean forceRead );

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
	 *	Get the optional Long attribute GelExecutableGelCacheId.
	 *
	 *	@return	The optional Long attribute GelExecutableGelCacheId.
	 */
	Long getOptionalGelExecutableGelCacheId();

	/**
	 *	Get the optional Long attribute GelExecutableId.
	 *
	 *	@return	The optional Long attribute GelExecutableId.
	 */
	Long getOptionalGelExecutableId();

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

	/**
	 *	Internal use only.
	 */
	void copyPKeyToRec();

	/**
	 *	Internal use only.
	 */
	void copyRecToPKey();

}
