// Description: Java 25 Protected Instance Edit Object interface for Secure SecSysRoleEnables.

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

package server.markhome.giai.v1_1.secure.secureprotobj;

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
import server.markhome.giai.v1_1.secure.securepubobj.*;

public interface ISecureProtSecSysRoleEnablesEditObj
	extends ISecureProtSecSysRoleEnablesObj
{
	/*
	 *	Get the original for this edition as the base type for the class hierarchy.
	 *
	 *	@return The original, non-modifiable instance as a base ISecureProtSecSysRoleEnablesObj.
	 */
	ISecureProtSecSysRoleEnablesObj getOrig();

	/*
	 *	Get the original for this edition cast as the specified type.
	 *
	 *	@return The original, non-modifiable instance cast to a ISecureProtSecSysRoleEnablesObj.
	 */
	ISecureProtSecSysRoleEnablesObj getOrigAsSecSysRoleEnables();

	/*
	 *	create() may return a different instance than the
	 *	one used to invoke the operation.  All future references
	 *	should be to the returned instance, not the original
	 *	invoker.  You should lose all references to the original
	 *	invoker.
	 *
	 *	@return The created instance.
	 */
	ISecureProtSecSysRoleEnablesObj create();

	/*
	 *	Update the instance.
	 */
	ISecureProtSecSysRoleEnablesEditObj update();

	/*
	 *	Delete the instance.
	 */
	ISecureProtSecSysRoleEnablesEditObj deleteInstance();

	/**
	 *	Set the user who created this instance.
	 *
	 *	@param	value	The ISecureProtSecUserObj instance who created this instance.
	 */
	void setCreatedBy( ISecureProtSecUserObj value );

	/**
	 *	Set the Calendar date-time this instance was created.
	 *
	 *	@param	value	The Calendar value for the create time of the instance.
	 */
	void setCreatedAt( LocalDateTime value );

	/**
	 *	Set the user who updated this instance.
	 *
	 *	@param	value	The ISecureProtSecUserObj instance who updated this instance.
	 */
	void setUpdatedBy( ISecureProtSecUserObj value );

	/**
	 *	Set the Calendar date-time this instance was updated.
	 *
	 *	@param	value	The Calendar value for the create time of the instance.
	 */
	void setUpdatedAt( LocalDateTime value );

	/**
	 *	Get the ISecureProtSecSysRoleObj instance referenced by the SysRole key.
	 *
	 *	@return	The ISecureProtSecSysRoleObj instance referenced by the SysRole key.
	 */
	ISecureProtSecSysRoleObj getRequiredContainerSysRole();

	/**
	 *	Get the required ISecureProtSecSysRoleObj instance referenced by the SysRole key.
	 *
	 *	@return	The required ISecureProtSecSysRoleObj instance referenced by the SysRole key.
	 */
	ISecureProtSecSysRoleObj getRequiredContainerSysRole( boolean forceRead );

	/**
	 *	Set the ISecureProtSecSysRoleObj instance referenced by the SysRole key.
	 *
	 *	@param	value	the ISecureProtSecSysRoleObj instance to be referenced by the SysRole key.
	 */
	void setRequiredContainerSysRole( ISecureProtSecSysRoleObj value );

	/**
	 *	Get the ISecureProtSecSysGrpObj instance referenced by the EnableGroup key.
	 *
	 *	@return	The ISecureProtSecSysGrpObj instance referenced by the EnableGroup key.
	 */
	ISecureProtSecSysGrpObj getRequiredParentEnableGroup();

	/**
	 *	Get the required ISecureProtSecSysGrpObj instance referenced by the EnableGroup key.
	 *
	 *	@return	The required ISecureProtSecSysGrpObj instance referenced by the EnableGroup key.
	 */
	ISecureProtSecSysGrpObj getRequiredParentEnableGroup( boolean forceRead );

	/**
	 *	Set the ISecureProtSecSysGrpObj instance referenced by the EnableGroup key.
	 *
	 *	@param	value	the ISecureProtSecSysGrpObj instance to be referenced by the EnableGroup key.
	 */
	void setRequiredParentEnableGroup( ISecureProtSecSysGrpObj value );

	/**
	 *	Get the required ICFKeyHash256 attribute SecSysRoleId.
	 *
	 *	@return	The required ICFKeyHash256 attribute SecSysRoleId.
	 */
	ICFKeyHash256 getRequiredSecSysRoleId();

	/**
	 *	Get the required String attribute EnableName.
	 *
	 *	@return	The required String attribute EnableName.
	 */
	String getRequiredEnableName();

	public void copyRecToOrig();
	public void copyOrigToRec();

}
