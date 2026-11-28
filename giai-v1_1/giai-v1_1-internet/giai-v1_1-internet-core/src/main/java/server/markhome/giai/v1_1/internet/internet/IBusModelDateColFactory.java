
// Description: Java JPA Factory interface for DateCol.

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
 *	IBusModelDateColFactory interface for DateCol
 */
public interface IBusModelDateColFactory extends IBusModelProtDateColFactory
{

	/**
	 *	Allocate a TableIdx key over DateCol instances.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelDateColByTableIdxKey newByTableIdxKey();

	/**
	 *	Allocate a protected TableIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelProtDateColByTableIdxKey asProtected(IBusModelDateColByTableIdxKey src);

	/**
	 *	Allocate a public TableIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubDateColByTableIdxKey asPublic(IBusModelDateColByTableIdxKey src);

	/**
	 *	Allocate a DateCol interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelDateCol newRec();

	/**
	 *	Allocate a protected DateCol interface from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelProtDateCol asProtected(IBusModelDateCol src);

	/**
	 *	Allocate a public DateCol interface from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubDateCol asPublic(IBusModelDateCol src);

	/**
	 *	Allocate a DateCol history interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelDateColH newHRec();

	/**
	 *	Allocate a protected DateCol history interface implementation from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelProtDateColH asProtected(IBusModelDateColH src);

	/**
	 *	Allocate a public DateCol history interface implementation from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubDateColH asPublic(IBusModelDateColH src);

}
