// Description: Java 25 Protected Instance Edit Object interface for BusModel RelationCol.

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

package server.markhome.giai.v1_1.internet.internetprotobj;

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

public interface IBusModelProtRelationColEditObj
	extends IBusModelProtRelationColObj
{
	/*
	 *	Get the original for this edition as the base type for the class hierarchy.
	 *
	 *	@return The original, non-modifiable instance as a base IBusModelProtRelationColObj.
	 */
	IBusModelProtRelationColObj getOrig();

	/*
	 *	Get the original for this edition cast as the specified type.
	 *
	 *	@return The original, non-modifiable instance cast to a IBusModelProtRelationColObj.
	 */
	IBusModelProtRelationColObj getOrigAsRelationCol();

	/*
	 *	create() may return a different instance than the
	 *	one used to invoke the operation.  All future references
	 *	should be to the returned instance, not the original
	 *	invoker.  You should lose all references to the original
	 *	invoker.
	 *
	 *	@return The created instance.
	 */
	IBusModelProtRelationColObj create();

	/*
	 *	Update the instance.
	 */
	IBusModelProtRelationColEditObj update();

	/*
	 *	Delete the instance.
	 */
	IBusModelProtRelationColEditObj deleteInstance();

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
	 *	Get the IBusModelProtRelationObj instance referenced by the Relation key.
	 *
	 *	@return	The IBusModelProtRelationObj instance referenced by the Relation key.
	 */
	IBusModelProtRelationObj getRequiredContainerRelation();

	/**
	 *	Get the required IBusModelProtRelationObj instance referenced by the Relation key.
	 *
	 *	@return	The required IBusModelProtRelationObj instance referenced by the Relation key.
	 */
	IBusModelProtRelationObj getRequiredContainerRelation( boolean forceRead );

	/**
	 *	Set the IBusModelProtRelationObj instance referenced by the Relation key.
	 *
	 *	@param	value	the IBusModelProtRelationObj instance to be referenced by the Relation key.
	 */
	void setRequiredContainerRelation( IBusModelProtRelationObj value );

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
	 *	Get the IBusModelProtRelationColObj instance referenced by the Prev key.
	 *
	 *	@return	The IBusModelProtRelationColObj instance referenced by the Prev key.
	 */
	IBusModelProtRelationColObj getOptionalLookupPrev();

	/**
	 *	Get the optional IBusModelProtRelationColObj instance referenced by the Prev key.
	 *
	 *	@return	The optional IBusModelProtRelationColObj instance referenced by the Prev key.
	 */
	IBusModelProtRelationColObj getOptionalLookupPrev( boolean forceRead );

	/**
	 *	Set the IBusModelProtRelationColObj instance referenced by the Prev key.
	 *
	 *	@param	value	the IBusModelProtRelationColObj instance to be referenced by the Prev key.
	 */
	void setOptionalLookupPrev( IBusModelProtRelationColObj value );

	/**
	 *	Get the IBusModelProtRelationColObj instance referenced by the Next key.
	 *
	 *	@return	The IBusModelProtRelationColObj instance referenced by the Next key.
	 */
	IBusModelProtRelationColObj getOptionalLookupNext();

	/**
	 *	Get the optional IBusModelProtRelationColObj instance referenced by the Next key.
	 *
	 *	@return	The optional IBusModelProtRelationColObj instance referenced by the Next key.
	 */
	IBusModelProtRelationColObj getOptionalLookupNext( boolean forceRead );

	/**
	 *	Set the IBusModelProtRelationColObj instance referenced by the Next key.
	 *
	 *	@param	value	the IBusModelProtRelationColObj instance to be referenced by the Next key.
	 */
	void setOptionalLookupNext( IBusModelProtRelationColObj value );

	/**
	 *	Get the IBusModelProtIndexColObj instance referenced by the FromCol key.
	 *
	 *	@return	The IBusModelProtIndexColObj instance referenced by the FromCol key.
	 */
	IBusModelProtIndexColObj getRequiredLookupFromCol();

	/**
	 *	Get the required IBusModelProtIndexColObj instance referenced by the FromCol key.
	 *
	 *	@return	The required IBusModelProtIndexColObj instance referenced by the FromCol key.
	 */
	IBusModelProtIndexColObj getRequiredLookupFromCol( boolean forceRead );

	/**
	 *	Set the IBusModelProtIndexColObj instance referenced by the FromCol key.
	 *
	 *	@param	value	the IBusModelProtIndexColObj instance to be referenced by the FromCol key.
	 */
	void setRequiredLookupFromCol( IBusModelProtIndexColObj value );

	/**
	 *	Get the IBusModelProtIndexColObj instance referenced by the ToCol key.
	 *
	 *	@return	The IBusModelProtIndexColObj instance referenced by the ToCol key.
	 */
	IBusModelProtIndexColObj getRequiredLookupToCol();

	/**
	 *	Get the required IBusModelProtIndexColObj instance referenced by the ToCol key.
	 *
	 *	@return	The required IBusModelProtIndexColObj instance referenced by the ToCol key.
	 */
	IBusModelProtIndexColObj getRequiredLookupToCol( boolean forceRead );

	/**
	 *	Set the IBusModelProtIndexColObj instance referenced by the ToCol key.
	 *
	 *	@param	value	the IBusModelProtIndexColObj instance to be referenced by the ToCol key.
	 */
	void setRequiredLookupToCol( IBusModelProtIndexColObj value );

	/**
	 *	Get the required ICFKeyHash256 attribute RelationId.
	 *
	 *	@return	The required ICFKeyHash256 attribute RelationId.
	 */
	ICFKeyHash256 getRequiredRelationId();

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
	 *	Get the required ICFKeyHash256 attribute FromColId.
	 *
	 *	@return	The required ICFKeyHash256 attribute FromColId.
	 */
	ICFKeyHash256 getRequiredFromColId();

	/**
	 *	Get the required ICFKeyHash256 attribute ToColId.
	 *
	 *	@return	The required ICFKeyHash256 attribute ToColId.
	 */
	ICFKeyHash256 getRequiredToColId();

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
