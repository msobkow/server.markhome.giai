
// Description: Java JPA Factory interface for GenItem.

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
 *	IGiKbGenItemFactory interface for GenItem
 */
public interface IGiKbGenItemFactory extends IGiKbProtGenItemFactory
{

	/**
	 *	Allocate a primary key for GenItem instances.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbGenItemPKey newPKey();

	/**
	 *	Allocate a protected key for GenItem instances from a private key.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtGenItemPKey asProtected(IGiKbGenItemPKey src);

	/**
	 *	Allocate a public key for GenItem instances from a private key.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubGenItemPKey asPublic(IGiKbGenItemPKey src);

	/**
	 *	Allocate a primary history key for GenItem instances.
	 *
	 *	@return	The new instance.
	 */
	IGiKbGenItemHPKey newHPKey();

	/**
	 *	Allocate a protected primary history key for GenItem instances from a private instance.
	 *
	 *	@return	The new instance.
	 */
	IGiKbProtGenItemHPKey asProtected(IGiKbGenItemHPKey src);

	/**
	 *	Allocate a public primary history key for GenItem instances from a private instance.
	 *
	 *	@return	The new instance.
	 */
	IGiKbPubGenItemHPKey asPublic(IGiKbGenItemHPKey src);

	/**
	 *	Allocate a TenantIdx key over GenItem instances.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbGenItemByTenantIdxKey newByTenantIdxKey();

	/**
	 *	Allocate a protected TenantIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtGenItemByTenantIdxKey asProtected(IGiKbGenItemByTenantIdxKey src);

	/**
	 *	Allocate a public TenantIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubGenItemByTenantIdxKey asPublic(IGiKbGenItemByTenantIdxKey src);

	/**
	 *	Allocate a CartIdx key over GenItem instances.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbGenItemByCartIdxKey newByCartIdxKey();

	/**
	 *	Allocate a protected CartIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtGenItemByCartIdxKey asProtected(IGiKbGenItemByCartIdxKey src);

	/**
	 *	Allocate a public CartIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubGenItemByCartIdxKey asPublic(IGiKbGenItemByCartIdxKey src);

	/**
	 *	Allocate a RuleTypeIdx key over GenItem instances.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbGenItemByRuleTypeIdxKey newByRuleTypeIdxKey();

	/**
	 *	Allocate a protected RuleTypeIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtGenItemByRuleTypeIdxKey asProtected(IGiKbGenItemByRuleTypeIdxKey src);

	/**
	 *	Allocate a public RuleTypeIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubGenItemByRuleTypeIdxKey asPublic(IGiKbGenItemByRuleTypeIdxKey src);

	/**
	 *	Allocate a ToolSetIdx key over GenItem instances.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbGenItemByToolSetIdxKey newByToolSetIdxKey();

	/**
	 *	Allocate a protected ToolSetIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtGenItemByToolSetIdxKey asProtected(IGiKbGenItemByToolSetIdxKey src);

	/**
	 *	Allocate a public ToolSetIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubGenItemByToolSetIdxKey asPublic(IGiKbGenItemByToolSetIdxKey src);

	/**
	 *	Allocate a ScopeIdx key over GenItem instances.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbGenItemByScopeIdxKey newByScopeIdxKey();

	/**
	 *	Allocate a protected ScopeIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtGenItemByScopeIdxKey asProtected(IGiKbGenItemByScopeIdxKey src);

	/**
	 *	Allocate a public ScopeIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubGenItemByScopeIdxKey asPublic(IGiKbGenItemByScopeIdxKey src);

	/**
	 *	Allocate a GenDefIdx key over GenItem instances.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbGenItemByGenDefIdxKey newByGenDefIdxKey();

	/**
	 *	Allocate a protected GenDefIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtGenItemByGenDefIdxKey asProtected(IGiKbGenItemByGenDefIdxKey src);

	/**
	 *	Allocate a public GenDefIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubGenItemByGenDefIdxKey asPublic(IGiKbGenItemByGenDefIdxKey src);

	/**
	 *	Allocate a AltIdx key over GenItem instances.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbGenItemByAltIdxKey newByAltIdxKey();

	/**
	 *	Allocate a protected AltIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtGenItemByAltIdxKey asProtected(IGiKbGenItemByAltIdxKey src);

	/**
	 *	Allocate a public AltIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubGenItemByAltIdxKey asPublic(IGiKbGenItemByAltIdxKey src);

	/**
	 *	Allocate a GelExecIdx key over GenItem instances.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbGenItemByGelExecIdxKey newByGelExecIdxKey();

	/**
	 *	Allocate a protected GelExecIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtGenItemByGelExecIdxKey asProtected(IGiKbGenItemByGelExecIdxKey src);

	/**
	 *	Allocate a public GelExecIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubGenItemByGelExecIdxKey asPublic(IGiKbGenItemByGelExecIdxKey src);

	/**
	 *	Allocate a ProbeIdx key over GenItem instances.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbGenItemByProbeIdxKey newByProbeIdxKey();

	/**
	 *	Allocate a protected ProbeIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtGenItemByProbeIdxKey asProtected(IGiKbGenItemByProbeIdxKey src);

	/**
	 *	Allocate a public ProbeIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubGenItemByProbeIdxKey asPublic(IGiKbGenItemByProbeIdxKey src);

	/**
	 *	Allocate a GenItem interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbGenItem newRec();

	/**
	 *	Allocate a protected GenItem interface from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtGenItem asProtected(IGiKbGenItem src);

	/**
	 *	Allocate a public GenItem interface from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubGenItem asPublic(IGiKbGenItem src);

	/**
	 *	Allocate a GenItem history interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbGenItemH newHRec();

	/**
	 *	Allocate a protected GenItem history interface implementation from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtGenItemH asProtected(IGiKbGenItemH src);

	/**
	 *	Allocate a public GenItem history interface implementation from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubGenItemH asPublic(IGiKbGenItemH src);

}
