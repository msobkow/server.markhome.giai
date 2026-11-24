// Description: Java 25 Protected Table Object interface for SecureProt.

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
import server.markhome.giai.v1_1.secure.secureprot.*;
import server.markhome.giai.v1_1.secure.securepubobj.*;

public interface ISecureProtSecSysRoleEnablesTableObj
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
	 *	Instantiate a new SecSysRoleEnables instance.
	 *
	 *	@return	A new instance.
	 */
	ISecureProtSecSysRoleEnablesObj newInstance();

	/**
	 *	Instantiate a new SecSysRoleEnables edition of the specified SecSysRoleEnables instance.
	 *
	 *	@return	A new edition.
	 */
	ISecureProtSecSysRoleEnablesEditObj newEditInstance( ISecureProtSecSysRoleEnablesObj orig );

	/**
	 *	Construct an appropriate subclass instance based on the specified class code.
	 *
	 *	@param	backingClassCode	The backing store class code used to identify the proposed instance class.
	 *
	 *	@return	ISecureProtSecSysRoleEnablesEditObj instance, which may be a subclass of a SecSysRoleEnables instance.
	 */
	ISecureProtSecSysRoleEnablesObj constructByClassCode( int backingClassCode );

	/**
	 *	Internal use only.
	 */
	ISecureProtSecSysRoleEnablesObj realiseSecSysRoleEnables( ISecureProtSecSysRoleEnablesObj Obj );

	/**
	 *	Internal use only.
	 */
	ISecureProtSecSysRoleEnablesObj createSecSysRoleEnables( ISecureProtSecSysRoleEnablesObj Obj );

	/**
	 *	Read a SecSysRoleEnables-derived instance by it's primary key.
	 *
	 *	@param	pkey	The primary key identifying the instance to read.
	 *
	 *	@return	The SecSysRoleEnables-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	ISecureProtSecSysRoleEnablesObj readSecSysRoleEnables( ISecureProtSecSysRoleEnablesPKey pkey );

	/**
	 *	Read a SecSysRoleEnables-derived instance by it's primary key.
	 *
	 *	@param	pkey	The primary key identifying the instance to read.
	 *
	 *	@return	The SecSysRoleEnables-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	ISecureProtSecSysRoleEnablesObj readSecSysRoleEnables( ISecureProtSecSysRoleEnablesPKey pkey,
		boolean forceRead );

	/**
	 *	Read a SecSysRoleEnables-derived instance by it's primary key.
	 *
	 *	@return	The SecSysRoleEnables-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	ISecureProtSecSysRoleEnablesObj readSecSysRoleEnables( ICFKeyHash256 SecSysRoleId,
		String EnableName );

	/**
	 *	Read a SecSysRoleEnables-derived instance by it's primary key.
	 *
	 *	@return	The SecSysRoleEnables-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	ISecureProtSecSysRoleEnablesObj readSecSysRoleEnables( ICFKeyHash256 SecSysRoleId,
		String EnableName,
		boolean forceRead );

	ISecureProtSecSysRoleEnablesObj readCachedSecSysRoleEnables( ISecureProtSecSysRoleEnablesPKey pkey );

	public void reallyDeepDisposeSecSysRoleEnables( ISecureProtSecSysRoleEnablesObj obj );

	void deepDisposeSecSysRoleEnables( ISecureProtSecSysRoleEnablesPKey pkey );

	/**
	 *	Internal use only.
	 */
	ISecureProtSecSysRoleEnablesObj lockSecSysRoleEnables( ISecureProtSecSysRoleEnablesPKey pkey );

	/**
	 *	Return a sorted list of all the SecSysRoleEnables-derived instances in the database.
	 *
	 *	@return	List of ISecureProtSecSysRoleEnablesObj instance, sorted by their primary keys, which
	 *		may include an empty set.
	 */
	List<ISecureProtSecSysRoleEnablesObj> readAllSecSysRoleEnables();

	/**
	 *	Return a sorted map of all the SecSysRoleEnables-derived instances in the database.
	 *
	 *	@return	List of ISecureProtSecSysRoleEnablesObj instance, sorted by their primary keys, which
	 *		may include an empty set.
	 */
	List<ISecureProtSecSysRoleEnablesObj> readAllSecSysRoleEnables( boolean forceRead );

	List<ISecureProtSecSysRoleEnablesObj> readCachedAllSecSysRoleEnables();

	/**
	 *	Get the ISecureProtSecSysRoleEnablesObj instance for the primary key attributes.
	 *
	 *	@param	SecSysRoleId	The SecSysRoleEnables key attribute of the instance generating the id.
	 *
	 *	@param	EnableName	The SecSysRoleEnables key attribute of the instance generating the id.
	 *
	 *	@return	ISecureProtSecSysRoleEnablesObj cached instance for the primary key, or
	 *		null if no such instance exists.
	 */
	ISecureProtSecSysRoleEnablesObj readSecSysRoleEnablesByIdIdx( ICFKeyHash256 SecSysRoleId,
		String EnableName );

	/**
	 *	Get the ISecureProtSecSysRoleEnablesObj instance for the primary key attributes.
	 *
	 *	@param	SecSysRoleId	The SecSysRoleEnables key attribute of the instance generating the id.
	 *
	 *	@param	EnableName	The SecSysRoleEnables key attribute of the instance generating the id.
	 *
	 *	@return	ISecureProtSecSysRoleEnablesObj refreshed instance for the primary key, or
	 *		null if no such instance exists.
	 */
	ISecureProtSecSysRoleEnablesObj readSecSysRoleEnablesByIdIdx( ICFKeyHash256 SecSysRoleId,
		String EnableName,
		boolean forceRead );

	/**
	 *	Get the map of List<ISecureProtSecSysRoleEnablesObj> instances sorted by their primary keys for the duplicate SysRoleIdx key.
	 *
	 *	@param	SecSysRoleId	The SecSysRoleEnables key attribute of the instance generating the id.
	 *
	 *	@return	List of List<ISecureProtSecSysRoleEnablesObj> cached instances sorted by their primary keys for the duplicate SysRoleIdx key,
	 *		which may be an empty set.
	 */
	List<ISecureProtSecSysRoleEnablesObj> readSecSysRoleEnablesBySysRoleIdx( ICFKeyHash256 SecSysRoleId );

	/**
	 *	Get the map of List<ISecureProtSecSysRoleEnablesObj> instances sorted by their primary keys for the duplicate SysRoleIdx key.
	 *
	 *	@param	SecSysRoleId	The SecSysRoleEnables key attribute of the instance generating the id.
	 *
	 *	@return	List of List<ISecureProtSecSysRoleEnablesObj> cached instances sorted by their primary keys for the duplicate SysRoleIdx key,
	 *		which may be an empty set.
	 */
	List<ISecureProtSecSysRoleEnablesObj> readSecSysRoleEnablesBySysRoleIdx( ICFKeyHash256 SecSysRoleId,
		boolean forceRead );

	/**
	 *	Get the map of List<ISecureProtSecSysRoleEnablesObj> instances sorted by their primary keys for the duplicate NameIdx key.
	 *
	 *	@param	EnableName	The SecSysRoleEnables key attribute of the instance generating the id.
	 *
	 *	@return	List of List<ISecureProtSecSysRoleEnablesObj> cached instances sorted by their primary keys for the duplicate NameIdx key,
	 *		which may be an empty set.
	 */
	List<ISecureProtSecSysRoleEnablesObj> readSecSysRoleEnablesByNameIdx( String EnableName );

	/**
	 *	Get the map of List<ISecureProtSecSysRoleEnablesObj> instances sorted by their primary keys for the duplicate NameIdx key.
	 *
	 *	@param	EnableName	The SecSysRoleEnables key attribute of the instance generating the id.
	 *
	 *	@return	List of List<ISecureProtSecSysRoleEnablesObj> cached instances sorted by their primary keys for the duplicate NameIdx key,
	 *		which may be an empty set.
	 */
	List<ISecureProtSecSysRoleEnablesObj> readSecSysRoleEnablesByNameIdx( String EnableName,
		boolean forceRead );

	ISecureProtSecSysRoleEnablesObj readCachedSecSysRoleEnablesByIdIdx( ICFKeyHash256 SecSysRoleId,
		String EnableName );

	List<List<ISecureProtSecSysRoleEnablesObj>> readCachedSecSysRoleEnablesBySysRoleIdx( ICFKeyHash256 SecSysRoleId );

	List<List<ISecureProtSecSysRoleEnablesObj>> readCachedSecSysRoleEnablesByNameIdx( String EnableName );

	void deepDisposeSecSysRoleEnablesByIdIdx( ICFKeyHash256 SecSysRoleId,
		String EnableName );

	void deepDisposeSecSysRoleEnablesBySysRoleIdx( ICFKeyHash256 SecSysRoleId );

	void deepDisposeSecSysRoleEnablesByNameIdx( String EnableName );

	/**
	 *	Internal use only.
	 */
	ISecureProtSecSysRoleEnablesObj updateSecSysRoleEnables( ISecureProtSecSysRoleEnablesObj Obj );

	/**
	 *	Internal use only.
	 */
	void deleteSecSysRoleEnables( ISecureProtSecSysRoleEnablesObj Obj );

	/**
	 *	Internal use only.
	 *
	 *	@param	SecSysRoleId	The SecSysRoleEnables key attribute of the instance generating the id.
	 *
	 *	@param	EnableName	The SecSysRoleEnables key attribute of the instance generating the id.
	 */
	void deleteSecSysRoleEnablesByIdIdx( ICFKeyHash256 SecSysRoleId,
		String EnableName );

	/**
	 *	Internal use only.
	 *
	 *	@param	SecSysRoleId	The SecSysRoleEnables key attribute of the instance generating the id.
	 */
	void deleteSecSysRoleEnablesBySysRoleIdx( ICFKeyHash256 SecSysRoleId );

	/**
	 *	Internal use only.
	 *
	 *	@param	EnableName	The SecSysRoleEnables key attribute of the instance generating the id.
	 */
	void deleteSecSysRoleEnablesByNameIdx( String EnableName );
}
