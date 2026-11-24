
// Description: Java Protected Factory interface for Tld.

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

package server.markhome.giai.v1_1.secure.secureprot;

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
import server.markhome.giai.v1_1.secure.securepubobj.*;
import server.markhome.giai.v1_1.internet.internetpubobj.*;
import server.markhome.giai.v1_1.internet.internetprotobj.*;

/*
 *	IInterNetProtTldFactory protected interface for Tld
 */
public interface IInterNetProtTldFactory extends IInterNetPubTldFactory
{

	/**
	 *	Allocate a protected primary history key for Tld instances.
	 *
	 *	@return	The new instance.
	 */
	IInterNetProtTldHPKey newProtHPKey();

	/**
	 *	Allocate a public primary history key for Tld instances from a protected instance.
	 *
	 *	@return	The new instance.
	 */
	IInterNetPubTldHPKey asPublic(IInterNetProtTldHPKey src);

	/**
	 *	Allocate a protected TenantIdx key over protected Tld instances.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetProtTldByTenantIdxKey newProtByTenantIdxKey();

	/**
	 *	Allocate a public TenantIdx key from a protected instance.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetPubTldByTenantIdxKey asPublic(IInterNetProtTldByTenantIdxKey src);

	/**
	 *	Allocate a protected NameIdx key over protected Tld instances.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetProtTldByNameIdxKey newProtByNameIdxKey();

	/**
	 *	Allocate a public NameIdx key from a protected instance.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetPubTldByNameIdxKey asPublic(IInterNetProtTldByNameIdxKey src);

	/**
	 *	Allocate a protected Tld interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetProtTld newProtRec();

	/**
	 *	Allocate a public Tld interface from a protected interface.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetPubTld asPublic(IInterNetProtTld src);

	/**
	 *	Allocate a protected Tld history interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetProtTldH newProtHRec();

	/**
	 *	Allocate a public Tld history interface implementation from a protected interface.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetPubTldH asPublic(IInterNetProtTldH src);

}
