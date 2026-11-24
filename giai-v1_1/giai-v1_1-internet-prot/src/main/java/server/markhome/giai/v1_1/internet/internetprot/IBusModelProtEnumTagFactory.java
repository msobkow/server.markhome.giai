
// Description: Java Protected Factory interface for EnumTag.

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
 *	IBusModelProtEnumTagFactory protected interface for EnumTag
 */
public interface IBusModelProtEnumTagFactory extends IBusModelPubEnumTagFactory
{

	/**
	 *	Allocate a protected primary history key for EnumTag instances.
	 *
	 *	@return	The new instance.
	 */
	IBusModelProtEnumTagHPKey newProtHPKey();

	/**
	 *	Allocate a public primary history key for EnumTag instances from a protected instance.
	 *
	 *	@return	The new instance.
	 */
	IBusModelPubEnumTagHPKey asPublic(IBusModelProtEnumTagHPKey src);

	/**
	 *	Allocate a protected EnumIdx key over protected EnumTag instances.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelProtEnumTagByEnumIdxKey newProtByEnumIdxKey();

	/**
	 *	Allocate a public EnumIdx key from a protected instance.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubEnumTagByEnumIdxKey asPublic(IBusModelProtEnumTagByEnumIdxKey src);

	/**
	 *	Allocate a protected DefSchemaIdx key over protected EnumTag instances.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelProtEnumTagByDefSchemaIdxKey newProtByDefSchemaIdxKey();

	/**
	 *	Allocate a public DefSchemaIdx key from a protected instance.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubEnumTagByDefSchemaIdxKey asPublic(IBusModelProtEnumTagByDefSchemaIdxKey src);

	/**
	 *	Allocate a protected EnumNameIdx key over protected EnumTag instances.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelProtEnumTagByEnumNameIdxKey newProtByEnumNameIdxKey();

	/**
	 *	Allocate a public EnumNameIdx key from a protected instance.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubEnumTagByEnumNameIdxKey asPublic(IBusModelProtEnumTagByEnumNameIdxKey src);

	/**
	 *	Allocate a protected PrevIdx key over protected EnumTag instances.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelProtEnumTagByPrevIdxKey newProtByPrevIdxKey();

	/**
	 *	Allocate a public PrevIdx key from a protected instance.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubEnumTagByPrevIdxKey asPublic(IBusModelProtEnumTagByPrevIdxKey src);

	/**
	 *	Allocate a protected NextIdx key over protected EnumTag instances.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelProtEnumTagByNextIdxKey newProtByNextIdxKey();

	/**
	 *	Allocate a public NextIdx key from a protected instance.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubEnumTagByNextIdxKey asPublic(IBusModelProtEnumTagByNextIdxKey src);

	/**
	 *	Allocate a protected EnumTag interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelProtEnumTag newProtRec();

	/**
	 *	Allocate a public EnumTag interface from a protected interface.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubEnumTag asPublic(IBusModelProtEnumTag src);

	/**
	 *	Allocate a protected EnumTag history interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelProtEnumTagH newProtHRec();

	/**
	 *	Allocate a public EnumTag history interface implementation from a protected interface.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubEnumTagH asPublic(IBusModelProtEnumTagH src);

}
