
// Description: Java Public Factory interface for Relation.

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
 *	IBusModelPubRelationFactory public interface for Relation
 */
public interface IBusModelPubRelationFactory
{

	/**
	 *	Allocate a public UNameIdx key over public Relation instances.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubRelationByUNameIdxKey newPubByUNameIdxKey();

	/**
	 *	Allocate a public RelTableIdx key over public Relation instances.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubRelationByRelTableIdxKey newPubByRelTableIdxKey();

	/**
	 *	Allocate a public RelCodeVisIdx key over public Relation instances.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubRelationByRelCodeVisIdxKey newPubByRelCodeVisIdxKey();

	/**
	 *	Allocate a public RelTableCodeVisX key over public Relation instances.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubRelationByRelTableCodeVisXKey newPubByRelTableCodeVisXKey();

	/**
	 *	Allocate a public DefSchemaIdx key over public Relation instances.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubRelationByDefSchemaIdxKey newPubByDefSchemaIdxKey();

	/**
	 *	Allocate a public FromKeyIdx key over public Relation instances.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubRelationByFromKeyIdxKey newPubByFromKeyIdxKey();

	/**
	 *	Allocate a public ToTblIdx key over public Relation instances.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubRelationByToTblIdxKey newPubByToTblIdxKey();

	/**
	 *	Allocate a public ToKeyIdx key over public Relation instances.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubRelationByToKeyIdxKey newPubByToKeyIdxKey();

	/**
	 *	Allocate a public NarrowedIdx key over public Relation instances.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubRelationByNarrowedIdxKey newPubByNarrowedIdxKey();

	/**
	 *	Allocate a public Relation interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubRelation newPubRec();

	/**
	 *	Allocate a public Relation history interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubRelationH newPubHRec();

}
