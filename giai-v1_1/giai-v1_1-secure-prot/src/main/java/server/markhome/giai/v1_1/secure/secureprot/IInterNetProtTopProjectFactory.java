
// Description: Java Protected Factory interface for TopProject.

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
 *	IInterNetProtTopProjectFactory protected interface for TopProject
 */
public interface IInterNetProtTopProjectFactory extends IInterNetPubTopProjectFactory
{

	/**
	 *	Allocate a protected primary history key for TopProject instances.
	 *
	 *	@return	The new instance.
	 */
	IInterNetProtTopProjectHPKey newProtHPKey();

	/**
	 *	Allocate a public primary history key for TopProject instances from a protected instance.
	 *
	 *	@return	The new instance.
	 */
	IInterNetPubTopProjectHPKey asPublic(IInterNetProtTopProjectHPKey src);

	/**
	 *	Allocate a protected TenantIdx key over protected TopProject instances.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetProtTopProjectByTenantIdxKey newProtByTenantIdxKey();

	/**
	 *	Allocate a public TenantIdx key from a protected instance.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetPubTopProjectByTenantIdxKey asPublic(IInterNetProtTopProjectByTenantIdxKey src);

	/**
	 *	Allocate a protected TopDomainIdx key over protected TopProject instances.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetProtTopProjectByTopDomainIdxKey newProtByTopDomainIdxKey();

	/**
	 *	Allocate a public TopDomainIdx key from a protected instance.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetPubTopProjectByTopDomainIdxKey asPublic(IInterNetProtTopProjectByTopDomainIdxKey src);

	/**
	 *	Allocate a protected NameIdx key over protected TopProject instances.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetProtTopProjectByNameIdxKey newProtByNameIdxKey();

	/**
	 *	Allocate a public NameIdx key from a protected instance.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetPubTopProjectByNameIdxKey asPublic(IInterNetProtTopProjectByNameIdxKey src);

	/**
	 *	Allocate a protected TopProject interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetProtTopProject newProtRec();

	/**
	 *	Allocate a public TopProject interface from a protected interface.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetPubTopProject asPublic(IInterNetProtTopProject src);

	/**
	 *	Allocate a protected TopProject history interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetProtTopProjectH newProtHRec();

	/**
	 *	Allocate a public TopProject history interface implementation from a protected interface.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetPubTopProjectH asPublic(IInterNetProtTopProjectH src);

}
