// Description: Java 25 interface for a SchemaRef record declementation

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

package server.markhome.giai.v1_1.internet.internet;

import java.io.Serializable;
import java.math.*;
import java.time.*;
import java.util.*;
import org.apache.commons.codec.binaryCFCore64;
import org.apache.commons.text.StringEscapeUtils;
import server.markhome.cf.*;
import server.markhome.cf.dbutil.*;
import server.markhome.cf.CFXmlUtil;

import server.markhome.giai.v1_1.busmodel.busmodelprotobj.*;

/**
 *	IBusModelSchemaRef persistence instances have CodeVis Public, meaning that any user interface or referencing schema can access it.
 */
public interface IBusModelSchemaRef
	extends IBusModelScope
{
	public static final String S_SCHEMAID_INIT_VALUE = "0000000000000000000000000000000000000000000000000000000000000000";
	public static final CFDbKeyHash256 SCHEMAID_INIT_VALUE = CFDbKeyHash256.fromHex( S_SCHEMAID_INIT_VALUE );
	public static final String NAME_INIT_VALUE = new String( "" );
	public static final String REFMODELNAME_INIT_VALUE = new String( "" );
	public static final String INCLUDEROOT_INIT_VALUE = new String( "" );
	public static final String S_REFSCHEMAID_INIT_VALUE = "0000000000000000000000000000000000000000000000000000000000000000";
	public static final CFDbKeyHash256 REFSCHEMAID_INIT_VALUE = CFDbKeyHash256.fromHex( S_REFSCHEMAID_INIT_VALUE );
	public static final String S_PREVID_INIT_VALUE = "0000000000000000000000000000000000000000000000000000000000000000";
	public static final CFDbKeyHash256 PREVID_INIT_VALUE = CFDbKeyHash256.fromHex( S_PREVID_INIT_VALUE );
	public static final String S_NEXTID_INIT_VALUE = "0000000000000000000000000000000000000000000000000000000000000000";
	public static final CFDbKeyHash256 NEXTID_INIT_VALUE = CFDbKeyHash256.fromHex( S_NEXTID_INIT_VALUE );
	public final static int CLASS_CODE = 0xa803;
	public final static String S_CLASS_CODE = "a803";

	public IBusModelSchemaDef getRequiredContainerSchema();

	public void setRequiredContainerSchema(ICFKeyHash256 argSchemaId);

	public void setRequiredContainerSchema(IBusModelSchemaDef argObj);

	public void setRequiredContainerSchema(IBusModelProtSchemaDef argObj);

	public void setRequiredContainerSchema(IBusModelPubSchemaDef argObj);

	public IBusModelSchemaDef getOptionalLookupRefSchema();

	public void setOptionalLookupRefSchema(ICFKeyHash256 argRefSchemaId);

	public void setOptionalLookupRefSchema(IBusModelSchemaDef argObj);

	public void setOptionalLookupRefSchema(IBusModelProtSchemaDef argObj);

	public void setOptionalLookupRefSchema(IBusModelPubSchemaDef argObj);

	public IBusModelSchemaRef getOptionalLookupPrev();

	public void setOptionalLookupPrev(ICFKeyHash256 argPrevId);

	public void setOptionalLookupPrev(IBusModelSchemaRef argObj);

	public void setOptionalLookupPrev(IBusModelProtSchemaRef argObj);

	public void setOptionalLookupPrev(IBusModelPubSchemaRef argObj);

	public IBusModelSchemaRef getOptionalLookupNext();

	public void setOptionalLookupNext(ICFKeyHash256 argNextId);

	public void setOptionalLookupNext(IBusModelSchemaRef argObj);

	public void setOptionalLookupNext(IBusModelProtSchemaRef argObj);

	public void setOptionalLookupNext(IBusModelPubSchemaRef argObj);

	public ICFKeyHash256 getRequiredSchemaId();
	public void setRequiredSchemaId( ICFKeyHash256 value );
	public String getRequiredName();
	public void setRequiredName( String value );
	public String getRequiredRefModelName();
	public void setRequiredRefModelName( String value );
	public String getRequiredIncludeRoot();
	public void setRequiredIncludeRoot( String value );
	public ICFKeyHash256 getOptionalRefSchemaId();
	public void setOptionalRefSchemaId( ICFKeyHash256 value );
	public ICFKeyHash256 getOptionalPrevId();
	public void setOptionalPrevId( ICFKeyHash256 value );
	public ICFKeyHash256 getOptionalNextId();
	public void setOptionalNextId( ICFKeyHash256 value );
	public boolean equals( Object obj );

	public int hashCode();

	public int compareTo( Object obj );

	public void set( IBusModelScope src );

	public void setSchemaRef( IBusModelSchemaRef src );

	public void set( IBusModelScopeH src );

	public void setSchemaRef( IBusModelSchemaRefH src );

	public void set( IBusModelProtScope src );

	public void setSchemaRef( IBusModelProtSchemaRef src );

	public void set( IBusModelProtScopeH src );

	public void setSchemaRef( IBusModelProtSchemaRefH src );

	public void set( IBusModelPubScope src );

	public void setSchemaRef( IBusModelPubSchemaRef src );

	public void set( IBusModelPubScopeH src );

	public void setSchemaRef( IBusModelPubSchemaRefH src );

	public String getXmlAttrFragment();

	public String toString();
}
