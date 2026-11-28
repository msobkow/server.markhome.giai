
// Description: Java Public Factory interface for Table.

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

package server.markhome.giai.v1_1.internet.internetpub;

import java.lang.reflect.*;
import java.net.*;
import java.rmi.*;
import java.sql.*;
import java.text.*;
import java.util.*;
import org.apache.commons.codec.binaryCFCore64;
import org.apache.commons.text.StringEscapeUtils;
import server.markhome.cf.*;
import server.markhome.giai.v1_1.secure.securepub.*;
import server.markhome.giai.v1_1.internet.internetpub.*;

/*
 *	IBusModelPubTableFactory public interface for Table
 */
public interface IBusModelPubTableFactory
{

	/**
	 *	Allocate a public SchemaDefIdx key over public Table instances.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubTableBySchemaDefIdxKey newPubBySchemaDefIdxKey();

	/**
	 *	Allocate a public CodeVisIdx key over public Table instances.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubTableByCodeVisIdxKey newPubByCodeVisIdxKey();

	/**
	 *	Allocate a public SchemaCodeVisIdx key over public Table instances.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubTableBySchemaCodeVisIdxKey newPubBySchemaCodeVisIdxKey();

	/**
	 *	Allocate a public DefSchemaIdx key over public Table instances.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubTableByDefSchemaIdxKey newPubByDefSchemaIdxKey();

	/**
	 *	Allocate a public UNameIdx key over public Table instances.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubTableByUNameIdxKey newPubByUNameIdxKey();

	/**
	 *	Allocate a public SchemaCdIdx key over public Table instances.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubTableBySchemaCdIdxKey newPubBySchemaCdIdxKey();

	/**
	 *	Allocate a public PrimaryIndexIdx key over public Table instances.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubTableByPrimaryIndexIdxKey newPubByPrimaryIndexIdxKey();

	/**
	 *	Allocate a public LookupIndexIdx key over public Table instances.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubTableByLookupIndexIdxKey newPubByLookupIndexIdxKey();

	/**
	 *	Allocate a public AltIndexIdx key over public Table instances.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubTableByAltIndexIdxKey newPubByAltIndexIdxKey();

	/**
	 *	Allocate a public QualTableIdx key over public Table instances.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubTableByQualTableIdxKey newPubByQualTableIdxKey();

	/**
	 *	Allocate a public Table interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubTable newPubRec();

	/**
	 *	Allocate a public Table history interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubTableH newPubHRec();

}
