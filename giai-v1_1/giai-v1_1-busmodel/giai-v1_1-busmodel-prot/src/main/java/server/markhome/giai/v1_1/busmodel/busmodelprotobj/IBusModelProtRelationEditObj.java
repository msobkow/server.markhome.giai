// Description: Java 25 Protected Instance Edit Object interface for BusModel Relation.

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

public interface IBusModelProtRelationEditObj
	extends IBusModelProtRelationObj, IBusModelProtScopeEditObj
{
	/*
	 *	Get the original for this edition cast as the specified type.
	 *
	 *	@return The original, non-modifiable instance cast to a IBusModelProtRelationObj.
	 */
	IBusModelProtRelationObj getOrigAsRelation();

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
	 *	Get the IBusModelProtTableObj instance referenced by the FromTable key.
	 *
	 *	@return	The IBusModelProtTableObj instance referenced by the FromTable key.
	 */
	IBusModelProtTableObj getRequiredContainerFromTable();

	/**
	 *	Get the required IBusModelProtTableObj instance referenced by the FromTable key.
	 *
	 *	@return	The required IBusModelProtTableObj instance referenced by the FromTable key.
	 */
	IBusModelProtTableObj getRequiredContainerFromTable( boolean forceRead );

	/**
	 *	Set the IBusModelProtTableObj instance referenced by the FromTable key.
	 *
	 *	@param	value	the IBusModelProtTableObj instance to be referenced by the FromTable key.
	 */
	void setRequiredContainerFromTable( IBusModelProtTableObj value );

	/**
	 *	Get a list IBusModelProtRelationColObj instances referenced by the Columns key.
	 *
	 *	@return	The (potentially empty) list of IBusModelProtRelationColObj instances referenced by the Columns key.
	 */
	List<IBusModelProtRelationColObj> getOptionalComponentsColumns();

	/**
	 *	Get a list IBusModelProtPopTopDepObj instances referenced by the PopDep key.
	 *
	 *	@return	The (potentially empty) list of IBusModelProtPopTopDepObj instances referenced by the PopDep key.
	 */
	List<IBusModelProtPopTopDepObj> getOptionalComponentsPopDep();

	/**
	 *	Get the IBusModelProtIndexObj instance referenced by the FromIndex key.
	 *
	 *	@return	The IBusModelProtIndexObj instance referenced by the FromIndex key.
	 */
	IBusModelProtIndexObj getRequiredLookupFromIndex();

	/**
	 *	Get the required IBusModelProtIndexObj instance referenced by the FromIndex key.
	 *
	 *	@return	The required IBusModelProtIndexObj instance referenced by the FromIndex key.
	 */
	IBusModelProtIndexObj getRequiredLookupFromIndex( boolean forceRead );

	/**
	 *	Set the IBusModelProtIndexObj instance referenced by the FromIndex key.
	 *
	 *	@param	value	the IBusModelProtIndexObj instance to be referenced by the FromIndex key.
	 */
	void setRequiredLookupFromIndex( IBusModelProtIndexObj value );

	/**
	 *	Get the IBusModelProtTableObj instance referenced by the ToTable key.
	 *
	 *	@return	The IBusModelProtTableObj instance referenced by the ToTable key.
	 */
	IBusModelProtTableObj getRequiredLookupToTable();

	/**
	 *	Get the required IBusModelProtTableObj instance referenced by the ToTable key.
	 *
	 *	@return	The required IBusModelProtTableObj instance referenced by the ToTable key.
	 */
	IBusModelProtTableObj getRequiredLookupToTable( boolean forceRead );

	/**
	 *	Set the IBusModelProtTableObj instance referenced by the ToTable key.
	 *
	 *	@param	value	the IBusModelProtTableObj instance to be referenced by the ToTable key.
	 */
	void setRequiredLookupToTable( IBusModelProtTableObj value );

	/**
	 *	Get the IBusModelProtIndexObj instance referenced by the ToIndex key.
	 *
	 *	@return	The IBusModelProtIndexObj instance referenced by the ToIndex key.
	 */
	IBusModelProtIndexObj getRequiredLookupToIndex();

	/**
	 *	Get the required IBusModelProtIndexObj instance referenced by the ToIndex key.
	 *
	 *	@return	The required IBusModelProtIndexObj instance referenced by the ToIndex key.
	 */
	IBusModelProtIndexObj getRequiredLookupToIndex( boolean forceRead );

	/**
	 *	Set the IBusModelProtIndexObj instance referenced by the ToIndex key.
	 *
	 *	@param	value	the IBusModelProtIndexObj instance to be referenced by the ToIndex key.
	 */
	void setRequiredLookupToIndex( IBusModelProtIndexObj value );

	/**
	 *	Get the IBusModelProtRelationObj instance referenced by the Narrowed key.
	 *
	 *	@return	The IBusModelProtRelationObj instance referenced by the Narrowed key.
	 */
	IBusModelProtRelationObj getOptionalLookupNarrowed();

	/**
	 *	Get the optional IBusModelProtRelationObj instance referenced by the Narrowed key.
	 *
	 *	@return	The optional IBusModelProtRelationObj instance referenced by the Narrowed key.
	 */
	IBusModelProtRelationObj getOptionalLookupNarrowed( boolean forceRead );

	/**
	 *	Set the IBusModelProtRelationObj instance referenced by the Narrowed key.
	 *
	 *	@param	value	the IBusModelProtRelationObj instance to be referenced by the Narrowed key.
	 */
	void setOptionalLookupNarrowed( IBusModelProtRelationObj value );

	/**
	 *	Get the required ICFKeyHash384 attribute TableId.
	 *
	 *	@return	The required ICFKeyHash384 attribute TableId.
	 */
	ICFKeyHash384 getRequiredTableId();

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
	 *	Get the required IBusModelPubSchema.RelationTypeEnum attribute RelationType.
	 *
	 *	@return	The required IBusModelPubSchema.RelationTypeEnum attribute RelationType.
	 */
	IBusModelPubSchema.RelationTypeEnum getRequiredRelationType();

	/**
	 *	Set the required IBusModelPubSchema.RelationTypeEnum attribute RelationType.
	 *
	 *	@param value The required IBusModelPubSchema.RelationTypeEnum attribute RelationType value to be applied.
	 */
	void setRequiredRelationType(IBusModelPubSchema.RelationTypeEnum value);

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
	 *	Get the optional String attribute Suffix.
	 *
	 *	@return	The optional String attribute Suffix.
	 */
	String getOptionalSuffix();

	/**
	 *	Set the optional String attribute Suffix.
	 *
	 *	@param value The optional String attribute Suffix value to be applied.
	 */
	void setOptionalSuffix(String value);

	/**
	 *	Get the required ICFKeyHash384 attribute FromIndexId.
	 *
	 *	@return	The required ICFKeyHash384 attribute FromIndexId.
	 */
	ICFKeyHash384 getRequiredFromIndexId();

	/**
	 *	Get the required ICFKeyHash384 attribute ToTableId.
	 *
	 *	@return	The required ICFKeyHash384 attribute ToTableId.
	 */
	ICFKeyHash384 getRequiredToTableId();

	/**
	 *	Get the required ICFKeyHash384 attribute ToIndexId.
	 *
	 *	@return	The required ICFKeyHash384 attribute ToIndexId.
	 */
	ICFKeyHash384 getRequiredToIndexId();

	/**
	 *	Get the required boolean attribute IsRequired.
	 *
	 *	@return	The required boolean attribute IsRequired.
	 */
	boolean getRequiredIsRequired();

	/**
	 *	Set the required boolean attribute IsRequired.
	 *
	 *	@param value The required boolean attribute IsRequired value to be applied.
	 */
	void setRequiredIsRequired(boolean value);

	/**
	 *	Get the required boolean attribute IsXsdContainer.
	 *
	 *	@return	The required boolean attribute IsXsdContainer.
	 */
	boolean getRequiredIsXsdContainer();

	/**
	 *	Set the required boolean attribute IsXsdContainer.
	 *
	 *	@param value The required boolean attribute IsXsdContainer value to be applied.
	 */
	void setRequiredIsXsdContainer(boolean value);

	/**
	 *	Get the required boolean attribute IsLateResolver.
	 *
	 *	@return	The required boolean attribute IsLateResolver.
	 */
	boolean getRequiredIsLateResolver();

	/**
	 *	Set the required boolean attribute IsLateResolver.
	 *
	 *	@param value The required boolean attribute IsLateResolver value to be applied.
	 */
	void setRequiredIsLateResolver(boolean value);

	/**
	 *	Get the required boolean attribute AllowAddendum.
	 *
	 *	@return	The required boolean attribute AllowAddendum.
	 */
	boolean getRequiredAllowAddendum();

	/**
	 *	Set the required boolean attribute AllowAddendum.
	 *
	 *	@param value The required boolean attribute AllowAddendum value to be applied.
	 */
	void setRequiredAllowAddendum(boolean value);

	/**
	 *	Get the optional CFDbKeyHash384 attribute NarrowedId.
	 *
	 *	@return	The optional CFDbKeyHash384 attribute NarrowedId.
	 */
	CFDbKeyHash384 getOptionalNarrowedId();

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
