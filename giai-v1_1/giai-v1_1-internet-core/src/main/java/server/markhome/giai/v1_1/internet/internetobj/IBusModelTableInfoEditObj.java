// Description: Java 25 Instance Edit Object interface for BusModel TableInfo.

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
import server.markhome.giai.v1_1.secure.securepub.*;
import server.markhome.giai.v1_1.secure.securepubobj.*;
import server.markhome.giai.v1_1.internet.internetpubobj.*;
import server.markhome.giai.v1_1.secure.securepubobj.*;

public interface IBusModelTableInfoEditObj
	extends IBusModelTableInfoObj, ISecureTableInfoEditObj, IInterNetTableInfoEditObj
{
	/*
	 *	create() may return a different instance than the
	 *	one used to invoke the operation.  All future references
	 *	should be to the returned instance, not the original
	 *	invoker.  You should lose all references to the original
	 *	invoker.
	 *
	 *	@return The created instance.
	 */
	ISecureTableInfoObj create();

	/*
	 *	Update the instance.
	 */
	SecureTableInfoEditObj update();

	/**
	 *	Get the ISecureTableInfoObj instance referenced by the SuperRef key.
	 *
	 *	@return	The ISecureTableInfoObj instance referenced by the SuperRef key.
	 */
	ISecureTableInfoObj getOptionalParentSuperRef();

	/**
	 *	Get the optional ISecureTableInfoObj instance referenced by the SuperRef key.
	 *
	 *	@return	The optional ISecureTableInfoObj instance referenced by the SuperRef key.
	 */
	ISecureTableInfoObj getOptionalParentSuperRef( boolean forceRead );

	/**
	 *	Set the ISecureTableInfoObj instance referenced by the SuperRef key.
	 *
	 *	@param	value	the ISecureTableInfoObj instance to be referenced by the SuperRef key.
	 */
	void setOptionalParentSuperRef( ISecureTableInfoObj value );

	/**
	 *	Get a list ISecureTableInfoObj instances referenced by the SubRefs key.
	 *
	 *	@return	The (potentially empty) list of ISecureTableInfoObj instances referenced by the SubRefs key.
	 */
	List<ISecureTableInfoObj> getOptionalChildrenSubRefs();

	public void copyRecToOrig();
	public void copyOrigToRec();

}
