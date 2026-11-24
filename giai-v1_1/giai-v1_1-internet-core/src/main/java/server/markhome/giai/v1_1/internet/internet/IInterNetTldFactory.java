
// Description: Java JPA Factory interface for Tld.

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
 *	IInterNetTldFactory interface for Tld
 */
public interface IInterNetTldFactory extends IInterNetProtTldFactory
{

	/**
	 *	Allocate a primary history key for Tld instances.
	 *
	 *	@return	The new instance.
	 */
	IInterNetTldHPKey newHPKey();

	/**
	 *	Allocate a protected primary history key for Tld instances from a private instance.
	 *
	 *	@return	The new instance.
	 */
	IInterNetProtTldHPKey asProtected(IInterNetTldHPKey src);

	/**
	 *	Allocate a public primary history key for Tld instances from a private instance.
	 *
	 *	@return	The new instance.
	 */
	IInterNetPubTldHPKey asPublic(IInterNetTldHPKey src);

	/**
	 *	Allocate a TenantIdx key over Tld instances.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetTldByTenantIdxKey newByTenantIdxKey();

	/**
	 *	Allocate a protected TenantIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetProtTldByTenantIdxKey asProtected(IInterNetTldByTenantIdxKey src);

	/**
	 *	Allocate a public TenantIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetPubTldByTenantIdxKey asPublic(IInterNetTldByTenantIdxKey src);

	/**
	 *	Allocate a NameIdx key over Tld instances.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetTldByNameIdxKey newByNameIdxKey();

	/**
	 *	Allocate a protected NameIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetProtTldByNameIdxKey asProtected(IInterNetTldByNameIdxKey src);

	/**
	 *	Allocate a public NameIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetPubTldByNameIdxKey asPublic(IInterNetTldByNameIdxKey src);

	/**
	 *	Allocate a Tld interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetTld newRec();

	/**
	 *	Allocate a protected Tld interface from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetProtTld asProtected(IInterNetTld src);

	/**
	 *	Allocate a public Tld interface from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetPubTld asPublic(IInterNetTld src);

	/**
	 *	Allocate a Tld history interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetTldH newHRec();

	/**
	 *	Allocate a protected Tld history interface implementation from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetProtTldH asProtected(IInterNetTldH src);

	/**
	 *	Allocate a public Tld history interface implementation from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetPubTldH asPublic(IInterNetTldH src);

}
