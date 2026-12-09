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

public interface IInterNetPubTopDomainTableObj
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
	 *	Instantiate a new TopDomain instance.
	 *
	 *	@return	A new instance.
	 */
	IInterNetPubTopDomainObj newInstance();

	/**
	 *	Instantiate a new TopDomain edition of the specified TopDomain instance.
	 *
	 *	@return	A new edition.
	 */
	IInterNetPubTopDomainEditObj newEditInstance( IInterNetPubTopDomainObj orig );

	/**
	 *	Construct an appropriate subclass instance based on the specified class code.
	 *
	 *	@param	backingClassCode	The backing store class code used to identify the proposed instance class.
	 *
	 *	@return	IInterNetPubTopDomainObj instance, which may be a subclass of a TopDomain instance.
	 */
	IInterNetPubTopDomainObj constructByClassCode( int backingClassCode );

	/**
	 *	Internal use only.
	 */
	IInterNetPubTopDomainObj realiseTopDomain( IInterNetPubTopDomainObj Obj );

	/**
	 *	Internal use only.
	 */
	IInterNetPubTopDomainObj createTopDomain( IInterNetPubTopDomainObj Obj );

	/**
	 *	Read a TopDomain-derived instance by it's primary key.
	 *
	 *	@param	pkey	The primary key identifying the instance to read.
	 *
	 *	@return	The TopDomain-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	IInterNetPubTopDomainObj readTopDomain( ICFKeyHash384 pkey );

	/**
	 *	Read a TopDomain-derived instance by it's primary key.
	 *
	 *	@param	pkey	The primary key identifying the instance to read.
	 *
	 *	@return	The TopDomain-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	IInterNetPubTopDomainObj readTopDomain( ICFKeyHash384 pkey,
		boolean forceRead );

	IInterNetPubTopDomainObj readCachedTopDomain( ICFKeyHash384 pkey );

	public void reallyDeepDisposeTopDomain( IInterNetPubTopDomainObj obj );

	void deepDisposeTopDomain( ICFKeyHash384 pkey );

	/**
	 *	Internal use only.
	 */
	IInterNetPubTopDomainObj lockTopDomain( ICFKeyHash384 pkey );

	/**
	 *	Return a sorted list of all the TopDomain-derived instances in the database.
	 *
	 *	@return	List of IInterNetPubTopDomainObj instance, sorted by their primary keys, which
	 *		may include an empty set.
	 */
	List<IInterNetPubTopDomainObj> readAllTopDomain();

	/**
	 *	Return a sorted map of all the TopDomain-derived instances in the database.
	 *
	 *	@return	List of IInterNetPubTopDomainObj instance, sorted by their primary keys, which
	 *		may include an empty set.
	 */
	List<IInterNetPubTopDomainObj> readAllTopDomain( boolean forceRead );

	List<IInterNetPubTopDomainObj> readCachedAllTopDomain();

	/**
	 *	Get the InterNetPubTopDomainObj instance for the primary key attributes.
	 *
	 *	@param	Id	The TopDomain key attribute of the instance generating the id.
	 *
	 *	@return	InterNetPubTopDomainObj cached instance for the primary key, or
	 *		null if no such instance exists.
	 */
	IInterNetPubTopDomainObj readTopDomainByIdIdx( CFDbKeyHash384 Id );

	/**
	 *	Get the InterNetPubTopDomainObj instance for the primary key attributes.
	 *
	 *	@param	Id	The TopDomain key attribute of the instance generating the id.
	 *
	 *	@return	InterNetPubTopDomainObj refreshed instance for the primary key, or
	 *		null if no such instance exists.
	 */
	IInterNetPubTopDomainObj readTopDomainByIdIdx( CFDbKeyHash384 Id,
		boolean forceRead );

	/**
	 *	Get the map of InterNetPubTopDomainObj instances sorted by their primary keys for the duplicate TenantIdx key.
	 *
	 *	@param	TenantId	The TopDomain key attribute of the instance generating the id.
	 *
	 *	@return	List of InterNetPubTopDomainObj cached instances sorted by their primary keys for the duplicate TenantIdx key,
	 *		which may be an empty set.
	 */
	List<IInterNetPubTopDomainObj> readTopDomainByTenantIdx( CFDbKeyHash384 TenantId );

	/**
	 *	Get the map of InterNetPubTopDomainObj instances sorted by their primary keys for the duplicate TenantIdx key.
	 *
	 *	@param	TenantId	The TopDomain key attribute of the instance generating the id.
	 *
	 *	@return	List of InterNetPubTopDomainObj cached instances sorted by their primary keys for the duplicate TenantIdx key,
	 *		which may be an empty set.
	 */
	List<IInterNetPubTopDomainObj> readTopDomainByTenantIdx( CFDbKeyHash384 TenantId,
		boolean forceRead );

	/**
	 *	Get the map of InterNetPubTopDomainObj instances sorted by their primary keys for the duplicate TldIdx key.
	 *
	 *	@param	TldId	The TopDomain key attribute of the instance generating the id.
	 *
	 *	@return	List of InterNetPubTopDomainObj cached instances sorted by their primary keys for the duplicate TldIdx key,
	 *		which may be an empty set.
	 */
	List<IInterNetPubTopDomainObj> readTopDomainByTldIdx( CFDbKeyHash384 TldId );

	/**
	 *	Get the map of InterNetPubTopDomainObj instances sorted by their primary keys for the duplicate TldIdx key.
	 *
	 *	@param	TldId	The TopDomain key attribute of the instance generating the id.
	 *
	 *	@return	List of InterNetPubTopDomainObj cached instances sorted by their primary keys for the duplicate TldIdx key,
	 *		which may be an empty set.
	 */
	List<IInterNetPubTopDomainObj> readTopDomainByTldIdx( CFDbKeyHash384 TldId,
		boolean forceRead );

	/**
	 *	Get the InterNetPubTopDomainObj instance for the unique NameIdx key.
	 *
	 *	@param	TldId	The TopDomain key attribute of the instance generating the id.
	 *
	 *	@param	Name	The TopDomain key attribute of the instance generating the id.
	 *
	 *	@return	InterNetPubTopDomainObj cached instance for the unique NameIdx key, or
	 *		null if no such instance exists.
	 */
	IInterNetPubTopDomainObj readTopDomainByNameIdx(CFDbKeyHash384 TldId,
		String Name );

	/**
	 *	Get the InterNetPubTopDomainObj instance for the unique NameIdx key.
	 *
	 *	@param	TldId	The TopDomain key attribute of the instance generating the id.
	 *
	 *	@param	Name	The TopDomain key attribute of the instance generating the id.
	 *
	 *	@return	InterNetPubTopDomainObj refreshed instance for the unique NameIdx key, or
	 *		null if no such instance exists.
	 */
	IInterNetPubTopDomainObj readTopDomainByNameIdx(CFDbKeyHash384 TldId,
		String Name,
		boolean forceRead );

	IInterNetPubTopDomainObj readCachedTopDomainByIdIdx( CFDbKeyHash384 Id );

	List<IInterNetPubTopDomainObj> readCachedTopDomainByTenantIdx( CFDbKeyHash384 TenantId );

	List<IInterNetPubTopDomainObj> readCachedTopDomainByTldIdx( CFDbKeyHash384 TldId );

	IInterNetPubTopDomainObj readCachedTopDomainByNameIdx( CFDbKeyHash384 TldId,
		String Name );

	void deepDisposeTopDomainByIdIdx( CFDbKeyHash384 Id );

	void deepDisposeTopDomainByTenantIdx( CFDbKeyHash384 TenantId );

	void deepDisposeTopDomainByTldIdx( CFDbKeyHash384 TldId );

	void deepDisposeTopDomainByNameIdx( CFDbKeyHash384 TldId,
		String Name );

	/**
	 *	Internal use only.
	 */
	IInterNetPubTopDomainObj updateTopDomain( IInterNetPubTopDomainObj Obj );

	/**
	 *	Internal use only.
	 */
	void deleteTopDomain( IInterNetPubTopDomainObj Obj );

	/**
	 *	Internal use only.
	 *
	 *	@param	Id	The TopDomain key attribute of the instance generating the id.
	 */
	void deleteTopDomainByIdIdx( CFDbKeyHash384 Id );

	/**
	 *	Internal use only.
	 *
	 *	@param	TenantId	The TopDomain key attribute of the instance generating the id.
	 */
	void deleteTopDomainByTenantIdx( CFDbKeyHash384 TenantId );

	/**
	 *	Internal use only.
	 *
	 *	@param	TldId	The TopDomain key attribute of the instance generating the id.
	 */
	void deleteTopDomainByTldIdx( CFDbKeyHash384 TldId );

	/**
	 *	Internal use only.
	 *
	 *	@param	TldId	The TopDomain key attribute of the instance generating the id.
	 *
	 *	@param	Name	The TopDomain key attribute of the instance generating the id.
	 */
	void deleteTopDomainByNameIdx(CFDbKeyHash384 TldId,
		String Name );
}
