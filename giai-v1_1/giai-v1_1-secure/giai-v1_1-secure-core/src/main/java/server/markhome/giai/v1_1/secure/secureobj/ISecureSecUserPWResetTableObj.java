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

public interface ISecureSecUserPWResetTableObj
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
	 *	Instantiate a new SecUserPWReset instance.
	 *
	 *	@return	A new instance.
	 */
	ISecureSecUserPWResetObj newInstance();

	/**
	 *	Instantiate a new SecUserPWReset edition of the specified SecUserPWReset instance.
	 *
	 *	@return	A new edition.
	 */
	ISecureSecUserPWResetEditObj newEditInstance( ISecureSecUserPWResetObj orig );

	/**
	 *	Construct an appropriate subclass instance based on the specified class code.
	 *
	 *	@param	backingClassCode	The backing store class code used to identify the proposed instance class.
	 *
	 *	@return	ISecureSecUserPWResetObj instance, which may be a subclass of a SecUserPWReset instance.
	 */
	ISecureSecUserPWResetObj constructByClassCode( int backingClassCode );

	/**
	 *	Internal use only.
	 */
	ISecureSecUserPWResetObj realiseSecUserPWReset( ISecureSecUserPWResetObj Obj );

	/**
	 *	Internal use only.
	 */
	ISecureSecUserPWResetObj createSecUserPWReset( ISecureSecUserPWResetObj Obj );

	/**
	 *	Read a SecUserPWReset-derived instance by it's primary key.
	 *
	 *	@param	pkey	The primary key identifying the instance to read.
	 *
	 *	@return	The SecUserPWReset-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	ISecureSecUserPWResetObj readSecUserPWReset( $implCommaIJavaOptAtomType$ pkey );

	/**
	 *	Read a SecUserPWReset-derived instance by it's primary key.
	 *
	 *	@param	pkey	The primary key identifying the instance to read.
	 *
	 *	@return	The SecUserPWReset-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	ISecureSecUserPWResetObj readSecUserPWReset( $implCommaIJavaOptAtomType$ pkey,
		boolean forceRead );

	ISecureSecUserPWResetObj readCachedSecUserPWReset( $implCommaIJavaOptAtomType$ pkey );

	public void reallyDeepDisposeSecUserPWReset( ISecureSecUserPWResetObj obj );

	void deepDisposeSecUserPWReset( $implCommaIJavaOptAtomType$ pkey );

	/**
	 *	Internal use only.
	 */
	ISecureSecUserPWResetObj lockSecUserPWReset( $implCommaIJavaOptAtomType$ pkey );

	/**
	 *	Return a sorted list of all the SecUserPWReset-derived instances in the database.
	 *
	 *	@return	List of ISecureSecUserPWResetObj instance, sorted by their primary keys, which
	 *		may include an empty set.
	 */
	List<ISecureSecUserPWResetObj> readAllSecUserPWReset();

	/**
	 *	Return a sorted map of all the SecUserPWReset-derived instances in the database.
	 *
	 *	@return	List of ISecureSecUserPWResetObj instance, sorted by their primary keys, which
	 *		may include an empty set.
	 */
	List<ISecureSecUserPWResetObj> readAllSecUserPWReset( boolean forceRead );

	List<ISecureSecUserPWResetObj> readCachedAllSecUserPWReset();

	/**
	 *	Get the SecureSecUserPWResetObj instance for the primary key attributes.
	 *
	 *	@param	SecUserId	The SecUserPWReset key attribute of the instance generating the id.
	 *
	 *	@return	SecureSecUserPWResetObj cached instance for the primary key, or
	 *		null if no such instance exists.
	 */
	ISecureSecUserPWResetObj readSecUserPWResetByIdIdx( ICFKeyHash384 SecUserId );

	/**
	 *	Get the SecureSecUserPWResetObj instance for the primary key attributes.
	 *
	 *	@param	SecUserId	The SecUserPWReset key attribute of the instance generating the id.
	 *
	 *	@return	SecureSecUserPWResetObj refreshed instance for the primary key, or
	 *		null if no such instance exists.
	 */
	ISecureSecUserPWResetObj readSecUserPWResetByIdIdx( ICFKeyHash384 SecUserId,
		boolean forceRead );

	/**
	 *	Get the SecureSecUserPWResetObj instance for the unique UUuid6Idx key.
	 *
	 *	@param	PasswordResetUuid6	The SecUserPWReset key attribute of the instance generating the id.
	 *
	 *	@return	SecureSecUserPWResetObj cached instance for the unique UUuid6Idx key, or
	 *		null if no such instance exists.
	 */
	ISecureSecUserPWResetObj readSecUserPWResetByUUuid6Idx(ICFUuid6 PasswordResetUuid6 );

	/**
	 *	Get the SecureSecUserPWResetObj instance for the unique UUuid6Idx key.
	 *
	 *	@param	PasswordResetUuid6	The SecUserPWReset key attribute of the instance generating the id.
	 *
	 *	@return	SecureSecUserPWResetObj refreshed instance for the unique UUuid6Idx key, or
	 *		null if no such instance exists.
	 */
	ISecureSecUserPWResetObj readSecUserPWResetByUUuid6Idx(ICFUuid6 PasswordResetUuid6,
		boolean forceRead );

	/**
	 *	Get the map of SecureSecUserPWResetObj instances sorted by their primary keys for the duplicate SentEMAddrIdx key.
	 *
	 *	@param	SentToEMailAddr	The SecUserPWReset key attribute of the instance generating the id.
	 *
	 *	@return	List of SecureSecUserPWResetObj cached instances sorted by their primary keys for the duplicate SentEMAddrIdx key,
	 *		which may be an empty set.
	 */
	List<ISecureSecUserPWResetObj> readSecUserPWResetBySentEMAddrIdx( String SentToEMailAddr );

	/**
	 *	Get the map of SecureSecUserPWResetObj instances sorted by their primary keys for the duplicate SentEMAddrIdx key.
	 *
	 *	@param	SentToEMailAddr	The SecUserPWReset key attribute of the instance generating the id.
	 *
	 *	@return	List of SecureSecUserPWResetObj cached instances sorted by their primary keys for the duplicate SentEMAddrIdx key,
	 *		which may be an empty set.
	 */
	List<ISecureSecUserPWResetObj> readSecUserPWResetBySentEMAddrIdx( String SentToEMailAddr,
		boolean forceRead );

	/**
	 *	Get the map of SecureSecUserPWResetObj instances sorted by their primary keys for the duplicate NewAcctIdx key.
	 *
	 *	@param	NewAccount	The SecUserPWReset key attribute of the instance generating the id.
	 *
	 *	@return	List of SecureSecUserPWResetObj cached instances sorted by their primary keys for the duplicate NewAcctIdx key,
	 *		which may be an empty set.
	 */
	List<ISecureSecUserPWResetObj> readSecUserPWResetByNewAcctIdx( boolean NewAccount );

	/**
	 *	Get the map of SecureSecUserPWResetObj instances sorted by their primary keys for the duplicate NewAcctIdx key.
	 *
	 *	@param	NewAccount	The SecUserPWReset key attribute of the instance generating the id.
	 *
	 *	@return	List of SecureSecUserPWResetObj cached instances sorted by their primary keys for the duplicate NewAcctIdx key,
	 *		which may be an empty set.
	 */
	List<ISecureSecUserPWResetObj> readSecUserPWResetByNewAcctIdx( boolean NewAccount,
		boolean forceRead );

	ISecureSecUserPWResetObj readCachedSecUserPWResetByIdIdx( ICFKeyHash384 SecUserId );

	ISecureSecUserPWResetObj readCachedSecUserPWResetByUUuid6Idx( ICFUuid6 PasswordResetUuid6 );

	List<ISecureSecUserPWResetObj> readCachedSecUserPWResetBySentEMAddrIdx( String SentToEMailAddr );

	List<ISecureSecUserPWResetObj> readCachedSecUserPWResetByNewAcctIdx( boolean NewAccount );

	void deepDisposeSecUserPWResetByIdIdx( ICFKeyHash384 SecUserId );

	void deepDisposeSecUserPWResetByUUuid6Idx( ICFUuid6 PasswordResetUuid6 );

	void deepDisposeSecUserPWResetBySentEMAddrIdx( String SentToEMailAddr );

	void deepDisposeSecUserPWResetByNewAcctIdx( boolean NewAccount );

	/**
	 *	Internal use only.
	 */
	ISecureSecUserPWResetObj updateSecUserPWReset( ISecureSecUserPWResetObj Obj );

	/**
	 *	Internal use only.
	 */
	void deleteSecUserPWReset( ISecureSecUserPWResetObj Obj );

	/**
	 *	Internal use only.
	 *
	 *	@param	SecUserId	The SecUserPWReset key attribute of the instance generating the id.
	 */
	void deleteSecUserPWResetByIdIdx( ICFKeyHash384 SecUserId );

	/**
	 *	Internal use only.
	 *
	 *	@param	PasswordResetUuid6	The SecUserPWReset key attribute of the instance generating the id.
	 */
	void deleteSecUserPWResetByUUuid6Idx(ICFUuid6 PasswordResetUuid6 );

	/**
	 *	Internal use only.
	 *
	 *	@param	SentToEMailAddr	The SecUserPWReset key attribute of the instance generating the id.
	 */
	void deleteSecUserPWResetBySentEMAddrIdx( String SentToEMailAddr );

	/**
	 *	Internal use only.
	 *
	 *	@param	NewAccount	The SecUserPWReset key attribute of the instance generating the id.
	 */
	void deleteSecUserPWResetByNewAcctIdx( boolean NewAccount );
}
