// Description: Java 25 Public Table Object interface for InterNetPub.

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

package server.markhome.giai.v1_1.internet.internetpubobj;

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
import server.markhome.giai.v1_1.internet.internetpub.*;
import server.markhome.giai.v1_1.secure.securepubobj.*;
import server.markhome.giai.v1_1.internet.internetpubobj.*;

public interface IInterNetPubMinorVersionTableObj
{
	public IInterNetPubSchemaObj getSchema();
	public void setSchema( IInterNetPubSchemaObj value );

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
	 *	Instantiate a new MinorVersion instance.
	 *
	 *	@return	A new instance.
	 */
	IInterNetPubMinorVersionObj newInstance();

	/**
	 *	Instantiate a new MinorVersion edition of the specified MinorVersion instance.
	 *
	 *	@return	A new edition.
	 */
	IInterNetPubMinorVersionEditObj newEditInstance( IInterNetPubMinorVersionObj orig );

	/**
	 *	Construct an appropriate subclass instance based on the specified class code.
	 *
	 *	@param	backingClassCode	The backing store class code used to identify the proposed instance class.
	 *
	 *	@return	IInterNetPubMinorVersionObj instance, which may be a subclass of a MinorVersion instance.
	 */
	IInterNetPubMinorVersionObj constructByClassCode( int backingClassCode );

	/**
	 *	Internal use only.
	 */
	IInterNetPubMinorVersionObj realiseMinorVersion( IInterNetPubMinorVersionObj Obj );

	/**
	 *	Internal use only.
	 */
	IInterNetPubMinorVersionObj createMinorVersion( IInterNetPubMinorVersionObj Obj );

	/**
	 *	Read a MinorVersion-derived instance by it's primary key.
	 *
	 *	@param	pkey	The primary key identifying the instance to read.
	 *
	 *	@return	The MinorVersion-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	IInterNetPubMinorVersionObj readMinorVersion( ICFKeyHash384 pkey );

	/**
	 *	Read a MinorVersion-derived instance by it's primary key.
	 *
	 *	@param	pkey	The primary key identifying the instance to read.
	 *
	 *	@return	The MinorVersion-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	IInterNetPubMinorVersionObj readMinorVersion( ICFKeyHash384 pkey,
		boolean forceRead );

	IInterNetPubMinorVersionObj readCachedMinorVersion( ICFKeyHash384 pkey );

	public void reallyDeepDisposeMinorVersion( IInterNetPubMinorVersionObj obj );

	void deepDisposeMinorVersion( ICFKeyHash384 pkey );

	/**
	 *	Internal use only.
	 */
	IInterNetPubMinorVersionObj lockMinorVersion( ICFKeyHash384 pkey );

	/**
	 *	Return a sorted list of all the MinorVersion-derived instances in the database.
	 *
	 *	@return	List of IInterNetPubMinorVersionObj instance, sorted by their primary keys, which
	 *		may include an empty set.
	 */
	List<IInterNetPubMinorVersionObj> readAllMinorVersion();

	/**
	 *	Return a sorted map of all the MinorVersion-derived instances in the database.
	 *
	 *	@return	List of IInterNetPubMinorVersionObj instance, sorted by their primary keys, which
	 *		may include an empty set.
	 */
	List<IInterNetPubMinorVersionObj> readAllMinorVersion( boolean forceRead );

	List<IInterNetPubMinorVersionObj> readCachedAllMinorVersion();

	/**
	 *	Get the InterNetPubMinorVersionObj instance for the primary key attributes.
	 *
	 *	@param	Id	The MinorVersion key attribute of the instance generating the id.
	 *
	 *	@return	InterNetPubMinorVersionObj cached instance for the primary key, or
	 *		null if no such instance exists.
	 */
	IInterNetPubMinorVersionObj readMinorVersionByIdIdx( CFDbKeyHash384 Id );

	/**
	 *	Get the InterNetPubMinorVersionObj instance for the primary key attributes.
	 *
	 *	@param	Id	The MinorVersion key attribute of the instance generating the id.
	 *
	 *	@return	InterNetPubMinorVersionObj refreshed instance for the primary key, or
	 *		null if no such instance exists.
	 */
	IInterNetPubMinorVersionObj readMinorVersionByIdIdx( CFDbKeyHash384 Id,
		boolean forceRead );

	/**
	 *	Get the map of InterNetPubMinorVersionObj instances sorted by their primary keys for the duplicate TenantIdx key.
	 *
	 *	@param	TenantId	The MinorVersion key attribute of the instance generating the id.
	 *
	 *	@return	List of InterNetPubMinorVersionObj cached instances sorted by their primary keys for the duplicate TenantIdx key,
	 *		which may be an empty set.
	 */
	List<IInterNetPubMinorVersionObj> readMinorVersionByTenantIdx( CFDbKeyHash384 TenantId );

	/**
	 *	Get the map of InterNetPubMinorVersionObj instances sorted by their primary keys for the duplicate TenantIdx key.
	 *
	 *	@param	TenantId	The MinorVersion key attribute of the instance generating the id.
	 *
	 *	@return	List of InterNetPubMinorVersionObj cached instances sorted by their primary keys for the duplicate TenantIdx key,
	 *		which may be an empty set.
	 */
	List<IInterNetPubMinorVersionObj> readMinorVersionByTenantIdx( CFDbKeyHash384 TenantId,
		boolean forceRead );

	/**
	 *	Get the map of InterNetPubMinorVersionObj instances sorted by their primary keys for the duplicate MajorVerIdx key.
	 *
	 *	@param	MajorVersionId	The MinorVersion key attribute of the instance generating the id.
	 *
	 *	@return	List of InterNetPubMinorVersionObj cached instances sorted by their primary keys for the duplicate MajorVerIdx key,
	 *		which may be an empty set.
	 */
	List<IInterNetPubMinorVersionObj> readMinorVersionByMajorVerIdx( CFDbKeyHash384 MajorVersionId );

	/**
	 *	Get the map of InterNetPubMinorVersionObj instances sorted by their primary keys for the duplicate MajorVerIdx key.
	 *
	 *	@param	MajorVersionId	The MinorVersion key attribute of the instance generating the id.
	 *
	 *	@return	List of InterNetPubMinorVersionObj cached instances sorted by their primary keys for the duplicate MajorVerIdx key,
	 *		which may be an empty set.
	 */
	List<IInterNetPubMinorVersionObj> readMinorVersionByMajorVerIdx( CFDbKeyHash384 MajorVersionId,
		boolean forceRead );

	/**
	 *	Get the InterNetPubMinorVersionObj instance for the unique NameIdx key.
	 *
	 *	@param	MajorVersionId	The MinorVersion key attribute of the instance generating the id.
	 *
	 *	@param	Name	The MinorVersion key attribute of the instance generating the id.
	 *
	 *	@return	InterNetPubMinorVersionObj cached instance for the unique NameIdx key, or
	 *		null if no such instance exists.
	 */
	IInterNetPubMinorVersionObj readMinorVersionByNameIdx(CFDbKeyHash384 MajorVersionId,
		String Name );

	/**
	 *	Get the InterNetPubMinorVersionObj instance for the unique NameIdx key.
	 *
	 *	@param	MajorVersionId	The MinorVersion key attribute of the instance generating the id.
	 *
	 *	@param	Name	The MinorVersion key attribute of the instance generating the id.
	 *
	 *	@return	InterNetPubMinorVersionObj refreshed instance for the unique NameIdx key, or
	 *		null if no such instance exists.
	 */
	IInterNetPubMinorVersionObj readMinorVersionByNameIdx(CFDbKeyHash384 MajorVersionId,
		String Name,
		boolean forceRead );

	IInterNetPubMinorVersionObj readCachedMinorVersionByIdIdx( CFDbKeyHash384 Id );

	List<IInterNetPubMinorVersionObj> readCachedMinorVersionByTenantIdx( CFDbKeyHash384 TenantId );

	List<IInterNetPubMinorVersionObj> readCachedMinorVersionByMajorVerIdx( CFDbKeyHash384 MajorVersionId );

	IInterNetPubMinorVersionObj readCachedMinorVersionByNameIdx( CFDbKeyHash384 MajorVersionId,
		String Name );

	void deepDisposeMinorVersionByIdIdx( CFDbKeyHash384 Id );

	void deepDisposeMinorVersionByTenantIdx( CFDbKeyHash384 TenantId );

	void deepDisposeMinorVersionByMajorVerIdx( CFDbKeyHash384 MajorVersionId );

	void deepDisposeMinorVersionByNameIdx( CFDbKeyHash384 MajorVersionId,
		String Name );

	/**
	 *	Internal use only.
	 */
	IInterNetPubMinorVersionObj updateMinorVersion( IInterNetPubMinorVersionObj Obj );

	/**
	 *	Internal use only.
	 */
	void deleteMinorVersion( IInterNetPubMinorVersionObj Obj );

	/**
	 *	Internal use only.
	 *
	 *	@param	Id	The MinorVersion key attribute of the instance generating the id.
	 */
	void deleteMinorVersionByIdIdx( CFDbKeyHash384 Id );

	/**
	 *	Internal use only.
	 *
	 *	@param	TenantId	The MinorVersion key attribute of the instance generating the id.
	 */
	void deleteMinorVersionByTenantIdx( CFDbKeyHash384 TenantId );

	/**
	 *	Internal use only.
	 *
	 *	@param	MajorVersionId	The MinorVersion key attribute of the instance generating the id.
	 */
	void deleteMinorVersionByMajorVerIdx( CFDbKeyHash384 MajorVersionId );

	/**
	 *	Internal use only.
	 *
	 *	@param	MajorVersionId	The MinorVersion key attribute of the instance generating the id.
	 *
	 *	@param	Name	The MinorVersion key attribute of the instance generating the id.
	 */
	void deleteMinorVersionByNameIdx(CFDbKeyHash384 MajorVersionId,
		String Name );
}
