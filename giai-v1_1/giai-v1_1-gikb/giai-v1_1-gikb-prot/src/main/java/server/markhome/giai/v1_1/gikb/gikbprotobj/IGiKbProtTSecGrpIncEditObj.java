// Description: Java 25 Protected Instance Edit Object interface for GiKb TSecGrpInc.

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

public interface IGiKbProtTSecGrpIncEditObj
	extends IGiKbProtTSecGrpIncObj
{
	/*
	 *	Get the original for this edition as the base type for the class hierarchy.
	 *
	 *	@return The original, non-modifiable instance as a base IGiKbProtTSecGrpIncObj.
	 */
	IGiKbProtTSecGrpIncObj getOrig();

	/*
	 *	Get the original for this edition cast as the specified type.
	 *
	 *	@return The original, non-modifiable instance cast to a IGiKbProtTSecGrpIncObj.
	 */
	IGiKbProtTSecGrpIncObj getOrigAsTSecGrpInc();

	/*
	 *	create() may return a different instance than the
	 *	one used to invoke the operation.  All future references
	 *	should be to the returned instance, not the original
	 *	invoker.  You should lose all references to the original
	 *	invoker.
	 *
	 *	@return The created instance.
	 */
	IGiKbProtTSecGrpIncObj create();

	/*
	 *	Update the instance.
	 */
	IGiKbProtTSecGrpIncEditObj update();

	/*
	 *	Delete the instance.
	 */
	IGiKbProtTSecGrpIncEditObj deleteInstance();

	/**
	 *	Set the user who created this instance.
	 *
	 *	@param	value	The IGiKbProtSecUserObj instance who created this instance.
	 */
	void setCreatedBy( IGiKbProtSecUserObj value );

	/**
	 *	Set the Calendar date-time this instance was created.
	 *
	 *	@param	value	The Calendar value for the create time of the instance.
	 */
	void setCreatedAt( LocalDateTime value );

	/**
	 *	Set the user who updated this instance.
	 *
	 *	@param	value	The IGiKbProtSecUserObj instance who updated this instance.
	 */
	void setUpdatedBy( IGiKbProtSecUserObj value );

	/**
	 *	Set the Calendar date-time this instance was updated.
	 *
	 *	@param	value	The Calendar value for the create time of the instance.
	 */
	void setUpdatedAt( LocalDateTime value );

	/**
	 *	Get the IGiKbProtTenantObj instance referenced by the Tenant key.
	 *
	 *	@return	The IGiKbProtTenantObj instance referenced by the Tenant key.
	 */
	IGiKbProtTenantObj getRequiredOwnerTenant();

	/**
	 *	Get the required IGiKbProtTenantObj instance referenced by the Tenant key.
	 *
	 *	@return	The required IGiKbProtTenantObj instance referenced by the Tenant key.
	 */
	IGiKbProtTenantObj getRequiredOwnerTenant( boolean forceRead );

	/**
	 *	Set the IGiKbProtTenantObj instance referenced by the Tenant key.
	 *
	 *	@param	value	the IGiKbProtTenantObj instance to be referenced by the Tenant key.
	 */
	void setRequiredOwnerTenant( IGiKbProtTenantObj value );

	/**
	 *	Get the IGiKbProtTSecGroupObj instance referenced by the Group key.
	 *
	 *	@return	The IGiKbProtTSecGroupObj instance referenced by the Group key.
	 */
	IGiKbProtTSecGroupObj getRequiredContainerGroup();

	/**
	 *	Get the required IGiKbProtTSecGroupObj instance referenced by the Group key.
	 *
	 *	@return	The required IGiKbProtTSecGroupObj instance referenced by the Group key.
	 */
	IGiKbProtTSecGroupObj getRequiredContainerGroup( boolean forceRead );

	/**
	 *	Set the IGiKbProtTSecGroupObj instance referenced by the Group key.
	 *
	 *	@param	value	the IGiKbProtTSecGroupObj instance to be referenced by the Group key.
	 */
	void setRequiredContainerGroup( IGiKbProtTSecGroupObj value );

	/**
	 *	Get the IGiKbProtTSecGroupObj instance referenced by the SubGroup key.
	 *
	 *	@return	The IGiKbProtTSecGroupObj instance referenced by the SubGroup key.
	 */
	IGiKbProtTSecGroupObj getRequiredParentSubGroup();

	/**
	 *	Get the required IGiKbProtTSecGroupObj instance referenced by the SubGroup key.
	 *
	 *	@return	The required IGiKbProtTSecGroupObj instance referenced by the SubGroup key.
	 */
	IGiKbProtTSecGroupObj getRequiredParentSubGroup( boolean forceRead );

	/**
	 *	Set the IGiKbProtTSecGroupObj instance referenced by the SubGroup key.
	 *
	 *	@param	value	the IGiKbProtTSecGroupObj instance to be referenced by the SubGroup key.
	 */
	void setRequiredParentSubGroup( IGiKbProtTSecGroupObj value );

	/**
	 *	Get the required long attribute TenantId.
	 *
	 *	@return	The required long attribute TenantId.
	 */
	long getRequiredTenantId();

	/**
	 *	Get the required long attribute TSecGrpIncId.
	 *
	 *	@return	The required long attribute TSecGrpIncId.
	 */
	long getRequiredTSecGrpIncId();

	/**
	 *	Set the required long attribute TSecGrpIncId.
	 *
	 *	@param value The required long attribute TSecGrpIncId value to be applied.
	 */
	void setRequiredTSecGrpIncId(long value);

	/**
	 *	Get the required int attribute TSecGroupId.
	 *
	 *	@return	The required int attribute TSecGroupId.
	 */
	int getRequiredTSecGroupId();

	/**
	 *	Get the required int attribute IncludeGroupId.
	 *
	 *	@return	The required int attribute IncludeGroupId.
	 */
	int getRequiredIncludeGroupId();

	public void copyRecToOrig();
	public void copyOrigToRec();

}
