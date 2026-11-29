
// Description: Java Public Factory interface for Value.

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

package server.markhome.giai.v1_1.busmodel.busmodelpub;

import java.lang.reflect.*;
import java.net.*;
import java.rmi.*;
import java.sql.*;
import java.text.*;
import java.util.*;
import org.apache.commons.codec.binaryCFCore64;
import org.apache.commons.text.StringEscapeUtils;
import server.markhome.cf.*;
import server.markhome.giai.v1_1.secure.securepub.*;
import server.markhome.giai.v1_1.internet.internetpub.*;

/*
 *	IBusModelPubValueFactory public interface for Value
 */
public interface IBusModelPubValueFactory
{

	/**
	 *	Allocate a public primary history key for Value instances.
	 *
	 *	@return	The new instance.
	 */
	IBusModelPubValueHPKey newPubHPKey();

	/**
	 *	Allocate a public UNameIdx key over public Value instances.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubValueByUNameIdxKey newPubByUNameIdxKey();

	/**
	 *	Allocate a public ScopeIdx key over public Value instances.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubValueByScopeIdxKey newPubByScopeIdxKey();

	/**
	 *	Allocate a public DefSchemaIdx key over public Value instances.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubValueByDefSchemaIdxKey newPubByDefSchemaIdxKey();

	/**
	 *	Allocate a public PrevIdx key over public Value instances.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubValueByPrevIdxKey newPubByPrevIdxKey();

	/**
	 *	Allocate a public NextIdx key over public Value instances.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubValueByNextIdxKey newPubByNextIdxKey();

	/**
	 *	Allocate a public ContPrevIdx key over public Value instances.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubValueByContPrevIdxKey newPubByContPrevIdxKey();

	/**
	 *	Allocate a public ContNextIdx key over public Value instances.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubValueByContNextIdxKey newPubByContNextIdxKey();

	/**
	 *	Allocate a public Value interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubValue newPubRec();

	/**
	 *	Allocate a public Value history interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubValueH newPubHRec();

}
