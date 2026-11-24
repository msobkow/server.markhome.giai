// Description: Java 25 interface for a SecSession record declementation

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
 *	IGiKbSecSession persistence instances have CodeVis Public, meaning that any user interface or referencing schema can access it.
 */
public interface IGiKbSecSession
{
	public static final UUID SECSESSIONID_INIT_VALUE = UUID.fromString( "654dbba0-eda7-11e1-aff1-0800200c9a66" );
	public static final UUID SECUSERID_INIT_VALUE = UUID.fromString( "654dbba0-eda7-11e1-aff1-0800200c9a66" );
	public static final String SECDEVNAME_INIT_VALUE = new String( "" );
	public static final LocalDateTime START_INIT_VALUE = CFXmlUtil.parseTimestamp("2020-01-01T00:00:00");
	public static final UUID SECPROXYID_INIT_VALUE = UUID.fromString( "654dbba0-eda7-11e1-aff1-0800200c9a66" );
	public final static int CLASS_CODE = 0xa90d;
	public final static String S_CLASS_CODE = "a90d";

	public int getClassCode();

	public $implCommaIJavaOptAtomType$ getPKey();
	public void setPKey($implCommaIJavaOptAtomType$ requiredSecSessionId);
	public UUID getRequiredSecSessionId();
	public void setRequiredSecSessionId( UUID value );
	public int getRequiredRevision();
	public void setRequiredRevision( int value );

	public IGiKbSecUser getRequiredContainerSecUser();

	public void setRequiredContainerSecUser(UUID argSecUserId);

	public void setRequiredContainerSecUser(IGiKbSecUser argObj);

	public void setRequiredContainerSecUser(IGiKbProtSecUser argObj);

	public void setRequiredContainerSecUser(IGiKbPubSecUser argObj);

	public IGiKbSecUser getRequiredParentSecProxy();

	public void setRequiredParentSecProxy(UUID argSecProxyId);

	public void setRequiredParentSecProxy(IGiKbSecUser argObj);

	public void setRequiredParentSecProxy(IGiKbProtSecUser argObj);

	public void setRequiredParentSecProxy(IGiKbPubSecUser argObj);

	public UUID getRequiredSecUserId();
	public void setRequiredSecUserId( UUID value );
	public String getOptionalSecDevName();
	public void setOptionalSecDevName( String value );
	public LocalDateTime getRequiredStart();
	public void setRequiredStart( LocalDateTime value );
	public LocalDateTime getOptionalFinish();
	public void setOptionalFinish( LocalDateTime value );
	public UUID getOptionalSecProxyId();
	public void setOptionalSecProxyId( UUID value );
	public boolean equals( Object obj );

	public int hashCode();

	public int compareTo( Object obj );

	public void set( IGiKbSecSession src );

	public void setSecSession( IGiKbSecSession src );

	public void set( IGiKbSecSessionH src );

	public void setSecSession( IGiKbSecSessionH src );

	public void set( IGiKbProtSecSession src );

	public void setSecSession( IGiKbProtSecSession src );

	public void set( IGiKbProtSecSessionH src );

	public void setSecSession( IGiKbProtSecSessionH src );

	public void set( IGiKbPubSecSession src );

	public void setSecSession( IGiKbPubSecSession src );

	public void set( IGiKbPubSecSessionH src );

	public void setSecSession( IGiKbPubSecSessionH src );

	public String getXmlAttrFragment();

	public String toString();
}
