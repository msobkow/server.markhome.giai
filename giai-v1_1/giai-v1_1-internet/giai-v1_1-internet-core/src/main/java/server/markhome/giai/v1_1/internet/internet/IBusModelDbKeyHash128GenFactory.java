
// Description: Java JPA Factory interface for DbKeyHash128Gen.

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

import server.markhome.giai.v1_1.busmodel.busmodelprotobj.*;

/*
 *	IBusModelDbKeyHash128GenFactory interface for DbKeyHash128Gen
 */
public interface IBusModelDbKeyHash128GenFactory extends IBusModelProtDbKeyHash128GenFactory
{

	/**
	 *	Allocate a DbKeyHash128Gen interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelDbKeyHash128Gen newRec();

	/**
	 *	Allocate a protected DbKeyHash128Gen interface from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelProtDbKeyHash128Gen asProtected(IBusModelDbKeyHash128Gen src);

	/**
	 *	Allocate a public DbKeyHash128Gen interface from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubDbKeyHash128Gen asPublic(IBusModelDbKeyHash128Gen src);

	/**
	 *	Allocate a DbKeyHash128Gen history interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelDbKeyHash128GenH newHRec();

	/**
	 *	Allocate a protected DbKeyHash128Gen history interface implementation from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelProtDbKeyHash128GenH asProtected(IBusModelDbKeyHash128GenH src);

	/**
	 *	Allocate a public DbKeyHash128Gen history interface implementation from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubDbKeyHash128GenH asPublic(IBusModelDbKeyHash128GenH src);

}
