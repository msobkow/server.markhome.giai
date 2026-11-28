// Description: Java 25 Object interface for GiKb GelConstrain.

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
import server.markhome.giai.v1_1.gikb.gikbpub.*;
import server.markhome.giai.v1_1.gikb.gikbprot.*;
import server.markhome.giai.v1_1.gikb.gikb.*;
import server.markhome.giai.v1_1.gikb.gikbpubobj.*;
import server.markhome.giai.v1_1.gikb.gikbprotobj.*;
import com.github.msobkow.cfcore.MssCF.MssCFEngine;
import com.github.msobkow.cfcore.MssCF.MssCFGenContext;

public interface IGiKbGelConstrainObj
	extends IGiKbGelInstructionObj
{
	/**
	 *	Get the current edition of this GelConstrain instance as a IGiKbGelConstrainEditObj.
	 *
	 *	@return	The IGiKbGelConstrainEditObj edition of this instance.
	 */
	IGiKbGelConstrainEditObj getEditAsGelConstrain();

	/**
	 *	Get the IGiKbGelConstrainTableObj table cache which manages this instance.
	 *
	 *	@return	IGiKbGelConstrainTableObj table cache which manages this instance.
	 */
	IGiKbGelConstrainTableObj getGelConstrainTable();

	/**
	 *	Get the IGiKbGelConstrain instance which currently backs this instance.
	 *	<p>
	 *	This value <i>will</i> change for read-only instances, so you should
	 *	not hold on to the value as a reference anywhere outside the current call stack.
	 *
	 *	@return	IGiKbGelConstrain instance which currently backs this object.
	 */
	IGiKbGelConstrain getGelConstrainRec();

	/**
	 *	Get the optional IGiKbGelInstructionObj instance referenced by the Remainder key.
	 *
	 *	@return	The optional IGiKbGelInstructionObj instance referenced by the Remainder key.
	 */
	IGiKbGelInstructionObj getOptionalLookupRemainder();

	/**
	 *	Get the optional IGiKbGelInstructionObj instance referenced by the Remainder key.
	 *
	 *	@return	The optional IGiKbGelInstructionObj instance referenced by the Remainder key.
	 */
	IGiKbGelInstructionObj getOptionalLookupRemainder( boolean forceRead );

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
	 *	Get the optional Long attribute HardConstraint.
	 *
	 *	@return	The optional Long attribute HardConstraint.
	 */
	Long getOptionalHardConstraint();

	/**
	 *	Get the optional String attribute ConstrainingName.
	 *
	 *	@return	The optional String attribute ConstrainingName.
	 */
	String getOptionalConstrainingName();

	/**
	 *	Get the optional Long attribute RemainderTenantId.
	 *
	 *	@return	The optional Long attribute RemainderTenantId.
	 */
	Long getOptionalRemainderTenantId();

	/**
	 *	Get the required long attribute RemainderGelCacheId.
	 *
	 *	@return	The required long attribute RemainderGelCacheId.
	 */
	long getRequiredRemainderGelCacheId();

	/**
	 *	Get the optional Long attribute RemainderInstId.
	 *
	 *	@return	The optional Long attribute RemainderInstId.
	 */
	Long getOptionalRemainderInstId();

}
