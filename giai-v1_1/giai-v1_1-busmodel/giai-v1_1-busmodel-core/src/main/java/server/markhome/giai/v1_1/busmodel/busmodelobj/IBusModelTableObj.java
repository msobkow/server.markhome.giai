// Description: Java 25 Object interface for BusModel Table.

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

package server.markhome.giai.v1_1.busmodel.busmodelobj;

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
import server.markhome.giai.v1_1.busmodel.busmodel.*;
import server.markhome.giai.v1_1.secure.securepubobj.*;
import server.markhome.giai.v1_1.internet.internetpubobj.*;
import server.markhome.giai.v1_1.fractal.gikbpubobj.*;
import server.markhome.giai.v1_1.busmodel.busmodelpubobj.*;
import server.markhome.giai.v1_1.busmodel.busmodelprotobj.*;

public interface IBusModelTableObj
	extends IBusModelScopeObj
{
	/**
	 *	Get the current edition of this Table instance as a IBusModelTableEditObj.
	 *
	 *	@return	The IBusModelTableEditObj edition of this instance.
	 */
	IBusModelTableEditObj getEditAsTable();

	/**
	 *	Get the IBusModelTableTableObj table cache which manages this instance.
	 *
	 *	@return	IBusModelTableTableObj table cache which manages this instance.
	 */
	IBusModelTableTableObj getTableTable();

	/**
	 *	Get the IBusModelTable instance which currently backs this instance.
	 *	<p>
	 *	This value <i>will</i> change for read-only instances, so you should
	 *	not hold on to the value as a reference anywhere outside the current call stack.
	 *
	 *	@return	IBusModelTable instance which currently backs this object.
	 */
	IBusModelTable getTableRec();

	/**
	 *	Get the required IBusModelSchemaDefObj instance referenced by the SchemaDef key.
	 *
	 *	@return	The required IBusModelSchemaDefObj instance referenced by the SchemaDef key.
	 */
	IBusModelSchemaDefObj getRequiredContainerSchemaDef();

	/**
	 *	Get the required IBusModelSchemaDefObj instance referenced by the SchemaDef key.
	 *
	 *	@return	The required IBusModelSchemaDefObj instance referenced by the SchemaDef key.
	 */
	IBusModelSchemaDefObj getRequiredContainerSchemaDef( boolean forceRead );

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
	 *	Get the array of optional IBusModelRelationObj array of instances referenced by the Relation key.
	 *
	 *	@return	The optional IBusModelRelationObj[] array of instances referenced by the Relation key.
	 */
	List<IBusModelRelationObj> getOptionalComponentsRelation();

	/**
	 *	Get the array of optional IBusModelRelationObj array of instances referenced by the Relation key.
	 *
	 *	@return	The optional IBusModelRelationObj[] array of instances referenced by the Relation key.
	 */
	List<IBusModelRelationObj> getOptionalComponentsRelation( boolean forceRead );

	/**
	 *	Get the optional IBusModelIndexObj instance referenced by the LookupIndex key.
	 *
	 *	@return	The optional IBusModelIndexObj instance referenced by the LookupIndex key.
	 */
	IBusModelIndexObj getOptionalLookupLookupIndex();

	/**
	 *	Get the optional IBusModelIndexObj instance referenced by the LookupIndex key.
	 *
	 *	@return	The optional IBusModelIndexObj instance referenced by the LookupIndex key.
	 */
	IBusModelIndexObj getOptionalLookupLookupIndex( boolean forceRead );

	/**
	 *	Get the optional IBusModelIndexObj instance referenced by the AltIndex key.
	 *
	 *	@return	The optional IBusModelIndexObj instance referenced by the AltIndex key.
	 */
	IBusModelIndexObj getOptionalLookupAltIndex();

	/**
	 *	Get the optional IBusModelIndexObj instance referenced by the AltIndex key.
	 *
	 *	@return	The optional IBusModelIndexObj instance referenced by the AltIndex key.
	 */
	IBusModelIndexObj getOptionalLookupAltIndex( boolean forceRead );

	/**
	 *	Get the optional IBusModelTableObj instance referenced by the QualTable key.
	 *
	 *	@return	The optional IBusModelTableObj instance referenced by the QualTable key.
	 */
	IBusModelTableObj getOptionalLookupQualTable();

	/**
	 *	Get the optional IBusModelTableObj instance referenced by the QualTable key.
	 *
	 *	@return	The optional IBusModelTableObj instance referenced by the QualTable key.
	 */
	IBusModelTableObj getOptionalLookupQualTable( boolean forceRead );

	/**
	 *	Get the array of optional IBusModelIndexObj array of instances referenced by the Index key.
	 *
	 *	@return	The optional IBusModelIndexObj[] array of instances referenced by the Index key.
	 */
	List<IBusModelIndexObj> getOptionalComponentsIndex();

	/**
	 *	Get the array of optional IBusModelIndexObj array of instances referenced by the Index key.
	 *
	 *	@return	The optional IBusModelIndexObj[] array of instances referenced by the Index key.
	 */
	List<IBusModelIndexObj> getOptionalComponentsIndex( boolean forceRead );

	/**
	 *	Get the optional IBusModelIndexObj instance referenced by the PrimaryIndex key.
	 *
	 *	@return	The optional IBusModelIndexObj instance referenced by the PrimaryIndex key.
	 */
	IBusModelIndexObj getOptionalLookupPrimaryIndex();

	/**
	 *	Get the optional IBusModelIndexObj instance referenced by the PrimaryIndex key.
	 *
	 *	@return	The optional IBusModelIndexObj instance referenced by the PrimaryIndex key.
	 */
	IBusModelIndexObj getOptionalLookupPrimaryIndex( boolean forceRead );

	/**
	 *	Get the array of optional IBusModelValueObj array of instances referenced by the Columns key.
	 *
	 *	@return	The optional IBusModelValueObj[] array of instances referenced by the Columns key.
	 */
	List<IBusModelValueObj> getOptionalComponentsColumns();

	/**
	 *	Get the array of optional IBusModelValueObj array of instances referenced by the Columns key.
	 *
	 *	@return	The optional IBusModelValueObj[] array of instances referenced by the Columns key.
	 */
	List<IBusModelValueObj> getOptionalComponentsColumns( boolean forceRead );

	/**
	 *	Get the array of optional IBusModelRelationObj array of instances referenced by the ReverseRelations key.
	 *
	 *	@return	The optional IBusModelRelationObj[] array of instances referenced by the ReverseRelations key.
	 */
	List<IBusModelRelationObj> getOptionalChildrenReverseRelations();

	/**
	 *	Get the array of optional IBusModelRelationObj array of instances referenced by the ReverseRelations key.
	 *
	 *	@return	The optional IBusModelRelationObj[] array of instances referenced by the ReverseRelations key.
	 */
	List<IBusModelRelationObj> getOptionalChildrenReverseRelations( boolean forceRead );

	/**
	 *	Get the array of optional IBusModelChainObj array of instances referenced by the Chains key.
	 *
	 *	@return	The optional IBusModelChainObj[] array of instances referenced by the Chains key.
	 */
	List<IBusModelChainObj> getOptionalComponentsChains();

	/**
	 *	Get the array of optional IBusModelChainObj array of instances referenced by the Chains key.
	 *
	 *	@return	The optional IBusModelChainObj[] array of instances referenced by the Chains key.
	 */
	List<IBusModelChainObj> getOptionalComponentsChains( boolean forceRead );

	/**
	 *	Get the array of optional IBusModelDelTopDepObj array of instances referenced by the DelDep key.
	 *
	 *	@return	The optional IBusModelDelTopDepObj[] array of instances referenced by the DelDep key.
	 */
	List<IBusModelDelTopDepObj> getOptionalComponentsDelDep();

	/**
	 *	Get the array of optional IBusModelDelTopDepObj array of instances referenced by the DelDep key.
	 *
	 *	@return	The optional IBusModelDelTopDepObj[] array of instances referenced by the DelDep key.
	 */
	List<IBusModelDelTopDepObj> getOptionalComponentsDelDep( boolean forceRead );

	/**
	 *	Get the array of optional IBusModelClearTopDepObj array of instances referenced by the ClearDep key.
	 *
	 *	@return	The optional IBusModelClearTopDepObj[] array of instances referenced by the ClearDep key.
	 */
	List<IBusModelClearTopDepObj> getOptionalComponentsClearDep();

	/**
	 *	Get the array of optional IBusModelClearTopDepObj array of instances referenced by the ClearDep key.
	 *
	 *	@return	The optional IBusModelClearTopDepObj[] array of instances referenced by the ClearDep key.
	 */
	List<IBusModelClearTopDepObj> getOptionalComponentsClearDep( boolean forceRead );

	/**
	 *	Get the array of optional IBusModelServerMethodObj array of instances referenced by the ServerMethods key.
	 *
	 *	@return	The optional IBusModelServerMethodObj[] array of instances referenced by the ServerMethods key.
	 */
	List<IBusModelServerMethodObj> getOptionalComponentsServerMethods();

	/**
	 *	Get the array of optional IBusModelServerMethodObj array of instances referenced by the ServerMethods key.
	 *
	 *	@return	The optional IBusModelServerMethodObj[] array of instances referenced by the ServerMethods key.
	 */
	List<IBusModelServerMethodObj> getOptionalComponentsServerMethods( boolean forceRead );

	/**
	 *	Get the array of optional IBusModelTweakObj array of instances referenced by the Tweaks key.
	 *
	 *	@return	The optional IBusModelTweakObj[] array of instances referenced by the Tweaks key.
	 */
	List<IBusModelTweakObj> getOptionalComponentsTweaks();

	/**
	 *	Get the array of optional IBusModelTweakObj array of instances referenced by the Tweaks key.
	 *
	 *	@return	The optional IBusModelTweakObj[] array of instances referenced by the Tweaks key.
	 */
	List<IBusModelTweakObj> getOptionalComponentsTweaks( boolean forceRead );

	/**
	 *	Get the required ICFKeyHash384 attribute SchemaDefId.
	 *
	 *	@return	The required ICFKeyHash384 attribute SchemaDefId.
	 */
	ICFKeyHash384 getRequiredSchemaDefId();

	/**
	 *	Get the optional ICFKeyHash384 attribute DefSchemaId.
	 *
	 *	@return	The optional ICFKeyHash384 attribute DefSchemaId.
	 */
	ICFKeyHash384 getOptionalDefSchemaId();

	/**
	 *	Get the required ICFKeyHash384 attribute Id.
	 *
	 *	@return	The required ICFKeyHash384 attribute Id.
	 */
	ICFKeyHash384 getRequiredId();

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
	 *	Get the optional ICFKeyHash384 attribute PrimaryIndexId.
	 *
	 *	@return	The optional ICFKeyHash384 attribute PrimaryIndexId.
	 */
	ICFKeyHash384 getOptionalPrimaryIndexId();

	/**
	 *	Get the required String attribute TableClassCode.
	 *
	 *	@return	The required String attribute TableClassCode.
	 */
	String getRequiredTableClassCode();

	/**
	 *	Get the optional ICFKeyHash384 attribute LookupIndexId.
	 *
	 *	@return	The optional ICFKeyHash384 attribute LookupIndexId.
	 */
	ICFKeyHash384 getOptionalLookupIndexId();

	/**
	 *	Get the optional ICFKeyHash384 attribute AltIndexId.
	 *
	 *	@return	The optional ICFKeyHash384 attribute AltIndexId.
	 */
	ICFKeyHash384 getOptionalAltIndexId();

	/**
	 *	Get the optional ICFKeyHash384 attribute QualifyingTableId.
	 *
	 *	@return	The optional ICFKeyHash384 attribute QualifyingTableId.
	 */
	ICFKeyHash384 getOptionalQualifyingTableId();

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

	List<IBusModelRelationObj> getOnlyOwnerRelations();
	List<IBusModelRelationObj> getContainerOwnerRelations();
	IBusModelRelationObj getContainerRelation();
	IBusModelRelationObj getInheritedContainerRelation();
	IBusModelRelationObj getOwnerRelation();
	IBusModelRelationObj getInheritedOwnerRelation();
	List<IBusModelRelationObj> getOwnerLookupRelations();
	List<IBusModelRelationObj> getOwnerContainerNamedLookupChainRelations();
	List<IBusModelAtomObj> getChildrenAtoms();
	IBusModelRelationObj getSuperClassRelation();
	List<IBusModelRelationObj> getSubClassRelations();
	IBusModelIndexObj getPrimaryKeyIndex();
	List<IBusModelRelationObj> getFactoryOwnerRelations();
	List<IBusModelIndexObj> getInheritedIndexes();
	List<IBusModelIndexObj> getChildrenIndexes();
	List<IBusModelRelationObj> getInheritedRelations();
	List<IBusModelRelationObj> getChildrenRelations();

}
