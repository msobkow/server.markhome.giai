// Description: Java 25 Table Object interface for InterNet.

/*
 *	server.markhome.giai.BusModel
 *
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow
 *	
 *	Guided Intelligence Architecture Implementation BusModel - Business Application Model
 *	
 *	Copyright 2016-2027 Mark Stephen Sobkow
 *	
 *	This file is part of the Yorkton Code Fractal Business Model.
 *	
 *	Guided Intelligence Architecture Implementation BusModel - Business Application Model
 *	is available under dual commercial license from Mark Stephen Sobkow, or under the terms
 *	of the GNU General Public License, Version 3 or later with classpath exception.
 *	
 *	Guided Intelligence Architecture Implementation BusModel - Business Application Model is
 *	free software: you can redistribute it and/or modify it under the terms of the GNU General
 *	Public License as published by the Free Software Foundation, either version 3 of the License, or
 *	(at your option) any later version.
 *	
 *	Guided Intelligence Architecture Implementation BusModel - Business Application Model is
 *	distributed in the hope that it will be useful, but WITHOUT ANY WARRANTY; without even
 *	the implied warranty of MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE express or
 *	implied unless required by Canadian Software Standards or International Law and Treaties.
 *	
 *	You should have received a copy of the GNU General Public License along with
 *	Guided Intelligence Architecture Implementation BusModel - Business Application Model.
 *	If not, see https://www.gnu.org/licenses/.
 *	
 *	If you wish to modify and use this code without publishing your changes, or integrate
 *	it with proprietary code, please contact Mark Stephen Sobkow for a commercial license
 *	at mark.sobkow@gmail.com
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

public interface IInterNetLicenseTableObj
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
	 *	Instantiate a new License instance.
	 *
	 *	@return	A new instance.
	 */
	IInterNetLicenseObj newInstance();

	/**
	 *	Instantiate a new License edition of the specified License instance.
	 *
	 *	@return	A new edition.
	 */
	IInterNetLicenseEditObj newEditInstance( IInterNetLicenseObj orig );

	/**
	 *	Construct an appropriate subclass instance based on the specified class code.
	 *
	 *	@param	backingClassCode	The backing store class code used to identify the proposed instance class.
	 *
	 *	@return	IInterNetLicenseObj instance, which may be a subclass of a License instance.
	 */
	IInterNetLicenseObj constructByClassCode( int backingClassCode );

	/**
	 *	Internal use only.
	 */
	IInterNetLicenseObj realiseLicense( IInterNetLicenseObj Obj );

	/**
	 *	Internal use only.
	 */
	IInterNetLicenseObj createLicense( IInterNetLicenseObj Obj );

	/**
	 *	Read a License-derived instance by it's primary key.
	 *
	 *	@param	pkey	The primary key identifying the instance to read.
	 *
	 *	@return	The License-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	IInterNetLicenseObj readLicense( $implCommaIJavaOptAtomType$ pkey );

	/**
	 *	Read a License-derived instance by it's primary key.
	 *
	 *	@param	pkey	The primary key identifying the instance to read.
	 *
	 *	@return	The License-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	IInterNetLicenseObj readLicense( $implCommaIJavaOptAtomType$ pkey,
		boolean forceRead );

	IInterNetLicenseObj readCachedLicense( $implCommaIJavaOptAtomType$ pkey );

	public void reallyDeepDisposeLicense( IInterNetLicenseObj obj );

	void deepDisposeLicense( $implCommaIJavaOptAtomType$ pkey );

	/**
	 *	Internal use only.
	 */
	IInterNetLicenseObj lockLicense( $implCommaIJavaOptAtomType$ pkey );

	/**
	 *	Return a sorted list of all the License-derived instances in the database.
	 *
	 *	@return	List of IInterNetLicenseObj instance, sorted by their primary keys, which
	 *		may include an empty set.
	 */
	List<IInterNetLicenseObj> readAllLicense();

	/**
	 *	Return a sorted map of all the License-derived instances in the database.
	 *
	 *	@return	List of IInterNetLicenseObj instance, sorted by their primary keys, which
	 *		may include an empty set.
	 */
	List<IInterNetLicenseObj> readAllLicense( boolean forceRead );

	List<IInterNetLicenseObj> readCachedAllLicense();

	/**
	 *	Get the InterNetLicenseObj instance for the primary key attributes.
	 *
	 *	@param	Id	The License key attribute of the instance generating the id.
	 *
	 *	@return	InterNetLicenseObj cached instance for the primary key, or
	 *		null if no such instance exists.
	 */
	IInterNetLicenseObj readLicenseByIdIdx( ICFKeyHash256 Id );

	/**
	 *	Get the InterNetLicenseObj instance for the primary key attributes.
	 *
	 *	@param	Id	The License key attribute of the instance generating the id.
	 *
	 *	@return	InterNetLicenseObj refreshed instance for the primary key, or
	 *		null if no such instance exists.
	 */
	IInterNetLicenseObj readLicenseByIdIdx( ICFKeyHash256 Id,
		boolean forceRead );

	/**
	 *	Get the map of InterNetLicenseObj instances sorted by their primary keys for the duplicate LicnTenantIdx key.
	 *
	 *	@param	TenantId	The License key attribute of the instance generating the id.
	 *
	 *	@return	List of InterNetLicenseObj cached instances sorted by their primary keys for the duplicate LicnTenantIdx key,
	 *		which may be an empty set.
	 */
	List<IInterNetLicenseObj> readLicenseByLicnTenantIdx( ICFKeyHash256 TenantId );

	/**
	 *	Get the map of InterNetLicenseObj instances sorted by their primary keys for the duplicate LicnTenantIdx key.
	 *
	 *	@param	TenantId	The License key attribute of the instance generating the id.
	 *
	 *	@return	List of InterNetLicenseObj cached instances sorted by their primary keys for the duplicate LicnTenantIdx key,
	 *		which may be an empty set.
	 */
	List<IInterNetLicenseObj> readLicenseByLicnTenantIdx( ICFKeyHash256 TenantId,
		boolean forceRead );

	/**
	 *	Get the map of InterNetLicenseObj instances sorted by their primary keys for the duplicate DomainIdx key.
	 *
	 *	@param	TopDomainId	The License key attribute of the instance generating the id.
	 *
	 *	@return	List of InterNetLicenseObj cached instances sorted by their primary keys for the duplicate DomainIdx key,
	 *		which may be an empty set.
	 */
	List<IInterNetLicenseObj> readLicenseByDomainIdx( ICFKeyHash256 TopDomainId );

	/**
	 *	Get the map of InterNetLicenseObj instances sorted by their primary keys for the duplicate DomainIdx key.
	 *
	 *	@param	TopDomainId	The License key attribute of the instance generating the id.
	 *
	 *	@return	List of InterNetLicenseObj cached instances sorted by their primary keys for the duplicate DomainIdx key,
	 *		which may be an empty set.
	 */
	List<IInterNetLicenseObj> readLicenseByDomainIdx( ICFKeyHash256 TopDomainId,
		boolean forceRead );

	/**
	 *	Get the InterNetLicenseObj instance for the unique UNameIdx key.
	 *
	 *	@param	TopDomainId	The License key attribute of the instance generating the id.
	 *
	 *	@param	Name	The License key attribute of the instance generating the id.
	 *
	 *	@return	InterNetLicenseObj cached instance for the unique UNameIdx key, or
	 *		null if no such instance exists.
	 */
	IInterNetLicenseObj readLicenseByUNameIdx(ICFKeyHash256 TopDomainId,
		String Name );

	/**
	 *	Get the InterNetLicenseObj instance for the unique UNameIdx key.
	 *
	 *	@param	TopDomainId	The License key attribute of the instance generating the id.
	 *
	 *	@param	Name	The License key attribute of the instance generating the id.
	 *
	 *	@return	InterNetLicenseObj refreshed instance for the unique UNameIdx key, or
	 *		null if no such instance exists.
	 */
	IInterNetLicenseObj readLicenseByUNameIdx(ICFKeyHash256 TopDomainId,
		String Name,
		boolean forceRead );

	IInterNetLicenseObj readCachedLicenseByIdIdx( ICFKeyHash256 Id );

	List<IInterNetLicenseObj> readCachedLicenseByLicnTenantIdx( ICFKeyHash256 TenantId );

	List<IInterNetLicenseObj> readCachedLicenseByDomainIdx( ICFKeyHash256 TopDomainId );

	IInterNetLicenseObj readCachedLicenseByUNameIdx( ICFKeyHash256 TopDomainId,
		String Name );

	void deepDisposeLicenseByIdIdx( ICFKeyHash256 Id );

	void deepDisposeLicenseByLicnTenantIdx( ICFKeyHash256 TenantId );

	void deepDisposeLicenseByDomainIdx( ICFKeyHash256 TopDomainId );

	void deepDisposeLicenseByUNameIdx( ICFKeyHash256 TopDomainId,
		String Name );

	/**
	 *	Internal use only.
	 */
	IInterNetLicenseObj updateLicense( IInterNetLicenseObj Obj );

	/**
	 *	Internal use only.
	 */
	void deleteLicense( IInterNetLicenseObj Obj );

	/**
	 *	Internal use only.
	 *
	 *	@param	Id	The License key attribute of the instance generating the id.
	 */
	void deleteLicenseByIdIdx( ICFKeyHash256 Id );

	/**
	 *	Internal use only.
	 *
	 *	@param	TenantId	The License key attribute of the instance generating the id.
	 */
	void deleteLicenseByLicnTenantIdx( ICFKeyHash256 TenantId );

	/**
	 *	Internal use only.
	 *
	 *	@param	TopDomainId	The License key attribute of the instance generating the id.
	 */
	void deleteLicenseByDomainIdx( ICFKeyHash256 TopDomainId );

	/**
	 *	Internal use only.
	 *
	 *	@param	TopDomainId	The License key attribute of the instance generating the id.
	 *
	 *	@param	Name	The License key attribute of the instance generating the id.
	 */
	void deleteLicenseByUNameIdx(ICFKeyHash256 TopDomainId,
		String Name );
}
