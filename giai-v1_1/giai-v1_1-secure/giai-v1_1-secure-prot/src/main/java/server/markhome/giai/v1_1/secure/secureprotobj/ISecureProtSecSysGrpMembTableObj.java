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

public interface ISecureProtSecSysGrpMembTableObj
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
	 *	Instantiate a new SecSysGrpMemb instance.
	 *
	 *	@return	A new instance.
	 */
	ISecureProtSecSysGrpMembObj newInstance();

	/**
	 *	Instantiate a new SecSysGrpMemb edition of the specified SecSysGrpMemb instance.
	 *
	 *	@return	A new edition.
	 */
	ISecureProtSecSysGrpMembEditObj newEditInstance( ISecureProtSecSysGrpMembObj orig );

	/**
	 *	Construct an appropriate subclass instance based on the specified class code.
	 *
	 *	@param	backingClassCode	The backing store class code used to identify the proposed instance class.
	 *
	 *	@return	ISecureProtSecSysGrpMembEditObj instance, which may be a subclass of a SecSysGrpMemb instance.
	 */
	ISecureProtSecSysGrpMembObj constructByClassCode( int backingClassCode );

	/**
	 *	Internal use only.
	 */
	ISecureProtSecSysGrpMembObj realiseSecSysGrpMemb( ISecureProtSecSysGrpMembObj Obj );

	/**
	 *	Internal use only.
	 */
	ISecureProtSecSysGrpMembObj createSecSysGrpMemb( ISecureProtSecSysGrpMembObj Obj );

	/**
	 *	Read a SecSysGrpMemb-derived instance by it's primary key.
	 *
	 *	@param	pkey	The primary key identifying the instance to read.
	 *
	 *	@return	The SecSysGrpMemb-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	ISecureProtSecSysGrpMembObj readSecSysGrpMemb( ISecureProtSecSysGrpMembPKey pkey );

	/**
	 *	Read a SecSysGrpMemb-derived instance by it's primary key.
	 *
	 *	@param	pkey	The primary key identifying the instance to read.
	 *
	 *	@return	The SecSysGrpMemb-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	ISecureProtSecSysGrpMembObj readSecSysGrpMemb( ISecureProtSecSysGrpMembPKey pkey,
		boolean forceRead );

	/**
	 *	Read a SecSysGrpMemb-derived instance by it's primary key.
	 *
	 *	@return	The SecSysGrpMemb-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	ISecureProtSecSysGrpMembObj readSecSysGrpMemb( ICFKeyHash384 SecSysGrpId,
		String LoginId );

	/**
	 *	Read a SecSysGrpMemb-derived instance by it's primary key.
	 *
	 *	@return	The SecSysGrpMemb-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	ISecureProtSecSysGrpMembObj readSecSysGrpMemb( ICFKeyHash384 SecSysGrpId,
		String LoginId,
		boolean forceRead );

	ISecureProtSecSysGrpMembObj readCachedSecSysGrpMemb( ISecureProtSecSysGrpMembPKey pkey );

	public void reallyDeepDisposeSecSysGrpMemb( ISecureProtSecSysGrpMembObj obj );

	void deepDisposeSecSysGrpMemb( ISecureProtSecSysGrpMembPKey pkey );

	/**
	 *	Internal use only.
	 */
	ISecureProtSecSysGrpMembObj lockSecSysGrpMemb( ISecureProtSecSysGrpMembPKey pkey );

	/**
	 *	Return a sorted list of all the SecSysGrpMemb-derived instances in the database.
	 *
	 *	@return	List of ISecureProtSecSysGrpMembObj instance, sorted by their primary keys, which
	 *		may include an empty set.
	 */
	List<ISecureProtSecSysGrpMembObj> readAllSecSysGrpMemb();

	/**
	 *	Return a sorted map of all the SecSysGrpMemb-derived instances in the database.
	 *
	 *	@return	List of ISecureProtSecSysGrpMembObj instance, sorted by their primary keys, which
	 *		may include an empty set.
	 */
	List<ISecureProtSecSysGrpMembObj> readAllSecSysGrpMemb( boolean forceRead );

	List<ISecureProtSecSysGrpMembObj> readCachedAllSecSysGrpMemb();

	/**
	 *	Get the ISecureProtSecSysGrpMembObj instance for the primary key attributes.
	 *
	 *	@param	SecSysGrpId	The SecSysGrpMemb key attribute of the instance generating the id.
	 *
	 *	@param	LoginId	The SecSysGrpMemb key attribute of the instance generating the id.
	 *
	 *	@return	ISecureProtSecSysGrpMembObj cached instance for the primary key, or
	 *		null if no such instance exists.
	 */
	ISecureProtSecSysGrpMembObj readSecSysGrpMembByIdIdx( ICFKeyHash384 SecSysGrpId,
		String LoginId );

	/**
	 *	Get the ISecureProtSecSysGrpMembObj instance for the primary key attributes.
	 *
	 *	@param	SecSysGrpId	The SecSysGrpMemb key attribute of the instance generating the id.
	 *
	 *	@param	LoginId	The SecSysGrpMemb key attribute of the instance generating the id.
	 *
	 *	@return	ISecureProtSecSysGrpMembObj refreshed instance for the primary key, or
	 *		null if no such instance exists.
	 */
	ISecureProtSecSysGrpMembObj readSecSysGrpMembByIdIdx( ICFKeyHash384 SecSysGrpId,
		String LoginId,
		boolean forceRead );

	/**
	 *	Get the map of List<ISecureProtSecSysGrpMembObj> instances sorted by their primary keys for the duplicate SysGrpIdx key.
	 *
	 *	@param	SecSysGrpId	The SecSysGrpMemb key attribute of the instance generating the id.
	 *
	 *	@return	List of List<ISecureProtSecSysGrpMembObj> cached instances sorted by their primary keys for the duplicate SysGrpIdx key,
	 *		which may be an empty set.
	 */
	List<ISecureProtSecSysGrpMembObj> readSecSysGrpMembBySysGrpIdx( ICFKeyHash384 SecSysGrpId );

	/**
	 *	Get the map of List<ISecureProtSecSysGrpMembObj> instances sorted by their primary keys for the duplicate SysGrpIdx key.
	 *
	 *	@param	SecSysGrpId	The SecSysGrpMemb key attribute of the instance generating the id.
	 *
	 *	@return	List of List<ISecureProtSecSysGrpMembObj> cached instances sorted by their primary keys for the duplicate SysGrpIdx key,
	 *		which may be an empty set.
	 */
	List<ISecureProtSecSysGrpMembObj> readSecSysGrpMembBySysGrpIdx( ICFKeyHash384 SecSysGrpId,
		boolean forceRead );

	/**
	 *	Get the map of List<ISecureProtSecSysGrpMembObj> instances sorted by their primary keys for the duplicate LoginIdx key.
	 *
	 *	@param	LoginId	The SecSysGrpMemb key attribute of the instance generating the id.
	 *
	 *	@return	List of List<ISecureProtSecSysGrpMembObj> cached instances sorted by their primary keys for the duplicate LoginIdx key,
	 *		which may be an empty set.
	 */
	List<ISecureProtSecSysGrpMembObj> readSecSysGrpMembByLoginIdx( String LoginId );

	/**
	 *	Get the map of List<ISecureProtSecSysGrpMembObj> instances sorted by their primary keys for the duplicate LoginIdx key.
	 *
	 *	@param	LoginId	The SecSysGrpMemb key attribute of the instance generating the id.
	 *
	 *	@return	List of List<ISecureProtSecSysGrpMembObj> cached instances sorted by their primary keys for the duplicate LoginIdx key,
	 *		which may be an empty set.
	 */
	List<ISecureProtSecSysGrpMembObj> readSecSysGrpMembByLoginIdx( String LoginId,
		boolean forceRead );

	ISecureProtSecSysGrpMembObj readCachedSecSysGrpMembByIdIdx( ICFKeyHash384 SecSysGrpId,
		String LoginId );

	List<List<ISecureProtSecSysGrpMembObj>> readCachedSecSysGrpMembBySysGrpIdx( ICFKeyHash384 SecSysGrpId );

	List<List<ISecureProtSecSysGrpMembObj>> readCachedSecSysGrpMembByLoginIdx( String LoginId );

	void deepDisposeSecSysGrpMembByIdIdx( ICFKeyHash384 SecSysGrpId,
		String LoginId );

	void deepDisposeSecSysGrpMembBySysGrpIdx( ICFKeyHash384 SecSysGrpId );

	void deepDisposeSecSysGrpMembByLoginIdx( String LoginId );

	/**
	 *	Internal use only.
	 */
	ISecureProtSecSysGrpMembObj updateSecSysGrpMemb( ISecureProtSecSysGrpMembObj Obj );

	/**
	 *	Internal use only.
	 */
	void deleteSecSysGrpMemb( ISecureProtSecSysGrpMembObj Obj );

	/**
	 *	Internal use only.
	 *
	 *	@param	SecSysGrpId	The SecSysGrpMemb key attribute of the instance generating the id.
	 *
	 *	@param	LoginId	The SecSysGrpMemb key attribute of the instance generating the id.
	 */
	void deleteSecSysGrpMembByIdIdx( ICFKeyHash384 SecSysGrpId,
		String LoginId );

	/**
	 *	Internal use only.
	 *
	 *	@param	SecSysGrpId	The SecSysGrpMemb key attribute of the instance generating the id.
	 */
	void deleteSecSysGrpMembBySysGrpIdx( ICFKeyHash384 SecSysGrpId );

	/**
	 *	Internal use only.
	 *
	 *	@param	LoginId	The SecSysGrpMemb key attribute of the instance generating the id.
	 */
	void deleteSecSysGrpMembByLoginIdx( String LoginId );
}
