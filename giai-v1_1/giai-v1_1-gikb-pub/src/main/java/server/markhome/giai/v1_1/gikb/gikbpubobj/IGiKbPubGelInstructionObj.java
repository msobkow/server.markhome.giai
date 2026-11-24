// Description: Java 25 Object interface for GiKbPub GelInstruction.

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

public interface IGiKbPubGelInstructionObj
	extends ICFAnyObj
{
	/**
	 *	Initially, the class code for an object is IGiKbPubGelInstruction.CLASS_CODE, but the Obj layer relies on class code translation to map those
	 *	backing store entities to a runtime set of front-facing classcodes that the clients download and use when talking to the server implementing this code base.
	 *
	 *	@return The runtime class code used by this object. Only after the system is fully booted are these values stable and reliable.
	 */
	int getClassCode();
	/**
	 *	Realise this instance of a GelInstruction.
	 *
	 *	@return	GiKbPubGelInstructionObj instance which should be subsequently referenced.
	 */
	IGiKbPubGelInstructionObj realise();

	/**
	 *	Forget this instance from the cache.
	 *	<p>
	 *	This method should only be invoked by implementation internals.
	 */
	void forget();

	/**
	 *	Re-read this instance by it's primary key.
	 *
	 *	@return	IGiKbPubGelInstructionObj the reference to the cached or read (realised) instance.
	 */
	IGiKbPubGelInstructionObj read();

	/**
	 *	Re-read this instance by it's primary key.
	 *
	 *	@return	IGiKbPubGelInstructionObj the reference to the cached or read (realised) instance.
	 */
	IGiKbPubGelInstructionObj read( boolean forceRead );

	/**
	 *	Initialize and return a locked edition of this GelInstruction instance.
	 *
	 *	@return	The newly locked IGiKbPubGelInstructionEditObj edition of this instance.
	 */
	IGiKbPubGelInstructionEditObj beginEdit();

	/**
	 *	End this edition of this GelInstruction instance.
	 *
	 *	@throws	CFNotSupportedException if you try to end a read-only view.
	 */
	void endEdit();

	/**
	 *	Get the current edition of this GelInstruction instance.
	 *
	 *	@return	The IGiKbPubGelInstructionEditObj edition of this instance.
	 */
	IGiKbPubGelInstructionEditObj getEdit();

	/**
	 *	Get the current edition of this GelInstruction instance as a IGiKbPubGelInstructionEditObj.
	 *
	 *	@return	The IGiKbPubGelInstructionEditObj edition of this instance.
	 */
	IGiKbPubGelInstructionEditObj getEditAsGelInstruction();

	/**
	 *	Get the IGiKbPubGelInstructionTableObj table cache which manages this instance.
	 *
	 *	@return	IGiKbPubGelInstructionTableObj table cache which manages this instance.
	 */
	IGiKbPubGelInstructionTableObj getGelInstructionTable();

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
	 *	Get the IGiKbPubGelInstruction instance which currently backs this instance.
	 *	<p>
	 *	This value <i>will</i> change for read-only instances, so you should
	 *	not hold on to the value as a reference anywhere outside the current call stack.
	 *
	 *	@return	IGiKbPubGelInstruction instance which currently backs this object.
	 */
	IGiKbPubGelInstruction getRec();

	/**
	 *	Internal use only.
	 */
	void setRec( IGiKbPubGelInstruction value );

	/**
	 *	Get the IGiKbPubGelInstruction instance which currently backs this instance.
	 *	<p>
	 *	This value <i>will</i> change for read-only instances, so you should
	 *	not hold on to the value as a reference anywhere outside the current call stack.
	 *
	 *	@return	IGiKbPubGelInstruction instance which currently backs this object.
	 */
	IGiKbPubGelInstruction getGelInstructionRec();

	/**
	 *	Get the primary key of this instance.
	 *
	 *	@return	IGiKbPubGelInstructionPKey primary key for this instance.
	 */
	IGiKbPubGelInstructionPKey getPKey();

	/**
	 *	Set the primary key of this instance.
	 *	<p>
	 *	This method should only be invoked by implementation internals.
	 *
	 *	@param IGiKbPubGelInstructionPKey primary key value for this instance.
	 */
	void setPKey( IGiKbPubGelInstructionPKey value );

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
	 *	Get the required IGiKbPubGelCacheObj instance referenced by the GelCache key.
	 *
	 *	@return	The required IGiKbPubGelCacheObj instance referenced by the GelCache key.
	 */
	IGiKbPubGelCacheObj getRequiredContainerGelCache();

	/**
	 *	Get the required IGiKbPubGelCacheObj instance referenced by the GelCache key.
	 *
	 *	@return	The required IGiKbPubGelCacheObj instance referenced by the GelCache key.
	 */
	IGiKbPubGelCacheObj getRequiredContainerGelCache( boolean forceRead );

	/**
	 *	Get the optional IGiKbPubGelInstructionObj instance referenced by the ChainInst key.
	 *
	 *	@return	The optional IGiKbPubGelInstructionObj instance referenced by the ChainInst key.
	 */
	IGiKbPubGelInstructionObj getOptionalLookupChainInst();

	/**
	 *	Get the optional IGiKbPubGelInstructionObj instance referenced by the ChainInst key.
	 *
	 *	@return	The optional IGiKbPubGelInstructionObj instance referenced by the ChainInst key.
	 */
	IGiKbPubGelInstructionObj getOptionalLookupChainInst( boolean forceRead );

	/**
	 *	Get the required long attribute TenantId.
	 *
	 *	@return	The required long attribute TenantId.
	 */
	long getRequiredTenantId();

	/**
	 *	Get the required long attribute GelCacheId.
	 *
	 *	@return	The required long attribute GelCacheId.
	 */
	long getRequiredGelCacheId();

	/**
	 *	Get the required long attribute GelInstId.
	 *
	 *	@return	The required long attribute GelInstId.
	 */
	long getRequiredGelInstId();

	/**
	 *	Get the optional Long attribute ChainInstTenantId.
	 *
	 *	@return	The optional Long attribute ChainInstTenantId.
	 */
	Long getOptionalChainInstTenantId();

	/**
	 *	Get the optional Long attribute ChainInstGelCacheId.
	 *
	 *	@return	The optional Long attribute ChainInstGelCacheId.
	 */
	Long getOptionalChainInstGelCacheId();

	/**
	 *	Get the optional Long attribute ChainInstGelInstId.
	 *
	 *	@return	The optional Long attribute ChainInstGelInstId.
	 */
	Long getOptionalChainInstGelInstId();

	/**
	 *	Get the required String attribute SourceText.
	 *
	 *	@return	The required String attribute SourceText.
	 */
	String getRequiredSourceText();

	/**
	 *	Internal use only.
	 */
	void copyPKeyToRec();

	/**
	 *	Internal use only.
	 */
	void copyRecToPKey();

}
