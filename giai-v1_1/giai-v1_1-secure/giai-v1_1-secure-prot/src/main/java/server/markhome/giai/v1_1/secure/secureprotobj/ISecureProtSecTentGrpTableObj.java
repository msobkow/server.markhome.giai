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
	ISecureProtSecTentGrpObj readSecTentGrp( CFDbKeyHash384 pkey );

	/**
	 *	Read a SecTentGrp-derived instance by it's primary key.
	 *
	 *	@param	pkey	The primary key identifying the instance to read.
	 *
	 *	@return	The SecTentGrp-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	ISecureProtSecTentGrpObj readSecTentGrp( CFDbKeyHash384 pkey,
		boolean forceRead );

	ISecureProtSecTentGrpObj readCachedSecTentGrp( CFDbKeyHash384 pkey );

	public void reallyDeepDisposeSecTentGrp( ISecureProtSecTentGrpObj obj );

	void deepDisposeSecTentGrp( CFDbKeyHash384 pkey );

	/**
	 *	Internal use only.
	 */
	ISecureProtSecTentGrpObj lockSecTentGrp( CFDbKeyHash384 pkey );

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
	ISecureProtSecTentGrpObj readSecTentGrpByIdIdx( ICFKeyHash384 SecTentGrpId );

	/**
	 *	Get the ISecureProtSecTentGrpObj instance for the primary key attributes.
	 *
	 *	@param	SecTentGrpId	The SecTentGrp key attribute of the instance generating the id.
	 *
	 *	@return	ISecureProtSecTentGrpObj refreshed instance for the primary key, or
	 *		null if no such instance exists.
	 */
	ISecureProtSecTentGrpObj readSecTentGrpByIdIdx( ICFKeyHash384 SecTentGrpId,
		boolean forceRead );

	/**
	 *	Get the map of List<ISecureProtSecTentGrpObj> instances sorted by their primary keys for the duplicate TenantIdx key.
	 *
	 *	@param	TenantId	The SecTentGrp key attribute of the instance generating the id.
	 *
	 *	@return	List of List<ISecureProtSecTentGrpObj> cached instances sorted by their primary keys for the duplicate TenantIdx key,
	 *		which may be an empty set.
	 */
	List<ISecureProtSecTentGrpObj> readSecTentGrpByTenantIdx( ICFKeyHash384 TenantId );

	/**
	 *	Get the map of List<ISecureProtSecTentGrpObj> instances sorted by their primary keys for the duplicate TenantIdx key.
	 *
	 *	@param	TenantId	The SecTentGrp key attribute of the instance generating the id.
	 *
	 *	@return	List of List<ISecureProtSecTentGrpObj> cached instances sorted by their primary keys for the duplicate TenantIdx key,
	 *		which may be an empty set.
	 */
	List<ISecureProtSecTentGrpObj> readSecTentGrpByTenantIdx( ICFKeyHash384 TenantId,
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
	ISecureProtSecTentGrpObj readSecTentGrpByUNameIdx(ICFKeyHash384 TenantId,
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
	ISecureProtSecTentGrpObj readSecTentGrpByUNameIdx(ICFKeyHash384 TenantId,
		String Name,
		boolean forceRead );

	ISecureProtSecTentGrpObj readCachedSecTentGrpByIdIdx( ICFKeyHash384 SecTentGrpId );

	List<List<ISecureProtSecTentGrpObj>> readCachedSecTentGrpByTenantIdx( ICFKeyHash384 TenantId );

	List<List<ISecureProtSecTentGrpObj>> readCachedSecTentGrpByNameIdx( String Name );

	ISecureProtSecTentGrpObj readCachedSecTentGrpByUNameIdx( ICFKeyHash384 TenantId,
		String Name );

	void deepDisposeSecTentGrpByIdIdx( ICFKeyHash384 SecTentGrpId );

	void deepDisposeSecTentGrpByTenantIdx( ICFKeyHash384 TenantId );

	void deepDisposeSecTentGrpByNameIdx( String Name );

	void deepDisposeSecTentGrpByUNameIdx( ICFKeyHash384 TenantId,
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
	void deleteSecTentGrpByIdIdx( ICFKeyHash384 SecTentGrpId );

	/**
	 *	Internal use only.
	 *
	 *	@param	TenantId	The SecTentGrp key attribute of the instance generating the id.
	 */
	void deleteSecTentGrpByTenantIdx( ICFKeyHash384 TenantId );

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
	void deleteSecTentGrpByUNameIdx(ICFKeyHash384 TenantId,
		String Name );
}
