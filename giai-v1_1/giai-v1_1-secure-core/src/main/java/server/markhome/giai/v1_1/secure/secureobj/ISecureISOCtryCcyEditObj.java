// Description: Java 25 Instance Edit Object interface for Secure ISOCtryCcy.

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

public interface ISecureISOCtryCcyEditObj
	extends ISecureISOCtryCcyObj
{
	/*
	 *	Get the original for this edition as the base type for the class hierarchy.
	 *
	 *	@return The original, non-modifiable instance as a base ISecureISOCtryCcyObj.
	 */
	ISecureISOCtryCcyObj getOrig();

	/*
	 *	Get the original for this edition cast as the specified type.
	 *
	 *	@return The original, non-modifiable instance cast to a ISecureISOCtryCcyObj.
	 */
	ISecureISOCtryCcyObj getOrigAsISOCtryCcy();

	/*
	 *	create() may return a different instance than the
	 *	one used to invoke the operation.  All future references
	 *	should be to the returned instance, not the original
	 *	invoker.  You should lose all references to the original
	 *	invoker.
	 *
	 *	@return The created instance.
	 */
	ISecureISOCtryCcyObj create();

	/*
	 *	Update the instance.
	 */
	SecureISOCtryCcyEditObj update();

	/*
	 *	Delete the instance.
	 */
	SecureISOCtryCcyEditObj deleteInstance();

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
	 *	Get the ISecureISOCtryObj instance referenced by the Ctry key.
	 *
	 *	@return	The ISecureISOCtryObj instance referenced by the Ctry key.
	 */
	ISecureISOCtryObj getRequiredContainerCtry();

	/**
	 *	Get the required ISecureISOCtryObj instance referenced by the Ctry key.
	 *
	 *	@return	The required ISecureISOCtryObj instance referenced by the Ctry key.
	 */
	ISecureISOCtryObj getRequiredContainerCtry( boolean forceRead );

	/**
	 *	Set the ISecureISOCtryObj instance referenced by the Ctry key.
	 *
	 *	@param	value	the ISecureISOCtryObj instance to be referenced by the Ctry key.
	 */
	void setRequiredContainerCtry( ISecureISOCtryObj value );

	/**
	 *	Get the ISecureISOCcyObj instance referenced by the Ccy key.
	 *
	 *	@return	The ISecureISOCcyObj instance referenced by the Ccy key.
	 */
	ISecureISOCcyObj getRequiredParentCcy();

	/**
	 *	Get the required ISecureISOCcyObj instance referenced by the Ccy key.
	 *
	 *	@return	The required ISecureISOCcyObj instance referenced by the Ccy key.
	 */
	ISecureISOCcyObj getRequiredParentCcy( boolean forceRead );

	/**
	 *	Set the ISecureISOCcyObj instance referenced by the Ccy key.
	 *
	 *	@param	value	the ISecureISOCcyObj instance to be referenced by the Ccy key.
	 */
	void setRequiredParentCcy( ISecureISOCcyObj value );

	/**
	 *	Get the required short attribute ISOCtryId.
	 *
	 *	@return	The required short attribute ISOCtryId.
	 */
	short getRequiredISOCtryId();

	/**
	 *	Get the required short attribute ISOCcyId.
	 *
	 *	@return	The required short attribute ISOCcyId.
	 */
	short getRequiredISOCcyId();

	public void copyRecToOrig();
	public void copyOrigToRec();

}
