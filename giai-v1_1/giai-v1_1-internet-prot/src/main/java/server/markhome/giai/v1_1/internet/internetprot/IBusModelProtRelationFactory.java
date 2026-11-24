
// Description: Java Protected Factory interface for Relation.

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

package server.markhome.giai.v1_1.internet.internetprot;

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
 *	IBusModelProtRelationFactory protected interface for Relation
 */
public interface IBusModelProtRelationFactory extends IBusModelPubRelationFactory
{

	/**
	 *	Allocate a protected UNameIdx key over protected Relation instances.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelProtRelationByUNameIdxKey newProtByUNameIdxKey();

	/**
	 *	Allocate a public UNameIdx key from a protected instance.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubRelationByUNameIdxKey asPublic(IBusModelProtRelationByUNameIdxKey src);

	/**
	 *	Allocate a protected RelTableIdx key over protected Relation instances.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelProtRelationByRelTableIdxKey newProtByRelTableIdxKey();

	/**
	 *	Allocate a public RelTableIdx key from a protected instance.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubRelationByRelTableIdxKey asPublic(IBusModelProtRelationByRelTableIdxKey src);

	/**
	 *	Allocate a protected RelCodeVisIdx key over protected Relation instances.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelProtRelationByRelCodeVisIdxKey newProtByRelCodeVisIdxKey();

	/**
	 *	Allocate a public RelCodeVisIdx key from a protected instance.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubRelationByRelCodeVisIdxKey asPublic(IBusModelProtRelationByRelCodeVisIdxKey src);

	/**
	 *	Allocate a protected RelTableCodeVisX key over protected Relation instances.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelProtRelationByRelTableCodeVisXKey newProtByRelTableCodeVisXKey();

	/**
	 *	Allocate a public RelTableCodeVisX key from a protected instance.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubRelationByRelTableCodeVisXKey asPublic(IBusModelProtRelationByRelTableCodeVisXKey src);

	/**
	 *	Allocate a protected DefSchemaIdx key over protected Relation instances.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelProtRelationByDefSchemaIdxKey newProtByDefSchemaIdxKey();

	/**
	 *	Allocate a public DefSchemaIdx key from a protected instance.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubRelationByDefSchemaIdxKey asPublic(IBusModelProtRelationByDefSchemaIdxKey src);

	/**
	 *	Allocate a protected FromKeyIdx key over protected Relation instances.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelProtRelationByFromKeyIdxKey newProtByFromKeyIdxKey();

	/**
	 *	Allocate a public FromKeyIdx key from a protected instance.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubRelationByFromKeyIdxKey asPublic(IBusModelProtRelationByFromKeyIdxKey src);

	/**
	 *	Allocate a protected ToTblIdx key over protected Relation instances.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelProtRelationByToTblIdxKey newProtByToTblIdxKey();

	/**
	 *	Allocate a public ToTblIdx key from a protected instance.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubRelationByToTblIdxKey asPublic(IBusModelProtRelationByToTblIdxKey src);

	/**
	 *	Allocate a protected ToKeyIdx key over protected Relation instances.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelProtRelationByToKeyIdxKey newProtByToKeyIdxKey();

	/**
	 *	Allocate a public ToKeyIdx key from a protected instance.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubRelationByToKeyIdxKey asPublic(IBusModelProtRelationByToKeyIdxKey src);

	/**
	 *	Allocate a protected NarrowedIdx key over protected Relation instances.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelProtRelationByNarrowedIdxKey newProtByNarrowedIdxKey();

	/**
	 *	Allocate a public NarrowedIdx key from a protected instance.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubRelationByNarrowedIdxKey asPublic(IBusModelProtRelationByNarrowedIdxKey src);

	/**
	 *	Allocate a protected Relation interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelProtRelation newProtRec();

	/**
	 *	Allocate a public Relation interface from a protected interface.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubRelation asPublic(IBusModelProtRelation src);

	/**
	 *	Allocate a protected Relation history interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelProtRelationH newProtHRec();

	/**
	 *	Allocate a public Relation history interface implementation from a protected interface.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubRelationH asPublic(IBusModelProtRelationH src);

}
