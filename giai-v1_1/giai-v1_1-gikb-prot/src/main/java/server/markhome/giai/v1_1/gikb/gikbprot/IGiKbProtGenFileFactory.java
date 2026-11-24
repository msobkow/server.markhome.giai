
// Description: Java Protected Factory interface for GenFile.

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
 *	IGiKbProtGenFileFactory protected interface for GenFile
 */
public interface IGiKbProtGenFileFactory extends IGiKbPubGenFileFactory
{

	/**
	 *	Allocate a protected XSrcBundle key over protected GenFile instances.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtGenFileByXSrcBundleKey newProtByXSrcBundleKey();

	/**
	 *	Allocate a public XSrcBundle key from a protected instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubGenFileByXSrcBundleKey asPublic(IGiKbProtGenFileByXSrcBundleKey src);

	/**
	 *	Allocate a protected XModName key over protected GenFile instances.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtGenFileByXModNameKey newProtByXModNameKey();

	/**
	 *	Allocate a public XModName key from a protected instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubGenFileByXModNameKey asPublic(IGiKbProtGenFileByXModNameKey src);

	/**
	 *	Allocate a protected XBasePkg key over protected GenFile instances.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtGenFileByXBasePkgKey newProtByXBasePkgKey();

	/**
	 *	Allocate a public XBasePkg key from a protected instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubGenFileByXBasePkgKey asPublic(IGiKbProtGenFileByXBasePkgKey src);

	/**
	 *	Allocate a protected XSubPkg key over protected GenFile instances.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtGenFileByXSubPkgKey newProtByXSubPkgKey();

	/**
	 *	Allocate a public XSubPkg key from a protected instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubGenFileByXSubPkgKey asPublic(IGiKbProtGenFileByXSubPkgKey src);

	/**
	 *	Allocate a protected XExpClsName key over protected GenFile instances.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtGenFileByXExpClsNameKey newProtByXExpClsNameKey();

	/**
	 *	Allocate a public XExpClsName key from a protected instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubGenFileByXExpClsNameKey asPublic(IGiKbProtGenFileByXExpClsNameKey src);

	/**
	 *	Allocate a protected XExpKeyName key over protected GenFile instances.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtGenFileByXExpKeyNameKey newProtByXExpKeyNameKey();

	/**
	 *	Allocate a public XExpKeyName key from a protected instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubGenFileByXExpKeyNameKey asPublic(IGiKbProtGenFileByXExpKeyNameKey src);

	/**
	 *	Allocate a protected XExpFileName key over protected GenFile instances.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtGenFileByXExpFileNameKey newProtByXExpFileNameKey();

	/**
	 *	Allocate a public XExpFileName key from a protected instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubGenFileByXExpFileNameKey asPublic(IGiKbProtGenFileByXExpFileNameKey src);

	/**
	 *	Allocate a protected GenFile interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtGenFile newProtRec();

	/**
	 *	Allocate a public GenFile interface from a protected interface.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubGenFile asPublic(IGiKbProtGenFile src);

	/**
	 *	Allocate a protected GenFile history interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtGenFileH newProtHRec();

	/**
	 *	Allocate a public GenFile history interface implementation from a protected interface.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubGenFileH asPublic(IGiKbProtGenFileH src);

}
