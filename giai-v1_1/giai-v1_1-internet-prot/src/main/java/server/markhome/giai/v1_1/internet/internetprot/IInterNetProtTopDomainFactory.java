
// Description: Java Protected Factory interface for TopDomain.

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

package server.markhome.giai.v1_1.internet.internetprot;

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
import server.markhome.giai.v1_1.internet.internetpub.*;
import server.markhome.giai.v1_1.secure.securepubobj.*;
import server.markhome.giai.v1_1.internet.internetpubobj.*;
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
