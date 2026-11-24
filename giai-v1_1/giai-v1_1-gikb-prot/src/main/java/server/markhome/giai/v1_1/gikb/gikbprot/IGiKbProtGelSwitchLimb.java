// Description: Java 25 protected interface for a GelSwitchLimb record implementation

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

package server.markhome.giai.v1_1.gikb.gikbprot;

import java.io.Serializable;
import java.math.*;
import java.time.*;
import java.util.*;
import org.apache.commons.codec.binaryCFCore64;
import org.apache.commons.text.StringEscapeUtils;
import server.markhome.cf.*;
import server.markhome.cf.dbutil.*;
import server.markhome.cf.CFXmlUtil;
import server.markhome.giai.v1_1.gikb.gikbpub.*;
import server.markhome.giai.v1_1.gikb.gikbpubobj.*;
import server.markhome.giai.v1_1.gikb.gikbprotobj.*;

/**
 *	IGiKbProtGelSwitchLimb persistence instances have CodeVis Public, meaning that any user interface or referencing schema can access it.
 */
public interface IGiKbProtGelSwitchLimb
{
	public static final long TENANTID_MIN_VALUE = 0L;
	public static final long GELCACHEID_MIN_VALUE = 0L;
	public static final long GELINSTID_MIN_VALUE = 0L;
	public static final long TENANTID_INIT_VALUE = 0L;
	public static final long GELCACHEID_INIT_VALUE = 0L;
	public static final long GELINSTID_INIT_VALUE = 0L;
	public static final String LIMBNAME_INIT_VALUE = new String( "" );
	public static final String LIMBEXPANSION_INIT_VALUE = new String( "" );
	public final static int CLASS_CODE = 0xa91f;
	public final static String S_CLASS_CODE = "a91f";

	public int getClassCode();

	public IGiKbProtGelSwitchLimbPKey getPKey();
	public void setPKey(IGiKbProtGelSwitchLimbPKey pkey );
	public IGiKbProtGelSwitch getRequiredParentSwitch();

	public void setRequiredParentSwitch(long argTenantId,
		long argGelCacheId,
		long argGelInstId);


	public void setRequiredParentSwitch(IGiKbProtGelSwitch argObj);

	public void setRequiredParentSwitch(IGiKbPubGelSwitch argObj);

	public IGiKbProtTenant getRequiredOwnerTenant();

	public void setRequiredOwnerTenant(long argTenantId);


	public void setRequiredOwnerTenant(IGiKbProtTenant argObj);

	public void setRequiredOwnerTenant(IGiKbPubTenant argObj);

	public long getRequiredTenantId();

	public void setRequiredTenantId(long value);

	public long getRequiredGelCacheId();

	public void setRequiredGelCacheId(long value);

	public long getRequiredGelInstId();

	public void setRequiredGelInstId(long value);

	public String getRequiredLimbName();

	public void setRequiredLimbName(String value);

	public int getRequiredRevision();
	public void setRequiredRevision( int value );

	public String getRequiredLimbExpansion();
	public void setRequiredLimbExpansion( String value );
	public boolean equals( Object obj );

	public int hashCode();

	public int compareTo( Object obj );

	public void set( IGiKbProtGelSwitchLimb src );

	public void setGelSwitchLimb( IGiKbProtGelSwitchLimb src );

	public void set( IGiKbProtGelSwitchLimbH src );

	public void setGelSwitchLimb( IGiKbProtGelSwitchLimbH src );

	public void set( IGiKbPubGelSwitchLimb src );

	public void setGelSwitchLimb( IGiKbPubGelSwitchLimb src );

	public void set( IGiKbPubGelSwitchLimbH src );

	public void setGelSwitchLimb( IGiKbPubGelSwitchLimbH src );

	public String getXmlAttrFragment();

	public String toString();
}
