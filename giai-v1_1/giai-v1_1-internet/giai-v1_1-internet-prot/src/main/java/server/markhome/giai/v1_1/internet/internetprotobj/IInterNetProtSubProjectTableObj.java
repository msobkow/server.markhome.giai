// Description: Java 25 Protected Table Object interface for InterNetProt.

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

package server.markhome.giai.v1_1.internet.internetprotobj;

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
import server.markhome.giai.v1_1.internet.internetpub.*;
import server.markhome.giai.v1_1.internet.internetprot.*;
import server.markhome.giai.v1_1.secure.securepubobj.*;
import server.markhome.giai.v1_1.internet.internetpubobj.*;
import server.markhome.giai.v1_1.internet.internetpubobj.*;

public interface IInterNetProtSubProjectTableObj
{
	public IInterNetProtSchemaObj getSchema();
	public void setSchema( IInterNetProtSchemaObj value );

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
	 *	Instantiate a new SubProject instance.
	 *
	 *	@return	A new instance.
	 */
	IInterNetProtSubProjectObj newInstance();

	/**
	 *	Instantiate a new SubProject edition of the specified SubProject instance.
	 *
	 *	@return	A new edition.
	 */
	IInterNetProtSubProjectEditObj newEditInstance( IInterNetProtSubProjectObj orig );

	/**
	 *	Construct an appropriate subclass instance based on the specified class code.
	 *
	 *	@param	backingClassCode	The backing store class code used to identify the proposed instance class.
	 *
	 *	@return	IInterNetProtSubProjectEditObj instance, which may be a subclass of a SubProject instance.
	 */
	IInterNetProtSubProjectObj constructByClassCode( int backingClassCode );

	/**
	 *	Internal use only.
	 */
	IInterNetProtSubProjectObj realiseSubProject( IInterNetProtSubProjectObj Obj );

	/**
	 *	Internal use only.
	 */
	IInterNetProtSubProjectObj createSubProject( IInterNetProtSubProjectObj Obj );

	/**
	 *	Read a SubProject-derived instance by it's primary key.
	 *
	 *	@param	pkey	The primary key identifying the instance to read.
	 *
	 *	@return	The SubProject-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	IInterNetProtSubProjectObj readSubProject( CFDbKeyHash256 pkey );

	/**
	 *	Read a SubProject-derived instance by it's primary key.
	 *
	 *	@param	pkey	The primary key identifying the instance to read.
	 *
	 *	@return	The SubProject-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	IInterNetProtSubProjectObj readSubProject( CFDbKeyHash256 pkey,
		boolean forceRead );

	IInterNetProtSubProjectObj readCachedSubProject( CFDbKeyHash256 pkey );

	public void reallyDeepDisposeSubProject( IInterNetProtSubProjectObj obj );

	void deepDisposeSubProject( CFDbKeyHash256 pkey );

	/**
	 *	Internal use only.
	 */
	IInterNetProtSubProjectObj lockSubProject( CFDbKeyHash256 pkey );

	/**
	 *	Return a sorted list of all the SubProject-derived instances in the database.
	 *
	 *	@return	List of IInterNetProtSubProjectObj instance, sorted by their primary keys, which
	 *		may include an empty set.
	 */
	List<IInterNetProtSubProjectObj> readAllSubProject();

	/**
	 *	Return a sorted map of all the SubProject-derived instances in the database.
	 *
	 *	@return	List of IInterNetProtSubProjectObj instance, sorted by their primary keys, which
	 *		may include an empty set.
	 */
	List<IInterNetProtSubProjectObj> readAllSubProject( boolean forceRead );

	List<IInterNetProtSubProjectObj> readCachedAllSubProject();

	/**
	 *	Get the IInterNetProtSubProjectObj instance for the primary key attributes.
	 *
	 *	@param	Id	The SubProject key attribute of the instance generating the id.
	 *
	 *	@return	IInterNetProtSubProjectObj cached instance for the primary key, or
	 *		null if no such instance exists.
	 */
	IInterNetProtSubProjectObj readSubProjectByIdIdx( ICFKeyHash256 Id );

	/**
	 *	Get the IInterNetProtSubProjectObj instance for the primary key attributes.
	 *
	 *	@param	Id	The SubProject key attribute of the instance generating the id.
	 *
	 *	@return	IInterNetProtSubProjectObj refreshed instance for the primary key, or
	 *		null if no such instance exists.
	 */
	IInterNetProtSubProjectObj readSubProjectByIdIdx( ICFKeyHash256 Id,
		boolean forceRead );

	/**
	 *	Get the map of List<IInterNetProtSubProjectObj> instances sorted by their primary keys for the duplicate TenantIdx key.
	 *
	 *	@param	TenantId	The SubProject key attribute of the instance generating the id.
	 *
	 *	@return	List of List<IInterNetProtSubProjectObj> cached instances sorted by their primary keys for the duplicate TenantIdx key,
	 *		which may be an empty set.
	 */
	List<IInterNetProtSubProjectObj> readSubProjectByTenantIdx( ICFKeyHash256 TenantId );

	/**
	 *	Get the map of List<IInterNetProtSubProjectObj> instances sorted by their primary keys for the duplicate TenantIdx key.
	 *
	 *	@param	TenantId	The SubProject key attribute of the instance generating the id.
	 *
	 *	@return	List of List<IInterNetProtSubProjectObj> cached instances sorted by their primary keys for the duplicate TenantIdx key,
	 *		which may be an empty set.
	 */
	List<IInterNetProtSubProjectObj> readSubProjectByTenantIdx( ICFKeyHash256 TenantId,
		boolean forceRead );

	/**
	 *	Get the map of List<IInterNetProtSubProjectObj> instances sorted by their primary keys for the duplicate TopProjectIdx key.
	 *
	 *	@param	TopProjectId	The SubProject key attribute of the instance generating the id.
	 *
	 *	@return	List of List<IInterNetProtSubProjectObj> cached instances sorted by their primary keys for the duplicate TopProjectIdx key,
	 *		which may be an empty set.
	 */
	List<IInterNetProtSubProjectObj> readSubProjectByTopProjectIdx( ICFKeyHash256 TopProjectId );

	/**
	 *	Get the map of List<IInterNetProtSubProjectObj> instances sorted by their primary keys for the duplicate TopProjectIdx key.
	 *
	 *	@param	TopProjectId	The SubProject key attribute of the instance generating the id.
	 *
	 *	@return	List of List<IInterNetProtSubProjectObj> cached instances sorted by their primary keys for the duplicate TopProjectIdx key,
	 *		which may be an empty set.
	 */
	List<IInterNetProtSubProjectObj> readSubProjectByTopProjectIdx( ICFKeyHash256 TopProjectId,
		boolean forceRead );

	/**
	 *	Get the IInterNetProtSubProjectObj instance for the unique NameIdx key.
	 *
	 *	@param	TopProjectId	The SubProject key attribute of the instance generating the id.
	 *
	 *	@param	Name	The SubProject key attribute of the instance generating the id.
	 *
	 *	@return	IInterNetProtSubProjectObj cached instance for the unique NameIdx key, or
	 *		null if no such instance exists.
	 */
	IInterNetProtSubProjectObj readSubProjectByNameIdx(ICFKeyHash256 TopProjectId,
		String Name );

	/**
	 *	Get the IInterNetProtSubProjectObj instance for the unique NameIdx key.
	 *
	 *	@param	TopProjectId	The SubProject key attribute of the instance generating the id.
	 *
	 *	@param	Name	The SubProject key attribute of the instance generating the id.
	 *
	 *	@return	IInterNetProtSubProjectObj refreshed instance for the unique NameIdx key, or
	 *		null if no such instance exists.
	 */
	IInterNetProtSubProjectObj readSubProjectByNameIdx(ICFKeyHash256 TopProjectId,
		String Name,
		boolean forceRead );

	IInterNetProtSubProjectObj readCachedSubProjectByIdIdx( ICFKeyHash256 Id );

	List<List<IInterNetProtSubProjectObj>> readCachedSubProjectByTenantIdx( ICFKeyHash256 TenantId );

	List<List<IInterNetProtSubProjectObj>> readCachedSubProjectByTopProjectIdx( ICFKeyHash256 TopProjectId );

	IInterNetProtSubProjectObj readCachedSubProjectByNameIdx( ICFKeyHash256 TopProjectId,
		String Name );

	void deepDisposeSubProjectByIdIdx( ICFKeyHash256 Id );

	void deepDisposeSubProjectByTenantIdx( ICFKeyHash256 TenantId );

	void deepDisposeSubProjectByTopProjectIdx( ICFKeyHash256 TopProjectId );

	void deepDisposeSubProjectByNameIdx( ICFKeyHash256 TopProjectId,
		String Name );

	/**
	 *	Internal use only.
	 */
	IInterNetProtSubProjectObj updateSubProject( IInterNetProtSubProjectObj Obj );

	/**
	 *	Internal use only.
	 */
	void deleteSubProject( IInterNetProtSubProjectObj Obj );

	/**
	 *	Internal use only.
	 *
	 *	@param	Id	The SubProject key attribute of the instance generating the id.
	 */
	void deleteSubProjectByIdIdx( ICFKeyHash256 Id );

	/**
	 *	Internal use only.
	 *
	 *	@param	TenantId	The SubProject key attribute of the instance generating the id.
	 */
	void deleteSubProjectByTenantIdx( ICFKeyHash256 TenantId );

	/**
	 *	Internal use only.
	 *
	 *	@param	TopProjectId	The SubProject key attribute of the instance generating the id.
	 */
	void deleteSubProjectByTopProjectIdx( ICFKeyHash256 TopProjectId );

	/**
	 *	Internal use only.
	 *
	 *	@param	TopProjectId	The SubProject key attribute of the instance generating the id.
	 *
	 *	@param	Name	The SubProject key attribute of the instance generating the id.
	 */
	void deleteSubProjectByNameIdx(ICFKeyHash256 TopProjectId,
		String Name );
}
