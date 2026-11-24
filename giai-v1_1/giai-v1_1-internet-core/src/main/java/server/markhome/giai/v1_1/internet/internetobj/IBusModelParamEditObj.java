// Description: Java 25 Instance Edit Object interface for BusModel Param.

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

package server.markhome.giai.v1_1.internet.internetobj;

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
import server.markhome.giai.v1_1.busmodel.busmodelprot.*;
import server.markhome.giai.v1_1.busmodel.busmodel.*;
import server.markhome.giai.v1_1.secure.securepubobj.*;
import server.markhome.giai.v1_1.internet.internetpubobj.*;
import server.markhome.giai.v1_1.busmodel.busmodelpubobj.*;
import server.markhome.giai.v1_1.busmodel.busmodelprotobj.*;

public interface IBusModelParamEditObj
	extends IBusModelParamObj
{
	/*
	 *	Get the original for this edition as the base type for the class hierarchy.
	 *
	 *	@return The original, non-modifiable instance as a base IBusModelParamObj.
	 */
	IBusModelParamObj getOrig();

	/*
	 *	Get the original for this edition cast as the specified type.
	 *
	 *	@return The original, non-modifiable instance cast to a IBusModelParamObj.
	 */
	IBusModelParamObj getOrigAsParam();

	/*
	 *	create() may return a different instance than the
	 *	one used to invoke the operation.  All future references
	 *	should be to the returned instance, not the original
	 *	invoker.  You should lose all references to the original
	 *	invoker.
	 *
	 *	@return The created instance.
	 */
	IBusModelParamObj create();

	/*
	 *	Update the instance.
	 */
	BusModelParamEditObj update();

	/*
	 *	Delete the instance.
	 */
	BusModelParamEditObj deleteInstance();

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
	 *	Get the IBusModelServerMethodObj instance referenced by the ServerMeth key.
	 *
	 *	@return	The IBusModelServerMethodObj instance referenced by the ServerMeth key.
	 */
	IBusModelServerMethodObj getRequiredContainerServerMeth();

	/**
	 *	Get the required IBusModelServerMethodObj instance referenced by the ServerMeth key.
	 *
	 *	@return	The required IBusModelServerMethodObj instance referenced by the ServerMeth key.
	 */
	IBusModelServerMethodObj getRequiredContainerServerMeth( boolean forceRead );

	/**
	 *	Set the IBusModelServerMethodObj instance referenced by the ServerMeth key.
	 *
	 *	@param	value	the IBusModelServerMethodObj instance to be referenced by the ServerMeth key.
	 */
	void setRequiredContainerServerMeth( IBusModelServerMethodObj value );

	/**
	 *	Get the IBusModelSchemaDefObj instance referenced by the DefSchema key.
	 *
	 *	@return	The IBusModelSchemaDefObj instance referenced by the DefSchema key.
	 */
	IBusModelSchemaDefObj getOptionalLookupDefSchema();

	/**
	 *	Get the optional IBusModelSchemaDefObj instance referenced by the DefSchema key.
	 *
	 *	@return	The optional IBusModelSchemaDefObj instance referenced by the DefSchema key.
	 */
	IBusModelSchemaDefObj getOptionalLookupDefSchema( boolean forceRead );

	/**
	 *	Set the IBusModelSchemaDefObj instance referenced by the DefSchema key.
	 *
	 *	@param	value	the IBusModelSchemaDefObj instance to be referenced by the DefSchema key.
	 */
	void setOptionalLookupDefSchema( IBusModelSchemaDefObj value );

	/**
	 *	Get the IBusModelParamObj instance referenced by the Prev key.
	 *
	 *	@return	The IBusModelParamObj instance referenced by the Prev key.
	 */
	IBusModelParamObj getOptionalLookupPrev();

	/**
	 *	Get the optional IBusModelParamObj instance referenced by the Prev key.
	 *
	 *	@return	The optional IBusModelParamObj instance referenced by the Prev key.
	 */
	IBusModelParamObj getOptionalLookupPrev( boolean forceRead );

	/**
	 *	Set the IBusModelParamObj instance referenced by the Prev key.
	 *
	 *	@param	value	the IBusModelParamObj instance to be referenced by the Prev key.
	 */
	void setOptionalLookupPrev( IBusModelParamObj value );

	/**
	 *	Get the IBusModelParamObj instance referenced by the Next key.
	 *
	 *	@return	The IBusModelParamObj instance referenced by the Next key.
	 */
	IBusModelParamObj getOptionalLookupNext();

	/**
	 *	Get the optional IBusModelParamObj instance referenced by the Next key.
	 *
	 *	@return	The optional IBusModelParamObj instance referenced by the Next key.
	 */
	IBusModelParamObj getOptionalLookupNext( boolean forceRead );

	/**
	 *	Set the IBusModelParamObj instance referenced by the Next key.
	 *
	 *	@param	value	the IBusModelParamObj instance to be referenced by the Next key.
	 */
	void setOptionalLookupNext( IBusModelParamObj value );

	/**
	 *	Get the IBusModelValueObj instance referenced by the Type key.
	 *
	 *	@return	The IBusModelValueObj instance referenced by the Type key.
	 */
	IBusModelValueObj getRequiredLookupType();

	/**
	 *	Get the required IBusModelValueObj instance referenced by the Type key.
	 *
	 *	@return	The required IBusModelValueObj instance referenced by the Type key.
	 */
	IBusModelValueObj getRequiredLookupType( boolean forceRead );

	/**
	 *	Set the IBusModelValueObj instance referenced by the Type key.
	 *
	 *	@param	value	the IBusModelValueObj instance to be referenced by the Type key.
	 */
	void setRequiredLookupType( IBusModelValueObj value );

	/**
	 *	Get the required ICFKeyHash256 attribute ServerMethodId.
	 *
	 *	@return	The required ICFKeyHash256 attribute ServerMethodId.
	 */
	ICFKeyHash256 getRequiredServerMethodId();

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
	 *	Get the optional ICFKeyHash256 attribute DefSchemaId.
	 *
	 *	@return	The optional ICFKeyHash256 attribute DefSchemaId.
	 */
	ICFKeyHash256 getOptionalDefSchemaId();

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
	 *	Get the optional String attribute ShortDescription.
	 *
	 *	@return	The optional String attribute ShortDescription.
	 */
	String getOptionalShortDescription();

	/**
	 *	Set the optional String attribute ShortDescription.
	 *
	 *	@param value The optional String attribute ShortDescription value to be applied.
	 */
	void setOptionalShortDescription(String value);

	/**
	 *	Get the optional String attribute Description.
	 *
	 *	@return	The optional String attribute Description.
	 */
	String getOptionalDescription();

	/**
	 *	Set the optional String attribute Description.
	 *
	 *	@param value The optional String attribute Description value to be applied.
	 */
	void setOptionalDescription(String value);

	/**
	 *	Get the required boolean attribute IsNullable.
	 *
	 *	@return	The required boolean attribute IsNullable.
	 */
	boolean getRequiredIsNullable();

	/**
	 *	Set the required boolean attribute IsNullable.
	 *
	 *	@param value The required boolean attribute IsNullable value to be applied.
	 */
	void setRequiredIsNullable(boolean value);

	/**
	 *	Get the optional ICFKeyHash256 attribute TypeId.
	 *
	 *	@return	The optional ICFKeyHash256 attribute TypeId.
	 */
	ICFKeyHash256 getOptionalTypeId();

	/**
	 *	Get the optional ICFKeyHash256 attribute PrevId.
	 *
	 *	@return	The optional ICFKeyHash256 attribute PrevId.
	 */
	ICFKeyHash256 getOptionalPrevId();

	/**
	 *	Get the optional ICFKeyHash256 attribute NextId.
	 *
	 *	@return	The optional ICFKeyHash256 attribute NextId.
	 */
	ICFKeyHash256 getOptionalNextId();

	public void copyRecToOrig();
	public void copyOrigToRec();

}
