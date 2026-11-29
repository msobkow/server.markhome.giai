// Description: Java 25 Object interface for BusModelPub ClearTopDep.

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

public interface IBusModelPubClearTopDepObj
	extends IBusModelPubClearDepObj
{
	/**
	 *	Move this object up in the chain and refresh the cache.
	 *
	 *	@return	IBusModelPubClearTopDepObj the reference to the moved and refreshed instance.
	 */
	IBusModelPubClearTopDepObj moveUp();

	/**
	 *	Move this object down in the chain and refresh the cache.
	 *
	 *	@return	IBusModelPubClearTopDepObj the reference to the moved and refreshed instance.
	 */
	IBusModelPubClearTopDepObj moveDown();

	/**
	 *	Get the current edition of this ClearTopDep instance as a IBusModelPubClearTopDepEditObj.
	 *
	 *	@return	The IBusModelPubClearTopDepEditObj edition of this instance.
	 */
	IBusModelPubClearTopDepEditObj getEditAsClearTopDep();

	/**
	 *	Get the IBusModelPubClearTopDepTableObj table cache which manages this instance.
	 *
	 *	@return	IBusModelPubClearTopDepTableObj table cache which manages this instance.
	 */
	IBusModelPubClearTopDepTableObj getClearTopDepTable();

	/**
	 *	Get the IBusModelPubClearTopDep instance which currently backs this instance.
	 *	<p>
	 *	This value <i>will</i> change for read-only instances, so you should
	 *	not hold on to the value as a reference anywhere outside the current call stack.
	 *
	 *	@return	IBusModelPubClearTopDep instance which currently backs this object.
	 */
	IBusModelPubClearTopDep getClearTopDepRec();

	/**
	 *	Get the required IBusModelPubTableObj instance referenced by the Table key.
	 *
	 *	@return	The required IBusModelPubTableObj instance referenced by the Table key.
	 */
	IBusModelPubTableObj getRequiredContainerTable();

	/**
	 *	Get the required IBusModelPubTableObj instance referenced by the Table key.
	 *
	 *	@return	The required IBusModelPubTableObj instance referenced by the Table key.
	 */
	IBusModelPubTableObj getRequiredContainerTable( boolean forceRead );

	/**
	 *	Get the array of optional IBusModelPubClearSubDep1Obj array of instances referenced by the ClearDep key.
	 *
	 *	@return	The optional IBusModelPubClearSubDep1Obj[] array of instances referenced by the ClearDep key.
	 */
	List<IBusModelPubClearSubDep1Obj> getOptionalComponentsClearDep();

	/**
	 *	Get the array of optional IBusModelPubClearSubDep1Obj array of instances referenced by the ClearDep key.
	 *
	 *	@return	The optional IBusModelPubClearSubDep1Obj[] array of instances referenced by the ClearDep key.
	 */
	List<IBusModelPubClearSubDep1Obj> getOptionalComponentsClearDep( boolean forceRead );

	/**
	 *	Get the optional IBusModelPubClearTopDepObj instance referenced by the Prev key.
	 *
	 *	@return	The optional IBusModelPubClearTopDepObj instance referenced by the Prev key.
	 */
	IBusModelPubClearTopDepObj getOptionalLookupPrev();

	/**
	 *	Get the optional IBusModelPubClearTopDepObj instance referenced by the Prev key.
	 *
	 *	@return	The optional IBusModelPubClearTopDepObj instance referenced by the Prev key.
	 */
	IBusModelPubClearTopDepObj getOptionalLookupPrev( boolean forceRead );

	/**
	 *	Get the optional IBusModelPubClearTopDepObj instance referenced by the Next key.
	 *
	 *	@return	The optional IBusModelPubClearTopDepObj instance referenced by the Next key.
	 */
	IBusModelPubClearTopDepObj getOptionalLookupNext();

	/**
	 *	Get the optional IBusModelPubClearTopDepObj instance referenced by the Next key.
	 *
	 *	@return	The optional IBusModelPubClearTopDepObj instance referenced by the Next key.
	 */
	IBusModelPubClearTopDepObj getOptionalLookupNext( boolean forceRead );

	/**
	 *	Get the required CFDbKeyHash256 attribute Id.
	 *
	 *	@return	The required CFDbKeyHash256 attribute Id.
	 */
	CFDbKeyHash256 getRequiredId();

	/**
	 *	Get the required CFDbKeyHash256 attribute TableId.
	 *
	 *	@return	The required CFDbKeyHash256 attribute TableId.
	 */
	CFDbKeyHash256 getRequiredTableId();

	/**
	 *	Get the required String attribute Name.
	 *
	 *	@return	The required String attribute Name.
	 */
	String getRequiredName();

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
