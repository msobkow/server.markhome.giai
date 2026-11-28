
// Description: Java JPA Factory interface for GelExecutable.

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
 *	IGiKbGelExecutableFactory interface for GelExecutable
 */
public interface IGiKbGelExecutableFactory extends IGiKbProtGelExecutableFactory
{

	/**
	 *	Allocate a GenItemIdx key over GelExecutable instances.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbGelExecutableByGenItemIdxKey newByGenItemIdxKey();

	/**
	 *	Allocate a protected GenItemIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtGelExecutableByGenItemIdxKey asProtected(IGiKbGelExecutableByGenItemIdxKey src);

	/**
	 *	Allocate a public GenItemIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubGelExecutableByGenItemIdxKey asPublic(IGiKbGelExecutableByGenItemIdxKey src);

	/**
	 *	Allocate a GelExecutable interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbGelExecutable newRec();

	/**
	 *	Allocate a protected GelExecutable interface from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtGelExecutable asProtected(IGiKbGelExecutable src);

	/**
	 *	Allocate a public GelExecutable interface from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubGelExecutable asPublic(IGiKbGelExecutable src);

	/**
	 *	Allocate a GelExecutable history interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbGelExecutableH newHRec();

	/**
	 *	Allocate a protected GelExecutable history interface implementation from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtGelExecutableH asProtected(IGiKbGelExecutableH src);

	/**
	 *	Allocate a public GelExecutable history interface implementation from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubGelExecutableH asPublic(IGiKbGelExecutableH src);

}
