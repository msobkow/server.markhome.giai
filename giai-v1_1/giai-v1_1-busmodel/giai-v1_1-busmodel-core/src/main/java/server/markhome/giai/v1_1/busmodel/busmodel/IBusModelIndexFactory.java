
// Description: Java JPA Factory interface for Index.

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

package server.markhome.giai.v1_1.busmodel.busmodel;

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

import server.markhome.giai.v1_1.busmodel.busmodelprotobj.*;

/*
 *	IBusModelIndexFactory interface for Index
 */
public interface IBusModelIndexFactory extends IBusModelProtIndexFactory
{

	/**
	 *	Allocate a UNameIdx key over Index instances.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelIndexByUNameIdxKey newByUNameIdxKey();

	/**
	 *	Allocate a protected UNameIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelProtIndexByUNameIdxKey asProtected(IBusModelIndexByUNameIdxKey src);

	/**
	 *	Allocate a public UNameIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubIndexByUNameIdxKey asPublic(IBusModelIndexByUNameIdxKey src);

	/**
	 *	Allocate a IdxTableIdx key over Index instances.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelIndexByIdxTableIdxKey newByIdxTableIdxKey();

	/**
	 *	Allocate a protected IdxTableIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelProtIndexByIdxTableIdxKey asProtected(IBusModelIndexByIdxTableIdxKey src);

	/**
	 *	Allocate a public IdxTableIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubIndexByIdxTableIdxKey asPublic(IBusModelIndexByIdxTableIdxKey src);

	/**
	 *	Allocate a IdxCodeVisIdx key over Index instances.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelIndexByIdxCodeVisIdxKey newByIdxCodeVisIdxKey();

	/**
	 *	Allocate a protected IdxCodeVisIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelProtIndexByIdxCodeVisIdxKey asProtected(IBusModelIndexByIdxCodeVisIdxKey src);

	/**
	 *	Allocate a public IdxCodeVisIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubIndexByIdxCodeVisIdxKey asPublic(IBusModelIndexByIdxCodeVisIdxKey src);

	/**
	 *	Allocate a IdxTblCdVisX key over Index instances.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelIndexByIdxTblCdVisXKey newByIdxTblCdVisXKey();

	/**
	 *	Allocate a protected IdxTblCdVisX key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelProtIndexByIdxTblCdVisXKey asProtected(IBusModelIndexByIdxTblCdVisXKey src);

	/**
	 *	Allocate a public IdxTblCdVisX key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubIndexByIdxTblCdVisXKey asPublic(IBusModelIndexByIdxTblCdVisXKey src);

	/**
	 *	Allocate a DefSchemaIdx key over Index instances.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelIndexByDefSchemaIdxKey newByDefSchemaIdxKey();

	/**
	 *	Allocate a protected DefSchemaIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelProtIndexByDefSchemaIdxKey asProtected(IBusModelIndexByDefSchemaIdxKey src);

	/**
	 *	Allocate a public DefSchemaIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubIndexByDefSchemaIdxKey asPublic(IBusModelIndexByDefSchemaIdxKey src);

	/**
	 *	Allocate a Index interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelIndex newRec();

	/**
	 *	Allocate a protected Index interface from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelProtIndex asProtected(IBusModelIndex src);

	/**
	 *	Allocate a public Index interface from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubIndex asPublic(IBusModelIndex src);

	/**
	 *	Allocate a Index history interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelIndexH newHRec();

	/**
	 *	Allocate a protected Index history interface implementation from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelProtIndexH asProtected(IBusModelIndexH src);

	/**
	 *	Allocate a public Index history interface implementation from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubIndexH asPublic(IBusModelIndexH src);

}
