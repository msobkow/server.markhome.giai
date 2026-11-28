// Description: Java 25 Instance Edit Object interface for GiKb TSecGrpMemb.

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

public interface IGiKbTSecGrpMembEditObj
	extends IGiKbTSecGrpMembObj
{
	/*
	 *	Get the original for this edition as the base type for the class hierarchy.
	 *
	 *	@return The original, non-modifiable instance as a base IGiKbTSecGrpMembObj.
	 */
	IGiKbTSecGrpMembObj getOrig();

	/*
	 *	Get the original for this edition cast as the specified type.
	 *
	 *	@return The original, non-modifiable instance cast to a IGiKbTSecGrpMembObj.
	 */
	IGiKbTSecGrpMembObj getOrigAsTSecGrpMemb();

	/*
	 *	create() may return a different instance than the
	 *	one used to invoke the operation.  All future references
	 *	should be to the returned instance, not the original
	 *	invoker.  You should lose all references to the original
	 *	invoker.
	 *
	 *	@return The created instance.
	 */
	IGiKbTSecGrpMembObj create();

	/*
	 *	Update the instance.
	 */
	GiKbTSecGrpMembEditObj update();

	/*
	 *	Delete the instance.
	 */
	GiKbTSecGrpMembEditObj deleteInstance();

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
	 *	Get the IGiKbTSecGroupObj instance referenced by the Group key.
	 *
	 *	@return	The IGiKbTSecGroupObj instance referenced by the Group key.
	 */
	IGiKbTSecGroupObj getRequiredContainerGroup();

	/**
	 *	Get the required IGiKbTSecGroupObj instance referenced by the Group key.
	 *
	 *	@return	The required IGiKbTSecGroupObj instance referenced by the Group key.
	 */
	IGiKbTSecGroupObj getRequiredContainerGroup( boolean forceRead );

	/**
	 *	Set the IGiKbTSecGroupObj instance referenced by the Group key.
	 *
	 *	@param	value	the IGiKbTSecGroupObj instance to be referenced by the Group key.
	 */
	void setRequiredContainerGroup( IGiKbTSecGroupObj value );

	/**
	 *	Get the IGiKbSecUserObj instance referenced by the User key.
	 *
	 *	@return	The IGiKbSecUserObj instance referenced by the User key.
	 */
	IGiKbSecUserObj getRequiredParentUser();

	/**
	 *	Get the required IGiKbSecUserObj instance referenced by the User key.
	 *
	 *	@return	The required IGiKbSecUserObj instance referenced by the User key.
	 */
	IGiKbSecUserObj getRequiredParentUser( boolean forceRead );

	/**
	 *	Set the IGiKbSecUserObj instance referenced by the User key.
	 *
	 *	@param	value	the IGiKbSecUserObj instance to be referenced by the User key.
	 */
	void setRequiredParentUser( IGiKbSecUserObj value );

	/**
	 *	Get the required long attribute TenantId.
	 *
	 *	@return	The required long attribute TenantId.
	 */
	long getRequiredTenantId();

	/**
	 *	Get the required long attribute TSecGrpMembId.
	 *
	 *	@return	The required long attribute TSecGrpMembId.
	 */
	long getRequiredTSecGrpMembId();

	/**
	 *	Set the required long attribute TSecGrpMembId.
	 *
	 *	@param value The required long attribute TSecGrpMembId value to be applied.
	 */
	void setRequiredTSecGrpMembId(long value);

	/**
	 *	Get the required int attribute TSecGroupId.
	 *
	 *	@return	The required int attribute TSecGroupId.
	 */
	int getRequiredTSecGroupId();

	/**
	 *	Get the required UUID attribute SecUserId.
	 *
	 *	@return	The required UUID attribute SecUserId.
	 */
	UUID getRequiredSecUserId();

	public void copyRecToOrig();
	public void copyOrigToRec();

}
