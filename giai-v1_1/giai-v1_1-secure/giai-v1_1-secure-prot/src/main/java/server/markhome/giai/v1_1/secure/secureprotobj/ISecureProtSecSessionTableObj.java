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

public interface ISecureProtSecSessionTableObj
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
	 *	Instantiate a new SecSession instance.
	 *
	 *	@return	A new instance.
	 */
	ISecureProtSecSessionObj newInstance();

	/**
	 *	Instantiate a new SecSession edition of the specified SecSession instance.
	 *
	 *	@return	A new edition.
	 */
	ISecureProtSecSessionEditObj newEditInstance( ISecureProtSecSessionObj orig );

	/**
	 *	Construct an appropriate subclass instance based on the specified class code.
	 *
	 *	@param	backingClassCode	The backing store class code used to identify the proposed instance class.
	 *
	 *	@return	ISecureProtSecSessionEditObj instance, which may be a subclass of a SecSession instance.
	 */
	ISecureProtSecSessionObj constructByClassCode( int backingClassCode );

	/**
	 *	Internal use only.
	 */
	ISecureProtSecSessionObj realiseSecSession( ISecureProtSecSessionObj Obj );

	/**
	 *	Internal use only.
	 */
	ISecureProtSecSessionObj createSecSession( ISecureProtSecSessionObj Obj );

	/**
	 *	Read a SecSession-derived instance by it's primary key.
	 *
	 *	@param	pkey	The primary key identifying the instance to read.
	 *
	 *	@return	The SecSession-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	ISecureProtSecSessionObj readSecSession( CFDbKeyHash384 pkey );

	/**
	 *	Read a SecSession-derived instance by it's primary key.
	 *
	 *	@param	pkey	The primary key identifying the instance to read.
	 *
	 *	@return	The SecSession-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	ISecureProtSecSessionObj readSecSession( CFDbKeyHash384 pkey,
		boolean forceRead );

	ISecureProtSecSessionObj readCachedSecSession( CFDbKeyHash384 pkey );

	public void reallyDeepDisposeSecSession( ISecureProtSecSessionObj obj );

	void deepDisposeSecSession( CFDbKeyHash384 pkey );

	/**
	 *	Internal use only.
	 */
	ISecureProtSecSessionObj lockSecSession( CFDbKeyHash384 pkey );

	/**
	 *	Return a sorted list of all the SecSession-derived instances in the database.
	 *
	 *	@return	List of ISecureProtSecSessionObj instance, sorted by their primary keys, which
	 *		may include an empty set.
	 */
	List<ISecureProtSecSessionObj> readAllSecSession();

	/**
	 *	Return a sorted map of all the SecSession-derived instances in the database.
	 *
	 *	@return	List of ISecureProtSecSessionObj instance, sorted by their primary keys, which
	 *		may include an empty set.
	 */
	List<ISecureProtSecSessionObj> readAllSecSession( boolean forceRead );

	List<ISecureProtSecSessionObj> readCachedAllSecSession();

	/**
	 *	Get the ISecureProtSecSessionObj instance for the primary key attributes.
	 *
	 *	@param	SecSessionId	The SecSession key attribute of the instance generating the id.
	 *
	 *	@return	ISecureProtSecSessionObj cached instance for the primary key, or
	 *		null if no such instance exists.
	 */
	ISecureProtSecSessionObj readSecSessionByIdIdx( ICFKeyHash384 SecSessionId );

	/**
	 *	Get the ISecureProtSecSessionObj instance for the primary key attributes.
	 *
	 *	@param	SecSessionId	The SecSession key attribute of the instance generating the id.
	 *
	 *	@return	ISecureProtSecSessionObj refreshed instance for the primary key, or
	 *		null if no such instance exists.
	 */
	ISecureProtSecSessionObj readSecSessionByIdIdx( ICFKeyHash384 SecSessionId,
		boolean forceRead );

	/**
	 *	Get the map of List<ISecureProtSecSessionObj> instances sorted by their primary keys for the duplicate SecUserIdx key.
	 *
	 *	@param	SecUserId	The SecSession key attribute of the instance generating the id.
	 *
	 *	@return	List of List<ISecureProtSecSessionObj> cached instances sorted by their primary keys for the duplicate SecUserIdx key,
	 *		which may be an empty set.
	 */
	List<ISecureProtSecSessionObj> readSecSessionBySecUserIdx( ICFKeyHash384 SecUserId );

	/**
	 *	Get the map of List<ISecureProtSecSessionObj> instances sorted by their primary keys for the duplicate SecUserIdx key.
	 *
	 *	@param	SecUserId	The SecSession key attribute of the instance generating the id.
	 *
	 *	@return	List of List<ISecureProtSecSessionObj> cached instances sorted by their primary keys for the duplicate SecUserIdx key,
	 *		which may be an empty set.
	 */
	List<ISecureProtSecSessionObj> readSecSessionBySecUserIdx( ICFKeyHash384 SecUserId,
		boolean forceRead );

	/**
	 *	Get the ISecureProtSecSessionObj instance for the unique StartIdx key.
	 *
	 *	@param	SecUserId	The SecSession key attribute of the instance generating the id.
	 *
	 *	@param	Start	The SecSession key attribute of the instance generating the id.
	 *
	 *	@return	ISecureProtSecSessionObj cached instance for the unique StartIdx key, or
	 *		null if no such instance exists.
	 */
	ISecureProtSecSessionObj readSecSessionByStartIdx(ICFKeyHash384 SecUserId,
		LocalDateTime Start );

	/**
	 *	Get the ISecureProtSecSessionObj instance for the unique StartIdx key.
	 *
	 *	@param	SecUserId	The SecSession key attribute of the instance generating the id.
	 *
	 *	@param	Start	The SecSession key attribute of the instance generating the id.
	 *
	 *	@return	ISecureProtSecSessionObj refreshed instance for the unique StartIdx key, or
	 *		null if no such instance exists.
	 */
	ISecureProtSecSessionObj readSecSessionByStartIdx(ICFKeyHash384 SecUserId,
		LocalDateTime Start,
		boolean forceRead );

	/**
	 *	Get the map of List<ISecureProtSecSessionObj> instances sorted by their primary keys for the duplicate FinishIdx key.
	 *
	 *	@param	SecUserId	The SecSession key attribute of the instance generating the id.
	 *
	 *	@param	Finish	The SecSession key attribute of the instance generating the id.
	 *
	 *	@return	List of List<ISecureProtSecSessionObj> cached instances sorted by their primary keys for the duplicate FinishIdx key,
	 *		which may be an empty set.
	 */
	List<ISecureProtSecSessionObj> readSecSessionByFinishIdx( ICFKeyHash384 SecUserId,
		LocalDateTime Finish );

	/**
	 *	Get the map of List<ISecureProtSecSessionObj> instances sorted by their primary keys for the duplicate FinishIdx key.
	 *
	 *	@param	SecUserId	The SecSession key attribute of the instance generating the id.
	 *
	 *	@param	Finish	The SecSession key attribute of the instance generating the id.
	 *
	 *	@return	List of List<ISecureProtSecSessionObj> cached instances sorted by their primary keys for the duplicate FinishIdx key,
	 *		which may be an empty set.
	 */
	List<ISecureProtSecSessionObj> readSecSessionByFinishIdx( ICFKeyHash384 SecUserId,
		LocalDateTime Finish,
		boolean forceRead );

	/**
	 *	Get the map of List<ISecureProtSecSessionObj> instances sorted by their primary keys for the duplicate SecProxyIdx key.
	 *
	 *	@param	SecProxyId	The SecSession key attribute of the instance generating the id.
	 *
	 *	@return	List of List<ISecureProtSecSessionObj> cached instances sorted by their primary keys for the duplicate SecProxyIdx key,
	 *		which may be an empty set.
	 */
	List<ISecureProtSecSessionObj> readSecSessionBySecProxyIdx( CFDbKeyHash384 SecProxyId );

	/**
	 *	Get the map of List<ISecureProtSecSessionObj> instances sorted by their primary keys for the duplicate SecProxyIdx key.
	 *
	 *	@param	SecProxyId	The SecSession key attribute of the instance generating the id.
	 *
	 *	@return	List of List<ISecureProtSecSessionObj> cached instances sorted by their primary keys for the duplicate SecProxyIdx key,
	 *		which may be an empty set.
	 */
	List<ISecureProtSecSessionObj> readSecSessionBySecProxyIdx( CFDbKeyHash384 SecProxyId,
		boolean forceRead );

	ISecureProtSecSessionObj readCachedSecSessionByIdIdx( ICFKeyHash384 SecSessionId );

	List<List<ISecureProtSecSessionObj>> readCachedSecSessionBySecUserIdx( ICFKeyHash384 SecUserId );

	ISecureProtSecSessionObj readCachedSecSessionByStartIdx( ICFKeyHash384 SecUserId,
		LocalDateTime Start );

	List<List<ISecureProtSecSessionObj>> readCachedSecSessionByFinishIdx( ICFKeyHash384 SecUserId,
		LocalDateTime Finish );

	List<List<ISecureProtSecSessionObj>> readCachedSecSessionBySecProxyIdx( CFDbKeyHash384 SecProxyId );

	void deepDisposeSecSessionByIdIdx( ICFKeyHash384 SecSessionId );

	void deepDisposeSecSessionBySecUserIdx( ICFKeyHash384 SecUserId );

	void deepDisposeSecSessionByStartIdx( ICFKeyHash384 SecUserId,
		LocalDateTime Start );

	void deepDisposeSecSessionByFinishIdx( ICFKeyHash384 SecUserId,
		LocalDateTime Finish );

	void deepDisposeSecSessionBySecProxyIdx( CFDbKeyHash384 SecProxyId );

	/**
	 *	Internal use only.
	 */
	ISecureProtSecSessionObj updateSecSession( ISecureProtSecSessionObj Obj );

	/**
	 *	Internal use only.
	 */
	void deleteSecSession( ISecureProtSecSessionObj Obj );

	/**
	 *	Internal use only.
	 *
	 *	@param	SecSessionId	The SecSession key attribute of the instance generating the id.
	 */
	void deleteSecSessionByIdIdx( ICFKeyHash384 SecSessionId );

	/**
	 *	Internal use only.
	 *
	 *	@param	SecUserId	The SecSession key attribute of the instance generating the id.
	 */
	void deleteSecSessionBySecUserIdx( ICFKeyHash384 SecUserId );

	/**
	 *	Internal use only.
	 *
	 *	@param	SecUserId	The SecSession key attribute of the instance generating the id.
	 *
	 *	@param	Start	The SecSession key attribute of the instance generating the id.
	 */
	void deleteSecSessionByStartIdx(ICFKeyHash384 SecUserId,
		LocalDateTime Start );

	/**
	 *	Internal use only.
	 *
	 *	@param	SecUserId	The SecSession key attribute of the instance generating the id.
	 *
	 *	@param	Finish	The SecSession key attribute of the instance generating the id.
	 */
	void deleteSecSessionByFinishIdx( ICFKeyHash384 SecUserId,
		LocalDateTime Finish );

	/**
	 *	Internal use only.
	 *
	 *	@param	SecProxyId	The SecSession key attribute of the instance generating the id.
	 */
	void deleteSecSessionBySecProxyIdx( CFDbKeyHash384 SecProxyId );
}
