// Description: Java 25 Object interface for BusModelPub PopSubDep1.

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

package server.markhome.giai.v1_1.internet.internetpubobj;

import java.math.*;
import java.sql.*;
import java.text.*;
import java.time.*;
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

public interface IBusModelPubPopSubDep1Obj
	extends IBusModelPubPopDepObj
{
	/**
	 *	Get the current edition of this PopSubDep1 instance as a IBusModelPubPopSubDep1EditObj.
	 *
	 *	@return	The IBusModelPubPopSubDep1EditObj edition of this instance.
	 */
	IBusModelPubPopSubDep1EditObj getEditAsPopSubDep1();

	/**
	 *	Get the IBusModelPubPopSubDep1TableObj table cache which manages this instance.
	 *
	 *	@return	IBusModelPubPopSubDep1TableObj table cache which manages this instance.
	 */
	IBusModelPubPopSubDep1TableObj getPopSubDep1Table();

	/**
	 *	Get the IBusModelPubPopSubDep1 instance which currently backs this instance.
	 *	<p>
	 *	This value <i>will</i> change for read-only instances, so you should
	 *	not hold on to the value as a reference anywhere outside the current call stack.
	 *
	 *	@return	IBusModelPubPopSubDep1 instance which currently backs this object.
	 */
	IBusModelPubPopSubDep1 getPopSubDep1Rec();

	/**
	 *	Get the required IBusModelPubPopTopDepObj instance referenced by the ContPopTopDep key.
	 *
	 *	@return	The required IBusModelPubPopTopDepObj instance referenced by the ContPopTopDep key.
	 */
	IBusModelPubPopTopDepObj getRequiredContainerContPopTopDep();

	/**
	 *	Get the required IBusModelPubPopTopDepObj instance referenced by the ContPopTopDep key.
	 *
	 *	@return	The required IBusModelPubPopTopDepObj instance referenced by the ContPopTopDep key.
	 */
	IBusModelPubPopTopDepObj getRequiredContainerContPopTopDep( boolean forceRead );

	/**
	 *	Get the array of optional IBusModelPubPopSubDep2Obj array of instances referenced by the PopDep key.
	 *
	 *	@return	The optional IBusModelPubPopSubDep2Obj[] array of instances referenced by the PopDep key.
	 */
	List<IBusModelPubPopSubDep2Obj> getOptionalComponentsPopDep();

	/**
	 *	Get the array of optional IBusModelPubPopSubDep2Obj array of instances referenced by the PopDep key.
	 *
	 *	@return	The optional IBusModelPubPopSubDep2Obj[] array of instances referenced by the PopDep key.
	 */
	List<IBusModelPubPopSubDep2Obj> getOptionalComponentsPopDep( boolean forceRead );

	/**
	 *	Get the required CFDbKeyHash256 attribute Id.
	 *
	 *	@return	The required CFDbKeyHash256 attribute Id.
	 */
	CFDbKeyHash256 getRequiredId();

	/**
	 *	Get the required CFDbKeyHash256 attribute PopTopDepId.
	 *
	 *	@return	The required CFDbKeyHash256 attribute PopTopDepId.
	 */
	CFDbKeyHash256 getRequiredPopTopDepId();

	/**
	 *	Get the required String attribute Name.
	 *
	 *	@return	The required String attribute Name.
	 */
	String getRequiredName();

}
