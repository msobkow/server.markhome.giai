
// Description: Java JPA Factory interface for ToolSet.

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
 *	IGiKbToolSetFactory interface for ToolSet
 */
public interface IGiKbToolSetFactory extends IGiKbProtToolSetFactory
{

	/**
	 *	Allocate a primary history key for ToolSet instances.
	 *
	 *	@return	The new instance.
	 */
	IGiKbToolSetHPKey newHPKey();

	/**
	 *	Allocate a protected primary history key for ToolSet instances from a private instance.
	 *
	 *	@return	The new instance.
	 */
	IGiKbProtToolSetHPKey asProtected(IGiKbToolSetHPKey src);

	/**
	 *	Allocate a public primary history key for ToolSet instances from a private instance.
	 *
	 *	@return	The new instance.
	 */
	IGiKbPubToolSetHPKey asPublic(IGiKbToolSetHPKey src);

	/**
	 *	Allocate a NameIdx key over ToolSet instances.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbToolSetByNameIdxKey newByNameIdxKey();

	/**
	 *	Allocate a protected NameIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtToolSetByNameIdxKey asProtected(IGiKbToolSetByNameIdxKey src);

	/**
	 *	Allocate a public NameIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubToolSetByNameIdxKey asPublic(IGiKbToolSetByNameIdxKey src);

	/**
	 *	Allocate a Tool0Idx key over ToolSet instances.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbToolSetByTool0IdxKey newByTool0IdxKey();

	/**
	 *	Allocate a protected Tool0Idx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtToolSetByTool0IdxKey asProtected(IGiKbToolSetByTool0IdxKey src);

	/**
	 *	Allocate a public Tool0Idx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubToolSetByTool0IdxKey asPublic(IGiKbToolSetByTool0IdxKey src);

	/**
	 *	Allocate a Tool1Idx key over ToolSet instances.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbToolSetByTool1IdxKey newByTool1IdxKey();

	/**
	 *	Allocate a protected Tool1Idx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtToolSetByTool1IdxKey asProtected(IGiKbToolSetByTool1IdxKey src);

	/**
	 *	Allocate a public Tool1Idx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubToolSetByTool1IdxKey asPublic(IGiKbToolSetByTool1IdxKey src);

	/**
	 *	Allocate a Tool2Idx key over ToolSet instances.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbToolSetByTool2IdxKey newByTool2IdxKey();

	/**
	 *	Allocate a protected Tool2Idx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtToolSetByTool2IdxKey asProtected(IGiKbToolSetByTool2IdxKey src);

	/**
	 *	Allocate a public Tool2Idx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubToolSetByTool2IdxKey asPublic(IGiKbToolSetByTool2IdxKey src);

	/**
	 *	Allocate a Tool3Idx key over ToolSet instances.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbToolSetByTool3IdxKey newByTool3IdxKey();

	/**
	 *	Allocate a protected Tool3Idx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtToolSetByTool3IdxKey asProtected(IGiKbToolSetByTool3IdxKey src);

	/**
	 *	Allocate a public Tool3Idx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubToolSetByTool3IdxKey asPublic(IGiKbToolSetByTool3IdxKey src);

	/**
	 *	Allocate a Tool4Idx key over ToolSet instances.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbToolSetByTool4IdxKey newByTool4IdxKey();

	/**
	 *	Allocate a protected Tool4Idx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtToolSetByTool4IdxKey asProtected(IGiKbToolSetByTool4IdxKey src);

	/**
	 *	Allocate a public Tool4Idx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubToolSetByTool4IdxKey asPublic(IGiKbToolSetByTool4IdxKey src);

	/**
	 *	Allocate a Tool5Idx key over ToolSet instances.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbToolSetByTool5IdxKey newByTool5IdxKey();

	/**
	 *	Allocate a protected Tool5Idx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtToolSetByTool5IdxKey asProtected(IGiKbToolSetByTool5IdxKey src);

	/**
	 *	Allocate a public Tool5Idx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubToolSetByTool5IdxKey asPublic(IGiKbToolSetByTool5IdxKey src);

	/**
	 *	Allocate a Tool6Idx key over ToolSet instances.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbToolSetByTool6IdxKey newByTool6IdxKey();

	/**
	 *	Allocate a protected Tool6Idx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtToolSetByTool6IdxKey asProtected(IGiKbToolSetByTool6IdxKey src);

	/**
	 *	Allocate a public Tool6Idx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubToolSetByTool6IdxKey asPublic(IGiKbToolSetByTool6IdxKey src);

	/**
	 *	Allocate a Tool7Idx key over ToolSet instances.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbToolSetByTool7IdxKey newByTool7IdxKey();

	/**
	 *	Allocate a protected Tool7Idx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtToolSetByTool7IdxKey asProtected(IGiKbToolSetByTool7IdxKey src);

	/**
	 *	Allocate a public Tool7Idx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubToolSetByTool7IdxKey asPublic(IGiKbToolSetByTool7IdxKey src);

	/**
	 *	Allocate a ToolSet interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbToolSet newRec();

	/**
	 *	Allocate a protected ToolSet interface from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtToolSet asProtected(IGiKbToolSet src);

	/**
	 *	Allocate a public ToolSet interface from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubToolSet asPublic(IGiKbToolSet src);

	/**
	 *	Allocate a ToolSet history interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbToolSetH newHRec();

	/**
	 *	Allocate a protected ToolSet history interface implementation from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtToolSetH asProtected(IGiKbToolSetH src);

	/**
	 *	Allocate a public ToolSet history interface implementation from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubToolSetH asPublic(IGiKbToolSetH src);

}
