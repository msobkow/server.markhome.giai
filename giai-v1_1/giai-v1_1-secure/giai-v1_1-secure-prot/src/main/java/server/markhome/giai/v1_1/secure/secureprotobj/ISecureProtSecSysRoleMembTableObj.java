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

public interface ISecureProtSecSysRoleMembTableObj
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
	 *	Instantiate a new SecSysRoleMemb instance.
	 *
	 *	@return	A new instance.
	 */
	ISecureProtSecSysRoleMembObj newInstance();

	/**
	 *	Instantiate a new SecSysRoleMemb edition of the specified SecSysRoleMemb instance.
	 *
	 *	@return	A new edition.
	 */
	ISecureProtSecSysRoleMembEditObj newEditInstance( ISecureProtSecSysRoleMembObj orig );

	/**
	 *	Construct an appropriate subclass instance based on the specified class code.
	 *
	 *	@param	backingClassCode	The backing store class code used to identify the proposed instance class.
	 *
	 *	@return	ISecureProtSecSysRoleMembEditObj instance, which may be a subclass of a SecSysRoleMemb instance.
	 */
	ISecureProtSecSysRoleMembObj constructByClassCode( int backingClassCode );

	/**
	 *	Internal use only.
	 */
	ISecureProtSecSysRoleMembObj realiseSecSysRoleMemb( ISecureProtSecSysRoleMembObj Obj );

	/**
	 *	Internal use only.
	 */
	ISecureProtSecSysRoleMembObj createSecSysRoleMemb( ISecureProtSecSysRoleMembObj Obj );

	/**
	 *	Read a SecSysRoleMemb-derived instance by it's primary key.
	 *
	 *	@param	pkey	The primary key identifying the instance to read.
	 *
	 *	@return	The SecSysRoleMemb-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	ISecureProtSecSysRoleMembObj readSecSysRoleMemb( ISecureProtSecSysRoleMembPKey pkey );

	/**
	 *	Read a SecSysRoleMemb-derived instance by it's primary key.
	 *
	 *	@param	pkey	The primary key identifying the instance to read.
	 *
	 *	@return	The SecSysRoleMemb-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	ISecureProtSecSysRoleMembObj readSecSysRoleMemb( ISecureProtSecSysRoleMembPKey pkey,
		boolean forceRead );

	/**
	 *	Read a SecSysRoleMemb-derived instance by it's primary key.
	 *
	 *	@return	The SecSysRoleMemb-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	ISecureProtSecSysRoleMembObj readSecSysRoleMemb( ICFKeyHash384 SecSysRoleId,
		String LoginId );

	/**
	 *	Read a SecSysRoleMemb-derived instance by it's primary key.
	 *
	 *	@return	The SecSysRoleMemb-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	ISecureProtSecSysRoleMembObj readSecSysRoleMemb( ICFKeyHash384 SecSysRoleId,
		String LoginId,
		boolean forceRead );

	ISecureProtSecSysRoleMembObj readCachedSecSysRoleMemb( ISecureProtSecSysRoleMembPKey pkey );

	public void reallyDeepDisposeSecSysRoleMemb( ISecureProtSecSysRoleMembObj obj );

	void deepDisposeSecSysRoleMemb( ISecureProtSecSysRoleMembPKey pkey );

	/**
	 *	Internal use only.
	 */
	ISecureProtSecSysRoleMembObj lockSecSysRoleMemb( ISecureProtSecSysRoleMembPKey pkey );

	/**
	 *	Return a sorted list of all the SecSysRoleMemb-derived instances in the database.
	 *
	 *	@return	List of ISecureProtSecSysRoleMembObj instance, sorted by their primary keys, which
	 *		may include an empty set.
	 */
	List<ISecureProtSecSysRoleMembObj> readAllSecSysRoleMemb();

	/**
	 *	Return a sorted map of all the SecSysRoleMemb-derived instances in the database.
	 *
	 *	@return	List of ISecureProtSecSysRoleMembObj instance, sorted by their primary keys, which
	 *		may include an empty set.
	 */
	List<ISecureProtSecSysRoleMembObj> readAllSecSysRoleMemb( boolean forceRead );

	List<ISecureProtSecSysRoleMembObj> readCachedAllSecSysRoleMemb();

	/**
	 *	Get the ISecureProtSecSysRoleMembObj instance for the primary key attributes.
	 *
	 *	@param	SecSysRoleId	The SecSysRoleMemb key attribute of the instance generating the id.
	 *
	 *	@param	LoginId	The SecSysRoleMemb key attribute of the instance generating the id.
	 *
	 *	@return	ISecureProtSecSysRoleMembObj cached instance for the primary key, or
	 *		null if no such instance exists.
	 */
	ISecureProtSecSysRoleMembObj readSecSysRoleMembByIdIdx( ICFKeyHash384 SecSysRoleId,
		String LoginId );

	/**
	 *	Get the ISecureProtSecSysRoleMembObj instance for the primary key attributes.
	 *
	 *	@param	SecSysRoleId	The SecSysRoleMemb key attribute of the instance generating the id.
	 *
	 *	@param	LoginId	The SecSysRoleMemb key attribute of the instance generating the id.
	 *
	 *	@return	ISecureProtSecSysRoleMembObj refreshed instance for the primary key, or
	 *		null if no such instance exists.
	 */
	ISecureProtSecSysRoleMembObj readSecSysRoleMembByIdIdx( ICFKeyHash384 SecSysRoleId,
		String LoginId,
		boolean forceRead );

	/**
	 *	Get the map of List<ISecureProtSecSysRoleMembObj> instances sorted by their primary keys for the duplicate SysRoleIdx key.
	 *
	 *	@param	SecSysRoleId	The SecSysRoleMemb key attribute of the instance generating the id.
	 *
	 *	@return	List of List<ISecureProtSecSysRoleMembObj> cached instances sorted by their primary keys for the duplicate SysRoleIdx key,
	 *		which may be an empty set.
	 */
	List<ISecureProtSecSysRoleMembObj> readSecSysRoleMembBySysRoleIdx( ICFKeyHash384 SecSysRoleId );

	/**
	 *	Get the map of List<ISecureProtSecSysRoleMembObj> instances sorted by their primary keys for the duplicate SysRoleIdx key.
	 *
	 *	@param	SecSysRoleId	The SecSysRoleMemb key attribute of the instance generating the id.
	 *
	 *	@return	List of List<ISecureProtSecSysRoleMembObj> cached instances sorted by their primary keys for the duplicate SysRoleIdx key,
	 *		which may be an empty set.
	 */
	List<ISecureProtSecSysRoleMembObj> readSecSysRoleMembBySysRoleIdx( ICFKeyHash384 SecSysRoleId,
		boolean forceRead );

	/**
	 *	Get the map of List<ISecureProtSecSysRoleMembObj> instances sorted by their primary keys for the duplicate LoginIdx key.
	 *
	 *	@param	LoginId	The SecSysRoleMemb key attribute of the instance generating the id.
	 *
	 *	@return	List of List<ISecureProtSecSysRoleMembObj> cached instances sorted by their primary keys for the duplicate LoginIdx key,
	 *		which may be an empty set.
	 */
	List<ISecureProtSecSysRoleMembObj> readSecSysRoleMembByLoginIdx( String LoginId );

	/**
	 *	Get the map of List<ISecureProtSecSysRoleMembObj> instances sorted by their primary keys for the duplicate LoginIdx key.
	 *
	 *	@param	LoginId	The SecSysRoleMemb key attribute of the instance generating the id.
	 *
	 *	@return	List of List<ISecureProtSecSysRoleMembObj> cached instances sorted by their primary keys for the duplicate LoginIdx key,
	 *		which may be an empty set.
	 */
	List<ISecureProtSecSysRoleMembObj> readSecSysRoleMembByLoginIdx( String LoginId,
		boolean forceRead );

	ISecureProtSecSysRoleMembObj readCachedSecSysRoleMembByIdIdx( ICFKeyHash384 SecSysRoleId,
		String LoginId );

	List<List<ISecureProtSecSysRoleMembObj>> readCachedSecSysRoleMembBySysRoleIdx( ICFKeyHash384 SecSysRoleId );

	List<List<ISecureProtSecSysRoleMembObj>> readCachedSecSysRoleMembByLoginIdx( String LoginId );

	void deepDisposeSecSysRoleMembByIdIdx( ICFKeyHash384 SecSysRoleId,
		String LoginId );

	void deepDisposeSecSysRoleMembBySysRoleIdx( ICFKeyHash384 SecSysRoleId );

	void deepDisposeSecSysRoleMembByLoginIdx( String LoginId );

	/**
	 *	Internal use only.
	 */
	ISecureProtSecSysRoleMembObj updateSecSysRoleMemb( ISecureProtSecSysRoleMembObj Obj );

	/**
	 *	Internal use only.
	 */
	void deleteSecSysRoleMemb( ISecureProtSecSysRoleMembObj Obj );

	/**
	 *	Internal use only.
	 *
	 *	@param	SecSysRoleId	The SecSysRoleMemb key attribute of the instance generating the id.
	 *
	 *	@param	LoginId	The SecSysRoleMemb key attribute of the instance generating the id.
	 */
	void deleteSecSysRoleMembByIdIdx( ICFKeyHash384 SecSysRoleId,
		String LoginId );

	/**
	 *	Internal use only.
	 *
	 *	@param	SecSysRoleId	The SecSysRoleMemb key attribute of the instance generating the id.
	 */
	void deleteSecSysRoleMembBySysRoleIdx( ICFKeyHash384 SecSysRoleId );

	/**
	 *	Internal use only.
	 *
	 *	@param	LoginId	The SecSysRoleMemb key attribute of the instance generating the id.
	 */
	void deleteSecSysRoleMembByLoginIdx( String LoginId );
}
