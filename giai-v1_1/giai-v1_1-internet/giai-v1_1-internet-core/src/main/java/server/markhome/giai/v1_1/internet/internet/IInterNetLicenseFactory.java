
// Description: Java JPA Factory interface for License.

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

package server.markhome.giai.v1_1.internet.internet;

import java.lang.reflect.*;
import java.net.*;
import java.rmi.*;
import java.sql.*;
import java.text.*;
import java.util.*;
import org.apache.commons.codec.binaryCFCore64;
import org.apache.commons.text.StringEscapeUtils;
import server.markhome.cf.*;
import server.markhome.cf.dbutil.*;

import server.markhome.giai.v1_1.internet.internetprotobj.*;

/*
 *	IInterNetLicenseFactory interface for License
 */
public interface IInterNetLicenseFactory extends IInterNetProtLicenseFactory
{

	/**
	 *	Allocate a primary history key for License instances.
	 *
	 *	@return	The new instance.
	 */
	IInterNetLicenseHPKey newHPKey();

	/**
	 *	Allocate a protected primary history key for License instances from a private instance.
	 *
	 *	@return	The new instance.
	 */
	IInterNetProtLicenseHPKey asProtected(IInterNetLicenseHPKey src);

	/**
	 *	Allocate a public primary history key for License instances from a private instance.
	 *
	 *	@return	The new instance.
	 */
	IInterNetPubLicenseHPKey asPublic(IInterNetLicenseHPKey src);

	/**
	 *	Allocate a LicnTenantIdx key over License instances.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetLicenseByLicnTenantIdxKey newByLicnTenantIdxKey();

	/**
	 *	Allocate a protected LicnTenantIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetProtLicenseByLicnTenantIdxKey asProtected(IInterNetLicenseByLicnTenantIdxKey src);

	/**
	 *	Allocate a public LicnTenantIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetPubLicenseByLicnTenantIdxKey asPublic(IInterNetLicenseByLicnTenantIdxKey src);

	/**
	 *	Allocate a DomainIdx key over License instances.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetLicenseByDomainIdxKey newByDomainIdxKey();

	/**
	 *	Allocate a protected DomainIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetProtLicenseByDomainIdxKey asProtected(IInterNetLicenseByDomainIdxKey src);

	/**
	 *	Allocate a public DomainIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetPubLicenseByDomainIdxKey asPublic(IInterNetLicenseByDomainIdxKey src);

	/**
	 *	Allocate a UNameIdx key over License instances.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetLicenseByUNameIdxKey newByUNameIdxKey();

	/**
	 *	Allocate a protected UNameIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetProtLicenseByUNameIdxKey asProtected(IInterNetLicenseByUNameIdxKey src);

	/**
	 *	Allocate a public UNameIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetPubLicenseByUNameIdxKey asPublic(IInterNetLicenseByUNameIdxKey src);

	/**
	 *	Allocate a License interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetLicense newRec();

	/**
	 *	Allocate a protected License interface from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetProtLicense asProtected(IInterNetLicense src);

	/**
	 *	Allocate a public License interface from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetPubLicense asPublic(IInterNetLicense src);

	/**
	 *	Allocate a License history interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetLicenseH newHRec();

	/**
	 *	Allocate a protected License history interface implementation from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetProtLicenseH asProtected(IInterNetLicenseH src);

	/**
	 *	Allocate a public License history interface implementation from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetPubLicenseH asPublic(IInterNetLicenseH src);

}
