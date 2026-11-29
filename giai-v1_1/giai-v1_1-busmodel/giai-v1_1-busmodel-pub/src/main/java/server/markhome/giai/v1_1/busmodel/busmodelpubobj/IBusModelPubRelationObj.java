// Description: Java 25 Object interface for BusModelPub Relation.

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

package server.markhome.giai.v1_1.busmodel.busmodelpubobj;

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
import server.markhome.giai.v1_1.secure.securepubobj.*;
import server.markhome.giai.v1_1.internet.internetpubobj.*;

public interface IBusModelPubRelationObj
	extends IBusModelPubScopeObj
{
	/**
	 *	Get the current edition of this Relation instance as a IBusModelPubRelationEditObj.
	 *
	 *	@return	The IBusModelPubRelationEditObj edition of this instance.
	 */
	IBusModelPubRelationEditObj getEditAsRelation();

	/**
	 *	Get the IBusModelPubRelationTableObj table cache which manages this instance.
	 *
	 *	@return	IBusModelPubRelationTableObj table cache which manages this instance.
	 */
	IBusModelPubRelationTableObj getRelationTable();

	/**
	 *	Get the IBusModelPubRelation instance which currently backs this instance.
	 *	<p>
	 *	This value <i>will</i> change for read-only instances, so you should
	 *	not hold on to the value as a reference anywhere outside the current call stack.
	 *
	 *	@return	IBusModelPubRelation instance which currently backs this object.
	 */
	IBusModelPubRelation getRelationRec();

	/**
	 *	Get the optional IBusModelPubSchemaDefObj instance referenced by the DefSchema key.
	 *
	 *	@return	The optional IBusModelPubSchemaDefObj instance referenced by the DefSchema key.
	 */
	IBusModelPubSchemaDefObj getOptionalLookupDefSchema();

	/**
	 *	Get the optional IBusModelPubSchemaDefObj instance referenced by the DefSchema key.
	 *
	 *	@return	The optional IBusModelPubSchemaDefObj instance referenced by the DefSchema key.
	 */
	IBusModelPubSchemaDefObj getOptionalLookupDefSchema( boolean forceRead );

	/**
	 *	Get the required IBusModelPubTableObj instance referenced by the FromTable key.
	 *
	 *	@return	The required IBusModelPubTableObj instance referenced by the FromTable key.
	 */
	IBusModelPubTableObj getRequiredContainerFromTable();

	/**
	 *	Get the required IBusModelPubTableObj instance referenced by the FromTable key.
	 *
	 *	@return	The required IBusModelPubTableObj instance referenced by the FromTable key.
	 */
	IBusModelPubTableObj getRequiredContainerFromTable( boolean forceRead );

	/**
	 *	Get the array of optional IBusModelPubRelationColObj array of instances referenced by the Columns key.
	 *
	 *	@return	The optional IBusModelPubRelationColObj[] array of instances referenced by the Columns key.
	 */
	List<IBusModelPubRelationColObj> getOptionalComponentsColumns();

	/**
	 *	Get the array of optional IBusModelPubRelationColObj array of instances referenced by the Columns key.
	 *
	 *	@return	The optional IBusModelPubRelationColObj[] array of instances referenced by the Columns key.
	 */
	List<IBusModelPubRelationColObj> getOptionalComponentsColumns( boolean forceRead );

	/**
	 *	Get the array of optional IBusModelPubPopTopDepObj array of instances referenced by the PopDep key.
	 *
	 *	@return	The optional IBusModelPubPopTopDepObj[] array of instances referenced by the PopDep key.
	 */
	List<IBusModelPubPopTopDepObj> getOptionalComponentsPopDep();

	/**
	 *	Get the array of optional IBusModelPubPopTopDepObj array of instances referenced by the PopDep key.
	 *
	 *	@return	The optional IBusModelPubPopTopDepObj[] array of instances referenced by the PopDep key.
	 */
	List<IBusModelPubPopTopDepObj> getOptionalComponentsPopDep( boolean forceRead );

	/**
	 *	Get the required IBusModelPubIndexObj instance referenced by the FromIndex key.
	 *
	 *	@return	The required IBusModelPubIndexObj instance referenced by the FromIndex key.
	 */
	IBusModelPubIndexObj getRequiredLookupFromIndex();

	/**
	 *	Get the required IBusModelPubIndexObj instance referenced by the FromIndex key.
	 *
	 *	@return	The required IBusModelPubIndexObj instance referenced by the FromIndex key.
	 */
	IBusModelPubIndexObj getRequiredLookupFromIndex( boolean forceRead );

	/**
	 *	Get the required IBusModelPubTableObj instance referenced by the ToTable key.
	 *
	 *	@return	The required IBusModelPubTableObj instance referenced by the ToTable key.
	 */
	IBusModelPubTableObj getRequiredLookupToTable();

	/**
	 *	Get the required IBusModelPubTableObj instance referenced by the ToTable key.
	 *
	 *	@return	The required IBusModelPubTableObj instance referenced by the ToTable key.
	 */
	IBusModelPubTableObj getRequiredLookupToTable( boolean forceRead );

	/**
	 *	Get the required IBusModelPubIndexObj instance referenced by the ToIndex key.
	 *
	 *	@return	The required IBusModelPubIndexObj instance referenced by the ToIndex key.
	 */
	IBusModelPubIndexObj getRequiredLookupToIndex();

	/**
	 *	Get the required IBusModelPubIndexObj instance referenced by the ToIndex key.
	 *
	 *	@return	The required IBusModelPubIndexObj instance referenced by the ToIndex key.
	 */
	IBusModelPubIndexObj getRequiredLookupToIndex( boolean forceRead );

	/**
	 *	Get the optional IBusModelPubRelationObj instance referenced by the Narrowed key.
	 *
	 *	@return	The optional IBusModelPubRelationObj instance referenced by the Narrowed key.
	 */
	IBusModelPubRelationObj getOptionalLookupNarrowed();

	/**
	 *	Get the optional IBusModelPubRelationObj instance referenced by the Narrowed key.
	 *
	 *	@return	The optional IBusModelPubRelationObj instance referenced by the Narrowed key.
	 */
	IBusModelPubRelationObj getOptionalLookupNarrowed( boolean forceRead );

	/**
	 *	Get the required CFDbKeyHash256 attribute TableId.
	 *
	 *	@return	The required CFDbKeyHash256 attribute TableId.
	 */
	CFDbKeyHash256 getRequiredTableId();

	/**
	 *	Get the required CFDbKeyHash256 attribute Id.
	 *
	 *	@return	The required CFDbKeyHash256 attribute Id.
	 */
	CFDbKeyHash256 getRequiredId();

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
	 *	Get the required IBusModelPubSchema.RelationTypeEnum attribute RelationType.
	 *
	 *	@return	The required IBusModelPubSchema.RelationTypeEnum attribute RelationType.
	 */
	IBusModelPubSchema.RelationTypeEnum getRequiredRelationType();

	/**
	 *	Get the optional String attribute DbName.
	 *
	 *	@return	The optional String attribute DbName.
	 */
	String getOptionalDbName();

	/**
	 *	Get the optional String attribute Suffix.
	 *
	 *	@return	The optional String attribute Suffix.
	 */
	String getOptionalSuffix();

	/**
	 *	Get the required CFDbKeyHash256 attribute FromIndexId.
	 *
	 *	@return	The required CFDbKeyHash256 attribute FromIndexId.
	 */
	CFDbKeyHash256 getRequiredFromIndexId();

	/**
	 *	Get the required CFDbKeyHash256 attribute ToTableId.
	 *
	 *	@return	The required CFDbKeyHash256 attribute ToTableId.
	 */
	CFDbKeyHash256 getRequiredToTableId();

	/**
	 *	Get the required CFDbKeyHash256 attribute ToIndexId.
	 *
	 *	@return	The required CFDbKeyHash256 attribute ToIndexId.
	 */
	CFDbKeyHash256 getRequiredToIndexId();

	/**
	 *	Get the required boolean attribute IsRequired.
	 *
	 *	@return	The required boolean attribute IsRequired.
	 */
	boolean getRequiredIsRequired();

	/**
	 *	Get the required boolean attribute IsXsdContainer.
	 *
	 *	@return	The required boolean attribute IsXsdContainer.
	 */
	boolean getRequiredIsXsdContainer();

	/**
	 *	Get the required boolean attribute IsLateResolver.
	 *
	 *	@return	The required boolean attribute IsLateResolver.
	 */
	boolean getRequiredIsLateResolver();

	/**
	 *	Get the required boolean attribute AllowAddendum.
	 *
	 *	@return	The required boolean attribute AllowAddendum.
	 */
	boolean getRequiredAllowAddendum();

	/**
	 *	Get the optional CFDbKeyHash256 attribute NarrowedId.
	 *
	 *	@return	The optional CFDbKeyHash256 attribute NarrowedId.
	 */
	CFDbKeyHash256 getOptionalNarrowedId();

	/**
	 *	Get the required IBusModelPubSchema.CodeVisibilityEnum attribute CodeVis.
	 *
	 *	@return	The required IBusModelPubSchema.CodeVisibilityEnum attribute CodeVis.
	 */
	IBusModelPubSchema.CodeVisibilityEnum getRequiredCodeVis();

}
