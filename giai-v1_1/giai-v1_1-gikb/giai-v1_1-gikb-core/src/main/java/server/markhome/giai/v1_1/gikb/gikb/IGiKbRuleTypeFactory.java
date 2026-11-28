
// Description: Java JPA Factory interface for RuleType.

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
 *	IGiKbRuleTypeFactory interface for RuleType
 */
public interface IGiKbRuleTypeFactory extends IGiKbProtRuleTypeFactory
{

	/**
	 *	Allocate a primary history key for RuleType instances.
	 *
	 *	@return	The new instance.
	 */
	IGiKbRuleTypeHPKey newHPKey();

	/**
	 *	Allocate a protected primary history key for RuleType instances from a private instance.
	 *
	 *	@return	The new instance.
	 */
	IGiKbProtRuleTypeHPKey asProtected(IGiKbRuleTypeHPKey src);

	/**
	 *	Allocate a public primary history key for RuleType instances from a private instance.
	 *
	 *	@return	The new instance.
	 */
	IGiKbPubRuleTypeHPKey asPublic(IGiKbRuleTypeHPKey src);

	/**
	 *	Allocate a NameIdx key over RuleType instances.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbRuleTypeByNameIdxKey newByNameIdxKey();

	/**
	 *	Allocate a protected NameIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtRuleTypeByNameIdxKey asProtected(IGiKbRuleTypeByNameIdxKey src);

	/**
	 *	Allocate a public NameIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubRuleTypeByNameIdxKey asPublic(IGiKbRuleTypeByNameIdxKey src);

	/**
	 *	Allocate a RuleType interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbRuleType newRec();

	/**
	 *	Allocate a protected RuleType interface from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtRuleType asProtected(IGiKbRuleType src);

	/**
	 *	Allocate a public RuleType interface from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubRuleType asPublic(IGiKbRuleType src);

	/**
	 *	Allocate a RuleType history interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbRuleTypeH newHRec();

	/**
	 *	Allocate a protected RuleType history interface implementation from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtRuleTypeH asProtected(IGiKbRuleTypeH src);

	/**
	 *	Allocate a public RuleType history interface implementation from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubRuleTypeH asPublic(IGiKbRuleTypeH src);

}
