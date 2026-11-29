// Description: Java 25 Instance Edit Object interface for BusModel ClearSubDep2.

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
import org.apache.commons.text.StringEscapeUtils;
import server.markhome.giai.v1_1.secure.securepub.*;
import server.markhome.giai.v1_1.internet.internetpub.*;
import server.markhome.giai.v1_1.busmodel.busmodelpub.*;
import server.markhome.giai.v1_1.busmodel.busmodelprot.*;
import server.markhome.giai.v1_1.busmodel.busmodel.*;
import server.markhome.giai.v1_1.secure.securepubobj.*;
import server.markhome.giai.v1_1.internet.internetpubobj.*;
import server.markhome.giai.v1_1.busmodel.busmodelpubobj.*;
import server.markhome.giai.v1_1.busmodel.busmodelprotobj.*;

public interface IBusModelClearSubDep2EditObj
	extends IBusModelClearSubDep2Obj, IBusModelClearDepEditObj
{
	/*
	 *	Get the original for this edition cast as the specified type.
	 *
	 *	@return The original, non-modifiable instance cast to a IBusModelClearSubDep2Obj.
	 */
	IBusModelClearSubDep2Obj getOrigAsClearSubDep2();

	/**
	 *	Get the IBusModelClearSubDep1Obj instance referenced by the ClearSubDep1 key.
	 *
	 *	@return	The IBusModelClearSubDep1Obj instance referenced by the ClearSubDep1 key.
	 */
	IBusModelClearSubDep1Obj getRequiredContainerClearSubDep1();

	/**
	 *	Get the required IBusModelClearSubDep1Obj instance referenced by the ClearSubDep1 key.
	 *
	 *	@return	The required IBusModelClearSubDep1Obj instance referenced by the ClearSubDep1 key.
	 */
	IBusModelClearSubDep1Obj getRequiredContainerClearSubDep1( boolean forceRead );

	/**
	 *	Set the IBusModelClearSubDep1Obj instance referenced by the ClearSubDep1 key.
	 *
	 *	@param	value	the IBusModelClearSubDep1Obj instance to be referenced by the ClearSubDep1 key.
	 */
	void setRequiredContainerClearSubDep1( IBusModelClearSubDep1Obj value );

	/**
	 *	Get a list IBusModelClearSubDep3Obj instances referenced by the ClearDep key.
	 *
	 *	@return	The (potentially empty) list of IBusModelClearSubDep3Obj instances referenced by the ClearDep key.
	 */
	List<IBusModelClearSubDep3Obj> getOptionalComponentsClearDep();

	/**
	 *	Get the required ICFKeyHash256 attribute ClearSubDep1Id.
	 *
	 *	@return	The required ICFKeyHash256 attribute ClearSubDep1Id.
	 */
	ICFKeyHash256 getRequiredClearSubDep1Id();

	/**
	 *	Get the required String attribute Name.
	 *
	 *	@return	The required String attribute Name.
	 */
	String getRequiredName();

	/**
	 *	Set the required String attribute Name.
	 *
	 *	@param value The required String attribute Name value to be applied.
	 */
	void setRequiredName(String value);

}
