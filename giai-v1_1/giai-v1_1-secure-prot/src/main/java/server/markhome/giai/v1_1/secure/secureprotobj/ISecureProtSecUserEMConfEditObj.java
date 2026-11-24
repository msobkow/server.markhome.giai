// Description: Java 25 Protected Instance Edit Object interface for Secure SecUserEMConf.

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

public interface ISecureProtSecUserEMConfEditObj
	extends ISecureProtSecUserEMConfObj
{
	/*
	 *	Get the original for this edition as the base type for the class hierarchy.
	 *
	 *	@return The original, non-modifiable instance as a base ISecureProtSecUserEMConfObj.
	 */
	ISecureProtSecUserEMConfObj getOrig();

	/*
	 *	Get the original for this edition cast as the specified type.
	 *
	 *	@return The original, non-modifiable instance cast to a ISecureProtSecUserEMConfObj.
	 */
	ISecureProtSecUserEMConfObj getOrigAsSecUserEMConf();

	/*
	 *	create() may return a different instance than the
	 *	one used to invoke the operation.  All future references
	 *	should be to the returned instance, not the original
	 *	invoker.  You should lose all references to the original
	 *	invoker.
	 *
	 *	@return The created instance.
	 */
	ISecureProtSecUserEMConfObj create();

	/*
	 *	Update the instance.
	 */
	ISecureProtSecUserEMConfEditObj update();

	/*
	 *	Delete the instance.
	 */
	ISecureProtSecUserEMConfEditObj deleteInstance();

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
	 *	Get the ISecureProtSecUserObj instance referenced by the User key.
	 *
	 *	@return	The ISecureProtSecUserObj instance referenced by the User key.
	 */
	ISecureProtSecUserObj getRequiredContainerUser();

	/**
	 *	Get the required ISecureProtSecUserObj instance referenced by the User key.
	 *
	 *	@return	The required ISecureProtSecUserObj instance referenced by the User key.
	 */
	ISecureProtSecUserObj getRequiredContainerUser( boolean forceRead );

	/**
	 *	Set the ISecureProtSecUserObj instance referenced by the User key.
	 *
	 *	@param	value	the ISecureProtSecUserObj instance to be referenced by the User key.
	 */
	void setRequiredContainerUser( ISecureProtSecUserObj value );

	/**
	 *	Get the required ICFKeyHash256 attribute SecUserId.
	 *
	 *	@return	The required ICFKeyHash256 attribute SecUserId.
	 */
	ICFKeyHash256 getRequiredSecUserId();

	/**
	 *	Get the required String attribute ConfirmEMailAddr.
	 *
	 *	@return	The required String attribute ConfirmEMailAddr.
	 */
	String getRequiredConfirmEMailAddr();

	/**
	 *	Set the required String attribute ConfirmEMailAddr.
	 *
	 *	@param value The required String attribute ConfirmEMailAddr value to be applied.
	 */
	void setRequiredConfirmEMailAddr(String value);

	/**
	 *	Get the required LocalDateTime attribute EMailSentStamp.
	 *
	 *	@return	The required LocalDateTime attribute EMailSentStamp.
	 */
	LocalDateTime getRequiredEMailSentStamp();

	/**
	 *	Set the required LocalDateTime attribute EMailSentStamp.
	 *
	 *	@param value The required LocalDateTime attribute EMailSentStamp value to be applied.
	 */
	void setRequiredEMailSentStamp(LocalDateTime value);

	/**
	 *	Get the required ICFUuid6 attribute EMConfirmationUuid6.
	 *
	 *	@return	The required ICFUuid6 attribute EMConfirmationUuid6.
	 */
	ICFUuid6 getRequiredEMConfirmationUuid6();

	/**
	 *	Set the required ICFUuid6 attribute EMConfirmationUuid6.
	 *
	 *	@param value The required ICFUuid6 attribute EMConfirmationUuid6 value to be applied.
	 */
	void setRequiredEMConfirmationUuid6(ICFUuid6 value);

	/**
	 *	Get the required boolean attribute NewAccount.
	 *
	 *	@return	The required boolean attribute NewAccount.
	 */
	boolean getRequiredNewAccount();

	/**
	 *	Set the required boolean attribute NewAccount.
	 *
	 *	@param value The required boolean attribute NewAccount value to be applied.
	 */
	void setRequiredNewAccount(boolean value);

	public void copyRecToOrig();
	public void copyOrigToRec();

}
