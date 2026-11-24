// Description: Java 25 Instance Edit Object interface for GiKb Tenant.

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

public interface IGiKbTenantEditObj
	extends IGiKbTenantObj
{
	/*
	 *	Get the original for this edition as the base type for the class hierarchy.
	 *
	 *	@return The original, non-modifiable instance as a base IGiKbTenantObj.
	 */
	IGiKbTenantObj getOrig();

	/*
	 *	Get the original for this edition cast as the specified type.
	 *
	 *	@return The original, non-modifiable instance cast to a IGiKbTenantObj.
	 */
	IGiKbTenantObj getOrigAsTenant();

	/*
	 *	create() may return a different instance than the
	 *	one used to invoke the operation.  All future references
	 *	should be to the returned instance, not the original
	 *	invoker.  You should lose all references to the original
	 *	invoker.
	 *
	 *	@return The created instance.
	 */
	IGiKbTenantObj create();

	/*
	 *	Update the instance.
	 */
	GiKbTenantEditObj update();

	/*
	 *	Delete the instance.
	 */
	GiKbTenantEditObj deleteInstance();

	/**
	 *	Set the user who created this instance.
	 *
	 *	@param	value	The IGiKbSecUserObj instance who created this instance.
	 */
	void setCreatedBy( IGiKbSecUserObj value );

	/**
	 *	Set the Calendar date-time this instance was created.
	 *
	 *	@param	value	The Calendar value for the create time of the instance.
	 */
	void setCreatedAt( LocalDateTime value );

	/**
	 *	Set the user who updated this instance.
	 *
	 *	@param	value	The IGiKbSecUserObj instance who updated this instance.
	 */
	void setUpdatedBy( IGiKbSecUserObj value );

	/**
	 *	Set the Calendar date-time this instance was updated.
	 *
	 *	@param	value	The Calendar value for the create time of the instance.
	 */
	void setUpdatedAt( LocalDateTime value );

	/**
	 *	Get the IGiKbClusterObj instance referenced by the Cluster key.
	 *
	 *	@return	The IGiKbClusterObj instance referenced by the Cluster key.
	 */
	IGiKbClusterObj getRequiredContainerCluster();

	/**
	 *	Get the required IGiKbClusterObj instance referenced by the Cluster key.
	 *
	 *	@return	The required IGiKbClusterObj instance referenced by the Cluster key.
	 */
	IGiKbClusterObj getRequiredContainerCluster( boolean forceRead );

	/**
	 *	Set the IGiKbClusterObj instance referenced by the Cluster key.
	 *
	 *	@param	value	the IGiKbClusterObj instance to be referenced by the Cluster key.
	 */
	void setRequiredContainerCluster( IGiKbClusterObj value );

	/**
	 *	Get a list IGiKbTSecGroupObj instances referenced by the TSecGroup key.
	 *
	 *	@return	The (potentially empty) list of IGiKbTSecGroupObj instances referenced by the TSecGroup key.
	 */
	List<IGiKbTSecGroupObj> getOptionalComponentsTSecGroup();

	/**
	 *	Get a list IGiKbRuleCartObj instances referenced by the RuleCart key.
	 *
	 *	@return	The (potentially empty) list of IGiKbRuleCartObj instances referenced by the RuleCart key.
	 */
	List<IGiKbRuleCartObj> getOptionalComponentsRuleCart();

	/**
	 *	Get the required long attribute ClusterId.
	 *
	 *	@return	The required long attribute ClusterId.
	 */
	long getRequiredClusterId();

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
	 *	Get the required String attribute TenantName.
	 *
	 *	@return	The required String attribute TenantName.
	 */
	String getRequiredTenantName();

	/**
	 *	Set the required String attribute TenantName.
	 *
	 *	@param value The required String attribute TenantName value to be applied.
	 */
	void setRequiredTenantName(String value);

	public void copyRecToOrig();
	public void copyOrigToRec();

}
