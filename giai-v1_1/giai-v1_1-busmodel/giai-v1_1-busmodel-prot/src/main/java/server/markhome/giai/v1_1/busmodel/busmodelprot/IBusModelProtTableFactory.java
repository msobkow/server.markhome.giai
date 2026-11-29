
// Description: Java Protected Factory interface for Table.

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

package server.markhome.giai.v1_1.busmodel.busmodelprot;

import java.lang.reflect.*;
import java.net.*;
import java.rmi.*;
import java.sql.*;
import java.text.*;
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
import server.markhome.giai.v1_1.busmodel.busmodelpubobj.*;
import server.markhome.giai.v1_1.busmodel.busmodelprotobj.*;

/*
 *	IBusModelProtTableFactory protected interface for Table
 */
public interface IBusModelProtTableFactory extends IBusModelPubTableFactory
{

	/**
	 *	Allocate a protected SchemaDefIdx key over protected Table instances.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelProtTableBySchemaDefIdxKey newProtBySchemaDefIdxKey();

	/**
	 *	Allocate a public SchemaDefIdx key from a protected instance.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubTableBySchemaDefIdxKey asPublic(IBusModelProtTableBySchemaDefIdxKey src);

	/**
	 *	Allocate a protected CodeVisIdx key over protected Table instances.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelProtTableByCodeVisIdxKey newProtByCodeVisIdxKey();

	/**
	 *	Allocate a public CodeVisIdx key from a protected instance.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubTableByCodeVisIdxKey asPublic(IBusModelProtTableByCodeVisIdxKey src);

	/**
	 *	Allocate a protected SchemaCodeVisIdx key over protected Table instances.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelProtTableBySchemaCodeVisIdxKey newProtBySchemaCodeVisIdxKey();

	/**
	 *	Allocate a public SchemaCodeVisIdx key from a protected instance.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubTableBySchemaCodeVisIdxKey asPublic(IBusModelProtTableBySchemaCodeVisIdxKey src);

	/**
	 *	Allocate a protected DefSchemaIdx key over protected Table instances.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelProtTableByDefSchemaIdxKey newProtByDefSchemaIdxKey();

	/**
	 *	Allocate a public DefSchemaIdx key from a protected instance.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubTableByDefSchemaIdxKey asPublic(IBusModelProtTableByDefSchemaIdxKey src);

	/**
	 *	Allocate a protected UNameIdx key over protected Table instances.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelProtTableByUNameIdxKey newProtByUNameIdxKey();

	/**
	 *	Allocate a public UNameIdx key from a protected instance.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubTableByUNameIdxKey asPublic(IBusModelProtTableByUNameIdxKey src);

	/**
	 *	Allocate a protected SchemaCdIdx key over protected Table instances.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelProtTableBySchemaCdIdxKey newProtBySchemaCdIdxKey();

	/**
	 *	Allocate a public SchemaCdIdx key from a protected instance.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubTableBySchemaCdIdxKey asPublic(IBusModelProtTableBySchemaCdIdxKey src);

	/**
	 *	Allocate a protected PrimaryIndexIdx key over protected Table instances.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelProtTableByPrimaryIndexIdxKey newProtByPrimaryIndexIdxKey();

	/**
	 *	Allocate a public PrimaryIndexIdx key from a protected instance.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubTableByPrimaryIndexIdxKey asPublic(IBusModelProtTableByPrimaryIndexIdxKey src);

	/**
	 *	Allocate a protected LookupIndexIdx key over protected Table instances.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelProtTableByLookupIndexIdxKey newProtByLookupIndexIdxKey();

	/**
	 *	Allocate a public LookupIndexIdx key from a protected instance.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubTableByLookupIndexIdxKey asPublic(IBusModelProtTableByLookupIndexIdxKey src);

	/**
	 *	Allocate a protected AltIndexIdx key over protected Table instances.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelProtTableByAltIndexIdxKey newProtByAltIndexIdxKey();

	/**
	 *	Allocate a public AltIndexIdx key from a protected instance.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubTableByAltIndexIdxKey asPublic(IBusModelProtTableByAltIndexIdxKey src);

	/**
	 *	Allocate a protected QualTableIdx key over protected Table instances.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelProtTableByQualTableIdxKey newProtByQualTableIdxKey();

	/**
	 *	Allocate a public QualTableIdx key from a protected instance.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubTableByQualTableIdxKey asPublic(IBusModelProtTableByQualTableIdxKey src);

	/**
	 *	Allocate a protected Table interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelProtTable newProtRec();

	/**
	 *	Allocate a public Table interface from a protected interface.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubTable asPublic(IBusModelProtTable src);

	/**
	 *	Allocate a protected Table history interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelProtTableH newProtHRec();

	/**
	 *	Allocate a public Table history interface implementation from a protected interface.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubTableH asPublic(IBusModelProtTableH src);

}
