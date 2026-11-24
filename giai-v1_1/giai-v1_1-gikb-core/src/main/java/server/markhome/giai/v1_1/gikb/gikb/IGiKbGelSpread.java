// Description: Java 25 interface for a GelSpread record declementation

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
 *	IGiKbGelSpread persistence instances have CodeVis Public, meaning that any user interface or referencing schema can access it.
 */
public interface IGiKbGelSpread
	extends IGiKbGelInstruction
{
	public static final String ITERATORNAME_INIT_VALUE = new String( "" );
	public static final String EXPANDBETWEEN_INIT_VALUE = new String( "" );
	public static final String EXPANDBEFORE_INIT_VALUE = new String( "" );
	public static final String EXPANDFIRST_INIT_VALUE = new String( "" );
	public static final String EXPANDEACH_INIT_VALUE = new String( "" );
	public static final String EXPANDLAST_INIT_VALUE = new String( "" );
	public static final String EXPANDLONE_INIT_VALUE = new String( "" );
	public static final String EXPANDEMPTY_INIT_VALUE = new String( "" );
	public static final String EXPANDAFTER_INIT_VALUE = new String( "" );
	public final static int CLASS_CODE = 0xa918;
	public final static String S_CLASS_CODE = "a918";

	public String getRequiredIteratorName();
	public void setRequiredIteratorName( String value );
	public String getOptionalExpandBetween();
	public void setOptionalExpandBetween( String value );
	public String getOptionalExpandBefore();
	public void setOptionalExpandBefore( String value );
	public String getOptionalExpandFirst();
	public void setOptionalExpandFirst( String value );
	public String getRequiredExpandEach();
	public void setRequiredExpandEach( String value );
	public String getOptionalExpandLast();
	public void setOptionalExpandLast( String value );
	public String getOptionalExpandLone();
	public void setOptionalExpandLone( String value );
	public String getOptionalExpandEmpty();
	public void setOptionalExpandEmpty( String value );
	public String getOptionalExpandAfter();
	public void setOptionalExpandAfter( String value );
	public boolean equals( Object obj );

	public int hashCode();

	public int compareTo( Object obj );

	public void set( IGiKbGelInstruction src );

	public void setGelSpread( IGiKbGelSpread src );

	public void set( IGiKbGelInstructionH src );

	public void setGelSpread( IGiKbGelSpreadH src );

	public void set( IGiKbProtGelInstruction src );

	public void setGelSpread( IGiKbProtGelSpread src );

	public void set( IGiKbProtGelInstructionH src );

	public void setGelSpread( IGiKbProtGelSpreadH src );

	public void set( IGiKbPubGelInstruction src );

	public void setGelSpread( IGiKbPubGelSpread src );

	public void set( IGiKbPubGelInstructionH src );

	public void setGelSpread( IGiKbPubGelSpreadH src );

	public String getXmlAttrFragment();

	public String toString();
}
