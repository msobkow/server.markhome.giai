
// Description: Java JPA Factory interface for GenFile.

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
 *	IGiKbGenFileFactory interface for GenFile
 */
public interface IGiKbGenFileFactory extends IGiKbProtGenFileFactory
{

	/**
	 *	Allocate a XSrcBundle key over GenFile instances.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbGenFileByXSrcBundleKey newByXSrcBundleKey();

	/**
	 *	Allocate a protected XSrcBundle key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtGenFileByXSrcBundleKey asProtected(IGiKbGenFileByXSrcBundleKey src);

	/**
	 *	Allocate a public XSrcBundle key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubGenFileByXSrcBundleKey asPublic(IGiKbGenFileByXSrcBundleKey src);

	/**
	 *	Allocate a XModName key over GenFile instances.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbGenFileByXModNameKey newByXModNameKey();

	/**
	 *	Allocate a protected XModName key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtGenFileByXModNameKey asProtected(IGiKbGenFileByXModNameKey src);

	/**
	 *	Allocate a public XModName key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubGenFileByXModNameKey asPublic(IGiKbGenFileByXModNameKey src);

	/**
	 *	Allocate a XBasePkg key over GenFile instances.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbGenFileByXBasePkgKey newByXBasePkgKey();

	/**
	 *	Allocate a protected XBasePkg key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtGenFileByXBasePkgKey asProtected(IGiKbGenFileByXBasePkgKey src);

	/**
	 *	Allocate a public XBasePkg key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubGenFileByXBasePkgKey asPublic(IGiKbGenFileByXBasePkgKey src);

	/**
	 *	Allocate a XSubPkg key over GenFile instances.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbGenFileByXSubPkgKey newByXSubPkgKey();

	/**
	 *	Allocate a protected XSubPkg key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtGenFileByXSubPkgKey asProtected(IGiKbGenFileByXSubPkgKey src);

	/**
	 *	Allocate a public XSubPkg key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubGenFileByXSubPkgKey asPublic(IGiKbGenFileByXSubPkgKey src);

	/**
	 *	Allocate a XExpClsName key over GenFile instances.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbGenFileByXExpClsNameKey newByXExpClsNameKey();

	/**
	 *	Allocate a protected XExpClsName key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtGenFileByXExpClsNameKey asProtected(IGiKbGenFileByXExpClsNameKey src);

	/**
	 *	Allocate a public XExpClsName key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubGenFileByXExpClsNameKey asPublic(IGiKbGenFileByXExpClsNameKey src);

	/**
	 *	Allocate a XExpKeyName key over GenFile instances.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbGenFileByXExpKeyNameKey newByXExpKeyNameKey();

	/**
	 *	Allocate a protected XExpKeyName key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtGenFileByXExpKeyNameKey asProtected(IGiKbGenFileByXExpKeyNameKey src);

	/**
	 *	Allocate a public XExpKeyName key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubGenFileByXExpKeyNameKey asPublic(IGiKbGenFileByXExpKeyNameKey src);

	/**
	 *	Allocate a XExpFileName key over GenFile instances.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbGenFileByXExpFileNameKey newByXExpFileNameKey();

	/**
	 *	Allocate a protected XExpFileName key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtGenFileByXExpFileNameKey asProtected(IGiKbGenFileByXExpFileNameKey src);

	/**
	 *	Allocate a public XExpFileName key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubGenFileByXExpFileNameKey asPublic(IGiKbGenFileByXExpFileNameKey src);

	/**
	 *	Allocate a GenFile interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbGenFile newRec();

	/**
	 *	Allocate a protected GenFile interface from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtGenFile asProtected(IGiKbGenFile src);

	/**
	 *	Allocate a public GenFile interface from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubGenFile asPublic(IGiKbGenFile src);

	/**
	 *	Allocate a GenFile history interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbGenFileH newHRec();

	/**
	 *	Allocate a protected GenFile history interface implementation from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtGenFileH asProtected(IGiKbGenFileH src);

	/**
	 *	Allocate a public GenFile history interface implementation from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubGenFileH asPublic(IGiKbGenFileH src);

}
