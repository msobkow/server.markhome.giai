// Description: Java 25 interface for a GenItem record declementation

/*
 *	server.markhome.giai.GiKb
 *
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow
 *	
 *	Guided Intelligence Architecture Implementation 1.1 Fractal GiKb
 *	
 *	Copyright 2016-2027 Mark Stephen Sobkow
 *	
 *	This file is part of the Guided Intelligence Architecture Implementation 1.1 Fractal GiKb.
 *	
 *	Guided Intelligence Architecture Implementation Fractal GiKb is available under dual commercial
 *	license from Mark Stephen Sobkow, or under the terms of the GNU General Public License, Version 3
 *	or later with classpath exception.
 *	
 *	Yorkton Code Fractal GiKb is free software: you can redistribute it and/or
 *	modify it under the terms of the GNU General Public License as published by the Free
 *	Software Foundation, either version 3 of the License, or (at your option) any later version.
 *	
 *	Guided Intelligence Architecture Implementation Fractal GiKb is distributed in the hope that it will be useful,
 *	but WITHOUT ANY WARRANTY; without even the implied warranty of MERCHANTABILITY or FITNESS FOR A
 *	PARTICULAR PURPOSE express or implied unless required by Canadian Software Standards or
 *	International Law and Treaties.
 *	
 *	You should have received a copy of the GNU General Public License along with
 *	Guided Intelligence Architecture Implementation Fractal GiKb.  If not, see https://www.gnu.org/licenses/.
 *	
 *	If you wish to modify and use this code without publishing your changes,
 *	or integrate it with proprietary code, please contact Mark Stephen Sobkow
 *	for a commercial license at mark.sobkow@gmail.com
 */

package server.markhome.giai.v1_1.gikb.gikb;

import java.io.Serializable;
import java.math.*;
import java.time.*;
import java.util.*;
import org.apache.commons.codec.binaryCFCore64;
import org.apache.commons.text.StringEscapeUtils;
import server.markhome.cf.*;
import server.markhome.cf.dbutil.*;
import server.markhome.cf.CFXmlUtil;

import server.markhome.giai.v1_1.gikb.gikbprotobj.*;

/**
 *	IGiKbGenItem persistence instances have CodeVis Public, meaning that any user interface or referencing schema can access it.
 */
public interface IGiKbGenItem
{
	public static final long TENANTID_MIN_VALUE = 0L;
	public static final long CARTRIDGEID_MIN_VALUE = 0L;
	public static final long ITEMID_MIN_VALUE = 0L;
	public static final short RULETYPEID_MIN_VALUE = (short)0;
	public static final short TOOLSETID_MIN_VALUE = (short)0;
	public static final short SCOPEDEFID_MIN_VALUE = (short)0;
	public static final short GENDEFID_MIN_VALUE = (short)0;
	public static final long GELEXECUTABLETENANTID_MIN_VALUE = 0L;
	public static final long GELEXECUTABLEGELCACHEID_MIN_VALUE = 0L;
	public static final long GELEXECUTABLEID_MIN_VALUE = 0L;
	public static final long PROBETENANTID_MIN_VALUE = 0L;
	public static final long PROBECARTRIDGEID_MIN_VALUE = 0L;
	public static final long PROBEGENITEMID_MIN_VALUE = 0L;
	public static final long ITEMID_MAX_VALUE = 2147483647L;
	public static final short RULETYPEID_MAX_VALUE = (short)32767;
	public static final short TOOLSETID_MAX_VALUE = (short)32767;
	public static final short SCOPEDEFID_MAX_VALUE = (short)32767;
	public static final short GENDEFID_MAX_VALUE = (short)32767;
	public static final long PROBEGENITEMID_MAX_VALUE = 2147483647L;
	public static final long TENANTID_INIT_VALUE = 0L;
	public static final long CARTRIDGEID_INIT_VALUE = 0L;
	public static final long ITEMID_INIT_VALUE = 0L;
	public static final short RULETYPEID_INIT_VALUE = (short)0;
	public static final String NAME_INIT_VALUE = new String( "" );
	public static final short TOOLSETID_INIT_VALUE = (short)0;
	public static final short SCOPEDEFID_INIT_VALUE = (short)0;
	public static final short GENDEFID_INIT_VALUE = (short)0;
	public static final long GELEXECUTABLETENANTID_INIT_VALUE = 0L;
	public static final long GELEXECUTABLEGELCACHEID_INIT_VALUE = 0L;
	public static final long GELEXECUTABLEID_INIT_VALUE = 0L;
	public static final long PROBETENANTID_INIT_VALUE = 0L;
	public static final long PROBECARTRIDGEID_INIT_VALUE = 0L;
	public static final long PROBEGENITEMID_INIT_VALUE = 0L;
	public final static int CLASS_CODE = 0xa920;
	public final static String S_CLASS_CODE = "a920";

	public int getClassCode();

	public IGiKbGenItemPKey getPKey();
	public void setPKey(IGiKbGenItemPKey pkey );
	public IGiKbTenant getRequiredOwnerTenant();

	public void setRequiredOwnerTenant(long argTenantId);

	public void setRequiredOwnerTenant(IGiKbTenant argObj);

	public void setRequiredOwnerTenant(IGiKbProtTenant argObj);

	public void setRequiredOwnerTenant(IGiKbPubTenant argObj);

	public IGiKbRuleCart getRequiredContainerCartridge();

	public void setRequiredContainerCartridge(long argTenantId,
		long argCartridgeId);

	public void setRequiredContainerCartridge(IGiKbRuleCart argObj);

	public void setRequiredContainerCartridge(IGiKbProtRuleCart argObj);

	public void setRequiredContainerCartridge(IGiKbPubRuleCart argObj);

	public long getRequiredTenantId();

	public void setRequiredTenantId(long value);

	public long getRequiredCartridgeId();

	public void setRequiredCartridgeId(long value);

	public long getRequiredItemId();

	public void setRequiredItemId(long value);

	public int getRequiredRevision();
	public void setRequiredRevision( int value );

	public IGiKbRuleType getRequiredLookupRuleType();

	public void setRequiredLookupRuleType(short argRuleTypeId);

	public void setRequiredLookupRuleType(IGiKbRuleType argObj);

	public void setRequiredLookupRuleType(IGiKbProtRuleType argObj);

	public void setRequiredLookupRuleType(IGiKbPubRuleType argObj);

	public IGiKbToolSet getRequiredLookupToolSet();

	public void setRequiredLookupToolSet(short argToolSetId);

	public void setRequiredLookupToolSet(IGiKbToolSet argObj);

	public void setRequiredLookupToolSet(IGiKbProtToolSet argObj);

	public void setRequiredLookupToolSet(IGiKbPubToolSet argObj);

	public IGiKbDefClass getOptionalLookupScopeDef();

	public void setOptionalLookupScopeDef(Short argScopeDefId);

	public void setOptionalLookupScopeDef(IGiKbDefClass argObj);

	public void setOptionalLookupScopeDef(IGiKbProtDefClass argObj);

	public void setOptionalLookupScopeDef(IGiKbPubDefClass argObj);

	public IGiKbDefClass getRequiredLookupGenDef();

	public void setRequiredLookupGenDef(short argGenDefId);

	public void setRequiredLookupGenDef(IGiKbDefClass argObj);

	public void setRequiredLookupGenDef(IGiKbProtDefClass argObj);

	public void setRequiredLookupGenDef(IGiKbPubDefClass argObj);

	public IGiKbGenItem getOptionalLookupProbe();

	public void setOptionalLookupProbe(Long argProbeTenantId,
		Long argProbeCartridgeId,
		Long argProbeGenItemId);

	public void setOptionalLookupProbe(IGiKbGenItem argObj);

	public void setOptionalLookupProbe(IGiKbProtGenItem argObj);

	public void setOptionalLookupProbe(IGiKbPubGenItem argObj);

	public IGiKbGelExecutable getOptionalComponentsGelExec();

	public short getRequiredRuleTypeId();
	public void setRequiredRuleTypeId( short value );
	public String getRequiredName();
	public void setRequiredName( String value );
	public short getRequiredToolSetId();
	public void setRequiredToolSetId( short value );
	public Short getOptionalScopeDefId();
	public void setOptionalScopeDefId( Short value );
	public short getRequiredGenDefId();
	public void setRequiredGenDefId( short value );
	public Long getOptionalGelExecutableTenantId();
	public void setOptionalGelExecutableTenantId( Long value );
	public Long getOptionalGelExecutableGelCacheId();
	public void setOptionalGelExecutableGelCacheId( Long value );
	public Long getOptionalGelExecutableId();
	public void setOptionalGelExecutableId( Long value );
	public Long getOptionalProbeTenantId();
	public void setOptionalProbeTenantId( Long value );
	public Long getOptionalProbeCartridgeId();
	public void setOptionalProbeCartridgeId( Long value );
	public Long getOptionalProbeGenItemId();
	public void setOptionalProbeGenItemId( Long value );
	public boolean equals( Object obj );

	public int hashCode();

	public int compareTo( Object obj );

	public void set( IGiKbGenItem src );

	public void setGenItem( IGiKbGenItem src );

	public void set( IGiKbGenItemH src );

	public void setGenItem( IGiKbGenItemH src );

	public void set( IGiKbProtGenItem src );

	public void setGenItem( IGiKbProtGenItem src );

	public void set( IGiKbProtGenItemH src );

	public void setGenItem( IGiKbProtGenItemH src );

	public void set( IGiKbPubGenItem src );

	public void setGenItem( IGiKbPubGenItem src );

	public void set( IGiKbPubGenItemH src );

	public void setGenItem( IGiKbPubGenItemH src );

	public String getXmlAttrFragment();

	public String toString();
}
