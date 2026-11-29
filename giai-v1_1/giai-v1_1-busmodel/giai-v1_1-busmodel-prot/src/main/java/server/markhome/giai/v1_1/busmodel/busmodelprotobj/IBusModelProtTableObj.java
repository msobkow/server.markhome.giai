// Description: Java 25 Object interface for BusModelProt Table.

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

public interface IBusModelProtTableObj
	extends IBusModelProtScopeObj
{
	/**
	 *	Get the current edition of this Table instance as a IBusModelProtTableEditObj.
	 *
	 *	@return	The IBusModelProtTableEditObj edition of this instance.
	 */
	IBusModelProtTableEditObj getEditAsTable();

	/**
	 *	Get the IBusModelProtTableTableObj table cache which manages this instance.
	 *
	 *	@return	IBusModelProtTableTableObj table cache which manages this instance.
	 */
	IBusModelProtTableTableObj getTableTable();

	/**
	 *	Get the IBusModelProtTable instance which currently backs this instance.
	 *	<p>
	 *	This value <i>will</i> change for read-only instances, so you should
	 *	not hold on to the value as a reference anywhere outside the current call stack.
	 *
	 *	@return	IBusModelProtTable instance which currently backs this object.
	 */
	IBusModelProtTable getTableRec();

	/**
	 *	Get the required IBusModelProtSchemaDefObj instance referenced by the SchemaDef key.
	 *
	 *	@return	The required IBusModelProtSchemaDefObj instance referenced by the SchemaDef key.
	 */
	IBusModelProtSchemaDefObj getRequiredContainerSchemaDef();

	/**
	 *	Get the required IBusModelProtSchemaDefObj instance referenced by the SchemaDef key.
	 *
	 *	@return	The required IBusModelProtSchemaDefObj instance referenced by the SchemaDef key.
	 */
	IBusModelProtSchemaDefObj getRequiredContainerSchemaDef( boolean forceRead );

	/**
	 *	Get the optional IBusModelProtSchemaDefObj instance referenced by the DefSchema key.
	 *
	 *	@return	The optional IBusModelProtSchemaDefObj instance referenced by the DefSchema key.
	 */
	IBusModelProtSchemaDefObj getOptionalLookupDefSchema();

	/**
	 *	Get the optional IBusModelProtSchemaDefObj instance referenced by the DefSchema key.
	 *
	 *	@return	The optional IBusModelProtSchemaDefObj instance referenced by the DefSchema key.
	 */
	IBusModelProtSchemaDefObj getOptionalLookupDefSchema( boolean forceRead );

	/**
	 *	Get the array of optional IBusModelProtRelationObj array of instances referenced by the Relation key.
	 *
	 *	@return	The optional IBusModelProtRelationObj[] array of instances referenced by the Relation key.
	 */
	List<IBusModelProtRelationObj> getOptionalComponentsRelation();

	/**
	 *	Get the array of optional IBusModelProtRelationObj array of instances referenced by the Relation key.
	 *
	 *	@return	The optional IBusModelProtRelationObj[] array of instances referenced by the Relation key.
	 */
	List<IBusModelProtRelationObj> getOptionalComponentsRelation( boolean forceRead );

	/**
	 *	Get the optional IBusModelProtIndexObj instance referenced by the LookupIndex key.
	 *
	 *	@return	The optional IBusModelProtIndexObj instance referenced by the LookupIndex key.
	 */
	IBusModelProtIndexObj getOptionalLookupLookupIndex();

	/**
	 *	Get the optional IBusModelProtIndexObj instance referenced by the LookupIndex key.
	 *
	 *	@return	The optional IBusModelProtIndexObj instance referenced by the LookupIndex key.
	 */
	IBusModelProtIndexObj getOptionalLookupLookupIndex( boolean forceRead );

	/**
	 *	Get the optional IBusModelProtIndexObj instance referenced by the AltIndex key.
	 *
	 *	@return	The optional IBusModelProtIndexObj instance referenced by the AltIndex key.
	 */
	IBusModelProtIndexObj getOptionalLookupAltIndex();

	/**
	 *	Get the optional IBusModelProtIndexObj instance referenced by the AltIndex key.
	 *
	 *	@return	The optional IBusModelProtIndexObj instance referenced by the AltIndex key.
	 */
	IBusModelProtIndexObj getOptionalLookupAltIndex( boolean forceRead );

	/**
	 *	Get the optional IBusModelProtTableObj instance referenced by the QualTable key.
	 *
	 *	@return	The optional IBusModelProtTableObj instance referenced by the QualTable key.
	 */
	IBusModelProtTableObj getOptionalLookupQualTable();

	/**
	 *	Get the optional IBusModelProtTableObj instance referenced by the QualTable key.
	 *
	 *	@return	The optional IBusModelProtTableObj instance referenced by the QualTable key.
	 */
	IBusModelProtTableObj getOptionalLookupQualTable( boolean forceRead );

	/**
	 *	Get the array of optional IBusModelProtIndexObj array of instances referenced by the Index key.
	 *
	 *	@return	The optional IBusModelProtIndexObj[] array of instances referenced by the Index key.
	 */
	List<IBusModelProtIndexObj> getOptionalComponentsIndex();

	/**
	 *	Get the array of optional IBusModelProtIndexObj array of instances referenced by the Index key.
	 *
	 *	@return	The optional IBusModelProtIndexObj[] array of instances referenced by the Index key.
	 */
	List<IBusModelProtIndexObj> getOptionalComponentsIndex( boolean forceRead );

	/**
	 *	Get the optional IBusModelProtIndexObj instance referenced by the PrimaryIndex key.
	 *
	 *	@return	The optional IBusModelProtIndexObj instance referenced by the PrimaryIndex key.
	 */
	IBusModelProtIndexObj getOptionalLookupPrimaryIndex();

	/**
	 *	Get the optional IBusModelProtIndexObj instance referenced by the PrimaryIndex key.
	 *
	 *	@return	The optional IBusModelProtIndexObj instance referenced by the PrimaryIndex key.
	 */
	IBusModelProtIndexObj getOptionalLookupPrimaryIndex( boolean forceRead );

	/**
	 *	Get the array of optional IBusModelProtValueObj array of instances referenced by the Columns key.
	 *
	 *	@return	The optional IBusModelProtValueObj[] array of instances referenced by the Columns key.
	 */
	List<IBusModelProtValueObj> getOptionalComponentsColumns();

	/**
	 *	Get the array of optional IBusModelProtValueObj array of instances referenced by the Columns key.
	 *
	 *	@return	The optional IBusModelProtValueObj[] array of instances referenced by the Columns key.
	 */
	List<IBusModelProtValueObj> getOptionalComponentsColumns( boolean forceRead );

	/**
	 *	Get the array of optional IBusModelProtRelationObj array of instances referenced by the ReverseRelations key.
	 *
	 *	@return	The optional IBusModelProtRelationObj[] array of instances referenced by the ReverseRelations key.
	 */
	List<IBusModelProtRelationObj> getOptionalChildrenReverseRelations();

	/**
	 *	Get the array of optional IBusModelProtRelationObj array of instances referenced by the ReverseRelations key.
	 *
	 *	@return	The optional IBusModelProtRelationObj[] array of instances referenced by the ReverseRelations key.
	 */
	List<IBusModelProtRelationObj> getOptionalChildrenReverseRelations( boolean forceRead );

	/**
	 *	Get the array of optional IBusModelProtChainObj array of instances referenced by the Chains key.
	 *
	 *	@return	The optional IBusModelProtChainObj[] array of instances referenced by the Chains key.
	 */
	List<IBusModelProtChainObj> getOptionalComponentsChains();

	/**
	 *	Get the array of optional IBusModelProtChainObj array of instances referenced by the Chains key.
	 *
	 *	@return	The optional IBusModelProtChainObj[] array of instances referenced by the Chains key.
	 */
	List<IBusModelProtChainObj> getOptionalComponentsChains( boolean forceRead );

	/**
	 *	Get the array of optional IBusModelProtDelTopDepObj array of instances referenced by the DelDep key.
	 *
	 *	@return	The optional IBusModelProtDelTopDepObj[] array of instances referenced by the DelDep key.
	 */
	List<IBusModelProtDelTopDepObj> getOptionalComponentsDelDep();

	/**
	 *	Get the array of optional IBusModelProtDelTopDepObj array of instances referenced by the DelDep key.
	 *
	 *	@return	The optional IBusModelProtDelTopDepObj[] array of instances referenced by the DelDep key.
	 */
	List<IBusModelProtDelTopDepObj> getOptionalComponentsDelDep( boolean forceRead );

	/**
	 *	Get the array of optional IBusModelProtClearTopDepObj array of instances referenced by the ClearDep key.
	 *
	 *	@return	The optional IBusModelProtClearTopDepObj[] array of instances referenced by the ClearDep key.
	 */
	List<IBusModelProtClearTopDepObj> getOptionalComponentsClearDep();

	/**
	 *	Get the array of optional IBusModelProtClearTopDepObj array of instances referenced by the ClearDep key.
	 *
	 *	@return	The optional IBusModelProtClearTopDepObj[] array of instances referenced by the ClearDep key.
	 */
	List<IBusModelProtClearTopDepObj> getOptionalComponentsClearDep( boolean forceRead );

	/**
	 *	Get the array of optional IBusModelProtServerMethodObj array of instances referenced by the ServerMethods key.
	 *
	 *	@return	The optional IBusModelProtServerMethodObj[] array of instances referenced by the ServerMethods key.
	 */
	List<IBusModelProtServerMethodObj> getOptionalComponentsServerMethods();

	/**
	 *	Get the array of optional IBusModelProtServerMethodObj array of instances referenced by the ServerMethods key.
	 *
	 *	@return	The optional IBusModelProtServerMethodObj[] array of instances referenced by the ServerMethods key.
	 */
	List<IBusModelProtServerMethodObj> getOptionalComponentsServerMethods( boolean forceRead );

	/**
	 *	Get the array of optional IBusModelProtTweakObj array of instances referenced by the Tweaks key.
	 *
	 *	@return	The optional IBusModelProtTweakObj[] array of instances referenced by the Tweaks key.
	 */
	List<IBusModelProtTweakObj> getOptionalComponentsTweaks();

	/**
	 *	Get the array of optional IBusModelProtTweakObj array of instances referenced by the Tweaks key.
	 *
	 *	@return	The optional IBusModelProtTweakObj[] array of instances referenced by the Tweaks key.
	 */
	List<IBusModelProtTweakObj> getOptionalComponentsTweaks( boolean forceRead );

	/**
	 *	Get the required ICFKeyHash256 attribute SchemaDefId.
	 *
	 *	@return	The required ICFKeyHash256 attribute SchemaDefId.
	 */
	ICFKeyHash256 getRequiredSchemaDefId();

	/**
	 *	Get the optional CFDbKeyHash256 attribute DefSchemaId.
	 *
	 *	@return	The optional CFDbKeyHash256 attribute DefSchemaId.
	 */
	CFDbKeyHash256 getOptionalDefSchemaId();

	/**
	 *	Get the required ICFKeyHash256 attribute Id.
	 *
	 *	@return	The required ICFKeyHash256 attribute Id.
	 */
	ICFKeyHash256 getRequiredId();

	/**
	 *	Get the required String attribute Name.
	 *
	 *	@return	The required String attribute Name.
	 */
	String getRequiredName();

	/**
	 *	Get the optional String attribute DbName.
	 *
	 *	@return	The optional String attribute DbName.
	 */
	String getOptionalDbName();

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
	 *	Get the required boolean attribute PageData.
	 *
	 *	@return	The required boolean attribute PageData.
	 */
	boolean getRequiredPageData();

	/**
	 *	Get the optional CFDbKeyHash256 attribute PrimaryIndexId.
	 *
	 *	@return	The optional CFDbKeyHash256 attribute PrimaryIndexId.
	 */
	CFDbKeyHash256 getOptionalPrimaryIndexId();

	/**
	 *	Get the required String attribute TableClassCode.
	 *
	 *	@return	The required String attribute TableClassCode.
	 */
	String getRequiredTableClassCode();

	/**
	 *	Get the optional CFDbKeyHash256 attribute LookupIndexId.
	 *
	 *	@return	The optional CFDbKeyHash256 attribute LookupIndexId.
	 */
	CFDbKeyHash256 getOptionalLookupIndexId();

	/**
	 *	Get the optional CFDbKeyHash256 attribute AltIndexId.
	 *
	 *	@return	The optional CFDbKeyHash256 attribute AltIndexId.
	 */
	CFDbKeyHash256 getOptionalAltIndexId();

	/**
	 *	Get the optional CFDbKeyHash256 attribute QualifyingTableId.
	 *
	 *	@return	The optional CFDbKeyHash256 attribute QualifyingTableId.
	 */
	CFDbKeyHash256 getOptionalQualifyingTableId();

	/**
	 *	Get the required boolean attribute IsInstantiable.
	 *
	 *	@return	The required boolean attribute IsInstantiable.
	 */
	boolean getRequiredIsInstantiable();

	/**
	 *	Get the required boolean attribute HasHistory.
	 *
	 *	@return	The required boolean attribute HasHistory.
	 */
	boolean getRequiredHasHistory();

	/**
	 *	Get the required boolean attribute HasAuditColumns.
	 *
	 *	@return	The required boolean attribute HasAuditColumns.
	 */
	boolean getRequiredHasAuditColumns();

	/**
	 *	Get the required boolean attribute IsMutable.
	 *
	 *	@return	The required boolean attribute IsMutable.
	 */
	boolean getRequiredIsMutable();

	/**
	 *	Get the required boolean attribute IsServerOnly.
	 *
	 *	@return	The required boolean attribute IsServerOnly.
	 */
	boolean getRequiredIsServerOnly();

	/**
	 *	Get the required IBusModelPubSchema.LoaderBehaviourEnum attribute LoaderBehaviour.
	 *
	 *	@return	The required IBusModelPubSchema.LoaderBehaviourEnum attribute LoaderBehaviour.
	 */
	IBusModelPubSchema.LoaderBehaviourEnum getRequiredLoaderBehaviour();

	/**
	 *	Get the required IBusModelPubSchema.SecScopeEnum attribute SecScope.
	 *
	 *	@return	The required IBusModelPubSchema.SecScopeEnum attribute SecScope.
	 */
	IBusModelPubSchema.SecScopeEnum getRequiredSecScope();

	/**
	 *	Get the required IBusModelPubSchema.CodeVisibilityEnum attribute CodeVis.
	 *
	 *	@return	The required IBusModelPubSchema.CodeVisibilityEnum attribute CodeVis.
	 */
	IBusModelPubSchema.CodeVisibilityEnum getRequiredCodeVis();

}
