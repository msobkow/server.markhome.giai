
// Description: Java JPA Factory interface for Tweak.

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
 *	IBusModelTweakFactory interface for Tweak
 */
public interface IBusModelTweakFactory extends IBusModelProtTweakFactory
{

	/**
	 *	Allocate a primary history key for Tweak instances.
	 *
	 *	@return	The new instance.
	 */
	IBusModelTweakHPKey newHPKey();

	/**
	 *	Allocate a protected primary history key for Tweak instances from a private instance.
	 *
	 *	@return	The new instance.
	 */
	IBusModelProtTweakHPKey asProtected(IBusModelTweakHPKey src);

	/**
	 *	Allocate a public primary history key for Tweak instances from a private instance.
	 *
	 *	@return	The new instance.
	 */
	IBusModelPubTweakHPKey asPublic(IBusModelTweakHPKey src);

	/**
	 *	Allocate a UNameIdx key over Tweak instances.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelTweakByUNameIdxKey newByUNameIdxKey();

	/**
	 *	Allocate a protected UNameIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelProtTweakByUNameIdxKey asProtected(IBusModelTweakByUNameIdxKey src);

	/**
	 *	Allocate a public UNameIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubTweakByUNameIdxKey asPublic(IBusModelTweakByUNameIdxKey src);

	/**
	 *	Allocate a ValTentIdx key over Tweak instances.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelTweakByValTentIdxKey newByValTentIdxKey();

	/**
	 *	Allocate a protected ValTentIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelProtTweakByValTentIdxKey asProtected(IBusModelTweakByValTentIdxKey src);

	/**
	 *	Allocate a public ValTentIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubTweakByValTentIdxKey asPublic(IBusModelTweakByValTentIdxKey src);

	/**
	 *	Allocate a ScopeIdx key over Tweak instances.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelTweakByScopeIdxKey newByScopeIdxKey();

	/**
	 *	Allocate a protected ScopeIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelProtTweakByScopeIdxKey asProtected(IBusModelTweakByScopeIdxKey src);

	/**
	 *	Allocate a public ScopeIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubTweakByScopeIdxKey asPublic(IBusModelTweakByScopeIdxKey src);

	/**
	 *	Allocate a DefSchemaIdx key over Tweak instances.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelTweakByDefSchemaIdxKey newByDefSchemaIdxKey();

	/**
	 *	Allocate a protected DefSchemaIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelProtTweakByDefSchemaIdxKey asProtected(IBusModelTweakByDefSchemaIdxKey src);

	/**
	 *	Allocate a public DefSchemaIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubTweakByDefSchemaIdxKey asPublic(IBusModelTweakByDefSchemaIdxKey src);

	/**
	 *	Allocate a UDefIdx key over Tweak instances.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelTweakByUDefIdxKey newByUDefIdxKey();

	/**
	 *	Allocate a protected UDefIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelProtTweakByUDefIdxKey asProtected(IBusModelTweakByUDefIdxKey src);

	/**
	 *	Allocate a public UDefIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubTweakByUDefIdxKey asPublic(IBusModelTweakByUDefIdxKey src);

	/**
	 *	Allocate a Tweak interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelTweak newRec();

	/**
	 *	Allocate a protected Tweak interface from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelProtTweak asProtected(IBusModelTweak src);

	/**
	 *	Allocate a public Tweak interface from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubTweak asPublic(IBusModelTweak src);

	/**
	 *	Allocate a Tweak history interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelTweakH newHRec();

	/**
	 *	Allocate a protected Tweak history interface implementation from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelProtTweakH asProtected(IBusModelTweakH src);

	/**
	 *	Allocate a public Tweak history interface implementation from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubTweakH asPublic(IBusModelTweakH src);

}
