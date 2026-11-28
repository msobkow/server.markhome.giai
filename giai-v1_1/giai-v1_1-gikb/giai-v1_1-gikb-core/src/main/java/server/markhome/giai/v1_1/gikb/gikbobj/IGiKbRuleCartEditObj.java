// Description: Java 25 Instance Edit Object interface for GiKb RuleCart.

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

public interface IGiKbRuleCartEditObj
	extends IGiKbRuleCartObj
{
	/*
	 *	Get the original for this edition as the base type for the class hierarchy.
	 *
	 *	@return The original, non-modifiable instance as a base IGiKbRuleCartObj.
	 */
	IGiKbRuleCartObj getOrig();

	/*
	 *	Get the original for this edition cast as the specified type.
	 *
	 *	@return The original, non-modifiable instance cast to a IGiKbRuleCartObj.
	 */
	IGiKbRuleCartObj getOrigAsRuleCart();

	/*
	 *	create() may return a different instance than the
	 *	one used to invoke the operation.  All future references
	 *	should be to the returned instance, not the original
	 *	invoker.  You should lose all references to the original
	 *	invoker.
	 *
	 *	@return The created instance.
	 */
	IGiKbRuleCartObj create();

	/*
	 *	Update the instance.
	 */
	GiKbRuleCartEditObj update();

	/*
	 *	Delete the instance.
	 */
	GiKbRuleCartEditObj deleteInstance();

	/**
	 *	Get the IGiKbTenantObj instance referenced by the Tenant key.
	 *
	 *	@return	The IGiKbTenantObj instance referenced by the Tenant key.
	 */
	IGiKbTenantObj getRequiredContainerTenant();

	/**
	 *	Get the required IGiKbTenantObj instance referenced by the Tenant key.
	 *
	 *	@return	The required IGiKbTenantObj instance referenced by the Tenant key.
	 */
	IGiKbTenantObj getRequiredContainerTenant( boolean forceRead );

	/**
	 *	Set the IGiKbTenantObj instance referenced by the Tenant key.
	 *
	 *	@param	value	the IGiKbTenantObj instance to be referenced by the Tenant key.
	 */
	void setRequiredContainerTenant( IGiKbTenantObj value );

	/**
	 *	Get a list IGiKbGenItemObj instances referenced by the Rule key.
	 *
	 *	@return	The (potentially empty) list of IGiKbGenItemObj instances referenced by the Rule key.
	 */
	List<IGiKbGenItemObj> getOptionalComponentsRule();

	/**
	 *	Get the required long attribute TenantId.
	 *
	 *	@return	The required long attribute TenantId.
	 */
	long getRequiredTenantId();

	/**
	 *	Get the required long attribute Id.
	 *
	 *	@return	The required long attribute Id.
	 */
	long getRequiredId();

	/**
	 *	Set the required long attribute Id.
	 *
	 *	@param value The required long attribute Id value to be applied.
	 */
	void setRequiredId(long value);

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
	 *	Get the optional String attribute Descr.
	 *
	 *	@return	The optional String attribute Descr.
	 */
	String getOptionalDescr();

	/**
	 *	Set the optional String attribute Descr.
	 *
	 *	@param value The optional String attribute Descr value to be applied.
	 */
	void setOptionalDescr(String value);

	/**
	 *	Get the optional String attribute RevisionString.
	 *
	 *	@return	The optional String attribute RevisionString.
	 */
	String getOptionalRevisionString();

	/**
	 *	Set the optional String attribute RevisionString.
	 *
	 *	@param value The optional String attribute RevisionString value to be applied.
	 */
	void setOptionalRevisionString(String value);

	public void copyRecToOrig();
	public void copyOrigToRec();

}
