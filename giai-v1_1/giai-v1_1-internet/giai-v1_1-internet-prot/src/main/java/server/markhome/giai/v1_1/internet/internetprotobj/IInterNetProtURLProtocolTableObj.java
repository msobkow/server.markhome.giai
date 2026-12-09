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

public interface IInterNetProtURLProtocolTableObj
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
	 *	Instantiate a new URLProtocol instance.
	 *
	 *	@return	A new instance.
	 */
	IInterNetProtURLProtocolObj newInstance();

	/**
	 *	Instantiate a new URLProtocol edition of the specified URLProtocol instance.
	 *
	 *	@return	A new edition.
	 */
	IInterNetProtURLProtocolEditObj newEditInstance( IInterNetProtURLProtocolObj orig );

	/**
	 *	Construct an appropriate subclass instance based on the specified class code.
	 *
	 *	@param	backingClassCode	The backing store class code used to identify the proposed instance class.
	 *
	 *	@return	IInterNetProtURLProtocolEditObj instance, which may be a subclass of a URLProtocol instance.
	 */
	IInterNetProtURLProtocolObj constructByClassCode( int backingClassCode );

	/**
	 *	Internal use only.
	 */
	IInterNetProtURLProtocolObj realiseURLProtocol( IInterNetProtURLProtocolObj Obj );

	/**
	 *	Internal use only.
	 */
	IInterNetProtURLProtocolObj createURLProtocol( IInterNetProtURLProtocolObj Obj );

	/**
	 *	Read a URLProtocol-derived instance by it's primary key.
	 *
	 *	@param	pkey	The primary key identifying the instance to read.
	 *
	 *	@return	The URLProtocol-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	IInterNetProtURLProtocolObj readURLProtocol( Integer pkey );

	/**
	 *	Read a URLProtocol-derived instance by it's primary key.
	 *
	 *	@param	pkey	The primary key identifying the instance to read.
	 *
	 *	@return	The URLProtocol-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	IInterNetProtURLProtocolObj readURLProtocol( Integer pkey,
		boolean forceRead );

	IInterNetProtURLProtocolObj readCachedURLProtocol( Integer pkey );

	public void reallyDeepDisposeURLProtocol( IInterNetProtURLProtocolObj obj );

	void deepDisposeURLProtocol( Integer pkey );

	/**
	 *	Internal use only.
	 */
	IInterNetProtURLProtocolObj lockURLProtocol( Integer pkey );

	/**
	 *	Return a sorted list of all the URLProtocol-derived instances in the database.
	 *
	 *	@return	List of IInterNetProtURLProtocolObj instance, sorted by their primary keys, which
	 *		may include an empty set.
	 */
	List<IInterNetProtURLProtocolObj> readAllURLProtocol();

	/**
	 *	Return a sorted map of all the URLProtocol-derived instances in the database.
	 *
	 *	@return	List of IInterNetProtURLProtocolObj instance, sorted by their primary keys, which
	 *		may include an empty set.
	 */
	List<IInterNetProtURLProtocolObj> readAllURLProtocol( boolean forceRead );

	List<IInterNetProtURLProtocolObj> readCachedAllURLProtocol();

	/**
	 *	Get the IInterNetProtURLProtocolObj instance for the primary key attributes.
	 *
	 *	@param	URLProtocolId	The URLProtocol key attribute of the instance generating the id.
	 *
	 *	@return	IInterNetProtURLProtocolObj cached instance for the primary key, or
	 *		null if no such instance exists.
	 */
	IInterNetProtURLProtocolObj readURLProtocolByIdIdx( int URLProtocolId );

	/**
	 *	Get the IInterNetProtURLProtocolObj instance for the primary key attributes.
	 *
	 *	@param	URLProtocolId	The URLProtocol key attribute of the instance generating the id.
	 *
	 *	@return	IInterNetProtURLProtocolObj refreshed instance for the primary key, or
	 *		null if no such instance exists.
	 */
	IInterNetProtURLProtocolObj readURLProtocolByIdIdx( int URLProtocolId,
		boolean forceRead );

	/**
	 *	Get the IInterNetProtURLProtocolObj instance for the unique UNameIdx key.
	 *
	 *	@param	Name	The URLProtocol key attribute of the instance generating the id.
	 *
	 *	@return	IInterNetProtURLProtocolObj cached instance for the unique UNameIdx key, or
	 *		null if no such instance exists.
	 */
	IInterNetProtURLProtocolObj readURLProtocolByUNameIdx(String Name );

	/**
	 *	Get the IInterNetProtURLProtocolObj instance for the unique UNameIdx key.
	 *
	 *	@param	Name	The URLProtocol key attribute of the instance generating the id.
	 *
	 *	@return	IInterNetProtURLProtocolObj refreshed instance for the unique UNameIdx key, or
	 *		null if no such instance exists.
	 */
	IInterNetProtURLProtocolObj readURLProtocolByUNameIdx(String Name,
		boolean forceRead );

	/**
	 *	Get the map of List<IInterNetProtURLProtocolObj> instances sorted by their primary keys for the duplicate IsSecureIdx key.
	 *
	 *	@param	IsSecure	The URLProtocol key attribute of the instance generating the id.
	 *
	 *	@return	List of List<IInterNetProtURLProtocolObj> cached instances sorted by their primary keys for the duplicate IsSecureIdx key,
	 *		which may be an empty set.
	 */
	List<IInterNetProtURLProtocolObj> readURLProtocolByIsSecureIdx( boolean IsSecure );

	/**
	 *	Get the map of List<IInterNetProtURLProtocolObj> instances sorted by their primary keys for the duplicate IsSecureIdx key.
	 *
	 *	@param	IsSecure	The URLProtocol key attribute of the instance generating the id.
	 *
	 *	@return	List of List<IInterNetProtURLProtocolObj> cached instances sorted by their primary keys for the duplicate IsSecureIdx key,
	 *		which may be an empty set.
	 */
	List<IInterNetProtURLProtocolObj> readURLProtocolByIsSecureIdx( boolean IsSecure,
		boolean forceRead );

	IInterNetProtURLProtocolObj readCachedURLProtocolByIdIdx( int URLProtocolId );

	IInterNetProtURLProtocolObj readCachedURLProtocolByUNameIdx( String Name );

	List<List<IInterNetProtURLProtocolObj>> readCachedURLProtocolByIsSecureIdx( boolean IsSecure );

	void deepDisposeURLProtocolByIdIdx( int URLProtocolId );

	void deepDisposeURLProtocolByUNameIdx( String Name );

	void deepDisposeURLProtocolByIsSecureIdx( boolean IsSecure );

	/**
	 *	Internal use only.
	 */
	IInterNetProtURLProtocolObj updateURLProtocol( IInterNetProtURLProtocolObj Obj );

	/**
	 *	Internal use only.
	 */
	void deleteURLProtocol( IInterNetProtURLProtocolObj Obj );

	/**
	 *	Internal use only.
	 *
	 *	@param	URLProtocolId	The URLProtocol key attribute of the instance generating the id.
	 */
	void deleteURLProtocolByIdIdx( int URLProtocolId );

	/**
	 *	Internal use only.
	 *
	 *	@param	Name	The URLProtocol key attribute of the instance generating the id.
	 */
	void deleteURLProtocolByUNameIdx(String Name );

	/**
	 *	Internal use only.
	 *
	 *	@param	IsSecure	The URLProtocol key attribute of the instance generating the id.
	 */
	void deleteURLProtocolByIsSecureIdx( boolean IsSecure );
}
