// Description: Java 25 interface for a Table record declementation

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
 *	IBusModelTable persistence instances have CodeVis Public, meaning that any user interface or referencing schema can access it.
 */
public interface IBusModelTable
	extends IBusModelScope
{
	public static final IBusModelPubSchema.LoaderBehaviourEnum LOADERBEHAVIOUR_MIN_VALUE = IBusModelPubSchema.LoaderBehaviourEnum.Insert;
	public static final IBusModelPubSchema.SecScopeEnum SECSCOPE_MIN_VALUE = IBusModelPubSchema.SecScopeEnum.None;
	public static final IBusModelPubSchema.CodeVisibilityEnum CODEVIS_MIN_VALUE = IBusModelPubSchema.CodeVisibilityEnum.Public;
	public static final IBusModelPubSchema.LoaderBehaviourEnum LOADERBEHAVIOUR_MAX_VALUE = IBusModelPubSchema.LoaderBehaviourEnum.Replace;
	public static final IBusModelPubSchema.SecScopeEnum SECSCOPE_MAX_VALUE = IBusModelPubSchema.SecScopeEnum.TenantGroup;
	public static final IBusModelPubSchema.CodeVisibilityEnum CODEVIS_MAX_VALUE = IBusModelPubSchema.CodeVisibilityEnum.Private;
	public static final String S_SCHEMADEFID_INIT_VALUE = "0000000000000000000000000000000000000000000000000000000000000000";
	public static final CFDbKeyHash256 SCHEMADEFID_INIT_VALUE = CFDbKeyHash256.fromHex( S_SCHEMADEFID_INIT_VALUE );
	public static final String S_DEFSCHEMAID_INIT_VALUE = "0000000000000000000000000000000000000000000000000000000000000000";
	public static final CFDbKeyHash256 DEFSCHEMAID_INIT_VALUE = CFDbKeyHash256.fromHex( S_DEFSCHEMAID_INIT_VALUE );
	public static final String NAME_INIT_VALUE = new String( "" );
	public final static boolean PAGEDATA_INIT_VALUE = false;
	public static final String S_PRIMARYINDEXID_INIT_VALUE = "0000000000000000000000000000000000000000000000000000000000000000";
	public static final CFDbKeyHash256 PRIMARYINDEXID_INIT_VALUE = CFDbKeyHash256.fromHex( S_PRIMARYINDEXID_INIT_VALUE );
	public static final String TABLECLASSCODE_INIT_VALUE = new String( "" );
	public static final String S_LOOKUPINDEXID_INIT_VALUE = "0000000000000000000000000000000000000000000000000000000000000000";
	public static final CFDbKeyHash256 LOOKUPINDEXID_INIT_VALUE = CFDbKeyHash256.fromHex( S_LOOKUPINDEXID_INIT_VALUE );
	public static final String S_ALTINDEXID_INIT_VALUE = "0000000000000000000000000000000000000000000000000000000000000000";
	public static final CFDbKeyHash256 ALTINDEXID_INIT_VALUE = CFDbKeyHash256.fromHex( S_ALTINDEXID_INIT_VALUE );
	public static final String S_QUALIFYINGTABLEID_INIT_VALUE = "0000000000000000000000000000000000000000000000000000000000000000";
	public static final CFDbKeyHash256 QUALIFYINGTABLEID_INIT_VALUE = CFDbKeyHash256.fromHex( S_QUALIFYINGTABLEID_INIT_VALUE );
	public final static boolean ISINSTANTIABLE_INIT_VALUE = true;
	public final static boolean HASHISTORY_INIT_VALUE = false;
	public final static boolean HASAUDITCOLUMNS_INIT_VALUE = false;
	public final static boolean ISMUTABLE_INIT_VALUE = false;
	public final static boolean ISSERVERONLY_INIT_VALUE = false;
	public static final IBusModelPubSchema.LoaderBehaviourEnum LOADERBEHAVIOUR_INIT_VALUE = IBusModelPubSchema.ordinalToLoaderBehaviourEnum( 0 );
	public static final IBusModelPubSchema.SecScopeEnum SECSCOPE_INIT_VALUE = IBusModelPubSchema.ordinalToSecScopeEnum( 0 );
	public static final IBusModelPubSchema.CodeVisibilityEnum CODEVIS_INIT_VALUE = IBusModelPubSchema.ordinalToCodeVisibilityEnum( 0 );
	public final static int CLASS_CODE = 0xa807;
	public final static String S_CLASS_CODE = "a807";

	public IBusModelSchemaDef getRequiredContainerSchemaDef();

	public void setRequiredContainerSchemaDef(ICFKeyHash256 argSchemaDefId);

	public void setRequiredContainerSchemaDef(IBusModelSchemaDef argObj);

	public void setRequiredContainerSchemaDef(IBusModelProtSchemaDef argObj);

	public void setRequiredContainerSchemaDef(IBusModelPubSchemaDef argObj);

	public IBusModelSchemaDef getOptionalLookupDefSchema();

	public void setOptionalLookupDefSchema(ICFKeyHash256 argDefSchemaId);

	public void setOptionalLookupDefSchema(IBusModelSchemaDef argObj);

	public void setOptionalLookupDefSchema(IBusModelProtSchemaDef argObj);

	public void setOptionalLookupDefSchema(IBusModelPubSchemaDef argObj);

	public IBusModelIndex getOptionalLookupLookupIndex();

	public void setOptionalLookupLookupIndex(ICFKeyHash256 argLookupIndexId);

	public void setOptionalLookupLookupIndex(IBusModelIndex argObj);

	public void setOptionalLookupLookupIndex(IBusModelProtIndex argObj);

	public void setOptionalLookupLookupIndex(IBusModelPubIndex argObj);

	public IBusModelIndex getOptionalLookupAltIndex();

	public void setOptionalLookupAltIndex(ICFKeyHash256 argAltIndexId);

	public void setOptionalLookupAltIndex(IBusModelIndex argObj);

	public void setOptionalLookupAltIndex(IBusModelProtIndex argObj);

	public void setOptionalLookupAltIndex(IBusModelPubIndex argObj);

	public IBusModelTable getOptionalLookupQualTable();

	public void setOptionalLookupQualTable(ICFKeyHash256 argQualifyingTableId);

	public void setOptionalLookupQualTable(IBusModelTable argObj);

	public void setOptionalLookupQualTable(IBusModelProtTable argObj);

	public void setOptionalLookupQualTable(IBusModelPubTable argObj);

	public IBusModelIndex getOptionalLookupPrimaryIndex();

	public void setOptionalLookupPrimaryIndex(ICFKeyHash256 argPrimaryIndexId);

	public void setOptionalLookupPrimaryIndex(IBusModelIndex argObj);

	public void setOptionalLookupPrimaryIndex(IBusModelProtIndex argObj);

	public void setOptionalLookupPrimaryIndex(IBusModelPubIndex argObj);

	public List<IBusModelRelation> getOptionalComponentsRelation();

	public List<IBusModelIndex> getOptionalComponentsIndex();

	public List<IBusModelValue> getOptionalComponentsColumns();

	public List<IBusModelRelation> getOptionalChildrenReverseRelations();

	public List<IBusModelChain> getOptionalComponentsChains();

	public List<IBusModelDelTopDep> getOptionalComponentsDelDep();

	public List<IBusModelClearTopDep> getOptionalComponentsClearDep();

	public List<IBusModelServerMethod> getOptionalComponentsServerMethods();

	public List<IBusModelTweak> getOptionalComponentsTweaks();

	public ICFKeyHash256 getRequiredSchemaDefId();
	public void setRequiredSchemaDefId( ICFKeyHash256 value );
	public ICFKeyHash256 getOptionalDefSchemaId();
	public void setOptionalDefSchemaId( ICFKeyHash256 value );
	public String getRequiredName();
	public void setRequiredName( String value );
	public String getOptionalDbName();
	public void setOptionalDbName( String value );
	public String getOptionalShortName();
	public void setOptionalShortName( String value );
	public String getOptionalLabel();
	public void setOptionalLabel( String value );
	public String getOptionalShortDescription();
	public void setOptionalShortDescription( String value );
	public String getOptionalDescription();
	public void setOptionalDescription( String value );
	public boolean getRequiredPageData();
	public void setRequiredPageData( boolean value );
	public ICFKeyHash256 getOptionalPrimaryIndexId();
	public void setOptionalPrimaryIndexId( ICFKeyHash256 value );
	public String getRequiredTableClassCode();
	public void setRequiredTableClassCode( String value );
	public ICFKeyHash256 getOptionalLookupIndexId();
	public void setOptionalLookupIndexId( ICFKeyHash256 value );
	public ICFKeyHash256 getOptionalAltIndexId();
	public void setOptionalAltIndexId( ICFKeyHash256 value );
	public ICFKeyHash256 getOptionalQualifyingTableId();
	public void setOptionalQualifyingTableId( ICFKeyHash256 value );
	public boolean getRequiredIsInstantiable();
	public void setRequiredIsInstantiable( boolean value );
	public boolean getRequiredHasHistory();
	public void setRequiredHasHistory( boolean value );
	public boolean getRequiredHasAuditColumns();
	public void setRequiredHasAuditColumns( boolean value );
	public boolean getRequiredIsMutable();
	public void setRequiredIsMutable( boolean value );
	public boolean getRequiredIsServerOnly();
	public void setRequiredIsServerOnly( boolean value );
	public IBusModelPubSchema.LoaderBehaviourEnum getRequiredLoaderBehaviour();
	public void setRequiredLoaderBehaviour( IBusModelPubSchema.LoaderBehaviourEnum value );
	public IBusModelPubSchema.SecScopeEnum getRequiredSecScope();
	public void setRequiredSecScope( IBusModelPubSchema.SecScopeEnum value );
	public IBusModelPubSchema.CodeVisibilityEnum getRequiredCodeVis();
	public void setRequiredCodeVis( IBusModelPubSchema.CodeVisibilityEnum value );
	public boolean equals( Object obj );

	public int hashCode();

	public int compareTo( Object obj );

	public void set( IBusModelScope src );

	public void setTable( IBusModelTable src );

	public void set( IBusModelScopeH src );

	public void setTable( IBusModelTableH src );

	public void set( IBusModelProtScope src );

	public void setTable( IBusModelProtTable src );

	public void set( IBusModelProtScopeH src );

	public void setTable( IBusModelProtTableH src );

	public void set( IBusModelPubScope src );

	public void setTable( IBusModelPubTable src );

	public void set( IBusModelPubScopeH src );

	public void setTable( IBusModelPubTableH src );

	public String getXmlAttrFragment();

	public String toString();
}
