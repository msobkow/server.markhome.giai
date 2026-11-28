// Description: Java 25 Instance Edit Object interface for GiKb GenRule.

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

public interface IGiKbGenRuleEditObj
	extends IGiKbGenRuleObj, IGiKbGenItemEditObj
{
	/*
	 *	Get the original for this edition cast as the specified type.
	 *
	 *	@return The original, non-modifiable instance cast to a IGiKbGenRuleObj.
	 */
	IGiKbGenRuleObj getOrigAsGenRule();

	/**
	 *	Get the IGiKbGelExecutableObj instance referenced by the BodyGel key.
	 *
	 *	@return	The IGiKbGelExecutableObj instance referenced by the BodyGel key.
	 */
	IGiKbGelExecutableObj getOptionalComponentsBodyGel();

	/**
	 *	Get the optional IGiKbGelExecutableObj instance referenced by the BodyGel key.
	 *
	 *	@return	The optional IGiKbGelExecutableObj instance referenced by the BodyGel key.
	 */
	IGiKbGelExecutableObj getOptionalComponentsBodyGel( boolean forceRead );

	/**
	 *	Get the required String attribute DefinedNear.
	 *
	 *	@return	The required String attribute DefinedNear.
	 */
	String getRequiredDefinedNear();

	/**
	 *	Set the required String attribute DefinedNear.
	 *
	 *	@param value The required String attribute DefinedNear value to be applied.
	 */
	void setRequiredDefinedNear(String value);

	/**
	 *	Get the required String attribute Body.
	 *
	 *	@return	The required String attribute Body.
	 */
	String getRequiredBody();

	/**
	 *	Set the required String attribute Body.
	 *
	 *	@param value The required String attribute Body value to be applied.
	 */
	void setRequiredBody(String value);

	/**
	 *	Get the optional Long attribute BodyTenantId.
	 *
	 *	@return	The optional Long attribute BodyTenantId.
	 */
	Long getOptionalBodyTenantId();

	/**
	 *	Set the optional Long attribute BodyTenantId.
	 *
	 *	@param value The optional Long attribute BodyTenantId value to be applied.
	 */
	void setOptionalBodyTenantId(Long value);

	/**
	 *	Get the optional Long attribute BodyGelCacheId.
	 *
	 *	@return	The optional Long attribute BodyGelCacheId.
	 */
	Long getOptionalBodyGelCacheId();

	/**
	 *	Set the optional Long attribute BodyGelCacheId.
	 *
	 *	@param value The optional Long attribute BodyGelCacheId value to be applied.
	 */
	void setOptionalBodyGelCacheId(Long value);

	/**
	 *	Get the optional Long attribute BodyGelId.
	 *
	 *	@return	The optional Long attribute BodyGelId.
	 */
	Long getOptionalBodyGelId();

	/**
	 *	Set the optional Long attribute BodyGelId.
	 *
	 *	@param value The optional Long attribute BodyGelId value to be applied.
	 */
	void setOptionalBodyGelId(Long value);

}
