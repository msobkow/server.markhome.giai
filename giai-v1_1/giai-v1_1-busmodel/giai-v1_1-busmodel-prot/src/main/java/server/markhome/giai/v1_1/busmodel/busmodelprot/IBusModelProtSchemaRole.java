// Description: Java 25 protected interface for a SchemaRole record implementation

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

import java.io.Serializable;
import java.math.*;
import java.time.*;
import java.util.*;
import org.apache.commons.codec.binaryCFCore64;
import org.apache.commons.text.StringEscapeUtils;
import server.markhome.cf.*;
import server.markhome.cf.dbutil.*;
import server.markhome.cf.CFXmlUtil;
import server.markhome.giai.v1_1.secure.securepub.*;
import server.markhome.giai.v1_1.internet.internetpub.*;
import server.markhome.giai.v1_1.busmodel.busmodelpub.*;
import server.markhome.giai.v1_1.secure.securepubobj.*;
import server.markhome.giai.v1_1.internet.internetpubobj.*;
import server.markhome.giai.v1_1.busmodel.busmodelpubobj.*;
import server.markhome.giai.v1_1.busmodel.busmodelprotobj.*;

/**
 *	IBusModelProtSchemaRole persistence instances have CodeVis Public, meaning that any user interface or referencing schema can access it.
 */
public interface IBusModelProtSchemaRole
	extends IBusModelProtRoleDef
{
	public static final IBusModelPubSchema.RoleScopeEnum ROLESCOPE_MIN_VALUE = IBusModelPubSchema.RoleScopeEnum.SysRole;
	public static final IBusModelPubSchema.RoleScopeEnum ROLESCOPE_MAX_VALUE = IBusModelPubSchema.RoleScopeEnum.TentRole;
	public static final String S_SCHEMADEFID_INIT_VALUE = "0000000000000000000000000000000000000000000000000000000000000000";
	public static final CFDbKeyHash256 SCHEMADEFID_INIT_VALUE = CFDbKeyHash256.fromHex( S_SCHEMADEFID_INIT_VALUE );
	public static final IBusModelPubSchema.RoleScopeEnum ROLESCOPE_INIT_VALUE = IBusModelPubSchema.ordinalToRoleScopeEnum( 0 );
	public final static int CLASS_CODE = 0xa88f;
	public final static String S_CLASS_CODE = "a88f";

	public IBusModelProtSchemaDef getRequiredContainerSchemaDef();

	public void setRequiredContainerSchemaDef(ICFKeyHash256 argSchemaDefId);


	public void setRequiredContainerSchemaDef(IBusModelProtSchemaDef argObj);

	public void setRequiredContainerSchemaDef(IBusModelPubSchemaDef argObj);

	public ICFKeyHash256 getRequiredSchemaDefId();
	public void setRequiredSchemaDefId( ICFKeyHash256 value );
	public IBusModelPubSchema.RoleScopeEnum getRequiredRoleScope();
	public void setRequiredRoleScope( IBusModelPubSchema.RoleScopeEnum value );
	public boolean equals( Object obj );

	public int hashCode();

	public int compareTo( Object obj );

	public void set( IBusModelProtRoleDef src );

	public void setSchemaRole( IBusModelProtSchemaRole src );

	public void set( IBusModelProtRoleDefH src );

	public void setSchemaRole( IBusModelProtSchemaRoleH src );

	public void set( IBusModelPubRoleDef src );

	public void setSchemaRole( IBusModelPubSchemaRole src );

	public void set( IBusModelPubRoleDefH src );

	public void setSchemaRole( IBusModelPubSchemaRoleH src );

	public String getXmlAttrFragment();

	public String toString();
}
