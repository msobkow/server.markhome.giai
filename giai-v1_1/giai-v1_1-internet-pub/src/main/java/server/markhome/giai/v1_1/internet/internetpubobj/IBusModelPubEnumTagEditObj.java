// Description: Java 25 Public Instance Edit Object interface for BusModel EnumTag.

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

package server.markhome.giai.v1_1.internet.internetpubobj;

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
import server.markhome.giai.v1_1.busmodel.busmodelpub.*;
import server.markhome.giai.v1_1.secure.securepubobj.*;
import server.markhome.giai.v1_1.internet.internetpubobj.*;

public interface IBusModelPubEnumTagEditObj
	extends IBusModelPubEnumTagObj
{
	/*
	 *	Get the original for this edition as the base type for the class hierarchy.
	 *
	 *	@return The original, non-modifiable instance as a base IBusModelPubEnumTagObj.
	 */
	IBusModelPubEnumTagObj getOrig();

	/*
	 *	Get the original for this edition cast as the specified type.
	 *
	 *	@return The original, non-modifiable instance cast to a IBusModelPubEnumTagObj.
	 */
	IBusModelPubEnumTagObj getOrigAsEnumTag();

	/*
	 *	create() may return a different instance than the
	 *	one used to invoke the operation.  All future references
	 *	should be to the returned instance, not the original
	 *	invoker.  You should lose all references to the original
	 *	invoker.
	 *
	 *	@return The created instance.
	 */
	IBusModelPubEnumTagObj create();

	/*
	 *	Update the instance.
	 */
	IBusModelPubEnumTagEditObj update();

	/*
	 *	Delete the instance.
	 */
	IBusModelPubEnumTagEditObj deleteInstance();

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
	 *	Get the IBusModelPubEnumDefObj instance referenced by the EnumDef key.
	 *
	 *	@return	The IBusModelPubEnumDefObj instance referenced by the EnumDef key.
	 */
	IBusModelPubEnumDefObj getRequiredContainerEnumDef();

	/**
	 *	Get the required IBusModelPubEnumDefObj instance referenced by the EnumDef key.
	 *
	 *	@return	The required IBusModelPubEnumDefObj instance referenced by the EnumDef key.
	 */
	IBusModelPubEnumDefObj getRequiredContainerEnumDef( boolean forceRead );

	/**
	 *	Set the IBusModelPubEnumDefObj instance referenced by the EnumDef key.
	 *
	 *	@param	value	the IBusModelPubEnumDefObj instance to be referenced by the EnumDef key.
	 */
	void setRequiredContainerEnumDef( IBusModelPubEnumDefObj value );

	/**
	 *	Get the IBusModelPubSchemaDefObj instance referenced by the DefSchema key.
	 *
	 *	@return	The IBusModelPubSchemaDefObj instance referenced by the DefSchema key.
	 */
	IBusModelPubSchemaDefObj getOptionalLookupDefSchema();

	/**
	 *	Get the optional IBusModelPubSchemaDefObj instance referenced by the DefSchema key.
	 *
	 *	@return	The optional IBusModelPubSchemaDefObj instance referenced by the DefSchema key.
	 */
	IBusModelPubSchemaDefObj getOptionalLookupDefSchema( boolean forceRead );

	/**
	 *	Set the IBusModelPubSchemaDefObj instance referenced by the DefSchema key.
	 *
	 *	@param	value	the IBusModelPubSchemaDefObj instance to be referenced by the DefSchema key.
	 */
	void setOptionalLookupDefSchema( IBusModelPubSchemaDefObj value );

	/**
	 *	Get the IBusModelPubEnumTagObj instance referenced by the Prev key.
	 *
	 *	@return	The IBusModelPubEnumTagObj instance referenced by the Prev key.
	 */
	IBusModelPubEnumTagObj getOptionalLookupPrev();

	/**
	 *	Get the optional IBusModelPubEnumTagObj instance referenced by the Prev key.
	 *
	 *	@return	The optional IBusModelPubEnumTagObj instance referenced by the Prev key.
	 */
	IBusModelPubEnumTagObj getOptionalLookupPrev( boolean forceRead );

	/**
	 *	Set the IBusModelPubEnumTagObj instance referenced by the Prev key.
	 *
	 *	@param	value	the IBusModelPubEnumTagObj instance to be referenced by the Prev key.
	 */
	void setOptionalLookupPrev( IBusModelPubEnumTagObj value );

	/**
	 *	Get the IBusModelPubEnumTagObj instance referenced by the Next key.
	 *
	 *	@return	The IBusModelPubEnumTagObj instance referenced by the Next key.
	 */
	IBusModelPubEnumTagObj getOptionalLookupNext();

	/**
	 *	Get the optional IBusModelPubEnumTagObj instance referenced by the Next key.
	 *
	 *	@return	The optional IBusModelPubEnumTagObj instance referenced by the Next key.
	 */
	IBusModelPubEnumTagObj getOptionalLookupNext( boolean forceRead );

	/**
	 *	Set the IBusModelPubEnumTagObj instance referenced by the Next key.
	 *
	 *	@param	value	the IBusModelPubEnumTagObj instance to be referenced by the Next key.
	 */
	void setOptionalLookupNext( IBusModelPubEnumTagObj value );

	/**
	 *	Get the required CFDbKeyHash256 attribute Id.
	 *
	 *	@return	The required CFDbKeyHash256 attribute Id.
	 */
	CFDbKeyHash256 getRequiredId();

	/**
	 *	Set the required CFDbKeyHash256 attribute Id.
	 *
	 *	@param value The required CFDbKeyHash256 attribute Id value to be applied.
	 */
	void setRequiredId(CFDbKeyHash256 value);

	/**
	 *	Get the optional CFDbKeyHash256 attribute DefSchemaId.
	 *
	 *	@return	The optional CFDbKeyHash256 attribute DefSchemaId.
	 */
	CFDbKeyHash256 getOptionalDefSchemaId();

	/**
	 *	Get the required CFDbKeyHash256 attribute EnumId.
	 *
	 *	@return	The required CFDbKeyHash256 attribute EnumId.
	 */
	CFDbKeyHash256 getRequiredEnumId();

	/**
	 *	Get the optional Short attribute EnumCode.
	 *
	 *	@return	The optional Short attribute EnumCode.
	 */
	Short getOptionalEnumCode();

	/**
	 *	Set the optional Short attribute EnumCode.
	 *
	 *	@param value The optional Short attribute EnumCode value to be applied.
	 */
	void setOptionalEnumCode(Short value);

	/**
	 *	Get the required String attribute Name.
	 *
	 *	@return	The required String attribute Name.
	 */
	String getRequiredName();

	/**
	 *	Set the required String attribute Name.
	 *
	 *	@param value The required String attribute Name value to be applied.
	 */
	void setRequiredName(String value);

	/**
	 *	Get the optional CFDbKeyHash256 attribute PrevId.
	 *
	 *	@return	The optional CFDbKeyHash256 attribute PrevId.
	 */
	CFDbKeyHash256 getOptionalPrevId();

	/**
	 *	Get the optional CFDbKeyHash256 attribute NextId.
	 *
	 *	@return	The optional CFDbKeyHash256 attribute NextId.
	 */
	CFDbKeyHash256 getOptionalNextId();

	public void copyRecToOrig();
	public void copyOrigToRec();

}
