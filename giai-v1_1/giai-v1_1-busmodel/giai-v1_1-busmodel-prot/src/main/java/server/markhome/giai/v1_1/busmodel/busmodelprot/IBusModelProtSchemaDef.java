// Description: Java 25 protected interface for a SchemaDef record implementation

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
 *	IBusModelProtSchemaDef persistence instances have CodeVis Public, meaning that any user interface or referencing schema can access it.
 */
public interface IBusModelProtSchemaDef
	extends IBusModelProtScope
{
	public static final String S_CTENANTID_INIT_VALUE = "0000000000000000000000000000000000000000000000000000000000000000";
	public static final CFDbKeyHash256 CTENANTID_INIT_VALUE = CFDbKeyHash256.fromHex( S_CTENANTID_INIT_VALUE );
	public static final String S_MINORVERSIONID_INIT_VALUE = "0000000000000000000000000000000000000000000000000000000000000000";
	public static final CFDbKeyHash256 MINORVERSIONID_INIT_VALUE = CFDbKeyHash256.fromHex( S_MINORVERSIONID_INIT_VALUE );
	public static final String NAME_INIT_VALUE = new String( "" );
	public static final String COPYRIGHTPERIOD_INIT_VALUE = new String( "2020" );
	public static final String COPYRIGHTHOLDER_INIT_VALUE = new String( "YourNameHere" );
	public static final String AUTHOREMAIL_INIT_VALUE = new String( "" );
	public static final String PROJECTURL_INIT_VALUE = new String( "" );
	public static final String PUBLISHURI_INIT_VALUE = new String( "" );
	public final static int CLASS_CODE = 0xa802;
	public final static String S_CLASS_CODE = "a802";

	public IInterNetProtMinorVersion getRequiredContainerMinorVersion();

	public void setRequiredContainerMinorVersion(ICFKeyHash256 argMinorVersionId);

	public void setRequiredContainerMinorVersion(IInterNetPubMinorVersion argObj);

	public ISecureProtTenant getRequiredOwnerCTenant();

	public void setRequiredOwnerCTenant(ICFKeyHash256 argCTenantId);

	public void setRequiredOwnerCTenant(ISecurePubTenant argObj);

	public List<IBusModelProtTable> getOptionalComponentsTables();

	public List<IBusModelProtValue> getOptionalComponentsTypes();

	public List<IBusModelProtSchemaRef> getOptionalComponentsSchemaRefs();

	public List<IBusModelProtTweak> getOptionalComponentsTweaks();

	public List<IBusModelProtSchemaRole> getOptionalComponentsRoles();

	public ICFKeyHash256 getRequiredCTenantId();
	public void setRequiredCTenantId( ICFKeyHash256 value );
	public ICFKeyHash256 getRequiredMinorVersionId();
	public void setRequiredMinorVersionId( ICFKeyHash256 value );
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
	public String getRequiredCopyrightPeriod();
	public void setRequiredCopyrightPeriod( String value );
	public String getRequiredCopyrightHolder();
	public void setRequiredCopyrightHolder( String value );
	public String getRequiredAuthorEMail();
	public void setRequiredAuthorEMail( String value );
	public String getRequiredProjectURL();
	public void setRequiredProjectURL( String value );
	public String getRequiredPublishURI();
	public void setRequiredPublishURI( String value );
	public boolean equals( Object obj );

	public int hashCode();

	public int compareTo( Object obj );

	public void set( IBusModelProtScope src );

	public void setSchemaDef( IBusModelProtSchemaDef src );

	public void set( IBusModelProtScopeH src );

	public void setSchemaDef( IBusModelProtSchemaDefH src );

	public void set( IBusModelPubScope src );

	public void setSchemaDef( IBusModelPubSchemaDef src );

	public void set( IBusModelPubScopeH src );

	public void setSchemaDef( IBusModelPubSchemaDefH src );

	public String getXmlAttrFragment();

	public String toString();
}
