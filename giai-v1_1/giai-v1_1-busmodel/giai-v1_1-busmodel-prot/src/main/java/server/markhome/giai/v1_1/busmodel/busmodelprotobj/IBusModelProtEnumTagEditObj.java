// Description: Java 25 Protected Instance Edit Object interface for BusModel EnumTag.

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

package server.markhome.giai.v1_1.busmodel.busmodelprotobj;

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
import server.markhome.giai.v1_1.internet.internetpub.*;
import server.markhome.giai.v1_1.busmodel.busmodelpub.*;
import server.markhome.giai.v1_1.busmodel.busmodelprot.*;
import server.markhome.giai.v1_1.secure.securepubobj.*;
import server.markhome.giai.v1_1.internet.internetpubobj.*;
import server.markhome.giai.v1_1.busmodel.busmodelpubobj.*;

public interface IBusModelProtEnumTagEditObj
	extends IBusModelProtEnumTagObj
{
	/*
	 *	Get the original for this edition as the base type for the class hierarchy.
	 *
	 *	@return The original, non-modifiable instance as a base IBusModelProtEnumTagObj.
	 */
	IBusModelProtEnumTagObj getOrig();

	/*
	 *	Get the original for this edition cast as the specified type.
	 *
	 *	@return The original, non-modifiable instance cast to a IBusModelProtEnumTagObj.
	 */
	IBusModelProtEnumTagObj getOrigAsEnumTag();

	/*
	 *	create() may return a different instance than the
	 *	one used to invoke the operation.  All future references
	 *	should be to the returned instance, not the original
	 *	invoker.  You should lose all references to the original
	 *	invoker.
	 *
	 *	@return The created instance.
	 */
	IBusModelProtEnumTagObj create();

	/*
	 *	Update the instance.
	 */
	IBusModelProtEnumTagEditObj update();

	/*
	 *	Delete the instance.
	 */
	IBusModelProtEnumTagEditObj deleteInstance();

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
	 *	Get the IBusModelProtEnumDefObj instance referenced by the EnumDef key.
	 *
	 *	@return	The IBusModelProtEnumDefObj instance referenced by the EnumDef key.
	 */
	IBusModelProtEnumDefObj getRequiredContainerEnumDef();

	/**
	 *	Get the required IBusModelProtEnumDefObj instance referenced by the EnumDef key.
	 *
	 *	@return	The required IBusModelProtEnumDefObj instance referenced by the EnumDef key.
	 */
	IBusModelProtEnumDefObj getRequiredContainerEnumDef( boolean forceRead );

	/**
	 *	Set the IBusModelProtEnumDefObj instance referenced by the EnumDef key.
	 *
	 *	@param	value	the IBusModelProtEnumDefObj instance to be referenced by the EnumDef key.
	 */
	void setRequiredContainerEnumDef( IBusModelProtEnumDefObj value );

	/**
	 *	Get the IBusModelProtSchemaDefObj instance referenced by the DefSchema key.
	 *
	 *	@return	The IBusModelProtSchemaDefObj instance referenced by the DefSchema key.
	 */
	IBusModelProtSchemaDefObj getOptionalLookupDefSchema();

	/**
	 *	Get the optional IBusModelProtSchemaDefObj instance referenced by the DefSchema key.
	 *
	 *	@return	The optional IBusModelProtSchemaDefObj instance referenced by the DefSchema key.
	 */
	IBusModelProtSchemaDefObj getOptionalLookupDefSchema( boolean forceRead );

	/**
	 *	Set the IBusModelProtSchemaDefObj instance referenced by the DefSchema key.
	 *
	 *	@param	value	the IBusModelProtSchemaDefObj instance to be referenced by the DefSchema key.
	 */
	void setOptionalLookupDefSchema( IBusModelProtSchemaDefObj value );

	/**
	 *	Get the IBusModelProtEnumTagObj instance referenced by the Prev key.
	 *
	 *	@return	The IBusModelProtEnumTagObj instance referenced by the Prev key.
	 */
	IBusModelProtEnumTagObj getOptionalLookupPrev();

	/**
	 *	Get the optional IBusModelProtEnumTagObj instance referenced by the Prev key.
	 *
	 *	@return	The optional IBusModelProtEnumTagObj instance referenced by the Prev key.
	 */
	IBusModelProtEnumTagObj getOptionalLookupPrev( boolean forceRead );

	/**
	 *	Set the IBusModelProtEnumTagObj instance referenced by the Prev key.
	 *
	 *	@param	value	the IBusModelProtEnumTagObj instance to be referenced by the Prev key.
	 */
	void setOptionalLookupPrev( IBusModelProtEnumTagObj value );

	/**
	 *	Get the IBusModelProtEnumTagObj instance referenced by the Next key.
	 *
	 *	@return	The IBusModelProtEnumTagObj instance referenced by the Next key.
	 */
	IBusModelProtEnumTagObj getOptionalLookupNext();

	/**
	 *	Get the optional IBusModelProtEnumTagObj instance referenced by the Next key.
	 *
	 *	@return	The optional IBusModelProtEnumTagObj instance referenced by the Next key.
	 */
	IBusModelProtEnumTagObj getOptionalLookupNext( boolean forceRead );

	/**
	 *	Set the IBusModelProtEnumTagObj instance referenced by the Next key.
	 *
	 *	@param	value	the IBusModelProtEnumTagObj instance to be referenced by the Next key.
	 */
	void setOptionalLookupNext( IBusModelProtEnumTagObj value );

	/**
	 *	Get the required ICFKeyHash256 attribute Id.
	 *
	 *	@return	The required ICFKeyHash256 attribute Id.
	 */
	ICFKeyHash256 getRequiredId();

	/**
	 *	Set the required ICFKeyHash256 attribute Id.
	 *
	 *	@param value The required ICFKeyHash256 attribute Id value to be applied.
	 */
	void setRequiredId(ICFKeyHash256 value);

	/**
	 *	Get the optional CFDbKeyHash256 attribute DefSchemaId.
	 *
	 *	@return	The optional CFDbKeyHash256 attribute DefSchemaId.
	 */
	CFDbKeyHash256 getOptionalDefSchemaId();

	/**
	 *	Get the required ICFKeyHash256 attribute EnumId.
	 *
	 *	@return	The required ICFKeyHash256 attribute EnumId.
	 */
	ICFKeyHash256 getRequiredEnumId();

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
