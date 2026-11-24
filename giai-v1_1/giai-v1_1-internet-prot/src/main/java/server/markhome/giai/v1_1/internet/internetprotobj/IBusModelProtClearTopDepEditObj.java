// Description: Java 25 Protected Instance Edit Object interface for BusModel ClearTopDep.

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

package server.markhome.giai.v1_1.internet.internetprotobj;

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
import server.markhome.giai.v1_1.secure.securepubobj.*;
import server.markhome.giai.v1_1.internet.internetpubobj.*;
import server.markhome.giai.v1_1.busmodel.busmodelpubobj.*;

public interface IBusModelProtClearTopDepEditObj
	extends IBusModelProtClearTopDepObj, IBusModelProtClearDepEditObj
{
	/*
	 *	Get the original for this edition cast as the specified type.
	 *
	 *	@return The original, non-modifiable instance cast to a IBusModelProtClearTopDepObj.
	 */
	IBusModelProtClearTopDepObj getOrigAsClearTopDep();

	/**
	 *	Get the IBusModelProtTableObj instance referenced by the Table key.
	 *
	 *	@return	The IBusModelProtTableObj instance referenced by the Table key.
	 */
	IBusModelProtTableObj getRequiredContainerTable();

	/**
	 *	Get the required IBusModelProtTableObj instance referenced by the Table key.
	 *
	 *	@return	The required IBusModelProtTableObj instance referenced by the Table key.
	 */
	IBusModelProtTableObj getRequiredContainerTable( boolean forceRead );

	/**
	 *	Set the IBusModelProtTableObj instance referenced by the Table key.
	 *
	 *	@param	value	the IBusModelProtTableObj instance to be referenced by the Table key.
	 */
	void setRequiredContainerTable( IBusModelProtTableObj value );

	/**
	 *	Get a list IBusModelProtClearSubDep1Obj instances referenced by the ClearDep key.
	 *
	 *	@return	The (potentially empty) list of IBusModelProtClearSubDep1Obj instances referenced by the ClearDep key.
	 */
	List<IBusModelProtClearSubDep1Obj> getOptionalComponentsClearDep();

	/**
	 *	Get the IBusModelProtClearTopDepObj instance referenced by the Prev key.
	 *
	 *	@return	The IBusModelProtClearTopDepObj instance referenced by the Prev key.
	 */
	IBusModelProtClearTopDepObj getOptionalLookupPrev();

	/**
	 *	Get the optional IBusModelProtClearTopDepObj instance referenced by the Prev key.
	 *
	 *	@return	The optional IBusModelProtClearTopDepObj instance referenced by the Prev key.
	 */
	IBusModelProtClearTopDepObj getOptionalLookupPrev( boolean forceRead );

	/**
	 *	Set the IBusModelProtClearTopDepObj instance referenced by the Prev key.
	 *
	 *	@param	value	the IBusModelProtClearTopDepObj instance to be referenced by the Prev key.
	 */
	void setOptionalLookupPrev( IBusModelProtClearTopDepObj value );

	/**
	 *	Get the IBusModelProtClearTopDepObj instance referenced by the Next key.
	 *
	 *	@return	The IBusModelProtClearTopDepObj instance referenced by the Next key.
	 */
	IBusModelProtClearTopDepObj getOptionalLookupNext();

	/**
	 *	Get the optional IBusModelProtClearTopDepObj instance referenced by the Next key.
	 *
	 *	@return	The optional IBusModelProtClearTopDepObj instance referenced by the Next key.
	 */
	IBusModelProtClearTopDepObj getOptionalLookupNext( boolean forceRead );

	/**
	 *	Set the IBusModelProtClearTopDepObj instance referenced by the Next key.
	 *
	 *	@param	value	the IBusModelProtClearTopDepObj instance to be referenced by the Next key.
	 */
	void setOptionalLookupNext( IBusModelProtClearTopDepObj value );

	/**
	 *	Get the required ICFKeyHash256 attribute TableId.
	 *
	 *	@return	The required ICFKeyHash256 attribute TableId.
	 */
	ICFKeyHash256 getRequiredTableId();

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

	/**
	 *	Get the optional CFDbKeyHash256 attribute PrevId.
	 *
	 *	@return	The optional CFDbKeyHash256 attribute PrevId.
	 */
	CFDbKeyHash256 getOptionalPrevId();

	/**
	 *	Get the optional CFDbKeyHash256 attribute NextId.
	 *
	 *	@return	The optional CFDbKeyHash256 attribute NextId.
	 */
	CFDbKeyHash256 getOptionalNextId();

}
