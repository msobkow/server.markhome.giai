// Description: Java 25 Object interface for GiKb GenRule.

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
import com.github.msobkow.cfcore.MssCF.MssCFGelCompiler;
import com.github.msobkow.cfcore.MssCF.MssCFGenContext;

public interface IGiKbGenRuleObj
	extends IGiKbGenItemObj
{
	/**
	 *	Get the current edition of this GenRule instance as a IGiKbGenRuleEditObj.
	 *
	 *	@return	The IGiKbGenRuleEditObj edition of this instance.
	 */
	IGiKbGenRuleEditObj getEditAsGenRule();

	/**
	 *	Get the IGiKbGenRuleTableObj table cache which manages this instance.
	 *
	 *	@return	IGiKbGenRuleTableObj table cache which manages this instance.
	 */
	IGiKbGenRuleTableObj getGenRuleTable();

	/**
	 *	Get the IGiKbGenRule instance which currently backs this instance.
	 *	<p>
	 *	This value <i>will</i> change for read-only instances, so you should
	 *	not hold on to the value as a reference anywhere outside the current call stack.
	 *
	 *	@return	IGiKbGenRule instance which currently backs this object.
	 */
	IGiKbGenRule getGenRuleRec();

	/**
	 *	Get the optional IGiKbGelExecutableObj instance referenced by the BodyGel key.
	 *
	 *	@return	The optional IGiKbGelExecutableObj instance referenced by the BodyGel key.
	 */
	IGiKbGelExecutableObj getOptionalComponentsBodyGel();

	/**
	 *	Get the optional IGiKbGelExecutableObj instance referenced by the BodyGel key.
	 *
	 *	@return	The optional IGiKbGelExecutableObj instance referenced by the BodyGel key.
	 */
	IGiKbGelExecutableObj getOptionalComponentsBodyGel( boolean forceRead );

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
	 *	Get the required String attribute DefinedNear.
	 *
	 *	@return	The required String attribute DefinedNear.
	 */
	String getRequiredDefinedNear();

	/**
	 *	Get the required String attribute Body.
	 *
	 *	@return	The required String attribute Body.
	 */
	String getRequiredBody();

	/**
	 *	Get the optional Long attribute BodyTenantId.
	 *
	 *	@return	The optional Long attribute BodyTenantId.
	 */
	Long getOptionalBodyTenantId();

	/**
	 *	Get the optional Long attribute BodyGelCacheId.
	 *
	 *	@return	The optional Long attribute BodyGelCacheId.
	 */
	Long getOptionalBodyGelCacheId();

	/**
	 *	Get the optional Long attribute BodyGelId.
	 *
	 *	@return	The optional Long attribute BodyGelId.
	 */
	Long getOptionalBodyGelId();

}
