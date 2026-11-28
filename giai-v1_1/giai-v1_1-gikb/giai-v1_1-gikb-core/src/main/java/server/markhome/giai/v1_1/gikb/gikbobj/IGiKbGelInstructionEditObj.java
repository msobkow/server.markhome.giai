// Description: Java 25 Instance Edit Object interface for GiKb GelInstruction.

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

package server.markhome.giai.v1_1.gikb.gikbobj;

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
import server.markhome.giai.v1_1.gikb.gikbprot.*;
import server.markhome.giai.v1_1.gikb.gikb.*;
import server.markhome.giai.v1_1.gikb.gikbpubobj.*;
import server.markhome.giai.v1_1.gikb.gikbprotobj.*;
import com.github.msobkow.cfcore.MssCF.MssCFEngine;
import com.github.msobkow.cfcore.MssCF.MssCFGenContext;

public interface IGiKbGelInstructionEditObj
	extends IGiKbGelInstructionObj
{
	/*
	 *	Get the original for this edition as the base type for the class hierarchy.
	 *
	 *	@return The original, non-modifiable instance as a base IGiKbGelInstructionObj.
	 */
	IGiKbGelInstructionObj getOrig();

	/*
	 *	Get the original for this edition cast as the specified type.
	 *
	 *	@return The original, non-modifiable instance cast to a IGiKbGelInstructionObj.
	 */
	IGiKbGelInstructionObj getOrigAsGelInstruction();

	/*
	 *	create() may return a different instance than the
	 *	one used to invoke the operation.  All future references
	 *	should be to the returned instance, not the original
	 *	invoker.  You should lose all references to the original
	 *	invoker.
	 *
	 *	@return The created instance.
	 */
	IGiKbGelInstructionObj create();

	/*
	 *	Update the instance.
	 */
	GiKbGelInstructionEditObj update();

	/*
	 *	Delete the instance.
	 */
	GiKbGelInstructionEditObj deleteInstance();

	/**
	 *	Get the IGiKbTenantObj instance referenced by the Tenant key.
	 *
	 *	@return	The IGiKbTenantObj instance referenced by the Tenant key.
	 */
	IGiKbTenantObj getRequiredOwnerTenant();

	/**
	 *	Get the required IGiKbTenantObj instance referenced by the Tenant key.
	 *
	 *	@return	The required IGiKbTenantObj instance referenced by the Tenant key.
	 */
	IGiKbTenantObj getRequiredOwnerTenant( boolean forceRead );

	/**
	 *	Set the IGiKbTenantObj instance referenced by the Tenant key.
	 *
	 *	@param	value	the IGiKbTenantObj instance to be referenced by the Tenant key.
	 */
	void setRequiredOwnerTenant( IGiKbTenantObj value );

	/**
	 *	Get the IGiKbGelCacheObj instance referenced by the GelCache key.
	 *
	 *	@return	The IGiKbGelCacheObj instance referenced by the GelCache key.
	 */
	IGiKbGelCacheObj getRequiredContainerGelCache();

	/**
	 *	Get the required IGiKbGelCacheObj instance referenced by the GelCache key.
	 *
	 *	@return	The required IGiKbGelCacheObj instance referenced by the GelCache key.
	 */
	IGiKbGelCacheObj getRequiredContainerGelCache( boolean forceRead );

	/**
	 *	Set the IGiKbGelCacheObj instance referenced by the GelCache key.
	 *
	 *	@param	value	the IGiKbGelCacheObj instance to be referenced by the GelCache key.
	 */
	void setRequiredContainerGelCache( IGiKbGelCacheObj value );

	/**
	 *	Get the IGiKbGelInstructionObj instance referenced by the ChainInst key.
	 *
	 *	@return	The IGiKbGelInstructionObj instance referenced by the ChainInst key.
	 */
	IGiKbGelInstructionObj getOptionalLookupChainInst();

	/**
	 *	Get the optional IGiKbGelInstructionObj instance referenced by the ChainInst key.
	 *
	 *	@return	The optional IGiKbGelInstructionObj instance referenced by the ChainInst key.
	 */
	IGiKbGelInstructionObj getOptionalLookupChainInst( boolean forceRead );

	/**
	 *	Set the IGiKbGelInstructionObj instance referenced by the ChainInst key.
	 *
	 *	@param	value	the IGiKbGelInstructionObj instance to be referenced by the ChainInst key.
	 */
	void setOptionalLookupChainInst( IGiKbGelInstructionObj value );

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
	 *	Set the required long attribute GelInstId.
	 *
	 *	@param value The required long attribute GelInstId value to be applied.
	 */
	void setRequiredGelInstId(long value);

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
	 *	Set the required String attribute SourceText.
	 *
	 *	@param value The required String attribute SourceText value to be applied.
	 */
	void setRequiredSourceText(String value);

	public void copyRecToOrig();
	public void copyOrigToRec();

}
