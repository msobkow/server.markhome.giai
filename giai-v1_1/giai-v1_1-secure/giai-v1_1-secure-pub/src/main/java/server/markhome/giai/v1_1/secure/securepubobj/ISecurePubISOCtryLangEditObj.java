// Description: Java 25 Public Instance Edit Object interface for Secure ISOCtryLang.

/*
 *	server.markhome.giai.BusModel
 *
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow
 *	
 *	Guided Intelligence Architecture Implementation BusModel - Business Application Model
 *	
 *	Copyright 2016-2027 Mark Stephen Sobkow
 *	
 *	This file is part of the Yorkton Code Fractal Business Model.
 *	
 *	Guided Intelligence Architecture Implementation BusModel - Business Application Model
 *	is available under dual commercial license from Mark Stephen Sobkow, or under the terms
 *	of the GNU General Public License, Version 3 or later with classpath exception.
 *	
 *	Guided Intelligence Architecture Implementation BusModel - Business Application Model is
 *	free software: you can redistribute it and/or modify it under the terms of the GNU General
 *	Public License as published by the Free Software Foundation, either version 3 of the License, or
 *	(at your option) any later version.
 *	
 *	Guided Intelligence Architecture Implementation BusModel - Business Application Model is
 *	distributed in the hope that it will be useful, but WITHOUT ANY WARRANTY; without even
 *	the implied warranty of MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE express or
 *	implied unless required by Canadian Software Standards or International Law and Treaties.
 *	
 *	You should have received a copy of the GNU General Public License along with
 *	Guided Intelligence Architecture Implementation BusModel - Business Application Model.
 *	If not, see https://www.gnu.org/licenses/.
 *	
 *	If you wish to modify and use this code without publishing your changes, or integrate
 *	it with proprietary code, please contact Mark Stephen Sobkow for a commercial license
 *	at mark.sobkow@gmail.com
 *	
 */

package server.markhome.giai.v1_1.secure.securepubobj;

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
import server.markhome.giai.v1_1.internet.internetpub.*;
import server.markhome.giai.v1_1.secure.securepub.*;
import server.markhome.giai.v1_1.secure.securepubobj.*;
import server.markhome.giai.v1_1.internet.internetpubobj.*;

public interface ISecurePubISOCtryLangEditObj
	extends ISecurePubISOCtryLangObj
{
	/*
	 *	Get the original for this edition as the base type for the class hierarchy.
	 *
	 *	@return The original, non-modifiable instance as a base ISecurePubISOCtryLangObj.
	 */
	ISecurePubISOCtryLangObj getOrig();

	/*
	 *	Get the original for this edition cast as the specified type.
	 *
	 *	@return The original, non-modifiable instance cast to a ISecurePubISOCtryLangObj.
	 */
	ISecurePubISOCtryLangObj getOrigAsISOCtryLang();

	/*
	 *	create() may return a different instance than the
	 *	one used to invoke the operation.  All future references
	 *	should be to the returned instance, not the original
	 *	invoker.  You should lose all references to the original
	 *	invoker.
	 *
	 *	@return The created instance.
	 */
	ISecurePubISOCtryLangObj create();

	/*
	 *	Update the instance.
	 */
	ISecurePubISOCtryLangEditObj update();

	/*
	 *	Delete the instance.
	 */
	ISecurePubISOCtryLangEditObj deleteInstance();

	/**
	 *	Set the user who created this instance.
	 *
	 *	@param	value	The ISecurePubSecUserObj instance who created this instance.
	 */
	void setCreatedBy( ISecurePubSecUserObj value );

	/**
	 *	Set the Calendar date-time this instance was created.
	 *
	 *	@param	value	The Calendar value for the create time of the instance.
	 */
	void setCreatedAt( LocalDateTime value );

	/**
	 *	Set the user who updated this instance.
	 *
	 *	@param	value	The ISecurePubSecUserObj instance who updated this instance.
	 */
	void setUpdatedBy( ISecurePubSecUserObj value );

	/**
	 *	Set the Calendar date-time this instance was updated.
	 *
	 *	@param	value	The Calendar value for the create time of the instance.
	 */
	void setUpdatedAt( LocalDateTime value );

	/**
	 *	Get the ISecurePubISOCtryObj instance referenced by the Ctry key.
	 *
	 *	@return	The ISecurePubISOCtryObj instance referenced by the Ctry key.
	 */
	ISecurePubISOCtryObj getRequiredContainerCtry();

	/**
	 *	Get the required ISecurePubISOCtryObj instance referenced by the Ctry key.
	 *
	 *	@return	The required ISecurePubISOCtryObj instance referenced by the Ctry key.
	 */
	ISecurePubISOCtryObj getRequiredContainerCtry( boolean forceRead );

	/**
	 *	Set the ISecurePubISOCtryObj instance referenced by the Ctry key.
	 *
	 *	@param	value	the ISecurePubISOCtryObj instance to be referenced by the Ctry key.
	 */
	void setRequiredContainerCtry( ISecurePubISOCtryObj value );

	/**
	 *	Get the ISecurePubISOLangObj instance referenced by the Lang key.
	 *
	 *	@return	The ISecurePubISOLangObj instance referenced by the Lang key.
	 */
	ISecurePubISOLangObj getRequiredParentLang();

	/**
	 *	Get the required ISecurePubISOLangObj instance referenced by the Lang key.
	 *
	 *	@return	The required ISecurePubISOLangObj instance referenced by the Lang key.
	 */
	ISecurePubISOLangObj getRequiredParentLang( boolean forceRead );

	/**
	 *	Set the ISecurePubISOLangObj instance referenced by the Lang key.
	 *
	 *	@param	value	the ISecurePubISOLangObj instance to be referenced by the Lang key.
	 */
	void setRequiredParentLang( ISecurePubISOLangObj value );

	/**
	 *	Get the required short attribute ISOCtryId.
	 *
	 *	@return	The required short attribute ISOCtryId.
	 */
	short getRequiredISOCtryId();

	/**
	 *	Get the required short attribute ISOLangId.
	 *
	 *	@return	The required short attribute ISOLangId.
	 */
	short getRequiredISOLangId();

	public void copyRecToOrig();
	public void copyOrigToRec();

}
