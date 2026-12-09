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

public interface ISecureProtSecClusRoleTableObj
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
	 *	Instantiate a new SecClusRole instance.
	 *
	 *	@return	A new instance.
	 */
	ISecureProtSecClusRoleObj newInstance();

	/**
	 *	Instantiate a new SecClusRole edition of the specified SecClusRole instance.
	 *
	 *	@return	A new edition.
	 */
	ISecureProtSecClusRoleEditObj newEditInstance( ISecureProtSecClusRoleObj orig );

	/**
	 *	Construct an appropriate subclass instance based on the specified class code.
	 *
	 *	@param	backingClassCode	The backing store class code used to identify the proposed instance class.
	 *
	 *	@return	ISecureProtSecClusRoleEditObj instance, which may be a subclass of a SecClusRole instance.
	 */
	ISecureProtSecClusRoleObj constructByClassCode( int backingClassCode );

	/**
	 *	Internal use only.
	 */
	ISecureProtSecClusRoleObj realiseSecClusRole( ISecureProtSecClusRoleObj Obj );

	/**
	 *	Internal use only.
	 */
	ISecureProtSecClusRoleObj createSecClusRole( ISecureProtSecClusRoleObj Obj );

	/**
	 *	Read a SecClusRole-derived instance by it's primary key.
	 *
	 *	@param	pkey	The primary key identifying the instance to read.
	 *
	 *	@return	The SecClusRole-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	ISecureProtSecClusRoleObj readSecClusRole( CFDbKeyHash384 pkey );

	/**
	 *	Read a SecClusRole-derived instance by it's primary key.
	 *
	 *	@param	pkey	The primary key identifying the instance to read.
	 *
	 *	@return	The SecClusRole-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	ISecureProtSecClusRoleObj readSecClusRole( CFDbKeyHash384 pkey,
		boolean forceRead );

	ISecureProtSecClusRoleObj readCachedSecClusRole( CFDbKeyHash384 pkey );

	public void reallyDeepDisposeSecClusRole( ISecureProtSecClusRoleObj obj );

	void deepDisposeSecClusRole( CFDbKeyHash384 pkey );

	/**
	 *	Internal use only.
	 */
	ISecureProtSecClusRoleObj lockSecClusRole( CFDbKeyHash384 pkey );

	/**
	 *	Return a sorted list of all the SecClusRole-derived instances in the database.
	 *
	 *	@return	List of ISecureProtSecClusRoleObj instance, sorted by their primary keys, which
	 *		may include an empty set.
	 */
	List<ISecureProtSecClusRoleObj> readAllSecClusRole();

	/**
	 *	Return a sorted map of all the SecClusRole-derived instances in the database.
	 *
	 *	@return	List of ISecureProtSecClusRoleObj instance, sorted by their primary keys, which
	 *		may include an empty set.
	 */
	List<ISecureProtSecClusRoleObj> readAllSecClusRole( boolean forceRead );

	List<ISecureProtSecClusRoleObj> readCachedAllSecClusRole();

	/**
	 *	Get the ISecureProtSecClusRoleObj instance for the primary key attributes.
	 *
	 *	@param	SecClusRoleId	The SecClusRole key attribute of the instance generating the id.
	 *
	 *	@return	ISecureProtSecClusRoleObj cached instance for the primary key, or
	 *		null if no such instance exists.
	 */
	ISecureProtSecClusRoleObj readSecClusRoleByIdIdx( ICFKeyHash384 SecClusRoleId );

	/**
	 *	Get the ISecureProtSecClusRoleObj instance for the primary key attributes.
	 *
	 *	@param	SecClusRoleId	The SecClusRole key attribute of the instance generating the id.
	 *
	 *	@return	ISecureProtSecClusRoleObj refreshed instance for the primary key, or
	 *		null if no such instance exists.
	 */
	ISecureProtSecClusRoleObj readSecClusRoleByIdIdx( ICFKeyHash384 SecClusRoleId,
		boolean forceRead );

	/**
	 *	Get the map of List<ISecureProtSecClusRoleObj> instances sorted by their primary keys for the duplicate ClusterIdx key.
	 *
	 *	@param	ClusterId	The SecClusRole key attribute of the instance generating the id.
	 *
	 *	@return	List of List<ISecureProtSecClusRoleObj> cached instances sorted by their primary keys for the duplicate ClusterIdx key,
	 *		which may be an empty set.
	 */
	List<ISecureProtSecClusRoleObj> readSecClusRoleByClusterIdx( ICFKeyHash384 ClusterId );

	/**
	 *	Get the map of List<ISecureProtSecClusRoleObj> instances sorted by their primary keys for the duplicate ClusterIdx key.
	 *
	 *	@param	ClusterId	The SecClusRole key attribute of the instance generating the id.
	 *
	 *	@return	List of List<ISecureProtSecClusRoleObj> cached instances sorted by their primary keys for the duplicate ClusterIdx key,
	 *		which may be an empty set.
	 */
	List<ISecureProtSecClusRoleObj> readSecClusRoleByClusterIdx( ICFKeyHash384 ClusterId,
		boolean forceRead );

	/**
	 *	Get the map of List<ISecureProtSecClusRoleObj> instances sorted by their primary keys for the duplicate NameIdx key.
	 *
	 *	@param	Name	The SecClusRole key attribute of the instance generating the id.
	 *
	 *	@return	List of List<ISecureProtSecClusRoleObj> cached instances sorted by their primary keys for the duplicate NameIdx key,
	 *		which may be an empty set.
	 */
	List<ISecureProtSecClusRoleObj> readSecClusRoleByNameIdx( String Name );

	/**
	 *	Get the map of List<ISecureProtSecClusRoleObj> instances sorted by their primary keys for the duplicate NameIdx key.
	 *
	 *	@param	Name	The SecClusRole key attribute of the instance generating the id.
	 *
	 *	@return	List of List<ISecureProtSecClusRoleObj> cached instances sorted by their primary keys for the duplicate NameIdx key,
	 *		which may be an empty set.
	 */
	List<ISecureProtSecClusRoleObj> readSecClusRoleByNameIdx( String Name,
		boolean forceRead );

	/**
	 *	Get the ISecureProtSecClusRoleObj instance for the unique UNameIdx key.
	 *
	 *	@param	ClusterId	The SecClusRole key attribute of the instance generating the id.
	 *
	 *	@param	Name	The SecClusRole key attribute of the instance generating the id.
	 *
	 *	@return	ISecureProtSecClusRoleObj cached instance for the unique UNameIdx key, or
	 *		null if no such instance exists.
	 */
	ISecureProtSecClusRoleObj readSecClusRoleByUNameIdx(ICFKeyHash384 ClusterId,
		String Name );

	/**
	 *	Get the ISecureProtSecClusRoleObj instance for the unique UNameIdx key.
	 *
	 *	@param	ClusterId	The SecClusRole key attribute of the instance generating the id.
	 *
	 *	@param	Name	The SecClusRole key attribute of the instance generating the id.
	 *
	 *	@return	ISecureProtSecClusRoleObj refreshed instance for the unique UNameIdx key, or
	 *		null if no such instance exists.
	 */
	ISecureProtSecClusRoleObj readSecClusRoleByUNameIdx(ICFKeyHash384 ClusterId,
		String Name,
		boolean forceRead );

	ISecureProtSecClusRoleObj readCachedSecClusRoleByIdIdx( ICFKeyHash384 SecClusRoleId );

	List<List<ISecureProtSecClusRoleObj>> readCachedSecClusRoleByClusterIdx( ICFKeyHash384 ClusterId );

	List<List<ISecureProtSecClusRoleObj>> readCachedSecClusRoleByNameIdx( String Name );

	ISecureProtSecClusRoleObj readCachedSecClusRoleByUNameIdx( ICFKeyHash384 ClusterId,
		String Name );

	void deepDisposeSecClusRoleByIdIdx( ICFKeyHash384 SecClusRoleId );

	void deepDisposeSecClusRoleByClusterIdx( ICFKeyHash384 ClusterId );

	void deepDisposeSecClusRoleByNameIdx( String Name );

	void deepDisposeSecClusRoleByUNameIdx( ICFKeyHash384 ClusterId,
		String Name );

	/**
	 *	Internal use only.
	 */
	ISecureProtSecClusRoleObj updateSecClusRole( ISecureProtSecClusRoleObj Obj );

	/**
	 *	Internal use only.
	 */
	void deleteSecClusRole( ISecureProtSecClusRoleObj Obj );

	/**
	 *	Internal use only.
	 *
	 *	@param	SecClusRoleId	The SecClusRole key attribute of the instance generating the id.
	 */
	void deleteSecClusRoleByIdIdx( ICFKeyHash384 SecClusRoleId );

	/**
	 *	Internal use only.
	 *
	 *	@param	ClusterId	The SecClusRole key attribute of the instance generating the id.
	 */
	void deleteSecClusRoleByClusterIdx( ICFKeyHash384 ClusterId );

	/**
	 *	Internal use only.
	 *
	 *	@param	Name	The SecClusRole key attribute of the instance generating the id.
	 */
	void deleteSecClusRoleByNameIdx( String Name );

	/**
	 *	Internal use only.
	 *
	 *	@param	ClusterId	The SecClusRole key attribute of the instance generating the id.
	 *
	 *	@param	Name	The SecClusRole key attribute of the instance generating the id.
	 */
	void deleteSecClusRoleByUNameIdx(ICFKeyHash384 ClusterId,
		String Name );
}
