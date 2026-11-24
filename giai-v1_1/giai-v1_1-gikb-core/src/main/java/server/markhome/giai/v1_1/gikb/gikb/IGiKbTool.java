// Description: Java 25 interface for a Tool record declementation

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
 *	IGiKbTool persistence instances have CodeVis Public, meaning that any user interface or referencing schema can access it.
 */
public interface IGiKbTool
{
	public static final short ID_MIN_VALUE = (short)0;
	public static final short REPLACESID_MIN_VALUE = (short)0;
	public static final short ID_MAX_VALUE = (short)32767;
	public static final short REPLACESID_MAX_VALUE = (short)32767;
	public static final short ID_INIT_VALUE = (short)0;
	public static final String NAME_INIT_VALUE = new String( "" );
	public static final short REPLACESID_INIT_VALUE = (short)0;
	public final static int CLASS_CODE = 0xa927;
	public final static String S_CLASS_CODE = "a927";

	public int getClassCode();

	public $implCommaIJavaOptAtomType$ getPKey();
	public void setPKey($implCommaIJavaOptAtomType$ requiredId);
	public short getRequiredId();
	public void setRequiredId( short value );
	public int getRequiredRevision();
	public void setRequiredRevision( int value );

	public IGiKbTool getOptionalLookupReplaces();

	public void setOptionalLookupReplaces(Short argReplacesId);

	public void setOptionalLookupReplaces(IGiKbTool argObj);

	public void setOptionalLookupReplaces(IGiKbProtTool argObj);

	public void setOptionalLookupReplaces(IGiKbPubTool argObj);

	public String getRequiredName();
	public void setRequiredName( String value );
	public Short getOptionalReplacesId();
	public void setOptionalReplacesId( Short value );
	public boolean getRequiredIsSupported();
	public void setRequiredIsSupported( boolean value );
	public boolean equals( Object obj );

	public int hashCode();

	public int compareTo( Object obj );

	public void set( IGiKbTool src );

	public void setTool( IGiKbTool src );

	public void set( IGiKbToolH src );

	public void setTool( IGiKbToolH src );

	public void set( IGiKbProtTool src );

	public void setTool( IGiKbProtTool src );

	public void set( IGiKbProtToolH src );

	public void setTool( IGiKbProtToolH src );

	public void set( IGiKbPubTool src );

	public void setTool( IGiKbPubTool src );

	public void set( IGiKbPubToolH src );

	public void setTool( IGiKbPubToolH src );

	public String getXmlAttrFragment();

	public String toString();
}
