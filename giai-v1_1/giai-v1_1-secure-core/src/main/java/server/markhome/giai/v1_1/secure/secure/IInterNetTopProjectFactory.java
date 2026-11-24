
// Description: Java JPA Factory interface for TopProject.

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
 *	IInterNetTopProjectFactory interface for TopProject
 */
public interface IInterNetTopProjectFactory extends IInterNetProtTopProjectFactory
{

	/**
	 *	Allocate a primary history key for TopProject instances.
	 *
	 *	@return	The new instance.
	 */
	IInterNetTopProjectHPKey newHPKey();

	/**
	 *	Allocate a protected primary history key for TopProject instances from a private instance.
	 *
	 *	@return	The new instance.
	 */
	IInterNetProtTopProjectHPKey asProtected(IInterNetTopProjectHPKey src);

	/**
	 *	Allocate a public primary history key for TopProject instances from a private instance.
	 *
	 *	@return	The new instance.
	 */
	IInterNetPubTopProjectHPKey asPublic(IInterNetTopProjectHPKey src);

	/**
	 *	Allocate a TenantIdx key over TopProject instances.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetTopProjectByTenantIdxKey newByTenantIdxKey();

	/**
	 *	Allocate a protected TenantIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetProtTopProjectByTenantIdxKey asProtected(IInterNetTopProjectByTenantIdxKey src);

	/**
	 *	Allocate a public TenantIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetPubTopProjectByTenantIdxKey asPublic(IInterNetTopProjectByTenantIdxKey src);

	/**
	 *	Allocate a TopDomainIdx key over TopProject instances.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetTopProjectByTopDomainIdxKey newByTopDomainIdxKey();

	/**
	 *	Allocate a protected TopDomainIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetProtTopProjectByTopDomainIdxKey asProtected(IInterNetTopProjectByTopDomainIdxKey src);

	/**
	 *	Allocate a public TopDomainIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetPubTopProjectByTopDomainIdxKey asPublic(IInterNetTopProjectByTopDomainIdxKey src);

	/**
	 *	Allocate a NameIdx key over TopProject instances.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetTopProjectByNameIdxKey newByNameIdxKey();

	/**
	 *	Allocate a protected NameIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetProtTopProjectByNameIdxKey asProtected(IInterNetTopProjectByNameIdxKey src);

	/**
	 *	Allocate a public NameIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetPubTopProjectByNameIdxKey asPublic(IInterNetTopProjectByNameIdxKey src);

	/**
	 *	Allocate a TopProject interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetTopProject newRec();

	/**
	 *	Allocate a protected TopProject interface from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetProtTopProject asProtected(IInterNetTopProject src);

	/**
	 *	Allocate a public TopProject interface from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetPubTopProject asPublic(IInterNetTopProject src);

	/**
	 *	Allocate a TopProject history interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetTopProjectH newHRec();

	/**
	 *	Allocate a protected TopProject history interface implementation from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetProtTopProjectH asProtected(IInterNetTopProjectH src);

	/**
	 *	Allocate a public TopProject history interface implementation from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetPubTopProjectH asPublic(IInterNetTopProjectH src);

}
