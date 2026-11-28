// Description: Java 25 Table Object interface for Secure.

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

package server.markhome.giai.v1_1.secure.secureobj;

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
import server.markhome.giai.v1_1.secure.secureprot.*;
import server.markhome.giai.v1_1.secure.secure.*;
import server.markhome.giai.v1_1.secure.securepubobj.*;
import server.markhome.giai.v1_1.secure.secureprotobj.*;

public interface ISecureISOCcyTableObj
{
	public ISecureSchemaObj getSchema();
	public void setSchema( ISecureSchemaObj value );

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
	ISecureISOCcyObj newInstance();

	/**
	 *	Instantiate a new ISOCcy edition of the specified ISOCcy instance.
	 *
	 *	@return	A new edition.
	 */
	ISecureISOCcyEditObj newEditInstance( ISecureISOCcyObj orig );

	/**
	 *	Construct an appropriate subclass instance based on the specified class code.
	 *
	 *	@param	backingClassCode	The backing store class code used to identify the proposed instance class.
	 *
	 *	@return	ISecureISOCcyObj instance, which may be a subclass of a ISOCcy instance.
	 */
	ISecureISOCcyObj constructByClassCode( int backingClassCode );

	/**
	 *	Internal use only.
	 */
	ISecureISOCcyObj realiseISOCcy( ISecureISOCcyObj Obj );

	/**
	 *	Internal use only.
	 */
	ISecureISOCcyObj createISOCcy( ISecureISOCcyObj Obj );

	/**
	 *	Read a ISOCcy-derived instance by it's primary key.
	 *
	 *	@param	pkey	The primary key identifying the instance to read.
	 *
	 *	@return	The ISOCcy-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	ISecureISOCcyObj readISOCcy( $implCommaIJavaOptAtomType$ pkey );

	/**
	 *	Read a ISOCcy-derived instance by it's primary key.
	 *
	 *	@param	pkey	The primary key identifying the instance to read.
	 *
	 *	@return	The ISOCcy-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	ISecureISOCcyObj readISOCcy( $implCommaIJavaOptAtomType$ pkey,
		boolean forceRead );

	ISecureISOCcyObj readCachedISOCcy( $implCommaIJavaOptAtomType$ pkey );

	public void reallyDeepDisposeISOCcy( ISecureISOCcyObj obj );

	void deepDisposeISOCcy( $implCommaIJavaOptAtomType$ pkey );

	/**
	 *	Internal use only.
	 */
	ISecureISOCcyObj lockISOCcy( $implCommaIJavaOptAtomType$ pkey );

	/**
	 *	Return a sorted list of all the ISOCcy-derived instances in the database.
	 *
	 *	@return	List of ISecureISOCcyObj instance, sorted by their primary keys, which
	 *		may include an empty set.
	 */
	List<ISecureISOCcyObj> readAllISOCcy();

	/**
	 *	Return a sorted map of all the ISOCcy-derived instances in the database.
	 *
	 *	@return	List of ISecureISOCcyObj instance, sorted by their primary keys, which
	 *		may include an empty set.
	 */
	List<ISecureISOCcyObj> readAllISOCcy( boolean forceRead );

	List<ISecureISOCcyObj> readCachedAllISOCcy();

	/**
	 *	Get the SecureISOCcyObj instance for the primary key attributes.
	 *
	 *	@param	ISOCcyId	The ISOCcy key attribute of the instance generating the id.
	 *
	 *	@return	SecureISOCcyObj cached instance for the primary key, or
	 *		null if no such instance exists.
	 */
	ISecureISOCcyObj readISOCcyByIdIdx( short ISOCcyId );

	/**
	 *	Get the SecureISOCcyObj instance for the primary key attributes.
	 *
	 *	@param	ISOCcyId	The ISOCcy key attribute of the instance generating the id.
	 *
	 *	@return	SecureISOCcyObj refreshed instance for the primary key, or
	 *		null if no such instance exists.
	 */
	ISecureISOCcyObj readISOCcyByIdIdx( short ISOCcyId,
		boolean forceRead );

	/**
	 *	Get the SecureISOCcyObj instance for the unique CcyCdIdx key.
	 *
	 *	@param	ISOCode	The ISOCcy key attribute of the instance generating the id.
	 *
	 *	@return	SecureISOCcyObj cached instance for the unique CcyCdIdx key, or
	 *		null if no such instance exists.
	 */
	ISecureISOCcyObj readISOCcyByCcyCdIdx(String ISOCode );

	/**
	 *	Get the SecureISOCcyObj instance for the unique CcyCdIdx key.
	 *
	 *	@param	ISOCode	The ISOCcy key attribute of the instance generating the id.
	 *
	 *	@return	SecureISOCcyObj refreshed instance for the unique CcyCdIdx key, or
	 *		null if no such instance exists.
	 */
	ISecureISOCcyObj readISOCcyByCcyCdIdx(String ISOCode,
		boolean forceRead );

	/**
	 *	Get the SecureISOCcyObj instance for the unique CcyNmIdx key.
	 *
	 *	@param	Name	The ISOCcy key attribute of the instance generating the id.
	 *
	 *	@return	SecureISOCcyObj cached instance for the unique CcyNmIdx key, or
	 *		null if no such instance exists.
	 */
	ISecureISOCcyObj readISOCcyByCcyNmIdx(String Name );

	/**
	 *	Get the SecureISOCcyObj instance for the unique CcyNmIdx key.
	 *
	 *	@param	Name	The ISOCcy key attribute of the instance generating the id.
	 *
	 *	@return	SecureISOCcyObj refreshed instance for the unique CcyNmIdx key, or
	 *		null if no such instance exists.
	 */
	ISecureISOCcyObj readISOCcyByCcyNmIdx(String Name,
		boolean forceRead );

	ISecureISOCcyObj readCachedISOCcyByIdIdx( short ISOCcyId );

	ISecureISOCcyObj readCachedISOCcyByCcyCdIdx( String ISOCode );

	ISecureISOCcyObj readCachedISOCcyByCcyNmIdx( String Name );

	void deepDisposeISOCcyByIdIdx( short ISOCcyId );

	void deepDisposeISOCcyByCcyCdIdx( String ISOCode );

	void deepDisposeISOCcyByCcyNmIdx( String Name );

	/**
	 *	Internal use only.
	 */
	ISecureISOCcyObj updateISOCcy( ISecureISOCcyObj Obj );

	/**
	 *	Internal use only.
	 */
	void deleteISOCcy( ISecureISOCcyObj Obj );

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
