// Description: Java 25 Object interface for BusModelPub Table.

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
import server.markhome.giai.v1_1.fractal.gikbpub.*;
import server.markhome.giai.v1_1.busmodel.busmodelpub.*;
import server.markhome.giai.v1_1.secure.securepubobj.*;
import server.markhome.giai.v1_1.internet.internetpubobj.*;
import server.markhome.giai.v1_1.fractal.gikbpubobj.*;

public interface IBusModelPubTableObj
	extends IBusModelPubScopeObj
{
	/**
	 *	Get the current edition of this Table instance as a IBusModelPubTableEditObj.
	 *
	 *	@return	The IBusModelPubTableEditObj edition of this instance.
	 */
	IBusModelPubTableEditObj getEditAsTable();

	/**
	 *	Get the IBusModelPubTableTableObj table cache which manages this instance.
	 *
	 *	@return	IBusModelPubTableTableObj table cache which manages this instance.
	 */
	IBusModelPubTableTableObj getTableTable();

	/**
	 *	Get the IBusModelPubTable instance which currently backs this instance.
	 *	<p>
	 *	This value <i>will</i> change for read-only instances, so you should
	 *	not hold on to the value as a reference anywhere outside the current call stack.
	 *
	 *	@return	IBusModelPubTable instance which currently backs this object.
	 */
	IBusModelPubTable getTableRec();

	/**
	 *	Get the required IBusModelPubSchemaDefObj instance referenced by the SchemaDef key.
	 *
	 *	@return	The required IBusModelPubSchemaDefObj instance referenced by the SchemaDef key.
	 */
	IBusModelPubSchemaDefObj getRequiredContainerSchemaDef();

	/**
	 *	Get the required IBusModelPubSchemaDefObj instance referenced by the SchemaDef key.
	 *
	 *	@return	The required IBusModelPubSchemaDefObj instance referenced by the SchemaDef key.
	 */
	IBusModelPubSchemaDefObj getRequiredContainerSchemaDef( boolean forceRead );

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
	 *	Get the array of optional IBusModelPubRelationObj array of instances referenced by the Relation key.
	 *
	 *	@return	The optional IBusModelPubRelationObj[] array of instances referenced by the Relation key.
	 */
	List<IBusModelPubRelationObj> getOptionalComponentsRelation();

	/**
	 *	Get the array of optional IBusModelPubRelationObj array of instances referenced by the Relation key.
	 *
	 *	@return	The optional IBusModelPubRelationObj[] array of instances referenced by the Relation key.
	 */
	List<IBusModelPubRelationObj> getOptionalComponentsRelation( boolean forceRead );

	/**
	 *	Get the optional IBusModelPubIndexObj instance referenced by the LookupIndex key.
	 *
	 *	@return	The optional IBusModelPubIndexObj instance referenced by the LookupIndex key.
	 */
	IBusModelPubIndexObj getOptionalLookupLookupIndex();

	/**
	 *	Get the optional IBusModelPubIndexObj instance referenced by the LookupIndex key.
	 *
	 *	@return	The optional IBusModelPubIndexObj instance referenced by the LookupIndex key.
	 */
	IBusModelPubIndexObj getOptionalLookupLookupIndex( boolean forceRead );

	/**
	 *	Get the optional IBusModelPubIndexObj instance referenced by the AltIndex key.
	 *
	 *	@return	The optional IBusModelPubIndexObj instance referenced by the AltIndex key.
	 */
	IBusModelPubIndexObj getOptionalLookupAltIndex();

	/**
	 *	Get the optional IBusModelPubIndexObj instance referenced by the AltIndex key.
	 *
	 *	@return	The optional IBusModelPubIndexObj instance referenced by the AltIndex key.
	 */
	IBusModelPubIndexObj getOptionalLookupAltIndex( boolean forceRead );

	/**
	 *	Get the optional IBusModelPubTableObj instance referenced by the QualTable key.
	 *
	 *	@return	The optional IBusModelPubTableObj instance referenced by the QualTable key.
	 */
	IBusModelPubTableObj getOptionalLookupQualTable();

	/**
	 *	Get the optional IBusModelPubTableObj instance referenced by the QualTable key.
	 *
	 *	@return	The optional IBusModelPubTableObj instance referenced by the QualTable key.
	 */
	IBusModelPubTableObj getOptionalLookupQualTable( boolean forceRead );

	/**
	 *	Get the array of optional IBusModelPubIndexObj array of instances referenced by the Index key.
	 *
	 *	@return	The optional IBusModelPubIndexObj[] array of instances referenced by the Index key.
	 */
	List<IBusModelPubIndexObj> getOptionalComponentsIndex();

	/**
	 *	Get the array of optional IBusModelPubIndexObj array of instances referenced by the Index key.
	 *
	 *	@return	The optional IBusModelPubIndexObj[] array of instances referenced by the Index key.
	 */
	List<IBusModelPubIndexObj> getOptionalComponentsIndex( boolean forceRead );

	/**
	 *	Get the optional IBusModelPubIndexObj instance referenced by the PrimaryIndex key.
	 *
	 *	@return	The optional IBusModelPubIndexObj instance referenced by the PrimaryIndex key.
	 */
	IBusModelPubIndexObj getOptionalLookupPrimaryIndex();

	/**
	 *	Get the optional IBusModelPubIndexObj instance referenced by the PrimaryIndex key.
	 *
	 *	@return	The optional IBusModelPubIndexObj instance referenced by the PrimaryIndex key.
	 */
	IBusModelPubIndexObj getOptionalLookupPrimaryIndex( boolean forceRead );

	/**
	 *	Get the array of optional IBusModelPubValueObj array of instances referenced by the Columns key.
	 *
	 *	@return	The optional IBusModelPubValueObj[] array of instances referenced by the Columns key.
	 */
	List<IBusModelPubValueObj> getOptionalComponentsColumns();

	/**
	 *	Get the array of optional IBusModelPubValueObj array of instances referenced by the Columns key.
	 *
	 *	@return	The optional IBusModelPubValueObj[] array of instances referenced by the Columns key.
	 */
	List<IBusModelPubValueObj> getOptionalComponentsColumns( boolean forceRead );

	/**
	 *	Get the array of optional IBusModelPubRelationObj array of instances referenced by the ReverseRelations key.
	 *
	 *	@return	The optional IBusModelPubRelationObj[] array of instances referenced by the ReverseRelations key.
	 */
	List<IBusModelPubRelationObj> getOptionalChildrenReverseRelations();

	/**
	 *	Get the array of optional IBusModelPubRelationObj array of instances referenced by the ReverseRelations key.
	 *
	 *	@return	The optional IBusModelPubRelationObj[] array of instances referenced by the ReverseRelations key.
	 */
	List<IBusModelPubRelationObj> getOptionalChildrenReverseRelations( boolean forceRead );

	/**
	 *	Get the array of optional IBusModelPubChainObj array of instances referenced by the Chains key.
	 *
	 *	@return	The optional IBusModelPubChainObj[] array of instances referenced by the Chains key.
	 */
	List<IBusModelPubChainObj> getOptionalComponentsChains();

	/**
	 *	Get the array of optional IBusModelPubChainObj array of instances referenced by the Chains key.
	 *
	 *	@return	The optional IBusModelPubChainObj[] array of instances referenced by the Chains key.
	 */
	List<IBusModelPubChainObj> getOptionalComponentsChains( boolean forceRead );

	/**
	 *	Get the array of optional IBusModelPubDelTopDepObj array of instances referenced by the DelDep key.
	 *
	 *	@return	The optional IBusModelPubDelTopDepObj[] array of instances referenced by the DelDep key.
	 */
	List<IBusModelPubDelTopDepObj> getOptionalComponentsDelDep();

	/**
	 *	Get the array of optional IBusModelPubDelTopDepObj array of instances referenced by the DelDep key.
	 *
	 *	@return	The optional IBusModelPubDelTopDepObj[] array of instances referenced by the DelDep key.
	 */
	List<IBusModelPubDelTopDepObj> getOptionalComponentsDelDep( boolean forceRead );

	/**
	 *	Get the array of optional IBusModelPubClearTopDepObj array of instances referenced by the ClearDep key.
	 *
	 *	@return	The optional IBusModelPubClearTopDepObj[] array of instances referenced by the ClearDep key.
	 */
	List<IBusModelPubClearTopDepObj> getOptionalComponentsClearDep();

	/**
	 *	Get the array of optional IBusModelPubClearTopDepObj array of instances referenced by the ClearDep key.
	 *
	 *	@return	The optional IBusModelPubClearTopDepObj[] array of instances referenced by the ClearDep key.
	 */
	List<IBusModelPubClearTopDepObj> getOptionalComponentsClearDep( boolean forceRead );

	/**
	 *	Get the array of optional IBusModelPubServerMethodObj array of instances referenced by the ServerMethods key.
	 *
	 *	@return	The optional IBusModelPubServerMethodObj[] array of instances referenced by the ServerMethods key.
	 */
	List<IBusModelPubServerMethodObj> getOptionalComponentsServerMethods();

	/**
	 *	Get the array of optional IBusModelPubServerMethodObj array of instances referenced by the ServerMethods key.
	 *
	 *	@return	The optional IBusModelPubServerMethodObj[] array of instances referenced by the ServerMethods key.
	 */
	List<IBusModelPubServerMethodObj> getOptionalComponentsServerMethods( boolean forceRead );

	/**
	 *	Get the array of optional IBusModelPubTweakObj array of instances referenced by the Tweaks key.
	 *
	 *	@return	The optional IBusModelPubTweakObj[] array of instances referenced by the Tweaks key.
	 */
	List<IBusModelPubTweakObj> getOptionalComponentsTweaks();

	/**
	 *	Get the array of optional IBusModelPubTweakObj array of instances referenced by the Tweaks key.
	 *
	 *	@return	The optional IBusModelPubTweakObj[] array of instances referenced by the Tweaks key.
	 */
	List<IBusModelPubTweakObj> getOptionalComponentsTweaks( boolean forceRead );

	/**
	 *	Get the required CFDbKeyHash384 attribute SchemaDefId.
	 *
	 *	@return	The required CFDbKeyHash384 attribute SchemaDefId.
	 */
	CFDbKeyHash384 getRequiredSchemaDefId();

	/**
	 *	Get the optional CFDbKeyHash384 attribute DefSchemaId.
	 *
	 *	@return	The optional CFDbKeyHash384 attribute DefSchemaId.
	 */
	CFDbKeyHash384 getOptionalDefSchemaId();

	/**
	 *	Get the required CFDbKeyHash384 attribute Id.
	 *
	 *	@return	The required CFDbKeyHash384 attribute Id.
	 */
	CFDbKeyHash384 getRequiredId();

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
