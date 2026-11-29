// Description: Java 25 Instance Edit Object interface for BusModel ClearTopDep.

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

public interface IBusModelClearTopDepEditObj
	extends IBusModelClearTopDepObj, IBusModelClearDepEditObj
{
	/*
	 *	Get the original for this edition cast as the specified type.
	 *
	 *	@return The original, non-modifiable instance cast to a IBusModelClearTopDepObj.
	 */
	IBusModelClearTopDepObj getOrigAsClearTopDep();

	/**
	 *	Get the IBusModelTableObj instance referenced by the Table key.
	 *
	 *	@return	The IBusModelTableObj instance referenced by the Table key.
	 */
	IBusModelTableObj getRequiredContainerTable();

	/**
	 *	Get the required IBusModelTableObj instance referenced by the Table key.
	 *
	 *	@return	The required IBusModelTableObj instance referenced by the Table key.
	 */
	IBusModelTableObj getRequiredContainerTable( boolean forceRead );

	/**
	 *	Set the IBusModelTableObj instance referenced by the Table key.
	 *
	 *	@param	value	the IBusModelTableObj instance to be referenced by the Table key.
	 */
	void setRequiredContainerTable( IBusModelTableObj value );

	/**
	 *	Get a list IBusModelClearSubDep1Obj instances referenced by the ClearDep key.
	 *
	 *	@return	The (potentially empty) list of IBusModelClearSubDep1Obj instances referenced by the ClearDep key.
	 */
	List<IBusModelClearSubDep1Obj> getOptionalComponentsClearDep();

	/**
	 *	Get the IBusModelClearTopDepObj instance referenced by the Prev key.
	 *
	 *	@return	The IBusModelClearTopDepObj instance referenced by the Prev key.
	 */
	IBusModelClearTopDepObj getOptionalLookupPrev();

	/**
	 *	Get the optional IBusModelClearTopDepObj instance referenced by the Prev key.
	 *
	 *	@return	The optional IBusModelClearTopDepObj instance referenced by the Prev key.
	 */
	IBusModelClearTopDepObj getOptionalLookupPrev( boolean forceRead );

	/**
	 *	Set the IBusModelClearTopDepObj instance referenced by the Prev key.
	 *
	 *	@param	value	the IBusModelClearTopDepObj instance to be referenced by the Prev key.
	 */
	void setOptionalLookupPrev( IBusModelClearTopDepObj value );

	/**
	 *	Get the IBusModelClearTopDepObj instance referenced by the Next key.
	 *
	 *	@return	The IBusModelClearTopDepObj instance referenced by the Next key.
	 */
	IBusModelClearTopDepObj getOptionalLookupNext();

	/**
	 *	Get the optional IBusModelClearTopDepObj instance referenced by the Next key.
	 *
	 *	@return	The optional IBusModelClearTopDepObj instance referenced by the Next key.
	 */
	IBusModelClearTopDepObj getOptionalLookupNext( boolean forceRead );

	/**
	 *	Set the IBusModelClearTopDepObj instance referenced by the Next key.
	 *
	 *	@param	value	the IBusModelClearTopDepObj instance to be referenced by the Next key.
	 */
	void setOptionalLookupNext( IBusModelClearTopDepObj value );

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
	 *	Get the optional ICFKeyHash256 attribute PrevId.
	 *
	 *	@return	The optional ICFKeyHash256 attribute PrevId.
	 */
	ICFKeyHash256 getOptionalPrevId();

	/**
	 *	Get the optional ICFKeyHash256 attribute NextId.
	 *
	 *	@return	The optional ICFKeyHash256 attribute NextId.
	 */
	ICFKeyHash256 getOptionalNextId();

}
