// Description: Java 25 Object interface for BusModel Value.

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

public interface IBusModelValueObj
	extends ICFAnyObj
{
	/**
	 *	Initially, the class code for an object is IBusModelValue.CLASS_CODE, but the Obj layer relies on class code translation to map those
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
	 *	Realise this instance of a Value.
	 *
	 *	@return	BusModelValueObj instance which should be subsequently referenced.
	 */
	IBusModelValueObj realise();

	/**
	 *	Forget this instance from the cache.
	 *	<p>
	 *	This method should only be invoked by implementation internals.
	 */
	void forget();

	/**
	 *	Re-read this instance by it's primary key.
	 *
	 *	@return	IBusModelValueObj the reference to the cached or read (realised) instance.
	 */
	IBusModelValueObj read();

	/**
	 *	Re-read this instance by it's primary key.
	 *
	 *	@return	IBusModelValueObj the reference to the cached or read (realised) instance.
	 */
	IBusModelValueObj read( boolean forceRead );

	/**
	 *	Move this object up in the chain and refresh the cache.
	 *
	 *	@return	IBusModelValueObj the reference to the moved and refreshed instance.
	 */
	IBusModelValueObj moveUp();

	/**
	 *	Move this object down in the chain and refresh the cache.
	 *
	 *	@return	IBusModelValueObj the reference to the moved and refreshed instance.
	 */
	IBusModelValueObj moveDown();

	/**
	 *	Initialize and return a locked edition of this Value instance.
	 *
	 *	@return	The newly locked IBusModelValueEditObj edition of this instance.
	 */
	IBusModelValueEditObj beginEdit();

	/**
	 *	End this edition of this Value instance.
	 *
	 *	@throws	CFNotSupportedException if you try to end a read-only view.
	 */
	void endEdit();

	/**
	 *	Get the current edition of this Value instance.
	 *
	 *	@return	The IBusModelValueEditObj edition of this instance.
	 */
	IBusModelValueEditObj getEdit();

	/**
	 *	Get the current edition of this Value instance as a IBusModelValueEditObj.
	 *
	 *	@return	The IBusModelValueEditObj edition of this instance.
	 */
	IBusModelValueEditObj getEditAsValue();

	/**
	 *	Get the IBusModelValueTableObj table cache which manages this instance.
	 *
	 *	@return	IBusModelValueTableObj table cache which manages this instance.
	 */
	IBusModelValueTableObj getValueTable();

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
	 *	Get the IBusModelValue instance which currently backs this instance.
	 *	<p>
	 *	This value <i>will</i> change for read-only instances, so you should
	 *	not hold on to the value as a reference anywhere outside the current call stack.
	 *
	 *	@return	IBusModelValue instance which currently backs this object.
	 */
	IBusModelValue getRec();

	/**
	 *	Internal use only.
	 */
	void setRec( IBusModelValue value );

	/**
	 *	Get the IBusModelValue instance which currently backs this instance.
	 *	<p>
	 *	This value <i>will</i> change for read-only instances, so you should
	 *	not hold on to the value as a reference anywhere outside the current call stack.
	 *
	 *	@return	IBusModelValue instance which currently backs this object.
	 */
	IBusModelValue getValueRec();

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
	 *	Get the required IBusModelScopeObj instance referenced by the Scope key.
	 *
	 *	@return	The required IBusModelScopeObj instance referenced by the Scope key.
	 */
	IBusModelScopeObj getRequiredContainerScope();

	/**
	 *	Get the required IBusModelScopeObj instance referenced by the Scope key.
	 *
	 *	@return	The required IBusModelScopeObj instance referenced by the Scope key.
	 */
	IBusModelScopeObj getRequiredContainerScope( boolean forceRead );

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
	 *	Get the array of optional IBusModelTableColObj array of instances referenced by the RefTableCol key.
	 *
	 *	@return	The optional IBusModelTableColObj[] array of instances referenced by the RefTableCol key.
	 */
	List<IBusModelTableColObj> getOptionalChildrenRefTableCol();

	/**
	 *	Get the array of optional IBusModelTableColObj array of instances referenced by the RefTableCol key.
	 *
	 *	@return	The optional IBusModelTableColObj[] array of instances referenced by the RefTableCol key.
	 */
	List<IBusModelTableColObj> getOptionalChildrenRefTableCol( boolean forceRead );

	/**
	 *	Get the array of optional IBusModelIndexColObj array of instances referenced by the RefIndexCol key.
	 *
	 *	@return	The optional IBusModelIndexColObj[] array of instances referenced by the RefIndexCol key.
	 */
	List<IBusModelIndexColObj> getOptionalChildrenRefIndexCol();

	/**
	 *	Get the array of optional IBusModelIndexColObj array of instances referenced by the RefIndexCol key.
	 *
	 *	@return	The optional IBusModelIndexColObj[] array of instances referenced by the RefIndexCol key.
	 */
	List<IBusModelIndexColObj> getOptionalChildrenRefIndexCol( boolean forceRead );

	/**
	 *	Get the optional IBusModelValueObj instance referenced by the Prev key.
	 *
	 *	@return	The optional IBusModelValueObj instance referenced by the Prev key.
	 */
	IBusModelValueObj getOptionalLookupPrev();

	/**
	 *	Get the optional IBusModelValueObj instance referenced by the Prev key.
	 *
	 *	@return	The optional IBusModelValueObj instance referenced by the Prev key.
	 */
	IBusModelValueObj getOptionalLookupPrev( boolean forceRead );

	/**
	 *	Get the optional IBusModelValueObj instance referenced by the Next key.
	 *
	 *	@return	The optional IBusModelValueObj instance referenced by the Next key.
	 */
	IBusModelValueObj getOptionalLookupNext();

	/**
	 *	Get the optional IBusModelValueObj instance referenced by the Next key.
	 *
	 *	@return	The optional IBusModelValueObj instance referenced by the Next key.
	 */
	IBusModelValueObj getOptionalLookupNext( boolean forceRead );

	/**
	 *	Get the required ICFKeyHash384 attribute ScopeId.
	 *
	 *	@return	The required ICFKeyHash384 attribute ScopeId.
	 */
	ICFKeyHash384 getRequiredScopeId();

	/**
	 *	Get the required ICFKeyHash384 attribute Id.
	 *
	 *	@return	The required ICFKeyHash384 attribute Id.
	 */
	ICFKeyHash384 getRequiredId();

	/**
	 *	Get the optional ICFKeyHash384 attribute DefSchemaId.
	 *
	 *	@return	The optional ICFKeyHash384 attribute DefSchemaId.
	 */
	ICFKeyHash384 getOptionalDefSchemaId();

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
	 *	Get the optional String attribute DefaultXmlValue.
	 *
	 *	@return	The optional String attribute DefaultXmlValue.
	 */
	String getOptionalDefaultXmlValue();

	/**
	 *	Get the required boolean attribute IsNullable.
	 *
	 *	@return	The required boolean attribute IsNullable.
	 */
	boolean getRequiredIsNullable();

	/**
	 *	Get the optional Boolean attribute GenerateId.
	 *
	 *	@return	The optional Boolean attribute GenerateId.
	 */
	Boolean getOptionalGenerateId();

	/**
	 *	Get the required boolean attribute ImplementsPolymorph.
	 *
	 *	@return	The required boolean attribute ImplementsPolymorph.
	 */
	boolean getRequiredImplementsPolymorph();

	/**
	 *	Get the optional ICFKeyHash384 attribute PrevId.
	 *
	 *	@return	The optional ICFKeyHash384 attribute PrevId.
	 */
	ICFKeyHash384 getOptionalPrevId();

	/**
	 *	Get the optional ICFKeyHash384 attribute NextId.
	 *
	 *	@return	The optional ICFKeyHash384 attribute NextId.
	 */
	ICFKeyHash384 getOptionalNextId();

	/**
	 *	Internal use only.
	 */
	void copyPKeyToRec();

	/**
	 *	Internal use only.
	 */
	void copyRecToPKey();

	List<IBusModelIndexObj> getAffectedIndexes();
	List<IBusModelRelationObj> getAffectedRelations();
	List<IBusModelIndexObj> getAffectedUniqueIndexes();
	List<IBusModelRelationObj> getColumnInMemberRelations();
	List<IBusModelRelationObj> getColumnInComponentsRelations();
	boolean getGenerateId();

}
