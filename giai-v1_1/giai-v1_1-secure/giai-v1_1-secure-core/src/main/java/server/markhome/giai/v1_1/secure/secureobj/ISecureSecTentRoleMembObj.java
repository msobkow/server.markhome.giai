// Description: Java 25 Object interface for Secure SecTentRoleMemb.

/*
 *	server.markhome.giai.Secure
 *
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow
 *	
 *	Guided Intelligence Architecture Implementation 1.1 Secure - Security Services
 *	
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow mark.sobkow@gmail.com
 *	
 *	These files are part of Guided Intelligence Architecture Implementation Security Services.
 *	
 *	Licensed under the Apache License, Version 2.0 (the "License"); you may not use this
 *	file except in compliance with the License.  You may obtain a copy of the License at
 *	
 *	http://www.apache.org/licenses/LICENSE-2.0
 *	
 *	Yorkton Code Fractal Security Services is distributed in the hope that it will be useful,
 *	but WITHOUT ANY WARRANTY; without even the implied warranty of MERCHANTABILITY
 *	or FITNESS FOR A PARTICULAR PURPOSE express or implied unless required by
 *	Canadian Software Standards or International Law or Treaties.
 *	
 *	See the License for the specific language governing permissions and limitations under
 *	the License.
 *	
 */

package server.markhome.giai.v1_1.secure.secureobj;

import java.math.*;
import java.sql.*;
import java.text.*;
import java.time.*;
import java.util.*;
import org.apache.commons.codec.binaryCFCore64;
import org.apache.commons.text.StringEscapeUtils;
import server.markhome.cf.*;
import server.markhome.cf.dbutil.*;
import server.markhome.giai.v1_1.secure.securepub.*;
import server.markhome.giai.v1_1.secure.secureprot.*;
import server.markhome.giai.v1_1.secure.secure.*;
import server.markhome.giai.v1_1.secure.securepubobj.*;
import server.markhome.giai.v1_1.secure.secureprotobj.*;

public interface ISecureSecTentRoleMembObj
	extends ICFAnyObj
{
	/**
	 *	Initially, the class code for an object is ISecureSecTentRoleMemb.CLASS_CODE, but the Obj layer relies on class code translation to map those
	 *	backing store entities to a runtime set of front-facing classcodes that the clients download and use when talking to the server implementing this code base.
	 *
	 *	@return The runtime class code used by this object. Only after the system is fully booted are these values stable and reliable.
	 */
	int getClassCode();
	/**
	 *	Get the user who created this instance.
	 *
	 *	@return	The ISecureSecUserObj instance who created this instance.
	 */
	ISecureSecUserObj getCreatedBy();

	/**
	 *	Get the LocalDateTime this instance was created.
	 *
	 *	@return	The LocalDateTime value for the creation time of the instance.
	 */
	LocalDateTime getCreatedAt();

	/**
	 *	Get the user who updated this instance.
	 *
	 *	@return	The ISecureSecUserObj instance who updated this instance.
	 */
	ISecureSecUserObj getUpdatedBy();

	/**
	 *	Get the LocalDateTime date-time this instance was updated.
	 *
	 *	@return	The LocalDateTime value for the create time of the instance.
	 */
	LocalDateTime getUpdatedAt();
	/**
	 *	Realise this instance of a SecTentRoleMemb.
	 *
	 *	@return	SecureSecTentRoleMembObj instance which should be subsequently referenced.
	 */
	ISecureSecTentRoleMembObj realise();

	/**
	 *	Forget this instance from the cache.
	 *	<p>
	 *	This method should only be invoked by implementation internals.
	 */
	void forget();

	/**
	 *	Re-read this instance by it's primary key.
	 *
	 *	@return	ISecureSecTentRoleMembObj the reference to the cached or read (realised) instance.
	 */
	ISecureSecTentRoleMembObj read();

	/**
	 *	Re-read this instance by it's primary key.
	 *
	 *	@return	ISecureSecTentRoleMembObj the reference to the cached or read (realised) instance.
	 */
	ISecureSecTentRoleMembObj read( boolean forceRead );

	/**
	 *	Initialize and return a locked edition of this SecTentRoleMemb instance.
	 *
	 *	@return	The newly locked ISecureSecTentRoleMembEditObj edition of this instance.
	 */
	ISecureSecTentRoleMembEditObj beginEdit();

	/**
	 *	End this edition of this SecTentRoleMemb instance.
	 *
	 *	@throws	CFNotSupportedException if you try to end a read-only view.
	 */
	void endEdit();

	/**
	 *	Get the current edition of this SecTentRoleMemb instance.
	 *
	 *	@return	The ISecureSecTentRoleMembEditObj edition of this instance.
	 */
	ISecureSecTentRoleMembEditObj getEdit();

	/**
	 *	Get the current edition of this SecTentRoleMemb instance as a ISecureSecTentRoleMembEditObj.
	 *
	 *	@return	The ISecureSecTentRoleMembEditObj edition of this instance.
	 */
	ISecureSecTentRoleMembEditObj getEditAsSecTentRoleMemb();

	/**
	 *	Get the ISecureSecTentRoleMembTableObj table cache which manages this instance.
	 *
	 *	@return	ISecureSecTentRoleMembTableObj table cache which manages this instance.
	 */
	ISecureSecTentRoleMembTableObj getSecTentRoleMembTable();

	/**
	 *	Get the ISecureSchemaObj schema cache which manages this instance.
	 *
	 *	@return	ISecureSchemaObj schema cache which manages this instance.
	 */
	ISecureSchemaObj getSchema();

	/**
	 *	Set the ISecureSchemaObj schema cache which manages this instance.
	 *	Should only be used to install overloads of the buff implementation wired specifically to a transport implementation
	 *	that eventually hits a server running a JPA backend.
	 *
	 *	@param schema	ISecureSchemaObj schema cache which manages this instance.
	 */
	void setSchema(ISecureSchemaObj schema);

	/**
	 *	Get the ISecureSecTentRoleMemb instance which currently backs this instance.
	 *	<p>
	 *	This value <i>will</i> change for read-only instances, so you should
	 *	not hold on to the value as a reference anywhere outside the current call stack.
	 *
	 *	@return	ISecureSecTentRoleMemb instance which currently backs this object.
	 */
	ISecureSecTentRoleMemb getRec();

	/**
	 *	Internal use only.
	 */
	void setRec( ISecureSecTentRoleMemb value );

	/**
	 *	Get the ISecureSecTentRoleMemb instance which currently backs this instance.
	 *	<p>
	 *	This value <i>will</i> change for read-only instances, so you should
	 *	not hold on to the value as a reference anywhere outside the current call stack.
	 *
	 *	@return	ISecureSecTentRoleMemb instance which currently backs this object.
	 */
	ISecureSecTentRoleMemb getSecTentRoleMembRec();

	/**
	 *	Get the primary key of this instance.
	 *
	 *	@return	ISecureSecTentRoleMembPKey primary key for this instance.
	 */
	ISecureSecTentRoleMembPKey getPKey();

	/**
	 *	Set the primary key of this instance.
	 *	<p>
	 *	This method should only be invoked by implementation internals.
	 *
	 *	@param ISecureSecTentRoleMembPKey primary key value for this instance.
	 */
	void setPKey( ISecureSecTentRoleMembPKey value );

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
	 *	Get the required ISecureSecTentRoleObj instance referenced by the Role key.
	 *
	 *	@return	The required ISecureSecTentRoleObj instance referenced by the Role key.
	 */
	ISecureSecTentRoleObj getRequiredContainerRole();

	/**
	 *	Get the required ISecureSecTentRoleObj instance referenced by the Role key.
	 *
	 *	@return	The required ISecureSecTentRoleObj instance referenced by the Role key.
	 */
	ISecureSecTentRoleObj getRequiredContainerRole( boolean forceRead );

	/**
	 *	Get the required ISecureSecUserObj instance referenced by the User key.
	 *
	 *	@return	The required ISecureSecUserObj instance referenced by the User key.
	 */
	ISecureSecUserObj getRequiredParentUser();

	/**
	 *	Get the required ISecureSecUserObj instance referenced by the User key.
	 *
	 *	@return	The required ISecureSecUserObj instance referenced by the User key.
	 */
	ISecureSecUserObj getRequiredParentUser( boolean forceRead );

	/**
	 *	Get the required ICFKeyHash256 attribute SecTentRoleId.
	 *
	 *	@return	The required ICFKeyHash256 attribute SecTentRoleId.
	 */
	ICFKeyHash256 getRequiredSecTentRoleId();

	/**
	 *	Get the required String attribute LoginId.
	 *
	 *	@return	The required String attribute LoginId.
	 */
	String getRequiredLoginId();

	/**
	 *	Internal use only.
	 */
	void copyPKeyToRec();

	/**
	 *	Internal use only.
	 */
	void copyRecToPKey();

}
