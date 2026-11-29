
// Description: Java Protected Factory interface for ClearSubDep3.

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

package server.markhome.giai.v1_1.busmodel.busmodelprot;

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
import server.markhome.giai.v1_1.secure.securepub.*;
import server.markhome.giai.v1_1.internet.internetpub.*;
import server.markhome.giai.v1_1.busmodel.busmodelpub.*;
import server.markhome.giai.v1_1.secure.securepubobj.*;
import server.markhome.giai.v1_1.internet.internetpubobj.*;
import server.markhome.giai.v1_1.busmodel.busmodelpubobj.*;
import server.markhome.giai.v1_1.busmodel.busmodelprotobj.*;

/*
 *	IBusModelProtClearSubDep3Factory protected interface for ClearSubDep3
 */
public interface IBusModelProtClearSubDep3Factory extends IBusModelPubClearSubDep3Factory
{

	/**
	 *	Allocate a protected ClearSubDep2Idx key over protected ClearSubDep3 instances.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelProtClearSubDep3ByClearSubDep2IdxKey newProtByClearSubDep2IdxKey();

	/**
	 *	Allocate a public ClearSubDep2Idx key from a protected instance.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubClearSubDep3ByClearSubDep2IdxKey asPublic(IBusModelProtClearSubDep3ByClearSubDep2IdxKey src);

	/**
	 *	Allocate a protected UNameIdx key over protected ClearSubDep3 instances.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelProtClearSubDep3ByUNameIdxKey newProtByUNameIdxKey();

	/**
	 *	Allocate a public UNameIdx key from a protected instance.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubClearSubDep3ByUNameIdxKey asPublic(IBusModelProtClearSubDep3ByUNameIdxKey src);

	/**
	 *	Allocate a protected ClearSubDep3 interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelProtClearSubDep3 newProtRec();

	/**
	 *	Allocate a public ClearSubDep3 interface from a protected interface.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubClearSubDep3 asPublic(IBusModelProtClearSubDep3 src);

	/**
	 *	Allocate a protected ClearSubDep3 history interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelProtClearSubDep3H newProtHRec();

	/**
	 *	Allocate a public ClearSubDep3 history interface implementation from a protected interface.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubClearSubDep3H asPublic(IBusModelProtClearSubDep3H src);

}
