
// Description: Java Public Factory interface for SubProject.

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

package server.markhome.giai.v1_1.secure.securepub;

import java.lang.reflect.*;
import java.net.*;
import java.rmi.*;
import java.sql.*;
import java.text.*;
import java.util.*;
import org.apache.commons.codec.binaryCFCore64;
import org.apache.commons.text.StringEscapeUtils;
import server.markhome.cf.*;
import server.markhome.giai.v1_1.secure.securepub.*;

/*
 *	IInterNetPubSubProjectFactory public interface for SubProject
 */
public interface IInterNetPubSubProjectFactory
{

	/**
	 *	Allocate a public primary history key for SubProject instances.
	 *
	 *	@return	The new instance.
	 */
	IInterNetPubSubProjectHPKey newPubHPKey();

	/**
	 *	Allocate a public TenantIdx key over public SubProject instances.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetPubSubProjectByTenantIdxKey newPubByTenantIdxKey();

	/**
	 *	Allocate a public TopProjectIdx key over public SubProject instances.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetPubSubProjectByTopProjectIdxKey newPubByTopProjectIdxKey();

	/**
	 *	Allocate a public NameIdx key over public SubProject instances.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetPubSubProjectByNameIdxKey newPubByNameIdxKey();

	/**
	 *	Allocate a public SubProject interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetPubSubProject newPubRec();

	/**
	 *	Allocate a public SubProject history interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetPubSubProjectH newPubHRec();

}
