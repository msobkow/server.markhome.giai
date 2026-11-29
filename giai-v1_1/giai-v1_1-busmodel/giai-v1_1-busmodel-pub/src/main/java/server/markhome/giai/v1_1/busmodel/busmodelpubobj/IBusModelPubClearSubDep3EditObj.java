// Description: Java 25 Public Instance Edit Object interface for BusModel ClearSubDep3.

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
import org.apache.commons.text.StringEscapeUtils;

import server.markhome.giai.v1_1.secure.securepub.*;
import server.markhome.giai.v1_1.internet.internetpub.*;
import server.markhome.giai.v1_1.busmodel.busmodelpub.*;
import server.markhome.giai.v1_1.secure.securepubobj.*;
import server.markhome.giai.v1_1.internet.internetpubobj.*;

public interface IBusModelPubClearSubDep3EditObj
	extends IBusModelPubClearSubDep3Obj, IBusModelPubClearDepEditObj
{
	/*
	 *	Get the original for this edition cast as the specified type.
	 *
	 *	@return The original, non-modifiable instance cast to a IBusModelPubClearSubDep3Obj.
	 */
	IBusModelPubClearSubDep3Obj getOrigAsClearSubDep3();

	/**
	 *	Get the IBusModelPubClearSubDep2Obj instance referenced by the ClearSubDep2 key.
	 *
	 *	@return	The IBusModelPubClearSubDep2Obj instance referenced by the ClearSubDep2 key.
	 */
	IBusModelPubClearSubDep2Obj getRequiredContainerClearSubDep2();

	/**
	 *	Get the required IBusModelPubClearSubDep2Obj instance referenced by the ClearSubDep2 key.
	 *
	 *	@return	The required IBusModelPubClearSubDep2Obj instance referenced by the ClearSubDep2 key.
	 */
	IBusModelPubClearSubDep2Obj getRequiredContainerClearSubDep2( boolean forceRead );

	/**
	 *	Set the IBusModelPubClearSubDep2Obj instance referenced by the ClearSubDep2 key.
	 *
	 *	@param	value	the IBusModelPubClearSubDep2Obj instance to be referenced by the ClearSubDep2 key.
	 */
	void setRequiredContainerClearSubDep2( IBusModelPubClearSubDep2Obj value );

	/**
	 *	Get the required CFDbKeyHash256 attribute ClearSubDep2Id.
	 *
	 *	@return	The required CFDbKeyHash256 attribute ClearSubDep2Id.
	 */
	CFDbKeyHash256 getRequiredClearSubDep2Id();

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
