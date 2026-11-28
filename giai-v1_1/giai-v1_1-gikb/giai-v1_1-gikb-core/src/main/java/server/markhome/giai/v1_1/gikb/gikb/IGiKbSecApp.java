// Description: Java 25 interface for a SecApp record declementation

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
 *	IGiKbSecApp persistence instances have CodeVis Public, meaning that any user interface or referencing schema can access it.
 */
public interface IGiKbSecApp
{
	public static final long CLUSTERID_MIN_VALUE = 0L;
	public static final int SECAPPID_MIN_VALUE = 0;
	public static final String S_INIT_CREATED_BY = "0000000000000000000000000000000000000000000000000000000000000000";
	public static final CFDbKeyHash256 INIT_CREATED_BY = CFDbKeyHash256.fromHex(S_INIT_CREATED_BY);
	public static final String S_INIT_UPDATED_BY = "0000000000000000000000000000000000000000000000000000000000000000";
	public static final CFDbKeyHash256 INIT_UPDATED_BY = CFDbKeyHash256.fromHex(S_INIT_UPDATED_BY);
	public static final long CLUSTERID_INIT_VALUE = 0L;
	public static final int SECAPPID_INIT_VALUE = 0;
	public static final String JEEMOUNTNAME_INIT_VALUE = new String( "" );
	public final static int CLASS_CODE = 0xa903;
	public final static String S_CLASS_CODE = "a903";

	public int getClassCode();

	public CFDbKeyHash256 getCreatedByUserId();

	public void setCreatedByUserId( CFDbKeyHash256 value );

	public LocalDateTime getCreatedAt();

	public void setCreatedAt( LocalDateTime value );

	public CFDbKeyHash256 getUpdatedByUserId();

	public void setUpdatedByUserId( CFDbKeyHash256 value );

	public LocalDateTime getUpdatedAt();

	public void setUpdatedAt( LocalDateTime value );

	public IGiKbSecAppPKey getPKey();
	public void setPKey(IGiKbSecAppPKey pkey );
	public IGiKbCluster getRequiredContainerCluster();

	public void setRequiredContainerCluster(long argClusterId);

	public void setRequiredContainerCluster(IGiKbCluster argObj);

	public void setRequiredContainerCluster(IGiKbProtCluster argObj);

	public void setRequiredContainerCluster(IGiKbPubCluster argObj);

	public List<IGiKbSecForm> getOptionalComponentsForm();

	public long getRequiredClusterId();

	public void setRequiredClusterId(long value);

	public int getRequiredSecAppId();

	public void setRequiredSecAppId(int value);

	public int getRequiredRevision();
	public void setRequiredRevision( int value );

	public String getRequiredJEEMountName();
	public void setRequiredJEEMountName( String value );
	public boolean equals( Object obj );

	public int hashCode();

	public int compareTo( Object obj );

	public void set( IGiKbSecApp src );

	public void setSecApp( IGiKbSecApp src );

	public void set( IGiKbSecAppH src );

	public void setSecApp( IGiKbSecAppH src );

	public void set( IGiKbProtSecApp src );

	public void setSecApp( IGiKbProtSecApp src );

	public void set( IGiKbProtSecAppH src );

	public void setSecApp( IGiKbProtSecAppH src );

	public void set( IGiKbPubSecApp src );

	public void setSecApp( IGiKbPubSecApp src );

	public void set( IGiKbPubSecAppH src );

	public void setSecApp( IGiKbPubSecAppH src );

	public String getXmlAttrFragment();

	public String toString();
}
