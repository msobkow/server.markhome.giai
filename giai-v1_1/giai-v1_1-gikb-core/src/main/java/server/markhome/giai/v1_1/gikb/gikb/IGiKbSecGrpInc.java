// Description: Java 25 interface for a SecGrpInc record declementation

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
 *	IGiKbSecGrpInc persistence instances have CodeVis Public, meaning that any user interface or referencing schema can access it.
 */
public interface IGiKbSecGrpInc
{
	public static final long CLUSTERID_MIN_VALUE = 0L;
	public static final long SECGRPINCID_MIN_VALUE = 0L;
	public static final int SECGROUPID_MIN_VALUE = 0;
	public static final int INCLUDEGROUPID_MIN_VALUE = 0;
	public static final String S_INIT_CREATED_BY = "0000000000000000000000000000000000000000000000000000000000000000";
	public static final CFDbKeyHash256 INIT_CREATED_BY = CFDbKeyHash256.fromHex(S_INIT_CREATED_BY);
	public static final String S_INIT_UPDATED_BY = "0000000000000000000000000000000000000000000000000000000000000000";
	public static final CFDbKeyHash256 INIT_UPDATED_BY = CFDbKeyHash256.fromHex(S_INIT_UPDATED_BY);
	public static final long CLUSTERID_INIT_VALUE = 0L;
	public static final long SECGRPINCID_INIT_VALUE = 0L;
	public static final int SECGROUPID_INIT_VALUE = 0;
	public static final int INCLUDEGROUPID_INIT_VALUE = 0;
	public final static int CLASS_CODE = 0xa90b;
	public final static String S_CLASS_CODE = "a90b";

	public int getClassCode();

	public CFDbKeyHash256 getCreatedByUserId();

	public void setCreatedByUserId( CFDbKeyHash256 value );

	public LocalDateTime getCreatedAt();

	public void setCreatedAt( LocalDateTime value );

	public CFDbKeyHash256 getUpdatedByUserId();

	public void setUpdatedByUserId( CFDbKeyHash256 value );

	public LocalDateTime getUpdatedAt();

	public void setUpdatedAt( LocalDateTime value );

	public IGiKbSecGrpIncPKey getPKey();
	public void setPKey(IGiKbSecGrpIncPKey pkey );
	public IGiKbCluster getRequiredOwnerCluster();

	public void setRequiredOwnerCluster(long argClusterId);

	public void setRequiredOwnerCluster(IGiKbCluster argObj);

	public void setRequiredOwnerCluster(IGiKbProtCluster argObj);

	public void setRequiredOwnerCluster(IGiKbPubCluster argObj);

	public long getRequiredClusterId();

	public void setRequiredClusterId(long value);

	public long getRequiredSecGrpIncId();

	public void setRequiredSecGrpIncId(long value);

	public int getRequiredRevision();
	public void setRequiredRevision( int value );

	public IGiKbSecGroup getRequiredContainerGroup();

	public void setRequiredContainerGroup(long argClusterId,
		int argSecGroupId);

	public void setRequiredContainerGroup(IGiKbSecGroup argObj);

	public void setRequiredContainerGroup(IGiKbProtSecGroup argObj);

	public void setRequiredContainerGroup(IGiKbPubSecGroup argObj);

	public IGiKbSecGroup getRequiredParentSubGroup();

	public void setRequiredParentSubGroup(long argClusterId,
		int argIncludeGroupId);

	public void setRequiredParentSubGroup(IGiKbSecGroup argObj);

	public void setRequiredParentSubGroup(IGiKbProtSecGroup argObj);

	public void setRequiredParentSubGroup(IGiKbPubSecGroup argObj);

	public int getRequiredSecGroupId();
	public void setRequiredSecGroupId( int value );
	public int getRequiredIncludeGroupId();
	public void setRequiredIncludeGroupId( int value );
	public boolean equals( Object obj );

	public int hashCode();

	public int compareTo( Object obj );

	public void set( IGiKbSecGrpInc src );

	public void setSecGrpInc( IGiKbSecGrpInc src );

	public void set( IGiKbSecGrpIncH src );

	public void setSecGrpInc( IGiKbSecGrpIncH src );

	public void set( IGiKbProtSecGrpInc src );

	public void setSecGrpInc( IGiKbProtSecGrpInc src );

	public void set( IGiKbProtSecGrpIncH src );

	public void setSecGrpInc( IGiKbProtSecGrpIncH src );

	public void set( IGiKbPubSecGrpInc src );

	public void setSecGrpInc( IGiKbPubSecGrpInc src );

	public void set( IGiKbPubSecGrpIncH src );

	public void setSecGrpInc( IGiKbPubSecGrpIncH src );

	public String getXmlAttrFragment();

	public String toString();
}
