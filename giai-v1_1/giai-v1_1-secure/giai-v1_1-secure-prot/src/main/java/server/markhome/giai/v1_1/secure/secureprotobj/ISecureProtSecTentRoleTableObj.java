// Description: Java 25 Protected Table Object interface for SecureProt.

/*
 *	com.tournamenthouse.mms.MovMemSys
 *
 *	Copyright (c) 2021-2027 Robert Pomedli rpomedli@tournamenthouse.com
 *	
 *	Tournamenthouse International Movement Memory System (MMS) 1.1
 *	
 *	This file and related directories are part of The Tournamenthouse International
 *	Movement Memory System, Version 1.1.
 *	
 *	This file and related directories consist of proprietary software copyright
 *	and owned by Robert Pomedli of Tournamenthouse.com headquartered in Orleans,
 *	Ontario, Canada, and produced in accordance with Canadian Legal requirements.
 *	
 *	All rights reserved. You may not possess, review, reference, or use this
 *	file or the subdirectories below unless authorized in writing by Robert Pomedli.
 *	
 *	Unless required by applicable law or agreed to in writing, software
 *	distributed under the License is distributed on an "AS IS" BASIS,
 *	WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied,
 *	unless required by the Canadian Legal System or international Treaties that
 *	Canada has signed on to.
 *	
 *	See the License for the specific language governing permissions and
 *	limitations under the License.
 *	
 *	This project incorporates and requires the giai-core 1.1 services from Mark
 *	Stephen Sobkow's projects:
 *	
 *		git clone git://github.com/msobkow/server.markhome.giai.giai-core.git
 *	
 *	Tournamenthouse International and Robert Pomedli are granted a Commercial Distribution
 *	License for giai-core by Mark Stephen Sobkow effective 2026-12-01T00:00:00Z as described
 *	by the sample license included with this project source, allowing them to distribute
 *	modified versions of the giai-core source code if they so require.
 *	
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

public interface ISecureProtSecTentRoleTableObj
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
	 *	Instantiate a new SecTentRole instance.
	 *
	 *	@return	A new instance.
	 */
	ISecureProtSecTentRoleObj newInstance();

	/**
	 *	Instantiate a new SecTentRole edition of the specified SecTentRole instance.
	 *
	 *	@return	A new edition.
	 */
	ISecureProtSecTentRoleEditObj newEditInstance( ISecureProtSecTentRoleObj orig );

	/**
	 *	Construct an appropriate subclass instance based on the specified class code.
	 *
	 *	@param	backingClassCode	The backing store class code used to identify the proposed instance class.
	 *
	 *	@return	ISecureProtSecTentRoleEditObj instance, which may be a subclass of a SecTentRole instance.
	 */
	ISecureProtSecTentRoleObj constructByClassCode( int backingClassCode );

	/**
	 *	Internal use only.
	 */
	ISecureProtSecTentRoleObj realiseSecTentRole( ISecureProtSecTentRoleObj Obj );

	/**
	 *	Internal use only.
	 */
	ISecureProtSecTentRoleObj createSecTentRole( ISecureProtSecTentRoleObj Obj );

	/**
	 *	Read a SecTentRole-derived instance by it's primary key.
	 *
	 *	@param	pkey	The primary key identifying the instance to read.
	 *
	 *	@return	The SecTentRole-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	ISecureProtSecTentRoleObj readSecTentRole( CFDbKeyHash384 pkey );

	/**
	 *	Read a SecTentRole-derived instance by it's primary key.
	 *
	 *	@param	pkey	The primary key identifying the instance to read.
	 *
	 *	@return	The SecTentRole-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	ISecureProtSecTentRoleObj readSecTentRole( CFDbKeyHash384 pkey,
		boolean forceRead );

	ISecureProtSecTentRoleObj readCachedSecTentRole( CFDbKeyHash384 pkey );

	public void reallyDeepDisposeSecTentRole( ISecureProtSecTentRoleObj obj );

	void deepDisposeSecTentRole( CFDbKeyHash384 pkey );

	/**
	 *	Internal use only.
	 */
	ISecureProtSecTentRoleObj lockSecTentRole( CFDbKeyHash384 pkey );

	/**
	 *	Return a sorted list of all the SecTentRole-derived instances in the database.
	 *
	 *	@return	List of ISecureProtSecTentRoleObj instance, sorted by their primary keys, which
	 *		may include an empty set.
	 */
	List<ISecureProtSecTentRoleObj> readAllSecTentRole();

	/**
	 *	Return a sorted map of all the SecTentRole-derived instances in the database.
	 *
	 *	@return	List of ISecureProtSecTentRoleObj instance, sorted by their primary keys, which
	 *		may include an empty set.
	 */
	List<ISecureProtSecTentRoleObj> readAllSecTentRole( boolean forceRead );

	List<ISecureProtSecTentRoleObj> readCachedAllSecTentRole();

	/**
	 *	Get the ISecureProtSecTentRoleObj instance for the primary key attributes.
	 *
	 *	@param	SecTentRoleId	The SecTentRole key attribute of the instance generating the id.
	 *
	 *	@return	ISecureProtSecTentRoleObj cached instance for the primary key, or
	 *		null if no such instance exists.
	 */
	ISecureProtSecTentRoleObj readSecTentRoleByIdIdx( ICFKeyHash384 SecTentRoleId );

	/**
	 *	Get the ISecureProtSecTentRoleObj instance for the primary key attributes.
	 *
	 *	@param	SecTentRoleId	The SecTentRole key attribute of the instance generating the id.
	 *
	 *	@return	ISecureProtSecTentRoleObj refreshed instance for the primary key, or
	 *		null if no such instance exists.
	 */
	ISecureProtSecTentRoleObj readSecTentRoleByIdIdx( ICFKeyHash384 SecTentRoleId,
		boolean forceRead );

	/**
	 *	Get the map of List<ISecureProtSecTentRoleObj> instances sorted by their primary keys for the duplicate TenantIdx key.
	 *
	 *	@param	TenantId	The SecTentRole key attribute of the instance generating the id.
	 *
	 *	@return	List of List<ISecureProtSecTentRoleObj> cached instances sorted by their primary keys for the duplicate TenantIdx key,
	 *		which may be an empty set.
	 */
	List<ISecureProtSecTentRoleObj> readSecTentRoleByTenantIdx( ICFKeyHash384 TenantId );

	/**
	 *	Get the map of List<ISecureProtSecTentRoleObj> instances sorted by their primary keys for the duplicate TenantIdx key.
	 *
	 *	@param	TenantId	The SecTentRole key attribute of the instance generating the id.
	 *
	 *	@return	List of List<ISecureProtSecTentRoleObj> cached instances sorted by their primary keys for the duplicate TenantIdx key,
	 *		which may be an empty set.
	 */
	List<ISecureProtSecTentRoleObj> readSecTentRoleByTenantIdx( ICFKeyHash384 TenantId,
		boolean forceRead );

	/**
	 *	Get the map of List<ISecureProtSecTentRoleObj> instances sorted by their primary keys for the duplicate NameIdx key.
	 *
	 *	@param	Name	The SecTentRole key attribute of the instance generating the id.
	 *
	 *	@return	List of List<ISecureProtSecTentRoleObj> cached instances sorted by their primary keys for the duplicate NameIdx key,
	 *		which may be an empty set.
	 */
	List<ISecureProtSecTentRoleObj> readSecTentRoleByNameIdx( String Name );

	/**
	 *	Get the map of List<ISecureProtSecTentRoleObj> instances sorted by their primary keys for the duplicate NameIdx key.
	 *
	 *	@param	Name	The SecTentRole key attribute of the instance generating the id.
	 *
	 *	@return	List of List<ISecureProtSecTentRoleObj> cached instances sorted by their primary keys for the duplicate NameIdx key,
	 *		which may be an empty set.
	 */
	List<ISecureProtSecTentRoleObj> readSecTentRoleByNameIdx( String Name,
		boolean forceRead );

	/**
	 *	Get the ISecureProtSecTentRoleObj instance for the unique UNameIdx key.
	 *
	 *	@param	TenantId	The SecTentRole key attribute of the instance generating the id.
	 *
	 *	@param	Name	The SecTentRole key attribute of the instance generating the id.
	 *
	 *	@return	ISecureProtSecTentRoleObj cached instance for the unique UNameIdx key, or
	 *		null if no such instance exists.
	 */
	ISecureProtSecTentRoleObj readSecTentRoleByUNameIdx(ICFKeyHash384 TenantId,
		String Name );

	/**
	 *	Get the ISecureProtSecTentRoleObj instance for the unique UNameIdx key.
	 *
	 *	@param	TenantId	The SecTentRole key attribute of the instance generating the id.
	 *
	 *	@param	Name	The SecTentRole key attribute of the instance generating the id.
	 *
	 *	@return	ISecureProtSecTentRoleObj refreshed instance for the unique UNameIdx key, or
	 *		null if no such instance exists.
	 */
	ISecureProtSecTentRoleObj readSecTentRoleByUNameIdx(ICFKeyHash384 TenantId,
		String Name,
		boolean forceRead );

	ISecureProtSecTentRoleObj readCachedSecTentRoleByIdIdx( ICFKeyHash384 SecTentRoleId );

	List<List<ISecureProtSecTentRoleObj>> readCachedSecTentRoleByTenantIdx( ICFKeyHash384 TenantId );

	List<List<ISecureProtSecTentRoleObj>> readCachedSecTentRoleByNameIdx( String Name );

	ISecureProtSecTentRoleObj readCachedSecTentRoleByUNameIdx( ICFKeyHash384 TenantId,
		String Name );

	void deepDisposeSecTentRoleByIdIdx( ICFKeyHash384 SecTentRoleId );

	void deepDisposeSecTentRoleByTenantIdx( ICFKeyHash384 TenantId );

	void deepDisposeSecTentRoleByNameIdx( String Name );

	void deepDisposeSecTentRoleByUNameIdx( ICFKeyHash384 TenantId,
		String Name );

	/**
	 *	Internal use only.
	 */
	ISecureProtSecTentRoleObj updateSecTentRole( ISecureProtSecTentRoleObj Obj );

	/**
	 *	Internal use only.
	 */
	void deleteSecTentRole( ISecureProtSecTentRoleObj Obj );

	/**
	 *	Internal use only.
	 *
	 *	@param	SecTentRoleId	The SecTentRole key attribute of the instance generating the id.
	 */
	void deleteSecTentRoleByIdIdx( ICFKeyHash384 SecTentRoleId );

	/**
	 *	Internal use only.
	 *
	 *	@param	TenantId	The SecTentRole key attribute of the instance generating the id.
	 */
	void deleteSecTentRoleByTenantIdx( ICFKeyHash384 TenantId );

	/**
	 *	Internal use only.
	 *
	 *	@param	Name	The SecTentRole key attribute of the instance generating the id.
	 */
	void deleteSecTentRoleByNameIdx( String Name );

	/**
	 *	Internal use only.
	 *
	 *	@param	TenantId	The SecTentRole key attribute of the instance generating the id.
	 *
	 *	@param	Name	The SecTentRole key attribute of the instance generating the id.
	 */
	void deleteSecTentRoleByUNameIdx(ICFKeyHash384 TenantId,
		String Name );
}
