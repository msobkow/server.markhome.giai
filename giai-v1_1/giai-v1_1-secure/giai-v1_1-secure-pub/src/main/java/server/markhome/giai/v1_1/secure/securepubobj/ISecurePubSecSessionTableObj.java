// Description: Java 25 Public Table Object interface for SecurePub.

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
import server.markhome.giai.v1_1.internet.internetpub.*;
import server.markhome.giai.v1_1.secure.securepub.*;
import server.markhome.giai.v1_1.secure.securepubobj.*;
import server.markhome.giai.v1_1.internet.internetpubobj.*;

public interface ISecurePubSecSessionTableObj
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
	 *	Instantiate a new SecSession instance.
	 *
	 *	@return	A new instance.
	 */
	ISecurePubSecSessionObj newInstance();

	/**
	 *	Instantiate a new SecSession edition of the specified SecSession instance.
	 *
	 *	@return	A new edition.
	 */
	ISecurePubSecSessionEditObj newEditInstance( ISecurePubSecSessionObj orig );

	/**
	 *	Construct an appropriate subclass instance based on the specified class code.
	 *
	 *	@param	backingClassCode	The backing store class code used to identify the proposed instance class.
	 *
	 *	@return	ISecurePubSecSessionObj instance, which may be a subclass of a SecSession instance.
	 */
	ISecurePubSecSessionObj constructByClassCode( int backingClassCode );

	/**
	 *	Internal use only.
	 */
	ISecurePubSecSessionObj realiseSecSession( ISecurePubSecSessionObj Obj );

	/**
	 *	Internal use only.
	 */
	ISecurePubSecSessionObj createSecSession( ISecurePubSecSessionObj Obj );

	/**
	 *	Read a SecSession-derived instance by it's primary key.
	 *
	 *	@param	pkey	The primary key identifying the instance to read.
	 *
	 *	@return	The SecSession-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	ISecurePubSecSessionObj readSecSession( ICFKeyHash384 pkey );

	/**
	 *	Read a SecSession-derived instance by it's primary key.
	 *
	 *	@param	pkey	The primary key identifying the instance to read.
	 *
	 *	@return	The SecSession-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	ISecurePubSecSessionObj readSecSession( ICFKeyHash384 pkey,
		boolean forceRead );

	ISecurePubSecSessionObj readCachedSecSession( ICFKeyHash384 pkey );

	public void reallyDeepDisposeSecSession( ISecurePubSecSessionObj obj );

	void deepDisposeSecSession( ICFKeyHash384 pkey );

	/**
	 *	Internal use only.
	 */
	ISecurePubSecSessionObj lockSecSession( ICFKeyHash384 pkey );

	/**
	 *	Return a sorted list of all the SecSession-derived instances in the database.
	 *
	 *	@return	List of ISecurePubSecSessionObj instance, sorted by their primary keys, which
	 *		may include an empty set.
	 */
	List<ISecurePubSecSessionObj> readAllSecSession();

	/**
	 *	Return a sorted map of all the SecSession-derived instances in the database.
	 *
	 *	@return	List of ISecurePubSecSessionObj instance, sorted by their primary keys, which
	 *		may include an empty set.
	 */
	List<ISecurePubSecSessionObj> readAllSecSession( boolean forceRead );

	List<ISecurePubSecSessionObj> readCachedAllSecSession();

	/**
	 *	Get the SecurePubSecSessionObj instance for the primary key attributes.
	 *
	 *	@param	SecSessionId	The SecSession key attribute of the instance generating the id.
	 *
	 *	@return	SecurePubSecSessionObj cached instance for the primary key, or
	 *		null if no such instance exists.
	 */
	ISecurePubSecSessionObj readSecSessionByIdIdx( CFDbKeyHash384 SecSessionId );

	/**
	 *	Get the SecurePubSecSessionObj instance for the primary key attributes.
	 *
	 *	@param	SecSessionId	The SecSession key attribute of the instance generating the id.
	 *
	 *	@return	SecurePubSecSessionObj refreshed instance for the primary key, or
	 *		null if no such instance exists.
	 */
	ISecurePubSecSessionObj readSecSessionByIdIdx( CFDbKeyHash384 SecSessionId,
		boolean forceRead );

	/**
	 *	Get the map of SecurePubSecSessionObj instances sorted by their primary keys for the duplicate SecUserIdx key.
	 *
	 *	@param	SecUserId	The SecSession key attribute of the instance generating the id.
	 *
	 *	@return	List of SecurePubSecSessionObj cached instances sorted by their primary keys for the duplicate SecUserIdx key,
	 *		which may be an empty set.
	 */
	List<ISecurePubSecSessionObj> readSecSessionBySecUserIdx( CFDbKeyHash384 SecUserId );

	/**
	 *	Get the map of SecurePubSecSessionObj instances sorted by their primary keys for the duplicate SecUserIdx key.
	 *
	 *	@param	SecUserId	The SecSession key attribute of the instance generating the id.
	 *
	 *	@return	List of SecurePubSecSessionObj cached instances sorted by their primary keys for the duplicate SecUserIdx key,
	 *		which may be an empty set.
	 */
	List<ISecurePubSecSessionObj> readSecSessionBySecUserIdx( CFDbKeyHash384 SecUserId,
		boolean forceRead );

	/**
	 *	Get the SecurePubSecSessionObj instance for the unique StartIdx key.
	 *
	 *	@param	SecUserId	The SecSession key attribute of the instance generating the id.
	 *
	 *	@param	Start	The SecSession key attribute of the instance generating the id.
	 *
	 *	@return	SecurePubSecSessionObj cached instance for the unique StartIdx key, or
	 *		null if no such instance exists.
	 */
	ISecurePubSecSessionObj readSecSessionByStartIdx(CFDbKeyHash384 SecUserId,
		LocalDateTime Start );

	/**
	 *	Get the SecurePubSecSessionObj instance for the unique StartIdx key.
	 *
	 *	@param	SecUserId	The SecSession key attribute of the instance generating the id.
	 *
	 *	@param	Start	The SecSession key attribute of the instance generating the id.
	 *
	 *	@return	SecurePubSecSessionObj refreshed instance for the unique StartIdx key, or
	 *		null if no such instance exists.
	 */
	ISecurePubSecSessionObj readSecSessionByStartIdx(CFDbKeyHash384 SecUserId,
		LocalDateTime Start,
		boolean forceRead );

	/**
	 *	Get the map of SecurePubSecSessionObj instances sorted by their primary keys for the duplicate FinishIdx key.
	 *
	 *	@param	SecUserId	The SecSession key attribute of the instance generating the id.
	 *
	 *	@param	Finish	The SecSession key attribute of the instance generating the id.
	 *
	 *	@return	List of SecurePubSecSessionObj cached instances sorted by their primary keys for the duplicate FinishIdx key,
	 *		which may be an empty set.
	 */
	List<ISecurePubSecSessionObj> readSecSessionByFinishIdx( CFDbKeyHash384 SecUserId,
		LocalDateTime Finish );

	/**
	 *	Get the map of SecurePubSecSessionObj instances sorted by their primary keys for the duplicate FinishIdx key.
	 *
	 *	@param	SecUserId	The SecSession key attribute of the instance generating the id.
	 *
	 *	@param	Finish	The SecSession key attribute of the instance generating the id.
	 *
	 *	@return	List of SecurePubSecSessionObj cached instances sorted by their primary keys for the duplicate FinishIdx key,
	 *		which may be an empty set.
	 */
	List<ISecurePubSecSessionObj> readSecSessionByFinishIdx( CFDbKeyHash384 SecUserId,
		LocalDateTime Finish,
		boolean forceRead );

	ISecurePubSecSessionObj readCachedSecSessionByIdIdx( CFDbKeyHash384 SecSessionId );

	List<ISecurePubSecSessionObj> readCachedSecSessionBySecUserIdx( CFDbKeyHash384 SecUserId );

	ISecurePubSecSessionObj readCachedSecSessionByStartIdx( CFDbKeyHash384 SecUserId,
		LocalDateTime Start );

	List<ISecurePubSecSessionObj> readCachedSecSessionByFinishIdx( CFDbKeyHash384 SecUserId,
		LocalDateTime Finish );

	void deepDisposeSecSessionByIdIdx( CFDbKeyHash384 SecSessionId );

	void deepDisposeSecSessionBySecUserIdx( CFDbKeyHash384 SecUserId );

	void deepDisposeSecSessionByStartIdx( CFDbKeyHash384 SecUserId,
		LocalDateTime Start );

	void deepDisposeSecSessionByFinishIdx( CFDbKeyHash384 SecUserId,
		LocalDateTime Finish );

	/**
	 *	Internal use only.
	 */
	ISecurePubSecSessionObj updateSecSession( ISecurePubSecSessionObj Obj );

	/**
	 *	Internal use only.
	 */
	void deleteSecSession( ISecurePubSecSessionObj Obj );

	/**
	 *	Internal use only.
	 *
	 *	@param	SecSessionId	The SecSession key attribute of the instance generating the id.
	 */
	void deleteSecSessionByIdIdx( CFDbKeyHash384 SecSessionId );

	/**
	 *	Internal use only.
	 *
	 *	@param	SecUserId	The SecSession key attribute of the instance generating the id.
	 */
	void deleteSecSessionBySecUserIdx( CFDbKeyHash384 SecUserId );

	/**
	 *	Internal use only.
	 *
	 *	@param	SecUserId	The SecSession key attribute of the instance generating the id.
	 *
	 *	@param	Start	The SecSession key attribute of the instance generating the id.
	 */
	void deleteSecSessionByStartIdx(CFDbKeyHash384 SecUserId,
		LocalDateTime Start );

	/**
	 *	Internal use only.
	 *
	 *	@param	SecUserId	The SecSession key attribute of the instance generating the id.
	 *
	 *	@param	Finish	The SecSession key attribute of the instance generating the id.
	 */
	void deleteSecSessionByFinishIdx( CFDbKeyHash384 SecUserId,
		LocalDateTime Finish );
}
