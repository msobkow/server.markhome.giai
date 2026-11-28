// Description: Java 25 Object interface for GiKbProt GelSequence.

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

public interface IGiKbProtGelSequenceObj
	extends IGiKbProtGelInstructionObj
{
	/**
	 *	Get the current edition of this GelSequence instance as a IGiKbProtGelSequenceEditObj.
	 *
	 *	@return	The IGiKbProtGelSequenceEditObj edition of this instance.
	 */
	IGiKbProtGelSequenceEditObj getEditAsGelSequence();

	/**
	 *	Get the IGiKbProtGelSequenceTableObj table cache which manages this instance.
	 *
	 *	@return	IGiKbProtGelSequenceTableObj table cache which manages this instance.
	 */
	IGiKbProtGelSequenceTableObj getGelSequenceTable();

	/**
	 *	Get the IGiKbProtGelSequence instance which currently backs this instance.
	 *	<p>
	 *	This value <i>will</i> change for read-only instances, so you should
	 *	not hold on to the value as a reference anywhere outside the current call stack.
	 *
	 *	@return	IGiKbProtGelSequence instance which currently backs this object.
	 */
	IGiKbProtGelSequence getGelSequenceRec();

	/**
	 *	Get the array of optional IGiKbProtGelCallObj array of instances referenced by the Calls key.
	 *
	 *	@return	The optional IGiKbProtGelCallObj[] array of instances referenced by the Calls key.
	 */
	List<IGiKbProtGelCallObj> getOptionalChildrenCalls();

	/**
	 *	Get the array of optional IGiKbProtGelCallObj array of instances referenced by the Calls key.
	 *
	 *	@return	The optional IGiKbProtGelCallObj[] array of instances referenced by the Calls key.
	 */
	List<IGiKbProtGelCallObj> getOptionalChildrenCalls( boolean forceRead );

	/**
	 *	Get the optional IGiKbProtGelCallObj instance referenced by the FirstInst key.
	 *
	 *	@return	The optional IGiKbProtGelCallObj instance referenced by the FirstInst key.
	 */
	IGiKbProtGelCallObj getOptionalLookupFirstInst();

	/**
	 *	Get the optional IGiKbProtGelCallObj instance referenced by the FirstInst key.
	 *
	 *	@return	The optional IGiKbProtGelCallObj instance referenced by the FirstInst key.
	 */
	IGiKbProtGelCallObj getOptionalLookupFirstInst( boolean forceRead );

	/**
	 *	Get the optional IGiKbProtGelCallObj instance referenced by the LastInst key.
	 *
	 *	@return	The optional IGiKbProtGelCallObj instance referenced by the LastInst key.
	 */
	IGiKbProtGelCallObj getOptionalLookupLastInst();

	/**
	 *	Get the optional IGiKbProtGelCallObj instance referenced by the LastInst key.
	 *
	 *	@return	The optional IGiKbProtGelCallObj instance referenced by the LastInst key.
	 */
	IGiKbProtGelCallObj getOptionalLookupLastInst( boolean forceRead );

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
	 *	Get the optional Long attribute FirstInstTenantId.
	 *
	 *	@return	The optional Long attribute FirstInstTenantId.
	 */
	Long getOptionalFirstInstTenantId();

	/**
	 *	Get the optional Long attribute FirstInstGelCacheId.
	 *
	 *	@return	The optional Long attribute FirstInstGelCacheId.
	 */
	Long getOptionalFirstInstGelCacheId();

	/**
	 *	Get the optional Long attribute FirstInstId.
	 *
	 *	@return	The optional Long attribute FirstInstId.
	 */
	Long getOptionalFirstInstId();

	/**
	 *	Get the optional Long attribute LastInstTenantId.
	 *
	 *	@return	The optional Long attribute LastInstTenantId.
	 */
	Long getOptionalLastInstTenantId();

	/**
	 *	Get the optional Long attribute LastInstGelCacheId.
	 *
	 *	@return	The optional Long attribute LastInstGelCacheId.
	 */
	Long getOptionalLastInstGelCacheId();

	/**
	 *	Get the optional Long attribute LastInstId.
	 *
	 *	@return	The optional Long attribute LastInstId.
	 */
	Long getOptionalLastInstId();

}
