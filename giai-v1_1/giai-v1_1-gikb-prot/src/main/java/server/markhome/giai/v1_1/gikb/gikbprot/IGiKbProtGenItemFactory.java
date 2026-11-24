
// Description: Java Protected Factory interface for GenItem.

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
 *	IGiKbProtGenItemFactory protected interface for GenItem
 */
public interface IGiKbProtGenItemFactory extends IGiKbPubGenItemFactory
{

	/**
	 *	Allocate a primary key for GenItem instances.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtGenItemPKey newProtPKey();

	/**
	 *	Allocate a public key for GenItem instances from a protected key.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubGenItemPKey asPublic(IGiKbProtGenItemPKey src);

	/**
	 *	Allocate a protected primary history key for GenItem instances.
	 *
	 *	@return	The new instance.
	 */
	IGiKbProtGenItemHPKey newProtHPKey();

	/**
	 *	Allocate a public primary history key for GenItem instances from a protected instance.
	 *
	 *	@return	The new instance.
	 */
	IGiKbPubGenItemHPKey asPublic(IGiKbProtGenItemHPKey src);

	/**
	 *	Allocate a protected TenantIdx key over protected GenItem instances.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtGenItemByTenantIdxKey newProtByTenantIdxKey();

	/**
	 *	Allocate a public TenantIdx key from a protected instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubGenItemByTenantIdxKey asPublic(IGiKbProtGenItemByTenantIdxKey src);

	/**
	 *	Allocate a protected CartIdx key over protected GenItem instances.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtGenItemByCartIdxKey newProtByCartIdxKey();

	/**
	 *	Allocate a public CartIdx key from a protected instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubGenItemByCartIdxKey asPublic(IGiKbProtGenItemByCartIdxKey src);

	/**
	 *	Allocate a protected RuleTypeIdx key over protected GenItem instances.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtGenItemByRuleTypeIdxKey newProtByRuleTypeIdxKey();

	/**
	 *	Allocate a public RuleTypeIdx key from a protected instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubGenItemByRuleTypeIdxKey asPublic(IGiKbProtGenItemByRuleTypeIdxKey src);

	/**
	 *	Allocate a protected ToolSetIdx key over protected GenItem instances.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtGenItemByToolSetIdxKey newProtByToolSetIdxKey();

	/**
	 *	Allocate a public ToolSetIdx key from a protected instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubGenItemByToolSetIdxKey asPublic(IGiKbProtGenItemByToolSetIdxKey src);

	/**
	 *	Allocate a protected ScopeIdx key over protected GenItem instances.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtGenItemByScopeIdxKey newProtByScopeIdxKey();

	/**
	 *	Allocate a public ScopeIdx key from a protected instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubGenItemByScopeIdxKey asPublic(IGiKbProtGenItemByScopeIdxKey src);

	/**
	 *	Allocate a protected GenDefIdx key over protected GenItem instances.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtGenItemByGenDefIdxKey newProtByGenDefIdxKey();

	/**
	 *	Allocate a public GenDefIdx key from a protected instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubGenItemByGenDefIdxKey asPublic(IGiKbProtGenItemByGenDefIdxKey src);

	/**
	 *	Allocate a protected AltIdx key over protected GenItem instances.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtGenItemByAltIdxKey newProtByAltIdxKey();

	/**
	 *	Allocate a public AltIdx key from a protected instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubGenItemByAltIdxKey asPublic(IGiKbProtGenItemByAltIdxKey src);

	/**
	 *	Allocate a protected GelExecIdx key over protected GenItem instances.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtGenItemByGelExecIdxKey newProtByGelExecIdxKey();

	/**
	 *	Allocate a public GelExecIdx key from a protected instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubGenItemByGelExecIdxKey asPublic(IGiKbProtGenItemByGelExecIdxKey src);

	/**
	 *	Allocate a protected ProbeIdx key over protected GenItem instances.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtGenItemByProbeIdxKey newProtByProbeIdxKey();

	/**
	 *	Allocate a public ProbeIdx key from a protected instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubGenItemByProbeIdxKey asPublic(IGiKbProtGenItemByProbeIdxKey src);

	/**
	 *	Allocate a protected GenItem interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtGenItem newProtRec();

	/**
	 *	Allocate a public GenItem interface from a protected interface.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubGenItem asPublic(IGiKbProtGenItem src);

	/**
	 *	Allocate a protected GenItem history interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtGenItemH newProtHRec();

	/**
	 *	Allocate a public GenItem history interface implementation from a protected interface.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubGenItemH asPublic(IGiKbProtGenItemH src);

}
