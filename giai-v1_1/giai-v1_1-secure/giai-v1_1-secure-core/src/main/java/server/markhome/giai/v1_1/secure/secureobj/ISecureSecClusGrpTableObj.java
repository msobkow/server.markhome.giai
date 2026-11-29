// Description: Java 25 Table Object interface for Secure.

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

package server.markhome.giai.v1_1.secure.secureobj;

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
import server.markhome.giai.v1_1.secure.secure.*;
import server.markhome.giai.v1_1.secure.securepubobj.*;
import server.markhome.giai.v1_1.internet.internetpubobj.*;
import server.markhome.giai.v1_1.secure.securepubobj.*;
import server.markhome.giai.v1_1.secure.secureprotobj.*;

public interface ISecureSecClusGrpTableObj
{
	public ISecureSchemaObj getSchema();
	public void setSchema( ISecureSchemaObj value );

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
	 *	Instantiate a new SecClusGrp instance.
	 *
	 *	@return	A new instance.
	 */
	ISecureSecClusGrpObj newInstance();

	/**
	 *	Instantiate a new SecClusGrp edition of the specified SecClusGrp instance.
	 *
	 *	@return	A new edition.
	 */
	ISecureSecClusGrpEditObj newEditInstance( ISecureSecClusGrpObj orig );

	/**
	 *	Construct an appropriate subclass instance based on the specified class code.
	 *
	 *	@param	backingClassCode	The backing store class code used to identify the proposed instance class.
	 *
	 *	@return	ISecureSecClusGrpObj instance, which may be a subclass of a SecClusGrp instance.
	 */
	ISecureSecClusGrpObj constructByClassCode( int backingClassCode );

	/**
	 *	Internal use only.
	 */
	ISecureSecClusGrpObj realiseSecClusGrp( ISecureSecClusGrpObj Obj );

	/**
	 *	Internal use only.
	 */
	ISecureSecClusGrpObj createSecClusGrp( ISecureSecClusGrpObj Obj );

	/**
	 *	Read a SecClusGrp-derived instance by it's primary key.
	 *
	 *	@param	pkey	The primary key identifying the instance to read.
	 *
	 *	@return	The SecClusGrp-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	ISecureSecClusGrpObj readSecClusGrp( $implCommaIJavaOptAtomType$ pkey );

	/**
	 *	Read a SecClusGrp-derived instance by it's primary key.
	 *
	 *	@param	pkey	The primary key identifying the instance to read.
	 *
	 *	@return	The SecClusGrp-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	ISecureSecClusGrpObj readSecClusGrp( $implCommaIJavaOptAtomType$ pkey,
		boolean forceRead );

	ISecureSecClusGrpObj readCachedSecClusGrp( $implCommaIJavaOptAtomType$ pkey );

	public void reallyDeepDisposeSecClusGrp( ISecureSecClusGrpObj obj );

	void deepDisposeSecClusGrp( $implCommaIJavaOptAtomType$ pkey );

	/**
	 *	Internal use only.
	 */
	ISecureSecClusGrpObj lockSecClusGrp( $implCommaIJavaOptAtomType$ pkey );

	/**
	 *	Return a sorted list of all the SecClusGrp-derived instances in the database.
	 *
	 *	@return	List of ISecureSecClusGrpObj instance, sorted by their primary keys, which
	 *		may include an empty set.
	 */
	List<ISecureSecClusGrpObj> readAllSecClusGrp();

	/**
	 *	Return a sorted map of all the SecClusGrp-derived instances in the database.
	 *
	 *	@return	List of ISecureSecClusGrpObj instance, sorted by their primary keys, which
	 *		may include an empty set.
	 */
	List<ISecureSecClusGrpObj> readAllSecClusGrp( boolean forceRead );

	List<ISecureSecClusGrpObj> readCachedAllSecClusGrp();

	/**
	 *	Get the SecureSecClusGrpObj instance for the primary key attributes.
	 *
	 *	@param	SecClusGrpId	The SecClusGrp key attribute of the instance generating the id.
	 *
	 *	@return	SecureSecClusGrpObj cached instance for the primary key, or
	 *		null if no such instance exists.
	 */
	ISecureSecClusGrpObj readSecClusGrpByIdIdx( ICFKeyHash256 SecClusGrpId );

	/**
	 *	Get the SecureSecClusGrpObj instance for the primary key attributes.
	 *
	 *	@param	SecClusGrpId	The SecClusGrp key attribute of the instance generating the id.
	 *
	 *	@return	SecureSecClusGrpObj refreshed instance for the primary key, or
	 *		null if no such instance exists.
	 */
	ISecureSecClusGrpObj readSecClusGrpByIdIdx( ICFKeyHash256 SecClusGrpId,
		boolean forceRead );

	/**
	 *	Get the map of SecureSecClusGrpObj instances sorted by their primary keys for the duplicate ClusterIdx key.
	 *
	 *	@param	ClusterId	The SecClusGrp key attribute of the instance generating the id.
	 *
	 *	@return	List of SecureSecClusGrpObj cached instances sorted by their primary keys for the duplicate ClusterIdx key,
	 *		which may be an empty set.
	 */
	List<ISecureSecClusGrpObj> readSecClusGrpByClusterIdx( ICFKeyHash256 ClusterId );

	/**
	 *	Get the map of SecureSecClusGrpObj instances sorted by their primary keys for the duplicate ClusterIdx key.
	 *
	 *	@param	ClusterId	The SecClusGrp key attribute of the instance generating the id.
	 *
	 *	@return	List of SecureSecClusGrpObj cached instances sorted by their primary keys for the duplicate ClusterIdx key,
	 *		which may be an empty set.
	 */
	List<ISecureSecClusGrpObj> readSecClusGrpByClusterIdx( ICFKeyHash256 ClusterId,
		boolean forceRead );

	/**
	 *	Get the map of SecureSecClusGrpObj instances sorted by their primary keys for the duplicate NameIdx key.
	 *
	 *	@param	Name	The SecClusGrp key attribute of the instance generating the id.
	 *
	 *	@return	List of SecureSecClusGrpObj cached instances sorted by their primary keys for the duplicate NameIdx key,
	 *		which may be an empty set.
	 */
	List<ISecureSecClusGrpObj> readSecClusGrpByNameIdx( String Name );

	/**
	 *	Get the map of SecureSecClusGrpObj instances sorted by their primary keys for the duplicate NameIdx key.
	 *
	 *	@param	Name	The SecClusGrp key attribute of the instance generating the id.
	 *
	 *	@return	List of SecureSecClusGrpObj cached instances sorted by their primary keys for the duplicate NameIdx key,
	 *		which may be an empty set.
	 */
	List<ISecureSecClusGrpObj> readSecClusGrpByNameIdx( String Name,
		boolean forceRead );

	/**
	 *	Get the SecureSecClusGrpObj instance for the unique UNameIdx key.
	 *
	 *	@param	ClusterId	The SecClusGrp key attribute of the instance generating the id.
	 *
	 *	@param	Name	The SecClusGrp key attribute of the instance generating the id.
	 *
	 *	@return	SecureSecClusGrpObj cached instance for the unique UNameIdx key, or
	 *		null if no such instance exists.
	 */
	ISecureSecClusGrpObj readSecClusGrpByUNameIdx(ICFKeyHash256 ClusterId,
		String Name );

	/**
	 *	Get the SecureSecClusGrpObj instance for the unique UNameIdx key.
	 *
	 *	@param	ClusterId	The SecClusGrp key attribute of the instance generating the id.
	 *
	 *	@param	Name	The SecClusGrp key attribute of the instance generating the id.
	 *
	 *	@return	SecureSecClusGrpObj refreshed instance for the unique UNameIdx key, or
	 *		null if no such instance exists.
	 */
	ISecureSecClusGrpObj readSecClusGrpByUNameIdx(ICFKeyHash256 ClusterId,
		String Name,
		boolean forceRead );

	ISecureSecClusGrpObj readCachedSecClusGrpByIdIdx( ICFKeyHash256 SecClusGrpId );

	List<ISecureSecClusGrpObj> readCachedSecClusGrpByClusterIdx( ICFKeyHash256 ClusterId );

	List<ISecureSecClusGrpObj> readCachedSecClusGrpByNameIdx( String Name );

	ISecureSecClusGrpObj readCachedSecClusGrpByUNameIdx( ICFKeyHash256 ClusterId,
		String Name );

	void deepDisposeSecClusGrpByIdIdx( ICFKeyHash256 SecClusGrpId );

	void deepDisposeSecClusGrpByClusterIdx( ICFKeyHash256 ClusterId );

	void deepDisposeSecClusGrpByNameIdx( String Name );

	void deepDisposeSecClusGrpByUNameIdx( ICFKeyHash256 ClusterId,
		String Name );

	/**
	 *	Internal use only.
	 */
	ISecureSecClusGrpObj updateSecClusGrp( ISecureSecClusGrpObj Obj );

	/**
	 *	Internal use only.
	 */
	void deleteSecClusGrp( ISecureSecClusGrpObj Obj );

	/**
	 *	Internal use only.
	 *
	 *	@param	SecClusGrpId	The SecClusGrp key attribute of the instance generating the id.
	 */
	void deleteSecClusGrpByIdIdx( ICFKeyHash256 SecClusGrpId );

	/**
	 *	Internal use only.
	 *
	 *	@param	ClusterId	The SecClusGrp key attribute of the instance generating the id.
	 */
	void deleteSecClusGrpByClusterIdx( ICFKeyHash256 ClusterId );

	/**
	 *	Internal use only.
	 *
	 *	@param	Name	The SecClusGrp key attribute of the instance generating the id.
	 */
	void deleteSecClusGrpByNameIdx( String Name );

	/**
	 *	Internal use only.
	 *
	 *	@param	ClusterId	The SecClusGrp key attribute of the instance generating the id.
	 *
	 *	@param	Name	The SecClusGrp key attribute of the instance generating the id.
	 */
	void deleteSecClusGrpByUNameIdx(ICFKeyHash256 ClusterId,
		String Name );
}
