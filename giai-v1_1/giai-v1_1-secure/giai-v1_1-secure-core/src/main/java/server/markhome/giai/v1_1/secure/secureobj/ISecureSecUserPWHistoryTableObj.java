// Description: Java 25 Table Object interface for Secure.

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
import server.markhome.giai.v1_1.internet.internetpub.*;
import server.markhome.giai.v1_1.secure.securepub.*;
import server.markhome.giai.v1_1.secure.secureprot.*;
import server.markhome.giai.v1_1.secure.secure.*;
import server.markhome.giai.v1_1.secure.securepubobj.*;
import server.markhome.giai.v1_1.internet.internetpubobj.*;
import server.markhome.giai.v1_1.secure.securepubobj.*;
import server.markhome.giai.v1_1.secure.secureprotobj.*;

public interface ISecureSecUserPWHistoryTableObj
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
	 *	Instantiate a new SecUserPWHistory instance.
	 *
	 *	@return	A new instance.
	 */
	ISecureSecUserPWHistoryObj newInstance();

	/**
	 *	Instantiate a new SecUserPWHistory edition of the specified SecUserPWHistory instance.
	 *
	 *	@return	A new edition.
	 */
	ISecureSecUserPWHistoryEditObj newEditInstance( ISecureSecUserPWHistoryObj orig );

	/**
	 *	Construct an appropriate subclass instance based on the specified class code.
	 *
	 *	@param	backingClassCode	The backing store class code used to identify the proposed instance class.
	 *
	 *	@return	ISecureSecUserPWHistoryObj instance, which may be a subclass of a SecUserPWHistory instance.
	 */
	ISecureSecUserPWHistoryObj constructByClassCode( int backingClassCode );

	/**
	 *	Internal use only.
	 */
	ISecureSecUserPWHistoryObj realiseSecUserPWHistory( ISecureSecUserPWHistoryObj Obj );

	/**
	 *	Internal use only.
	 */
	ISecureSecUserPWHistoryObj createSecUserPWHistory( ISecureSecUserPWHistoryObj Obj );

	/**
	 *	Read a SecUserPWHistory-derived instance by it's primary key.
	 *
	 *	@param	pkey	The primary key identifying the instance to read.
	 *
	 *	@return	The SecUserPWHistory-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	ISecureSecUserPWHistoryObj readSecUserPWHistory( ISecureSecUserPWHistoryPKey pkey );

	/**
	 *	Read a SecUserPWHistory-derived instance by it's primary key.
	 *
	 *	@param	pkey	The primary key identifying the instance to read.
	 *
	 *	@return	The SecUserPWHistory-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	ISecureSecUserPWHistoryObj readSecUserPWHistory( ISecureSecUserPWHistoryPKey pkey,
		boolean forceRead );

	/**
	 *	Read a SecUserPWHistory-derived instance by it's primary key.
	 *
	 *	@return	The SecUserPWHistory-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	ISecureSecUserPWHistoryObj readSecUserPWHistory( ICFKeyHash384 SecUserId,
		LocalDateTime PWSetStamp );

	/**
	 *	Read a SecUserPWHistory-derived instance by it's primary key.
	 *
	 *	@return	The SecUserPWHistory-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	ISecureSecUserPWHistoryObj readSecUserPWHistory( ICFKeyHash384 SecUserId,
		LocalDateTime PWSetStamp,
		boolean forceRead );

	ISecureSecUserPWHistoryObj readCachedSecUserPWHistory( ISecureSecUserPWHistoryPKey pkey );

	public void reallyDeepDisposeSecUserPWHistory( ISecureSecUserPWHistoryObj obj );

	void deepDisposeSecUserPWHistory( ISecureSecUserPWHistoryPKey pkey );

	/**
	 *	Internal use only.
	 */
	ISecureSecUserPWHistoryObj lockSecUserPWHistory( ISecureSecUserPWHistoryPKey pkey );

	/**
	 *	Return a sorted list of all the SecUserPWHistory-derived instances in the database.
	 *
	 *	@return	List of ISecureSecUserPWHistoryObj instance, sorted by their primary keys, which
	 *		may include an empty set.
	 */
	List<ISecureSecUserPWHistoryObj> readAllSecUserPWHistory();

	/**
	 *	Return a sorted map of all the SecUserPWHistory-derived instances in the database.
	 *
	 *	@return	List of ISecureSecUserPWHistoryObj instance, sorted by their primary keys, which
	 *		may include an empty set.
	 */
	List<ISecureSecUserPWHistoryObj> readAllSecUserPWHistory( boolean forceRead );

	List<ISecureSecUserPWHistoryObj> readCachedAllSecUserPWHistory();

	/**
	 *	Get the SecureSecUserPWHistoryObj instance for the primary key attributes.
	 *
	 *	@param	SecUserId	The SecUserPWHistory key attribute of the instance generating the id.
	 *
	 *	@param	PWSetStamp	The SecUserPWHistory key attribute of the instance generating the id.
	 *
	 *	@return	SecureSecUserPWHistoryObj cached instance for the primary key, or
	 *		null if no such instance exists.
	 */
	ISecureSecUserPWHistoryObj readSecUserPWHistoryByIdIdx( ICFKeyHash384 SecUserId,
		LocalDateTime PWSetStamp );

	/**
	 *	Get the SecureSecUserPWHistoryObj instance for the primary key attributes.
	 *
	 *	@param	SecUserId	The SecUserPWHistory key attribute of the instance generating the id.
	 *
	 *	@param	PWSetStamp	The SecUserPWHistory key attribute of the instance generating the id.
	 *
	 *	@return	SecureSecUserPWHistoryObj refreshed instance for the primary key, or
	 *		null if no such instance exists.
	 */
	ISecureSecUserPWHistoryObj readSecUserPWHistoryByIdIdx( ICFKeyHash384 SecUserId,
		LocalDateTime PWSetStamp,
		boolean forceRead );

	/**
	 *	Get the SecureSecUserPWHistoryObj instance for the unique UserIdx key.
	 *
	 *	@param	SecUserId	The SecUserPWHistory key attribute of the instance generating the id.
	 *
	 *	@return	SecureSecUserPWHistoryObj cached instance for the unique UserIdx key, or
	 *		null if no such instance exists.
	 */
	ISecureSecUserPWHistoryObj readSecUserPWHistoryByUserIdx(ICFKeyHash384 SecUserId );

	/**
	 *	Get the SecureSecUserPWHistoryObj instance for the unique UserIdx key.
	 *
	 *	@param	SecUserId	The SecUserPWHistory key attribute of the instance generating the id.
	 *
	 *	@return	SecureSecUserPWHistoryObj refreshed instance for the unique UserIdx key, or
	 *		null if no such instance exists.
	 */
	ISecureSecUserPWHistoryObj readSecUserPWHistoryByUserIdx(ICFKeyHash384 SecUserId,
		boolean forceRead );

	/**
	 *	Get the SecureSecUserPWHistoryObj instance for the unique SetStampIdx key.
	 *
	 *	@param	PWSetStamp	The SecUserPWHistory key attribute of the instance generating the id.
	 *
	 *	@return	SecureSecUserPWHistoryObj cached instance for the unique SetStampIdx key, or
	 *		null if no such instance exists.
	 */
	ISecureSecUserPWHistoryObj readSecUserPWHistoryBySetStampIdx(LocalDateTime PWSetStamp );

	/**
	 *	Get the SecureSecUserPWHistoryObj instance for the unique SetStampIdx key.
	 *
	 *	@param	PWSetStamp	The SecUserPWHistory key attribute of the instance generating the id.
	 *
	 *	@return	SecureSecUserPWHistoryObj refreshed instance for the unique SetStampIdx key, or
	 *		null if no such instance exists.
	 */
	ISecureSecUserPWHistoryObj readSecUserPWHistoryBySetStampIdx(LocalDateTime PWSetStamp,
		boolean forceRead );

	/**
	 *	Get the SecureSecUserPWHistoryObj instance for the unique ReplacedStampIdx key.
	 *
	 *	@param	PWReplacedStamp	The SecUserPWHistory key attribute of the instance generating the id.
	 *
	 *	@return	SecureSecUserPWHistoryObj cached instance for the unique ReplacedStampIdx key, or
	 *		null if no such instance exists.
	 */
	ISecureSecUserPWHistoryObj readSecUserPWHistoryByReplacedStampIdx(LocalDateTime PWReplacedStamp );

	/**
	 *	Get the SecureSecUserPWHistoryObj instance for the unique ReplacedStampIdx key.
	 *
	 *	@param	PWReplacedStamp	The SecUserPWHistory key attribute of the instance generating the id.
	 *
	 *	@return	SecureSecUserPWHistoryObj refreshed instance for the unique ReplacedStampIdx key, or
	 *		null if no such instance exists.
	 */
	ISecureSecUserPWHistoryObj readSecUserPWHistoryByReplacedStampIdx(LocalDateTime PWReplacedStamp,
		boolean forceRead );

	ISecureSecUserPWHistoryObj readCachedSecUserPWHistoryByIdIdx( ICFKeyHash384 SecUserId,
		LocalDateTime PWSetStamp );

	ISecureSecUserPWHistoryObj readCachedSecUserPWHistoryByUserIdx( ICFKeyHash384 SecUserId );

	ISecureSecUserPWHistoryObj readCachedSecUserPWHistoryBySetStampIdx( LocalDateTime PWSetStamp );

	ISecureSecUserPWHistoryObj readCachedSecUserPWHistoryByReplacedStampIdx( LocalDateTime PWReplacedStamp );

	void deepDisposeSecUserPWHistoryByIdIdx( ICFKeyHash384 SecUserId,
		LocalDateTime PWSetStamp );

	void deepDisposeSecUserPWHistoryByUserIdx( ICFKeyHash384 SecUserId );

	void deepDisposeSecUserPWHistoryBySetStampIdx( LocalDateTime PWSetStamp );

	void deepDisposeSecUserPWHistoryByReplacedStampIdx( LocalDateTime PWReplacedStamp );

	/**
	 *	Internal use only.
	 */
	ISecureSecUserPWHistoryObj updateSecUserPWHistory( ISecureSecUserPWHistoryObj Obj );

	/**
	 *	Internal use only.
	 */
	void deleteSecUserPWHistory( ISecureSecUserPWHistoryObj Obj );

	/**
	 *	Internal use only.
	 *
	 *	@param	SecUserId	The SecUserPWHistory key attribute of the instance generating the id.
	 *
	 *	@param	PWSetStamp	The SecUserPWHistory key attribute of the instance generating the id.
	 */
	void deleteSecUserPWHistoryByIdIdx( ICFKeyHash384 SecUserId,
		LocalDateTime PWSetStamp );

	/**
	 *	Internal use only.
	 *
	 *	@param	SecUserId	The SecUserPWHistory key attribute of the instance generating the id.
	 */
	void deleteSecUserPWHistoryByUserIdx(ICFKeyHash384 SecUserId );

	/**
	 *	Internal use only.
	 *
	 *	@param	PWSetStamp	The SecUserPWHistory key attribute of the instance generating the id.
	 */
	void deleteSecUserPWHistoryBySetStampIdx(LocalDateTime PWSetStamp );

	/**
	 *	Internal use only.
	 *
	 *	@param	PWReplacedStamp	The SecUserPWHistory key attribute of the instance generating the id.
	 */
	void deleteSecUserPWHistoryByReplacedStampIdx(LocalDateTime PWReplacedStamp );
}
