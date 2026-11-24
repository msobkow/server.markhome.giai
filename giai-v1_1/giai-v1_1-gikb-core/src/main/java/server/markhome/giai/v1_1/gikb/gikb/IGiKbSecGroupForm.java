// Description: Java 25 interface for a SecGroupForm record declementation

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
 *	IGiKbSecGroupForm persistence instances have CodeVis Public, meaning that any user interface or referencing schema can access it.
 */
public interface IGiKbSecGroupForm
{
	public static final long CLUSTERID_MIN_VALUE = 0L;
	public static final long SECGROUPFORMID_MIN_VALUE = 0L;
	public static final int SECGROUPID_MIN_VALUE = 0;
	public static final int SECAPPID_MIN_VALUE = 0;
	public static final int SECFORMID_MIN_VALUE = 0;
	public static final String S_INIT_CREATED_BY = "0000000000000000000000000000000000000000000000000000000000000000";
	public static final CFDbKeyHash256 INIT_CREATED_BY = CFDbKeyHash256.fromHex(S_INIT_CREATED_BY);
	public static final String S_INIT_UPDATED_BY = "0000000000000000000000000000000000000000000000000000000000000000";
	public static final CFDbKeyHash256 INIT_UPDATED_BY = CFDbKeyHash256.fromHex(S_INIT_UPDATED_BY);
	public static final long CLUSTERID_INIT_VALUE = 0L;
	public static final long SECGROUPFORMID_INIT_VALUE = 0L;
	public static final int SECGROUPID_INIT_VALUE = 0;
	public static final int SECAPPID_INIT_VALUE = 0;
	public static final int SECFORMID_INIT_VALUE = 0;
	public final static int CLASS_CODE = 0xa90a;
	public final static String S_CLASS_CODE = "a90a";

	public int getClassCode();

	public CFDbKeyHash256 getCreatedByUserId();

	public void setCreatedByUserId( CFDbKeyHash256 value );

	public LocalDateTime getCreatedAt();

	public void setCreatedAt( LocalDateTime value );

	public CFDbKeyHash256 getUpdatedByUserId();

	public void setUpdatedByUserId( CFDbKeyHash256 value );

	public LocalDateTime getUpdatedAt();

	public void setUpdatedAt( LocalDateTime value );

	public IGiKbSecGroupFormPKey getPKey();
	public void setPKey(IGiKbSecGroupFormPKey pkey );
	public IGiKbCluster getRequiredOwnerCluster();

	public void setRequiredOwnerCluster(long argClusterId);

	public void setRequiredOwnerCluster(IGiKbCluster argObj);

	public void setRequiredOwnerCluster(IGiKbProtCluster argObj);

	public void setRequiredOwnerCluster(IGiKbPubCluster argObj);

	public long getRequiredClusterId();

	public void setRequiredClusterId(long value);

	public long getRequiredSecGroupFormId();

	public void setRequiredSecGroupFormId(long value);

	public int getRequiredRevision();
	public void setRequiredRevision( int value );

	public IGiKbSecGroup getRequiredContainerGroup();

	public void setRequiredContainerGroup(long argClusterId,
		int argSecGroupId);

	public void setRequiredContainerGroup(IGiKbSecGroup argObj);

	public void setRequiredContainerGroup(IGiKbProtSecGroup argObj);

	public void setRequiredContainerGroup(IGiKbPubSecGroup argObj);

	public IGiKbSecApp getRequiredParentApp();

	public void setRequiredParentApp(long argClusterId,
		int argSecAppId);

	public void setRequiredParentApp(IGiKbSecApp argObj);

	public void setRequiredParentApp(IGiKbProtSecApp argObj);

	public void setRequiredParentApp(IGiKbPubSecApp argObj);

	public IGiKbSecForm getRequiredParentForm();

	public void setRequiredParentForm(long argClusterId,
		int argSecFormId);

	public void setRequiredParentForm(IGiKbSecForm argObj);

	public void setRequiredParentForm(IGiKbProtSecForm argObj);

	public void setRequiredParentForm(IGiKbPubSecForm argObj);

	public int getRequiredSecGroupId();
	public void setRequiredSecGroupId( int value );
	public int getRequiredSecAppId();
	public void setRequiredSecAppId( int value );
	public int getRequiredSecFormId();
	public void setRequiredSecFormId( int value );
	public boolean equals( Object obj );

	public int hashCode();

	public int compareTo( Object obj );

	public void set( IGiKbSecGroupForm src );

	public void setSecGroupForm( IGiKbSecGroupForm src );

	public void set( IGiKbSecGroupFormH src );

	public void setSecGroupForm( IGiKbSecGroupFormH src );

	public void set( IGiKbProtSecGroupForm src );

	public void setSecGroupForm( IGiKbProtSecGroupForm src );

	public void set( IGiKbProtSecGroupFormH src );

	public void setSecGroupForm( IGiKbProtSecGroupFormH src );

	public void set( IGiKbPubSecGroupForm src );

	public void setSecGroupForm( IGiKbPubSecGroupForm src );

	public void set( IGiKbPubSecGroupFormH src );

	public void setSecGroupForm( IGiKbPubSecGroupFormH src );

	public String getXmlAttrFragment();

	public String toString();
}
