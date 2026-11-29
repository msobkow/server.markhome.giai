// Description: Java 25 interface for a RelationCol record declementation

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
 *	IBusModelRelationCol persistence instances have CodeVis Public, meaning that any user interface or referencing schema can access it.
 */
public interface IBusModelRelationCol
{
	public static final String S_INIT_CREATED_BY = "0000000000000000000000000000000000000000000000000000000000000000";
	public static final CFDbKeyHash256 INIT_CREATED_BY = CFDbKeyHash256.fromHex(S_INIT_CREATED_BY);
	public static final String S_INIT_UPDATED_BY = "0000000000000000000000000000000000000000000000000000000000000000";
	public static final CFDbKeyHash256 INIT_UPDATED_BY = CFDbKeyHash256.fromHex(S_INIT_UPDATED_BY);
	public static final String S_RELATIONID_INIT_VALUE = "0000000000000000000000000000000000000000000000000000000000000000";
	public static final CFDbKeyHash256 RELATIONID_INIT_VALUE = CFDbKeyHash256.fromHex( S_RELATIONID_INIT_VALUE );
	public static final String S_ID_INIT_VALUE = "0000000000000000000000000000000000000000000000000000000000000000";
	public static final CFDbKeyHash256 ID_INIT_VALUE = CFDbKeyHash256.fromHex( S_ID_INIT_VALUE );
	public static final String S_DEFSCHEMAID_INIT_VALUE = "0000000000000000000000000000000000000000000000000000000000000000";
	public static final CFDbKeyHash256 DEFSCHEMAID_INIT_VALUE = CFDbKeyHash256.fromHex( S_DEFSCHEMAID_INIT_VALUE );
	public static final String NAME_INIT_VALUE = new String( "" );
	public static final String S_FROMCOLID_INIT_VALUE = "0000000000000000000000000000000000000000000000000000000000000000";
	public static final CFDbKeyHash256 FROMCOLID_INIT_VALUE = CFDbKeyHash256.fromHex( S_FROMCOLID_INIT_VALUE );
	public static final String S_TOCOLID_INIT_VALUE = "0000000000000000000000000000000000000000000000000000000000000000";
	public static final CFDbKeyHash256 TOCOLID_INIT_VALUE = CFDbKeyHash256.fromHex( S_TOCOLID_INIT_VALUE );
	public static final String S_PREVID_INIT_VALUE = "0000000000000000000000000000000000000000000000000000000000000000";
	public static final CFDbKeyHash256 PREVID_INIT_VALUE = CFDbKeyHash256.fromHex( S_PREVID_INIT_VALUE );
	public static final String S_NEXTID_INIT_VALUE = "0000000000000000000000000000000000000000000000000000000000000000";
	public static final CFDbKeyHash256 NEXTID_INIT_VALUE = CFDbKeyHash256.fromHex( S_NEXTID_INIT_VALUE );
	public final static int CLASS_CODE = 0xa83a;
	public final static String S_CLASS_CODE = "a83a";

	public int getClassCode();

	public CFDbKeyHash256 getCreatedByUserId();

	public void setCreatedByUserId( CFDbKeyHash256 value );

	public LocalDateTime getCreatedAt();

	public void setCreatedAt( LocalDateTime value );

	public CFDbKeyHash256 getUpdatedByUserId();

	public void setUpdatedByUserId( CFDbKeyHash256 value );

	public LocalDateTime getUpdatedAt();

	public void setUpdatedAt( LocalDateTime value );

	public $implCommaIJavaOptAtomType$ getPKey();
	public void setPKey($implCommaIJavaOptAtomType$ requiredId);
	public ICFKeyHash256 getRequiredId();
	public void setRequiredId( ICFKeyHash256 value );
	public int getRequiredRevision();
	public void setRequiredRevision( int value );

	public IBusModelRelation getRequiredContainerRelation();

	public void setRequiredContainerRelation(ICFKeyHash256 argRelationId);

	public void setRequiredContainerRelation(IBusModelRelation argObj);

	public void setRequiredContainerRelation(IBusModelProtRelation argObj);

	public void setRequiredContainerRelation(IBusModelPubRelation argObj);

	public IBusModelSchemaDef getOptionalLookupDefSchema();

	public void setOptionalLookupDefSchema(ICFKeyHash256 argDefSchemaId);

	public void setOptionalLookupDefSchema(IBusModelSchemaDef argObj);

	public void setOptionalLookupDefSchema(IBusModelProtSchemaDef argObj);

	public void setOptionalLookupDefSchema(IBusModelPubSchemaDef argObj);

	public IBusModelRelationCol getOptionalLookupPrev();

	public void setOptionalLookupPrev(ICFKeyHash256 argPrevId);

	public void setOptionalLookupPrev(IBusModelRelationCol argObj);

	public void setOptionalLookupPrev(IBusModelProtRelationCol argObj);

	public void setOptionalLookupPrev(IBusModelPubRelationCol argObj);

	public IBusModelRelationCol getOptionalLookupNext();

	public void setOptionalLookupNext(ICFKeyHash256 argNextId);

	public void setOptionalLookupNext(IBusModelRelationCol argObj);

	public void setOptionalLookupNext(IBusModelProtRelationCol argObj);

	public void setOptionalLookupNext(IBusModelPubRelationCol argObj);

	public IBusModelIndexCol getRequiredLookupFromCol();

	public void setRequiredLookupFromCol(ICFKeyHash256 argFromColId);

	public void setRequiredLookupFromCol(IBusModelIndexCol argObj);

	public void setRequiredLookupFromCol(IBusModelProtIndexCol argObj);

	public void setRequiredLookupFromCol(IBusModelPubIndexCol argObj);

	public IBusModelIndexCol getRequiredLookupToCol();

	public void setRequiredLookupToCol(ICFKeyHash256 argToColId);

	public void setRequiredLookupToCol(IBusModelIndexCol argObj);

	public void setRequiredLookupToCol(IBusModelProtIndexCol argObj);

	public void setRequiredLookupToCol(IBusModelPubIndexCol argObj);

	public ICFKeyHash256 getRequiredRelationId();
	public void setRequiredRelationId( ICFKeyHash256 value );
	public ICFKeyHash256 getOptionalDefSchemaId();
	public void setOptionalDefSchemaId( ICFKeyHash256 value );
	public String getRequiredName();
	public void setRequiredName( String value );
	public String getOptionalShortName();
	public void setOptionalShortName( String value );
	public String getOptionalLabel();
	public void setOptionalLabel( String value );
	public String getOptionalShortDescription();
	public void setOptionalShortDescription( String value );
	public String getOptionalDescription();
	public void setOptionalDescription( String value );
	public ICFKeyHash256 getRequiredFromColId();
	public void setRequiredFromColId( ICFKeyHash256 value );
	public ICFKeyHash256 getRequiredToColId();
	public void setRequiredToColId( ICFKeyHash256 value );
	public ICFKeyHash256 getOptionalPrevId();
	public void setOptionalPrevId( ICFKeyHash256 value );
	public ICFKeyHash256 getOptionalNextId();
	public void setOptionalNextId( ICFKeyHash256 value );
	public boolean equals( Object obj );

	public int hashCode();

	public int compareTo( Object obj );

	public void set( IBusModelRelationCol src );

	public void setRelationCol( IBusModelRelationCol src );

	public void set( IBusModelRelationColH src );

	public void setRelationCol( IBusModelRelationColH src );

	public void set( IBusModelProtRelationCol src );

	public void setRelationCol( IBusModelProtRelationCol src );

	public void set( IBusModelProtRelationColH src );

	public void setRelationCol( IBusModelProtRelationColH src );

	public void set( IBusModelPubRelationCol src );

	public void setRelationCol( IBusModelPubRelationCol src );

	public void set( IBusModelPubRelationColH src );

	public void setRelationCol( IBusModelPubRelationColH src );

	public String getXmlAttrFragment();

	public String toString();
}
