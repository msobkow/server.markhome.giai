
// Description: Java JPA Factory interface for SecSession.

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
 *	IGiKbSecSessionFactory interface for SecSession
 */
public interface IGiKbSecSessionFactory extends IGiKbProtSecSessionFactory
{

	/**
	 *	Allocate a primary history key for SecSession instances.
	 *
	 *	@return	The new instance.
	 */
	IGiKbSecSessionHPKey newHPKey();

	/**
	 *	Allocate a protected primary history key for SecSession instances from a private instance.
	 *
	 *	@return	The new instance.
	 */
	IGiKbProtSecSessionHPKey asProtected(IGiKbSecSessionHPKey src);

	/**
	 *	Allocate a public primary history key for SecSession instances from a private instance.
	 *
	 *	@return	The new instance.
	 */
	IGiKbPubSecSessionHPKey asPublic(IGiKbSecSessionHPKey src);

	/**
	 *	Allocate a SecUserIdx key over SecSession instances.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbSecSessionBySecUserIdxKey newBySecUserIdxKey();

	/**
	 *	Allocate a protected SecUserIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtSecSessionBySecUserIdxKey asProtected(IGiKbSecSessionBySecUserIdxKey src);

	/**
	 *	Allocate a public SecUserIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubSecSessionBySecUserIdxKey asPublic(IGiKbSecSessionBySecUserIdxKey src);

	/**
	 *	Allocate a SecDevIdx key over SecSession instances.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbSecSessionBySecDevIdxKey newBySecDevIdxKey();

	/**
	 *	Allocate a protected SecDevIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtSecSessionBySecDevIdxKey asProtected(IGiKbSecSessionBySecDevIdxKey src);

	/**
	 *	Allocate a public SecDevIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubSecSessionBySecDevIdxKey asPublic(IGiKbSecSessionBySecDevIdxKey src);

	/**
	 *	Allocate a StartIdx key over SecSession instances.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbSecSessionByStartIdxKey newByStartIdxKey();

	/**
	 *	Allocate a protected StartIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtSecSessionByStartIdxKey asProtected(IGiKbSecSessionByStartIdxKey src);

	/**
	 *	Allocate a public StartIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubSecSessionByStartIdxKey asPublic(IGiKbSecSessionByStartIdxKey src);

	/**
	 *	Allocate a FinishIdx key over SecSession instances.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbSecSessionByFinishIdxKey newByFinishIdxKey();

	/**
	 *	Allocate a protected FinishIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtSecSessionByFinishIdxKey asProtected(IGiKbSecSessionByFinishIdxKey src);

	/**
	 *	Allocate a public FinishIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubSecSessionByFinishIdxKey asPublic(IGiKbSecSessionByFinishIdxKey src);

	/**
	 *	Allocate a SecProxyIdx key over SecSession instances.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbSecSessionBySecProxyIdxKey newBySecProxyIdxKey();

	/**
	 *	Allocate a protected SecProxyIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtSecSessionBySecProxyIdxKey asProtected(IGiKbSecSessionBySecProxyIdxKey src);

	/**
	 *	Allocate a public SecProxyIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubSecSessionBySecProxyIdxKey asPublic(IGiKbSecSessionBySecProxyIdxKey src);

	/**
	 *	Allocate a SecSession interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbSecSession newRec();

	/**
	 *	Allocate a protected SecSession interface from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtSecSession asProtected(IGiKbSecSession src);

	/**
	 *	Allocate a public SecSession interface from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubSecSession asPublic(IGiKbSecSession src);

	/**
	 *	Allocate a SecSession history interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbSecSessionH newHRec();

	/**
	 *	Allocate a protected SecSession history interface implementation from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtSecSessionH asProtected(IGiKbSecSessionH src);

	/**
	 *	Allocate a public SecSession history interface implementation from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubSecSessionH asPublic(IGiKbSecSessionH src);

}
