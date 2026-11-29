// Description: Java 25 Object interface for BusModelPub PopTopDep.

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

package server.markhome.giai.v1_1.busmodel.busmodelpubobj;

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

public interface IBusModelPubPopTopDepObj
	extends IBusModelPubPopDepObj
{
	/**
	 *	Get the current edition of this PopTopDep instance as a IBusModelPubPopTopDepEditObj.
	 *
	 *	@return	The IBusModelPubPopTopDepEditObj edition of this instance.
	 */
	IBusModelPubPopTopDepEditObj getEditAsPopTopDep();

	/**
	 *	Get the IBusModelPubPopTopDepTableObj table cache which manages this instance.
	 *
	 *	@return	IBusModelPubPopTopDepTableObj table cache which manages this instance.
	 */
	IBusModelPubPopTopDepTableObj getPopTopDepTable();

	/**
	 *	Get the IBusModelPubPopTopDep instance which currently backs this instance.
	 *	<p>
	 *	This value <i>will</i> change for read-only instances, so you should
	 *	not hold on to the value as a reference anywhere outside the current call stack.
	 *
	 *	@return	IBusModelPubPopTopDep instance which currently backs this object.
	 */
	IBusModelPubPopTopDep getPopTopDepRec();

	/**
	 *	Get the required IBusModelPubRelationObj instance referenced by the ContRelation key.
	 *
	 *	@return	The required IBusModelPubRelationObj instance referenced by the ContRelation key.
	 */
	IBusModelPubRelationObj getRequiredContainerContRelation();

	/**
	 *	Get the required IBusModelPubRelationObj instance referenced by the ContRelation key.
	 *
	 *	@return	The required IBusModelPubRelationObj instance referenced by the ContRelation key.
	 */
	IBusModelPubRelationObj getRequiredContainerContRelation( boolean forceRead );

	/**
	 *	Get the array of optional IBusModelPubPopSubDep1Obj array of instances referenced by the PopDep key.
	 *
	 *	@return	The optional IBusModelPubPopSubDep1Obj[] array of instances referenced by the PopDep key.
	 */
	List<IBusModelPubPopSubDep1Obj> getOptionalComponentsPopDep();

	/**
	 *	Get the array of optional IBusModelPubPopSubDep1Obj array of instances referenced by the PopDep key.
	 *
	 *	@return	The optional IBusModelPubPopSubDep1Obj[] array of instances referenced by the PopDep key.
	 */
	List<IBusModelPubPopSubDep1Obj> getOptionalComponentsPopDep( boolean forceRead );

	/**
	 *	Get the required CFDbKeyHash256 attribute Id.
	 *
	 *	@return	The required CFDbKeyHash256 attribute Id.
	 */
	CFDbKeyHash256 getRequiredId();

	/**
	 *	Get the required CFDbKeyHash256 attribute ContRelationId.
	 *
	 *	@return	The required CFDbKeyHash256 attribute ContRelationId.
	 */
	CFDbKeyHash256 getRequiredContRelationId();

	/**
	 *	Get the required String attribute Name.
	 *
	 *	@return	The required String attribute Name.
	 */
	String getRequiredName();

}
