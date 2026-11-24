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

public interface ISecureProtSecTentGrpTableObj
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
	 *	Instantiate a new SecTentGrp instance.
	 *
	 *	@return	A new instance.
	 */
	ISecureProtSecTentGrpObj newInstance();

	/**
	 *	Instantiate a new SecTentGrp edition of the specified SecTentGrp instance.
	 *
	 *	@return	A new edition.
	 */
	ISecureProtSecTentGrpEditObj newEditInstance( ISecureProtSecTentGrpObj orig );

	/**
	 *	Construct an appropriate subclass instance based on the specified class code.
	 *
	 *	@param	backingClassCode	The backing store class code used to identify the proposed instance class.
	 *
	 *	@return	ISecureProtSecTentGrpEditObj instance, which may be a subclass of a SecTentGrp instance.
	 */
	ISecureProtSecTentGrpObj constructByClassCode( int backingClassCode );

	/**
	 *	Internal use only.
	 */
	ISecureProtSecTentGrpObj realiseSecTentGrp( ISecureProtSecTentGrpObj Obj );

	/**
	 *	Internal use only.
	 */
	ISecureProtSecTentGrpObj createSecTentGrp( ISecureProtSecTentGrpObj Obj );

	/**
	 *	Read a SecTentGrp-derived instance by it's primary key.
	 *
	 *	@param	pkey	The primary key identifying the instance to read.
	 *
	 *	@return	The SecTentGrp-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	ISecureProtSecTentGrpObj readSecTentGrp( CFDbKeyHash256 pkey );

	/**
	 *	Read a SecTentGrp-derived instance by it's primary key.
	 *
	 *	@param	pkey	The primary key identifying the instance to read.
	 *
	 *	@return	The SecTentGrp-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	ISecureProtSecTentGrpObj readSecTentGrp( CFDbKeyHash256 pkey,
		boolean forceRead );

	ISecureProtSecTentGrpObj readCachedSecTentGrp( CFDbKeyHash256 pkey );

	public void reallyDeepDisposeSecTentGrp( ISecureProtSecTentGrpObj obj );

	void deepDisposeSecTentGrp( CFDbKeyHash256 pkey );

	/**
	 *	Internal use only.
	 */
	ISecureProtSecTentGrpObj lockSecTentGrp( CFDbKeyHash256 pkey );

	/**
	 *	Return a sorted list of all the SecTentGrp-derived instances in the database.
	 *
	 *	@return	List of ISecureProtSecTentGrpObj instance, sorted by their primary keys, which
	 *		may include an empty set.
	 */
	List<ISecureProtSecTentGrpObj> readAllSecTentGrp();

	/**
	 *	Return a sorted map of all the SecTentGrp-derived instances in the database.
	 *
	 *	@return	List of ISecureProtSecTentGrpObj instance, sorted by their primary keys, which
	 *		may include an empty set.
	 */
	List<ISecureProtSecTentGrpObj> readAllSecTentGrp( boolean forceRead );

	List<ISecureProtSecTentGrpObj> readCachedAllSecTentGrp();

	/**
	 *	Get the ISecureProtSecTentGrpObj instance for the primary key attributes.
	 *
	 *	@param	SecTentGrpId	The SecTentGrp key attribute of the instance generating the id.
	 *
	 *	@return	ISecureProtSecTentGrpObj cached instance for the primary key, or
	 *		null if no such instance exists.
	 */
	ISecureProtSecTentGrpObj readSecTentGrpByIdIdx( ICFKeyHash256 SecTentGrpId );

	/**
	 *	Get the ISecureProtSecTentGrpObj instance for the primary key attributes.
	 *
	 *	@param	SecTentGrpId	The SecTentGrp key attribute of the instance generating the id.
	 *
	 *	@return	ISecureProtSecTentGrpObj refreshed instance for the primary key, or
	 *		null if no such instance exists.
	 */
	ISecureProtSecTentGrpObj readSecTentGrpByIdIdx( ICFKeyHash256 SecTentGrpId,
		boolean forceRead );

	/**
	 *	Get the map of List<ISecureProtSecTentGrpObj> instances sorted by their primary keys for the duplicate TenantIdx key.
	 *
	 *	@param	TenantId	The SecTentGrp key attribute of the instance generating the id.
	 *
	 *	@return	List of List<ISecureProtSecTentGrpObj> cached instances sorted by their primary keys for the duplicate TenantIdx key,
	 *		which may be an empty set.
	 */
	List<ISecureProtSecTentGrpObj> readSecTentGrpByTenantIdx( ICFKeyHash256 TenantId );

	/**
	 *	Get the map of List<ISecureProtSecTentGrpObj> instances sorted by their primary keys for the duplicate TenantIdx key.
	 *
	 *	@param	TenantId	The SecTentGrp key attribute of the instance generating the id.
	 *
	 *	@return	List of List<ISecureProtSecTentGrpObj> cached instances sorted by their primary keys for the duplicate TenantIdx key,
	 *		which may be an empty set.
	 */
	List<ISecureProtSecTentGrpObj> readSecTentGrpByTenantIdx( ICFKeyHash256 TenantId,
		boolean forceRead );

	/**
	 *	Get the map of List<ISecureProtSecTentGrpObj> instances sorted by their primary keys for the duplicate NameIdx key.
	 *
	 *	@param	Name	The SecTentGrp key attribute of the instance generating the id.
	 *
	 *	@return	List of List<ISecureProtSecTentGrpObj> cached instances sorted by their primary keys for the duplicate NameIdx key,
	 *		which may be an empty set.
	 */
	List<ISecureProtSecTentGrpObj> readSecTentGrpByNameIdx( String Name );

	/**
	 *	Get the map of List<ISecureProtSecTentGrpObj> instances sorted by their primary keys for the duplicate NameIdx key.
	 *
	 *	@param	Name	The SecTentGrp key attribute of the instance generating the id.
	 *
	 *	@return	List of List<ISecureProtSecTentGrpObj> cached instances sorted by their primary keys for the duplicate NameIdx key,
	 *		which may be an empty set.
	 */
	List<ISecureProtSecTentGrpObj> readSecTentGrpByNameIdx( String Name,
		boolean forceRead );

	/**
	 *	Get the ISecureProtSecTentGrpObj instance for the unique UNameIdx key.
	 *
	 *	@param	TenantId	The SecTentGrp key attribute of the instance generating the id.
	 *
	 *	@param	Name	The SecTentGrp key attribute of the instance generating the id.
	 *
	 *	@return	ISecureProtSecTentGrpObj cached instance for the unique UNameIdx key, or
	 *		null if no such instance exists.
	 */
	ISecureProtSecTentGrpObj readSecTentGrpByUNameIdx(ICFKeyHash256 TenantId,
		String Name );

	/**
	 *	Get the ISecureProtSecTentGrpObj instance for the unique UNameIdx key.
	 *
	 *	@param	TenantId	The SecTentGrp key attribute of the instance generating the id.
	 *
	 *	@param	Name	The SecTentGrp key attribute of the instance generating the id.
	 *
	 *	@return	ISecureProtSecTentGrpObj refreshed instance for the unique UNameIdx key, or
	 *		null if no such instance exists.
	 */
	ISecureProtSecTentGrpObj readSecTentGrpByUNameIdx(ICFKeyHash256 TenantId,
		String Name,
		boolean forceRead );

	ISecureProtSecTentGrpObj readCachedSecTentGrpByIdIdx( ICFKeyHash256 SecTentGrpId );

	List<List<ISecureProtSecTentGrpObj>> readCachedSecTentGrpByTenantIdx( ICFKeyHash256 TenantId );

	List<List<ISecureProtSecTentGrpObj>> readCachedSecTentGrpByNameIdx( String Name );

	ISecureProtSecTentGrpObj readCachedSecTentGrpByUNameIdx( ICFKeyHash256 TenantId,
		String Name );

	void deepDisposeSecTentGrpByIdIdx( ICFKeyHash256 SecTentGrpId );

	void deepDisposeSecTentGrpByTenantIdx( ICFKeyHash256 TenantId );

	void deepDisposeSecTentGrpByNameIdx( String Name );

	void deepDisposeSecTentGrpByUNameIdx( ICFKeyHash256 TenantId,
		String Name );

	/**
	 *	Internal use only.
	 */
	ISecureProtSecTentGrpObj updateSecTentGrp( ISecureProtSecTentGrpObj Obj );

	/**
	 *	Internal use only.
	 */
	void deleteSecTentGrp( ISecureProtSecTentGrpObj Obj );

	/**
	 *	Internal use only.
	 *
	 *	@param	SecTentGrpId	The SecTentGrp key attribute of the instance generating the id.
	 */
	void deleteSecTentGrpByIdIdx( ICFKeyHash256 SecTentGrpId );

	/**
	 *	Internal use only.
	 *
	 *	@param	TenantId	The SecTentGrp key attribute of the instance generating the id.
	 */
	void deleteSecTentGrpByTenantIdx( ICFKeyHash256 TenantId );

	/**
	 *	Internal use only.
	 *
	 *	@param	Name	The SecTentGrp key attribute of the instance generating the id.
	 */
	void deleteSecTentGrpByNameIdx( String Name );

	/**
	 *	Internal use only.
	 *
	 *	@param	TenantId	The SecTentGrp key attribute of the instance generating the id.
	 *
	 *	@param	Name	The SecTentGrp key attribute of the instance generating the id.
	 */
	void deleteSecTentGrpByUNameIdx(ICFKeyHash256 TenantId,
		String Name );
}
