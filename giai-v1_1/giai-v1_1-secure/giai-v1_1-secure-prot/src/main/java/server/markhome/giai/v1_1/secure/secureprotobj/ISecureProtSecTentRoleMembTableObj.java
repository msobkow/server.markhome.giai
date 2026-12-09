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

public interface ISecureProtSecTentRoleMembTableObj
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
	 *	Instantiate a new SecTentRoleMemb instance.
	 *
	 *	@return	A new instance.
	 */
	ISecureProtSecTentRoleMembObj newInstance();

	/**
	 *	Instantiate a new SecTentRoleMemb edition of the specified SecTentRoleMemb instance.
	 *
	 *	@return	A new edition.
	 */
	ISecureProtSecTentRoleMembEditObj newEditInstance( ISecureProtSecTentRoleMembObj orig );

	/**
	 *	Construct an appropriate subclass instance based on the specified class code.
	 *
	 *	@param	backingClassCode	The backing store class code used to identify the proposed instance class.
	 *
	 *	@return	ISecureProtSecTentRoleMembEditObj instance, which may be a subclass of a SecTentRoleMemb instance.
	 */
	ISecureProtSecTentRoleMembObj constructByClassCode( int backingClassCode );

	/**
	 *	Internal use only.
	 */
	ISecureProtSecTentRoleMembObj realiseSecTentRoleMemb( ISecureProtSecTentRoleMembObj Obj );

	/**
	 *	Internal use only.
	 */
	ISecureProtSecTentRoleMembObj createSecTentRoleMemb( ISecureProtSecTentRoleMembObj Obj );

	/**
	 *	Read a SecTentRoleMemb-derived instance by it's primary key.
	 *
	 *	@param	pkey	The primary key identifying the instance to read.
	 *
	 *	@return	The SecTentRoleMemb-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	ISecureProtSecTentRoleMembObj readSecTentRoleMemb( ISecureProtSecTentRoleMembPKey pkey );

	/**
	 *	Read a SecTentRoleMemb-derived instance by it's primary key.
	 *
	 *	@param	pkey	The primary key identifying the instance to read.
	 *
	 *	@return	The SecTentRoleMemb-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	ISecureProtSecTentRoleMembObj readSecTentRoleMemb( ISecureProtSecTentRoleMembPKey pkey,
		boolean forceRead );

	/**
	 *	Read a SecTentRoleMemb-derived instance by it's primary key.
	 *
	 *	@return	The SecTentRoleMemb-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	ISecureProtSecTentRoleMembObj readSecTentRoleMemb( ICFKeyHash384 SecTentRoleId,
		String LoginId );

	/**
	 *	Read a SecTentRoleMemb-derived instance by it's primary key.
	 *
	 *	@return	The SecTentRoleMemb-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	ISecureProtSecTentRoleMembObj readSecTentRoleMemb( ICFKeyHash384 SecTentRoleId,
		String LoginId,
		boolean forceRead );

	ISecureProtSecTentRoleMembObj readCachedSecTentRoleMemb( ISecureProtSecTentRoleMembPKey pkey );

	public void reallyDeepDisposeSecTentRoleMemb( ISecureProtSecTentRoleMembObj obj );

	void deepDisposeSecTentRoleMemb( ISecureProtSecTentRoleMembPKey pkey );

	/**
	 *	Internal use only.
	 */
	ISecureProtSecTentRoleMembObj lockSecTentRoleMemb( ISecureProtSecTentRoleMembPKey pkey );

	/**
	 *	Return a sorted list of all the SecTentRoleMemb-derived instances in the database.
	 *
	 *	@return	List of ISecureProtSecTentRoleMembObj instance, sorted by their primary keys, which
	 *		may include an empty set.
	 */
	List<ISecureProtSecTentRoleMembObj> readAllSecTentRoleMemb();

	/**
	 *	Return a sorted map of all the SecTentRoleMemb-derived instances in the database.
	 *
	 *	@return	List of ISecureProtSecTentRoleMembObj instance, sorted by their primary keys, which
	 *		may include an empty set.
	 */
	List<ISecureProtSecTentRoleMembObj> readAllSecTentRoleMemb( boolean forceRead );

	List<ISecureProtSecTentRoleMembObj> readCachedAllSecTentRoleMemb();

	/**
	 *	Get the ISecureProtSecTentRoleMembObj instance for the primary key attributes.
	 *
	 *	@param	SecTentRoleId	The SecTentRoleMemb key attribute of the instance generating the id.
	 *
	 *	@param	LoginId	The SecTentRoleMemb key attribute of the instance generating the id.
	 *
	 *	@return	ISecureProtSecTentRoleMembObj cached instance for the primary key, or
	 *		null if no such instance exists.
	 */
	ISecureProtSecTentRoleMembObj readSecTentRoleMembByIdIdx( ICFKeyHash384 SecTentRoleId,
		String LoginId );

	/**
	 *	Get the ISecureProtSecTentRoleMembObj instance for the primary key attributes.
	 *
	 *	@param	SecTentRoleId	The SecTentRoleMemb key attribute of the instance generating the id.
	 *
	 *	@param	LoginId	The SecTentRoleMemb key attribute of the instance generating the id.
	 *
	 *	@return	ISecureProtSecTentRoleMembObj refreshed instance for the primary key, or
	 *		null if no such instance exists.
	 */
	ISecureProtSecTentRoleMembObj readSecTentRoleMembByIdIdx( ICFKeyHash384 SecTentRoleId,
		String LoginId,
		boolean forceRead );

	/**
	 *	Get the map of List<ISecureProtSecTentRoleMembObj> instances sorted by their primary keys for the duplicate TentRoleIdx key.
	 *
	 *	@param	SecTentRoleId	The SecTentRoleMemb key attribute of the instance generating the id.
	 *
	 *	@return	List of List<ISecureProtSecTentRoleMembObj> cached instances sorted by their primary keys for the duplicate TentRoleIdx key,
	 *		which may be an empty set.
	 */
	List<ISecureProtSecTentRoleMembObj> readSecTentRoleMembByTentRoleIdx( ICFKeyHash384 SecTentRoleId );

	/**
	 *	Get the map of List<ISecureProtSecTentRoleMembObj> instances sorted by their primary keys for the duplicate TentRoleIdx key.
	 *
	 *	@param	SecTentRoleId	The SecTentRoleMemb key attribute of the instance generating the id.
	 *
	 *	@return	List of List<ISecureProtSecTentRoleMembObj> cached instances sorted by their primary keys for the duplicate TentRoleIdx key,
	 *		which may be an empty set.
	 */
	List<ISecureProtSecTentRoleMembObj> readSecTentRoleMembByTentRoleIdx( ICFKeyHash384 SecTentRoleId,
		boolean forceRead );

	/**
	 *	Get the map of List<ISecureProtSecTentRoleMembObj> instances sorted by their primary keys for the duplicate UserIdx key.
	 *
	 *	@param	LoginId	The SecTentRoleMemb key attribute of the instance generating the id.
	 *
	 *	@return	List of List<ISecureProtSecTentRoleMembObj> cached instances sorted by their primary keys for the duplicate UserIdx key,
	 *		which may be an empty set.
	 */
	List<ISecureProtSecTentRoleMembObj> readSecTentRoleMembByUserIdx( String LoginId );

	/**
	 *	Get the map of List<ISecureProtSecTentRoleMembObj> instances sorted by their primary keys for the duplicate UserIdx key.
	 *
	 *	@param	LoginId	The SecTentRoleMemb key attribute of the instance generating the id.
	 *
	 *	@return	List of List<ISecureProtSecTentRoleMembObj> cached instances sorted by their primary keys for the duplicate UserIdx key,
	 *		which may be an empty set.
	 */
	List<ISecureProtSecTentRoleMembObj> readSecTentRoleMembByUserIdx( String LoginId,
		boolean forceRead );

	ISecureProtSecTentRoleMembObj readCachedSecTentRoleMembByIdIdx( ICFKeyHash384 SecTentRoleId,
		String LoginId );

	List<List<ISecureProtSecTentRoleMembObj>> readCachedSecTentRoleMembByTentRoleIdx( ICFKeyHash384 SecTentRoleId );

	List<List<ISecureProtSecTentRoleMembObj>> readCachedSecTentRoleMembByUserIdx( String LoginId );

	void deepDisposeSecTentRoleMembByIdIdx( ICFKeyHash384 SecTentRoleId,
		String LoginId );

	void deepDisposeSecTentRoleMembByTentRoleIdx( ICFKeyHash384 SecTentRoleId );

	void deepDisposeSecTentRoleMembByUserIdx( String LoginId );

	/**
	 *	Internal use only.
	 */
	ISecureProtSecTentRoleMembObj updateSecTentRoleMemb( ISecureProtSecTentRoleMembObj Obj );

	/**
	 *	Internal use only.
	 */
	void deleteSecTentRoleMemb( ISecureProtSecTentRoleMembObj Obj );

	/**
	 *	Internal use only.
	 *
	 *	@param	SecTentRoleId	The SecTentRoleMemb key attribute of the instance generating the id.
	 *
	 *	@param	LoginId	The SecTentRoleMemb key attribute of the instance generating the id.
	 */
	void deleteSecTentRoleMembByIdIdx( ICFKeyHash384 SecTentRoleId,
		String LoginId );

	/**
	 *	Internal use only.
	 *
	 *	@param	SecTentRoleId	The SecTentRoleMemb key attribute of the instance generating the id.
	 */
	void deleteSecTentRoleMembByTentRoleIdx( ICFKeyHash384 SecTentRoleId );

	/**
	 *	Internal use only.
	 *
	 *	@param	LoginId	The SecTentRoleMemb key attribute of the instance generating the id.
	 */
	void deleteSecTentRoleMembByUserIdx( String LoginId );
}
