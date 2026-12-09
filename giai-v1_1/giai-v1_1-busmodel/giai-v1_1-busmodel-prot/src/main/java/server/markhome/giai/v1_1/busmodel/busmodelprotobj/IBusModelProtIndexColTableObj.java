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

public interface IBusModelProtIndexColTableObj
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
	 *	Instantiate a new IndexCol instance.
	 *
	 *	@return	A new instance.
	 */
	IBusModelProtIndexColObj newInstance();

	/**
	 *	Instantiate a new IndexCol edition of the specified IndexCol instance.
	 *
	 *	@return	A new edition.
	 */
	IBusModelProtIndexColEditObj newEditInstance( IBusModelProtIndexColObj orig );

	/**
	 *	Construct an appropriate subclass instance based on the specified class code.
	 *
	 *	@param	backingClassCode	The backing store class code used to identify the proposed instance class.
	 *
	 *	@return	IBusModelProtIndexColEditObj instance, which may be a subclass of a IndexCol instance.
	 */
	IBusModelProtIndexColObj constructByClassCode( int backingClassCode );

	/**
	 *	Internal use only.
	 */
	IBusModelProtIndexColObj realiseIndexCol( IBusModelProtIndexColObj Obj );

	/**
	 *	Internal use only.
	 */
	IBusModelProtIndexColObj createIndexCol( IBusModelProtIndexColObj Obj );

	/**
	 *	Read a IndexCol-derived instance by it's primary key.
	 *
	 *	@param	pkey	The primary key identifying the instance to read.
	 *
	 *	@return	The IndexCol-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	IBusModelProtIndexColObj readIndexCol( CFDbKeyHash384 pkey );

	/**
	 *	Read a IndexCol-derived instance by it's primary key.
	 *
	 *	@param	pkey	The primary key identifying the instance to read.
	 *
	 *	@return	The IndexCol-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	IBusModelProtIndexColObj readIndexCol( CFDbKeyHash384 pkey,
		boolean forceRead );

	IBusModelProtIndexColObj readCachedIndexCol( CFDbKeyHash384 pkey );

	public void reallyDeepDisposeIndexCol( IBusModelProtIndexColObj obj );

	void deepDisposeIndexCol( CFDbKeyHash384 pkey );

	/**
	 *	Internal use only.
	 */
	IBusModelProtIndexColObj lockIndexCol( CFDbKeyHash384 pkey );

	/**
	 *	Return a sorted list of all the IndexCol-derived instances in the database.
	 *
	 *	@return	List of IBusModelProtIndexColObj instance, sorted by their primary keys, which
	 *		may include an empty set.
	 */
	List<IBusModelProtIndexColObj> readAllIndexCol();

	/**
	 *	Return a sorted map of all the IndexCol-derived instances in the database.
	 *
	 *	@return	List of IBusModelProtIndexColObj instance, sorted by their primary keys, which
	 *		may include an empty set.
	 */
	List<IBusModelProtIndexColObj> readAllIndexCol( boolean forceRead );

	List<IBusModelProtIndexColObj> readCachedAllIndexCol();

	/**
	 *	Get the IBusModelProtIndexColObj instance for the primary key attributes.
	 *
	 *	@param	Id	The IndexCol key attribute of the instance generating the id.
	 *
	 *	@return	IBusModelProtIndexColObj cached instance for the primary key, or
	 *		null if no such instance exists.
	 */
	IBusModelProtIndexColObj readIndexColByIdIdx( ICFKeyHash384 Id );

	/**
	 *	Get the IBusModelProtIndexColObj instance for the primary key attributes.
	 *
	 *	@param	Id	The IndexCol key attribute of the instance generating the id.
	 *
	 *	@return	IBusModelProtIndexColObj refreshed instance for the primary key, or
	 *		null if no such instance exists.
	 */
	IBusModelProtIndexColObj readIndexColByIdIdx( ICFKeyHash384 Id,
		boolean forceRead );

	/**
	 *	Get the IBusModelProtIndexColObj instance for the unique UNameIdx key.
	 *
	 *	@param	IndexId	The IndexCol key attribute of the instance generating the id.
	 *
	 *	@param	Name	The IndexCol key attribute of the instance generating the id.
	 *
	 *	@return	IBusModelProtIndexColObj cached instance for the unique UNameIdx key, or
	 *		null if no such instance exists.
	 */
	IBusModelProtIndexColObj readIndexColByUNameIdx(ICFKeyHash384 IndexId,
		String Name );

	/**
	 *	Get the IBusModelProtIndexColObj instance for the unique UNameIdx key.
	 *
	 *	@param	IndexId	The IndexCol key attribute of the instance generating the id.
	 *
	 *	@param	Name	The IndexCol key attribute of the instance generating the id.
	 *
	 *	@return	IBusModelProtIndexColObj refreshed instance for the unique UNameIdx key, or
	 *		null if no such instance exists.
	 */
	IBusModelProtIndexColObj readIndexColByUNameIdx(ICFKeyHash384 IndexId,
		String Name,
		boolean forceRead );

	/**
	 *	Get the map of List<IBusModelProtIndexColObj> instances sorted by their primary keys for the duplicate IndexIdx key.
	 *
	 *	@param	IndexId	The IndexCol key attribute of the instance generating the id.
	 *
	 *	@return	List of List<IBusModelProtIndexColObj> cached instances sorted by their primary keys for the duplicate IndexIdx key,
	 *		which may be an empty set.
	 */
	List<IBusModelProtIndexColObj> readIndexColByIndexIdx( ICFKeyHash384 IndexId );

	/**
	 *	Get the map of List<IBusModelProtIndexColObj> instances sorted by their primary keys for the duplicate IndexIdx key.
	 *
	 *	@param	IndexId	The IndexCol key attribute of the instance generating the id.
	 *
	 *	@return	List of List<IBusModelProtIndexColObj> cached instances sorted by their primary keys for the duplicate IndexIdx key,
	 *		which may be an empty set.
	 */
	List<IBusModelProtIndexColObj> readIndexColByIndexIdx( ICFKeyHash384 IndexId,
		boolean forceRead );

	/**
	 *	Get the map of List<IBusModelProtIndexColObj> instances sorted by their primary keys for the duplicate DefSchemaIdx key.
	 *
	 *	@param	DefSchemaId	The IndexCol key attribute of the instance generating the id.
	 *
	 *	@return	List of List<IBusModelProtIndexColObj> cached instances sorted by their primary keys for the duplicate DefSchemaIdx key,
	 *		which may be an empty set.
	 */
	List<IBusModelProtIndexColObj> readIndexColByDefSchemaIdx( CFDbKeyHash384 DefSchemaId );

	/**
	 *	Get the map of List<IBusModelProtIndexColObj> instances sorted by their primary keys for the duplicate DefSchemaIdx key.
	 *
	 *	@param	DefSchemaId	The IndexCol key attribute of the instance generating the id.
	 *
	 *	@return	List of List<IBusModelProtIndexColObj> cached instances sorted by their primary keys for the duplicate DefSchemaIdx key,
	 *		which may be an empty set.
	 */
	List<IBusModelProtIndexColObj> readIndexColByDefSchemaIdx( CFDbKeyHash384 DefSchemaId,
		boolean forceRead );

	/**
	 *	Get the map of List<IBusModelProtIndexColObj> instances sorted by their primary keys for the duplicate ColIdx key.
	 *
	 *	@param	ColumnId	The IndexCol key attribute of the instance generating the id.
	 *
	 *	@return	List of List<IBusModelProtIndexColObj> cached instances sorted by their primary keys for the duplicate ColIdx key,
	 *		which may be an empty set.
	 */
	List<IBusModelProtIndexColObj> readIndexColByColIdx( ICFKeyHash384 ColumnId );

	/**
	 *	Get the map of List<IBusModelProtIndexColObj> instances sorted by their primary keys for the duplicate ColIdx key.
	 *
	 *	@param	ColumnId	The IndexCol key attribute of the instance generating the id.
	 *
	 *	@return	List of List<IBusModelProtIndexColObj> cached instances sorted by their primary keys for the duplicate ColIdx key,
	 *		which may be an empty set.
	 */
	List<IBusModelProtIndexColObj> readIndexColByColIdx( ICFKeyHash384 ColumnId,
		boolean forceRead );

	/**
	 *	Get the map of List<IBusModelProtIndexColObj> instances sorted by their primary keys for the duplicate PrevIdx key.
	 *
	 *	@param	PrevId	The IndexCol key attribute of the instance generating the id.
	 *
	 *	@return	List of List<IBusModelProtIndexColObj> cached instances sorted by their primary keys for the duplicate PrevIdx key,
	 *		which may be an empty set.
	 */
	List<IBusModelProtIndexColObj> readIndexColByPrevIdx( CFDbKeyHash384 PrevId );

	/**
	 *	Get the map of List<IBusModelProtIndexColObj> instances sorted by their primary keys for the duplicate PrevIdx key.
	 *
	 *	@param	PrevId	The IndexCol key attribute of the instance generating the id.
	 *
	 *	@return	List of List<IBusModelProtIndexColObj> cached instances sorted by their primary keys for the duplicate PrevIdx key,
	 *		which may be an empty set.
	 */
	List<IBusModelProtIndexColObj> readIndexColByPrevIdx( CFDbKeyHash384 PrevId,
		boolean forceRead );

	/**
	 *	Get the map of List<IBusModelProtIndexColObj> instances sorted by their primary keys for the duplicate NextIdx key.
	 *
	 *	@param	NextId	The IndexCol key attribute of the instance generating the id.
	 *
	 *	@return	List of List<IBusModelProtIndexColObj> cached instances sorted by their primary keys for the duplicate NextIdx key,
	 *		which may be an empty set.
	 */
	List<IBusModelProtIndexColObj> readIndexColByNextIdx( CFDbKeyHash384 NextId );

	/**
	 *	Get the map of List<IBusModelProtIndexColObj> instances sorted by their primary keys for the duplicate NextIdx key.
	 *
	 *	@param	NextId	The IndexCol key attribute of the instance generating the id.
	 *
	 *	@return	List of List<IBusModelProtIndexColObj> cached instances sorted by their primary keys for the duplicate NextIdx key,
	 *		which may be an empty set.
	 */
	List<IBusModelProtIndexColObj> readIndexColByNextIdx( CFDbKeyHash384 NextId,
		boolean forceRead );

	/**
	 *	Get the map of List<IBusModelProtIndexColObj> instances sorted by their primary keys for the duplicate IdxPrevIdx key.
	 *
	 *	@param	IndexId	The IndexCol key attribute of the instance generating the id.
	 *
	 *	@param	PrevId	The IndexCol key attribute of the instance generating the id.
	 *
	 *	@return	List of List<IBusModelProtIndexColObj> cached instances sorted by their primary keys for the duplicate IdxPrevIdx key,
	 *		which may be an empty set.
	 */
	List<IBusModelProtIndexColObj> readIndexColByIdxPrevIdx( ICFKeyHash384 IndexId,
		CFDbKeyHash384 PrevId );

	/**
	 *	Get the map of List<IBusModelProtIndexColObj> instances sorted by their primary keys for the duplicate IdxPrevIdx key.
	 *
	 *	@param	IndexId	The IndexCol key attribute of the instance generating the id.
	 *
	 *	@param	PrevId	The IndexCol key attribute of the instance generating the id.
	 *
	 *	@return	List of List<IBusModelProtIndexColObj> cached instances sorted by their primary keys for the duplicate IdxPrevIdx key,
	 *		which may be an empty set.
	 */
	List<IBusModelProtIndexColObj> readIndexColByIdxPrevIdx( ICFKeyHash384 IndexId,
		CFDbKeyHash384 PrevId,
		boolean forceRead );

	/**
	 *	Get the map of List<IBusModelProtIndexColObj> instances sorted by their primary keys for the duplicate IdxNextIdx key.
	 *
	 *	@param	IndexId	The IndexCol key attribute of the instance generating the id.
	 *
	 *	@param	NextId	The IndexCol key attribute of the instance generating the id.
	 *
	 *	@return	List of List<IBusModelProtIndexColObj> cached instances sorted by their primary keys for the duplicate IdxNextIdx key,
	 *		which may be an empty set.
	 */
	List<IBusModelProtIndexColObj> readIndexColByIdxNextIdx( ICFKeyHash384 IndexId,
		CFDbKeyHash384 NextId );

	/**
	 *	Get the map of List<IBusModelProtIndexColObj> instances sorted by their primary keys for the duplicate IdxNextIdx key.
	 *
	 *	@param	IndexId	The IndexCol key attribute of the instance generating the id.
	 *
	 *	@param	NextId	The IndexCol key attribute of the instance generating the id.
	 *
	 *	@return	List of List<IBusModelProtIndexColObj> cached instances sorted by their primary keys for the duplicate IdxNextIdx key,
	 *		which may be an empty set.
	 */
	List<IBusModelProtIndexColObj> readIndexColByIdxNextIdx( ICFKeyHash384 IndexId,
		CFDbKeyHash384 NextId,
		boolean forceRead );

	IBusModelProtIndexColObj readCachedIndexColByIdIdx( ICFKeyHash384 Id );

	IBusModelProtIndexColObj readCachedIndexColByUNameIdx( ICFKeyHash384 IndexId,
		String Name );

	List<List<IBusModelProtIndexColObj>> readCachedIndexColByIndexIdx( ICFKeyHash384 IndexId );

	List<List<IBusModelProtIndexColObj>> readCachedIndexColByDefSchemaIdx( CFDbKeyHash384 DefSchemaId );

	List<List<IBusModelProtIndexColObj>> readCachedIndexColByColIdx( ICFKeyHash384 ColumnId );

	List<List<IBusModelProtIndexColObj>> readCachedIndexColByPrevIdx( CFDbKeyHash384 PrevId );

	List<List<IBusModelProtIndexColObj>> readCachedIndexColByNextIdx( CFDbKeyHash384 NextId );

	List<List<IBusModelProtIndexColObj>> readCachedIndexColByIdxPrevIdx( ICFKeyHash384 IndexId,
		CFDbKeyHash384 PrevId );

	List<List<IBusModelProtIndexColObj>> readCachedIndexColByIdxNextIdx( ICFKeyHash384 IndexId,
		CFDbKeyHash384 NextId );

	void deepDisposeIndexColByIdIdx( ICFKeyHash384 Id );

	void deepDisposeIndexColByUNameIdx( ICFKeyHash384 IndexId,
		String Name );

	void deepDisposeIndexColByIndexIdx( ICFKeyHash384 IndexId );

	void deepDisposeIndexColByDefSchemaIdx( CFDbKeyHash384 DefSchemaId );

	void deepDisposeIndexColByColIdx( ICFKeyHash384 ColumnId );

	void deepDisposeIndexColByPrevIdx( CFDbKeyHash384 PrevId );

	void deepDisposeIndexColByNextIdx( CFDbKeyHash384 NextId );

	void deepDisposeIndexColByIdxPrevIdx( ICFKeyHash384 IndexId,
		CFDbKeyHash384 PrevId );

	void deepDisposeIndexColByIdxNextIdx( ICFKeyHash384 IndexId,
		CFDbKeyHash384 NextId );

	/**
	 *	Internal use only.
	 */
	IBusModelProtIndexColObj updateIndexCol( IBusModelProtIndexColObj Obj );

	/**
	 *	Internal use only.
	 */
	void deleteIndexCol( IBusModelProtIndexColObj Obj );

	/**
	 *	Internal use only.
	 *
	 *	@param	Id	The IndexCol key attribute of the instance generating the id.
	 */
	void deleteIndexColByIdIdx( ICFKeyHash384 Id );

	/**
	 *	Internal use only.
	 *
	 *	@param	IndexId	The IndexCol key attribute of the instance generating the id.
	 *
	 *	@param	Name	The IndexCol key attribute of the instance generating the id.
	 */
	void deleteIndexColByUNameIdx(ICFKeyHash384 IndexId,
		String Name );

	/**
	 *	Internal use only.
	 *
	 *	@param	IndexId	The IndexCol key attribute of the instance generating the id.
	 */
	void deleteIndexColByIndexIdx( ICFKeyHash384 IndexId );

	/**
	 *	Internal use only.
	 *
	 *	@param	DefSchemaId	The IndexCol key attribute of the instance generating the id.
	 */
	void deleteIndexColByDefSchemaIdx( CFDbKeyHash384 DefSchemaId );

	/**
	 *	Internal use only.
	 *
	 *	@param	ColumnId	The IndexCol key attribute of the instance generating the id.
	 */
	void deleteIndexColByColIdx( ICFKeyHash384 ColumnId );

	/**
	 *	Internal use only.
	 *
	 *	@param	PrevId	The IndexCol key attribute of the instance generating the id.
	 */
	void deleteIndexColByPrevIdx( CFDbKeyHash384 PrevId );

	/**
	 *	Internal use only.
	 *
	 *	@param	NextId	The IndexCol key attribute of the instance generating the id.
	 */
	void deleteIndexColByNextIdx( CFDbKeyHash384 NextId );

	/**
	 *	Internal use only.
	 *
	 *	@param	IndexId	The IndexCol key attribute of the instance generating the id.
	 *
	 *	@param	PrevId	The IndexCol key attribute of the instance generating the id.
	 */
	void deleteIndexColByIdxPrevIdx( ICFKeyHash384 IndexId,
		CFDbKeyHash384 PrevId );

	/**
	 *	Internal use only.
	 *
	 *	@param	IndexId	The IndexCol key attribute of the instance generating the id.
	 *
	 *	@param	NextId	The IndexCol key attribute of the instance generating the id.
	 */
	void deleteIndexColByIdxNextIdx( ICFKeyHash384 IndexId,
		CFDbKeyHash384 NextId );

	/**
	 *	Move the IBusModelProtIndexColObj instance up in the chain.  The instance is always refreshed.
	 *
	 *	@return	IBusModelProtIndexColObj refreshed cache instance.
	 */
	IBusModelProtIndexColObj moveUpIndexCol( IBusModelProtIndexColObj Obj );

	/**
	 *	Move the IBusModelProtIndexColObj instance down in the chain.  The instance is always refreshed.
	 *
	 *	@return	IBusModelProtIndexColObj refreshed cache instance.
	 */
	IBusModelProtIndexColObj moveDownIndexCol( IBusModelProtIndexColObj Obj );
}
