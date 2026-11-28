
// Description: Java JPA Factory interface for MinorVersion.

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
 *	IInterNetMinorVersionFactory interface for MinorVersion
 */
public interface IInterNetMinorVersionFactory extends IInterNetProtMinorVersionFactory
{

	/**
	 *	Allocate a primary history key for MinorVersion instances.
	 *
	 *	@return	The new instance.
	 */
	IInterNetMinorVersionHPKey newHPKey();

	/**
	 *	Allocate a protected primary history key for MinorVersion instances from a private instance.
	 *
	 *	@return	The new instance.
	 */
	IInterNetProtMinorVersionHPKey asProtected(IInterNetMinorVersionHPKey src);

	/**
	 *	Allocate a public primary history key for MinorVersion instances from a private instance.
	 *
	 *	@return	The new instance.
	 */
	IInterNetPubMinorVersionHPKey asPublic(IInterNetMinorVersionHPKey src);

	/**
	 *	Allocate a TenantIdx key over MinorVersion instances.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetMinorVersionByTenantIdxKey newByTenantIdxKey();

	/**
	 *	Allocate a protected TenantIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetProtMinorVersionByTenantIdxKey asProtected(IInterNetMinorVersionByTenantIdxKey src);

	/**
	 *	Allocate a public TenantIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetPubMinorVersionByTenantIdxKey asPublic(IInterNetMinorVersionByTenantIdxKey src);

	/**
	 *	Allocate a MajorVerIdx key over MinorVersion instances.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetMinorVersionByMajorVerIdxKey newByMajorVerIdxKey();

	/**
	 *	Allocate a protected MajorVerIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetProtMinorVersionByMajorVerIdxKey asProtected(IInterNetMinorVersionByMajorVerIdxKey src);

	/**
	 *	Allocate a public MajorVerIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetPubMinorVersionByMajorVerIdxKey asPublic(IInterNetMinorVersionByMajorVerIdxKey src);

	/**
	 *	Allocate a NameIdx key over MinorVersion instances.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetMinorVersionByNameIdxKey newByNameIdxKey();

	/**
	 *	Allocate a protected NameIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetProtMinorVersionByNameIdxKey asProtected(IInterNetMinorVersionByNameIdxKey src);

	/**
	 *	Allocate a public NameIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetPubMinorVersionByNameIdxKey asPublic(IInterNetMinorVersionByNameIdxKey src);

	/**
	 *	Allocate a MinorVersion interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetMinorVersion newRec();

	/**
	 *	Allocate a protected MinorVersion interface from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetProtMinorVersion asProtected(IInterNetMinorVersion src);

	/**
	 *	Allocate a public MinorVersion interface from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetPubMinorVersion asPublic(IInterNetMinorVersion src);

	/**
	 *	Allocate a MinorVersion history interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetMinorVersionH newHRec();

	/**
	 *	Allocate a protected MinorVersion history interface implementation from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetProtMinorVersionH asProtected(IInterNetMinorVersionH src);

	/**
	 *	Allocate a public MinorVersion history interface implementation from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetPubMinorVersionH asPublic(IInterNetMinorVersionH src);

}
