// Description: Java 25 Object interface for BusModel IndexCol.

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
import server.markhome.giai.v1_1.secure.securepub.*;
import server.markhome.giai.v1_1.internet.internetpub.*;
import server.markhome.giai.v1_1.busmodel.busmodelpub.*;
import server.markhome.giai.v1_1.busmodel.busmodelprot.*;
import server.markhome.giai.v1_1.busmodel.busmodel.*;
import server.markhome.giai.v1_1.secure.securepubobj.*;
import server.markhome.giai.v1_1.internet.internetpubobj.*;
import server.markhome.giai.v1_1.busmodel.busmodelpubobj.*;
import server.markhome.giai.v1_1.busmodel.busmodelprotobj.*;

public interface IBusModelIndexColObj
	extends ICFAnyObj
{
	/**
	 *	Initially, the class code for an object is IBusModelIndexCol.CLASS_CODE, but the Obj layer relies on class code translation to map those
	 *	backing store entities to a runtime set of front-facing classcodes that the clients download and use when talking to the server implementing this code base.
	 *
	 *	@return The runtime class code used by this object. Only after the system is fully booted are these values stable and reliable.
	 */
	int getClassCode();
	/**
	 *	Get the user who created this instance.
	 *
	 *	@return	The ISecureSecUserObj instance who created this instance.
	 */
	ISecureSecUserObj getCreatedBy();

	/**
	 *	Get the LocalDateTime this instance was created.
	 *
	 *	@return	The LocalDateTime value for the creation time of the instance.
	 */
	LocalDateTime getCreatedAt();

	/**
	 *	Get the user who updated this instance.
	 *
	 *	@return	The ISecureSecUserObj instance who updated this instance.
	 */
	ISecureSecUserObj getUpdatedBy();

	/**
	 *	Get the LocalDateTime date-time this instance was updated.
	 *
	 *	@return	The LocalDateTime value for the create time of the instance.
	 */
	LocalDateTime getUpdatedAt();
	/**
	 *	Realise this instance of a IndexCol.
	 *
	 *	@return	BusModelIndexColObj instance which should be subsequently referenced.
	 */
	IBusModelIndexColObj realise();

	/**
	 *	Forget this instance from the cache.
	 *	<p>
	 *	This method should only be invoked by implementation internals.
	 */
	void forget();

	/**
	 *	Re-read this instance by it's primary key.
	 *
	 *	@return	IBusModelIndexColObj the reference to the cached or read (realised) instance.
	 */
	IBusModelIndexColObj read();

	/**
	 *	Re-read this instance by it's primary key.
	 *
	 *	@return	IBusModelIndexColObj the reference to the cached or read (realised) instance.
	 */
	IBusModelIndexColObj read( boolean forceRead );

	/**
	 *	Move this object up in the chain and refresh the cache.
	 *
	 *	@return	IBusModelIndexColObj the reference to the moved and refreshed instance.
	 */
	IBusModelIndexColObj moveUp();

	/**
	 *	Move this object down in the chain and refresh the cache.
	 *
	 *	@return	IBusModelIndexColObj the reference to the moved and refreshed instance.
	 */
	IBusModelIndexColObj moveDown();

	/**
	 *	Initialize and return a locked edition of this IndexCol instance.
	 *
	 *	@return	The newly locked IBusModelIndexColEditObj edition of this instance.
	 */
	IBusModelIndexColEditObj beginEdit();

	/**
	 *	End this edition of this IndexCol instance.
	 *
	 *	@throws	CFNotSupportedException if you try to end a read-only view.
	 */
	void endEdit();

	/**
	 *	Get the current edition of this IndexCol instance.
	 *
	 *	@return	The IBusModelIndexColEditObj edition of this instance.
	 */
	IBusModelIndexColEditObj getEdit();

	/**
	 *	Get the current edition of this IndexCol instance as a IBusModelIndexColEditObj.
	 *
	 *	@return	The IBusModelIndexColEditObj edition of this instance.
	 */
	IBusModelIndexColEditObj getEditAsIndexCol();

	/**
	 *	Get the IBusModelIndexColTableObj table cache which manages this instance.
	 *
	 *	@return	IBusModelIndexColTableObj table cache which manages this instance.
	 */
	IBusModelIndexColTableObj getIndexColTable();

	/**
	 *	Get the IBusModelSchemaObj schema cache which manages this instance.
	 *
	 *	@return	IBusModelSchemaObj schema cache which manages this instance.
	 */
	IBusModelSchemaObj getSchema();

	/**
	 *	Set the IBusModelSchemaObj schema cache which manages this instance.
	 *	Should only be used to install overloads of the buff implementation wired specifically to a transport implementation
	 *	that eventually hits a server running a JPA backend.
	 *
	 *	@param schema	IBusModelSchemaObj schema cache which manages this instance.
	 */
	void setSchema(IBusModelSchemaObj schema);

	/**
	 *	Get the IBusModelIndexCol instance which currently backs this instance.
	 *	<p>
	 *	This value <i>will</i> change for read-only instances, so you should
	 *	not hold on to the value as a reference anywhere outside the current call stack.
	 *
	 *	@return	IBusModelIndexCol instance which currently backs this object.
	 */
	IBusModelIndexCol getRec();

	/**
	 *	Internal use only.
	 */
	void setRec( IBusModelIndexCol value );

	/**
	 *	Get the IBusModelIndexCol instance which currently backs this instance.
	 *	<p>
	 *	This value <i>will</i> change for read-only instances, so you should
	 *	not hold on to the value as a reference anywhere outside the current call stack.
	 *
	 *	@return	IBusModelIndexCol instance which currently backs this object.
	 */
	IBusModelIndexCol getIndexColRec();

	/**
	 *	Get the primary key of this instance.
	 *
	 *	@return	$implCommaIJavaOptAtomType$ primary key for this instance.
	 */
	$implCommaIJavaOptAtomType$ getPKey();

	/**
	 *	Set the primary key of this instance.
	 *	<p>
	 *	This method should only be invoked by implementation internals.
	 *
	 *	@param $implCommaIJavaOptAtomType$ primary key value for this instance.
	 */
	void setPKey( $implCommaIJavaOptAtomType$ value );

	/**
	 *	Is this a new instance?
	 *
	 *	@return	True if this is a new instance, otherwise false if it has
	 *		been read, locked, or created.
	 */
	boolean getIsNew();

	/**
	 *	Indicate whether this is a new instance.
	 *	<p>
	 *	This method should only be used by implementation internals.
	 *
	 *	@param	True if this is a new instance, otherwise false.
	 */
	void setIsNew( boolean value );

	/**
	 *	Get the required IBusModelIndexObj instance referenced by the Index key.
	 *
	 *	@return	The required IBusModelIndexObj instance referenced by the Index key.
	 */
	IBusModelIndexObj getRequiredContainerIndex();

	/**
	 *	Get the required IBusModelIndexObj instance referenced by the Index key.
	 *
	 *	@return	The required IBusModelIndexObj instance referenced by the Index key.
	 */
	IBusModelIndexObj getRequiredContainerIndex( boolean forceRead );

	/**
	 *	Get the optional IBusModelSchemaDefObj instance referenced by the DefSchema key.
	 *
	 *	@return	The optional IBusModelSchemaDefObj instance referenced by the DefSchema key.
	 */
	IBusModelSchemaDefObj getOptionalLookupDefSchema();

	/**
	 *	Get the optional IBusModelSchemaDefObj instance referenced by the DefSchema key.
	 *
	 *	@return	The optional IBusModelSchemaDefObj instance referenced by the DefSchema key.
	 */
	IBusModelSchemaDefObj getOptionalLookupDefSchema( boolean forceRead );

	/**
	 *	Get the array of optional IBusModelRelationColObj array of instances referenced by the RefRelFromCol key.
	 *
	 *	@return	The optional IBusModelRelationColObj[] array of instances referenced by the RefRelFromCol key.
	 */
	List<IBusModelRelationColObj> getOptionalChildrenRefRelFromCol();

	/**
	 *	Get the array of optional IBusModelRelationColObj array of instances referenced by the RefRelFromCol key.
	 *
	 *	@return	The optional IBusModelRelationColObj[] array of instances referenced by the RefRelFromCol key.
	 */
	List<IBusModelRelationColObj> getOptionalChildrenRefRelFromCol( boolean forceRead );

	/**
	 *	Get the array of optional IBusModelRelationColObj array of instances referenced by the RefRelToCol key.
	 *
	 *	@return	The optional IBusModelRelationColObj[] array of instances referenced by the RefRelToCol key.
	 */
	List<IBusModelRelationColObj> getOptionalChildrenRefRelToCol();

	/**
	 *	Get the array of optional IBusModelRelationColObj array of instances referenced by the RefRelToCol key.
	 *
	 *	@return	The optional IBusModelRelationColObj[] array of instances referenced by the RefRelToCol key.
	 */
	List<IBusModelRelationColObj> getOptionalChildrenRefRelToCol( boolean forceRead );

	/**
	 *	Get the optional IBusModelIndexColObj instance referenced by the Prev key.
	 *
	 *	@return	The optional IBusModelIndexColObj instance referenced by the Prev key.
	 */
	IBusModelIndexColObj getOptionalLookupPrev();

	/**
	 *	Get the optional IBusModelIndexColObj instance referenced by the Prev key.
	 *
	 *	@return	The optional IBusModelIndexColObj instance referenced by the Prev key.
	 */
	IBusModelIndexColObj getOptionalLookupPrev( boolean forceRead );

	/**
	 *	Get the optional IBusModelIndexColObj instance referenced by the Next key.
	 *
	 *	@return	The optional IBusModelIndexColObj instance referenced by the Next key.
	 */
	IBusModelIndexColObj getOptionalLookupNext();

	/**
	 *	Get the optional IBusModelIndexColObj instance referenced by the Next key.
	 *
	 *	@return	The optional IBusModelIndexColObj instance referenced by the Next key.
	 */
	IBusModelIndexColObj getOptionalLookupNext( boolean forceRead );

	/**
	 *	Get the required IBusModelValueObj instance referenced by the Column key.
	 *
	 *	@return	The required IBusModelValueObj instance referenced by the Column key.
	 */
	IBusModelValueObj getRequiredLookupColumn();

	/**
	 *	Get the required IBusModelValueObj instance referenced by the Column key.
	 *
	 *	@return	The required IBusModelValueObj instance referenced by the Column key.
	 */
	IBusModelValueObj getRequiredLookupColumn( boolean forceRead );

	/**
	 *	Get the required ICFKeyHash256 attribute IndexId.
	 *
	 *	@return	The required ICFKeyHash256 attribute IndexId.
	 */
	ICFKeyHash256 getRequiredIndexId();

	/**
	 *	Get the required ICFKeyHash256 attribute Id.
	 *
	 *	@return	The required ICFKeyHash256 attribute Id.
	 */
	ICFKeyHash256 getRequiredId();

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
	 *	Get the optional String attribute ShortName.
	 *
	 *	@return	The optional String attribute ShortName.
	 */
	String getOptionalShortName();

	/**
	 *	Get the optional String attribute Label.
	 *
	 *	@return	The optional String attribute Label.
	 */
	String getOptionalLabel();

	/**
	 *	Get the optional String attribute ShortDescription.
	 *
	 *	@return	The optional String attribute ShortDescription.
	 */
	String getOptionalShortDescription();

	/**
	 *	Get the optional String attribute Description.
	 *
	 *	@return	The optional String attribute Description.
	 */
	String getOptionalDescription();

	/**
	 *	Get the required ICFKeyHash256 attribute ColumnId.
	 *
	 *	@return	The required ICFKeyHash256 attribute ColumnId.
	 */
	ICFKeyHash256 getRequiredColumnId();

	/**
	 *	Get the required boolean attribute IsAscending.
	 *
	 *	@return	The required boolean attribute IsAscending.
	 */
	boolean getRequiredIsAscending();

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

	/**
	 *	Internal use only.
	 */
	void copyPKeyToRec();

	/**
	 *	Internal use only.
	 */
	void copyRecToPKey();

}
