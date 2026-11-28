// Description: Java 25 Protected Instance Edit Object interface for GiKb SecUser.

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

public interface IGiKbProtSecUserEditObj
	extends IGiKbProtSecUserObj
{
	/*
	 *	Get the original for this edition as the base type for the class hierarchy.
	 *
	 *	@return The original, non-modifiable instance as a base IGiKbProtSecUserObj.
	 */
	IGiKbProtSecUserObj getOrig();

	/*
	 *	Get the original for this edition cast as the specified type.
	 *
	 *	@return The original, non-modifiable instance cast to a IGiKbProtSecUserObj.
	 */
	IGiKbProtSecUserObj getOrigAsSecUser();

	/*
	 *	create() may return a different instance than the
	 *	one used to invoke the operation.  All future references
	 *	should be to the returned instance, not the original
	 *	invoker.  You should lose all references to the original
	 *	invoker.
	 *
	 *	@return The created instance.
	 */
	IGiKbProtSecUserObj create();

	/*
	 *	Update the instance.
	 */
	IGiKbProtSecUserEditObj update();

	/*
	 *	Delete the instance.
	 */
	IGiKbProtSecUserEditObj deleteInstance();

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
	 *	Get a list IGiKbProtSecDeviceObj instances referenced by the SecDev key.
	 *
	 *	@return	The (potentially empty) list of IGiKbProtSecDeviceObj instances referenced by the SecDev key.
	 */
	List<IGiKbProtSecDeviceObj> getOptionalComponentsSecDev();

	/**
	 *	Get the IGiKbProtSecDeviceObj instance referenced by the DefDev key.
	 *
	 *	@return	The IGiKbProtSecDeviceObj instance referenced by the DefDev key.
	 */
	IGiKbProtSecDeviceObj getOptionalLookupDefDev();

	/**
	 *	Get the optional IGiKbProtSecDeviceObj instance referenced by the DefDev key.
	 *
	 *	@return	The optional IGiKbProtSecDeviceObj instance referenced by the DefDev key.
	 */
	IGiKbProtSecDeviceObj getOptionalLookupDefDev( boolean forceRead );

	/**
	 *	Set the IGiKbProtSecDeviceObj instance referenced by the DefDev key.
	 *
	 *	@param	value	the IGiKbProtSecDeviceObj instance to be referenced by the DefDev key.
	 */
	void setOptionalLookupDefDev( IGiKbProtSecDeviceObj value );

	/**
	 *	Get a list IGiKbProtSecSessionObj instances referenced by the SecSess key.
	 *
	 *	@return	The (potentially empty) list of IGiKbProtSecSessionObj instances referenced by the SecSess key.
	 */
	List<IGiKbProtSecSessionObj> getOptionalComponentsSecSess();

	/**
	 *	Get a list IGiKbProtSecSessionObj instances referenced by the SecProxy key.
	 *
	 *	@return	The (potentially empty) list of IGiKbProtSecSessionObj instances referenced by the SecProxy key.
	 */
	List<IGiKbProtSecSessionObj> getOptionalChildrenSecProxy();

	/**
	 *	Get a list IGiKbProtSecGrpMembObj instances referenced by the SecGrpMemb key.
	 *
	 *	@return	The (potentially empty) list of IGiKbProtSecGrpMembObj instances referenced by the SecGrpMemb key.
	 */
	List<IGiKbProtSecGrpMembObj> getOptionalChildrenSecGrpMemb();

	/**
	 *	Get a list IGiKbProtTSecGrpMembObj instances referenced by the TSecGrpMemb key.
	 *
	 *	@return	The (potentially empty) list of IGiKbProtTSecGrpMembObj instances referenced by the TSecGrpMemb key.
	 */
	List<IGiKbProtTSecGrpMembObj> getOptionalChildrenTSecGrpMemb();

	/**
	 *	Get the required UUID attribute SecUserId.
	 *
	 *	@return	The required UUID attribute SecUserId.
	 */
	UUID getRequiredSecUserId();

	/**
	 *	Set the required UUID attribute SecUserId.
	 *
	 *	@param value The required UUID attribute SecUserId value to be applied.
	 */
	void setRequiredSecUserId(UUID value);

	/**
	 *	Get the required String attribute LoginId.
	 *
	 *	@return	The required String attribute LoginId.
	 */
	String getRequiredLoginId();

	/**
	 *	Set the required String attribute LoginId.
	 *
	 *	@param value The required String attribute LoginId value to be applied.
	 */
	void setRequiredLoginId(String value);

	/**
	 *	Get the required String attribute EMailAddress.
	 *
	 *	@return	The required String attribute EMailAddress.
	 */
	String getRequiredEMailAddress();

	/**
	 *	Set the required String attribute EMailAddress.
	 *
	 *	@param value The required String attribute EMailAddress value to be applied.
	 */
	void setRequiredEMailAddress(String value);

	/**
	 *	Get the optional UUID attribute EMailConfirmUuid.
	 *
	 *	@return	The optional UUID attribute EMailConfirmUuid.
	 */
	UUID getOptionalEMailConfirmUuid();

	/**
	 *	Set the optional UUID attribute EMailConfirmUuid.
	 *
	 *	@param value The optional UUID attribute EMailConfirmUuid value to be applied.
	 */
	void setOptionalEMailConfirmUuid(UUID value);

	/**
	 *	Get the optional UUID attribute DfltDevUserId.
	 *
	 *	@return	The optional UUID attribute DfltDevUserId.
	 */
	UUID getOptionalDfltDevUserId();

	/**
	 *	Get the optional String attribute DfltDevName.
	 *
	 *	@return	The optional String attribute DfltDevName.
	 */
	String getOptionalDfltDevName();

	/**
	 *	Get the required String attribute PasswordHash.
	 *
	 *	@return	The required String attribute PasswordHash.
	 */
	String getRequiredPasswordHash();

	/**
	 *	Set the required String attribute PasswordHash.
	 *
	 *	@param value The required String attribute PasswordHash value to be applied.
	 */
	void setRequiredPasswordHash(String value);

	/**
	 *	Get the optional UUID attribute PasswordResetUuid.
	 *
	 *	@return	The optional UUID attribute PasswordResetUuid.
	 */
	UUID getOptionalPasswordResetUuid();

	/**
	 *	Set the optional UUID attribute PasswordResetUuid.
	 *
	 *	@param value The optional UUID attribute PasswordResetUuid value to be applied.
	 */
	void setOptionalPasswordResetUuid(UUID value);

	public void copyRecToOrig();
	public void copyOrigToRec();

}
