
// Description: Java JPA Factory interface for GelInstruction.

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
 *	IGiKbGelInstructionFactory interface for GelInstruction
 */
public interface IGiKbGelInstructionFactory extends IGiKbProtGelInstructionFactory
{

	/**
	 *	Allocate a primary key for GelInstruction instances.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbGelInstructionPKey newPKey();

	/**
	 *	Allocate a protected key for GelInstruction instances from a private key.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtGelInstructionPKey asProtected(IGiKbGelInstructionPKey src);

	/**
	 *	Allocate a public key for GelInstruction instances from a private key.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubGelInstructionPKey asPublic(IGiKbGelInstructionPKey src);

	/**
	 *	Allocate a primary history key for GelInstruction instances.
	 *
	 *	@return	The new instance.
	 */
	IGiKbGelInstructionHPKey newHPKey();

	/**
	 *	Allocate a protected primary history key for GelInstruction instances from a private instance.
	 *
	 *	@return	The new instance.
	 */
	IGiKbProtGelInstructionHPKey asProtected(IGiKbGelInstructionHPKey src);

	/**
	 *	Allocate a public primary history key for GelInstruction instances from a private instance.
	 *
	 *	@return	The new instance.
	 */
	IGiKbPubGelInstructionHPKey asPublic(IGiKbGelInstructionHPKey src);

	/**
	 *	Allocate a TenantIdx key over GelInstruction instances.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbGelInstructionByTenantIdxKey newByTenantIdxKey();

	/**
	 *	Allocate a protected TenantIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtGelInstructionByTenantIdxKey asProtected(IGiKbGelInstructionByTenantIdxKey src);

	/**
	 *	Allocate a public TenantIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubGelInstructionByTenantIdxKey asPublic(IGiKbGelInstructionByTenantIdxKey src);

	/**
	 *	Allocate a GelCacheIdx key over GelInstruction instances.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbGelInstructionByGelCacheIdxKey newByGelCacheIdxKey();

	/**
	 *	Allocate a protected GelCacheIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtGelInstructionByGelCacheIdxKey asProtected(IGiKbGelInstructionByGelCacheIdxKey src);

	/**
	 *	Allocate a public GelCacheIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubGelInstructionByGelCacheIdxKey asPublic(IGiKbGelInstructionByGelCacheIdxKey src);

	/**
	 *	Allocate a ChainIdx key over GelInstruction instances.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbGelInstructionByChainIdxKey newByChainIdxKey();

	/**
	 *	Allocate a protected ChainIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtGelInstructionByChainIdxKey asProtected(IGiKbGelInstructionByChainIdxKey src);

	/**
	 *	Allocate a public ChainIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubGelInstructionByChainIdxKey asPublic(IGiKbGelInstructionByChainIdxKey src);

	/**
	 *	Allocate a GelInstruction interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbGelInstruction newRec();

	/**
	 *	Allocate a protected GelInstruction interface from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtGelInstruction asProtected(IGiKbGelInstruction src);

	/**
	 *	Allocate a public GelInstruction interface from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubGelInstruction asPublic(IGiKbGelInstruction src);

	/**
	 *	Allocate a GelInstruction history interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbGelInstructionH newHRec();

	/**
	 *	Allocate a protected GelInstruction history interface implementation from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtGelInstructionH asProtected(IGiKbGelInstructionH src);

	/**
	 *	Allocate a public GelInstruction history interface implementation from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubGelInstructionH asPublic(IGiKbGelInstructionH src);

}
