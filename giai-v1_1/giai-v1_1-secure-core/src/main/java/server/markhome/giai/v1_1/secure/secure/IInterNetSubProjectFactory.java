
// Description: Java JPA Factory interface for SubProject.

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
 *	IInterNetSubProjectFactory interface for SubProject
 */
public interface IInterNetSubProjectFactory extends IInterNetProtSubProjectFactory
{

	/**
	 *	Allocate a primary history key for SubProject instances.
	 *
	 *	@return	The new instance.
	 */
	IInterNetSubProjectHPKey newHPKey();

	/**
	 *	Allocate a protected primary history key for SubProject instances from a private instance.
	 *
	 *	@return	The new instance.
	 */
	IInterNetProtSubProjectHPKey asProtected(IInterNetSubProjectHPKey src);

	/**
	 *	Allocate a public primary history key for SubProject instances from a private instance.
	 *
	 *	@return	The new instance.
	 */
	IInterNetPubSubProjectHPKey asPublic(IInterNetSubProjectHPKey src);

	/**
	 *	Allocate a TenantIdx key over SubProject instances.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetSubProjectByTenantIdxKey newByTenantIdxKey();

	/**
	 *	Allocate a protected TenantIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetProtSubProjectByTenantIdxKey asProtected(IInterNetSubProjectByTenantIdxKey src);

	/**
	 *	Allocate a public TenantIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetPubSubProjectByTenantIdxKey asPublic(IInterNetSubProjectByTenantIdxKey src);

	/**
	 *	Allocate a TopProjectIdx key over SubProject instances.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetSubProjectByTopProjectIdxKey newByTopProjectIdxKey();

	/**
	 *	Allocate a protected TopProjectIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetProtSubProjectByTopProjectIdxKey asProtected(IInterNetSubProjectByTopProjectIdxKey src);

	/**
	 *	Allocate a public TopProjectIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetPubSubProjectByTopProjectIdxKey asPublic(IInterNetSubProjectByTopProjectIdxKey src);

	/**
	 *	Allocate a NameIdx key over SubProject instances.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetSubProjectByNameIdxKey newByNameIdxKey();

	/**
	 *	Allocate a protected NameIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetProtSubProjectByNameIdxKey asProtected(IInterNetSubProjectByNameIdxKey src);

	/**
	 *	Allocate a public NameIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetPubSubProjectByNameIdxKey asPublic(IInterNetSubProjectByNameIdxKey src);

	/**
	 *	Allocate a SubProject interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetSubProject newRec();

	/**
	 *	Allocate a protected SubProject interface from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetProtSubProject asProtected(IInterNetSubProject src);

	/**
	 *	Allocate a public SubProject interface from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetPubSubProject asPublic(IInterNetSubProject src);

	/**
	 *	Allocate a SubProject history interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetSubProjectH newHRec();

	/**
	 *	Allocate a protected SubProject history interface implementation from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetProtSubProjectH asProtected(IInterNetSubProjectH src);

	/**
	 *	Allocate a public SubProject history interface implementation from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetPubSubProjectH asPublic(IInterNetSubProjectH src);

}
