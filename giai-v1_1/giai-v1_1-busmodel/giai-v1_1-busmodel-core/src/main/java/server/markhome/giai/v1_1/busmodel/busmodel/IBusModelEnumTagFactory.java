
// Description: Java JPA Factory interface for EnumTag.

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
 *	IBusModelEnumTagFactory interface for EnumTag
 */
public interface IBusModelEnumTagFactory extends IBusModelProtEnumTagFactory
{

	/**
	 *	Allocate a primary history key for EnumTag instances.
	 *
	 *	@return	The new instance.
	 */
	IBusModelEnumTagHPKey newHPKey();

	/**
	 *	Allocate a protected primary history key for EnumTag instances from a private instance.
	 *
	 *	@return	The new instance.
	 */
	IBusModelProtEnumTagHPKey asProtected(IBusModelEnumTagHPKey src);

	/**
	 *	Allocate a public primary history key for EnumTag instances from a private instance.
	 *
	 *	@return	The new instance.
	 */
	IBusModelPubEnumTagHPKey asPublic(IBusModelEnumTagHPKey src);

	/**
	 *	Allocate a EnumIdx key over EnumTag instances.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelEnumTagByEnumIdxKey newByEnumIdxKey();

	/**
	 *	Allocate a protected EnumIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelProtEnumTagByEnumIdxKey asProtected(IBusModelEnumTagByEnumIdxKey src);

	/**
	 *	Allocate a public EnumIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubEnumTagByEnumIdxKey asPublic(IBusModelEnumTagByEnumIdxKey src);

	/**
	 *	Allocate a DefSchemaIdx key over EnumTag instances.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelEnumTagByDefSchemaIdxKey newByDefSchemaIdxKey();

	/**
	 *	Allocate a protected DefSchemaIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelProtEnumTagByDefSchemaIdxKey asProtected(IBusModelEnumTagByDefSchemaIdxKey src);

	/**
	 *	Allocate a public DefSchemaIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubEnumTagByDefSchemaIdxKey asPublic(IBusModelEnumTagByDefSchemaIdxKey src);

	/**
	 *	Allocate a EnumNameIdx key over EnumTag instances.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelEnumTagByEnumNameIdxKey newByEnumNameIdxKey();

	/**
	 *	Allocate a protected EnumNameIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelProtEnumTagByEnumNameIdxKey asProtected(IBusModelEnumTagByEnumNameIdxKey src);

	/**
	 *	Allocate a public EnumNameIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubEnumTagByEnumNameIdxKey asPublic(IBusModelEnumTagByEnumNameIdxKey src);

	/**
	 *	Allocate a PrevIdx key over EnumTag instances.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelEnumTagByPrevIdxKey newByPrevIdxKey();

	/**
	 *	Allocate a protected PrevIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelProtEnumTagByPrevIdxKey asProtected(IBusModelEnumTagByPrevIdxKey src);

	/**
	 *	Allocate a public PrevIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubEnumTagByPrevIdxKey asPublic(IBusModelEnumTagByPrevIdxKey src);

	/**
	 *	Allocate a NextIdx key over EnumTag instances.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelEnumTagByNextIdxKey newByNextIdxKey();

	/**
	 *	Allocate a protected NextIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelProtEnumTagByNextIdxKey asProtected(IBusModelEnumTagByNextIdxKey src);

	/**
	 *	Allocate a public NextIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubEnumTagByNextIdxKey asPublic(IBusModelEnumTagByNextIdxKey src);

	/**
	 *	Allocate a EnumTag interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelEnumTag newRec();

	/**
	 *	Allocate a protected EnumTag interface from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelProtEnumTag asProtected(IBusModelEnumTag src);

	/**
	 *	Allocate a public EnumTag interface from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubEnumTag asPublic(IBusModelEnumTag src);

	/**
	 *	Allocate a EnumTag history interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelEnumTagH newHRec();

	/**
	 *	Allocate a protected EnumTag history interface implementation from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelProtEnumTagH asProtected(IBusModelEnumTagH src);

	/**
	 *	Allocate a public EnumTag history interface implementation from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubEnumTagH asPublic(IBusModelEnumTagH src);

}
