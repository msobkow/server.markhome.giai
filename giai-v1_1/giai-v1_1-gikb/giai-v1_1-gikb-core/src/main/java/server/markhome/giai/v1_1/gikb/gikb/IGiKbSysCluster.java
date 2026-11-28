// Description: Java 25 interface for a SysCluster record declementation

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
 *	IGiKbSysCluster persistence instances have CodeVis Public, meaning that any user interface or referencing schema can access it.
 */
public interface IGiKbSysCluster
{
	public static final int SINGLETONID_MIN_VALUE = 1;
	public static final long CLUSTERID_MIN_VALUE = 0L;
	public static final int SINGLETONID_MAX_VALUE = 1;
	public static final int SINGLETONID_INIT_VALUE = 1;
	public static final long CLUSTERID_INIT_VALUE = 0L;
	public final static int CLASS_CODE = 0xa90f;
	public final static String S_CLASS_CODE = "a90f";

	public int getClassCode();

	public $implCommaIJavaOptAtomType$ getPKey();
	public void setPKey($implCommaIJavaOptAtomType$ requiredSingletonId);
	public int getRequiredSingletonId();
	public void setRequiredSingletonId( int value );
	public int getRequiredRevision();
	public void setRequiredRevision( int value );

	public IGiKbCluster getRequiredContainerCluster();

	public void setRequiredContainerCluster(long argClusterId);

	public void setRequiredContainerCluster(IGiKbCluster argObj);

	public void setRequiredContainerCluster(IGiKbProtCluster argObj);

	public void setRequiredContainerCluster(IGiKbPubCluster argObj);

	public long getRequiredClusterId();
	public void setRequiredClusterId( long value );
	public boolean equals( Object obj );

	public int hashCode();

	public int compareTo( Object obj );

	public void set( IGiKbSysCluster src );

	public void setSysCluster( IGiKbSysCluster src );

	public void set( IGiKbSysClusterH src );

	public void setSysCluster( IGiKbSysClusterH src );

	public void set( IGiKbProtSysCluster src );

	public void setSysCluster( IGiKbProtSysCluster src );

	public void set( IGiKbProtSysClusterH src );

	public void setSysCluster( IGiKbProtSysClusterH src );

	public void set( IGiKbPubSysCluster src );

	public void setSysCluster( IGiKbPubSysCluster src );

	public void set( IGiKbPubSysClusterH src );

	public void setSysCluster( IGiKbPubSysClusterH src );

	public String getXmlAttrFragment();

	public String toString();
}
