// Description: Java 25 Public Instance Edit Object interface for BusModel IndexCol.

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

public interface IBusModelPubIndexColEditObj
	extends IBusModelPubIndexColObj
{
	/*
	 *	Get the original for this edition as the base type for the class hierarchy.
	 *
	 *	@return The original, non-modifiable instance as a base IBusModelPubIndexColObj.
	 */
	IBusModelPubIndexColObj getOrig();

	/*
	 *	Get the original for this edition cast as the specified type.
	 *
	 *	@return The original, non-modifiable instance cast to a IBusModelPubIndexColObj.
	 */
	IBusModelPubIndexColObj getOrigAsIndexCol();

	/*
	 *	create() may return a different instance than the
	 *	one used to invoke the operation.  All future references
	 *	should be to the returned instance, not the original
	 *	invoker.  You should lose all references to the original
	 *	invoker.
	 *
	 *	@return The created instance.
	 */
	IBusModelPubIndexColObj create();

	/*
	 *	Update the instance.
	 */
	IBusModelPubIndexColEditObj update();

	/*
	 *	Delete the instance.
	 */
	IBusModelPubIndexColEditObj deleteInstance();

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
	 *	Get the IBusModelPubIndexObj instance referenced by the Index key.
	 *
	 *	@return	The IBusModelPubIndexObj instance referenced by the Index key.
	 */
	IBusModelPubIndexObj getRequiredContainerIndex();

	/**
	 *	Get the required IBusModelPubIndexObj instance referenced by the Index key.
	 *
	 *	@return	The required IBusModelPubIndexObj instance referenced by the Index key.
	 */
	IBusModelPubIndexObj getRequiredContainerIndex( boolean forceRead );

	/**
	 *	Set the IBusModelPubIndexObj instance referenced by the Index key.
	 *
	 *	@param	value	the IBusModelPubIndexObj instance to be referenced by the Index key.
	 */
	void setRequiredContainerIndex( IBusModelPubIndexObj value );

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
	 *	Get a list IBusModelPubRelationColObj instances referenced by the RefRelFromCol key.
	 *
	 *	@return	The (potentially empty) list of IBusModelPubRelationColObj instances referenced by the RefRelFromCol key.
	 */
	List<IBusModelPubRelationColObj> getOptionalChildrenRefRelFromCol();

	/**
	 *	Get a list IBusModelPubRelationColObj instances referenced by the RefRelToCol key.
	 *
	 *	@return	The (potentially empty) list of IBusModelPubRelationColObj instances referenced by the RefRelToCol key.
	 */
	List<IBusModelPubRelationColObj> getOptionalChildrenRefRelToCol();

	/**
	 *	Get the IBusModelPubIndexColObj instance referenced by the Prev key.
	 *
	 *	@return	The IBusModelPubIndexColObj instance referenced by the Prev key.
	 */
	IBusModelPubIndexColObj getOptionalLookupPrev();

	/**
	 *	Get the optional IBusModelPubIndexColObj instance referenced by the Prev key.
	 *
	 *	@return	The optional IBusModelPubIndexColObj instance referenced by the Prev key.
	 */
	IBusModelPubIndexColObj getOptionalLookupPrev( boolean forceRead );

	/**
	 *	Set the IBusModelPubIndexColObj instance referenced by the Prev key.
	 *
	 *	@param	value	the IBusModelPubIndexColObj instance to be referenced by the Prev key.
	 */
	void setOptionalLookupPrev( IBusModelPubIndexColObj value );

	/**
	 *	Get the IBusModelPubIndexColObj instance referenced by the Next key.
	 *
	 *	@return	The IBusModelPubIndexColObj instance referenced by the Next key.
	 */
	IBusModelPubIndexColObj getOptionalLookupNext();

	/**
	 *	Get the optional IBusModelPubIndexColObj instance referenced by the Next key.
	 *
	 *	@return	The optional IBusModelPubIndexColObj instance referenced by the Next key.
	 */
	IBusModelPubIndexColObj getOptionalLookupNext( boolean forceRead );

	/**
	 *	Set the IBusModelPubIndexColObj instance referenced by the Next key.
	 *
	 *	@param	value	the IBusModelPubIndexColObj instance to be referenced by the Next key.
	 */
	void setOptionalLookupNext( IBusModelPubIndexColObj value );

	/**
	 *	Get the IBusModelPubValueObj instance referenced by the Column key.
	 *
	 *	@return	The IBusModelPubValueObj instance referenced by the Column key.
	 */
	IBusModelPubValueObj getRequiredLookupColumn();

	/**
	 *	Get the required IBusModelPubValueObj instance referenced by the Column key.
	 *
	 *	@return	The required IBusModelPubValueObj instance referenced by the Column key.
	 */
	IBusModelPubValueObj getRequiredLookupColumn( boolean forceRead );

	/**
	 *	Set the IBusModelPubValueObj instance referenced by the Column key.
	 *
	 *	@param	value	the IBusModelPubValueObj instance to be referenced by the Column key.
	 */
	void setRequiredLookupColumn( IBusModelPubValueObj value );

	/**
	 *	Get the required CFDbKeyHash256 attribute IndexId.
	 *
	 *	@return	The required CFDbKeyHash256 attribute IndexId.
	 */
	CFDbKeyHash256 getRequiredIndexId();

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
	 *	Get the optional String attribute ShortName.
	 *
	 *	@return	The optional String attribute ShortName.
	 */
	String getOptionalShortName();

	/**
	 *	Set the optional String attribute ShortName.
	 *
	 *	@param value The optional String attribute ShortName value to be applied.
	 */
	void setOptionalShortName(String value);

	/**
	 *	Get the optional String attribute Label.
	 *
	 *	@return	The optional String attribute Label.
	 */
	String getOptionalLabel();

	/**
	 *	Set the optional String attribute Label.
	 *
	 *	@param value The optional String attribute Label value to be applied.
	 */
	void setOptionalLabel(String value);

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
	 *	Get the required CFDbKeyHash256 attribute ColumnId.
	 *
	 *	@return	The required CFDbKeyHash256 attribute ColumnId.
	 */
	CFDbKeyHash256 getRequiredColumnId();

	/**
	 *	Get the required boolean attribute IsAscending.
	 *
	 *	@return	The required boolean attribute IsAscending.
	 */
	boolean getRequiredIsAscending();

	/**
	 *	Set the required boolean attribute IsAscending.
	 *
	 *	@param value The required boolean attribute IsAscending value to be applied.
	 */
	void setRequiredIsAscending(boolean value);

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
