// Description: Java 25 Protected Table Object interface for InterNetProt.

/*
 *	server.markhome.giai.InterNet
 *
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow
 *	
 *	Guided Intelligence Architecture Implementation Internet Essentials
 *	
 *	This file is part of Guided Intelligence Architecture Implementation.
 *	
 *	Licensed under the Apache License, Version 2.0 (the "License"); you may not use this
 *	file except in compliance with the License.  You may obtain a copy of the License at
 *	
 *	http://www.apache.org/licenses/LICENSE-2.0
 *	
 *	Guided Intelligence Architecture Implementation InterNet Essentials is distributed in
 *	the hope that it will be useful, but WITHOUT ANY WARRANTY; without even the implied
 *	warranty of MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE express or implied unless
 *	required by Canadian Software Standards or International Law or Treaties.
 *	
 */

package server.markhome.giai.v1_1.secure.secureprotobj;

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
import server.markhome.giai.v1_1.internet.internetprot.*;
import server.markhome.giai.v1_1.secure.securepubobj.*;
import server.markhome.giai.v1_1.internet.internetpubobj.*;

public interface IInterNetProtLicenseTableObj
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
	 *	Instantiate a new License instance.
	 *
	 *	@return	A new instance.
	 */
	IInterNetProtLicenseObj newInstance();

	/**
	 *	Instantiate a new License edition of the specified License instance.
	 *
	 *	@return	A new edition.
	 */
	IInterNetProtLicenseEditObj newEditInstance( IInterNetProtLicenseObj orig );

	/**
	 *	Construct an appropriate subclass instance based on the specified class code.
	 *
	 *	@param	backingClassCode	The backing store class code used to identify the proposed instance class.
	 *
	 *	@return	IInterNetProtLicenseEditObj instance, which may be a subclass of a License instance.
	 */
	IInterNetProtLicenseObj constructByClassCode( int backingClassCode );

	/**
	 *	Internal use only.
	 */
	IInterNetProtLicenseObj realiseLicense( IInterNetProtLicenseObj Obj );

	/**
	 *	Internal use only.
	 */
	IInterNetProtLicenseObj createLicense( IInterNetProtLicenseObj Obj );

	/**
	 *	Read a License-derived instance by it's primary key.
	 *
	 *	@param	pkey	The primary key identifying the instance to read.
	 *
	 *	@return	The License-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	IInterNetProtLicenseObj readLicense( CFDbKeyHash256 pkey );

	/**
	 *	Read a License-derived instance by it's primary key.
	 *
	 *	@param	pkey	The primary key identifying the instance to read.
	 *
	 *	@return	The License-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	IInterNetProtLicenseObj readLicense( CFDbKeyHash256 pkey,
		boolean forceRead );

	IInterNetProtLicenseObj readCachedLicense( CFDbKeyHash256 pkey );

	public void reallyDeepDisposeLicense( IInterNetProtLicenseObj obj );

	void deepDisposeLicense( CFDbKeyHash256 pkey );

	/**
	 *	Internal use only.
	 */
	IInterNetProtLicenseObj lockLicense( CFDbKeyHash256 pkey );

	/**
	 *	Return a sorted list of all the License-derived instances in the database.
	 *
	 *	@return	List of IInterNetProtLicenseObj instance, sorted by their primary keys, which
	 *		may include an empty set.
	 */
	List<IInterNetProtLicenseObj> readAllLicense();

	/**
	 *	Return a sorted map of all the License-derived instances in the database.
	 *
	 *	@return	List of IInterNetProtLicenseObj instance, sorted by their primary keys, which
	 *		may include an empty set.
	 */
	List<IInterNetProtLicenseObj> readAllLicense( boolean forceRead );

	List<IInterNetProtLicenseObj> readCachedAllLicense();

	/**
	 *	Get the IInterNetProtLicenseObj instance for the primary key attributes.
	 *
	 *	@param	Id	The License key attribute of the instance generating the id.
	 *
	 *	@return	IInterNetProtLicenseObj cached instance for the primary key, or
	 *		null if no such instance exists.
	 */
	IInterNetProtLicenseObj readLicenseByIdIdx( ICFKeyHash256 Id );

	/**
	 *	Get the IInterNetProtLicenseObj instance for the primary key attributes.
	 *
	 *	@param	Id	The License key attribute of the instance generating the id.
	 *
	 *	@return	IInterNetProtLicenseObj refreshed instance for the primary key, or
	 *		null if no such instance exists.
	 */
	IInterNetProtLicenseObj readLicenseByIdIdx( ICFKeyHash256 Id,
		boolean forceRead );

	/**
	 *	Get the map of List<IInterNetProtLicenseObj> instances sorted by their primary keys for the duplicate LicnTenantIdx key.
	 *
	 *	@param	TenantId	The License key attribute of the instance generating the id.
	 *
	 *	@return	List of List<IInterNetProtLicenseObj> cached instances sorted by their primary keys for the duplicate LicnTenantIdx key,
	 *		which may be an empty set.
	 */
	List<IInterNetProtLicenseObj> readLicenseByLicnTenantIdx( ICFKeyHash256 TenantId );

	/**
	 *	Get the map of List<IInterNetProtLicenseObj> instances sorted by their primary keys for the duplicate LicnTenantIdx key.
	 *
	 *	@param	TenantId	The License key attribute of the instance generating the id.
	 *
	 *	@return	List of List<IInterNetProtLicenseObj> cached instances sorted by their primary keys for the duplicate LicnTenantIdx key,
	 *		which may be an empty set.
	 */
	List<IInterNetProtLicenseObj> readLicenseByLicnTenantIdx( ICFKeyHash256 TenantId,
		boolean forceRead );

	/**
	 *	Get the map of List<IInterNetProtLicenseObj> instances sorted by their primary keys for the duplicate DomainIdx key.
	 *
	 *	@param	TopDomainId	The License key attribute of the instance generating the id.
	 *
	 *	@return	List of List<IInterNetProtLicenseObj> cached instances sorted by their primary keys for the duplicate DomainIdx key,
	 *		which may be an empty set.
	 */
	List<IInterNetProtLicenseObj> readLicenseByDomainIdx( ICFKeyHash256 TopDomainId );

	/**
	 *	Get the map of List<IInterNetProtLicenseObj> instances sorted by their primary keys for the duplicate DomainIdx key.
	 *
	 *	@param	TopDomainId	The License key attribute of the instance generating the id.
	 *
	 *	@return	List of List<IInterNetProtLicenseObj> cached instances sorted by their primary keys for the duplicate DomainIdx key,
	 *		which may be an empty set.
	 */
	List<IInterNetProtLicenseObj> readLicenseByDomainIdx( ICFKeyHash256 TopDomainId,
		boolean forceRead );

	/**
	 *	Get the IInterNetProtLicenseObj instance for the unique UNameIdx key.
	 *
	 *	@param	TopDomainId	The License key attribute of the instance generating the id.
	 *
	 *	@param	Name	The License key attribute of the instance generating the id.
	 *
	 *	@return	IInterNetProtLicenseObj cached instance for the unique UNameIdx key, or
	 *		null if no such instance exists.
	 */
	IInterNetProtLicenseObj readLicenseByUNameIdx(ICFKeyHash256 TopDomainId,
		String Name );

	/**
	 *	Get the IInterNetProtLicenseObj instance for the unique UNameIdx key.
	 *
	 *	@param	TopDomainId	The License key attribute of the instance generating the id.
	 *
	 *	@param	Name	The License key attribute of the instance generating the id.
	 *
	 *	@return	IInterNetProtLicenseObj refreshed instance for the unique UNameIdx key, or
	 *		null if no such instance exists.
	 */
	IInterNetProtLicenseObj readLicenseByUNameIdx(ICFKeyHash256 TopDomainId,
		String Name,
		boolean forceRead );

	IInterNetProtLicenseObj readCachedLicenseByIdIdx( ICFKeyHash256 Id );

	List<List<IInterNetProtLicenseObj>> readCachedLicenseByLicnTenantIdx( ICFKeyHash256 TenantId );

	List<List<IInterNetProtLicenseObj>> readCachedLicenseByDomainIdx( ICFKeyHash256 TopDomainId );

	IInterNetProtLicenseObj readCachedLicenseByUNameIdx( ICFKeyHash256 TopDomainId,
		String Name );

	void deepDisposeLicenseByIdIdx( ICFKeyHash256 Id );

	void deepDisposeLicenseByLicnTenantIdx( ICFKeyHash256 TenantId );

	void deepDisposeLicenseByDomainIdx( ICFKeyHash256 TopDomainId );

	void deepDisposeLicenseByUNameIdx( ICFKeyHash256 TopDomainId,
		String Name );

	/**
	 *	Internal use only.
	 */
	IInterNetProtLicenseObj updateLicense( IInterNetProtLicenseObj Obj );

	/**
	 *	Internal use only.
	 */
	void deleteLicense( IInterNetProtLicenseObj Obj );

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
