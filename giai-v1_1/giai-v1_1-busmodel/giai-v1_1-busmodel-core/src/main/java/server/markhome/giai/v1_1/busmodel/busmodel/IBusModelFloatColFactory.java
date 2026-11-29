
// Description: Java JPA Factory interface for FloatCol.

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

package server.markhome.giai.v1_1.busmodel.busmodel;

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
 *	IBusModelFloatColFactory interface for FloatCol
 */
public interface IBusModelFloatColFactory extends IBusModelProtFloatColFactory
{

	/**
	 *	Allocate a TableIdx key over FloatCol instances.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelFloatColByTableIdxKey newByTableIdxKey();

	/**
	 *	Allocate a protected TableIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelProtFloatColByTableIdxKey asProtected(IBusModelFloatColByTableIdxKey src);

	/**
	 *	Allocate a public TableIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubFloatColByTableIdxKey asPublic(IBusModelFloatColByTableIdxKey src);

	/**
	 *	Allocate a FloatCol interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelFloatCol newRec();

	/**
	 *	Allocate a protected FloatCol interface from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelProtFloatCol asProtected(IBusModelFloatCol src);

	/**
	 *	Allocate a public FloatCol interface from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubFloatCol asPublic(IBusModelFloatCol src);

	/**
	 *	Allocate a FloatCol history interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelFloatColH newHRec();

	/**
	 *	Allocate a protected FloatCol history interface implementation from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelProtFloatColH asProtected(IBusModelFloatColH src);

	/**
	 *	Allocate a public FloatCol history interface implementation from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubFloatColH asPublic(IBusModelFloatColH src);

}
