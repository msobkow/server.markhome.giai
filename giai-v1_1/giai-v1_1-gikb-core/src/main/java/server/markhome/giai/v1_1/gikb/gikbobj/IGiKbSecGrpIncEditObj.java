// Description: Java 25 Instance Edit Object interface for GiKb SecGrpInc.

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

public interface IGiKbSecGrpIncEditObj
	extends IGiKbSecGrpIncObj
{
	/*
	 *	Get the original for this edition as the base type for the class hierarchy.
	 *
	 *	@return The original, non-modifiable instance as a base IGiKbSecGrpIncObj.
	 */
	IGiKbSecGrpIncObj getOrig();

	/*
	 *	Get the original for this edition cast as the specified type.
	 *
	 *	@return The original, non-modifiable instance cast to a IGiKbSecGrpIncObj.
	 */
	IGiKbSecGrpIncObj getOrigAsSecGrpInc();

	/*
	 *	create() may return a different instance than the
	 *	one used to invoke the operation.  All future references
	 *	should be to the returned instance, not the original
	 *	invoker.  You should lose all references to the original
	 *	invoker.
	 *
	 *	@return The created instance.
	 */
	IGiKbSecGrpIncObj create();

	/*
	 *	Update the instance.
	 */
	GiKbSecGrpIncEditObj update();

	/*
	 *	Delete the instance.
	 */
	GiKbSecGrpIncEditObj deleteInstance();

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
	IGiKbClusterObj getRequiredOwnerCluster();

	/**
	 *	Get the required IGiKbClusterObj instance referenced by the Cluster key.
	 *
	 *	@return	The required IGiKbClusterObj instance referenced by the Cluster key.
	 */
	IGiKbClusterObj getRequiredOwnerCluster( boolean forceRead );

	/**
	 *	Set the IGiKbClusterObj instance referenced by the Cluster key.
	 *
	 *	@param	value	the IGiKbClusterObj instance to be referenced by the Cluster key.
	 */
	void setRequiredOwnerCluster( IGiKbClusterObj value );

	/**
	 *	Get the IGiKbSecGroupObj instance referenced by the Group key.
	 *
	 *	@return	The IGiKbSecGroupObj instance referenced by the Group key.
	 */
	IGiKbSecGroupObj getRequiredContainerGroup();

	/**
	 *	Get the required IGiKbSecGroupObj instance referenced by the Group key.
	 *
	 *	@return	The required IGiKbSecGroupObj instance referenced by the Group key.
	 */
	IGiKbSecGroupObj getRequiredContainerGroup( boolean forceRead );

	/**
	 *	Set the IGiKbSecGroupObj instance referenced by the Group key.
	 *
	 *	@param	value	the IGiKbSecGroupObj instance to be referenced by the Group key.
	 */
	void setRequiredContainerGroup( IGiKbSecGroupObj value );

	/**
	 *	Get the IGiKbSecGroupObj instance referenced by the SubGroup key.
	 *
	 *	@return	The IGiKbSecGroupObj instance referenced by the SubGroup key.
	 */
	IGiKbSecGroupObj getRequiredParentSubGroup();

	/**
	 *	Get the required IGiKbSecGroupObj instance referenced by the SubGroup key.
	 *
	 *	@return	The required IGiKbSecGroupObj instance referenced by the SubGroup key.
	 */
	IGiKbSecGroupObj getRequiredParentSubGroup( boolean forceRead );

	/**
	 *	Set the IGiKbSecGroupObj instance referenced by the SubGroup key.
	 *
	 *	@param	value	the IGiKbSecGroupObj instance to be referenced by the SubGroup key.
	 */
	void setRequiredParentSubGroup( IGiKbSecGroupObj value );

	/**
	 *	Get the required long attribute ClusterId.
	 *
	 *	@return	The required long attribute ClusterId.
	 */
	long getRequiredClusterId();

	/**
	 *	Get the required long attribute SecGrpIncId.
	 *
	 *	@return	The required long attribute SecGrpIncId.
	 */
	long getRequiredSecGrpIncId();

	/**
	 *	Set the required long attribute SecGrpIncId.
	 *
	 *	@param value The required long attribute SecGrpIncId value to be applied.
	 */
	void setRequiredSecGrpIncId(long value);

	/**
	 *	Get the required int attribute SecGroupId.
	 *
	 *	@return	The required int attribute SecGroupId.
	 */
	int getRequiredSecGroupId();

	/**
	 *	Get the required int attribute IncludeGroupId.
	 *
	 *	@return	The required int attribute IncludeGroupId.
	 */
	int getRequiredIncludeGroupId();

	public void copyRecToOrig();
	public void copyOrigToRec();

}
