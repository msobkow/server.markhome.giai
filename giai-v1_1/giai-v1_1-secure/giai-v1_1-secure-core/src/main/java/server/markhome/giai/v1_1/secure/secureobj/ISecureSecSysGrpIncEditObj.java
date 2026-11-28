// Description: Java 25 Instance Edit Object interface for Secure SecSysGrpInc.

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
import org.apache.commons.text.StringEscapeUtils;
import server.markhome.giai.v1_1.secure.securepub.*;
import server.markhome.giai.v1_1.secure.secureprot.*;
import server.markhome.giai.v1_1.secure.secure.*;
import server.markhome.giai.v1_1.secure.securepubobj.*;
import server.markhome.giai.v1_1.secure.secureprotobj.*;

public interface ISecureSecSysGrpIncEditObj
	extends ISecureSecSysGrpIncObj
{
	/*
	 *	Get the original for this edition as the base type for the class hierarchy.
	 *
	 *	@return The original, non-modifiable instance as a base ISecureSecSysGrpIncObj.
	 */
	ISecureSecSysGrpIncObj getOrig();

	/*
	 *	Get the original for this edition cast as the specified type.
	 *
	 *	@return The original, non-modifiable instance cast to a ISecureSecSysGrpIncObj.
	 */
	ISecureSecSysGrpIncObj getOrigAsSecSysGrpInc();

	/*
	 *	create() may return a different instance than the
	 *	one used to invoke the operation.  All future references
	 *	should be to the returned instance, not the original
	 *	invoker.  You should lose all references to the original
	 *	invoker.
	 *
	 *	@return The created instance.
	 */
	ISecureSecSysGrpIncObj create();

	/*
	 *	Update the instance.
	 */
	SecureSecSysGrpIncEditObj update();

	/*
	 *	Delete the instance.
	 */
	SecureSecSysGrpIncEditObj deleteInstance();

	/**
	 *	Set the user who created this instance.
	 *
	 *	@param	value	The ISecureSecUserObj instance who created this instance.
	 */
	void setCreatedBy( ISecureSecUserObj value );

	/**
	 *	Set the Calendar date-time this instance was created.
	 *
	 *	@param	value	The Calendar value for the create time of the instance.
	 */
	void setCreatedAt( LocalDateTime value );

	/**
	 *	Set the user who updated this instance.
	 *
	 *	@param	value	The ISecureSecUserObj instance who updated this instance.
	 */
	void setUpdatedBy( ISecureSecUserObj value );

	/**
	 *	Set the Calendar date-time this instance was updated.
	 *
	 *	@param	value	The Calendar value for the create time of the instance.
	 */
	void setUpdatedAt( LocalDateTime value );

	/**
	 *	Get the ISecureSecSysGrpObj instance referenced by the Group key.
	 *
	 *	@return	The ISecureSecSysGrpObj instance referenced by the Group key.
	 */
	ISecureSecSysGrpObj getRequiredContainerGroup();

	/**
	 *	Get the required ISecureSecSysGrpObj instance referenced by the Group key.
	 *
	 *	@return	The required ISecureSecSysGrpObj instance referenced by the Group key.
	 */
	ISecureSecSysGrpObj getRequiredContainerGroup( boolean forceRead );

	/**
	 *	Set the ISecureSecSysGrpObj instance referenced by the Group key.
	 *
	 *	@param	value	the ISecureSecSysGrpObj instance to be referenced by the Group key.
	 */
	void setRequiredContainerGroup( ISecureSecSysGrpObj value );

	/**
	 *	Get the ISecureSecSysGrpObj instance referenced by the SubGroup key.
	 *
	 *	@return	The ISecureSecSysGrpObj instance referenced by the SubGroup key.
	 */
	ISecureSecSysGrpObj getRequiredParentSubGroup();

	/**
	 *	Get the required ISecureSecSysGrpObj instance referenced by the SubGroup key.
	 *
	 *	@return	The required ISecureSecSysGrpObj instance referenced by the SubGroup key.
	 */
	ISecureSecSysGrpObj getRequiredParentSubGroup( boolean forceRead );

	/**
	 *	Set the ISecureSecSysGrpObj instance referenced by the SubGroup key.
	 *
	 *	@param	value	the ISecureSecSysGrpObj instance to be referenced by the SubGroup key.
	 */
	void setRequiredParentSubGroup( ISecureSecSysGrpObj value );

	/**
	 *	Get the required ICFKeyHash256 attribute SecSysGrpId.
	 *
	 *	@return	The required ICFKeyHash256 attribute SecSysGrpId.
	 */
	ICFKeyHash256 getRequiredSecSysGrpId();

	/**
	 *	Get the required String attribute InclName.
	 *
	 *	@return	The required String attribute InclName.
	 */
	String getRequiredInclName();

	public void copyRecToOrig();
	public void copyOrigToRec();

}
