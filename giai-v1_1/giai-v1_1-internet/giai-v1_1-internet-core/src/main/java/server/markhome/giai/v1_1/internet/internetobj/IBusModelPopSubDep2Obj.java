// Description: Java 25 Object interface for BusModel PopSubDep2.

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

package server.markhome.giai.v1_1.internet.internetobj;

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
import server.markhome.giai.v1_1.busmodel.busmodelprot.*;
import server.markhome.giai.v1_1.busmodel.busmodel.*;
import server.markhome.giai.v1_1.secure.securepubobj.*;
import server.markhome.giai.v1_1.internet.internetpubobj.*;
import server.markhome.giai.v1_1.busmodel.busmodelpubobj.*;
import server.markhome.giai.v1_1.busmodel.busmodelprotobj.*;

public interface IBusModelPopSubDep2Obj
	extends IBusModelPopDepObj
{
	/**
	 *	Get the current edition of this PopSubDep2 instance as a IBusModelPopSubDep2EditObj.
	 *
	 *	@return	The IBusModelPopSubDep2EditObj edition of this instance.
	 */
	IBusModelPopSubDep2EditObj getEditAsPopSubDep2();

	/**
	 *	Get the IBusModelPopSubDep2TableObj table cache which manages this instance.
	 *
	 *	@return	IBusModelPopSubDep2TableObj table cache which manages this instance.
	 */
	IBusModelPopSubDep2TableObj getPopSubDep2Table();

	/**
	 *	Get the IBusModelPopSubDep2 instance which currently backs this instance.
	 *	<p>
	 *	This value <i>will</i> change for read-only instances, so you should
	 *	not hold on to the value as a reference anywhere outside the current call stack.
	 *
	 *	@return	IBusModelPopSubDep2 instance which currently backs this object.
	 */
	IBusModelPopSubDep2 getPopSubDep2Rec();

	/**
	 *	Get the required IBusModelPopSubDep1Obj instance referenced by the PopSubDep1 key.
	 *
	 *	@return	The required IBusModelPopSubDep1Obj instance referenced by the PopSubDep1 key.
	 */
	IBusModelPopSubDep1Obj getRequiredContainerPopSubDep1();

	/**
	 *	Get the required IBusModelPopSubDep1Obj instance referenced by the PopSubDep1 key.
	 *
	 *	@return	The required IBusModelPopSubDep1Obj instance referenced by the PopSubDep1 key.
	 */
	IBusModelPopSubDep1Obj getRequiredContainerPopSubDep1( boolean forceRead );

	/**
	 *	Get the array of optional IBusModelPopSubDep3Obj array of instances referenced by the PopDep key.
	 *
	 *	@return	The optional IBusModelPopSubDep3Obj[] array of instances referenced by the PopDep key.
	 */
	List<IBusModelPopSubDep3Obj> getOptionalComponentsPopDep();

	/**
	 *	Get the array of optional IBusModelPopSubDep3Obj array of instances referenced by the PopDep key.
	 *
	 *	@return	The optional IBusModelPopSubDep3Obj[] array of instances referenced by the PopDep key.
	 */
	List<IBusModelPopSubDep3Obj> getOptionalComponentsPopDep( boolean forceRead );

	/**
	 *	Get the required ICFKeyHash256 attribute Id.
	 *
	 *	@return	The required ICFKeyHash256 attribute Id.
	 */
	ICFKeyHash256 getRequiredId();

	/**
	 *	Get the required ICFKeyHash256 attribute PopSubDep1Id.
	 *
	 *	@return	The required ICFKeyHash256 attribute PopSubDep1Id.
	 */
	ICFKeyHash256 getRequiredPopSubDep1Id();

	/**
	 *	Get the required String attribute Name.
	 *
	 *	@return	The required String attribute Name.
	 */
	String getRequiredName();

}
