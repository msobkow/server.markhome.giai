
// Description: Java JPA Factory interface for TSecGroup.

/*
 *	server.markhome.giai.GiKb
 *
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow
 *	
 *	Guided Intelligence Architecture Implementation 1.1 Fractal GiKb
 *	
 *	Copyright 2016-2027 Mark Stephen Sobkow
 *	
 *	This file is part of the Guided Intelligence Architecture Implementation 1.1 Fractal GiKb.
 *	
 *	Guided Intelligence Architecture Implementation Fractal GiKb is available under dual commercial
 *	license from Mark Stephen Sobkow, or under the terms of the GNU General Public License, Version 3
 *	or later with classpath exception.
 *	
 *	Yorkton Code Fractal GiKb is free software: you can redistribute it and/or
 *	modify it under the terms of the GNU General Public License as published by the Free
 *	Software Foundation, either version 3 of the License, or (at your option) any later version.
 *	
 *	Guided Intelligence Architecture Implementation Fractal GiKb is distributed in the hope that it will be useful,
 *	but WITHOUT ANY WARRANTY; without even the implied warranty of MERCHANTABILITY or FITNESS FOR A
 *	PARTICULAR PURPOSE express or implied unless required by Canadian Software Standards or
 *	International Law and Treaties.
 *	
 *	You should have received a copy of the GNU General Public License along with
 *	Guided Intelligence Architecture Implementation Fractal GiKb.  If not, see https://www.gnu.org/licenses/.
 *	
 *	If you wish to modify and use this code without publishing your changes,
 *	or integrate it with proprietary code, please contact Mark Stephen Sobkow
 *	for a commercial license at mark.sobkow@gmail.com
 */

package server.markhome.giai.v1_1.gikb.gikb;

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

import server.markhome.giai.v1_1.gikb.gikbprotobj.*;

/*
 *	IGiKbTSecGroupFactory interface for TSecGroup
 */
public interface IGiKbTSecGroupFactory extends IGiKbProtTSecGroupFactory
{

	/**
	 *	Allocate a primary key for TSecGroup instances.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbTSecGroupPKey newPKey();

	/**
	 *	Allocate a protected key for TSecGroup instances from a private key.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtTSecGroupPKey asProtected(IGiKbTSecGroupPKey src);

	/**
	 *	Allocate a public key for TSecGroup instances from a private key.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubTSecGroupPKey asPublic(IGiKbTSecGroupPKey src);

	/**
	 *	Allocate a primary history key for TSecGroup instances.
	 *
	 *	@return	The new instance.
	 */
	IGiKbTSecGroupHPKey newHPKey();

	/**
	 *	Allocate a protected primary history key for TSecGroup instances from a private instance.
	 *
	 *	@return	The new instance.
	 */
	IGiKbProtTSecGroupHPKey asProtected(IGiKbTSecGroupHPKey src);

	/**
	 *	Allocate a public primary history key for TSecGroup instances from a private instance.
	 *
	 *	@return	The new instance.
	 */
	IGiKbPubTSecGroupHPKey asPublic(IGiKbTSecGroupHPKey src);

	/**
	 *	Allocate a TenantIdx key over TSecGroup instances.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbTSecGroupByTenantIdxKey newByTenantIdxKey();

	/**
	 *	Allocate a protected TenantIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtTSecGroupByTenantIdxKey asProtected(IGiKbTSecGroupByTenantIdxKey src);

	/**
	 *	Allocate a public TenantIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubTSecGroupByTenantIdxKey asPublic(IGiKbTSecGroupByTenantIdxKey src);

	/**
	 *	Allocate a TenantVisIdx key over TSecGroup instances.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbTSecGroupByTenantVisIdxKey newByTenantVisIdxKey();

	/**
	 *	Allocate a protected TenantVisIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtTSecGroupByTenantVisIdxKey asProtected(IGiKbTSecGroupByTenantVisIdxKey src);

	/**
	 *	Allocate a public TenantVisIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubTSecGroupByTenantVisIdxKey asPublic(IGiKbTSecGroupByTenantVisIdxKey src);

	/**
	 *	Allocate a UNameIdx key over TSecGroup instances.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbTSecGroupByUNameIdxKey newByUNameIdxKey();

	/**
	 *	Allocate a protected UNameIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtTSecGroupByUNameIdxKey asProtected(IGiKbTSecGroupByUNameIdxKey src);

	/**
	 *	Allocate a public UNameIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubTSecGroupByUNameIdxKey asPublic(IGiKbTSecGroupByUNameIdxKey src);

	/**
	 *	Allocate a TSecGroup interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbTSecGroup newRec();

	/**
	 *	Allocate a protected TSecGroup interface from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtTSecGroup asProtected(IGiKbTSecGroup src);

	/**
	 *	Allocate a public TSecGroup interface from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubTSecGroup asPublic(IGiKbTSecGroup src);

	/**
	 *	Allocate a TSecGroup history interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbTSecGroupH newHRec();

	/**
	 *	Allocate a protected TSecGroup history interface implementation from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtTSecGroupH asProtected(IGiKbTSecGroupH src);

	/**
	 *	Allocate a public TSecGroup history interface implementation from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubTSecGroupH asPublic(IGiKbTSecGroupH src);

}
