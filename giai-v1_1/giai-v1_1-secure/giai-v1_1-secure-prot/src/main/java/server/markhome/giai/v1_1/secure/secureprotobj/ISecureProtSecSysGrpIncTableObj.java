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

public interface ISecureProtSecSysGrpIncTableObj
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
	 *	Instantiate a new SecSysGrpInc instance.
	 *
	 *	@return	A new instance.
	 */
	ISecureProtSecSysGrpIncObj newInstance();

	/**
	 *	Instantiate a new SecSysGrpInc edition of the specified SecSysGrpInc instance.
	 *
	 *	@return	A new edition.
	 */
	ISecureProtSecSysGrpIncEditObj newEditInstance( ISecureProtSecSysGrpIncObj orig );

	/**
	 *	Construct an appropriate subclass instance based on the specified class code.
	 *
	 *	@param	backingClassCode	The backing store class code used to identify the proposed instance class.
	 *
	 *	@return	ISecureProtSecSysGrpIncEditObj instance, which may be a subclass of a SecSysGrpInc instance.
	 */
	ISecureProtSecSysGrpIncObj constructByClassCode( int backingClassCode );

	/**
	 *	Internal use only.
	 */
	ISecureProtSecSysGrpIncObj realiseSecSysGrpInc( ISecureProtSecSysGrpIncObj Obj );

	/**
	 *	Internal use only.
	 */
	ISecureProtSecSysGrpIncObj createSecSysGrpInc( ISecureProtSecSysGrpIncObj Obj );

	/**
	 *	Read a SecSysGrpInc-derived instance by it's primary key.
	 *
	 *	@param	pkey	The primary key identifying the instance to read.
	 *
	 *	@return	The SecSysGrpInc-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	ISecureProtSecSysGrpIncObj readSecSysGrpInc( ISecureProtSecSysGrpIncPKey pkey );

	/**
	 *	Read a SecSysGrpInc-derived instance by it's primary key.
	 *
	 *	@param	pkey	The primary key identifying the instance to read.
	 *
	 *	@return	The SecSysGrpInc-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	ISecureProtSecSysGrpIncObj readSecSysGrpInc( ISecureProtSecSysGrpIncPKey pkey,
		boolean forceRead );

	/**
	 *	Read a SecSysGrpInc-derived instance by it's primary key.
	 *
	 *	@return	The SecSysGrpInc-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	ISecureProtSecSysGrpIncObj readSecSysGrpInc( ICFKeyHash384 SecSysGrpId,
		String InclName );

	/**
	 *	Read a SecSysGrpInc-derived instance by it's primary key.
	 *
	 *	@return	The SecSysGrpInc-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	ISecureProtSecSysGrpIncObj readSecSysGrpInc( ICFKeyHash384 SecSysGrpId,
		String InclName,
		boolean forceRead );

	ISecureProtSecSysGrpIncObj readCachedSecSysGrpInc( ISecureProtSecSysGrpIncPKey pkey );

	public void reallyDeepDisposeSecSysGrpInc( ISecureProtSecSysGrpIncObj obj );

	void deepDisposeSecSysGrpInc( ISecureProtSecSysGrpIncPKey pkey );

	/**
	 *	Internal use only.
	 */
	ISecureProtSecSysGrpIncObj lockSecSysGrpInc( ISecureProtSecSysGrpIncPKey pkey );

	/**
	 *	Return a sorted list of all the SecSysGrpInc-derived instances in the database.
	 *
	 *	@return	List of ISecureProtSecSysGrpIncObj instance, sorted by their primary keys, which
	 *		may include an empty set.
	 */
	List<ISecureProtSecSysGrpIncObj> readAllSecSysGrpInc();

	/**
	 *	Return a sorted map of all the SecSysGrpInc-derived instances in the database.
	 *
	 *	@return	List of ISecureProtSecSysGrpIncObj instance, sorted by their primary keys, which
	 *		may include an empty set.
	 */
	List<ISecureProtSecSysGrpIncObj> readAllSecSysGrpInc( boolean forceRead );

	List<ISecureProtSecSysGrpIncObj> readCachedAllSecSysGrpInc();

	/**
	 *	Get the ISecureProtSecSysGrpIncObj instance for the primary key attributes.
	 *
	 *	@param	SecSysGrpId	The SecSysGrpInc key attribute of the instance generating the id.
	 *
	 *	@param	InclName	The SecSysGrpInc key attribute of the instance generating the id.
	 *
	 *	@return	ISecureProtSecSysGrpIncObj cached instance for the primary key, or
	 *		null if no such instance exists.
	 */
	ISecureProtSecSysGrpIncObj readSecSysGrpIncByIdIdx( ICFKeyHash384 SecSysGrpId,
		String InclName );

	/**
	 *	Get the ISecureProtSecSysGrpIncObj instance for the primary key attributes.
	 *
	 *	@param	SecSysGrpId	The SecSysGrpInc key attribute of the instance generating the id.
	 *
	 *	@param	InclName	The SecSysGrpInc key attribute of the instance generating the id.
	 *
	 *	@return	ISecureProtSecSysGrpIncObj refreshed instance for the primary key, or
	 *		null if no such instance exists.
	 */
	ISecureProtSecSysGrpIncObj readSecSysGrpIncByIdIdx( ICFKeyHash384 SecSysGrpId,
		String InclName,
		boolean forceRead );

	/**
	 *	Get the map of List<ISecureProtSecSysGrpIncObj> instances sorted by their primary keys for the duplicate SysGrpIdx key.
	 *
	 *	@param	SecSysGrpId	The SecSysGrpInc key attribute of the instance generating the id.
	 *
	 *	@return	List of List<ISecureProtSecSysGrpIncObj> cached instances sorted by their primary keys for the duplicate SysGrpIdx key,
	 *		which may be an empty set.
	 */
	List<ISecureProtSecSysGrpIncObj> readSecSysGrpIncBySysGrpIdx( ICFKeyHash384 SecSysGrpId );

	/**
	 *	Get the map of List<ISecureProtSecSysGrpIncObj> instances sorted by their primary keys for the duplicate SysGrpIdx key.
	 *
	 *	@param	SecSysGrpId	The SecSysGrpInc key attribute of the instance generating the id.
	 *
	 *	@return	List of List<ISecureProtSecSysGrpIncObj> cached instances sorted by their primary keys for the duplicate SysGrpIdx key,
	 *		which may be an empty set.
	 */
	List<ISecureProtSecSysGrpIncObj> readSecSysGrpIncBySysGrpIdx( ICFKeyHash384 SecSysGrpId,
		boolean forceRead );

	/**
	 *	Get the map of List<ISecureProtSecSysGrpIncObj> instances sorted by their primary keys for the duplicate NameIdx key.
	 *
	 *	@param	InclName	The SecSysGrpInc key attribute of the instance generating the id.
	 *
	 *	@return	List of List<ISecureProtSecSysGrpIncObj> cached instances sorted by their primary keys for the duplicate NameIdx key,
	 *		which may be an empty set.
	 */
	List<ISecureProtSecSysGrpIncObj> readSecSysGrpIncByNameIdx( String InclName );

	/**
	 *	Get the map of List<ISecureProtSecSysGrpIncObj> instances sorted by their primary keys for the duplicate NameIdx key.
	 *
	 *	@param	InclName	The SecSysGrpInc key attribute of the instance generating the id.
	 *
	 *	@return	List of List<ISecureProtSecSysGrpIncObj> cached instances sorted by their primary keys for the duplicate NameIdx key,
	 *		which may be an empty set.
	 */
	List<ISecureProtSecSysGrpIncObj> readSecSysGrpIncByNameIdx( String InclName,
		boolean forceRead );

	ISecureProtSecSysGrpIncObj readCachedSecSysGrpIncByIdIdx( ICFKeyHash384 SecSysGrpId,
		String InclName );

	List<List<ISecureProtSecSysGrpIncObj>> readCachedSecSysGrpIncBySysGrpIdx( ICFKeyHash384 SecSysGrpId );

	List<List<ISecureProtSecSysGrpIncObj>> readCachedSecSysGrpIncByNameIdx( String InclName );

	void deepDisposeSecSysGrpIncByIdIdx( ICFKeyHash384 SecSysGrpId,
		String InclName );

	void deepDisposeSecSysGrpIncBySysGrpIdx( ICFKeyHash384 SecSysGrpId );

	void deepDisposeSecSysGrpIncByNameIdx( String InclName );

	/**
	 *	Internal use only.
	 */
	ISecureProtSecSysGrpIncObj updateSecSysGrpInc( ISecureProtSecSysGrpIncObj Obj );

	/**
	 *	Internal use only.
	 */
	void deleteSecSysGrpInc( ISecureProtSecSysGrpIncObj Obj );

	/**
	 *	Internal use only.
	 *
	 *	@param	SecSysGrpId	The SecSysGrpInc key attribute of the instance generating the id.
	 *
	 *	@param	InclName	The SecSysGrpInc key attribute of the instance generating the id.
	 */
	void deleteSecSysGrpIncByIdIdx( ICFKeyHash384 SecSysGrpId,
		String InclName );

	/**
	 *	Internal use only.
	 *
	 *	@param	SecSysGrpId	The SecSysGrpInc key attribute of the instance generating the id.
	 */
	void deleteSecSysGrpIncBySysGrpIdx( ICFKeyHash384 SecSysGrpId );

	/**
	 *	Internal use only.
	 *
	 *	@param	InclName	The SecSysGrpInc key attribute of the instance generating the id.
	 */
	void deleteSecSysGrpIncByNameIdx( String InclName );
}
