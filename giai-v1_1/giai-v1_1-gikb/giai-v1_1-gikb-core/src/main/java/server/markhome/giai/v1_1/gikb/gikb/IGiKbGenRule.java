// Description: Java 25 interface for a GenRule record declementation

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
 *	IGiKbGenRule persistence instances have CodeVis Public, meaning that any user interface or referencing schema can access it.
 */
public interface IGiKbGenRule
	extends IGiKbGenItem
{
	public static final long BODYTENANTID_MIN_VALUE = 0L;
	public static final long BODYGELCACHEID_MIN_VALUE = 0L;
	public static final long BODYGELID_MIN_VALUE = 0L;
	public static final String DEFINEDNEAR_INIT_VALUE = new String( "internal" );
	public static final String BODY_INIT_VALUE = new String( "" );
	public static final long BODYTENANTID_INIT_VALUE = 0L;
	public static final long BODYGELCACHEID_INIT_VALUE = 0L;
	public static final long BODYGELID_INIT_VALUE = 0L;
	public final static int CLASS_CODE = 0xa923;
	public final static String S_CLASS_CODE = "a923";

	public IGiKbGelExecutable getOptionalComponentsBodyGel();

	public String getRequiredDefinedNear();
	public void setRequiredDefinedNear( String value );
	public String getRequiredBody();
	public void setRequiredBody( String value );
	public Long getOptionalBodyTenantId();
	public void setOptionalBodyTenantId( Long value );
	public Long getOptionalBodyGelCacheId();
	public void setOptionalBodyGelCacheId( Long value );
	public Long getOptionalBodyGelId();
	public void setOptionalBodyGelId( Long value );
	public boolean equals( Object obj );

	public int hashCode();

	public int compareTo( Object obj );

	public void set( IGiKbGenItem src );

	public void setGenRule( IGiKbGenRule src );

	public void set( IGiKbGenItemH src );

	public void setGenRule( IGiKbGenRuleH src );

	public void set( IGiKbProtGenItem src );

	public void setGenRule( IGiKbProtGenRule src );

	public void set( IGiKbProtGenItemH src );

	public void setGenRule( IGiKbProtGenRuleH src );

	public void set( IGiKbPubGenItem src );

	public void setGenRule( IGiKbPubGenRule src );

	public void set( IGiKbPubGenItemH src );

	public void setGenRule( IGiKbPubGenRuleH src );

	public String getXmlAttrFragment();

	public String toString();
}
