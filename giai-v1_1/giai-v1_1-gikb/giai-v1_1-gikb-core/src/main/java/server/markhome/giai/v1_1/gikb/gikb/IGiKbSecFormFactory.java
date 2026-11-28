
// Description: Java JPA Factory interface for SecForm.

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
 *	IGiKbSecFormFactory interface for SecForm
 */
public interface IGiKbSecFormFactory extends IGiKbProtSecFormFactory
{

	/**
	 *	Allocate a primary key for SecForm instances.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbSecFormPKey newPKey();

	/**
	 *	Allocate a protected key for SecForm instances from a private key.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtSecFormPKey asProtected(IGiKbSecFormPKey src);

	/**
	 *	Allocate a public key for SecForm instances from a private key.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubSecFormPKey asPublic(IGiKbSecFormPKey src);

	/**
	 *	Allocate a primary history key for SecForm instances.
	 *
	 *	@return	The new instance.
	 */
	IGiKbSecFormHPKey newHPKey();

	/**
	 *	Allocate a protected primary history key for SecForm instances from a private instance.
	 *
	 *	@return	The new instance.
	 */
	IGiKbProtSecFormHPKey asProtected(IGiKbSecFormHPKey src);

	/**
	 *	Allocate a public primary history key for SecForm instances from a private instance.
	 *
	 *	@return	The new instance.
	 */
	IGiKbPubSecFormHPKey asPublic(IGiKbSecFormHPKey src);

	/**
	 *	Allocate a ClusterIdx key over SecForm instances.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbSecFormByClusterIdxKey newByClusterIdxKey();

	/**
	 *	Allocate a protected ClusterIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtSecFormByClusterIdxKey asProtected(IGiKbSecFormByClusterIdxKey src);

	/**
	 *	Allocate a public ClusterIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubSecFormByClusterIdxKey asPublic(IGiKbSecFormByClusterIdxKey src);

	/**
	 *	Allocate a SecAppIdx key over SecForm instances.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbSecFormBySecAppIdxKey newBySecAppIdxKey();

	/**
	 *	Allocate a protected SecAppIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtSecFormBySecAppIdxKey asProtected(IGiKbSecFormBySecAppIdxKey src);

	/**
	 *	Allocate a public SecAppIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubSecFormBySecAppIdxKey asPublic(IGiKbSecFormBySecAppIdxKey src);

	/**
	 *	Allocate a UJEEServletIdx key over SecForm instances.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbSecFormByUJEEServletIdxKey newByUJEEServletIdxKey();

	/**
	 *	Allocate a protected UJEEServletIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtSecFormByUJEEServletIdxKey asProtected(IGiKbSecFormByUJEEServletIdxKey src);

	/**
	 *	Allocate a public UJEEServletIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubSecFormByUJEEServletIdxKey asPublic(IGiKbSecFormByUJEEServletIdxKey src);

	/**
	 *	Allocate a SecForm interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbSecForm newRec();

	/**
	 *	Allocate a protected SecForm interface from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtSecForm asProtected(IGiKbSecForm src);

	/**
	 *	Allocate a public SecForm interface from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubSecForm asPublic(IGiKbSecForm src);

	/**
	 *	Allocate a SecForm history interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbSecFormH newHRec();

	/**
	 *	Allocate a protected SecForm history interface implementation from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtSecFormH asProtected(IGiKbSecFormH src);

	/**
	 *	Allocate a public SecForm history interface implementation from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubSecFormH asPublic(IGiKbSecFormH src);

}
