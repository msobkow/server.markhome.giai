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

public interface IBusModelProtTokenTypeTableObj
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
	 *	Instantiate a new TokenType instance.
	 *
	 *	@return	A new instance.
	 */
	IBusModelProtTokenTypeObj newInstance();

	/**
	 *	Instantiate a new TokenType edition of the specified TokenType instance.
	 *
	 *	@return	A new edition.
	 */
	IBusModelProtTokenTypeEditObj newEditInstance( IBusModelProtTokenTypeObj orig );

	/**
	 *	Internal use only.
	 */
	IBusModelProtTokenTypeObj realiseTokenType( IBusModelProtTokenTypeObj Obj );

	/**
	 *	Internal use only.
	 */
	IBusModelProtTokenTypeObj createTokenType( IBusModelProtTokenTypeObj Obj );

	/**
	 *	Read a TokenType-derived instance by it's primary key.
	 *
	 *	@param	pkey	The primary key identifying the instance to read.
	 *
	 *	@return	The TokenType-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	IBusModelProtTokenTypeObj readTokenType( CFDbKeyHash384 pkey );

	/**
	 *	Read a TokenType-derived instance by it's primary key.
	 *
	 *	@param	pkey	The primary key identifying the instance to read.
	 *
	 *	@return	The TokenType-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	IBusModelProtTokenTypeObj readTokenType( CFDbKeyHash384 pkey,
		boolean forceRead );

	IBusModelProtTokenTypeObj readCachedTokenType( CFDbKeyHash384 pkey );

	public void reallyDeepDisposeTokenType( IBusModelProtTokenTypeObj obj );

	void deepDisposeTokenType( CFDbKeyHash384 pkey );

	/**
	 *	Internal use only.
	 */
	IBusModelProtTokenTypeObj lockTokenType( CFDbKeyHash384 pkey );

	/**
	 *	Return a sorted list of all the TokenType-derived instances in the database.
	 *
	 *	@return	List of IBusModelProtTokenTypeObj instance, sorted by their primary keys, which
	 *		may include an empty set.
	 */
	List<IBusModelProtTokenTypeObj> readAllTokenType();

	/**
	 *	Return a sorted map of all the TokenType-derived instances in the database.
	 *
	 *	@return	List of IBusModelProtTokenTypeObj instance, sorted by their primary keys, which
	 *		may include an empty set.
	 */
	List<IBusModelProtTokenTypeObj> readAllTokenType( boolean forceRead );

	List<IBusModelProtTokenTypeObj> readCachedAllTokenType();

	/**
	 *	Get the IBusModelProtValueObj instance for the primary key attributes.
	 *
	 *	@param	Id	The TokenType key attribute of the instance generating the id.
	 *
	 *	@return	IBusModelProtValueObj cached instance for the primary key, or
	 *		null if no such instance exists.
	 */
	IBusModelProtTokenTypeObj readTokenTypeByIdIdx( ICFKeyHash384 Id );

	/**
	 *	Get the IBusModelProtValueObj instance for the primary key attributes.
	 *
	 *	@param	Id	The TokenType key attribute of the instance generating the id.
	 *
	 *	@return	IBusModelProtValueObj refreshed instance for the primary key, or
	 *		null if no such instance exists.
	 */
	IBusModelProtTokenTypeObj readTokenTypeByIdIdx( ICFKeyHash384 Id,
		boolean forceRead );

	/**
	 *	Get the IBusModelProtValueObj instance for the unique UNameIdx key.
	 *
	 *	@param	ScopeId	The TokenType key attribute of the instance generating the id.
	 *
	 *	@param	Name	The TokenType key attribute of the instance generating the id.
	 *
	 *	@return	IBusModelProtValueObj cached instance for the unique UNameIdx key, or
	 *		null if no such instance exists.
	 */
	IBusModelProtTokenTypeObj readTokenTypeByUNameIdx( ICFKeyHash384 ScopeId,
		String Name );

	/**
	 *	Get the IBusModelProtValueObj instance for the unique UNameIdx key.
	 *
	 *	@param	ScopeId	The TokenType key attribute of the instance generating the id.
	 *
	 *	@param	Name	The TokenType key attribute of the instance generating the id.
	 *
	 *	@return	IBusModelProtValueObj refreshed instance for the unique UNameIdx key, or
	 *		null if no such instance exists.
	 */
	IBusModelProtTokenTypeObj readTokenTypeByUNameIdx( ICFKeyHash384 ScopeId,
		String Name,
		boolean forceRead );

	/**
	 *	Get the map of IBusModelProtTokenTypeObj instances sorted by their primary keys for the duplicate ScopeIdx key.
	 *
	 *	@param	ScopeId	The TokenType key attribute of the instance generating the id.
	 *
	 *	@return	List of IBusModelProtTokenTypeObj cached instances sorted by their primary keys for the duplicate ScopeIdx key,
	 *		which may be an empty set.
	 */
	List<IBusModelProtTokenTypeObj> readTokenTypeByScopeIdx( ICFKeyHash384 ScopeId );

	/**
	 *	Get the map of IBusModelProtTokenTypeObj instances sorted by their primary keys for the duplicate ScopeIdx key.
	 *
	 *	@param	ScopeId	The TokenType key attribute of the instance generating the id.
	 *
	 *	@return	List of IBusModelProtTokenTypeObj cached instances sorted by their primary keys for the duplicate ScopeIdx key,
	 *		which may be an empty set.
	 */
	List<IBusModelProtTokenTypeObj> readTokenTypeByScopeIdx( ICFKeyHash384 ScopeId,
		boolean forceRead );

	/**
	 *	Get the map of IBusModelProtTokenTypeObj instances sorted by their primary keys for the duplicate DefSchemaIdx key.
	 *
	 *	@param	DefSchemaId	The TokenType key attribute of the instance generating the id.
	 *
	 *	@return	List of IBusModelProtTokenTypeObj cached instances sorted by their primary keys for the duplicate DefSchemaIdx key,
	 *		which may be an empty set.
	 */
	List<IBusModelProtTokenTypeObj> readTokenTypeByDefSchemaIdx( CFDbKeyHash384 DefSchemaId );

	/**
	 *	Get the map of IBusModelProtTokenTypeObj instances sorted by their primary keys for the duplicate DefSchemaIdx key.
	 *
	 *	@param	DefSchemaId	The TokenType key attribute of the instance generating the id.
	 *
	 *	@return	List of IBusModelProtTokenTypeObj cached instances sorted by their primary keys for the duplicate DefSchemaIdx key,
	 *		which may be an empty set.
	 */
	List<IBusModelProtTokenTypeObj> readTokenTypeByDefSchemaIdx( CFDbKeyHash384 DefSchemaId,
		boolean forceRead );

	/**
	 *	Get the map of IBusModelProtTokenTypeObj instances sorted by their primary keys for the duplicate PrevIdx key.
	 *
	 *	@param	PrevId	The TokenType key attribute of the instance generating the id.
	 *
	 *	@return	List of IBusModelProtTokenTypeObj cached instances sorted by their primary keys for the duplicate PrevIdx key,
	 *		which may be an empty set.
	 */
	List<IBusModelProtTokenTypeObj> readTokenTypeByPrevIdx( CFDbKeyHash384 PrevId );

	/**
	 *	Get the map of IBusModelProtTokenTypeObj instances sorted by their primary keys for the duplicate PrevIdx key.
	 *
	 *	@param	PrevId	The TokenType key attribute of the instance generating the id.
	 *
	 *	@return	List of IBusModelProtTokenTypeObj cached instances sorted by their primary keys for the duplicate PrevIdx key,
	 *		which may be an empty set.
	 */
	List<IBusModelProtTokenTypeObj> readTokenTypeByPrevIdx( CFDbKeyHash384 PrevId,
		boolean forceRead );

	/**
	 *	Get the map of IBusModelProtTokenTypeObj instances sorted by their primary keys for the duplicate NextIdx key.
	 *
	 *	@param	NextId	The TokenType key attribute of the instance generating the id.
	 *
	 *	@return	List of IBusModelProtTokenTypeObj cached instances sorted by their primary keys for the duplicate NextIdx key,
	 *		which may be an empty set.
	 */
	List<IBusModelProtTokenTypeObj> readTokenTypeByNextIdx( CFDbKeyHash384 NextId );

	/**
	 *	Get the map of IBusModelProtTokenTypeObj instances sorted by their primary keys for the duplicate NextIdx key.
	 *
	 *	@param	NextId	The TokenType key attribute of the instance generating the id.
	 *
	 *	@return	List of IBusModelProtTokenTypeObj cached instances sorted by their primary keys for the duplicate NextIdx key,
	 *		which may be an empty set.
	 */
	List<IBusModelProtTokenTypeObj> readTokenTypeByNextIdx( CFDbKeyHash384 NextId,
		boolean forceRead );

	/**
	 *	Get the map of IBusModelProtTokenTypeObj instances sorted by their primary keys for the duplicate ContPrevIdx key.
	 *
	 *	@param	ScopeId	The TokenType key attribute of the instance generating the id.
	 *
	 *	@param	PrevId	The TokenType key attribute of the instance generating the id.
	 *
	 *	@return	List of IBusModelProtTokenTypeObj cached instances sorted by their primary keys for the duplicate ContPrevIdx key,
	 *		which may be an empty set.
	 */
	List<IBusModelProtTokenTypeObj> readTokenTypeByContPrevIdx( ICFKeyHash384 ScopeId,
		CFDbKeyHash384 PrevId );

	/**
	 *	Get the map of IBusModelProtTokenTypeObj instances sorted by their primary keys for the duplicate ContPrevIdx key.
	 *
	 *	@param	ScopeId	The TokenType key attribute of the instance generating the id.
	 *
	 *	@param	PrevId	The TokenType key attribute of the instance generating the id.
	 *
	 *	@return	List of IBusModelProtTokenTypeObj cached instances sorted by their primary keys for the duplicate ContPrevIdx key,
	 *		which may be an empty set.
	 */
	List<IBusModelProtTokenTypeObj> readTokenTypeByContPrevIdx( ICFKeyHash384 ScopeId,
		CFDbKeyHash384 PrevId,
		boolean forceRead );

	/**
	 *	Get the map of IBusModelProtTokenTypeObj instances sorted by their primary keys for the duplicate ContNextIdx key.
	 *
	 *	@param	ScopeId	The TokenType key attribute of the instance generating the id.
	 *
	 *	@param	NextId	The TokenType key attribute of the instance generating the id.
	 *
	 *	@return	List of IBusModelProtTokenTypeObj cached instances sorted by their primary keys for the duplicate ContNextIdx key,
	 *		which may be an empty set.
	 */
	List<IBusModelProtTokenTypeObj> readTokenTypeByContNextIdx( ICFKeyHash384 ScopeId,
		CFDbKeyHash384 NextId );

	/**
	 *	Get the map of IBusModelProtTokenTypeObj instances sorted by their primary keys for the duplicate ContNextIdx key.
	 *
	 *	@param	ScopeId	The TokenType key attribute of the instance generating the id.
	 *
	 *	@param	NextId	The TokenType key attribute of the instance generating the id.
	 *
	 *	@return	List of IBusModelProtTokenTypeObj cached instances sorted by their primary keys for the duplicate ContNextIdx key,
	 *		which may be an empty set.
	 */
	List<IBusModelProtTokenTypeObj> readTokenTypeByContNextIdx( ICFKeyHash384 ScopeId,
		CFDbKeyHash384 NextId,
		boolean forceRead );

	/**
	 *	Get the map of List<IBusModelProtTokenTypeObj> instances sorted by their primary keys for the duplicate SchemaIdx key.
	 *
	 *	@param	SchemaDefId	The TokenType key attribute of the instance generating the id.
	 *
	 *	@return	List of List<IBusModelProtTokenTypeObj> cached instances sorted by their primary keys for the duplicate SchemaIdx key,
	 *		which may be an empty set.
	 */
	List<IBusModelProtTokenTypeObj> readTokenTypeBySchemaIdx( ICFKeyHash384 SchemaDefId );

	/**
	 *	Get the map of List<IBusModelProtTokenTypeObj> instances sorted by their primary keys for the duplicate SchemaIdx key.
	 *
	 *	@param	SchemaDefId	The TokenType key attribute of the instance generating the id.
	 *
	 *	@return	List of List<IBusModelProtTokenTypeObj> cached instances sorted by their primary keys for the duplicate SchemaIdx key,
	 *		which may be an empty set.
	 */
	List<IBusModelProtTokenTypeObj> readTokenTypeBySchemaIdx( ICFKeyHash384 SchemaDefId,
		boolean forceRead );

	IBusModelProtValueObj readCachedTokenTypeByIdIdx( ICFKeyHash384 Id );

	IBusModelProtValueObj readCachedTokenTypeByUNameIdx( ICFKeyHash384 ScopeId,
		String Name );

	List<List<IBusModelProtValueObj>> readCachedTokenTypeByScopeIdx( ICFKeyHash384 ScopeId );

	List<List<IBusModelProtValueObj>> readCachedTokenTypeByDefSchemaIdx( CFDbKeyHash384 DefSchemaId );

	List<List<IBusModelProtValueObj>> readCachedTokenTypeByPrevIdx( CFDbKeyHash384 PrevId );

	List<List<IBusModelProtValueObj>> readCachedTokenTypeByNextIdx( CFDbKeyHash384 NextId );

	List<List<IBusModelProtValueObj>> readCachedTokenTypeByContPrevIdx( ICFKeyHash384 ScopeId,
		CFDbKeyHash384 PrevId );

	List<List<IBusModelProtValueObj>> readCachedTokenTypeByContNextIdx( ICFKeyHash384 ScopeId,
		CFDbKeyHash384 NextId );

	List<List<IBusModelProtTokenTypeObj>> readCachedTokenTypeBySchemaIdx( ICFKeyHash384 SchemaDefId );

	void deepDisposeTokenTypeByIdIdx( ICFKeyHash384 Id );

	void deepDisposeTokenTypeByUNameIdx( ICFKeyHash384 ScopeId,
		String Name );

	void deepDisposeTokenTypeByScopeIdx( ICFKeyHash384 ScopeId );

	void deepDisposeTokenTypeByDefSchemaIdx( CFDbKeyHash384 DefSchemaId );

	void deepDisposeTokenTypeByPrevIdx( CFDbKeyHash384 PrevId );

	void deepDisposeTokenTypeByNextIdx( CFDbKeyHash384 NextId );

	void deepDisposeTokenTypeByContPrevIdx( ICFKeyHash384 ScopeId,
		CFDbKeyHash384 PrevId );

	void deepDisposeTokenTypeByContNextIdx( ICFKeyHash384 ScopeId,
		CFDbKeyHash384 NextId );

	void deepDisposeTokenTypeBySchemaIdx( ICFKeyHash384 SchemaDefId );

	/**
	 *	Internal use only.
	 */
	IBusModelProtTokenTypeObj updateTokenType( IBusModelProtTokenTypeObj Obj );

	/**
	 *	Internal use only.
	 */
	void deleteTokenType( IBusModelProtTokenTypeObj Obj );

	/**
	 *	Internal use only.
	 *
	 *	@param	Id	The TokenType key attribute of the instance generating the id.
	 */
	void deleteTokenTypeByIdIdx( ICFKeyHash384 Id );

	/**
	 *	Internal use only.
	 *
	 *	@param	ScopeId	The TokenType key attribute of the instance generating the id.
	 *
	 *	@param	Name	The TokenType key attribute of the instance generating the id.
	 */
	void deleteTokenTypeByUNameIdx( ICFKeyHash384 ScopeId,
		String Name );

	/**
	 *	Internal use only.
	 *
	 *	@param	ScopeId	The TokenType key attribute of the instance generating the id.
	 */
	void deleteTokenTypeByScopeIdx( ICFKeyHash384 ScopeId );

	/**
	 *	Internal use only.
	 *
	 *	@param	DefSchemaId	The TokenType key attribute of the instance generating the id.
	 */
	void deleteTokenTypeByDefSchemaIdx( CFDbKeyHash384 DefSchemaId );

	/**
	 *	Internal use only.
	 *
	 *	@param	PrevId	The TokenType key attribute of the instance generating the id.
	 */
	void deleteTokenTypeByPrevIdx( CFDbKeyHash384 PrevId );

	/**
	 *	Internal use only.
	 *
	 *	@param	NextId	The TokenType key attribute of the instance generating the id.
	 */
	void deleteTokenTypeByNextIdx( CFDbKeyHash384 NextId );

	/**
	 *	Internal use only.
	 *
	 *	@param	ScopeId	The TokenType key attribute of the instance generating the id.
	 *
	 *	@param	PrevId	The TokenType key attribute of the instance generating the id.
	 */
	void deleteTokenTypeByContPrevIdx( ICFKeyHash384 ScopeId,
		CFDbKeyHash384 PrevId );

	/**
	 *	Internal use only.
	 *
	 *	@param	ScopeId	The TokenType key attribute of the instance generating the id.
	 *
	 *	@param	NextId	The TokenType key attribute of the instance generating the id.
	 */
	void deleteTokenTypeByContNextIdx( ICFKeyHash384 ScopeId,
		CFDbKeyHash384 NextId );

	/**
	 *	Internal use only.
	 *
	 *	@param	SchemaDefId	The TokenType key attribute of the instance generating the id.
	 */
	void deleteTokenTypeBySchemaIdx( ICFKeyHash384 SchemaDefId );

	/**
	 *	Move the IBusModelProtTokenTypeObj instance up in the chain.  The instance is always refreshed.
	 *
	 *	@return	IBusModelProtTokenTypeObj refreshed cache instance.
	 */
	IBusModelProtTokenTypeObj moveUpTokenType( IBusModelProtTokenTypeObj Obj );

	/**
	 *	Move the IBusModelProtTokenTypeObj instance down in the chain.  The instance is always refreshed.
	 *
	 *	@return	IBusModelProtTokenTypeObj refreshed cache instance.
	 */
	IBusModelProtTokenTypeObj moveDownTokenType( IBusModelProtTokenTypeObj Obj );
}
