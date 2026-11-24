
// Description: Java Protected Factory interface for ToolSet.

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
 *	IGiKbProtToolSetFactory protected interface for ToolSet
 */
public interface IGiKbProtToolSetFactory extends IGiKbPubToolSetFactory
{

	/**
	 *	Allocate a protected primary history key for ToolSet instances.
	 *
	 *	@return	The new instance.
	 */
	IGiKbProtToolSetHPKey newProtHPKey();

	/**
	 *	Allocate a public primary history key for ToolSet instances from a protected instance.
	 *
	 *	@return	The new instance.
	 */
	IGiKbPubToolSetHPKey asPublic(IGiKbProtToolSetHPKey src);

	/**
	 *	Allocate a protected NameIdx key over protected ToolSet instances.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtToolSetByNameIdxKey newProtByNameIdxKey();

	/**
	 *	Allocate a public NameIdx key from a protected instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubToolSetByNameIdxKey asPublic(IGiKbProtToolSetByNameIdxKey src);

	/**
	 *	Allocate a protected Tool0Idx key over protected ToolSet instances.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtToolSetByTool0IdxKey newProtByTool0IdxKey();

	/**
	 *	Allocate a public Tool0Idx key from a protected instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubToolSetByTool0IdxKey asPublic(IGiKbProtToolSetByTool0IdxKey src);

	/**
	 *	Allocate a protected Tool1Idx key over protected ToolSet instances.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtToolSetByTool1IdxKey newProtByTool1IdxKey();

	/**
	 *	Allocate a public Tool1Idx key from a protected instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubToolSetByTool1IdxKey asPublic(IGiKbProtToolSetByTool1IdxKey src);

	/**
	 *	Allocate a protected Tool2Idx key over protected ToolSet instances.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtToolSetByTool2IdxKey newProtByTool2IdxKey();

	/**
	 *	Allocate a public Tool2Idx key from a protected instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubToolSetByTool2IdxKey asPublic(IGiKbProtToolSetByTool2IdxKey src);

	/**
	 *	Allocate a protected Tool3Idx key over protected ToolSet instances.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtToolSetByTool3IdxKey newProtByTool3IdxKey();

	/**
	 *	Allocate a public Tool3Idx key from a protected instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubToolSetByTool3IdxKey asPublic(IGiKbProtToolSetByTool3IdxKey src);

	/**
	 *	Allocate a protected Tool4Idx key over protected ToolSet instances.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtToolSetByTool4IdxKey newProtByTool4IdxKey();

	/**
	 *	Allocate a public Tool4Idx key from a protected instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubToolSetByTool4IdxKey asPublic(IGiKbProtToolSetByTool4IdxKey src);

	/**
	 *	Allocate a protected Tool5Idx key over protected ToolSet instances.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtToolSetByTool5IdxKey newProtByTool5IdxKey();

	/**
	 *	Allocate a public Tool5Idx key from a protected instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubToolSetByTool5IdxKey asPublic(IGiKbProtToolSetByTool5IdxKey src);

	/**
	 *	Allocate a protected Tool6Idx key over protected ToolSet instances.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtToolSetByTool6IdxKey newProtByTool6IdxKey();

	/**
	 *	Allocate a public Tool6Idx key from a protected instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubToolSetByTool6IdxKey asPublic(IGiKbProtToolSetByTool6IdxKey src);

	/**
	 *	Allocate a protected Tool7Idx key over protected ToolSet instances.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtToolSetByTool7IdxKey newProtByTool7IdxKey();

	/**
	 *	Allocate a public Tool7Idx key from a protected instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubToolSetByTool7IdxKey asPublic(IGiKbProtToolSetByTool7IdxKey src);

	/**
	 *	Allocate a protected ToolSet interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtToolSet newProtRec();

	/**
	 *	Allocate a public ToolSet interface from a protected interface.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubToolSet asPublic(IGiKbProtToolSet src);

	/**
	 *	Allocate a protected ToolSet history interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtToolSetH newProtHRec();

	/**
	 *	Allocate a public ToolSet history interface implementation from a protected interface.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubToolSetH asPublic(IGiKbProtToolSetH src);

}
