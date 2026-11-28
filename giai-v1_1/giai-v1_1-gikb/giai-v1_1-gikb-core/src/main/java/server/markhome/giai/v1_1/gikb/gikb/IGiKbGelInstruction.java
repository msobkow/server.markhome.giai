// Description: Java 25 interface for a GelInstruction record declementation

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
 *	IGiKbGelInstruction persistence instances have CodeVis Public, meaning that any user interface or referencing schema can access it.
 */
public interface IGiKbGelInstruction
{
	public static final long TENANTID_MIN_VALUE = 0L;
	public static final long GELCACHEID_MIN_VALUE = 0L;
	public static final long GELINSTID_MIN_VALUE = 0L;
	public static final long CHAININSTTENANTID_MIN_VALUE = 0L;
	public static final long CHAININSTGELCACHEID_MIN_VALUE = 0L;
	public static final long CHAININSTGELINSTID_MIN_VALUE = 0L;
	public static final long TENANTID_INIT_VALUE = 0L;
	public static final long GELCACHEID_INIT_VALUE = 0L;
	public static final long GELINSTID_INIT_VALUE = 0L;
	public static final long CHAININSTTENANTID_INIT_VALUE = 0L;
	public static final long CHAININSTGELCACHEID_INIT_VALUE = 0L;
	public static final long CHAININSTGELINSTID_INIT_VALUE = 0L;
	public static final String SOURCETEXT_INIT_VALUE = new String( "" );
	public final static int CLASS_CODE = 0xa916;
	public final static String S_CLASS_CODE = "a916";

	public int getClassCode();

	public IGiKbGelInstructionPKey getPKey();
	public void setPKey(IGiKbGelInstructionPKey pkey );
	public IGiKbTenant getRequiredOwnerTenant();

	public void setRequiredOwnerTenant(long argTenantId);

	public void setRequiredOwnerTenant(IGiKbTenant argObj);

	public void setRequiredOwnerTenant(IGiKbProtTenant argObj);

	public void setRequiredOwnerTenant(IGiKbPubTenant argObj);

	public IGiKbGelCache getRequiredContainerGelCache();

	public void setRequiredContainerGelCache(long argTenantId,
		long argGelCacheId);

	public void setRequiredContainerGelCache(IGiKbGelCache argObj);

	public void setRequiredContainerGelCache(IGiKbProtGelCache argObj);

	public void setRequiredContainerGelCache(IGiKbPubGelCache argObj);

	public long getRequiredTenantId();

	public void setRequiredTenantId(long value);

	public long getRequiredGelCacheId();

	public void setRequiredGelCacheId(long value);

	public long getRequiredGelInstId();

	public void setRequiredGelInstId(long value);

	public int getRequiredRevision();
	public void setRequiredRevision( int value );

	public IGiKbGelInstruction getOptionalLookupChainInst();

	public void setOptionalLookupChainInst(Long argChainInstTenantId,
		Long argChainInstGelCacheId,
		Long argChainInstGelInstId);

	public void setOptionalLookupChainInst(IGiKbGelInstruction argObj);

	public void setOptionalLookupChainInst(IGiKbProtGelInstruction argObj);

	public void setOptionalLookupChainInst(IGiKbPubGelInstruction argObj);

	public Long getOptionalChainInstTenantId();
	public void setOptionalChainInstTenantId( Long value );
	public Long getOptionalChainInstGelCacheId();
	public void setOptionalChainInstGelCacheId( Long value );
	public Long getOptionalChainInstGelInstId();
	public void setOptionalChainInstGelInstId( Long value );
	public String getRequiredSourceText();
	public void setRequiredSourceText( String value );
	public boolean equals( Object obj );

	public int hashCode();

	public int compareTo( Object obj );

	public void set( IGiKbGelInstruction src );

	public void setGelInstruction( IGiKbGelInstruction src );

	public void set( IGiKbGelInstructionH src );

	public void setGelInstruction( IGiKbGelInstructionH src );

	public void set( IGiKbProtGelInstruction src );

	public void setGelInstruction( IGiKbProtGelInstruction src );

	public void set( IGiKbProtGelInstructionH src );

	public void setGelInstruction( IGiKbProtGelInstructionH src );

	public void set( IGiKbPubGelInstruction src );

	public void setGelInstruction( IGiKbPubGelInstruction src );

	public void set( IGiKbPubGelInstructionH src );

	public void setGelInstruction( IGiKbPubGelInstructionH src );

	public String getXmlAttrFragment();

	public String toString();
}
