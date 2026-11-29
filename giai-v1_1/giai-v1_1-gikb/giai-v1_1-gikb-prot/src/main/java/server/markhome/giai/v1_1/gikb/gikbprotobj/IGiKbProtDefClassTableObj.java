// Description: Java 25 Protected Table Object interface for GiKbProt.

/*
 *	server.markhome.giai.GiKb
 *
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow
 *	
 *	server.markhome.giai.gikb - Guided Intelligence Architecture Implementation v1.1.42 GiKB - Guided Intelligence Knowledge Base
 *	
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow (mark.sobkow@gmail.com)
 *	
 *	Licensed under the GNU General Public License, Version 3.0 or later with classpath exception, or under a Commercial License
 *	purchased from Mark Stephen Sobkow by contacting him at mark.sobkow@gmail.com and negotiating terms to cover your legal
 *	requirements for your product and tool development plans, arrange payment using Canadian legal currency transfer facilities,
 *	and receive your customized Commercial License granting permission to extend and enhance the GNU GPL 3.0 or later licensed
 *	code base that comprises the Guided Intelligence Knowledge Base definition and implementation.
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

package server.markhome.giai.v1_1.gikb.gikbprotobj;

import java.math.*;
import java.sql.*;
import java.text.*;
import java.time.*;
import java.util.*;
import org.apache.commons.codec.binaryCFCore64;
import org.apache.commons.text.StringEscapeUtils;
import server.markhome.cf.*;
import server.markhome.cf.dbutil.*;
import server.markhome.giai.v1_1.gikb.gikbpub.*;
import server.markhome.giai.v1_1.gikb.gikbprot.*;
import server.markhome.giai.v1_1.gikb.gikbpubobj.*;

public interface IGiKbProtDefClassTableObj
{
	public IGiKbProtSchemaObj getSchema();
	public void setSchema( IGiKbProtSchemaObj value );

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
	 *	Instantiate a new DefClass instance.
	 *
	 *	@return	A new instance.
	 */
	IGiKbProtDefClassObj newInstance();

	/**
	 *	Instantiate a new DefClass edition of the specified DefClass instance.
	 *
	 *	@return	A new edition.
	 */
	IGiKbProtDefClassEditObj newEditInstance( IGiKbProtDefClassObj orig );

	/**
	 *	Construct an appropriate subclass instance based on the specified class code.
	 *
	 *	@param	backingClassCode	The backing store class code used to identify the proposed instance class.
	 *
	 *	@return	IGiKbProtDefClassEditObj instance, which may be a subclass of a DefClass instance.
	 */
	IGiKbProtDefClassObj constructByClassCode( int backingClassCode );

	/**
	 *	Internal use only.
	 */
	IGiKbProtDefClassObj realiseDefClass( IGiKbProtDefClassObj Obj );

	/**
	 *	Internal use only.
	 */
	IGiKbProtDefClassObj createDefClass( IGiKbProtDefClassObj Obj );

	/**
	 *	Read a DefClass-derived instance by it's primary key.
	 *
	 *	@param	pkey	The primary key identifying the instance to read.
	 *
	 *	@return	The DefClass-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	IGiKbProtDefClassObj readDefClass( Short pkey );

	/**
	 *	Read a DefClass-derived instance by it's primary key.
	 *
	 *	@param	pkey	The primary key identifying the instance to read.
	 *
	 *	@return	The DefClass-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	IGiKbProtDefClassObj readDefClass( Short pkey,
		boolean forceRead );

	IGiKbProtDefClassObj readCachedDefClass( Short pkey );

	public void reallyDeepDisposeDefClass( IGiKbProtDefClassObj obj );

	void deepDisposeDefClass( Short pkey );

	/**
	 *	Internal use only.
	 */
	IGiKbProtDefClassObj lockDefClass( Short pkey );

	/**
	 *	Return a sorted list of all the DefClass-derived instances in the database.
	 *
	 *	@return	List of IGiKbProtDefClassObj instance, sorted by their primary keys, which
	 *		may include an empty set.
	 */
	List<IGiKbProtDefClassObj> readAllDefClass();

	/**
	 *	Return a sorted map of all the DefClass-derived instances in the database.
	 *
	 *	@return	List of IGiKbProtDefClassObj instance, sorted by their primary keys, which
	 *		may include an empty set.
	 */
	List<IGiKbProtDefClassObj> readAllDefClass( boolean forceRead );

	List<IGiKbProtDefClassObj> readCachedAllDefClass();

	/**
	 *	Get the IGiKbProtDefClassObj instance for the primary key attributes.
	 *
	 *	@param	Id	The DefClass key attribute of the instance generating the id.
	 *
	 *	@return	IGiKbProtDefClassObj cached instance for the primary key, or
	 *		null if no such instance exists.
	 */
	IGiKbProtDefClassObj readDefClassByIdIdx( short Id );

	/**
	 *	Get the IGiKbProtDefClassObj instance for the primary key attributes.
	 *
	 *	@param	Id	The DefClass key attribute of the instance generating the id.
	 *
	 *	@return	IGiKbProtDefClassObj refreshed instance for the primary key, or
	 *		null if no such instance exists.
	 */
	IGiKbProtDefClassObj readDefClassByIdIdx( short Id,
		boolean forceRead );

	/**
	 *	Get the IGiKbProtDefClassObj instance for the unique NameIdx key.
	 *
	 *	@param	Name	The DefClass key attribute of the instance generating the id.
	 *
	 *	@return	IGiKbProtDefClassObj cached instance for the unique NameIdx key, or
	 *		null if no such instance exists.
	 */
	IGiKbProtDefClassObj readDefClassByNameIdx(String Name );

	/**
	 *	Get the IGiKbProtDefClassObj instance for the unique NameIdx key.
	 *
	 *	@param	Name	The DefClass key attribute of the instance generating the id.
	 *
	 *	@return	IGiKbProtDefClassObj refreshed instance for the unique NameIdx key, or
	 *		null if no such instance exists.
	 */
	IGiKbProtDefClassObj readDefClassByNameIdx(String Name,
		boolean forceRead );

	/**
	 *	Get the map of List<IGiKbProtDefClassObj> instances sorted by their primary keys for the duplicate BaseIdx key.
	 *
	 *	@param	BaseId	The DefClass key attribute of the instance generating the id.
	 *
	 *	@return	List of List<IGiKbProtDefClassObj> cached instances sorted by their primary keys for the duplicate BaseIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbProtDefClassObj> readDefClassByBaseIdx( Short BaseId );

	/**
	 *	Get the map of List<IGiKbProtDefClassObj> instances sorted by their primary keys for the duplicate BaseIdx key.
	 *
	 *	@param	BaseId	The DefClass key attribute of the instance generating the id.
	 *
	 *	@return	List of List<IGiKbProtDefClassObj> cached instances sorted by their primary keys for the duplicate BaseIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbProtDefClassObj> readDefClassByBaseIdx( Short BaseId,
		boolean forceRead );

	IGiKbProtDefClassObj readCachedDefClassByIdIdx( short Id );

	IGiKbProtDefClassObj readCachedDefClassByNameIdx( String Name );

	List<List<IGiKbProtDefClassObj>> readCachedDefClassByBaseIdx( Short BaseId );

	void deepDisposeDefClassByIdIdx( short Id );

	void deepDisposeDefClassByNameIdx( String Name );

	void deepDisposeDefClassByBaseIdx( Short BaseId );

	/**
	 *	Internal use only.
	 */
	IGiKbProtDefClassObj updateDefClass( IGiKbProtDefClassObj Obj );

	/**
	 *	Internal use only.
	 */
	void deleteDefClass( IGiKbProtDefClassObj Obj );

	/**
	 *	Internal use only.
	 *
	 *	@param	Id	The DefClass key attribute of the instance generating the id.
	 */
	void deleteDefClassByIdIdx( short Id );

	/**
	 *	Internal use only.
	 *
	 *	@param	Name	The DefClass key attribute of the instance generating the id.
	 */
	void deleteDefClassByNameIdx(String Name );

	/**
	 *	Internal use only.
	 *
	 *	@param	BaseId	The DefClass key attribute of the instance generating the id.
	 */
	void deleteDefClassByBaseIdx( Short BaseId );
}
