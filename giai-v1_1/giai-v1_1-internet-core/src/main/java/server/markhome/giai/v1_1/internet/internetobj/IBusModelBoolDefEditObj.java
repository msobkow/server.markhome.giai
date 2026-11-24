// Description: Java 25 Instance Edit Object interface for BusModel BoolDef.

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

public interface IBusModelBoolDefEditObj
	extends IBusModelBoolDefObj, IBusModelAtomEditObj
{
	/*
	 *	Get the original for this edition cast as the specified type.
	 *
	 *	@return The original, non-modifiable instance cast to a IBusModelBoolDefObj.
	 */
	IBusModelBoolDefObj getOrigAsBoolDef();

	/**
	 *	Get the optional Boolean attribute InitValue.
	 *
	 *	@return	The optional Boolean attribute InitValue.
	 */
	Boolean getOptionalInitValue();

	/**
	 *	Set the optional Boolean attribute InitValue.
	 *
	 *	@param value The optional Boolean attribute InitValue value to be applied.
	 */
	void setOptionalInitValue(Boolean value);

	/**
	 *	Get the optional String attribute FalseString.
	 *
	 *	@return	The optional String attribute FalseString.
	 */
	String getOptionalFalseString();

	/**
	 *	Set the optional String attribute FalseString.
	 *
	 *	@param value The optional String attribute FalseString value to be applied.
	 */
	void setOptionalFalseString(String value);

	/**
	 *	Get the optional String attribute TrueString.
	 *
	 *	@return	The optional String attribute TrueString.
	 */
	String getOptionalTrueString();

	/**
	 *	Set the optional String attribute TrueString.
	 *
	 *	@param value The optional String attribute TrueString value to be applied.
	 */
	void setOptionalTrueString(String value);

	/**
	 *	Get the optional String attribute NullString.
	 *
	 *	@return	The optional String attribute NullString.
	 */
	String getOptionalNullString();

	/**
	 *	Set the optional String attribute NullString.
	 *
	 *	@param value The optional String attribute NullString value to be applied.
	 */
	void setOptionalNullString(String value);

}
