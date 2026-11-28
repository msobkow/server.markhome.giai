// Description: Java 25 Public Table Object interface for SecurePub.

/*
 *	server.markhome.giai.Secure
 *
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow
 *	
 *	Guided Intelligence Architecture Implementation 1.1 Secure - Security Services
 *	
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow mark.sobkow@gmail.com
 *	
 *	These files are part of Guided Intelligence Architecture Implementation Security Services.
 *	
 *	Licensed under the Apache License, Version 2.0 (the "License"); you may not use this
 *	file except in compliance with the License.  You may obtain a copy of the License at
 *	
 *	http://www.apache.org/licenses/LICENSE-2.0
 *	
 *	Yorkton Code Fractal Security Services is distributed in the hope that it will be useful,
 *	but WITHOUT ANY WARRANTY; without even the implied warranty of MERCHANTABILITY
 *	or FITNESS FOR A PARTICULAR PURPOSE express or implied unless required by
 *	Canadian Software Standards or International Law or Treaties.
 *	
 *	See the License for the specific language governing permissions and limitations under
 *	the License.
 *	
 */

package server.markhome.giai.v1_1.secure.securepubobj;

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

public interface ISecurePubTenantTableObj
{
	public ISecurePubSchemaObj getSchema();
	public void setSchema( ISecurePubSchemaObj value );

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
	 *	Instantiate a new Tenant instance.
	 *
	 *	@return	A new instance.
	 */
	ISecurePubTenantObj newInstance();

	/**
	 *	Instantiate a new Tenant edition of the specified Tenant instance.
	 *
	 *	@return	A new edition.
	 */
	ISecurePubTenantEditObj newEditInstance( ISecurePubTenantObj orig );

	/**
	 *	Construct an appropriate subclass instance based on the specified class code.
	 *
	 *	@param	backingClassCode	The backing store class code used to identify the proposed instance class.
	 *
	 *	@return	ISecurePubTenantObj instance, which may be a subclass of a Tenant instance.
	 */
	ISecurePubTenantObj constructByClassCode( int backingClassCode );

	/**
	 *	Internal use only.
	 */
	ISecurePubTenantObj realiseTenant( ISecurePubTenantObj Obj );

	/**
	 *	Internal use only.
	 */
	ISecurePubTenantObj createTenant( ISecurePubTenantObj Obj );

	/**
	 *	Read a Tenant-derived instance by it's primary key.
	 *
	 *	@param	pkey	The primary key identifying the instance to read.
	 *
	 *	@return	The Tenant-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	ISecurePubTenantObj readTenant( ICFKeyHash256 pkey );

	/**
	 *	Read a Tenant-derived instance by it's primary key.
	 *
	 *	@param	pkey	The primary key identifying the instance to read.
	 *
	 *	@return	The Tenant-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	ISecurePubTenantObj readTenant( ICFKeyHash256 pkey,
		boolean forceRead );

	ISecurePubTenantObj readCachedTenant( ICFKeyHash256 pkey );

	public void reallyDeepDisposeTenant( ISecurePubTenantObj obj );

	void deepDisposeTenant( ICFKeyHash256 pkey );

	/**
	 *	Internal use only.
	 */
	ISecurePubTenantObj lockTenant( ICFKeyHash256 pkey );

	/**
	 *	Return a sorted list of all the Tenant-derived instances in the database.
	 *
	 *	@return	List of ISecurePubTenantObj instance, sorted by their primary keys, which
	 *		may include an empty set.
	 */
	List<ISecurePubTenantObj> readAllTenant();

	/**
	 *	Return a sorted map of all the Tenant-derived instances in the database.
	 *
	 *	@return	List of ISecurePubTenantObj instance, sorted by their primary keys, which
	 *		may include an empty set.
	 */
	List<ISecurePubTenantObj> readAllTenant( boolean forceRead );

	List<ISecurePubTenantObj> readCachedAllTenant();

	/**
	 *	Get the SecurePubTenantObj instance for the primary key attributes.
	 *
	 *	@param	Id	The Tenant key attribute of the instance generating the id.
	 *
	 *	@return	SecurePubTenantObj cached instance for the primary key, or
	 *		null if no such instance exists.
	 */
	ISecurePubTenantObj readTenantByIdIdx( CFDbKeyHash256 Id );

	/**
	 *	Get the SecurePubTenantObj instance for the primary key attributes.
	 *
	 *	@param	Id	The Tenant key attribute of the instance generating the id.
	 *
	 *	@return	SecurePubTenantObj refreshed instance for the primary key, or
	 *		null if no such instance exists.
	 */
	ISecurePubTenantObj readTenantByIdIdx( CFDbKeyHash256 Id,
		boolean forceRead );

	/**
	 *	Get the map of SecurePubTenantObj instances sorted by their primary keys for the duplicate ClusterIdx key.
	 *
	 *	@param	ClusterId	The Tenant key attribute of the instance generating the id.
	 *
	 *	@return	List of SecurePubTenantObj cached instances sorted by their primary keys for the duplicate ClusterIdx key,
	 *		which may be an empty set.
	 */
	List<ISecurePubTenantObj> readTenantByClusterIdx( CFDbKeyHash256 ClusterId );

	/**
	 *	Get the map of SecurePubTenantObj instances sorted by their primary keys for the duplicate ClusterIdx key.
	 *
	 *	@param	ClusterId	The Tenant key attribute of the instance generating the id.
	 *
	 *	@return	List of SecurePubTenantObj cached instances sorted by their primary keys for the duplicate ClusterIdx key,
	 *		which may be an empty set.
	 */
	List<ISecurePubTenantObj> readTenantByClusterIdx( CFDbKeyHash256 ClusterId,
		boolean forceRead );

	/**
	 *	Get the SecurePubTenantObj instance for the unique UNameIdx key.
	 *
	 *	@param	ClusterId	The Tenant key attribute of the instance generating the id.
	 *
	 *	@param	TenantName	The Tenant key attribute of the instance generating the id.
	 *
	 *	@return	SecurePubTenantObj cached instance for the unique UNameIdx key, or
	 *		null if no such instance exists.
	 */
	ISecurePubTenantObj readTenantByUNameIdx(CFDbKeyHash256 ClusterId,
		String TenantName );

	/**
	 *	Get the SecurePubTenantObj instance for the unique UNameIdx key.
	 *
	 *	@param	ClusterId	The Tenant key attribute of the instance generating the id.
	 *
	 *	@param	TenantName	The Tenant key attribute of the instance generating the id.
	 *
	 *	@return	SecurePubTenantObj refreshed instance for the unique UNameIdx key, or
	 *		null if no such instance exists.
	 */
	ISecurePubTenantObj readTenantByUNameIdx(CFDbKeyHash256 ClusterId,
		String TenantName,
		boolean forceRead );

	ISecurePubTenantObj readCachedTenantByIdIdx( CFDbKeyHash256 Id );

	List<ISecurePubTenantObj> readCachedTenantByClusterIdx( CFDbKeyHash256 ClusterId );

	ISecurePubTenantObj readCachedTenantByUNameIdx( CFDbKeyHash256 ClusterId,
		String TenantName );

	void deepDisposeTenantByIdIdx( CFDbKeyHash256 Id );

	void deepDisposeTenantByClusterIdx( CFDbKeyHash256 ClusterId );

	void deepDisposeTenantByUNameIdx( CFDbKeyHash256 ClusterId,
		String TenantName );

	/**
	 *	Internal use only.
	 */
	ISecurePubTenantObj updateTenant( ISecurePubTenantObj Obj );

	/**
	 *	Internal use only.
	 */
	void deleteTenant( ISecurePubTenantObj Obj );

	/**
	 *	Internal use only.
	 *
	 *	@param	Id	The Tenant key attribute of the instance generating the id.
	 */
	void deleteTenantByIdIdx( CFDbKeyHash256 Id );

	/**
	 *	Internal use only.
	 *
	 *	@param	ClusterId	The Tenant key attribute of the instance generating the id.
	 */
	void deleteTenantByClusterIdx( CFDbKeyHash256 ClusterId );

	/**
	 *	Internal use only.
	 *
	 *	@param	ClusterId	The Tenant key attribute of the instance generating the id.
	 *
	 *	@param	TenantName	The Tenant key attribute of the instance generating the id.
	 */
	void deleteTenantByUNameIdx(CFDbKeyHash256 ClusterId,
		String TenantName );
}
