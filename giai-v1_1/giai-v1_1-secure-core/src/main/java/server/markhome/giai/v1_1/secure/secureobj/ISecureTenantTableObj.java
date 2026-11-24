// Description: Java 25 Table Object interface for Secure.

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
import server.markhome.giai.v1_1.secure.secureprot.*;
import server.markhome.giai.v1_1.secure.secure.*;
import server.markhome.giai.v1_1.secure.securepubobj.*;
import server.markhome.giai.v1_1.secure.secureprotobj.*;

public interface ISecureTenantTableObj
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
	 *	Instantiate a new Tenant instance.
	 *
	 *	@return	A new instance.
	 */
	ISecureTenantObj newInstance();

	/**
	 *	Instantiate a new Tenant edition of the specified Tenant instance.
	 *
	 *	@return	A new edition.
	 */
	ISecureTenantEditObj newEditInstance( ISecureTenantObj orig );

	/**
	 *	Construct an appropriate subclass instance based on the specified class code.
	 *
	 *	@param	backingClassCode	The backing store class code used to identify the proposed instance class.
	 *
	 *	@return	ISecureTenantObj instance, which may be a subclass of a Tenant instance.
	 */
	ISecureTenantObj constructByClassCode( int backingClassCode );

	/**
	 *	Internal use only.
	 */
	ISecureTenantObj realiseTenant( ISecureTenantObj Obj );

	/**
	 *	Internal use only.
	 */
	ISecureTenantObj createTenant( ISecureTenantObj Obj );

	/**
	 *	Read a Tenant-derived instance by it's primary key.
	 *
	 *	@param	pkey	The primary key identifying the instance to read.
	 *
	 *	@return	The Tenant-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	ISecureTenantObj readTenant( $implCommaIJavaOptAtomType$ pkey );

	/**
	 *	Read a Tenant-derived instance by it's primary key.
	 *
	 *	@param	pkey	The primary key identifying the instance to read.
	 *
	 *	@return	The Tenant-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	ISecureTenantObj readTenant( $implCommaIJavaOptAtomType$ pkey,
		boolean forceRead );

	ISecureTenantObj readCachedTenant( $implCommaIJavaOptAtomType$ pkey );

	public void reallyDeepDisposeTenant( ISecureTenantObj obj );

	void deepDisposeTenant( $implCommaIJavaOptAtomType$ pkey );

	/**
	 *	Internal use only.
	 */
	ISecureTenantObj lockTenant( $implCommaIJavaOptAtomType$ pkey );

	/**
	 *	Return a sorted list of all the Tenant-derived instances in the database.
	 *
	 *	@return	List of ISecureTenantObj instance, sorted by their primary keys, which
	 *		may include an empty set.
	 */
	List<ISecureTenantObj> readAllTenant();

	/**
	 *	Return a sorted map of all the Tenant-derived instances in the database.
	 *
	 *	@return	List of ISecureTenantObj instance, sorted by their primary keys, which
	 *		may include an empty set.
	 */
	List<ISecureTenantObj> readAllTenant( boolean forceRead );

	List<ISecureTenantObj> readCachedAllTenant();

	/**
	 *	Get the SecureTenantObj instance for the primary key attributes.
	 *
	 *	@param	Id	The Tenant key attribute of the instance generating the id.
	 *
	 *	@return	SecureTenantObj cached instance for the primary key, or
	 *		null if no such instance exists.
	 */
	ISecureTenantObj readTenantByIdIdx( ICFKeyHash256 Id );

	/**
	 *	Get the SecureTenantObj instance for the primary key attributes.
	 *
	 *	@param	Id	The Tenant key attribute of the instance generating the id.
	 *
	 *	@return	SecureTenantObj refreshed instance for the primary key, or
	 *		null if no such instance exists.
	 */
	ISecureTenantObj readTenantByIdIdx( ICFKeyHash256 Id,
		boolean forceRead );

	/**
	 *	Get the map of SecureTenantObj instances sorted by their primary keys for the duplicate ClusterIdx key.
	 *
	 *	@param	ClusterId	The Tenant key attribute of the instance generating the id.
	 *
	 *	@return	List of SecureTenantObj cached instances sorted by their primary keys for the duplicate ClusterIdx key,
	 *		which may be an empty set.
	 */
	List<ISecureTenantObj> readTenantByClusterIdx( ICFKeyHash256 ClusterId );

	/**
	 *	Get the map of SecureTenantObj instances sorted by their primary keys for the duplicate ClusterIdx key.
	 *
	 *	@param	ClusterId	The Tenant key attribute of the instance generating the id.
	 *
	 *	@return	List of SecureTenantObj cached instances sorted by their primary keys for the duplicate ClusterIdx key,
	 *		which may be an empty set.
	 */
	List<ISecureTenantObj> readTenantByClusterIdx( ICFKeyHash256 ClusterId,
		boolean forceRead );

	/**
	 *	Get the SecureTenantObj instance for the unique UNameIdx key.
	 *
	 *	@param	ClusterId	The Tenant key attribute of the instance generating the id.
	 *
	 *	@param	TenantName	The Tenant key attribute of the instance generating the id.
	 *
	 *	@return	SecureTenantObj cached instance for the unique UNameIdx key, or
	 *		null if no such instance exists.
	 */
	ISecureTenantObj readTenantByUNameIdx(ICFKeyHash256 ClusterId,
		String TenantName );

	/**
	 *	Get the SecureTenantObj instance for the unique UNameIdx key.
	 *
	 *	@param	ClusterId	The Tenant key attribute of the instance generating the id.
	 *
	 *	@param	TenantName	The Tenant key attribute of the instance generating the id.
	 *
	 *	@return	SecureTenantObj refreshed instance for the unique UNameIdx key, or
	 *		null if no such instance exists.
	 */
	ISecureTenantObj readTenantByUNameIdx(ICFKeyHash256 ClusterId,
		String TenantName,
		boolean forceRead );

	ISecureTenantObj readCachedTenantByIdIdx( ICFKeyHash256 Id );

	List<ISecureTenantObj> readCachedTenantByClusterIdx( ICFKeyHash256 ClusterId );

	ISecureTenantObj readCachedTenantByUNameIdx( ICFKeyHash256 ClusterId,
		String TenantName );

	void deepDisposeTenantByIdIdx( ICFKeyHash256 Id );

	void deepDisposeTenantByClusterIdx( ICFKeyHash256 ClusterId );

	void deepDisposeTenantByUNameIdx( ICFKeyHash256 ClusterId,
		String TenantName );

	/**
	 *	Internal use only.
	 */
	ISecureTenantObj updateTenant( ISecureTenantObj Obj );

	/**
	 *	Internal use only.
	 */
	void deleteTenant( ISecureTenantObj Obj );

	/**
	 *	Internal use only.
	 *
	 *	@param	Id	The Tenant key attribute of the instance generating the id.
	 */
	void deleteTenantByIdIdx( ICFKeyHash256 Id );

	/**
	 *	Internal use only.
	 *
	 *	@param	ClusterId	The Tenant key attribute of the instance generating the id.
	 */
	void deleteTenantByClusterIdx( ICFKeyHash256 ClusterId );

	/**
	 *	Internal use only.
	 *
	 *	@param	ClusterId	The Tenant key attribute of the instance generating the id.
	 *
	 *	@param	TenantName	The Tenant key attribute of the instance generating the id.
	 */
	void deleteTenantByUNameIdx(ICFKeyHash256 ClusterId,
		String TenantName );
}
