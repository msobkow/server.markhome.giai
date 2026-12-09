// Description: Java 25 Table Object interface for InterNet.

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

package server.markhome.giai.v1_1.internet.internetobj;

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
import server.markhome.giai.v1_1.internet.internet.*;
import server.markhome.giai.v1_1.secure.securepubobj.*;
import server.markhome.giai.v1_1.internet.internetpubobj.*;
import server.markhome.giai.v1_1.internet.internetpubobj.*;
import server.markhome.giai.v1_1.internet.internetprotobj.*;

public interface IInterNetTopDomainTableObj
{
	public IInterNetSchemaObj getSchema();
	public void setSchema( IInterNetSchemaObj value );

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
	IInterNetTopDomainObj newInstance();

	/**
	 *	Instantiate a new TopDomain edition of the specified TopDomain instance.
	 *
	 *	@return	A new edition.
	 */
	IInterNetTopDomainEditObj newEditInstance( IInterNetTopDomainObj orig );

	/**
	 *	Construct an appropriate subclass instance based on the specified class code.
	 *
	 *	@param	backingClassCode	The backing store class code used to identify the proposed instance class.
	 *
	 *	@return	IInterNetTopDomainObj instance, which may be a subclass of a TopDomain instance.
	 */
	IInterNetTopDomainObj constructByClassCode( int backingClassCode );

	/**
	 *	Internal use only.
	 */
	IInterNetTopDomainObj realiseTopDomain( IInterNetTopDomainObj Obj );

	/**
	 *	Internal use only.
	 */
	IInterNetTopDomainObj createTopDomain( IInterNetTopDomainObj Obj );

	/**
	 *	Read a TopDomain-derived instance by it's primary key.
	 *
	 *	@param	pkey	The primary key identifying the instance to read.
	 *
	 *	@return	The TopDomain-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	IInterNetTopDomainObj readTopDomain( $implCommaIJavaOptAtomType$ pkey );

	/**
	 *	Read a TopDomain-derived instance by it's primary key.
	 *
	 *	@param	pkey	The primary key identifying the instance to read.
	 *
	 *	@return	The TopDomain-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	IInterNetTopDomainObj readTopDomain( $implCommaIJavaOptAtomType$ pkey,
		boolean forceRead );

	IInterNetTopDomainObj readCachedTopDomain( $implCommaIJavaOptAtomType$ pkey );

	public void reallyDeepDisposeTopDomain( IInterNetTopDomainObj obj );

	void deepDisposeTopDomain( $implCommaIJavaOptAtomType$ pkey );

	/**
	 *	Internal use only.
	 */
	IInterNetTopDomainObj lockTopDomain( $implCommaIJavaOptAtomType$ pkey );

	/**
	 *	Return a sorted list of all the TopDomain-derived instances in the database.
	 *
	 *	@return	List of IInterNetTopDomainObj instance, sorted by their primary keys, which
	 *		may include an empty set.
	 */
	List<IInterNetTopDomainObj> readAllTopDomain();

	/**
	 *	Return a sorted map of all the TopDomain-derived instances in the database.
	 *
	 *	@return	List of IInterNetTopDomainObj instance, sorted by their primary keys, which
	 *		may include an empty set.
	 */
	List<IInterNetTopDomainObj> readAllTopDomain( boolean forceRead );

	List<IInterNetTopDomainObj> readCachedAllTopDomain();

	/**
	 *	Get the InterNetTopDomainObj instance for the primary key attributes.
	 *
	 *	@param	Id	The TopDomain key attribute of the instance generating the id.
	 *
	 *	@return	InterNetTopDomainObj cached instance for the primary key, or
	 *		null if no such instance exists.
	 */
	IInterNetTopDomainObj readTopDomainByIdIdx( ICFKeyHash384 Id );

	/**
	 *	Get the InterNetTopDomainObj instance for the primary key attributes.
	 *
	 *	@param	Id	The TopDomain key attribute of the instance generating the id.
	 *
	 *	@return	InterNetTopDomainObj refreshed instance for the primary key, or
	 *		null if no such instance exists.
	 */
	IInterNetTopDomainObj readTopDomainByIdIdx( ICFKeyHash384 Id,
		boolean forceRead );

	/**
	 *	Get the map of InterNetTopDomainObj instances sorted by their primary keys for the duplicate TenantIdx key.
	 *
	 *	@param	TenantId	The TopDomain key attribute of the instance generating the id.
	 *
	 *	@return	List of InterNetTopDomainObj cached instances sorted by their primary keys for the duplicate TenantIdx key,
	 *		which may be an empty set.
	 */
	List<IInterNetTopDomainObj> readTopDomainByTenantIdx( ICFKeyHash384 TenantId );

	/**
	 *	Get the map of InterNetTopDomainObj instances sorted by their primary keys for the duplicate TenantIdx key.
	 *
	 *	@param	TenantId	The TopDomain key attribute of the instance generating the id.
	 *
	 *	@return	List of InterNetTopDomainObj cached instances sorted by their primary keys for the duplicate TenantIdx key,
	 *		which may be an empty set.
	 */
	List<IInterNetTopDomainObj> readTopDomainByTenantIdx( ICFKeyHash384 TenantId,
		boolean forceRead );

	/**
	 *	Get the map of InterNetTopDomainObj instances sorted by their primary keys for the duplicate TldIdx key.
	 *
	 *	@param	TldId	The TopDomain key attribute of the instance generating the id.
	 *
	 *	@return	List of InterNetTopDomainObj cached instances sorted by their primary keys for the duplicate TldIdx key,
	 *		which may be an empty set.
	 */
	List<IInterNetTopDomainObj> readTopDomainByTldIdx( ICFKeyHash384 TldId );

	/**
	 *	Get the map of InterNetTopDomainObj instances sorted by their primary keys for the duplicate TldIdx key.
	 *
	 *	@param	TldId	The TopDomain key attribute of the instance generating the id.
	 *
	 *	@return	List of InterNetTopDomainObj cached instances sorted by their primary keys for the duplicate TldIdx key,
	 *		which may be an empty set.
	 */
	List<IInterNetTopDomainObj> readTopDomainByTldIdx( ICFKeyHash384 TldId,
		boolean forceRead );

	/**
	 *	Get the InterNetTopDomainObj instance for the unique NameIdx key.
	 *
	 *	@param	TldId	The TopDomain key attribute of the instance generating the id.
	 *
	 *	@param	Name	The TopDomain key attribute of the instance generating the id.
	 *
	 *	@return	InterNetTopDomainObj cached instance for the unique NameIdx key, or
	 *		null if no such instance exists.
	 */
	IInterNetTopDomainObj readTopDomainByNameIdx(ICFKeyHash384 TldId,
		String Name );

	/**
	 *	Get the InterNetTopDomainObj instance for the unique NameIdx key.
	 *
	 *	@param	TldId	The TopDomain key attribute of the instance generating the id.
	 *
	 *	@param	Name	The TopDomain key attribute of the instance generating the id.
	 *
	 *	@return	InterNetTopDomainObj refreshed instance for the unique NameIdx key, or
	 *		null if no such instance exists.
	 */
	IInterNetTopDomainObj readTopDomainByNameIdx(ICFKeyHash384 TldId,
		String Name,
		boolean forceRead );

	IInterNetTopDomainObj readCachedTopDomainByIdIdx( ICFKeyHash384 Id );

	List<IInterNetTopDomainObj> readCachedTopDomainByTenantIdx( ICFKeyHash384 TenantId );

	List<IInterNetTopDomainObj> readCachedTopDomainByTldIdx( ICFKeyHash384 TldId );

	IInterNetTopDomainObj readCachedTopDomainByNameIdx( ICFKeyHash384 TldId,
		String Name );

	void deepDisposeTopDomainByIdIdx( ICFKeyHash384 Id );

	void deepDisposeTopDomainByTenantIdx( ICFKeyHash384 TenantId );

	void deepDisposeTopDomainByTldIdx( ICFKeyHash384 TldId );

	void deepDisposeTopDomainByNameIdx( ICFKeyHash384 TldId,
		String Name );

	/**
	 *	Internal use only.
	 */
	IInterNetTopDomainObj updateTopDomain( IInterNetTopDomainObj Obj );

	/**
	 *	Internal use only.
	 */
	void deleteTopDomain( IInterNetTopDomainObj Obj );

	/**
	 *	Internal use only.
	 *
	 *	@param	Id	The TopDomain key attribute of the instance generating the id.
	 */
	void deleteTopDomainByIdIdx( ICFKeyHash384 Id );

	/**
	 *	Internal use only.
	 *
	 *	@param	TenantId	The TopDomain key attribute of the instance generating the id.
	 */
	void deleteTopDomainByTenantIdx( ICFKeyHash384 TenantId );

	/**
	 *	Internal use only.
	 *
	 *	@param	TldId	The TopDomain key attribute of the instance generating the id.
	 */
	void deleteTopDomainByTldIdx( ICFKeyHash384 TldId );

	/**
	 *	Internal use only.
	 *
	 *	@param	TldId	The TopDomain key attribute of the instance generating the id.
	 *
	 *	@param	Name	The TopDomain key attribute of the instance generating the id.
	 */
	void deleteTopDomainByNameIdx(ICFKeyHash384 TldId,
		String Name );
}
