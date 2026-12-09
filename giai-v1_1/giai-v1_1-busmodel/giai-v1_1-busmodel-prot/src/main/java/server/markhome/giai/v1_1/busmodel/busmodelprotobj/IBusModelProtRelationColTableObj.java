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

public interface IBusModelProtRelationColTableObj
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
	 *	Instantiate a new RelationCol instance.
	 *
	 *	@return	A new instance.
	 */
	IBusModelProtRelationColObj newInstance();

	/**
	 *	Instantiate a new RelationCol edition of the specified RelationCol instance.
	 *
	 *	@return	A new edition.
	 */
	IBusModelProtRelationColEditObj newEditInstance( IBusModelProtRelationColObj orig );

	/**
	 *	Construct an appropriate subclass instance based on the specified class code.
	 *
	 *	@param	backingClassCode	The backing store class code used to identify the proposed instance class.
	 *
	 *	@return	IBusModelProtRelationColEditObj instance, which may be a subclass of a RelationCol instance.
	 */
	IBusModelProtRelationColObj constructByClassCode( int backingClassCode );

	/**
	 *	Internal use only.
	 */
	IBusModelProtRelationColObj realiseRelationCol( IBusModelProtRelationColObj Obj );

	/**
	 *	Internal use only.
	 */
	IBusModelProtRelationColObj createRelationCol( IBusModelProtRelationColObj Obj );

	/**
	 *	Read a RelationCol-derived instance by it's primary key.
	 *
	 *	@param	pkey	The primary key identifying the instance to read.
	 *
	 *	@return	The RelationCol-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	IBusModelProtRelationColObj readRelationCol( CFDbKeyHash384 pkey );

	/**
	 *	Read a RelationCol-derived instance by it's primary key.
	 *
	 *	@param	pkey	The primary key identifying the instance to read.
	 *
	 *	@return	The RelationCol-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	IBusModelProtRelationColObj readRelationCol( CFDbKeyHash384 pkey,
		boolean forceRead );

	IBusModelProtRelationColObj readCachedRelationCol( CFDbKeyHash384 pkey );

	public void reallyDeepDisposeRelationCol( IBusModelProtRelationColObj obj );

	void deepDisposeRelationCol( CFDbKeyHash384 pkey );

	/**
	 *	Internal use only.
	 */
	IBusModelProtRelationColObj lockRelationCol( CFDbKeyHash384 pkey );

	/**
	 *	Return a sorted list of all the RelationCol-derived instances in the database.
	 *
	 *	@return	List of IBusModelProtRelationColObj instance, sorted by their primary keys, which
	 *		may include an empty set.
	 */
	List<IBusModelProtRelationColObj> readAllRelationCol();

	/**
	 *	Return a sorted map of all the RelationCol-derived instances in the database.
	 *
	 *	@return	List of IBusModelProtRelationColObj instance, sorted by their primary keys, which
	 *		may include an empty set.
	 */
	List<IBusModelProtRelationColObj> readAllRelationCol( boolean forceRead );

	List<IBusModelProtRelationColObj> readCachedAllRelationCol();

	/**
	 *	Get the IBusModelProtRelationColObj instance for the primary key attributes.
	 *
	 *	@param	Id	The RelationCol key attribute of the instance generating the id.
	 *
	 *	@return	IBusModelProtRelationColObj cached instance for the primary key, or
	 *		null if no such instance exists.
	 */
	IBusModelProtRelationColObj readRelationColByIdIdx( ICFKeyHash384 Id );

	/**
	 *	Get the IBusModelProtRelationColObj instance for the primary key attributes.
	 *
	 *	@param	Id	The RelationCol key attribute of the instance generating the id.
	 *
	 *	@return	IBusModelProtRelationColObj refreshed instance for the primary key, or
	 *		null if no such instance exists.
	 */
	IBusModelProtRelationColObj readRelationColByIdIdx( ICFKeyHash384 Id,
		boolean forceRead );

	/**
	 *	Get the IBusModelProtRelationColObj instance for the unique UNameIdx key.
	 *
	 *	@param	RelationId	The RelationCol key attribute of the instance generating the id.
	 *
	 *	@param	Name	The RelationCol key attribute of the instance generating the id.
	 *
	 *	@return	IBusModelProtRelationColObj cached instance for the unique UNameIdx key, or
	 *		null if no such instance exists.
	 */
	IBusModelProtRelationColObj readRelationColByUNameIdx(ICFKeyHash384 RelationId,
		String Name );

	/**
	 *	Get the IBusModelProtRelationColObj instance for the unique UNameIdx key.
	 *
	 *	@param	RelationId	The RelationCol key attribute of the instance generating the id.
	 *
	 *	@param	Name	The RelationCol key attribute of the instance generating the id.
	 *
	 *	@return	IBusModelProtRelationColObj refreshed instance for the unique UNameIdx key, or
	 *		null if no such instance exists.
	 */
	IBusModelProtRelationColObj readRelationColByUNameIdx(ICFKeyHash384 RelationId,
		String Name,
		boolean forceRead );

	/**
	 *	Get the map of List<IBusModelProtRelationColObj> instances sorted by their primary keys for the duplicate RelationIdx key.
	 *
	 *	@param	RelationId	The RelationCol key attribute of the instance generating the id.
	 *
	 *	@return	List of List<IBusModelProtRelationColObj> cached instances sorted by their primary keys for the duplicate RelationIdx key,
	 *		which may be an empty set.
	 */
	List<IBusModelProtRelationColObj> readRelationColByRelationIdx( ICFKeyHash384 RelationId );

	/**
	 *	Get the map of List<IBusModelProtRelationColObj> instances sorted by their primary keys for the duplicate RelationIdx key.
	 *
	 *	@param	RelationId	The RelationCol key attribute of the instance generating the id.
	 *
	 *	@return	List of List<IBusModelProtRelationColObj> cached instances sorted by their primary keys for the duplicate RelationIdx key,
	 *		which may be an empty set.
	 */
	List<IBusModelProtRelationColObj> readRelationColByRelationIdx( ICFKeyHash384 RelationId,
		boolean forceRead );

	/**
	 *	Get the map of List<IBusModelProtRelationColObj> instances sorted by their primary keys for the duplicate DefSchemaIdx key.
	 *
	 *	@param	DefSchemaId	The RelationCol key attribute of the instance generating the id.
	 *
	 *	@return	List of List<IBusModelProtRelationColObj> cached instances sorted by their primary keys for the duplicate DefSchemaIdx key,
	 *		which may be an empty set.
	 */
	List<IBusModelProtRelationColObj> readRelationColByDefSchemaIdx( CFDbKeyHash384 DefSchemaId );

	/**
	 *	Get the map of List<IBusModelProtRelationColObj> instances sorted by their primary keys for the duplicate DefSchemaIdx key.
	 *
	 *	@param	DefSchemaId	The RelationCol key attribute of the instance generating the id.
	 *
	 *	@return	List of List<IBusModelProtRelationColObj> cached instances sorted by their primary keys for the duplicate DefSchemaIdx key,
	 *		which may be an empty set.
	 */
	List<IBusModelProtRelationColObj> readRelationColByDefSchemaIdx( CFDbKeyHash384 DefSchemaId,
		boolean forceRead );

	/**
	 *	Get the map of List<IBusModelProtRelationColObj> instances sorted by their primary keys for the duplicate FromColIdx key.
	 *
	 *	@param	FromColId	The RelationCol key attribute of the instance generating the id.
	 *
	 *	@return	List of List<IBusModelProtRelationColObj> cached instances sorted by their primary keys for the duplicate FromColIdx key,
	 *		which may be an empty set.
	 */
	List<IBusModelProtRelationColObj> readRelationColByFromColIdx( ICFKeyHash384 FromColId );

	/**
	 *	Get the map of List<IBusModelProtRelationColObj> instances sorted by their primary keys for the duplicate FromColIdx key.
	 *
	 *	@param	FromColId	The RelationCol key attribute of the instance generating the id.
	 *
	 *	@return	List of List<IBusModelProtRelationColObj> cached instances sorted by their primary keys for the duplicate FromColIdx key,
	 *		which may be an empty set.
	 */
	List<IBusModelProtRelationColObj> readRelationColByFromColIdx( ICFKeyHash384 FromColId,
		boolean forceRead );

	/**
	 *	Get the map of List<IBusModelProtRelationColObj> instances sorted by their primary keys for the duplicate ToColIdx key.
	 *
	 *	@param	ToColId	The RelationCol key attribute of the instance generating the id.
	 *
	 *	@return	List of List<IBusModelProtRelationColObj> cached instances sorted by their primary keys for the duplicate ToColIdx key,
	 *		which may be an empty set.
	 */
	List<IBusModelProtRelationColObj> readRelationColByToColIdx( ICFKeyHash384 ToColId );

	/**
	 *	Get the map of List<IBusModelProtRelationColObj> instances sorted by their primary keys for the duplicate ToColIdx key.
	 *
	 *	@param	ToColId	The RelationCol key attribute of the instance generating the id.
	 *
	 *	@return	List of List<IBusModelProtRelationColObj> cached instances sorted by their primary keys for the duplicate ToColIdx key,
	 *		which may be an empty set.
	 */
	List<IBusModelProtRelationColObj> readRelationColByToColIdx( ICFKeyHash384 ToColId,
		boolean forceRead );

	/**
	 *	Get the map of List<IBusModelProtRelationColObj> instances sorted by their primary keys for the duplicate PrevIdx key.
	 *
	 *	@param	PrevId	The RelationCol key attribute of the instance generating the id.
	 *
	 *	@return	List of List<IBusModelProtRelationColObj> cached instances sorted by their primary keys for the duplicate PrevIdx key,
	 *		which may be an empty set.
	 */
	List<IBusModelProtRelationColObj> readRelationColByPrevIdx( CFDbKeyHash384 PrevId );

	/**
	 *	Get the map of List<IBusModelProtRelationColObj> instances sorted by their primary keys for the duplicate PrevIdx key.
	 *
	 *	@param	PrevId	The RelationCol key attribute of the instance generating the id.
	 *
	 *	@return	List of List<IBusModelProtRelationColObj> cached instances sorted by their primary keys for the duplicate PrevIdx key,
	 *		which may be an empty set.
	 */
	List<IBusModelProtRelationColObj> readRelationColByPrevIdx( CFDbKeyHash384 PrevId,
		boolean forceRead );

	/**
	 *	Get the map of List<IBusModelProtRelationColObj> instances sorted by their primary keys for the duplicate NextIdx key.
	 *
	 *	@param	NextId	The RelationCol key attribute of the instance generating the id.
	 *
	 *	@return	List of List<IBusModelProtRelationColObj> cached instances sorted by their primary keys for the duplicate NextIdx key,
	 *		which may be an empty set.
	 */
	List<IBusModelProtRelationColObj> readRelationColByNextIdx( CFDbKeyHash384 NextId );

	/**
	 *	Get the map of List<IBusModelProtRelationColObj> instances sorted by their primary keys for the duplicate NextIdx key.
	 *
	 *	@param	NextId	The RelationCol key attribute of the instance generating the id.
	 *
	 *	@return	List of List<IBusModelProtRelationColObj> cached instances sorted by their primary keys for the duplicate NextIdx key,
	 *		which may be an empty set.
	 */
	List<IBusModelProtRelationColObj> readRelationColByNextIdx( CFDbKeyHash384 NextId,
		boolean forceRead );

	/**
	 *	Get the map of List<IBusModelProtRelationColObj> instances sorted by their primary keys for the duplicate RelPrevIdx key.
	 *
	 *	@param	RelationId	The RelationCol key attribute of the instance generating the id.
	 *
	 *	@param	PrevId	The RelationCol key attribute of the instance generating the id.
	 *
	 *	@return	List of List<IBusModelProtRelationColObj> cached instances sorted by their primary keys for the duplicate RelPrevIdx key,
	 *		which may be an empty set.
	 */
	List<IBusModelProtRelationColObj> readRelationColByRelPrevIdx( ICFKeyHash384 RelationId,
		CFDbKeyHash384 PrevId );

	/**
	 *	Get the map of List<IBusModelProtRelationColObj> instances sorted by their primary keys for the duplicate RelPrevIdx key.
	 *
	 *	@param	RelationId	The RelationCol key attribute of the instance generating the id.
	 *
	 *	@param	PrevId	The RelationCol key attribute of the instance generating the id.
	 *
	 *	@return	List of List<IBusModelProtRelationColObj> cached instances sorted by their primary keys for the duplicate RelPrevIdx key,
	 *		which may be an empty set.
	 */
	List<IBusModelProtRelationColObj> readRelationColByRelPrevIdx( ICFKeyHash384 RelationId,
		CFDbKeyHash384 PrevId,
		boolean forceRead );

	/**
	 *	Get the map of List<IBusModelProtRelationColObj> instances sorted by their primary keys for the duplicate RelNextIdx key.
	 *
	 *	@param	RelationId	The RelationCol key attribute of the instance generating the id.
	 *
	 *	@param	NextId	The RelationCol key attribute of the instance generating the id.
	 *
	 *	@return	List of List<IBusModelProtRelationColObj> cached instances sorted by their primary keys for the duplicate RelNextIdx key,
	 *		which may be an empty set.
	 */
	List<IBusModelProtRelationColObj> readRelationColByRelNextIdx( ICFKeyHash384 RelationId,
		CFDbKeyHash384 NextId );

	/**
	 *	Get the map of List<IBusModelProtRelationColObj> instances sorted by their primary keys for the duplicate RelNextIdx key.
	 *
	 *	@param	RelationId	The RelationCol key attribute of the instance generating the id.
	 *
	 *	@param	NextId	The RelationCol key attribute of the instance generating the id.
	 *
	 *	@return	List of List<IBusModelProtRelationColObj> cached instances sorted by their primary keys for the duplicate RelNextIdx key,
	 *		which may be an empty set.
	 */
	List<IBusModelProtRelationColObj> readRelationColByRelNextIdx( ICFKeyHash384 RelationId,
		CFDbKeyHash384 NextId,
		boolean forceRead );

	IBusModelProtRelationColObj readCachedRelationColByIdIdx( ICFKeyHash384 Id );

	IBusModelProtRelationColObj readCachedRelationColByUNameIdx( ICFKeyHash384 RelationId,
		String Name );

	List<List<IBusModelProtRelationColObj>> readCachedRelationColByRelationIdx( ICFKeyHash384 RelationId );

	List<List<IBusModelProtRelationColObj>> readCachedRelationColByDefSchemaIdx( CFDbKeyHash384 DefSchemaId );

	List<List<IBusModelProtRelationColObj>> readCachedRelationColByFromColIdx( ICFKeyHash384 FromColId );

	List<List<IBusModelProtRelationColObj>> readCachedRelationColByToColIdx( ICFKeyHash384 ToColId );

	List<List<IBusModelProtRelationColObj>> readCachedRelationColByPrevIdx( CFDbKeyHash384 PrevId );

	List<List<IBusModelProtRelationColObj>> readCachedRelationColByNextIdx( CFDbKeyHash384 NextId );

	List<List<IBusModelProtRelationColObj>> readCachedRelationColByRelPrevIdx( ICFKeyHash384 RelationId,
		CFDbKeyHash384 PrevId );

	List<List<IBusModelProtRelationColObj>> readCachedRelationColByRelNextIdx( ICFKeyHash384 RelationId,
		CFDbKeyHash384 NextId );

	void deepDisposeRelationColByIdIdx( ICFKeyHash384 Id );

	void deepDisposeRelationColByUNameIdx( ICFKeyHash384 RelationId,
		String Name );

	void deepDisposeRelationColByRelationIdx( ICFKeyHash384 RelationId );

	void deepDisposeRelationColByDefSchemaIdx( CFDbKeyHash384 DefSchemaId );

	void deepDisposeRelationColByFromColIdx( ICFKeyHash384 FromColId );

	void deepDisposeRelationColByToColIdx( ICFKeyHash384 ToColId );

	void deepDisposeRelationColByPrevIdx( CFDbKeyHash384 PrevId );

	void deepDisposeRelationColByNextIdx( CFDbKeyHash384 NextId );

	void deepDisposeRelationColByRelPrevIdx( ICFKeyHash384 RelationId,
		CFDbKeyHash384 PrevId );

	void deepDisposeRelationColByRelNextIdx( ICFKeyHash384 RelationId,
		CFDbKeyHash384 NextId );

	/**
	 *	Internal use only.
	 */
	IBusModelProtRelationColObj updateRelationCol( IBusModelProtRelationColObj Obj );

	/**
	 *	Internal use only.
	 */
	void deleteRelationCol( IBusModelProtRelationColObj Obj );

	/**
	 *	Internal use only.
	 *
	 *	@param	Id	The RelationCol key attribute of the instance generating the id.
	 */
	void deleteRelationColByIdIdx( ICFKeyHash384 Id );

	/**
	 *	Internal use only.
	 *
	 *	@param	RelationId	The RelationCol key attribute of the instance generating the id.
	 *
	 *	@param	Name	The RelationCol key attribute of the instance generating the id.
	 */
	void deleteRelationColByUNameIdx(ICFKeyHash384 RelationId,
		String Name );

	/**
	 *	Internal use only.
	 *
	 *	@param	RelationId	The RelationCol key attribute of the instance generating the id.
	 */
	void deleteRelationColByRelationIdx( ICFKeyHash384 RelationId );

	/**
	 *	Internal use only.
	 *
	 *	@param	DefSchemaId	The RelationCol key attribute of the instance generating the id.
	 */
	void deleteRelationColByDefSchemaIdx( CFDbKeyHash384 DefSchemaId );

	/**
	 *	Internal use only.
	 *
	 *	@param	FromColId	The RelationCol key attribute of the instance generating the id.
	 */
	void deleteRelationColByFromColIdx( ICFKeyHash384 FromColId );

	/**
	 *	Internal use only.
	 *
	 *	@param	ToColId	The RelationCol key attribute of the instance generating the id.
	 */
	void deleteRelationColByToColIdx( ICFKeyHash384 ToColId );

	/**
	 *	Internal use only.
	 *
	 *	@param	PrevId	The RelationCol key attribute of the instance generating the id.
	 */
	void deleteRelationColByPrevIdx( CFDbKeyHash384 PrevId );

	/**
	 *	Internal use only.
	 *
	 *	@param	NextId	The RelationCol key attribute of the instance generating the id.
	 */
	void deleteRelationColByNextIdx( CFDbKeyHash384 NextId );

	/**
	 *	Internal use only.
	 *
	 *	@param	RelationId	The RelationCol key attribute of the instance generating the id.
	 *
	 *	@param	PrevId	The RelationCol key attribute of the instance generating the id.
	 */
	void deleteRelationColByRelPrevIdx( ICFKeyHash384 RelationId,
		CFDbKeyHash384 PrevId );

	/**
	 *	Internal use only.
	 *
	 *	@param	RelationId	The RelationCol key attribute of the instance generating the id.
	 *
	 *	@param	NextId	The RelationCol key attribute of the instance generating the id.
	 */
	void deleteRelationColByRelNextIdx( ICFKeyHash384 RelationId,
		CFDbKeyHash384 NextId );

	/**
	 *	Move the IBusModelProtRelationColObj instance up in the chain.  The instance is always refreshed.
	 *
	 *	@return	IBusModelProtRelationColObj refreshed cache instance.
	 */
	IBusModelProtRelationColObj moveUpRelationCol( IBusModelProtRelationColObj Obj );

	/**
	 *	Move the IBusModelProtRelationColObj instance down in the chain.  The instance is always refreshed.
	 *
	 *	@return	IBusModelProtRelationColObj refreshed cache instance.
	 */
	IBusModelProtRelationColObj moveDownRelationCol( IBusModelProtRelationColObj Obj );
}
