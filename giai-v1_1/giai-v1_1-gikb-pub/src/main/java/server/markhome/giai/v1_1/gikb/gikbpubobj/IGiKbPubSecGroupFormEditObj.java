// Description: Java 25 Public Instance Edit Object interface for GiKb SecGroupForm.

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

package server.markhome.giai.v1_1.gikb.gikbpubobj;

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

public interface IGiKbPubSecGroupFormEditObj
	extends IGiKbPubSecGroupFormObj
{
	/*
	 *	Get the original for this edition as the base type for the class hierarchy.
	 *
	 *	@return The original, non-modifiable instance as a base IGiKbPubSecGroupFormObj.
	 */
	IGiKbPubSecGroupFormObj getOrig();

	/*
	 *	Get the original for this edition cast as the specified type.
	 *
	 *	@return The original, non-modifiable instance cast to a IGiKbPubSecGroupFormObj.
	 */
	IGiKbPubSecGroupFormObj getOrigAsSecGroupForm();

	/*
	 *	create() may return a different instance than the
	 *	one used to invoke the operation.  All future references
	 *	should be to the returned instance, not the original
	 *	invoker.  You should lose all references to the original
	 *	invoker.
	 *
	 *	@return The created instance.
	 */
	IGiKbPubSecGroupFormObj create();

	/*
	 *	Update the instance.
	 */
	IGiKbPubSecGroupFormEditObj update();

	/*
	 *	Delete the instance.
	 */
	IGiKbPubSecGroupFormEditObj deleteInstance();

	/**
	 *	Set the user who created this instance.
	 *
	 *	@param	value	The IGiKbPubSecUserObj instance who created this instance.
	 */
	void setCreatedBy( IGiKbPubSecUserObj value );

	/**
	 *	Set the Calendar date-time this instance was created.
	 *
	 *	@param	value	The Calendar value for the create time of the instance.
	 */
	void setCreatedAt( LocalDateTime value );

	/**
	 *	Set the user who updated this instance.
	 *
	 *	@param	value	The IGiKbPubSecUserObj instance who updated this instance.
	 */
	void setUpdatedBy( IGiKbPubSecUserObj value );

	/**
	 *	Set the Calendar date-time this instance was updated.
	 *
	 *	@param	value	The Calendar value for the create time of the instance.
	 */
	void setUpdatedAt( LocalDateTime value );

	/**
	 *	Get the IGiKbPubClusterObj instance referenced by the Cluster key.
	 *
	 *	@return	The IGiKbPubClusterObj instance referenced by the Cluster key.
	 */
	IGiKbPubClusterObj getRequiredOwnerCluster();

	/**
	 *	Get the required IGiKbPubClusterObj instance referenced by the Cluster key.
	 *
	 *	@return	The required IGiKbPubClusterObj instance referenced by the Cluster key.
	 */
	IGiKbPubClusterObj getRequiredOwnerCluster( boolean forceRead );

	/**
	 *	Set the IGiKbPubClusterObj instance referenced by the Cluster key.
	 *
	 *	@param	value	the IGiKbPubClusterObj instance to be referenced by the Cluster key.
	 */
	void setRequiredOwnerCluster( IGiKbPubClusterObj value );

	/**
	 *	Get the IGiKbPubSecGroupObj instance referenced by the Group key.
	 *
	 *	@return	The IGiKbPubSecGroupObj instance referenced by the Group key.
	 */
	IGiKbPubSecGroupObj getRequiredContainerGroup();

	/**
	 *	Get the required IGiKbPubSecGroupObj instance referenced by the Group key.
	 *
	 *	@return	The required IGiKbPubSecGroupObj instance referenced by the Group key.
	 */
	IGiKbPubSecGroupObj getRequiredContainerGroup( boolean forceRead );

	/**
	 *	Set the IGiKbPubSecGroupObj instance referenced by the Group key.
	 *
	 *	@param	value	the IGiKbPubSecGroupObj instance to be referenced by the Group key.
	 */
	void setRequiredContainerGroup( IGiKbPubSecGroupObj value );

	/**
	 *	Get the IGiKbPubSecAppObj instance referenced by the App key.
	 *
	 *	@return	The IGiKbPubSecAppObj instance referenced by the App key.
	 */
	IGiKbPubSecAppObj getRequiredParentApp();

	/**
	 *	Get the required IGiKbPubSecAppObj instance referenced by the App key.
	 *
	 *	@return	The required IGiKbPubSecAppObj instance referenced by the App key.
	 */
	IGiKbPubSecAppObj getRequiredParentApp( boolean forceRead );

	/**
	 *	Set the IGiKbPubSecAppObj instance referenced by the App key.
	 *
	 *	@param	value	the IGiKbPubSecAppObj instance to be referenced by the App key.
	 */
	void setRequiredParentApp( IGiKbPubSecAppObj value );

	/**
	 *	Get the IGiKbPubSecFormObj instance referenced by the Form key.
	 *
	 *	@return	The IGiKbPubSecFormObj instance referenced by the Form key.
	 */
	IGiKbPubSecFormObj getRequiredParentForm();

	/**
	 *	Get the required IGiKbPubSecFormObj instance referenced by the Form key.
	 *
	 *	@return	The required IGiKbPubSecFormObj instance referenced by the Form key.
	 */
	IGiKbPubSecFormObj getRequiredParentForm( boolean forceRead );

	/**
	 *	Set the IGiKbPubSecFormObj instance referenced by the Form key.
	 *
	 *	@param	value	the IGiKbPubSecFormObj instance to be referenced by the Form key.
	 */
	void setRequiredParentForm( IGiKbPubSecFormObj value );

	/**
	 *	Get the required long attribute ClusterId.
	 *
	 *	@return	The required long attribute ClusterId.
	 */
	long getRequiredClusterId();

	/**
	 *	Get the required long attribute SecGroupFormId.
	 *
	 *	@return	The required long attribute SecGroupFormId.
	 */
	long getRequiredSecGroupFormId();

	/**
	 *	Set the required long attribute SecGroupFormId.
	 *
	 *	@param value The required long attribute SecGroupFormId value to be applied.
	 */
	void setRequiredSecGroupFormId(long value);

	/**
	 *	Get the required int attribute SecGroupId.
	 *
	 *	@return	The required int attribute SecGroupId.
	 */
	int getRequiredSecGroupId();

	/**
	 *	Get the required int attribute SecAppId.
	 *
	 *	@return	The required int attribute SecAppId.
	 */
	int getRequiredSecAppId();

	/**
	 *	Get the required int attribute SecFormId.
	 *
	 *	@return	The required int attribute SecFormId.
	 */
	int getRequiredSecFormId();

	public void copyRecToOrig();
	public void copyOrigToRec();

}
