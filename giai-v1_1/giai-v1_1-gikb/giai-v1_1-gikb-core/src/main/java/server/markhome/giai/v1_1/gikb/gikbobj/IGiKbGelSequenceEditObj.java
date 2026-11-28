// Description: Java 25 Instance Edit Object interface for GiKb GelSequence.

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

public interface IGiKbGelSequenceEditObj
	extends IGiKbGelSequenceObj, IGiKbGelInstructionEditObj
{
	/*
	 *	Get the original for this edition cast as the specified type.
	 *
	 *	@return The original, non-modifiable instance cast to a IGiKbGelSequenceObj.
	 */
	IGiKbGelSequenceObj getOrigAsGelSequence();

	/**
	 *	Get a list IGiKbGelCallObj instances referenced by the Calls key.
	 *
	 *	@return	The (potentially empty) list of IGiKbGelCallObj instances referenced by the Calls key.
	 */
	List<IGiKbGelCallObj> getOptionalChildrenCalls();

	/**
	 *	Get the IGiKbGelCallObj instance referenced by the FirstInst key.
	 *
	 *	@return	The IGiKbGelCallObj instance referenced by the FirstInst key.
	 */
	IGiKbGelCallObj getOptionalLookupFirstInst();

	/**
	 *	Get the optional IGiKbGelCallObj instance referenced by the FirstInst key.
	 *
	 *	@return	The optional IGiKbGelCallObj instance referenced by the FirstInst key.
	 */
	IGiKbGelCallObj getOptionalLookupFirstInst( boolean forceRead );

	/**
	 *	Set the IGiKbGelCallObj instance referenced by the FirstInst key.
	 *
	 *	@param	value	the IGiKbGelCallObj instance to be referenced by the FirstInst key.
	 */
	void setOptionalLookupFirstInst( IGiKbGelCallObj value );

	/**
	 *	Get the IGiKbGelCallObj instance referenced by the LastInst key.
	 *
	 *	@return	The IGiKbGelCallObj instance referenced by the LastInst key.
	 */
	IGiKbGelCallObj getOptionalLookupLastInst();

	/**
	 *	Get the optional IGiKbGelCallObj instance referenced by the LastInst key.
	 *
	 *	@return	The optional IGiKbGelCallObj instance referenced by the LastInst key.
	 */
	IGiKbGelCallObj getOptionalLookupLastInst( boolean forceRead );

	/**
	 *	Set the IGiKbGelCallObj instance referenced by the LastInst key.
	 *
	 *	@param	value	the IGiKbGelCallObj instance to be referenced by the LastInst key.
	 */
	void setOptionalLookupLastInst( IGiKbGelCallObj value );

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
