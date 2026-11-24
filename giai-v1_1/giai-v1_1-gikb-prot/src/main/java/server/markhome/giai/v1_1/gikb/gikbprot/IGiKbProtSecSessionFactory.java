
// Description: Java Protected Factory interface for SecSession.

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

package server.markhome.giai.v1_1.gikb.gikbprot;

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
import server.markhome.giai.v1_1.gikb.gikbpub.*;
import server.markhome.giai.v1_1.gikb.gikbpubobj.*;
import server.markhome.giai.v1_1.gikb.gikbprotobj.*;

/*
 *	IGiKbProtSecSessionFactory protected interface for SecSession
 */
public interface IGiKbProtSecSessionFactory extends IGiKbPubSecSessionFactory
{

	/**
	 *	Allocate a protected primary history key for SecSession instances.
	 *
	 *	@return	The new instance.
	 */
	IGiKbProtSecSessionHPKey newProtHPKey();

	/**
	 *	Allocate a public primary history key for SecSession instances from a protected instance.
	 *
	 *	@return	The new instance.
	 */
	IGiKbPubSecSessionHPKey asPublic(IGiKbProtSecSessionHPKey src);

	/**
	 *	Allocate a protected SecUserIdx key over protected SecSession instances.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtSecSessionBySecUserIdxKey newProtBySecUserIdxKey();

	/**
	 *	Allocate a public SecUserIdx key from a protected instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubSecSessionBySecUserIdxKey asPublic(IGiKbProtSecSessionBySecUserIdxKey src);

	/**
	 *	Allocate a protected SecDevIdx key over protected SecSession instances.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtSecSessionBySecDevIdxKey newProtBySecDevIdxKey();

	/**
	 *	Allocate a public SecDevIdx key from a protected instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubSecSessionBySecDevIdxKey asPublic(IGiKbProtSecSessionBySecDevIdxKey src);

	/**
	 *	Allocate a protected StartIdx key over protected SecSession instances.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtSecSessionByStartIdxKey newProtByStartIdxKey();

	/**
	 *	Allocate a public StartIdx key from a protected instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubSecSessionByStartIdxKey asPublic(IGiKbProtSecSessionByStartIdxKey src);

	/**
	 *	Allocate a protected FinishIdx key over protected SecSession instances.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtSecSessionByFinishIdxKey newProtByFinishIdxKey();

	/**
	 *	Allocate a public FinishIdx key from a protected instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubSecSessionByFinishIdxKey asPublic(IGiKbProtSecSessionByFinishIdxKey src);

	/**
	 *	Allocate a protected SecProxyIdx key over protected SecSession instances.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtSecSessionBySecProxyIdxKey newProtBySecProxyIdxKey();

	/**
	 *	Allocate a public SecProxyIdx key from a protected instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubSecSessionBySecProxyIdxKey asPublic(IGiKbProtSecSessionBySecProxyIdxKey src);

	/**
	 *	Allocate a protected SecSession interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtSecSession newProtRec();

	/**
	 *	Allocate a public SecSession interface from a protected interface.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubSecSession asPublic(IGiKbProtSecSession src);

	/**
	 *	Allocate a protected SecSession history interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtSecSessionH newProtHRec();

	/**
	 *	Allocate a public SecSession history interface implementation from a protected interface.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubSecSessionH asPublic(IGiKbProtSecSessionH src);

}
