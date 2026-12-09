// Description: Java 25 Object interface for BusModelProt IndexCol.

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

public interface IBusModelProtIndexColObj
	extends ICFAnyObj
{
	/**
	 *	Initially, the class code for an object is IBusModelProtIndexCol.CLASS_CODE, but the Obj layer relies on class code translation to map those
	 *	backing store entities to a runtime set of front-facing classcodes that the clients download and use when talking to the server implementing this code base.
	 *
	 *	@return The runtime class code used by this object. Only after the system is fully booted are these values stable and reliable.
	 */
	int getClassCode();
	/**
	 *	Get the user who created this instance.
	 *
	 *	@return	The ISecurePubSecUserObj instance who created this instance.
	 */
	ISecurePubSecUserObj getCreatedBy();

	/**
	 *	Get the LocalDateTime this instance was created.
	 *
	 *	@return	The LocalDateTime value for the creation time of the instance.
	 */
	LocalDateTime getCreatedAt();

	/**
	 *	Get the user who updated this instance.
	 *
	 *	@return	The ISecurePubSecUserObj instance who updated this instance.
	 */
	ISecurePubSecUserObj getUpdatedBy();

	/**
	 *	Get the LocalDateTime date-time this instance was updated.
	 *
	 *	@return	The LocalDateTime value for the create time of the instance.
	 */
	LocalDateTime getUpdatedAt();
	/**
	 *	Realise this instance of a IndexCol.
	 *
	 *	@return	BusModelProtIndexColObj instance which should be subsequently referenced.
	 */
	IBusModelProtIndexColObj realise();

	/**
	 *	Forget this instance from the cache.
	 *	<p>
	 *	This method should only be invoked by implementation internals.
	 */
	void forget();

	/**
	 *	Re-read this instance by it's primary key.
	 *
	 *	@return	IBusModelProtIndexColObj the reference to the cached or read (realised) instance.
	 */
	IBusModelProtIndexColObj read();

	/**
	 *	Re-read this instance by it's primary key.
	 *
	 *	@return	IBusModelProtIndexColObj the reference to the cached or read (realised) instance.
	 */
	IBusModelProtIndexColObj read( boolean forceRead );

	/**
	 *	Move this object up in the chain and refresh the cache.
	 *
	 *	@return	IBusModelProtIndexColObj the reference to the moved and refreshed instance.
	 */
	IBusModelProtIndexColObj moveUp();

	/**
	 *	Move this object down in the chain and refresh the cache.
	 *
	 *	@return	IBusModelProtIndexColObj the reference to the moved and refreshed instance.
	 */
	IBusModelProtIndexColObj moveDown();

	/**
	 *	Initialize and return a locked edition of this IndexCol instance.
	 *
	 *	@return	The newly locked IBusModelProtIndexColEditObj edition of this instance.
	 */
	IBusModelProtIndexColEditObj beginEdit();

	/**
	 *	End this edition of this IndexCol instance.
	 *
	 *	@throws	CFNotSupportedException if you try to end a read-only view.
	 */
	void endEdit();

	/**
	 *	Get the current edition of this IndexCol instance.
	 *
	 *	@return	The IBusModelProtIndexColEditObj edition of this instance.
	 */
	IBusModelProtIndexColEditObj getEdit();

	/**
	 *	Get the current edition of this IndexCol instance as a IBusModelProtIndexColEditObj.
	 *
	 *	@return	The IBusModelProtIndexColEditObj edition of this instance.
	 */
	IBusModelProtIndexColEditObj getEditAsIndexCol();

	/**
	 *	Get the IBusModelProtIndexColTableObj table cache which manages this instance.
	 *
	 *	@return	IBusModelProtIndexColTableObj table cache which manages this instance.
	 */
	IBusModelProtIndexColTableObj getIndexColTable();

	/**
	 *	Get the IBusModelProtSchemaObj schema cache which manages this instance.
	 *
	 *	@return	IBusModelProtSchemaObj schema cache which manages this instance.
	 */
	IBusModelProtSchemaObj getSchema();

	/**
	 *	Set the IBusModelProtSchemaObj schema cache which manages this instance.
	 *	Should only be used to install overloads of the buff implementation wired specifically to a transport implementation
	 *	that eventually hits a server running a JPA backend.
	 *
	 *	@param schema	IBusModelProtSchemaObj schema cache which manages this instance.
	 */
	void setSchema(IBusModelProtSchemaObj schema);

	/**
	 *	Get the IBusModelProtIndexCol instance which currently backs this instance.
	 *	<p>
	 *	This value <i>will</i> change for read-only instances, so you should
	 *	not hold on to the value as a reference anywhere outside the current call stack.
	 *
	 *	@return	IBusModelProtIndexCol instance which currently backs this object.
	 */
	IBusModelProtIndexCol getRec();

	/**
	 *	Internal use only.
	 */
	void setRec( IBusModelProtIndexCol value );

	/**
	 *	Get the IBusModelProtIndexCol instance which currently backs this instance.
	 *	<p>
	 *	This value <i>will</i> change for read-only instances, so you should
	 *	not hold on to the value as a reference anywhere outside the current call stack.
	 *
	 *	@return	IBusModelProtIndexCol instance which currently backs this object.
	 */
	IBusModelProtIndexCol getIndexColRec();

	/**
	 *	Get the primary key of this instance.
	 *
	 *	@return	CFDbKeyHash384 primary key for this instance.
	 */
	CFDbKeyHash384 getPKey();

	/**
	 *	Set the primary key of this instance.
	 *	<p>
	 *	This method should only be invoked by implementation internals.
	 *
	 *	@param CFDbKeyHash384 primary key value for this instance.
	 */
	void setPKey( CFDbKeyHash384 value );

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
	 *	Get the required IBusModelProtIndexObj instance referenced by the Index key.
	 *
	 *	@return	The required IBusModelProtIndexObj instance referenced by the Index key.
	 */
	IBusModelProtIndexObj getRequiredContainerIndex();

	/**
	 *	Get the required IBusModelProtIndexObj instance referenced by the Index key.
	 *
	 *	@return	The required IBusModelProtIndexObj instance referenced by the Index key.
	 */
	IBusModelProtIndexObj getRequiredContainerIndex( boolean forceRead );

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
	 *	Get the array of optional IBusModelProtRelationColObj array of instances referenced by the RefRelFromCol key.
	 *
	 *	@return	The optional IBusModelProtRelationColObj[] array of instances referenced by the RefRelFromCol key.
	 */
	List<IBusModelProtRelationColObj> getOptionalChildrenRefRelFromCol();

	/**
	 *	Get the array of optional IBusModelProtRelationColObj array of instances referenced by the RefRelFromCol key.
	 *
	 *	@return	The optional IBusModelProtRelationColObj[] array of instances referenced by the RefRelFromCol key.
	 */
	List<IBusModelProtRelationColObj> getOptionalChildrenRefRelFromCol( boolean forceRead );

	/**
	 *	Get the array of optional IBusModelProtRelationColObj array of instances referenced by the RefRelToCol key.
	 *
	 *	@return	The optional IBusModelProtRelationColObj[] array of instances referenced by the RefRelToCol key.
	 */
	List<IBusModelProtRelationColObj> getOptionalChildrenRefRelToCol();

	/**
	 *	Get the array of optional IBusModelProtRelationColObj array of instances referenced by the RefRelToCol key.
	 *
	 *	@return	The optional IBusModelProtRelationColObj[] array of instances referenced by the RefRelToCol key.
	 */
	List<IBusModelProtRelationColObj> getOptionalChildrenRefRelToCol( boolean forceRead );

	/**
	 *	Get the optional IBusModelProtIndexColObj instance referenced by the Prev key.
	 *
	 *	@return	The optional IBusModelProtIndexColObj instance referenced by the Prev key.
	 */
	IBusModelProtIndexColObj getOptionalLookupPrev();

	/**
	 *	Get the optional IBusModelProtIndexColObj instance referenced by the Prev key.
	 *
	 *	@return	The optional IBusModelProtIndexColObj instance referenced by the Prev key.
	 */
	IBusModelProtIndexColObj getOptionalLookupPrev( boolean forceRead );

	/**
	 *	Get the optional IBusModelProtIndexColObj instance referenced by the Next key.
	 *
	 *	@return	The optional IBusModelProtIndexColObj instance referenced by the Next key.
	 */
	IBusModelProtIndexColObj getOptionalLookupNext();

	/**
	 *	Get the optional IBusModelProtIndexColObj instance referenced by the Next key.
	 *
	 *	@return	The optional IBusModelProtIndexColObj instance referenced by the Next key.
	 */
	IBusModelProtIndexColObj getOptionalLookupNext( boolean forceRead );

	/**
	 *	Get the required IBusModelProtValueObj instance referenced by the Column key.
	 *
	 *	@return	The required IBusModelProtValueObj instance referenced by the Column key.
	 */
	IBusModelProtValueObj getRequiredLookupColumn();

	/**
	 *	Get the required IBusModelProtValueObj instance referenced by the Column key.
	 *
	 *	@return	The required IBusModelProtValueObj instance referenced by the Column key.
	 */
	IBusModelProtValueObj getRequiredLookupColumn( boolean forceRead );

	/**
	 *	Get the required ICFKeyHash384 attribute IndexId.
	 *
	 *	@return	The required ICFKeyHash384 attribute IndexId.
	 */
	ICFKeyHash384 getRequiredIndexId();

	/**
	 *	Get the required ICFKeyHash384 attribute Id.
	 *
	 *	@return	The required ICFKeyHash384 attribute Id.
	 */
	ICFKeyHash384 getRequiredId();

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
	 *	Get the required ICFKeyHash384 attribute ColumnId.
	 *
	 *	@return	The required ICFKeyHash384 attribute ColumnId.
	 */
	ICFKeyHash384 getRequiredColumnId();

	/**
	 *	Get the required boolean attribute IsAscending.
	 *
	 *	@return	The required boolean attribute IsAscending.
	 */
	boolean getRequiredIsAscending();

	/**
	 *	Get the optional CFDbKeyHash384 attribute PrevId.
	 *
	 *	@return	The optional CFDbKeyHash384 attribute PrevId.
	 */
	CFDbKeyHash384 getOptionalPrevId();

	/**
	 *	Get the optional CFDbKeyHash384 attribute NextId.
	 *
	 *	@return	The optional CFDbKeyHash384 attribute NextId.
	 */
	CFDbKeyHash384 getOptionalNextId();

	/**
	 *	Internal use only.
	 */
	void copyPKeyToRec();

	/**
	 *	Internal use only.
	 */
	void copyRecToPKey();

}
