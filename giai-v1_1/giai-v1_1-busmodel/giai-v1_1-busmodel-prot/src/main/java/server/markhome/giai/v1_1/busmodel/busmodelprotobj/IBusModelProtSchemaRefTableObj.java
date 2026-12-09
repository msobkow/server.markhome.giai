// Description: Java 25 Protected Table Object interface for BusModelProt.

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

public interface IBusModelProtSchemaRefTableObj
{
	public IBusModelProtSchemaObj getSchema();
	public void setSchema( IBusModelProtSchemaObj value );

	public void minimizeMemory();

	public String getTableName();
	public String getTableDbName();

	/**
	 *	Get class code always returns the runtime class code for the objects, which is not stable until the application is done initializing and registering its objects.
	 *
	 *	@return runtime classcode
	 */ 
	public int getClassCode();

	/**
	 *	Get the backing store schema's class code, which is hard-coded into the object hierarchy.
	 *
	 *	@return The hardcoded backing store class code for this object, which is only valid in that schema.
	 */
	// public static int getBackingClassCode();

	Class getObjQualifyingClass();

	/**
	 *	Instantiate a new SchemaRef instance.
	 *
	 *	@return	A new instance.
	 */
	IBusModelProtSchemaRefObj newInstance();

	/**
	 *	Instantiate a new SchemaRef edition of the specified SchemaRef instance.
	 *
	 *	@return	A new edition.
	 */
	IBusModelProtSchemaRefEditObj newEditInstance( IBusModelProtSchemaRefObj orig );

	/**
	 *	Internal use only.
	 */
	IBusModelProtSchemaRefObj realiseSchemaRef( IBusModelProtSchemaRefObj Obj );

	/**
	 *	Internal use only.
	 */
	IBusModelProtSchemaRefObj createSchemaRef( IBusModelProtSchemaRefObj Obj );

	/**
	 *	Read a SchemaRef-derived instance by it's primary key.
	 *
	 *	@param	pkey	The primary key identifying the instance to read.
	 *
	 *	@return	The SchemaRef-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	IBusModelProtSchemaRefObj readSchemaRef( CFDbKeyHash384 pkey );

	/**
	 *	Read a SchemaRef-derived instance by it's primary key.
	 *
	 *	@param	pkey	The primary key identifying the instance to read.
	 *
	 *	@return	The SchemaRef-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	IBusModelProtSchemaRefObj readSchemaRef( CFDbKeyHash384 pkey,
		boolean forceRead );

	IBusModelProtSchemaRefObj readCachedSchemaRef( CFDbKeyHash384 pkey );

	public void reallyDeepDisposeSchemaRef( IBusModelProtSchemaRefObj obj );

	void deepDisposeSchemaRef( CFDbKeyHash384 pkey );

	/**
	 *	Internal use only.
	 */
	IBusModelProtSchemaRefObj lockSchemaRef( CFDbKeyHash384 pkey );

	/**
	 *	Return a sorted list of all the SchemaRef-derived instances in the database.
	 *
	 *	@return	List of IBusModelProtSchemaRefObj instance, sorted by their primary keys, which
	 *		may include an empty set.
	 */
	List<IBusModelProtSchemaRefObj> readAllSchemaRef();

	/**
	 *	Return a sorted map of all the SchemaRef-derived instances in the database.
	 *
	 *	@return	List of IBusModelProtSchemaRefObj instance, sorted by their primary keys, which
	 *		may include an empty set.
	 */
	List<IBusModelProtSchemaRefObj> readAllSchemaRef( boolean forceRead );

	List<IBusModelProtSchemaRefObj> readCachedAllSchemaRef();

	/**
	 *	Get the IBusModelProtScopeObj instance for the primary key attributes.
	 *
	 *	@param	Id	The SchemaRef key attribute of the instance generating the id.
	 *
	 *	@return	IBusModelProtScopeObj cached instance for the primary key, or
	 *		null if no such instance exists.
	 */
	IBusModelProtSchemaRefObj readSchemaRefByIdIdx( ICFKeyHash384 Id );

	/**
	 *	Get the IBusModelProtScopeObj instance for the primary key attributes.
	 *
	 *	@param	Id	The SchemaRef key attribute of the instance generating the id.
	 *
	 *	@return	IBusModelProtScopeObj refreshed instance for the primary key, or
	 *		null if no such instance exists.
	 */
	IBusModelProtSchemaRefObj readSchemaRefByIdIdx( ICFKeyHash384 Id,
		boolean forceRead );

	/**
	 *	Get the map of IBusModelProtSchemaRefObj instances sorted by their primary keys for the duplicate TenantIdx key.
	 *
	 *	@param	TenantId	The SchemaRef key attribute of the instance generating the id.
	 *
	 *	@return	List of IBusModelProtSchemaRefObj cached instances sorted by their primary keys for the duplicate TenantIdx key,
	 *		which may be an empty set.
	 */
	List<IBusModelProtSchemaRefObj> readSchemaRefByTenantIdx( ICFKeyHash384 TenantId );

	/**
	 *	Get the map of IBusModelProtSchemaRefObj instances sorted by their primary keys for the duplicate TenantIdx key.
	 *
	 *	@param	TenantId	The SchemaRef key attribute of the instance generating the id.
	 *
	 *	@return	List of IBusModelProtSchemaRefObj cached instances sorted by their primary keys for the duplicate TenantIdx key,
	 *		which may be an empty set.
	 */
	List<IBusModelProtSchemaRefObj> readSchemaRefByTenantIdx( ICFKeyHash384 TenantId,
		boolean forceRead );

	/**
	 *	Get the map of List<IBusModelProtSchemaRefObj> instances sorted by their primary keys for the duplicate SchemaIdx key.
	 *
	 *	@param	SchemaId	The SchemaRef key attribute of the instance generating the id.
	 *
	 *	@return	List of List<IBusModelProtSchemaRefObj> cached instances sorted by their primary keys for the duplicate SchemaIdx key,
	 *		which may be an empty set.
	 */
	List<IBusModelProtSchemaRefObj> readSchemaRefBySchemaIdx( ICFKeyHash384 SchemaId );

	/**
	 *	Get the map of List<IBusModelProtSchemaRefObj> instances sorted by their primary keys for the duplicate SchemaIdx key.
	 *
	 *	@param	SchemaId	The SchemaRef key attribute of the instance generating the id.
	 *
	 *	@return	List of List<IBusModelProtSchemaRefObj> cached instances sorted by their primary keys for the duplicate SchemaIdx key,
	 *		which may be an empty set.
	 */
	List<IBusModelProtSchemaRefObj> readSchemaRefBySchemaIdx( ICFKeyHash384 SchemaId,
		boolean forceRead );

	/**
	 *	Get the IBusModelProtSchemaRefObj instance for the unique UNameIdx key.
	 *
	 *	@param	SchemaId	The SchemaRef key attribute of the instance generating the id.
	 *
	 *	@param	Name	The SchemaRef key attribute of the instance generating the id.
	 *
	 *	@return	IBusModelProtSchemaRefObj cached instance for the unique UNameIdx key, or
	 *		null if no such instance exists.
	 */
	IBusModelProtSchemaRefObj readSchemaRefByUNameIdx(ICFKeyHash384 SchemaId,
		String Name );

	/**
	 *	Get the IBusModelProtSchemaRefObj instance for the unique UNameIdx key.
	 *
	 *	@param	SchemaId	The SchemaRef key attribute of the instance generating the id.
	 *
	 *	@param	Name	The SchemaRef key attribute of the instance generating the id.
	 *
	 *	@return	IBusModelProtSchemaRefObj refreshed instance for the unique UNameIdx key, or
	 *		null if no such instance exists.
	 */
	IBusModelProtSchemaRefObj readSchemaRefByUNameIdx(ICFKeyHash384 SchemaId,
		String Name,
		boolean forceRead );

	/**
	 *	Get the map of List<IBusModelProtSchemaRefObj> instances sorted by their primary keys for the duplicate RefSchemaIdx key.
	 *
	 *	@param	RefSchemaId	The SchemaRef key attribute of the instance generating the id.
	 *
	 *	@return	List of List<IBusModelProtSchemaRefObj> cached instances sorted by their primary keys for the duplicate RefSchemaIdx key,
	 *		which may be an empty set.
	 */
	List<IBusModelProtSchemaRefObj> readSchemaRefByRefSchemaIdx( CFDbKeyHash384 RefSchemaId );

	/**
	 *	Get the map of List<IBusModelProtSchemaRefObj> instances sorted by their primary keys for the duplicate RefSchemaIdx key.
	 *
	 *	@param	RefSchemaId	The SchemaRef key attribute of the instance generating the id.
	 *
	 *	@return	List of List<IBusModelProtSchemaRefObj> cached instances sorted by their primary keys for the duplicate RefSchemaIdx key,
	 *		which may be an empty set.
	 */
	List<IBusModelProtSchemaRefObj> readSchemaRefByRefSchemaIdx( CFDbKeyHash384 RefSchemaId,
		boolean forceRead );

	/**
	 *	Get the map of List<IBusModelProtSchemaRefObj> instances sorted by their primary keys for the duplicate PrevIdx key.
	 *
	 *	@param	PrevId	The SchemaRef key attribute of the instance generating the id.
	 *
	 *	@return	List of List<IBusModelProtSchemaRefObj> cached instances sorted by their primary keys for the duplicate PrevIdx key,
	 *		which may be an empty set.
	 */
	List<IBusModelProtSchemaRefObj> readSchemaRefByPrevIdx( CFDbKeyHash384 PrevId );

	/**
	 *	Get the map of List<IBusModelProtSchemaRefObj> instances sorted by their primary keys for the duplicate PrevIdx key.
	 *
	 *	@param	PrevId	The SchemaRef key attribute of the instance generating the id.
	 *
	 *	@return	List of List<IBusModelProtSchemaRefObj> cached instances sorted by their primary keys for the duplicate PrevIdx key,
	 *		which may be an empty set.
	 */
	List<IBusModelProtSchemaRefObj> readSchemaRefByPrevIdx( CFDbKeyHash384 PrevId,
		boolean forceRead );

	/**
	 *	Get the map of List<IBusModelProtSchemaRefObj> instances sorted by their primary keys for the duplicate NextIdx key.
	 *
	 *	@param	NextId	The SchemaRef key attribute of the instance generating the id.
	 *
	 *	@return	List of List<IBusModelProtSchemaRefObj> cached instances sorted by their primary keys for the duplicate NextIdx key,
	 *		which may be an empty set.
	 */
	List<IBusModelProtSchemaRefObj> readSchemaRefByNextIdx( CFDbKeyHash384 NextId );

	/**
	 *	Get the map of List<IBusModelProtSchemaRefObj> instances sorted by their primary keys for the duplicate NextIdx key.
	 *
	 *	@param	NextId	The SchemaRef key attribute of the instance generating the id.
	 *
	 *	@return	List of List<IBusModelProtSchemaRefObj> cached instances sorted by their primary keys for the duplicate NextIdx key,
	 *		which may be an empty set.
	 */
	List<IBusModelProtSchemaRefObj> readSchemaRefByNextIdx( CFDbKeyHash384 NextId,
		boolean forceRead );

	IBusModelProtScopeObj readCachedSchemaRefByIdIdx( ICFKeyHash384 Id );

	List<List<IBusModelProtScopeObj>> readCachedSchemaRefByTenantIdx( ICFKeyHash384 TenantId );

	List<List<IBusModelProtSchemaRefObj>> readCachedSchemaRefBySchemaIdx( ICFKeyHash384 SchemaId );

	IBusModelProtSchemaRefObj readCachedSchemaRefByUNameIdx( ICFKeyHash384 SchemaId,
		String Name );

	List<List<IBusModelProtSchemaRefObj>> readCachedSchemaRefByRefSchemaIdx( CFDbKeyHash384 RefSchemaId );

	List<List<IBusModelProtSchemaRefObj>> readCachedSchemaRefByPrevIdx( CFDbKeyHash384 PrevId );

	List<List<IBusModelProtSchemaRefObj>> readCachedSchemaRefByNextIdx( CFDbKeyHash384 NextId );

	void deepDisposeSchemaRefByIdIdx( ICFKeyHash384 Id );

	void deepDisposeSchemaRefByTenantIdx( ICFKeyHash384 TenantId );

	void deepDisposeSchemaRefBySchemaIdx( ICFKeyHash384 SchemaId );

	void deepDisposeSchemaRefByUNameIdx( ICFKeyHash384 SchemaId,
		String Name );

	void deepDisposeSchemaRefByRefSchemaIdx( CFDbKeyHash384 RefSchemaId );

	void deepDisposeSchemaRefByPrevIdx( CFDbKeyHash384 PrevId );

	void deepDisposeSchemaRefByNextIdx( CFDbKeyHash384 NextId );

	/**
	 *	Internal use only.
	 */
	IBusModelProtSchemaRefObj updateSchemaRef( IBusModelProtSchemaRefObj Obj );

	/**
	 *	Internal use only.
	 */
	void deleteSchemaRef( IBusModelProtSchemaRefObj Obj );

	/**
	 *	Internal use only.
	 *
	 *	@param	Id	The SchemaRef key attribute of the instance generating the id.
	 */
	void deleteSchemaRefByIdIdx( ICFKeyHash384 Id );

	/**
	 *	Internal use only.
	 *
	 *	@param	TenantId	The SchemaRef key attribute of the instance generating the id.
	 */
	void deleteSchemaRefByTenantIdx( ICFKeyHash384 TenantId );

	/**
	 *	Internal use only.
	 *
	 *	@param	SchemaId	The SchemaRef key attribute of the instance generating the id.
	 */
	void deleteSchemaRefBySchemaIdx( ICFKeyHash384 SchemaId );

	/**
	 *	Internal use only.
	 *
	 *	@param	SchemaId	The SchemaRef key attribute of the instance generating the id.
	 *
	 *	@param	Name	The SchemaRef key attribute of the instance generating the id.
	 */
	void deleteSchemaRefByUNameIdx(ICFKeyHash384 SchemaId,
		String Name );

	/**
	 *	Internal use only.
	 *
	 *	@param	RefSchemaId	The SchemaRef key attribute of the instance generating the id.
	 */
	void deleteSchemaRefByRefSchemaIdx( CFDbKeyHash384 RefSchemaId );

	/**
	 *	Internal use only.
	 *
	 *	@param	PrevId	The SchemaRef key attribute of the instance generating the id.
	 */
	void deleteSchemaRefByPrevIdx( CFDbKeyHash384 PrevId );

	/**
	 *	Internal use only.
	 *
	 *	@param	NextId	The SchemaRef key attribute of the instance generating the id.
	 */
	void deleteSchemaRefByNextIdx( CFDbKeyHash384 NextId );

	/**
	 *	Move the IBusModelProtSchemaRefObj instance up in the chain.  The instance is always refreshed.
	 *
	 *	@return	IBusModelProtSchemaRefObj refreshed cache instance.
	 */
	IBusModelProtSchemaRefObj moveUpSchemaRef( IBusModelProtSchemaRefObj Obj );

	/**
	 *	Move the IBusModelProtSchemaRefObj instance down in the chain.  The instance is always refreshed.
	 *
	 *	@return	IBusModelProtSchemaRefObj refreshed cache instance.
	 */
	IBusModelProtSchemaRefObj moveDownSchemaRef( IBusModelProtSchemaRefObj Obj );
}
