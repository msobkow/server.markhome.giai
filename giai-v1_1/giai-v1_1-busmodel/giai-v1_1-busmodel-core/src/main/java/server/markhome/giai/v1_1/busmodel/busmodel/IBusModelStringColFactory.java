
// Description: Java JPA Factory interface for StringCol.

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
 *	IBusModelStringColFactory interface for StringCol
 */
public interface IBusModelStringColFactory extends IBusModelProtStringColFactory
{

	/**
	 *	Allocate a TableIdx key over StringCol instances.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelStringColByTableIdxKey newByTableIdxKey();

	/**
	 *	Allocate a protected TableIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelProtStringColByTableIdxKey asProtected(IBusModelStringColByTableIdxKey src);

	/**
	 *	Allocate a public TableIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubStringColByTableIdxKey asPublic(IBusModelStringColByTableIdxKey src);

	/**
	 *	Allocate a StringCol interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelStringCol newRec();

	/**
	 *	Allocate a protected StringCol interface from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelProtStringCol asProtected(IBusModelStringCol src);

	/**
	 *	Allocate a public StringCol interface from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubStringCol asPublic(IBusModelStringCol src);

	/**
	 *	Allocate a StringCol history interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelStringColH newHRec();

	/**
	 *	Allocate a protected StringCol history interface implementation from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelProtStringColH asProtected(IBusModelStringColH src);

	/**
	 *	Allocate a public StringCol history interface implementation from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubStringColH asPublic(IBusModelStringColH src);

}
