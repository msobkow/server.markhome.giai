
// Description: Java Protected Factory interface for DelTopDep.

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

package server.markhome.giai.v1_1.internet.internetprot;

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
 *	IBusModelProtDelTopDepFactory protected interface for DelTopDep
 */
public interface IBusModelProtDelTopDepFactory extends IBusModelPubDelTopDepFactory
{

	/**
	 *	Allocate a protected DelTopDepTblIdx key over protected DelTopDep instances.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelProtDelTopDepByDelTopDepTblIdxKey newProtByDelTopDepTblIdxKey();

	/**
	 *	Allocate a public DelTopDepTblIdx key from a protected instance.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubDelTopDepByDelTopDepTblIdxKey asPublic(IBusModelProtDelTopDepByDelTopDepTblIdxKey src);

	/**
	 *	Allocate a protected UNameIdx key over protected DelTopDep instances.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelProtDelTopDepByUNameIdxKey newProtByUNameIdxKey();

	/**
	 *	Allocate a public UNameIdx key from a protected instance.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubDelTopDepByUNameIdxKey asPublic(IBusModelProtDelTopDepByUNameIdxKey src);

	/**
	 *	Allocate a protected PrevIdx key over protected DelTopDep instances.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelProtDelTopDepByPrevIdxKey newProtByPrevIdxKey();

	/**
	 *	Allocate a public PrevIdx key from a protected instance.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubDelTopDepByPrevIdxKey asPublic(IBusModelProtDelTopDepByPrevIdxKey src);

	/**
	 *	Allocate a protected NextIdx key over protected DelTopDep instances.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelProtDelTopDepByNextIdxKey newProtByNextIdxKey();

	/**
	 *	Allocate a public NextIdx key from a protected instance.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubDelTopDepByNextIdxKey asPublic(IBusModelProtDelTopDepByNextIdxKey src);

	/**
	 *	Allocate a protected DelTopDep interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelProtDelTopDep newProtRec();

	/**
	 *	Allocate a public DelTopDep interface from a protected interface.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubDelTopDep asPublic(IBusModelProtDelTopDep src);

	/**
	 *	Allocate a protected DelTopDep history interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelProtDelTopDepH newProtHRec();

	/**
	 *	Allocate a public DelTopDep history interface implementation from a protected interface.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubDelTopDepH asPublic(IBusModelProtDelTopDepH src);

}
