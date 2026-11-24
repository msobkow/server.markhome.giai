// Description: Java 25 Public Instance Edit Object interface for GiKb SecDevice.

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

public interface IGiKbPubSecDeviceEditObj
	extends IGiKbPubSecDeviceObj
{
	/*
	 *	Get the original for this edition as the base type for the class hierarchy.
	 *
	 *	@return The original, non-modifiable instance as a base IGiKbPubSecDeviceObj.
	 */
	IGiKbPubSecDeviceObj getOrig();

	/*
	 *	Get the original for this edition cast as the specified type.
	 *
	 *	@return The original, non-modifiable instance cast to a IGiKbPubSecDeviceObj.
	 */
	IGiKbPubSecDeviceObj getOrigAsSecDevice();

	/*
	 *	create() may return a different instance than the
	 *	one used to invoke the operation.  All future references
	 *	should be to the returned instance, not the original
	 *	invoker.  You should lose all references to the original
	 *	invoker.
	 *
	 *	@return The created instance.
	 */
	IGiKbPubSecDeviceObj create();

	/*
	 *	Update the instance.
	 */
	IGiKbPubSecDeviceEditObj update();

	/*
	 *	Delete the instance.
	 */
	IGiKbPubSecDeviceEditObj deleteInstance();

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
	 *	Get the IGiKbPubSecUserObj instance referenced by the SecUser key.
	 *
	 *	@return	The IGiKbPubSecUserObj instance referenced by the SecUser key.
	 */
	IGiKbPubSecUserObj getRequiredContainerSecUser();

	/**
	 *	Get the required IGiKbPubSecUserObj instance referenced by the SecUser key.
	 *
	 *	@return	The required IGiKbPubSecUserObj instance referenced by the SecUser key.
	 */
	IGiKbPubSecUserObj getRequiredContainerSecUser( boolean forceRead );

	/**
	 *	Set the IGiKbPubSecUserObj instance referenced by the SecUser key.
	 *
	 *	@param	value	the IGiKbPubSecUserObj instance to be referenced by the SecUser key.
	 */
	void setRequiredContainerSecUser( IGiKbPubSecUserObj value );

	/**
	 *	Get the required UUID attribute SecUserId.
	 *
	 *	@return	The required UUID attribute SecUserId.
	 */
	UUID getRequiredSecUserId();

	/**
	 *	Get the required String attribute DevName.
	 *
	 *	@return	The required String attribute DevName.
	 */
	String getRequiredDevName();

	/**
	 *	Set the required String attribute DevName.
	 *
	 *	@param value The required String attribute DevName value to be applied.
	 */
	void setRequiredDevName(String value);

	/**
	 *	Get the optional String attribute PubKey.
	 *
	 *	@return	The optional String attribute PubKey.
	 */
	String getOptionalPubKey();

	/**
	 *	Set the optional String attribute PubKey.
	 *
	 *	@param value The optional String attribute PubKey value to be applied.
	 */
	void setOptionalPubKey(String value);

	public void copyRecToOrig();
	public void copyOrigToRec();

}
