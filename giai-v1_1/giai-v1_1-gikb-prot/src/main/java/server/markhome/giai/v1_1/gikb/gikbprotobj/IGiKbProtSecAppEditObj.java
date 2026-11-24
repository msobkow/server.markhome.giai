// Description: Java 25 Protected Instance Edit Object interface for GiKb SecApp.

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

public interface IGiKbProtSecAppEditObj
	extends IGiKbProtSecAppObj
{
	/*
	 *	Get the original for this edition as the base type for the class hierarchy.
	 *
	 *	@return The original, non-modifiable instance as a base IGiKbProtSecAppObj.
	 */
	IGiKbProtSecAppObj getOrig();

	/*
	 *	Get the original for this edition cast as the specified type.
	 *
	 *	@return The original, non-modifiable instance cast to a IGiKbProtSecAppObj.
	 */
	IGiKbProtSecAppObj getOrigAsSecApp();

	/*
	 *	create() may return a different instance than the
	 *	one used to invoke the operation.  All future references
	 *	should be to the returned instance, not the original
	 *	invoker.  You should lose all references to the original
	 *	invoker.
	 *
	 *	@return The created instance.
	 */
	IGiKbProtSecAppObj create();

	/*
	 *	Update the instance.
	 */
	IGiKbProtSecAppEditObj update();

	/*
	 *	Delete the instance.
	 */
	IGiKbProtSecAppEditObj deleteInstance();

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
	 *	Get the IGiKbProtClusterObj instance referenced by the Cluster key.
	 *
	 *	@return	The IGiKbProtClusterObj instance referenced by the Cluster key.
	 */
	IGiKbProtClusterObj getRequiredContainerCluster();

	/**
	 *	Get the required IGiKbProtClusterObj instance referenced by the Cluster key.
	 *
	 *	@return	The required IGiKbProtClusterObj instance referenced by the Cluster key.
	 */
	IGiKbProtClusterObj getRequiredContainerCluster( boolean forceRead );

	/**
	 *	Set the IGiKbProtClusterObj instance referenced by the Cluster key.
	 *
	 *	@param	value	the IGiKbProtClusterObj instance to be referenced by the Cluster key.
	 */
	void setRequiredContainerCluster( IGiKbProtClusterObj value );

	/**
	 *	Get a list IGiKbProtSecFormObj instances referenced by the Form key.
	 *
	 *	@return	The (potentially empty) list of IGiKbProtSecFormObj instances referenced by the Form key.
	 */
	List<IGiKbProtSecFormObj> getOptionalComponentsForm();

	/**
	 *	Get the required long attribute ClusterId.
	 *
	 *	@return	The required long attribute ClusterId.
	 */
	long getRequiredClusterId();

	/**
	 *	Get the required int attribute SecAppId.
	 *
	 *	@return	The required int attribute SecAppId.
	 */
	int getRequiredSecAppId();

	/**
	 *	Set the required int attribute SecAppId.
	 *
	 *	@param value The required int attribute SecAppId value to be applied.
	 */
	void setRequiredSecAppId(int value);

	/**
	 *	Get the required String attribute JEEMountName.
	 *
	 *	@return	The required String attribute JEEMountName.
	 */
	String getRequiredJEEMountName();

	/**
	 *	Set the required String attribute JEEMountName.
	 *
	 *	@param value The required String attribute JEEMountName value to be applied.
	 */
	void setRequiredJEEMountName(String value);

	public void copyRecToOrig();
	public void copyOrigToRec();

}
