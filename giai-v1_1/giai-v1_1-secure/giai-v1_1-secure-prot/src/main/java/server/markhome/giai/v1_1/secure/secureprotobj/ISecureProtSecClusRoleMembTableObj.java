// Description: Java 25 Protected Table Object interface for SecureProt.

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

package server.markhome.giai.v1_1.secure.secureprotobj;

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
import server.markhome.giai.v1_1.secure.securepub.*;
import server.markhome.giai.v1_1.secure.secureprot.*;
import server.markhome.giai.v1_1.secure.securepubobj.*;
import server.markhome.giai.v1_1.internet.internetpubobj.*;
import server.markhome.giai.v1_1.secure.securepubobj.*;

public interface ISecureProtSecClusRoleMembTableObj
{
	public ISecureProtSchemaObj getSchema();
	public void setSchema( ISecureProtSchemaObj value );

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
	 *	Instantiate a new SecClusRoleMemb instance.
	 *
	 *	@return	A new instance.
	 */
	ISecureProtSecClusRoleMembObj newInstance();

	/**
	 *	Instantiate a new SecClusRoleMemb edition of the specified SecClusRoleMemb instance.
	 *
	 *	@return	A new edition.
	 */
	ISecureProtSecClusRoleMembEditObj newEditInstance( ISecureProtSecClusRoleMembObj orig );

	/**
	 *	Construct an appropriate subclass instance based on the specified class code.
	 *
	 *	@param	backingClassCode	The backing store class code used to identify the proposed instance class.
	 *
	 *	@return	ISecureProtSecClusRoleMembEditObj instance, which may be a subclass of a SecClusRoleMemb instance.
	 */
	ISecureProtSecClusRoleMembObj constructByClassCode( int backingClassCode );

	/**
	 *	Internal use only.
	 */
	ISecureProtSecClusRoleMembObj realiseSecClusRoleMemb( ISecureProtSecClusRoleMembObj Obj );

	/**
	 *	Internal use only.
	 */
	ISecureProtSecClusRoleMembObj createSecClusRoleMemb( ISecureProtSecClusRoleMembObj Obj );

	/**
	 *	Read a SecClusRoleMemb-derived instance by it's primary key.
	 *
	 *	@param	pkey	The primary key identifying the instance to read.
	 *
	 *	@return	The SecClusRoleMemb-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	ISecureProtSecClusRoleMembObj readSecClusRoleMemb( ISecureProtSecClusRoleMembPKey pkey );

	/**
	 *	Read a SecClusRoleMemb-derived instance by it's primary key.
	 *
	 *	@param	pkey	The primary key identifying the instance to read.
	 *
	 *	@return	The SecClusRoleMemb-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	ISecureProtSecClusRoleMembObj readSecClusRoleMemb( ISecureProtSecClusRoleMembPKey pkey,
		boolean forceRead );

	/**
	 *	Read a SecClusRoleMemb-derived instance by it's primary key.
	 *
	 *	@return	The SecClusRoleMemb-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	ISecureProtSecClusRoleMembObj readSecClusRoleMemb( ICFKeyHash256 SecClusRoleId,
		String LoginId );

	/**
	 *	Read a SecClusRoleMemb-derived instance by it's primary key.
	 *
	 *	@return	The SecClusRoleMemb-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	ISecureProtSecClusRoleMembObj readSecClusRoleMemb( ICFKeyHash256 SecClusRoleId,
		String LoginId,
		boolean forceRead );

	ISecureProtSecClusRoleMembObj readCachedSecClusRoleMemb( ISecureProtSecClusRoleMembPKey pkey );

	public void reallyDeepDisposeSecClusRoleMemb( ISecureProtSecClusRoleMembObj obj );

	void deepDisposeSecClusRoleMemb( ISecureProtSecClusRoleMembPKey pkey );

	/**
	 *	Internal use only.
	 */
	ISecureProtSecClusRoleMembObj lockSecClusRoleMemb( ISecureProtSecClusRoleMembPKey pkey );

	/**
	 *	Return a sorted list of all the SecClusRoleMemb-derived instances in the database.
	 *
	 *	@return	List of ISecureProtSecClusRoleMembObj instance, sorted by their primary keys, which
	 *		may include an empty set.
	 */
	List<ISecureProtSecClusRoleMembObj> readAllSecClusRoleMemb();

	/**
	 *	Return a sorted map of all the SecClusRoleMemb-derived instances in the database.
	 *
	 *	@return	List of ISecureProtSecClusRoleMembObj instance, sorted by their primary keys, which
	 *		may include an empty set.
	 */
	List<ISecureProtSecClusRoleMembObj> readAllSecClusRoleMemb( boolean forceRead );

	List<ISecureProtSecClusRoleMembObj> readCachedAllSecClusRoleMemb();

	/**
	 *	Get the ISecureProtSecClusRoleMembObj instance for the primary key attributes.
	 *
	 *	@param	SecClusRoleId	The SecClusRoleMemb key attribute of the instance generating the id.
	 *
	 *	@param	LoginId	The SecClusRoleMemb key attribute of the instance generating the id.
	 *
	 *	@return	ISecureProtSecClusRoleMembObj cached instance for the primary key, or
	 *		null if no such instance exists.
	 */
	ISecureProtSecClusRoleMembObj readSecClusRoleMembByIdIdx( ICFKeyHash256 SecClusRoleId,
		String LoginId );

	/**
	 *	Get the ISecureProtSecClusRoleMembObj instance for the primary key attributes.
	 *
	 *	@param	SecClusRoleId	The SecClusRoleMemb key attribute of the instance generating the id.
	 *
	 *	@param	LoginId	The SecClusRoleMemb key attribute of the instance generating the id.
	 *
	 *	@return	ISecureProtSecClusRoleMembObj refreshed instance for the primary key, or
	 *		null if no such instance exists.
	 */
	ISecureProtSecClusRoleMembObj readSecClusRoleMembByIdIdx( ICFKeyHash256 SecClusRoleId,
		String LoginId,
		boolean forceRead );

	/**
	 *	Get the map of List<ISecureProtSecClusRoleMembObj> instances sorted by their primary keys for the duplicate ClusRoleIdx key.
	 *
	 *	@param	SecClusRoleId	The SecClusRoleMemb key attribute of the instance generating the id.
	 *
	 *	@return	List of List<ISecureProtSecClusRoleMembObj> cached instances sorted by their primary keys for the duplicate ClusRoleIdx key,
	 *		which may be an empty set.
	 */
	List<ISecureProtSecClusRoleMembObj> readSecClusRoleMembByClusRoleIdx( ICFKeyHash256 SecClusRoleId );

	/**
	 *	Get the map of List<ISecureProtSecClusRoleMembObj> instances sorted by their primary keys for the duplicate ClusRoleIdx key.
	 *
	 *	@param	SecClusRoleId	The SecClusRoleMemb key attribute of the instance generating the id.
	 *
	 *	@return	List of List<ISecureProtSecClusRoleMembObj> cached instances sorted by their primary keys for the duplicate ClusRoleIdx key,
	 *		which may be an empty set.
	 */
	List<ISecureProtSecClusRoleMembObj> readSecClusRoleMembByClusRoleIdx( ICFKeyHash256 SecClusRoleId,
		boolean forceRead );

	/**
	 *	Get the map of List<ISecureProtSecClusRoleMembObj> instances sorted by their primary keys for the duplicate LoginIdx key.
	 *
	 *	@param	LoginId	The SecClusRoleMemb key attribute of the instance generating the id.
	 *
	 *	@return	List of List<ISecureProtSecClusRoleMembObj> cached instances sorted by their primary keys for the duplicate LoginIdx key,
	 *		which may be an empty set.
	 */
	List<ISecureProtSecClusRoleMembObj> readSecClusRoleMembByLoginIdx( String LoginId );

	/**
	 *	Get the map of List<ISecureProtSecClusRoleMembObj> instances sorted by their primary keys for the duplicate LoginIdx key.
	 *
	 *	@param	LoginId	The SecClusRoleMemb key attribute of the instance generating the id.
	 *
	 *	@return	List of List<ISecureProtSecClusRoleMembObj> cached instances sorted by their primary keys for the duplicate LoginIdx key,
	 *		which may be an empty set.
	 */
	List<ISecureProtSecClusRoleMembObj> readSecClusRoleMembByLoginIdx( String LoginId,
		boolean forceRead );

	ISecureProtSecClusRoleMembObj readCachedSecClusRoleMembByIdIdx( ICFKeyHash256 SecClusRoleId,
		String LoginId );

	List<List<ISecureProtSecClusRoleMembObj>> readCachedSecClusRoleMembByClusRoleIdx( ICFKeyHash256 SecClusRoleId );

	List<List<ISecureProtSecClusRoleMembObj>> readCachedSecClusRoleMembByLoginIdx( String LoginId );

	void deepDisposeSecClusRoleMembByIdIdx( ICFKeyHash256 SecClusRoleId,
		String LoginId );

	void deepDisposeSecClusRoleMembByClusRoleIdx( ICFKeyHash256 SecClusRoleId );

	void deepDisposeSecClusRoleMembByLoginIdx( String LoginId );

	/**
	 *	Internal use only.
	 */
	ISecureProtSecClusRoleMembObj updateSecClusRoleMemb( ISecureProtSecClusRoleMembObj Obj );

	/**
	 *	Internal use only.
	 */
	void deleteSecClusRoleMemb( ISecureProtSecClusRoleMembObj Obj );

	/**
	 *	Internal use only.
	 *
	 *	@param	SecClusRoleId	The SecClusRoleMemb key attribute of the instance generating the id.
	 *
	 *	@param	LoginId	The SecClusRoleMemb key attribute of the instance generating the id.
	 */
	void deleteSecClusRoleMembByIdIdx( ICFKeyHash256 SecClusRoleId,
		String LoginId );

	/**
	 *	Internal use only.
	 *
	 *	@param	SecClusRoleId	The SecClusRoleMemb key attribute of the instance generating the id.
	 */
	void deleteSecClusRoleMembByClusRoleIdx( ICFKeyHash256 SecClusRoleId );

	/**
	 *	Internal use only.
	 *
	 *	@param	LoginId	The SecClusRoleMemb key attribute of the instance generating the id.
	 */
	void deleteSecClusRoleMembByLoginIdx( String LoginId );
}
