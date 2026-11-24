// Description: Java 25 Public Table Object interface for SecurePub.

/*
 *	server.markhome.giai.Secure
 *
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow
 *	
 *	Guided Intelligence Architecture Implementation 1.1 Secure - Security Services
 *	
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow mark.sobkow@gmail.com
 *	
 *	These files are part of Guided Intelligence Architecture Implementation Security Services.
 *	
 *	Licensed under the Apache License, Version 2.0 (the "License"); you may not use this
 *	file except in compliance with the License.  You may obtain a copy of the License at
 *	
 *	http://www.apache.org/licenses/LICENSE-2.0
 *	
 *	Yorkton Code Fractal Security Services is distributed in the hope that it will be useful,
 *	but WITHOUT ANY WARRANTY; without even the implied warranty of MERCHANTABILITY
 *	or FITNESS FOR A PARTICULAR PURPOSE express or implied unless required by
 *	Canadian Software Standards or International Law or Treaties.
 *	
 *	See the License for the specific language governing permissions and limitations under
 *	the License.
 *	
 */

package server.markhome.giai.v1_1.secure.securepubobj;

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

public interface ISecurePubISOCcyTableObj
{
	public ISecurePubSchemaObj getSchema();
	public void setSchema( ISecurePubSchemaObj value );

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
	 *	Instantiate a new ISOCcy instance.
	 *
	 *	@return	A new instance.
	 */
	ISecurePubISOCcyObj newInstance();

	/**
	 *	Instantiate a new ISOCcy edition of the specified ISOCcy instance.
	 *
	 *	@return	A new edition.
	 */
	ISecurePubISOCcyEditObj newEditInstance( ISecurePubISOCcyObj orig );

	/**
	 *	Construct an appropriate subclass instance based on the specified class code.
	 *
	 *	@param	backingClassCode	The backing store class code used to identify the proposed instance class.
	 *
	 *	@return	ISecurePubISOCcyObj instance, which may be a subclass of a ISOCcy instance.
	 */
	ISecurePubISOCcyObj constructByClassCode( int backingClassCode );

	/**
	 *	Internal use only.
	 */
	ISecurePubISOCcyObj realiseISOCcy( ISecurePubISOCcyObj Obj );

	/**
	 *	Internal use only.
	 */
	ISecurePubISOCcyObj createISOCcy( ISecurePubISOCcyObj Obj );

	/**
	 *	Read a ISOCcy-derived instance by it's primary key.
	 *
	 *	@param	pkey	The primary key identifying the instance to read.
	 *
	 *	@return	The ISOCcy-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	ISecurePubISOCcyObj readISOCcy( Short pkey );

	/**
	 *	Read a ISOCcy-derived instance by it's primary key.
	 *
	 *	@param	pkey	The primary key identifying the instance to read.
	 *
	 *	@return	The ISOCcy-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	ISecurePubISOCcyObj readISOCcy( Short pkey,
		boolean forceRead );

	ISecurePubISOCcyObj readCachedISOCcy( Short pkey );

	public void reallyDeepDisposeISOCcy( ISecurePubISOCcyObj obj );

	void deepDisposeISOCcy( Short pkey );

	/**
	 *	Internal use only.
	 */
	ISecurePubISOCcyObj lockISOCcy( Short pkey );

	/**
	 *	Return a sorted list of all the ISOCcy-derived instances in the database.
	 *
	 *	@return	List of ISecurePubISOCcyObj instance, sorted by their primary keys, which
	 *		may include an empty set.
	 */
	List<ISecurePubISOCcyObj> readAllISOCcy();

	/**
	 *	Return a sorted map of all the ISOCcy-derived instances in the database.
	 *
	 *	@return	List of ISecurePubISOCcyObj instance, sorted by their primary keys, which
	 *		may include an empty set.
	 */
	List<ISecurePubISOCcyObj> readAllISOCcy( boolean forceRead );

	List<ISecurePubISOCcyObj> readCachedAllISOCcy();

	/**
	 *	Get the SecurePubISOCcyObj instance for the primary key attributes.
	 *
	 *	@param	ISOCcyId	The ISOCcy key attribute of the instance generating the id.
	 *
	 *	@return	SecurePubISOCcyObj cached instance for the primary key, or
	 *		null if no such instance exists.
	 */
	ISecurePubISOCcyObj readISOCcyByIdIdx( short ISOCcyId );

	/**
	 *	Get the SecurePubISOCcyObj instance for the primary key attributes.
	 *
	 *	@param	ISOCcyId	The ISOCcy key attribute of the instance generating the id.
	 *
	 *	@return	SecurePubISOCcyObj refreshed instance for the primary key, or
	 *		null if no such instance exists.
	 */
	ISecurePubISOCcyObj readISOCcyByIdIdx( short ISOCcyId,
		boolean forceRead );

	/**
	 *	Get the SecurePubISOCcyObj instance for the unique CcyCdIdx key.
	 *
	 *	@param	ISOCode	The ISOCcy key attribute of the instance generating the id.
	 *
	 *	@return	SecurePubISOCcyObj cached instance for the unique CcyCdIdx key, or
	 *		null if no such instance exists.
	 */
	ISecurePubISOCcyObj readISOCcyByCcyCdIdx(String ISOCode );

	/**
	 *	Get the SecurePubISOCcyObj instance for the unique CcyCdIdx key.
	 *
	 *	@param	ISOCode	The ISOCcy key attribute of the instance generating the id.
	 *
	 *	@return	SecurePubISOCcyObj refreshed instance for the unique CcyCdIdx key, or
	 *		null if no such instance exists.
	 */
	ISecurePubISOCcyObj readISOCcyByCcyCdIdx(String ISOCode,
		boolean forceRead );

	/**
	 *	Get the SecurePubISOCcyObj instance for the unique CcyNmIdx key.
	 *
	 *	@param	Name	The ISOCcy key attribute of the instance generating the id.
	 *
	 *	@return	SecurePubISOCcyObj cached instance for the unique CcyNmIdx key, or
	 *		null if no such instance exists.
	 */
	ISecurePubISOCcyObj readISOCcyByCcyNmIdx(String Name );

	/**
	 *	Get the SecurePubISOCcyObj instance for the unique CcyNmIdx key.
	 *
	 *	@param	Name	The ISOCcy key attribute of the instance generating the id.
	 *
	 *	@return	SecurePubISOCcyObj refreshed instance for the unique CcyNmIdx key, or
	 *		null if no such instance exists.
	 */
	ISecurePubISOCcyObj readISOCcyByCcyNmIdx(String Name,
		boolean forceRead );

	ISecurePubISOCcyObj readCachedISOCcyByIdIdx( short ISOCcyId );

	ISecurePubISOCcyObj readCachedISOCcyByCcyCdIdx( String ISOCode );

	ISecurePubISOCcyObj readCachedISOCcyByCcyNmIdx( String Name );

	void deepDisposeISOCcyByIdIdx( short ISOCcyId );

	void deepDisposeISOCcyByCcyCdIdx( String ISOCode );

	void deepDisposeISOCcyByCcyNmIdx( String Name );

	/**
	 *	Internal use only.
	 */
	ISecurePubISOCcyObj updateISOCcy( ISecurePubISOCcyObj Obj );

	/**
	 *	Internal use only.
	 */
	void deleteISOCcy( ISecurePubISOCcyObj Obj );

	/**
	 *	Internal use only.
	 *
	 *	@param	ISOCcyId	The ISOCcy key attribute of the instance generating the id.
	 */
	void deleteISOCcyByIdIdx( short ISOCcyId );

	/**
	 *	Internal use only.
	 *
	 *	@param	ISOCode	The ISOCcy key attribute of the instance generating the id.
	 */
	void deleteISOCcyByCcyCdIdx(String ISOCode );

	/**
	 *	Internal use only.
	 *
	 *	@param	Name	The ISOCcy key attribute of the instance generating the id.
	 */
	void deleteISOCcyByCcyNmIdx(String Name );
}
