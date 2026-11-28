// Description: Java 25 Instance Edit Object interface for InterNet ISOCtryLang.

/*
 *	server.markhome.giai.InterNet
 *
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow
 *	
 *	Guided Intelligence Architecture Implementation Internet Essentials
 *	
 *	This file is part of Guided Intelligence Architecture Implementation.
 *	
 *	Licensed under the Apache License, Version 2.0 (the "License"); you may not use this
 *	file except in compliance with the License.  You may obtain a copy of the License at
 *	
 *	http://www.apache.org/licenses/LICENSE-2.0
 *	
 *	Guided Intelligence Architecture Implementation InterNet Essentials is distributed in
 *	the hope that it will be useful, but WITHOUT ANY WARRANTY; without even the implied
 *	warranty of MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE express or implied unless
 *	required by Canadian Software Standards or International Law or Treaties.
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
import server.markhome.giai.v1_1.secure.securepub.*;
import server.markhome.giai.v1_1.secure.securepubobj.*;
import server.markhome.giai.v1_1.secure.securepubobj.*;

public interface IInterNetISOCtryLangEditObj
	extends IInterNetISOCtryLangObj, ISecureISOCtryLangEditObj
{
	/*
	 *	create() may return a different instance than the
	 *	one used to invoke the operation.  All future references
	 *	should be to the returned instance, not the original
	 *	invoker.  You should lose all references to the original
	 *	invoker.
	 *
	 *	@return The created instance.
	 */
	ISecureISOCtryLangObj create();

	/*
	 *	Update the instance.
	 */
	SecureISOCtryLangEditObj update();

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
	 *	Get the ISecureISOLangObj instance referenced by the Lang key.
	 *
	 *	@return	The ISecureISOLangObj instance referenced by the Lang key.
	 */
	ISecureISOLangObj getRequiredParentLang();

	/**
	 *	Get the required ISecureISOLangObj instance referenced by the Lang key.
	 *
	 *	@return	The required ISecureISOLangObj instance referenced by the Lang key.
	 */
	ISecureISOLangObj getRequiredParentLang( boolean forceRead );

	/**
	 *	Set the ISecureISOLangObj instance referenced by the Lang key.
	 *
	 *	@param	value	the ISecureISOLangObj instance to be referenced by the Lang key.
	 */
	void setRequiredParentLang( ISecureISOLangObj value );

	public void copyRecToOrig();
	public void copyOrigToRec();

}
