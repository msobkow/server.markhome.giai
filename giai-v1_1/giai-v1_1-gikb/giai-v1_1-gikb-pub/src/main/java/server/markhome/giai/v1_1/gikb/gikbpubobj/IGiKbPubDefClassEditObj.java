// Description: Java 25 Public Instance Edit Object interface for GiKb DefClass.

/*
 *	server.markhome.giai.GiKb
 *
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow
 *	
 *	Guided Intelligence Architecture Implementation 1.1 Fractal GiKb
 *	
 *	Copyright 2016-2027 Mark Stephen Sobkow
 *	
 *	This file is part of the Guided Intelligence Architecture Implementation 1.1 Fractal GiKb.
 *	
 *	Guided Intelligence Architecture Implementation Fractal GiKb is available under dual commercial
 *	license from Mark Stephen Sobkow, or under the terms of the GNU General Public License, Version 3
 *	or later with classpath exception.
 *	
 *	Yorkton Code Fractal GiKb is free software: you can redistribute it and/or
 *	modify it under the terms of the GNU General Public License as published by the Free
 *	Software Foundation, either version 3 of the License, or (at your option) any later version.
 *	
 *	Guided Intelligence Architecture Implementation Fractal GiKb is distributed in the hope that it will be useful,
 *	but WITHOUT ANY WARRANTY; without even the implied warranty of MERCHANTABILITY or FITNESS FOR A
 *	PARTICULAR PURPOSE express or implied unless required by Canadian Software Standards or
 *	International Law and Treaties.
 *	
 *	You should have received a copy of the GNU General Public License along with
 *	Guided Intelligence Architecture Implementation Fractal GiKb.  If not, see https://www.gnu.org/licenses/.
 *	
 *	If you wish to modify and use this code without publishing your changes,
 *	or integrate it with proprietary code, please contact Mark Stephen Sobkow
 *	for a commercial license at mark.sobkow@gmail.com
 */

package server.markhome.giai.v1_1.gikb.gikbpubobj;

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

import server.markhome.giai.v1_1.gikb.gikbpub.*;

public interface IGiKbPubDefClassEditObj
	extends IGiKbPubDefClassObj
{
	/*
	 *	Get the original for this edition as the base type for the class hierarchy.
	 *
	 *	@return The original, non-modifiable instance as a base IGiKbPubDefClassObj.
	 */
	IGiKbPubDefClassObj getOrig();

	/*
	 *	Get the original for this edition cast as the specified type.
	 *
	 *	@return The original, non-modifiable instance cast to a IGiKbPubDefClassObj.
	 */
	IGiKbPubDefClassObj getOrigAsDefClass();

	/*
	 *	create() may return a different instance than the
	 *	one used to invoke the operation.  All future references
	 *	should be to the returned instance, not the original
	 *	invoker.  You should lose all references to the original
	 *	invoker.
	 *
	 *	@return The created instance.
	 */
	IGiKbPubDefClassObj create();

	/*
	 *	Update the instance.
	 */
	IGiKbPubDefClassEditObj update();

	/*
	 *	Delete the instance.
	 */
	IGiKbPubDefClassEditObj deleteInstance();

	/**
	 *	Get the IGiKbPubDefClassObj instance referenced by the BaseDefClass key.
	 *
	 *	@return	The IGiKbPubDefClassObj instance referenced by the BaseDefClass key.
	 */
	IGiKbPubDefClassObj getOptionalParentBaseDefClass();

	/**
	 *	Get the optional IGiKbPubDefClassObj instance referenced by the BaseDefClass key.
	 *
	 *	@return	The optional IGiKbPubDefClassObj instance referenced by the BaseDefClass key.
	 */
	IGiKbPubDefClassObj getOptionalParentBaseDefClass( boolean forceRead );

	/**
	 *	Set the IGiKbPubDefClassObj instance referenced by the BaseDefClass key.
	 *
	 *	@param	value	the IGiKbPubDefClassObj instance to be referenced by the BaseDefClass key.
	 */
	void setOptionalParentBaseDefClass( IGiKbPubDefClassObj value );

	/**
	 *	Get the required short attribute Id.
	 *
	 *	@return	The required short attribute Id.
	 */
	short getRequiredId();

	/**
	 *	Set the required short attribute Id.
	 *
	 *	@param value The required short attribute Id value to be applied.
	 */
	void setRequiredId(short value);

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
	 *	Get the optional Short attribute BaseId.
	 *
	 *	@return	The optional Short attribute BaseId.
	 */
	Short getOptionalBaseId();

	public void copyRecToOrig();
	public void copyOrigToRec();

}
