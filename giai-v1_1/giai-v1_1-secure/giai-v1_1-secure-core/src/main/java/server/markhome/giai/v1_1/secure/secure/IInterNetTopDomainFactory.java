
// Description: Java JPA Factory interface for TopDomain.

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
 *	IInterNetTopDomainFactory interface for TopDomain
 */
public interface IInterNetTopDomainFactory extends IInterNetProtTopDomainFactory
{

	/**
	 *	Allocate a primary history key for TopDomain instances.
	 *
	 *	@return	The new instance.
	 */
	IInterNetTopDomainHPKey newHPKey();

	/**
	 *	Allocate a protected primary history key for TopDomain instances from a private instance.
	 *
	 *	@return	The new instance.
	 */
	IInterNetProtTopDomainHPKey asProtected(IInterNetTopDomainHPKey src);

	/**
	 *	Allocate a public primary history key for TopDomain instances from a private instance.
	 *
	 *	@return	The new instance.
	 */
	IInterNetPubTopDomainHPKey asPublic(IInterNetTopDomainHPKey src);

	/**
	 *	Allocate a TenantIdx key over TopDomain instances.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetTopDomainByTenantIdxKey newByTenantIdxKey();

	/**
	 *	Allocate a protected TenantIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetProtTopDomainByTenantIdxKey asProtected(IInterNetTopDomainByTenantIdxKey src);

	/**
	 *	Allocate a public TenantIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetPubTopDomainByTenantIdxKey asPublic(IInterNetTopDomainByTenantIdxKey src);

	/**
	 *	Allocate a TldIdx key over TopDomain instances.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetTopDomainByTldIdxKey newByTldIdxKey();

	/**
	 *	Allocate a protected TldIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetProtTopDomainByTldIdxKey asProtected(IInterNetTopDomainByTldIdxKey src);

	/**
	 *	Allocate a public TldIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetPubTopDomainByTldIdxKey asPublic(IInterNetTopDomainByTldIdxKey src);

	/**
	 *	Allocate a NameIdx key over TopDomain instances.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetTopDomainByNameIdxKey newByNameIdxKey();

	/**
	 *	Allocate a protected NameIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetProtTopDomainByNameIdxKey asProtected(IInterNetTopDomainByNameIdxKey src);

	/**
	 *	Allocate a public NameIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetPubTopDomainByNameIdxKey asPublic(IInterNetTopDomainByNameIdxKey src);

	/**
	 *	Allocate a TopDomain interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetTopDomain newRec();

	/**
	 *	Allocate a protected TopDomain interface from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetProtTopDomain asProtected(IInterNetTopDomain src);

	/**
	 *	Allocate a public TopDomain interface from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetPubTopDomain asPublic(IInterNetTopDomain src);

	/**
	 *	Allocate a TopDomain history interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetTopDomainH newHRec();

	/**
	 *	Allocate a protected TopDomain history interface implementation from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetProtTopDomainH asProtected(IInterNetTopDomainH src);

	/**
	 *	Allocate a public TopDomain history interface implementation from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetPubTopDomainH asPublic(IInterNetTopDomainH src);

}
