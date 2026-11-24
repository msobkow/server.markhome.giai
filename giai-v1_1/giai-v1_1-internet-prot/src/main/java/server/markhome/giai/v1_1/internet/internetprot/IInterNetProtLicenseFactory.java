
// Description: Java Protected Factory interface for License.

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

package server.markhome.giai.v1_1.internet.internetprot;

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
import server.markhome.giai.v1_1.secure.securepub.*;
import server.markhome.giai.v1_1.internet.internetpub.*;
import server.markhome.giai.v1_1.internet.internetpub.*;
import server.markhome.giai.v1_1.secure.securepubobj.*;
import server.markhome.giai.v1_1.internet.internetpubobj.*;
import server.markhome.giai.v1_1.internet.internetpubobj.*;
import server.markhome.giai.v1_1.internet.internetprotobj.*;

/*
 *	IInterNetProtLicenseFactory protected interface for License
 */
public interface IInterNetProtLicenseFactory extends IInterNetPubLicenseFactory
{

	/**
	 *	Allocate a protected primary history key for License instances.
	 *
	 *	@return	The new instance.
	 */
	IInterNetProtLicenseHPKey newProtHPKey();

	/**
	 *	Allocate a public primary history key for License instances from a protected instance.
	 *
	 *	@return	The new instance.
	 */
	IInterNetPubLicenseHPKey asPublic(IInterNetProtLicenseHPKey src);

	/**
	 *	Allocate a protected LicnTenantIdx key over protected License instances.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetProtLicenseByLicnTenantIdxKey newProtByLicnTenantIdxKey();

	/**
	 *	Allocate a public LicnTenantIdx key from a protected instance.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetPubLicenseByLicnTenantIdxKey asPublic(IInterNetProtLicenseByLicnTenantIdxKey src);

	/**
	 *	Allocate a protected DomainIdx key over protected License instances.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetProtLicenseByDomainIdxKey newProtByDomainIdxKey();

	/**
	 *	Allocate a public DomainIdx key from a protected instance.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetPubLicenseByDomainIdxKey asPublic(IInterNetProtLicenseByDomainIdxKey src);

	/**
	 *	Allocate a protected UNameIdx key over protected License instances.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetProtLicenseByUNameIdxKey newProtByUNameIdxKey();

	/**
	 *	Allocate a public UNameIdx key from a protected instance.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetPubLicenseByUNameIdxKey asPublic(IInterNetProtLicenseByUNameIdxKey src);

	/**
	 *	Allocate a protected License interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetProtLicense newProtRec();

	/**
	 *	Allocate a public License interface from a protected interface.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetPubLicense asPublic(IInterNetProtLicense src);

	/**
	 *	Allocate a protected License history interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetProtLicenseH newProtHRec();

	/**
	 *	Allocate a public License history interface implementation from a protected interface.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetPubLicenseH asPublic(IInterNetProtLicenseH src);

}
