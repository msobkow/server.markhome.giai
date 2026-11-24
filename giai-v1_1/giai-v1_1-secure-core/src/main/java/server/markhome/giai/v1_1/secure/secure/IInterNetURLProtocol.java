// Description: Java 25 interface for a URLProtocol record declementation

/*
 *	server.markhome.giai.InterNet
 *
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow
 *	
 *	Guided Intelligence Architecture Implementation Internet Essentials
 *	
 *	This file is part of Guided Intelligence Architecture Implementation.
 *	
 *	Licensed under the Apache License, Version 2.0 (the "License"); you may not use this
 *	file except in compliance with the License.  You may obtain a copy of the License at
 *	
 *	http://www.apache.org/licenses/LICENSE-2.0
 *	
 *	Guided Intelligence Architecture Implementation InterNet Essentials is distributed in
 *	the hope that it will be useful, but WITHOUT ANY WARRANTY; without even the implied
 *	warranty of MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE express or implied unless
 *	required by Canadian Software Standards or International Law or Treaties.
 *	
 */

package server.markhome.giai.v1_1.secure.secure;

import java.io.Serializable;
import java.math.*;
import java.time.*;
import java.util.*;
import org.apache.commons.codec.binaryCFCore64;
import org.apache.commons.text.StringEscapeUtils;
import server.markhome.cf.*;
import server.markhome.cf.dbutil.*;
import server.markhome.cf.CFXmlUtil;

import server.markhome.giai.v1_1.internet.internetprotobj.*;

/**
 *	IInterNetURLProtocol persistence instances have CodeVis Public, meaning that any user interface or referencing schema can access it.
 */
public interface IInterNetURLProtocol
{
	public static final int URLPROTOCOLID_MIN_VALUE = 0;
	public static final String S_INIT_CREATED_BY = "0000000000000000000000000000000000000000000000000000000000000000";
	public static final CFDbKeyHash256 INIT_CREATED_BY = CFDbKeyHash256.fromHex(S_INIT_CREATED_BY);
	public static final String S_INIT_UPDATED_BY = "0000000000000000000000000000000000000000000000000000000000000000";
	public static final CFDbKeyHash256 INIT_UPDATED_BY = CFDbKeyHash256.fromHex(S_INIT_UPDATED_BY);
	public static final int URLPROTOCOLID_INIT_VALUE = 0;
	public static final String NAME_INIT_VALUE = new String( "" );
	public static final String DESCRIPTION_INIT_VALUE = new String( "" );
	public final static boolean ISSECURE_INIT_VALUE = false;
	public final static int CLASS_CODE = 0xa109;
	public final static String S_CLASS_CODE = "a109";

	public int getClassCode();

	public CFDbKeyHash256 getCreatedByUserId();

	public void setCreatedByUserId( CFDbKeyHash256 value );

	public LocalDateTime getCreatedAt();

	public void setCreatedAt( LocalDateTime value );

	public CFDbKeyHash256 getUpdatedByUserId();

	public void setUpdatedByUserId( CFDbKeyHash256 value );

	public LocalDateTime getUpdatedAt();

	public void setUpdatedAt( LocalDateTime value );

	public $implCommaIJavaOptAtomType$ getPKey();
	public void setPKey($implCommaIJavaOptAtomType$ requiredURLProtocolId);
	public int getRequiredURLProtocolId();
	public void setRequiredURLProtocolId( int value );
	public int getRequiredRevision();
	public void setRequiredRevision( int value );

	public String getRequiredName();
	public void setRequiredName( String value );
	public String getRequiredDescription();
	public void setRequiredDescription( String value );
	public boolean getRequiredIsSecure();
	public void setRequiredIsSecure( boolean value );
	public boolean equals( Object obj );

	public int hashCode();

	public int compareTo( Object obj );

	public void set( IInterNetURLProtocol src );

	public void setURLProtocol( IInterNetURLProtocol src );

	public void set( IInterNetURLProtocolH src );

	public void setURLProtocol( IInterNetURLProtocolH src );

	public void set( IInterNetProtURLProtocol src );

	public void setURLProtocol( IInterNetProtURLProtocol src );

	public void set( IInterNetProtURLProtocolH src );

	public void setURLProtocol( IInterNetProtURLProtocolH src );

	public void set( IInterNetPubURLProtocol src );

	public void setURLProtocol( IInterNetPubURLProtocol src );

	public void set( IInterNetPubURLProtocolH src );

	public void setURLProtocol( IInterNetPubURLProtocolH src );

	public String getXmlAttrFragment();

	public String toString();
}
