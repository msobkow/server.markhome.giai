// Description: Java 25 Protected Instance Edit Object interface for BusModel Table.

/*
 *	server.markhome.giai.BusModel
 *
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow
 *	
 *	server.markhome.giai.busmodel - Guided Intelligence Architecture Implementation v1.1.42 BusModel - Business Model
 *	
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow (mark.sobkow@gmail.com)
 *	
 *	Licensed under the GNU General Public License, Version 3.0 or later with classpath exception, or under a Commercial License
 *	purchased from Mark Stephen Sobkow by contacting him at mark.sobkow@gmail.com and negotiating terms to cover your legal
 *	requirements for your product and tool development plans, arrange payment using Canadian legal currency transfer facilities,
 *	and receive your customized Commercial License granting permission to extend and enhance the GNU GPL 3.0 or later licensed
 *	code base that comprises the Guided Intelligence Business Model definition and implementation.
 *	
 *	In the event that you purchase a Commercial Development License, your License will be terminated if your organization distributes the application source
 *	code externally, allows external users to access the resulting applications, or the organization is rebranded, merged, or restructured, or if you violate
 *	International or Canadian Legal Restrictions on Software Development and Deployment.
 *	
 *	In the event that you purchase a Commercial Distribution License, your License will be terminated if your oganization is rebranded, merged, or restructured.
 *	
 *	In the event that you purchase a Transferrable Commercial License, your License is only terminated if your organization develops or produces illegal software
 *	tools and technologies according to International Treaty Law, or Laws of the Country of Canada, in accordance with the legal restrictions on Canadian Application
 *	Source Code Development, Deployment, and Distribution.
 *	
 *	Any one of these Licenses comprises your organization's "License". You may not use these files nor derive variations of them except in compliance with the
 *	License or Commercial License applicable to the source code files in question.
 *	
 *	Samples of the Commercial License permission grants are available at the following URL.  You should also have received samples of the commercial licenses with
 *	this module of application code or configuration and driver data.
 *	
 *		https://msobkow.github.io/mark-stephen-sobkows-licenses/
 *		file:sample-giai-v1_1-ethical-development-license.txt
 *		file:sample-giai-v1_1-ethical-deployment-license.txt
 *		file:sample-giai-v1_1-ethical-distribution-license.txt
 *		file:sample-giai-v1_1-transferrable-ethical-license.txt
 *	
 *	but do not actually grant any permissions to your organization as they have not yet been negotiated for, paid for, or delivered to your organization; they are
 *	only examples of what permissions the Commercial Licenses grant.
 *	
 *	You may obtain a copy of the General Public License at:
 *	
 *		http://gnu.org/
 *	
 *	Unless required by applicable law or agreed to in writing, software distributed under the Licenses is distributed on an "AS IS" BASIS, WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND,
 *	either express or implied, unless required by International Law and Treaty Agreements with Canada as a Signatory as interpreted by the International Criminal Court, the Canadian
 *	Constition, the Canadian Charter of Rights, or Canadian Federal Law as interpreted by our Supreme Court of Canada.  See the Licenses for the specific language governing permissions
 *	and limitations under the Licenses.
 *	
 *	If you wish to modify and use this code without publishing your changes, or integrate it with proprietary code, please contact Mark Stephen Sobkow
 *	for a commercial license at mark.sobkow@gmail.com.
 *	
 *	SPDX-License-Identifier: GPL-3.0-or-later
 *	SPDX-License-Identifier: LicenseRef-sample-giai-v1_1-ethical-development-license
 *	SPDX-License-Identifier: LicenseRef-sample-giai-v1_1-ethical-deployment-license
 *	SPDX-License-Identifier: LicenseRef-sample-giai-v1_1-ethical-distribution-license
 *	SPDX-License-Identifier: LicenseRef-sample-giai-v1_1-transferrable-ethical-license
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
import server.markhome.giai.v1_1.fractal.gikbpub.*;
import server.markhome.giai.v1_1.busmodel.busmodelpub.*;
import server.markhome.giai.v1_1.busmodel.busmodelprot.*;
import server.markhome.giai.v1_1.secure.securepubobj.*;
import server.markhome.giai.v1_1.internet.internetpubobj.*;
import server.markhome.giai.v1_1.fractal.gikbpubobj.*;
import server.markhome.giai.v1_1.busmodel.busmodelpubobj.*;

public interface IBusModelProtTableEditObj
	extends IBusModelProtTableObj, IBusModelProtScopeEditObj
{
	/*
	 *	Get the original for this edition cast as the specified type.
	 *
	 *	@return The original, non-modifiable instance cast to a IBusModelProtTableObj.
	 */
	IBusModelProtTableObj getOrigAsTable();

	/**
	 *	Get the IBusModelProtSchemaDefObj instance referenced by the SchemaDef key.
	 *
	 *	@return	The IBusModelProtSchemaDefObj instance referenced by the SchemaDef key.
	 */
	IBusModelProtSchemaDefObj getRequiredContainerSchemaDef();

	/**
	 *	Get the required IBusModelProtSchemaDefObj instance referenced by the SchemaDef key.
	 *
	 *	@return	The required IBusModelProtSchemaDefObj instance referenced by the SchemaDef key.
	 */
	IBusModelProtSchemaDefObj getRequiredContainerSchemaDef( boolean forceRead );

	/**
	 *	Set the IBusModelProtSchemaDefObj instance referenced by the SchemaDef key.
	 *
	 *	@param	value	the IBusModelProtSchemaDefObj instance to be referenced by the SchemaDef key.
	 */
	void setRequiredContainerSchemaDef( IBusModelProtSchemaDefObj value );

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
	 *	Get a list IBusModelProtRelationObj instances referenced by the Relation key.
	 *
	 *	@return	The (potentially empty) list of IBusModelProtRelationObj instances referenced by the Relation key.
	 */
	List<IBusModelProtRelationObj> getOptionalComponentsRelation();

	/**
	 *	Get the IBusModelProtIndexObj instance referenced by the LookupIndex key.
	 *
	 *	@return	The IBusModelProtIndexObj instance referenced by the LookupIndex key.
	 */
	IBusModelProtIndexObj getOptionalLookupLookupIndex();

	/**
	 *	Get the optional IBusModelProtIndexObj instance referenced by the LookupIndex key.
	 *
	 *	@return	The optional IBusModelProtIndexObj instance referenced by the LookupIndex key.
	 */
	IBusModelProtIndexObj getOptionalLookupLookupIndex( boolean forceRead );

	/**
	 *	Set the IBusModelProtIndexObj instance referenced by the LookupIndex key.
	 *
	 *	@param	value	the IBusModelProtIndexObj instance to be referenced by the LookupIndex key.
	 */
	void setOptionalLookupLookupIndex( IBusModelProtIndexObj value );

	/**
	 *	Get the IBusModelProtIndexObj instance referenced by the AltIndex key.
	 *
	 *	@return	The IBusModelProtIndexObj instance referenced by the AltIndex key.
	 */
	IBusModelProtIndexObj getOptionalLookupAltIndex();

	/**
	 *	Get the optional IBusModelProtIndexObj instance referenced by the AltIndex key.
	 *
	 *	@return	The optional IBusModelProtIndexObj instance referenced by the AltIndex key.
	 */
	IBusModelProtIndexObj getOptionalLookupAltIndex( boolean forceRead );

	/**
	 *	Set the IBusModelProtIndexObj instance referenced by the AltIndex key.
	 *
	 *	@param	value	the IBusModelProtIndexObj instance to be referenced by the AltIndex key.
	 */
	void setOptionalLookupAltIndex( IBusModelProtIndexObj value );

	/**
	 *	Get the IBusModelProtTableObj instance referenced by the QualTable key.
	 *
	 *	@return	The IBusModelProtTableObj instance referenced by the QualTable key.
	 */
	IBusModelProtTableObj getOptionalLookupQualTable();

	/**
	 *	Get the optional IBusModelProtTableObj instance referenced by the QualTable key.
	 *
	 *	@return	The optional IBusModelProtTableObj instance referenced by the QualTable key.
	 */
	IBusModelProtTableObj getOptionalLookupQualTable( boolean forceRead );

	/**
	 *	Set the IBusModelProtTableObj instance referenced by the QualTable key.
	 *
	 *	@param	value	the IBusModelProtTableObj instance to be referenced by the QualTable key.
	 */
	void setOptionalLookupQualTable( IBusModelProtTableObj value );

	/**
	 *	Get a list IBusModelProtIndexObj instances referenced by the Index key.
	 *
	 *	@return	The (potentially empty) list of IBusModelProtIndexObj instances referenced by the Index key.
	 */
	List<IBusModelProtIndexObj> getOptionalComponentsIndex();

	/**
	 *	Get the IBusModelProtIndexObj instance referenced by the PrimaryIndex key.
	 *
	 *	@return	The IBusModelProtIndexObj instance referenced by the PrimaryIndex key.
	 */
	IBusModelProtIndexObj getOptionalLookupPrimaryIndex();

	/**
	 *	Get the optional IBusModelProtIndexObj instance referenced by the PrimaryIndex key.
	 *
	 *	@return	The optional IBusModelProtIndexObj instance referenced by the PrimaryIndex key.
	 */
	IBusModelProtIndexObj getOptionalLookupPrimaryIndex( boolean forceRead );

	/**
	 *	Set the IBusModelProtIndexObj instance referenced by the PrimaryIndex key.
	 *
	 *	@param	value	the IBusModelProtIndexObj instance to be referenced by the PrimaryIndex key.
	 */
	void setOptionalLookupPrimaryIndex( IBusModelProtIndexObj value );

	/**
	 *	Get a list IBusModelProtValueObj instances referenced by the Columns key.
	 *
	 *	@return	The (potentially empty) list of IBusModelProtValueObj instances referenced by the Columns key.
	 */
	List<IBusModelProtValueObj> getOptionalComponentsColumns();

	/**
	 *	Get a list IBusModelProtRelationObj instances referenced by the ReverseRelations key.
	 *
	 *	@return	The (potentially empty) list of IBusModelProtRelationObj instances referenced by the ReverseRelations key.
	 */
	List<IBusModelProtRelationObj> getOptionalChildrenReverseRelations();

	/**
	 *	Get a list IBusModelProtChainObj instances referenced by the Chains key.
	 *
	 *	@return	The (potentially empty) list of IBusModelProtChainObj instances referenced by the Chains key.
	 */
	List<IBusModelProtChainObj> getOptionalComponentsChains();

	/**
	 *	Get a list IBusModelProtDelTopDepObj instances referenced by the DelDep key.
	 *
	 *	@return	The (potentially empty) list of IBusModelProtDelTopDepObj instances referenced by the DelDep key.
	 */
	List<IBusModelProtDelTopDepObj> getOptionalComponentsDelDep();

	/**
	 *	Get a list IBusModelProtClearTopDepObj instances referenced by the ClearDep key.
	 *
	 *	@return	The (potentially empty) list of IBusModelProtClearTopDepObj instances referenced by the ClearDep key.
	 */
	List<IBusModelProtClearTopDepObj> getOptionalComponentsClearDep();

	/**
	 *	Get a list IBusModelProtServerMethodObj instances referenced by the ServerMethods key.
	 *
	 *	@return	The (potentially empty) list of IBusModelProtServerMethodObj instances referenced by the ServerMethods key.
	 */
	List<IBusModelProtServerMethodObj> getOptionalComponentsServerMethods();

	/**
	 *	Get a list IBusModelProtTweakObj instances referenced by the Tweaks key.
	 *
	 *	@return	The (potentially empty) list of IBusModelProtTweakObj instances referenced by the Tweaks key.
	 */
	List<IBusModelProtTweakObj> getOptionalComponentsTweaks();

	/**
	 *	Get the required ICFKeyHash384 attribute SchemaDefId.
	 *
	 *	@return	The required ICFKeyHash384 attribute SchemaDefId.
	 */
	ICFKeyHash384 getRequiredSchemaDefId();

	/**
	 *	Get the optional CFDbKeyHash384 attribute DefSchemaId.
	 *
	 *	@return	The optional CFDbKeyHash384 attribute DefSchemaId.
	 */
	CFDbKeyHash384 getOptionalDefSchemaId();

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
	 *	Get the optional String attribute DbName.
	 *
	 *	@return	The optional String attribute DbName.
	 */
	String getOptionalDbName();

	/**
	 *	Set the optional String attribute DbName.
	 *
	 *	@param value The optional String attribute DbName value to be applied.
	 */
	void setOptionalDbName(String value);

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
	 *	Get the required boolean attribute PageData.
	 *
	 *	@return	The required boolean attribute PageData.
	 */
	boolean getRequiredPageData();

	/**
	 *	Set the required boolean attribute PageData.
	 *
	 *	@param value The required boolean attribute PageData value to be applied.
	 */
	void setRequiredPageData(boolean value);

	/**
	 *	Get the optional CFDbKeyHash384 attribute PrimaryIndexId.
	 *
	 *	@return	The optional CFDbKeyHash384 attribute PrimaryIndexId.
	 */
	CFDbKeyHash384 getOptionalPrimaryIndexId();

	/**
	 *	Get the required String attribute TableClassCode.
	 *
	 *	@return	The required String attribute TableClassCode.
	 */
	String getRequiredTableClassCode();

	/**
	 *	Set the required String attribute TableClassCode.
	 *
	 *	@param value The required String attribute TableClassCode value to be applied.
	 */
	void setRequiredTableClassCode(String value);

	/**
	 *	Get the optional CFDbKeyHash384 attribute LookupIndexId.
	 *
	 *	@return	The optional CFDbKeyHash384 attribute LookupIndexId.
	 */
	CFDbKeyHash384 getOptionalLookupIndexId();

	/**
	 *	Get the optional CFDbKeyHash384 attribute AltIndexId.
	 *
	 *	@return	The optional CFDbKeyHash384 attribute AltIndexId.
	 */
	CFDbKeyHash384 getOptionalAltIndexId();

	/**
	 *	Get the optional CFDbKeyHash384 attribute QualifyingTableId.
	 *
	 *	@return	The optional CFDbKeyHash384 attribute QualifyingTableId.
	 */
	CFDbKeyHash384 getOptionalQualifyingTableId();

	/**
	 *	Get the required boolean attribute IsInstantiable.
	 *
	 *	@return	The required boolean attribute IsInstantiable.
	 */
	boolean getRequiredIsInstantiable();

	/**
	 *	Set the required boolean attribute IsInstantiable.
	 *
	 *	@param value The required boolean attribute IsInstantiable value to be applied.
	 */
	void setRequiredIsInstantiable(boolean value);

	/**
	 *	Get the required boolean attribute HasHistory.
	 *
	 *	@return	The required boolean attribute HasHistory.
	 */
	boolean getRequiredHasHistory();

	/**
	 *	Set the required boolean attribute HasHistory.
	 *
	 *	@param value The required boolean attribute HasHistory value to be applied.
	 */
	void setRequiredHasHistory(boolean value);

	/**
	 *	Get the required boolean attribute HasAuditColumns.
	 *
	 *	@return	The required boolean attribute HasAuditColumns.
	 */
	boolean getRequiredHasAuditColumns();

	/**
	 *	Set the required boolean attribute HasAuditColumns.
	 *
	 *	@param value The required boolean attribute HasAuditColumns value to be applied.
	 */
	void setRequiredHasAuditColumns(boolean value);

	/**
	 *	Get the required boolean attribute IsMutable.
	 *
	 *	@return	The required boolean attribute IsMutable.
	 */
	boolean getRequiredIsMutable();

	/**
	 *	Set the required boolean attribute IsMutable.
	 *
	 *	@param value The required boolean attribute IsMutable value to be applied.
	 */
	void setRequiredIsMutable(boolean value);

	/**
	 *	Get the required boolean attribute IsServerOnly.
	 *
	 *	@return	The required boolean attribute IsServerOnly.
	 */
	boolean getRequiredIsServerOnly();

	/**
	 *	Set the required boolean attribute IsServerOnly.
	 *
	 *	@param value The required boolean attribute IsServerOnly value to be applied.
	 */
	void setRequiredIsServerOnly(boolean value);

	/**
	 *	Get the required IBusModelPubSchema.LoaderBehaviourEnum attribute LoaderBehaviour.
	 *
	 *	@return	The required IBusModelPubSchema.LoaderBehaviourEnum attribute LoaderBehaviour.
	 */
	IBusModelPubSchema.LoaderBehaviourEnum getRequiredLoaderBehaviour();

	/**
	 *	Set the required IBusModelPubSchema.LoaderBehaviourEnum attribute LoaderBehaviour.
	 *
	 *	@param value The required IBusModelPubSchema.LoaderBehaviourEnum attribute LoaderBehaviour value to be applied.
	 */
	void setRequiredLoaderBehaviour(IBusModelPubSchema.LoaderBehaviourEnum value);

	/**
	 *	Get the required IBusModelPubSchema.SecScopeEnum attribute SecScope.
	 *
	 *	@return	The required IBusModelPubSchema.SecScopeEnum attribute SecScope.
	 */
	IBusModelPubSchema.SecScopeEnum getRequiredSecScope();

	/**
	 *	Set the required IBusModelPubSchema.SecScopeEnum attribute SecScope.
	 *
	 *	@param value The required IBusModelPubSchema.SecScopeEnum attribute SecScope value to be applied.
	 */
	void setRequiredSecScope(IBusModelPubSchema.SecScopeEnum value);

	/**
	 *	Get the required IBusModelPubSchema.CodeVisibilityEnum attribute CodeVis.
	 *
	 *	@return	The required IBusModelPubSchema.CodeVisibilityEnum attribute CodeVis.
	 */
	IBusModelPubSchema.CodeVisibilityEnum getRequiredCodeVis();

	/**
	 *	Set the required IBusModelPubSchema.CodeVisibilityEnum attribute CodeVis.
	 *
	 *	@param value The required IBusModelPubSchema.CodeVisibilityEnum attribute CodeVis value to be applied.
	 */
	void setRequiredCodeVis(IBusModelPubSchema.CodeVisibilityEnum value);

}
