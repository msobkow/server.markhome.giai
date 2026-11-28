
// Description: Java Protected Factory interface for SubProject.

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
 *	IInterNetProtSubProjectFactory protected interface for SubProject
 */
public interface IInterNetProtSubProjectFactory extends IInterNetPubSubProjectFactory
{

	/**
	 *	Allocate a protected primary history key for SubProject instances.
	 *
	 *	@return	The new instance.
	 */
	IInterNetProtSubProjectHPKey newProtHPKey();

	/**
	 *	Allocate a public primary history key for SubProject instances from a protected instance.
	 *
	 *	@return	The new instance.
	 */
	IInterNetPubSubProjectHPKey asPublic(IInterNetProtSubProjectHPKey src);

	/**
	 *	Allocate a protected TenantIdx key over protected SubProject instances.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetProtSubProjectByTenantIdxKey newProtByTenantIdxKey();

	/**
	 *	Allocate a public TenantIdx key from a protected instance.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetPubSubProjectByTenantIdxKey asPublic(IInterNetProtSubProjectByTenantIdxKey src);

	/**
	 *	Allocate a protected TopProjectIdx key over protected SubProject instances.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetProtSubProjectByTopProjectIdxKey newProtByTopProjectIdxKey();

	/**
	 *	Allocate a public TopProjectIdx key from a protected instance.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetPubSubProjectByTopProjectIdxKey asPublic(IInterNetProtSubProjectByTopProjectIdxKey src);

	/**
	 *	Allocate a protected NameIdx key over protected SubProject instances.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetProtSubProjectByNameIdxKey newProtByNameIdxKey();

	/**
	 *	Allocate a public NameIdx key from a protected instance.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetPubSubProjectByNameIdxKey asPublic(IInterNetProtSubProjectByNameIdxKey src);

	/**
	 *	Allocate a protected SubProject interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetProtSubProject newProtRec();

	/**
	 *	Allocate a public SubProject interface from a protected interface.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetPubSubProject asPublic(IInterNetProtSubProject src);

	/**
	 *	Allocate a protected SubProject history interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetProtSubProjectH newProtHRec();

	/**
	 *	Allocate a public SubProject history interface implementation from a protected interface.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetPubSubProjectH asPublic(IInterNetProtSubProjectH src);

}
