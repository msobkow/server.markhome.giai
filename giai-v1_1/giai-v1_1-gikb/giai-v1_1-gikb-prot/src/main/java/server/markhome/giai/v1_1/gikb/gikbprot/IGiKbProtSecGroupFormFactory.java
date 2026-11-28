
// Description: Java Protected Factory interface for SecGroupForm.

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
 *	IGiKbProtSecGroupFormFactory protected interface for SecGroupForm
 */
public interface IGiKbProtSecGroupFormFactory extends IGiKbPubSecGroupFormFactory
{

	/**
	 *	Allocate a primary key for SecGroupForm instances.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtSecGroupFormPKey newProtPKey();

	/**
	 *	Allocate a public key for SecGroupForm instances from a protected key.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubSecGroupFormPKey asPublic(IGiKbProtSecGroupFormPKey src);

	/**
	 *	Allocate a protected primary history key for SecGroupForm instances.
	 *
	 *	@return	The new instance.
	 */
	IGiKbProtSecGroupFormHPKey newProtHPKey();

	/**
	 *	Allocate a public primary history key for SecGroupForm instances from a protected instance.
	 *
	 *	@return	The new instance.
	 */
	IGiKbPubSecGroupFormHPKey asPublic(IGiKbProtSecGroupFormHPKey src);

	/**
	 *	Allocate a protected ClusterIdx key over protected SecGroupForm instances.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtSecGroupFormByClusterIdxKey newProtByClusterIdxKey();

	/**
	 *	Allocate a public ClusterIdx key from a protected instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubSecGroupFormByClusterIdxKey asPublic(IGiKbProtSecGroupFormByClusterIdxKey src);

	/**
	 *	Allocate a protected GroupIdx key over protected SecGroupForm instances.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtSecGroupFormByGroupIdxKey newProtByGroupIdxKey();

	/**
	 *	Allocate a public GroupIdx key from a protected instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubSecGroupFormByGroupIdxKey asPublic(IGiKbProtSecGroupFormByGroupIdxKey src);

	/**
	 *	Allocate a protected AppIdx key over protected SecGroupForm instances.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtSecGroupFormByAppIdxKey newProtByAppIdxKey();

	/**
	 *	Allocate a public AppIdx key from a protected instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubSecGroupFormByAppIdxKey asPublic(IGiKbProtSecGroupFormByAppIdxKey src);

	/**
	 *	Allocate a protected FormIdx key over protected SecGroupForm instances.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtSecGroupFormByFormIdxKey newProtByFormIdxKey();

	/**
	 *	Allocate a public FormIdx key from a protected instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubSecGroupFormByFormIdxKey asPublic(IGiKbProtSecGroupFormByFormIdxKey src);

	/**
	 *	Allocate a protected UFormIdx key over protected SecGroupForm instances.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtSecGroupFormByUFormIdxKey newProtByUFormIdxKey();

	/**
	 *	Allocate a public UFormIdx key from a protected instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubSecGroupFormByUFormIdxKey asPublic(IGiKbProtSecGroupFormByUFormIdxKey src);

	/**
	 *	Allocate a protected SecGroupForm interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtSecGroupForm newProtRec();

	/**
	 *	Allocate a public SecGroupForm interface from a protected interface.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubSecGroupForm asPublic(IGiKbProtSecGroupForm src);

	/**
	 *	Allocate a protected SecGroupForm history interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtSecGroupFormH newProtHRec();

	/**
	 *	Allocate a public SecGroupForm history interface implementation from a protected interface.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubSecGroupFormH asPublic(IGiKbProtSecGroupFormH src);

}
