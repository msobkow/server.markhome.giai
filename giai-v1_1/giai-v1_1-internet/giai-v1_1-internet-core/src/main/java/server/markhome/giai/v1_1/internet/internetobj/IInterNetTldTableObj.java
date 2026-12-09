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

public interface IInterNetTldTableObj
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
	 *	Instantiate a new Tld instance.
	 *
	 *	@return	A new instance.
	 */
	IInterNetTldObj newInstance();

	/**
	 *	Instantiate a new Tld edition of the specified Tld instance.
	 *
	 *	@return	A new edition.
	 */
	IInterNetTldEditObj newEditInstance( IInterNetTldObj orig );

	/**
	 *	Construct an appropriate subclass instance based on the specified class code.
	 *
	 *	@param	backingClassCode	The backing store class code used to identify the proposed instance class.
	 *
	 *	@return	IInterNetTldObj instance, which may be a subclass of a Tld instance.
	 */
	IInterNetTldObj constructByClassCode( int backingClassCode );

	/**
	 *	Internal use only.
	 */
	IInterNetTldObj realiseTld( IInterNetTldObj Obj );

	/**
	 *	Internal use only.
	 */
	IInterNetTldObj createTld( IInterNetTldObj Obj );

	/**
	 *	Read a Tld-derived instance by it's primary key.
	 *
	 *	@param	pkey	The primary key identifying the instance to read.
	 *
	 *	@return	The Tld-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	IInterNetTldObj readTld( $implCommaIJavaOptAtomType$ pkey );

	/**
	 *	Read a Tld-derived instance by it's primary key.
	 *
	 *	@param	pkey	The primary key identifying the instance to read.
	 *
	 *	@return	The Tld-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	IInterNetTldObj readTld( $implCommaIJavaOptAtomType$ pkey,
		boolean forceRead );

	IInterNetTldObj readCachedTld( $implCommaIJavaOptAtomType$ pkey );

	public void reallyDeepDisposeTld( IInterNetTldObj obj );

	void deepDisposeTld( $implCommaIJavaOptAtomType$ pkey );

	/**
	 *	Internal use only.
	 */
	IInterNetTldObj lockTld( $implCommaIJavaOptAtomType$ pkey );

	/**
	 *	Return a sorted list of all the Tld-derived instances in the database.
	 *
	 *	@return	List of IInterNetTldObj instance, sorted by their primary keys, which
	 *		may include an empty set.
	 */
	List<IInterNetTldObj> readAllTld();

	/**
	 *	Return a sorted map of all the Tld-derived instances in the database.
	 *
	 *	@return	List of IInterNetTldObj instance, sorted by their primary keys, which
	 *		may include an empty set.
	 */
	List<IInterNetTldObj> readAllTld( boolean forceRead );

	List<IInterNetTldObj> readCachedAllTld();

	/**
	 *	Get the InterNetTldObj instance for the primary key attributes.
	 *
	 *	@param	Id	The Tld key attribute of the instance generating the id.
	 *
	 *	@return	InterNetTldObj cached instance for the primary key, or
	 *		null if no such instance exists.
	 */
	IInterNetTldObj readTldByIdIdx( ICFKeyHash384 Id );

	/**
	 *	Get the InterNetTldObj instance for the primary key attributes.
	 *
	 *	@param	Id	The Tld key attribute of the instance generating the id.
	 *
	 *	@return	InterNetTldObj refreshed instance for the primary key, or
	 *		null if no such instance exists.
	 */
	IInterNetTldObj readTldByIdIdx( ICFKeyHash384 Id,
		boolean forceRead );

	/**
	 *	Get the map of InterNetTldObj instances sorted by their primary keys for the duplicate TenantIdx key.
	 *
	 *	@param	TenantId	The Tld key attribute of the instance generating the id.
	 *
	 *	@return	List of InterNetTldObj cached instances sorted by their primary keys for the duplicate TenantIdx key,
	 *		which may be an empty set.
	 */
	List<IInterNetTldObj> readTldByTenantIdx( ICFKeyHash384 TenantId );

	/**
	 *	Get the map of InterNetTldObj instances sorted by their primary keys for the duplicate TenantIdx key.
	 *
	 *	@param	TenantId	The Tld key attribute of the instance generating the id.
	 *
	 *	@return	List of InterNetTldObj cached instances sorted by their primary keys for the duplicate TenantIdx key,
	 *		which may be an empty set.
	 */
	List<IInterNetTldObj> readTldByTenantIdx( ICFKeyHash384 TenantId,
		boolean forceRead );

	/**
	 *	Get the InterNetTldObj instance for the unique NameIdx key.
	 *
	 *	@param	Name	The Tld key attribute of the instance generating the id.
	 *
	 *	@return	InterNetTldObj cached instance for the unique NameIdx key, or
	 *		null if no such instance exists.
	 */
	IInterNetTldObj readTldByNameIdx(String Name );

	/**
	 *	Get the InterNetTldObj instance for the unique NameIdx key.
	 *
	 *	@param	Name	The Tld key attribute of the instance generating the id.
	 *
	 *	@return	InterNetTldObj refreshed instance for the unique NameIdx key, or
	 *		null if no such instance exists.
	 */
	IInterNetTldObj readTldByNameIdx(String Name,
		boolean forceRead );

	IInterNetTldObj readCachedTldByIdIdx( ICFKeyHash384 Id );

	List<IInterNetTldObj> readCachedTldByTenantIdx( ICFKeyHash384 TenantId );

	IInterNetTldObj readCachedTldByNameIdx( String Name );

	void deepDisposeTldByIdIdx( ICFKeyHash384 Id );

	void deepDisposeTldByTenantIdx( ICFKeyHash384 TenantId );

	void deepDisposeTldByNameIdx( String Name );

	/**
	 *	Internal use only.
	 */
	IInterNetTldObj updateTld( IInterNetTldObj Obj );

	/**
	 *	Internal use only.
	 */
	void deleteTld( IInterNetTldObj Obj );

	/**
	 *	Internal use only.
	 *
	 *	@param	Id	The Tld key attribute of the instance generating the id.
	 */
	void deleteTldByIdIdx( ICFKeyHash384 Id );

	/**
	 *	Internal use only.
	 *
	 *	@param	TenantId	The Tld key attribute of the instance generating the id.
	 */
	void deleteTldByTenantIdx( ICFKeyHash384 TenantId );

	/**
	 *	Internal use only.
	 *
	 *	@param	Name	The Tld key attribute of the instance generating the id.
	 */
	void deleteTldByNameIdx(String Name );
}
