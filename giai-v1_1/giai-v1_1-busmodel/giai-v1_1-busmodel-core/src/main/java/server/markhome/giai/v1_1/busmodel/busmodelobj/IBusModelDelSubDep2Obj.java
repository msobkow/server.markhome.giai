// Description: Java 25 Object interface for BusModel DelSubDep2.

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

package server.markhome.giai.v1_1.busmodel.busmodelobj;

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

public interface IBusModelDelSubDep2Obj
	extends IBusModelDelDepObj
{
	/**
	 *	Get the current edition of this DelSubDep2 instance as a IBusModelDelSubDep2EditObj.
	 *
	 *	@return	The IBusModelDelSubDep2EditObj edition of this instance.
	 */
	IBusModelDelSubDep2EditObj getEditAsDelSubDep2();

	/**
	 *	Get the IBusModelDelSubDep2TableObj table cache which manages this instance.
	 *
	 *	@return	IBusModelDelSubDep2TableObj table cache which manages this instance.
	 */
	IBusModelDelSubDep2TableObj getDelSubDep2Table();

	/**
	 *	Get the IBusModelDelSubDep2 instance which currently backs this instance.
	 *	<p>
	 *	This value <i>will</i> change for read-only instances, so you should
	 *	not hold on to the value as a reference anywhere outside the current call stack.
	 *
	 *	@return	IBusModelDelSubDep2 instance which currently backs this object.
	 */
	IBusModelDelSubDep2 getDelSubDep2Rec();

	/**
	 *	Get the required IBusModelDelSubDep1Obj instance referenced by the DelSubDep1 key.
	 *
	 *	@return	The required IBusModelDelSubDep1Obj instance referenced by the DelSubDep1 key.
	 */
	IBusModelDelSubDep1Obj getRequiredContainerDelSubDep1();

	/**
	 *	Get the required IBusModelDelSubDep1Obj instance referenced by the DelSubDep1 key.
	 *
	 *	@return	The required IBusModelDelSubDep1Obj instance referenced by the DelSubDep1 key.
	 */
	IBusModelDelSubDep1Obj getRequiredContainerDelSubDep1( boolean forceRead );

	/**
	 *	Get the array of optional IBusModelDelSubDep3Obj array of instances referenced by the DelDep key.
	 *
	 *	@return	The optional IBusModelDelSubDep3Obj[] array of instances referenced by the DelDep key.
	 */
	List<IBusModelDelSubDep3Obj> getOptionalComponentsDelDep();

	/**
	 *	Get the array of optional IBusModelDelSubDep3Obj array of instances referenced by the DelDep key.
	 *
	 *	@return	The optional IBusModelDelSubDep3Obj[] array of instances referenced by the DelDep key.
	 */
	List<IBusModelDelSubDep3Obj> getOptionalComponentsDelDep( boolean forceRead );

	/**
	 *	Get the required ICFKeyHash256 attribute Id.
	 *
	 *	@return	The required ICFKeyHash256 attribute Id.
	 */
	ICFKeyHash256 getRequiredId();

	/**
	 *	Get the required ICFKeyHash256 attribute DelSubDep1Id.
	 *
	 *	@return	The required ICFKeyHash256 attribute DelSubDep1Id.
	 */
	ICFKeyHash256 getRequiredDelSubDep1Id();

	/**
	 *	Get the required String attribute Name.
	 *
	 *	@return	The required String attribute Name.
	 */
	String getRequiredName();

}
