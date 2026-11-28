
// Description: Java JPA Factory interface for SubProject.

/*
 *	server.markhome.giai.BusModel
 *
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow
 *	
 *	Guided Intelligence Architecture Implementation BusModel - Business Application Model
 *	
 *	Copyright 2016-2027 Mark Stephen Sobkow
 *	
 *	This file is part of the Yorkton Code Fractal Business Model.
 *	
 *	Guided Intelligence Architecture Implementation BusModel - Business Application Model
 *	is available under dual commercial license from Mark Stephen Sobkow, or under the terms
 *	of the GNU General Public License, Version 3 or later with classpath exception.
 *	
 *	Guided Intelligence Architecture Implementation BusModel - Business Application Model is
 *	free software: you can redistribute it and/or modify it under the terms of the GNU General
 *	Public License as published by the Free Software Foundation, either version 3 of the License, or
 *	(at your option) any later version.
 *	
 *	Guided Intelligence Architecture Implementation BusModel - Business Application Model is
 *	distributed in the hope that it will be useful, but WITHOUT ANY WARRANTY; without even
 *	the implied warranty of MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE express or
 *	implied unless required by Canadian Software Standards or International Law and Treaties.
 *	
 *	You should have received a copy of the GNU General Public License along with
 *	Guided Intelligence Architecture Implementation BusModel - Business Application Model.
 *	If not, see https://www.gnu.org/licenses/.
 *	
 *	If you wish to modify and use this code without publishing your changes, or integrate
 *	it with proprietary code, please contact Mark Stephen Sobkow for a commercial license
 *	at mark.sobkow@gmail.com
 *	
 */

package server.markhome.giai.v1_1.internet.internet;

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

import server.markhome.giai.v1_1.internet.internetprotobj.*;

/*
 *	IInterNetSubProjectFactory interface for SubProject
 */
public interface IInterNetSubProjectFactory extends IInterNetProtSubProjectFactory
{

	/**
	 *	Allocate a primary history key for SubProject instances.
	 *
	 *	@return	The new instance.
	 */
	IInterNetSubProjectHPKey newHPKey();

	/**
	 *	Allocate a protected primary history key for SubProject instances from a private instance.
	 *
	 *	@return	The new instance.
	 */
	IInterNetProtSubProjectHPKey asProtected(IInterNetSubProjectHPKey src);

	/**
	 *	Allocate a public primary history key for SubProject instances from a private instance.
	 *
	 *	@return	The new instance.
	 */
	IInterNetPubSubProjectHPKey asPublic(IInterNetSubProjectHPKey src);

	/**
	 *	Allocate a TenantIdx key over SubProject instances.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetSubProjectByTenantIdxKey newByTenantIdxKey();

	/**
	 *	Allocate a protected TenantIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetProtSubProjectByTenantIdxKey asProtected(IInterNetSubProjectByTenantIdxKey src);

	/**
	 *	Allocate a public TenantIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetPubSubProjectByTenantIdxKey asPublic(IInterNetSubProjectByTenantIdxKey src);

	/**
	 *	Allocate a TopProjectIdx key over SubProject instances.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetSubProjectByTopProjectIdxKey newByTopProjectIdxKey();

	/**
	 *	Allocate a protected TopProjectIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetProtSubProjectByTopProjectIdxKey asProtected(IInterNetSubProjectByTopProjectIdxKey src);

	/**
	 *	Allocate a public TopProjectIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetPubSubProjectByTopProjectIdxKey asPublic(IInterNetSubProjectByTopProjectIdxKey src);

	/**
	 *	Allocate a NameIdx key over SubProject instances.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetSubProjectByNameIdxKey newByNameIdxKey();

	/**
	 *	Allocate a protected NameIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetProtSubProjectByNameIdxKey asProtected(IInterNetSubProjectByNameIdxKey src);

	/**
	 *	Allocate a public NameIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetPubSubProjectByNameIdxKey asPublic(IInterNetSubProjectByNameIdxKey src);

	/**
	 *	Allocate a SubProject interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetSubProject newRec();

	/**
	 *	Allocate a protected SubProject interface from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetProtSubProject asProtected(IInterNetSubProject src);

	/**
	 *	Allocate a public SubProject interface from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetPubSubProject asPublic(IInterNetSubProject src);

	/**
	 *	Allocate a SubProject history interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetSubProjectH newHRec();

	/**
	 *	Allocate a protected SubProject history interface implementation from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetProtSubProjectH asProtected(IInterNetSubProjectH src);

	/**
	 *	Allocate a public SubProject history interface implementation from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetPubSubProjectH asPublic(IInterNetSubProjectH src);

}
