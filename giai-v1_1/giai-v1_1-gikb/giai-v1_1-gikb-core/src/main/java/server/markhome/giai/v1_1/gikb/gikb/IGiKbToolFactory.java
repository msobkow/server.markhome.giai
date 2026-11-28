
// Description: Java JPA Factory interface for Tool.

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
 *	IGiKbToolFactory interface for Tool
 */
public interface IGiKbToolFactory extends IGiKbProtToolFactory
{

	/**
	 *	Allocate a primary history key for Tool instances.
	 *
	 *	@return	The new instance.
	 */
	IGiKbToolHPKey newHPKey();

	/**
	 *	Allocate a protected primary history key for Tool instances from a private instance.
	 *
	 *	@return	The new instance.
	 */
	IGiKbProtToolHPKey asProtected(IGiKbToolHPKey src);

	/**
	 *	Allocate a public primary history key for Tool instances from a private instance.
	 *
	 *	@return	The new instance.
	 */
	IGiKbPubToolHPKey asPublic(IGiKbToolHPKey src);

	/**
	 *	Allocate a NameIdx key over Tool instances.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbToolByNameIdxKey newByNameIdxKey();

	/**
	 *	Allocate a protected NameIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtToolByNameIdxKey asProtected(IGiKbToolByNameIdxKey src);

	/**
	 *	Allocate a public NameIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubToolByNameIdxKey asPublic(IGiKbToolByNameIdxKey src);

	/**
	 *	Allocate a ReplacesIdx key over Tool instances.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbToolByReplacesIdxKey newByReplacesIdxKey();

	/**
	 *	Allocate a protected ReplacesIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtToolByReplacesIdxKey asProtected(IGiKbToolByReplacesIdxKey src);

	/**
	 *	Allocate a public ReplacesIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubToolByReplacesIdxKey asPublic(IGiKbToolByReplacesIdxKey src);

	/**
	 *	Allocate a Tool interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbTool newRec();

	/**
	 *	Allocate a protected Tool interface from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtTool asProtected(IGiKbTool src);

	/**
	 *	Allocate a public Tool interface from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubTool asPublic(IGiKbTool src);

	/**
	 *	Allocate a Tool history interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbToolH newHRec();

	/**
	 *	Allocate a protected Tool history interface implementation from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtToolH asProtected(IGiKbToolH src);

	/**
	 *	Allocate a public Tool history interface implementation from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubToolH asPublic(IGiKbToolH src);

}
