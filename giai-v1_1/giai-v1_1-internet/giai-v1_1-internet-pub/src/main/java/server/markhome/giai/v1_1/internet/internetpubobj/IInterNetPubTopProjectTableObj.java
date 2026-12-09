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

public interface IInterNetPubTopProjectTableObj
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
	 *	Instantiate a new TopProject instance.
	 *
	 *	@return	A new instance.
	 */
	IInterNetPubTopProjectObj newInstance();

	/**
	 *	Instantiate a new TopProject edition of the specified TopProject instance.
	 *
	 *	@return	A new edition.
	 */
	IInterNetPubTopProjectEditObj newEditInstance( IInterNetPubTopProjectObj orig );

	/**
	 *	Construct an appropriate subclass instance based on the specified class code.
	 *
	 *	@param	backingClassCode	The backing store class code used to identify the proposed instance class.
	 *
	 *	@return	IInterNetPubTopProjectObj instance, which may be a subclass of a TopProject instance.
	 */
	IInterNetPubTopProjectObj constructByClassCode( int backingClassCode );

	/**
	 *	Internal use only.
	 */
	IInterNetPubTopProjectObj realiseTopProject( IInterNetPubTopProjectObj Obj );

	/**
	 *	Internal use only.
	 */
	IInterNetPubTopProjectObj createTopProject( IInterNetPubTopProjectObj Obj );

	/**
	 *	Read a TopProject-derived instance by it's primary key.
	 *
	 *	@param	pkey	The primary key identifying the instance to read.
	 *
	 *	@return	The TopProject-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	IInterNetPubTopProjectObj readTopProject( ICFKeyHash384 pkey );

	/**
	 *	Read a TopProject-derived instance by it's primary key.
	 *
	 *	@param	pkey	The primary key identifying the instance to read.
	 *
	 *	@return	The TopProject-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	IInterNetPubTopProjectObj readTopProject( ICFKeyHash384 pkey,
		boolean forceRead );

	IInterNetPubTopProjectObj readCachedTopProject( ICFKeyHash384 pkey );

	public void reallyDeepDisposeTopProject( IInterNetPubTopProjectObj obj );

	void deepDisposeTopProject( ICFKeyHash384 pkey );

	/**
	 *	Internal use only.
	 */
	IInterNetPubTopProjectObj lockTopProject( ICFKeyHash384 pkey );

	/**
	 *	Return a sorted list of all the TopProject-derived instances in the database.
	 *
	 *	@return	List of IInterNetPubTopProjectObj instance, sorted by their primary keys, which
	 *		may include an empty set.
	 */
	List<IInterNetPubTopProjectObj> readAllTopProject();

	/**
	 *	Return a sorted map of all the TopProject-derived instances in the database.
	 *
	 *	@return	List of IInterNetPubTopProjectObj instance, sorted by their primary keys, which
	 *		may include an empty set.
	 */
	List<IInterNetPubTopProjectObj> readAllTopProject( boolean forceRead );

	List<IInterNetPubTopProjectObj> readCachedAllTopProject();

	/**
	 *	Get the InterNetPubTopProjectObj instance for the primary key attributes.
	 *
	 *	@param	Id	The TopProject key attribute of the instance generating the id.
	 *
	 *	@return	InterNetPubTopProjectObj cached instance for the primary key, or
	 *		null if no such instance exists.
	 */
	IInterNetPubTopProjectObj readTopProjectByIdIdx( CFDbKeyHash384 Id );

	/**
	 *	Get the InterNetPubTopProjectObj instance for the primary key attributes.
	 *
	 *	@param	Id	The TopProject key attribute of the instance generating the id.
	 *
	 *	@return	InterNetPubTopProjectObj refreshed instance for the primary key, or
	 *		null if no such instance exists.
	 */
	IInterNetPubTopProjectObj readTopProjectByIdIdx( CFDbKeyHash384 Id,
		boolean forceRead );

	/**
	 *	Get the map of InterNetPubTopProjectObj instances sorted by their primary keys for the duplicate TenantIdx key.
	 *
	 *	@param	TenantId	The TopProject key attribute of the instance generating the id.
	 *
	 *	@return	List of InterNetPubTopProjectObj cached instances sorted by their primary keys for the duplicate TenantIdx key,
	 *		which may be an empty set.
	 */
	List<IInterNetPubTopProjectObj> readTopProjectByTenantIdx( CFDbKeyHash384 TenantId );

	/**
	 *	Get the map of InterNetPubTopProjectObj instances sorted by their primary keys for the duplicate TenantIdx key.
	 *
	 *	@param	TenantId	The TopProject key attribute of the instance generating the id.
	 *
	 *	@return	List of InterNetPubTopProjectObj cached instances sorted by their primary keys for the duplicate TenantIdx key,
	 *		which may be an empty set.
	 */
	List<IInterNetPubTopProjectObj> readTopProjectByTenantIdx( CFDbKeyHash384 TenantId,
		boolean forceRead );

	/**
	 *	Get the map of InterNetPubTopProjectObj instances sorted by their primary keys for the duplicate TopDomainIdx key.
	 *
	 *	@param	TopDomainId	The TopProject key attribute of the instance generating the id.
	 *
	 *	@return	List of InterNetPubTopProjectObj cached instances sorted by their primary keys for the duplicate TopDomainIdx key,
	 *		which may be an empty set.
	 */
	List<IInterNetPubTopProjectObj> readTopProjectByTopDomainIdx( CFDbKeyHash384 TopDomainId );

	/**
	 *	Get the map of InterNetPubTopProjectObj instances sorted by their primary keys for the duplicate TopDomainIdx key.
	 *
	 *	@param	TopDomainId	The TopProject key attribute of the instance generating the id.
	 *
	 *	@return	List of InterNetPubTopProjectObj cached instances sorted by their primary keys for the duplicate TopDomainIdx key,
	 *		which may be an empty set.
	 */
	List<IInterNetPubTopProjectObj> readTopProjectByTopDomainIdx( CFDbKeyHash384 TopDomainId,
		boolean forceRead );

	/**
	 *	Get the InterNetPubTopProjectObj instance for the unique NameIdx key.
	 *
	 *	@param	TopDomainId	The TopProject key attribute of the instance generating the id.
	 *
	 *	@param	Name	The TopProject key attribute of the instance generating the id.
	 *
	 *	@return	InterNetPubTopProjectObj cached instance for the unique NameIdx key, or
	 *		null if no such instance exists.
	 */
	IInterNetPubTopProjectObj readTopProjectByNameIdx(CFDbKeyHash384 TopDomainId,
		String Name );

	/**
	 *	Get the InterNetPubTopProjectObj instance for the unique NameIdx key.
	 *
	 *	@param	TopDomainId	The TopProject key attribute of the instance generating the id.
	 *
	 *	@param	Name	The TopProject key attribute of the instance generating the id.
	 *
	 *	@return	InterNetPubTopProjectObj refreshed instance for the unique NameIdx key, or
	 *		null if no such instance exists.
	 */
	IInterNetPubTopProjectObj readTopProjectByNameIdx(CFDbKeyHash384 TopDomainId,
		String Name,
		boolean forceRead );

	IInterNetPubTopProjectObj readCachedTopProjectByIdIdx( CFDbKeyHash384 Id );

	List<IInterNetPubTopProjectObj> readCachedTopProjectByTenantIdx( CFDbKeyHash384 TenantId );

	List<IInterNetPubTopProjectObj> readCachedTopProjectByTopDomainIdx( CFDbKeyHash384 TopDomainId );

	IInterNetPubTopProjectObj readCachedTopProjectByNameIdx( CFDbKeyHash384 TopDomainId,
		String Name );

	void deepDisposeTopProjectByIdIdx( CFDbKeyHash384 Id );

	void deepDisposeTopProjectByTenantIdx( CFDbKeyHash384 TenantId );

	void deepDisposeTopProjectByTopDomainIdx( CFDbKeyHash384 TopDomainId );

	void deepDisposeTopProjectByNameIdx( CFDbKeyHash384 TopDomainId,
		String Name );

	/**
	 *	Internal use only.
	 */
	IInterNetPubTopProjectObj updateTopProject( IInterNetPubTopProjectObj Obj );

	/**
	 *	Internal use only.
	 */
	void deleteTopProject( IInterNetPubTopProjectObj Obj );

	/**
	 *	Internal use only.
	 *
	 *	@param	Id	The TopProject key attribute of the instance generating the id.
	 */
	void deleteTopProjectByIdIdx( CFDbKeyHash384 Id );

	/**
	 *	Internal use only.
	 *
	 *	@param	TenantId	The TopProject key attribute of the instance generating the id.
	 */
	void deleteTopProjectByTenantIdx( CFDbKeyHash384 TenantId );

	/**
	 *	Internal use only.
	 *
	 *	@param	TopDomainId	The TopProject key attribute of the instance generating the id.
	 */
	void deleteTopProjectByTopDomainIdx( CFDbKeyHash384 TopDomainId );

	/**
	 *	Internal use only.
	 *
	 *	@param	TopDomainId	The TopProject key attribute of the instance generating the id.
	 *
	 *	@param	Name	The TopProject key attribute of the instance generating the id.
	 */
	void deleteTopProjectByNameIdx(CFDbKeyHash384 TopDomainId,
		String Name );
}
