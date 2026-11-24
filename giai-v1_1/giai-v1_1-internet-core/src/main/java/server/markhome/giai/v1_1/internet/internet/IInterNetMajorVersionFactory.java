
// Description: Java JPA Factory interface for MajorVersion.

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
 *	IInterNetMajorVersionFactory interface for MajorVersion
 */
public interface IInterNetMajorVersionFactory extends IInterNetProtMajorVersionFactory
{

	/**
	 *	Allocate a primary history key for MajorVersion instances.
	 *
	 *	@return	The new instance.
	 */
	IInterNetMajorVersionHPKey newHPKey();

	/**
	 *	Allocate a protected primary history key for MajorVersion instances from a private instance.
	 *
	 *	@return	The new instance.
	 */
	IInterNetProtMajorVersionHPKey asProtected(IInterNetMajorVersionHPKey src);

	/**
	 *	Allocate a public primary history key for MajorVersion instances from a private instance.
	 *
	 *	@return	The new instance.
	 */
	IInterNetPubMajorVersionHPKey asPublic(IInterNetMajorVersionHPKey src);

	/**
	 *	Allocate a TenantIdx key over MajorVersion instances.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetMajorVersionByTenantIdxKey newByTenantIdxKey();

	/**
	 *	Allocate a protected TenantIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetProtMajorVersionByTenantIdxKey asProtected(IInterNetMajorVersionByTenantIdxKey src);

	/**
	 *	Allocate a public TenantIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetPubMajorVersionByTenantIdxKey asPublic(IInterNetMajorVersionByTenantIdxKey src);

	/**
	 *	Allocate a SubProjectIdx key over MajorVersion instances.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetMajorVersionBySubProjectIdxKey newBySubProjectIdxKey();

	/**
	 *	Allocate a protected SubProjectIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetProtMajorVersionBySubProjectIdxKey asProtected(IInterNetMajorVersionBySubProjectIdxKey src);

	/**
	 *	Allocate a public SubProjectIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetPubMajorVersionBySubProjectIdxKey asPublic(IInterNetMajorVersionBySubProjectIdxKey src);

	/**
	 *	Allocate a NameIdx key over MajorVersion instances.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetMajorVersionByNameIdxKey newByNameIdxKey();

	/**
	 *	Allocate a protected NameIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetProtMajorVersionByNameIdxKey asProtected(IInterNetMajorVersionByNameIdxKey src);

	/**
	 *	Allocate a public NameIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetPubMajorVersionByNameIdxKey asPublic(IInterNetMajorVersionByNameIdxKey src);

	/**
	 *	Allocate a MajorVersion interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetMajorVersion newRec();

	/**
	 *	Allocate a protected MajorVersion interface from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetProtMajorVersion asProtected(IInterNetMajorVersion src);

	/**
	 *	Allocate a public MajorVersion interface from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetPubMajorVersion asPublic(IInterNetMajorVersion src);

	/**
	 *	Allocate a MajorVersion history interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetMajorVersionH newHRec();

	/**
	 *	Allocate a protected MajorVersion history interface implementation from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetProtMajorVersionH asProtected(IInterNetMajorVersionH src);

	/**
	 *	Allocate a public MajorVersion history interface implementation from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetPubMajorVersionH asPublic(IInterNetMajorVersionH src);

}
