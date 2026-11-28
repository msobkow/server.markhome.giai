
// Description: Java JPA Factory interface for MajorVersion.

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

package server.markhome.giai.v1_1.secure.secure;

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
