// Description: Java 25 Object interface for GiKbPub SecUser.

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
import server.markhome.giai.v1_1.gikb.gikbpub.*;

public interface IGiKbPubSecUserObj
	extends ICFAnyObj
{
	/**
	 *	Initially, the class code for an object is IGiKbPubSecUser.CLASS_CODE, but the Obj layer relies on class code translation to map those
	 *	backing store entities to a runtime set of front-facing classcodes that the clients download and use when talking to the server implementing this code base.
	 *
	 *	@return The runtime class code used by this object. Only after the system is fully booted are these values stable and reliable.
	 */
	int getClassCode();
	/**
	 *	Get the user who created this instance.
	 *
	 *	@return	The IGiKbPubSecUserObj instance who created this instance.
	 */
	IGiKbPubSecUserObj getCreatedBy();

	/**
	 *	Get the LocalDateTime this instance was created.
	 *
	 *	@return	The LocalDateTime value for the creation time of the instance.
	 */
	LocalDateTime getCreatedAt();

	/**
	 *	Get the user who updated this instance.
	 *
	 *	@return	The IGiKbPubSecUserObj instance who updated this instance.
	 */
	IGiKbPubSecUserObj getUpdatedBy();

	/**
	 *	Get the LocalDateTime date-time this instance was updated.
	 *
	 *	@return	The LocalDateTime value for the create time of the instance.
	 */
	LocalDateTime getUpdatedAt();
	/**
	 *	Realise this instance of a SecUser.
	 *
	 *	@return	GiKbPubSecUserObj instance which should be subsequently referenced.
	 */
	IGiKbPubSecUserObj realise();

	/**
	 *	Forget this instance from the cache.
	 *	<p>
	 *	This method should only be invoked by implementation internals.
	 */
	void forget();

	/**
	 *	Re-read this instance by it's primary key.
	 *
	 *	@return	IGiKbPubSecUserObj the reference to the cached or read (realised) instance.
	 */
	IGiKbPubSecUserObj read();

	/**
	 *	Re-read this instance by it's primary key.
	 *
	 *	@return	IGiKbPubSecUserObj the reference to the cached or read (realised) instance.
	 */
	IGiKbPubSecUserObj read( boolean forceRead );

	/**
	 *	Initialize and return a locked edition of this SecUser instance.
	 *
	 *	@return	The newly locked IGiKbPubSecUserEditObj edition of this instance.
	 */
	IGiKbPubSecUserEditObj beginEdit();

	/**
	 *	End this edition of this SecUser instance.
	 *
	 *	@throws	CFNotSupportedException if you try to end a read-only view.
	 */
	void endEdit();

	/**
	 *	Get the current edition of this SecUser instance.
	 *
	 *	@return	The IGiKbPubSecUserEditObj edition of this instance.
	 */
	IGiKbPubSecUserEditObj getEdit();

	/**
	 *	Get the current edition of this SecUser instance as a IGiKbPubSecUserEditObj.
	 *
	 *	@return	The IGiKbPubSecUserEditObj edition of this instance.
	 */
	IGiKbPubSecUserEditObj getEditAsSecUser();

	/**
	 *	Get the IGiKbPubSecUserTableObj table cache which manages this instance.
	 *
	 *	@return	IGiKbPubSecUserTableObj table cache which manages this instance.
	 */
	IGiKbPubSecUserTableObj getSecUserTable();

	/**
	 *	Get the IGiKbPubSchemaObj schema cache which manages this instance.
	 *
	 *	@return	IGiKbPubSchemaObj schema cache which manages this instance.
	 */
	IGiKbPubSchemaObj getSchema();

	/**
	 *	Set the IGiKbPubSchemaObj schema cache which manages this instance.
	 *	Should only be used to install overloads of the buff implementation wired specifically to a transport implementation
	 *	that eventually hits a server running a JPA backend.
	 *
	 *	@param schema	IGiKbPubSchemaObj schema cache which manages this instance.
	 */
	void setSchema(IGiKbPubSchemaObj schema);

	/**
	 *	Get the IGiKbPubSecUser instance which currently backs this instance.
	 *	<p>
	 *	This value <i>will</i> change for read-only instances, so you should
	 *	not hold on to the value as a reference anywhere outside the current call stack.
	 *
	 *	@return	IGiKbPubSecUser instance which currently backs this object.
	 */
	IGiKbPubSecUser getRec();

	/**
	 *	Internal use only.
	 */
	void setRec( IGiKbPubSecUser value );

	/**
	 *	Get the IGiKbPubSecUser instance which currently backs this instance.
	 *	<p>
	 *	This value <i>will</i> change for read-only instances, so you should
	 *	not hold on to the value as a reference anywhere outside the current call stack.
	 *
	 *	@return	IGiKbPubSecUser instance which currently backs this object.
	 */
	IGiKbPubSecUser getSecUserRec();

	/**
	 *	Get the primary key of this instance.
	 *
	 *	@return	UUID primary key for this instance.
	 */
	UUID getPKey();

	/**
	 *	Set the primary key of this instance.
	 *	<p>
	 *	This method should only be invoked by implementation internals.
	 *
	 *	@param UUID primary key value for this instance.
	 */
	void setPKey( UUID value );

	/**
	 *	Is this a new instance?
	 *
	 *	@return	True if this is a new instance, otherwise false if it has
	 *		been read, locked, or created.
	 */
	boolean getIsNew();

	/**
	 *	Indicate whether this is a new instance.
	 *	<p>
	 *	This method should only be used by implementation internals.
	 *
	 *	@param	True if this is a new instance, otherwise false.
	 */
	void setIsNew( boolean value );

	/**
	 *	Get the array of optional IGiKbPubSecDeviceObj array of instances referenced by the SecDev key.
	 *
	 *	@return	The optional IGiKbPubSecDeviceObj[] array of instances referenced by the SecDev key.
	 */
	List<IGiKbPubSecDeviceObj> getOptionalComponentsSecDev();

	/**
	 *	Get the array of optional IGiKbPubSecDeviceObj array of instances referenced by the SecDev key.
	 *
	 *	@return	The optional IGiKbPubSecDeviceObj[] array of instances referenced by the SecDev key.
	 */
	List<IGiKbPubSecDeviceObj> getOptionalComponentsSecDev( boolean forceRead );

	/**
	 *	Get the optional IGiKbPubSecDeviceObj instance referenced by the DefDev key.
	 *
	 *	@return	The optional IGiKbPubSecDeviceObj instance referenced by the DefDev key.
	 */
	IGiKbPubSecDeviceObj getOptionalLookupDefDev();

	/**
	 *	Get the optional IGiKbPubSecDeviceObj instance referenced by the DefDev key.
	 *
	 *	@return	The optional IGiKbPubSecDeviceObj instance referenced by the DefDev key.
	 */
	IGiKbPubSecDeviceObj getOptionalLookupDefDev( boolean forceRead );

	/**
	 *	Get the array of optional IGiKbPubSecSessionObj array of instances referenced by the SecSess key.
	 *
	 *	@return	The optional IGiKbPubSecSessionObj[] array of instances referenced by the SecSess key.
	 */
	List<IGiKbPubSecSessionObj> getOptionalComponentsSecSess();

	/**
	 *	Get the array of optional IGiKbPubSecSessionObj array of instances referenced by the SecSess key.
	 *
	 *	@return	The optional IGiKbPubSecSessionObj[] array of instances referenced by the SecSess key.
	 */
	List<IGiKbPubSecSessionObj> getOptionalComponentsSecSess( boolean forceRead );

	/**
	 *	Get the array of optional IGiKbPubSecSessionObj array of instances referenced by the SecProxy key.
	 *
	 *	@return	The optional IGiKbPubSecSessionObj[] array of instances referenced by the SecProxy key.
	 */
	List<IGiKbPubSecSessionObj> getOptionalChildrenSecProxy();

	/**
	 *	Get the array of optional IGiKbPubSecSessionObj array of instances referenced by the SecProxy key.
	 *
	 *	@return	The optional IGiKbPubSecSessionObj[] array of instances referenced by the SecProxy key.
	 */
	List<IGiKbPubSecSessionObj> getOptionalChildrenSecProxy( boolean forceRead );

	/**
	 *	Get the array of optional IGiKbPubSecGrpMembObj array of instances referenced by the SecGrpMemb key.
	 *
	 *	@return	The optional IGiKbPubSecGrpMembObj[] array of instances referenced by the SecGrpMemb key.
	 */
	List<IGiKbPubSecGrpMembObj> getOptionalChildrenSecGrpMemb();

	/**
	 *	Get the array of optional IGiKbPubSecGrpMembObj array of instances referenced by the SecGrpMemb key.
	 *
	 *	@return	The optional IGiKbPubSecGrpMembObj[] array of instances referenced by the SecGrpMemb key.
	 */
	List<IGiKbPubSecGrpMembObj> getOptionalChildrenSecGrpMemb( boolean forceRead );

	/**
	 *	Get the array of optional IGiKbPubTSecGrpMembObj array of instances referenced by the TSecGrpMemb key.
	 *
	 *	@return	The optional IGiKbPubTSecGrpMembObj[] array of instances referenced by the TSecGrpMemb key.
	 */
	List<IGiKbPubTSecGrpMembObj> getOptionalChildrenTSecGrpMemb();

	/**
	 *	Get the array of optional IGiKbPubTSecGrpMembObj array of instances referenced by the TSecGrpMemb key.
	 *
	 *	@return	The optional IGiKbPubTSecGrpMembObj[] array of instances referenced by the TSecGrpMemb key.
	 */
	List<IGiKbPubTSecGrpMembObj> getOptionalChildrenTSecGrpMemb( boolean forceRead );

	/**
	 *	Get the required UUID attribute SecUserId.
	 *
	 *	@return	The required UUID attribute SecUserId.
	 */
	UUID getRequiredSecUserId();

	/**
	 *	Get the required String attribute LoginId.
	 *
	 *	@return	The required String attribute LoginId.
	 */
	String getRequiredLoginId();

	/**
	 *	Get the required String attribute EMailAddress.
	 *
	 *	@return	The required String attribute EMailAddress.
	 */
	String getRequiredEMailAddress();

	/**
	 *	Get the optional UUID attribute EMailConfirmUuid.
	 *
	 *	@return	The optional UUID attribute EMailConfirmUuid.
	 */
	UUID getOptionalEMailConfirmUuid();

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
	 *	Get the optional UUID attribute PasswordResetUuid.
	 *
	 *	@return	The optional UUID attribute PasswordResetUuid.
	 */
	UUID getOptionalPasswordResetUuid();

	/**
	 *	Internal use only.
	 */
	void copyPKeyToRec();

	/**
	 *	Internal use only.
	 */
	void copyRecToPKey();

}
