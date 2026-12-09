// Description: Java 25 Protected Table Object interface for InterNetProt.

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

package server.markhome.giai.v1_1.internet.internetprotobj;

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
import server.markhome.giai.v1_1.internet.internetprot.*;
import server.markhome.giai.v1_1.secure.securepubobj.*;
import server.markhome.giai.v1_1.internet.internetpubobj.*;
import server.markhome.giai.v1_1.internet.internetpubobj.*;

public interface IInterNetProtTopProjectTableObj
{
	public IInterNetProtSchemaObj getSchema();
	public void setSchema( IInterNetProtSchemaObj value );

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
	IInterNetProtTopProjectObj newInstance();

	/**
	 *	Instantiate a new TopProject edition of the specified TopProject instance.
	 *
	 *	@return	A new edition.
	 */
	IInterNetProtTopProjectEditObj newEditInstance( IInterNetProtTopProjectObj orig );

	/**
	 *	Construct an appropriate subclass instance based on the specified class code.
	 *
	 *	@param	backingClassCode	The backing store class code used to identify the proposed instance class.
	 *
	 *	@return	IInterNetProtTopProjectEditObj instance, which may be a subclass of a TopProject instance.
	 */
	IInterNetProtTopProjectObj constructByClassCode( int backingClassCode );

	/**
	 *	Internal use only.
	 */
	IInterNetProtTopProjectObj realiseTopProject( IInterNetProtTopProjectObj Obj );

	/**
	 *	Internal use only.
	 */
	IInterNetProtTopProjectObj createTopProject( IInterNetProtTopProjectObj Obj );

	/**
	 *	Read a TopProject-derived instance by it's primary key.
	 *
	 *	@param	pkey	The primary key identifying the instance to read.
	 *
	 *	@return	The TopProject-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	IInterNetProtTopProjectObj readTopProject( CFDbKeyHash384 pkey );

	/**
	 *	Read a TopProject-derived instance by it's primary key.
	 *
	 *	@param	pkey	The primary key identifying the instance to read.
	 *
	 *	@return	The TopProject-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	IInterNetProtTopProjectObj readTopProject( CFDbKeyHash384 pkey,
		boolean forceRead );

	IInterNetProtTopProjectObj readCachedTopProject( CFDbKeyHash384 pkey );

	public void reallyDeepDisposeTopProject( IInterNetProtTopProjectObj obj );

	void deepDisposeTopProject( CFDbKeyHash384 pkey );

	/**
	 *	Internal use only.
	 */
	IInterNetProtTopProjectObj lockTopProject( CFDbKeyHash384 pkey );

	/**
	 *	Return a sorted list of all the TopProject-derived instances in the database.
	 *
	 *	@return	List of IInterNetProtTopProjectObj instance, sorted by their primary keys, which
	 *		may include an empty set.
	 */
	List<IInterNetProtTopProjectObj> readAllTopProject();

	/**
	 *	Return a sorted map of all the TopProject-derived instances in the database.
	 *
	 *	@return	List of IInterNetProtTopProjectObj instance, sorted by their primary keys, which
	 *		may include an empty set.
	 */
	List<IInterNetProtTopProjectObj> readAllTopProject( boolean forceRead );

	List<IInterNetProtTopProjectObj> readCachedAllTopProject();

	/**
	 *	Get the IInterNetProtTopProjectObj instance for the primary key attributes.
	 *
	 *	@param	Id	The TopProject key attribute of the instance generating the id.
	 *
	 *	@return	IInterNetProtTopProjectObj cached instance for the primary key, or
	 *		null if no such instance exists.
	 */
	IInterNetProtTopProjectObj readTopProjectByIdIdx( ICFKeyHash384 Id );

	/**
	 *	Get the IInterNetProtTopProjectObj instance for the primary key attributes.
	 *
	 *	@param	Id	The TopProject key attribute of the instance generating the id.
	 *
	 *	@return	IInterNetProtTopProjectObj refreshed instance for the primary key, or
	 *		null if no such instance exists.
	 */
	IInterNetProtTopProjectObj readTopProjectByIdIdx( ICFKeyHash384 Id,
		boolean forceRead );

	/**
	 *	Get the map of List<IInterNetProtTopProjectObj> instances sorted by their primary keys for the duplicate TenantIdx key.
	 *
	 *	@param	TenantId	The TopProject key attribute of the instance generating the id.
	 *
	 *	@return	List of List<IInterNetProtTopProjectObj> cached instances sorted by their primary keys for the duplicate TenantIdx key,
	 *		which may be an empty set.
	 */
	List<IInterNetProtTopProjectObj> readTopProjectByTenantIdx( ICFKeyHash384 TenantId );

	/**
	 *	Get the map of List<IInterNetProtTopProjectObj> instances sorted by their primary keys for the duplicate TenantIdx key.
	 *
	 *	@param	TenantId	The TopProject key attribute of the instance generating the id.
	 *
	 *	@return	List of List<IInterNetProtTopProjectObj> cached instances sorted by their primary keys for the duplicate TenantIdx key,
	 *		which may be an empty set.
	 */
	List<IInterNetProtTopProjectObj> readTopProjectByTenantIdx( ICFKeyHash384 TenantId,
		boolean forceRead );

	/**
	 *	Get the map of List<IInterNetProtTopProjectObj> instances sorted by their primary keys for the duplicate TopDomainIdx key.
	 *
	 *	@param	TopDomainId	The TopProject key attribute of the instance generating the id.
	 *
	 *	@return	List of List<IInterNetProtTopProjectObj> cached instances sorted by their primary keys for the duplicate TopDomainIdx key,
	 *		which may be an empty set.
	 */
	List<IInterNetProtTopProjectObj> readTopProjectByTopDomainIdx( ICFKeyHash384 TopDomainId );

	/**
	 *	Get the map of List<IInterNetProtTopProjectObj> instances sorted by their primary keys for the duplicate TopDomainIdx key.
	 *
	 *	@param	TopDomainId	The TopProject key attribute of the instance generating the id.
	 *
	 *	@return	List of List<IInterNetProtTopProjectObj> cached instances sorted by their primary keys for the duplicate TopDomainIdx key,
	 *		which may be an empty set.
	 */
	List<IInterNetProtTopProjectObj> readTopProjectByTopDomainIdx( ICFKeyHash384 TopDomainId,
		boolean forceRead );

	/**
	 *	Get the IInterNetProtTopProjectObj instance for the unique NameIdx key.
	 *
	 *	@param	TopDomainId	The TopProject key attribute of the instance generating the id.
	 *
	 *	@param	Name	The TopProject key attribute of the instance generating the id.
	 *
	 *	@return	IInterNetProtTopProjectObj cached instance for the unique NameIdx key, or
	 *		null if no such instance exists.
	 */
	IInterNetProtTopProjectObj readTopProjectByNameIdx(ICFKeyHash384 TopDomainId,
		String Name );

	/**
	 *	Get the IInterNetProtTopProjectObj instance for the unique NameIdx key.
	 *
	 *	@param	TopDomainId	The TopProject key attribute of the instance generating the id.
	 *
	 *	@param	Name	The TopProject key attribute of the instance generating the id.
	 *
	 *	@return	IInterNetProtTopProjectObj refreshed instance for the unique NameIdx key, or
	 *		null if no such instance exists.
	 */
	IInterNetProtTopProjectObj readTopProjectByNameIdx(ICFKeyHash384 TopDomainId,
		String Name,
		boolean forceRead );

	IInterNetProtTopProjectObj readCachedTopProjectByIdIdx( ICFKeyHash384 Id );

	List<List<IInterNetProtTopProjectObj>> readCachedTopProjectByTenantIdx( ICFKeyHash384 TenantId );

	List<List<IInterNetProtTopProjectObj>> readCachedTopProjectByTopDomainIdx( ICFKeyHash384 TopDomainId );

	IInterNetProtTopProjectObj readCachedTopProjectByNameIdx( ICFKeyHash384 TopDomainId,
		String Name );

	void deepDisposeTopProjectByIdIdx( ICFKeyHash384 Id );

	void deepDisposeTopProjectByTenantIdx( ICFKeyHash384 TenantId );

	void deepDisposeTopProjectByTopDomainIdx( ICFKeyHash384 TopDomainId );

	void deepDisposeTopProjectByNameIdx( ICFKeyHash384 TopDomainId,
		String Name );

	/**
	 *	Internal use only.
	 */
	IInterNetProtTopProjectObj updateTopProject( IInterNetProtTopProjectObj Obj );

	/**
	 *	Internal use only.
	 */
	void deleteTopProject( IInterNetProtTopProjectObj Obj );

	/**
	 *	Internal use only.
	 *
	 *	@param	Id	The TopProject key attribute of the instance generating the id.
	 */
	void deleteTopProjectByIdIdx( ICFKeyHash384 Id );

	/**
	 *	Internal use only.
	 *
	 *	@param	TenantId	The TopProject key attribute of the instance generating the id.
	 */
	void deleteTopProjectByTenantIdx( ICFKeyHash384 TenantId );

	/**
	 *	Internal use only.
	 *
	 *	@param	TopDomainId	The TopProject key attribute of the instance generating the id.
	 */
	void deleteTopProjectByTopDomainIdx( ICFKeyHash384 TopDomainId );

	/**
	 *	Internal use only.
	 *
	 *	@param	TopDomainId	The TopProject key attribute of the instance generating the id.
	 *
	 *	@param	Name	The TopProject key attribute of the instance generating the id.
	 */
	void deleteTopProjectByNameIdx(ICFKeyHash384 TopDomainId,
		String Name );
}
