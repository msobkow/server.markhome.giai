
// Description: Java JPA Factory interface for SecGroupForm.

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
 *	IGiKbSecGroupFormFactory interface for SecGroupForm
 */
public interface IGiKbSecGroupFormFactory extends IGiKbProtSecGroupFormFactory
{

	/**
	 *	Allocate a primary key for SecGroupForm instances.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbSecGroupFormPKey newPKey();

	/**
	 *	Allocate a protected key for SecGroupForm instances from a private key.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtSecGroupFormPKey asProtected(IGiKbSecGroupFormPKey src);

	/**
	 *	Allocate a public key for SecGroupForm instances from a private key.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubSecGroupFormPKey asPublic(IGiKbSecGroupFormPKey src);

	/**
	 *	Allocate a primary history key for SecGroupForm instances.
	 *
	 *	@return	The new instance.
	 */
	IGiKbSecGroupFormHPKey newHPKey();

	/**
	 *	Allocate a protected primary history key for SecGroupForm instances from a private instance.
	 *
	 *	@return	The new instance.
	 */
	IGiKbProtSecGroupFormHPKey asProtected(IGiKbSecGroupFormHPKey src);

	/**
	 *	Allocate a public primary history key for SecGroupForm instances from a private instance.
	 *
	 *	@return	The new instance.
	 */
	IGiKbPubSecGroupFormHPKey asPublic(IGiKbSecGroupFormHPKey src);

	/**
	 *	Allocate a ClusterIdx key over SecGroupForm instances.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbSecGroupFormByClusterIdxKey newByClusterIdxKey();

	/**
	 *	Allocate a protected ClusterIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtSecGroupFormByClusterIdxKey asProtected(IGiKbSecGroupFormByClusterIdxKey src);

	/**
	 *	Allocate a public ClusterIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubSecGroupFormByClusterIdxKey asPublic(IGiKbSecGroupFormByClusterIdxKey src);

	/**
	 *	Allocate a GroupIdx key over SecGroupForm instances.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbSecGroupFormByGroupIdxKey newByGroupIdxKey();

	/**
	 *	Allocate a protected GroupIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtSecGroupFormByGroupIdxKey asProtected(IGiKbSecGroupFormByGroupIdxKey src);

	/**
	 *	Allocate a public GroupIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubSecGroupFormByGroupIdxKey asPublic(IGiKbSecGroupFormByGroupIdxKey src);

	/**
	 *	Allocate a AppIdx key over SecGroupForm instances.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbSecGroupFormByAppIdxKey newByAppIdxKey();

	/**
	 *	Allocate a protected AppIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtSecGroupFormByAppIdxKey asProtected(IGiKbSecGroupFormByAppIdxKey src);

	/**
	 *	Allocate a public AppIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubSecGroupFormByAppIdxKey asPublic(IGiKbSecGroupFormByAppIdxKey src);

	/**
	 *	Allocate a FormIdx key over SecGroupForm instances.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbSecGroupFormByFormIdxKey newByFormIdxKey();

	/**
	 *	Allocate a protected FormIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtSecGroupFormByFormIdxKey asProtected(IGiKbSecGroupFormByFormIdxKey src);

	/**
	 *	Allocate a public FormIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubSecGroupFormByFormIdxKey asPublic(IGiKbSecGroupFormByFormIdxKey src);

	/**
	 *	Allocate a UFormIdx key over SecGroupForm instances.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbSecGroupFormByUFormIdxKey newByUFormIdxKey();

	/**
	 *	Allocate a protected UFormIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtSecGroupFormByUFormIdxKey asProtected(IGiKbSecGroupFormByUFormIdxKey src);

	/**
	 *	Allocate a public UFormIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubSecGroupFormByUFormIdxKey asPublic(IGiKbSecGroupFormByUFormIdxKey src);

	/**
	 *	Allocate a SecGroupForm interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbSecGroupForm newRec();

	/**
	 *	Allocate a protected SecGroupForm interface from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtSecGroupForm asProtected(IGiKbSecGroupForm src);

	/**
	 *	Allocate a public SecGroupForm interface from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubSecGroupForm asPublic(IGiKbSecGroupForm src);

	/**
	 *	Allocate a SecGroupForm history interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbSecGroupFormH newHRec();

	/**
	 *	Allocate a protected SecGroupForm history interface implementation from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtSecGroupFormH asProtected(IGiKbSecGroupFormH src);

	/**
	 *	Allocate a public SecGroupForm history interface implementation from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubSecGroupFormH asPublic(IGiKbSecGroupFormH src);

}
