
// Description: Java Protected Factory interface for TSecGrpInc.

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
 *	IGiKbProtTSecGrpIncFactory protected interface for TSecGrpInc
 */
public interface IGiKbProtTSecGrpIncFactory extends IGiKbPubTSecGrpIncFactory
{

	/**
	 *	Allocate a primary key for TSecGrpInc instances.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtTSecGrpIncPKey newProtPKey();

	/**
	 *	Allocate a public key for TSecGrpInc instances from a protected key.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubTSecGrpIncPKey asPublic(IGiKbProtTSecGrpIncPKey src);

	/**
	 *	Allocate a protected primary history key for TSecGrpInc instances.
	 *
	 *	@return	The new instance.
	 */
	IGiKbProtTSecGrpIncHPKey newProtHPKey();

	/**
	 *	Allocate a public primary history key for TSecGrpInc instances from a protected instance.
	 *
	 *	@return	The new instance.
	 */
	IGiKbPubTSecGrpIncHPKey asPublic(IGiKbProtTSecGrpIncHPKey src);

	/**
	 *	Allocate a protected TenantIdx key over protected TSecGrpInc instances.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtTSecGrpIncByTenantIdxKey newProtByTenantIdxKey();

	/**
	 *	Allocate a public TenantIdx key from a protected instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubTSecGrpIncByTenantIdxKey asPublic(IGiKbProtTSecGrpIncByTenantIdxKey src);

	/**
	 *	Allocate a protected GroupIdx key over protected TSecGrpInc instances.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtTSecGrpIncByGroupIdxKey newProtByGroupIdxKey();

	/**
	 *	Allocate a public GroupIdx key from a protected instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubTSecGrpIncByGroupIdxKey asPublic(IGiKbProtTSecGrpIncByGroupIdxKey src);

	/**
	 *	Allocate a protected IncludeIdx key over protected TSecGrpInc instances.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtTSecGrpIncByIncludeIdxKey newProtByIncludeIdxKey();

	/**
	 *	Allocate a public IncludeIdx key from a protected instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubTSecGrpIncByIncludeIdxKey asPublic(IGiKbProtTSecGrpIncByIncludeIdxKey src);

	/**
	 *	Allocate a protected UIncludeIdx key over protected TSecGrpInc instances.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtTSecGrpIncByUIncludeIdxKey newProtByUIncludeIdxKey();

	/**
	 *	Allocate a public UIncludeIdx key from a protected instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubTSecGrpIncByUIncludeIdxKey asPublic(IGiKbProtTSecGrpIncByUIncludeIdxKey src);

	/**
	 *	Allocate a protected TSecGrpInc interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtTSecGrpInc newProtRec();

	/**
	 *	Allocate a public TSecGrpInc interface from a protected interface.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubTSecGrpInc asPublic(IGiKbProtTSecGrpInc src);

	/**
	 *	Allocate a protected TSecGrpInc history interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtTSecGrpIncH newProtHRec();

	/**
	 *	Allocate a public TSecGrpInc history interface implementation from a protected interface.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubTSecGrpIncH asPublic(IGiKbProtTSecGrpIncH src);

}
