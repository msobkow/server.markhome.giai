
// Description: Java Protected Factory interface for TopDomain.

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
 *	IInterNetProtTopDomainFactory protected interface for TopDomain
 */
public interface IInterNetProtTopDomainFactory extends IInterNetPubTopDomainFactory
{

	/**
	 *	Allocate a protected primary history key for TopDomain instances.
	 *
	 *	@return	The new instance.
	 */
	IInterNetProtTopDomainHPKey newProtHPKey();

	/**
	 *	Allocate a public primary history key for TopDomain instances from a protected instance.
	 *
	 *	@return	The new instance.
	 */
	IInterNetPubTopDomainHPKey asPublic(IInterNetProtTopDomainHPKey src);

	/**
	 *	Allocate a protected TenantIdx key over protected TopDomain instances.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetProtTopDomainByTenantIdxKey newProtByTenantIdxKey();

	/**
	 *	Allocate a public TenantIdx key from a protected instance.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetPubTopDomainByTenantIdxKey asPublic(IInterNetProtTopDomainByTenantIdxKey src);

	/**
	 *	Allocate a protected TldIdx key over protected TopDomain instances.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetProtTopDomainByTldIdxKey newProtByTldIdxKey();

	/**
	 *	Allocate a public TldIdx key from a protected instance.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetPubTopDomainByTldIdxKey asPublic(IInterNetProtTopDomainByTldIdxKey src);

	/**
	 *	Allocate a protected NameIdx key over protected TopDomain instances.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetProtTopDomainByNameIdxKey newProtByNameIdxKey();

	/**
	 *	Allocate a public NameIdx key from a protected instance.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetPubTopDomainByNameIdxKey asPublic(IInterNetProtTopDomainByNameIdxKey src);

	/**
	 *	Allocate a protected TopDomain interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetProtTopDomain newProtRec();

	/**
	 *	Allocate a public TopDomain interface from a protected interface.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetPubTopDomain asPublic(IInterNetProtTopDomain src);

	/**
	 *	Allocate a protected TopDomain history interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetProtTopDomainH newProtHRec();

	/**
	 *	Allocate a public TopDomain history interface implementation from a protected interface.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetPubTopDomainH asPublic(IInterNetProtTopDomainH src);

}
