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

public interface ISecureProtSecTentGrpMembTableObj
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
	 *	Instantiate a new SecTentGrpMemb instance.
	 *
	 *	@return	A new instance.
	 */
	ISecureProtSecTentGrpMembObj newInstance();

	/**
	 *	Instantiate a new SecTentGrpMemb edition of the specified SecTentGrpMemb instance.
	 *
	 *	@return	A new edition.
	 */
	ISecureProtSecTentGrpMembEditObj newEditInstance( ISecureProtSecTentGrpMembObj orig );

	/**
	 *	Construct an appropriate subclass instance based on the specified class code.
	 *
	 *	@param	backingClassCode	The backing store class code used to identify the proposed instance class.
	 *
	 *	@return	ISecureProtSecTentGrpMembEditObj instance, which may be a subclass of a SecTentGrpMemb instance.
	 */
	ISecureProtSecTentGrpMembObj constructByClassCode( int backingClassCode );

	/**
	 *	Internal use only.
	 */
	ISecureProtSecTentGrpMembObj realiseSecTentGrpMemb( ISecureProtSecTentGrpMembObj Obj );

	/**
	 *	Internal use only.
	 */
	ISecureProtSecTentGrpMembObj createSecTentGrpMemb( ISecureProtSecTentGrpMembObj Obj );

	/**
	 *	Read a SecTentGrpMemb-derived instance by it's primary key.
	 *
	 *	@param	pkey	The primary key identifying the instance to read.
	 *
	 *	@return	The SecTentGrpMemb-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	ISecureProtSecTentGrpMembObj readSecTentGrpMemb( ISecureProtSecTentGrpMembPKey pkey );

	/**
	 *	Read a SecTentGrpMemb-derived instance by it's primary key.
	 *
	 *	@param	pkey	The primary key identifying the instance to read.
	 *
	 *	@return	The SecTentGrpMemb-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	ISecureProtSecTentGrpMembObj readSecTentGrpMemb( ISecureProtSecTentGrpMembPKey pkey,
		boolean forceRead );

	/**
	 *	Read a SecTentGrpMemb-derived instance by it's primary key.
	 *
	 *	@return	The SecTentGrpMemb-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	ISecureProtSecTentGrpMembObj readSecTentGrpMemb( ICFKeyHash256 SecTentGrpId,
		String LoginId );

	/**
	 *	Read a SecTentGrpMemb-derived instance by it's primary key.
	 *
	 *	@return	The SecTentGrpMemb-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	ISecureProtSecTentGrpMembObj readSecTentGrpMemb( ICFKeyHash256 SecTentGrpId,
		String LoginId,
		boolean forceRead );

	ISecureProtSecTentGrpMembObj readCachedSecTentGrpMemb( ISecureProtSecTentGrpMembPKey pkey );

	public void reallyDeepDisposeSecTentGrpMemb( ISecureProtSecTentGrpMembObj obj );

	void deepDisposeSecTentGrpMemb( ISecureProtSecTentGrpMembPKey pkey );

	/**
	 *	Internal use only.
	 */
	ISecureProtSecTentGrpMembObj lockSecTentGrpMemb( ISecureProtSecTentGrpMembPKey pkey );

	/**
	 *	Return a sorted list of all the SecTentGrpMemb-derived instances in the database.
	 *
	 *	@return	List of ISecureProtSecTentGrpMembObj instance, sorted by their primary keys, which
	 *		may include an empty set.
	 */
	List<ISecureProtSecTentGrpMembObj> readAllSecTentGrpMemb();

	/**
	 *	Return a sorted map of all the SecTentGrpMemb-derived instances in the database.
	 *
	 *	@return	List of ISecureProtSecTentGrpMembObj instance, sorted by their primary keys, which
	 *		may include an empty set.
	 */
	List<ISecureProtSecTentGrpMembObj> readAllSecTentGrpMemb( boolean forceRead );

	List<ISecureProtSecTentGrpMembObj> readCachedAllSecTentGrpMemb();

	/**
	 *	Get the ISecureProtSecTentGrpMembObj instance for the primary key attributes.
	 *
	 *	@param	SecTentGrpId	The SecTentGrpMemb key attribute of the instance generating the id.
	 *
	 *	@param	LoginId	The SecTentGrpMemb key attribute of the instance generating the id.
	 *
	 *	@return	ISecureProtSecTentGrpMembObj cached instance for the primary key, or
	 *		null if no such instance exists.
	 */
	ISecureProtSecTentGrpMembObj readSecTentGrpMembByIdIdx( ICFKeyHash256 SecTentGrpId,
		String LoginId );

	/**
	 *	Get the ISecureProtSecTentGrpMembObj instance for the primary key attributes.
	 *
	 *	@param	SecTentGrpId	The SecTentGrpMemb key attribute of the instance generating the id.
	 *
	 *	@param	LoginId	The SecTentGrpMemb key attribute of the instance generating the id.
	 *
	 *	@return	ISecureProtSecTentGrpMembObj refreshed instance for the primary key, or
	 *		null if no such instance exists.
	 */
	ISecureProtSecTentGrpMembObj readSecTentGrpMembByIdIdx( ICFKeyHash256 SecTentGrpId,
		String LoginId,
		boolean forceRead );

	/**
	 *	Get the map of List<ISecureProtSecTentGrpMembObj> instances sorted by their primary keys for the duplicate TentGrpIdx key.
	 *
	 *	@param	SecTentGrpId	The SecTentGrpMemb key attribute of the instance generating the id.
	 *
	 *	@return	List of List<ISecureProtSecTentGrpMembObj> cached instances sorted by their primary keys for the duplicate TentGrpIdx key,
	 *		which may be an empty set.
	 */
	List<ISecureProtSecTentGrpMembObj> readSecTentGrpMembByTentGrpIdx( ICFKeyHash256 SecTentGrpId );

	/**
	 *	Get the map of List<ISecureProtSecTentGrpMembObj> instances sorted by their primary keys for the duplicate TentGrpIdx key.
	 *
	 *	@param	SecTentGrpId	The SecTentGrpMemb key attribute of the instance generating the id.
	 *
	 *	@return	List of List<ISecureProtSecTentGrpMembObj> cached instances sorted by their primary keys for the duplicate TentGrpIdx key,
	 *		which may be an empty set.
	 */
	List<ISecureProtSecTentGrpMembObj> readSecTentGrpMembByTentGrpIdx( ICFKeyHash256 SecTentGrpId,
		boolean forceRead );

	/**
	 *	Get the map of List<ISecureProtSecTentGrpMembObj> instances sorted by their primary keys for the duplicate UserIdx key.
	 *
	 *	@param	LoginId	The SecTentGrpMemb key attribute of the instance generating the id.
	 *
	 *	@return	List of List<ISecureProtSecTentGrpMembObj> cached instances sorted by their primary keys for the duplicate UserIdx key,
	 *		which may be an empty set.
	 */
	List<ISecureProtSecTentGrpMembObj> readSecTentGrpMembByUserIdx( String LoginId );

	/**
	 *	Get the map of List<ISecureProtSecTentGrpMembObj> instances sorted by their primary keys for the duplicate UserIdx key.
	 *
	 *	@param	LoginId	The SecTentGrpMemb key attribute of the instance generating the id.
	 *
	 *	@return	List of List<ISecureProtSecTentGrpMembObj> cached instances sorted by their primary keys for the duplicate UserIdx key,
	 *		which may be an empty set.
	 */
	List<ISecureProtSecTentGrpMembObj> readSecTentGrpMembByUserIdx( String LoginId,
		boolean forceRead );

	ISecureProtSecTentGrpMembObj readCachedSecTentGrpMembByIdIdx( ICFKeyHash256 SecTentGrpId,
		String LoginId );

	List<List<ISecureProtSecTentGrpMembObj>> readCachedSecTentGrpMembByTentGrpIdx( ICFKeyHash256 SecTentGrpId );

	List<List<ISecureProtSecTentGrpMembObj>> readCachedSecTentGrpMembByUserIdx( String LoginId );

	void deepDisposeSecTentGrpMembByIdIdx( ICFKeyHash256 SecTentGrpId,
		String LoginId );

	void deepDisposeSecTentGrpMembByTentGrpIdx( ICFKeyHash256 SecTentGrpId );

	void deepDisposeSecTentGrpMembByUserIdx( String LoginId );

	/**
	 *	Internal use only.
	 */
	ISecureProtSecTentGrpMembObj updateSecTentGrpMemb( ISecureProtSecTentGrpMembObj Obj );

	/**
	 *	Internal use only.
	 */
	void deleteSecTentGrpMemb( ISecureProtSecTentGrpMembObj Obj );

	/**
	 *	Internal use only.
	 *
	 *	@param	SecTentGrpId	The SecTentGrpMemb key attribute of the instance generating the id.
	 *
	 *	@param	LoginId	The SecTentGrpMemb key attribute of the instance generating the id.
	 */
	void deleteSecTentGrpMembByIdIdx( ICFKeyHash256 SecTentGrpId,
		String LoginId );

	/**
	 *	Internal use only.
	 *
	 *	@param	SecTentGrpId	The SecTentGrpMemb key attribute of the instance generating the id.
	 */
	void deleteSecTentGrpMembByTentGrpIdx( ICFKeyHash256 SecTentGrpId );

	/**
	 *	Internal use only.
	 *
	 *	@param	LoginId	The SecTentGrpMemb key attribute of the instance generating the id.
	 */
	void deleteSecTentGrpMembByUserIdx( String LoginId );
}
