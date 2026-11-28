
// Description: Java Public Factory interface for GenItem.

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

package server.markhome.giai.v1_1.gikb.gikbpub;

import java.lang.reflect.*;
import java.net.*;
import java.rmi.*;
import java.sql.*;
import java.text.*;
import java.util.*;
import org.apache.commons.codec.binaryCFCore64;
import org.apache.commons.text.StringEscapeUtils;
import server.markhome.cf.*;

/*
 *	IGiKbPubGenItemFactory public interface for GenItem
 */
public interface IGiKbPubGenItemFactory
{

	/**
	 *	Allocate a primary key for GenItem instances.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubGenItemPKey newPubPKey();

	/**
	 *	Allocate a public primary history key for GenItem instances.
	 *
	 *	@return	The new instance.
	 */
	IGiKbPubGenItemHPKey newPubHPKey();

	/**
	 *	Allocate a public TenantIdx key over public GenItem instances.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubGenItemByTenantIdxKey newPubByTenantIdxKey();

	/**
	 *	Allocate a public CartIdx key over public GenItem instances.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubGenItemByCartIdxKey newPubByCartIdxKey();

	/**
	 *	Allocate a public RuleTypeIdx key over public GenItem instances.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubGenItemByRuleTypeIdxKey newPubByRuleTypeIdxKey();

	/**
	 *	Allocate a public ToolSetIdx key over public GenItem instances.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubGenItemByToolSetIdxKey newPubByToolSetIdxKey();

	/**
	 *	Allocate a public ScopeIdx key over public GenItem instances.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubGenItemByScopeIdxKey newPubByScopeIdxKey();

	/**
	 *	Allocate a public GenDefIdx key over public GenItem instances.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubGenItemByGenDefIdxKey newPubByGenDefIdxKey();

	/**
	 *	Allocate a public AltIdx key over public GenItem instances.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubGenItemByAltIdxKey newPubByAltIdxKey();

	/**
	 *	Allocate a public GelExecIdx key over public GenItem instances.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubGenItemByGelExecIdxKey newPubByGelExecIdxKey();

	/**
	 *	Allocate a public ProbeIdx key over public GenItem instances.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubGenItemByProbeIdxKey newPubByProbeIdxKey();

	/**
	 *	Allocate a public GenItem interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubGenItem newPubRec();

	/**
	 *	Allocate a public GenItem history interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubGenItemH newPubHRec();

}
