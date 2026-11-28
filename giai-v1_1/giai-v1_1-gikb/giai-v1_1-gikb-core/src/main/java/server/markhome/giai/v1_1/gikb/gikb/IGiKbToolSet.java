// Description: Java 25 interface for a ToolSet record declementation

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
 *	IGiKbToolSet persistence instances have CodeVis Public, meaning that any user interface or referencing schema can access it.
 */
public interface IGiKbToolSet
{
	public static final short ID_MIN_VALUE = (short)0;
	public static final short TOOLID0_MIN_VALUE = (short)0;
	public static final short TOOLID1_MIN_VALUE = (short)0;
	public static final short TOOLID2_MIN_VALUE = (short)0;
	public static final short TOOLID3_MIN_VALUE = (short)0;
	public static final short TOOLID4_MIN_VALUE = (short)0;
	public static final short TOOLID5_MIN_VALUE = (short)0;
	public static final short TOOLID6_MIN_VALUE = (short)0;
	public static final short TOOLID7_MIN_VALUE = (short)0;
	public static final short ID_MAX_VALUE = (short)32767;
	public static final short TOOLID0_MAX_VALUE = (short)32767;
	public static final short TOOLID1_MAX_VALUE = (short)32767;
	public static final short TOOLID2_MAX_VALUE = (short)32767;
	public static final short TOOLID3_MAX_VALUE = (short)32767;
	public static final short TOOLID4_MAX_VALUE = (short)32767;
	public static final short TOOLID5_MAX_VALUE = (short)32767;
	public static final short TOOLID6_MAX_VALUE = (short)32767;
	public static final short TOOLID7_MAX_VALUE = (short)32767;
	public static final short ID_INIT_VALUE = (short)0;
	public static final String NAME_INIT_VALUE = new String( "" );
	public final static boolean ISSUPPORTED_INIT_VALUE = true;
	public final static boolean GENERATE_INIT_VALUE = true;
	public static final short TOOLID0_INIT_VALUE = (short)0;
	public static final short TOOLID1_INIT_VALUE = (short)0;
	public static final short TOOLID2_INIT_VALUE = (short)0;
	public static final short TOOLID3_INIT_VALUE = (short)0;
	public static final short TOOLID4_INIT_VALUE = (short)0;
	public static final short TOOLID5_INIT_VALUE = (short)0;
	public static final short TOOLID6_INIT_VALUE = (short)0;
	public static final short TOOLID7_INIT_VALUE = (short)0;
	public final static int CLASS_CODE = 0xa928;
	public final static String S_CLASS_CODE = "a928";

	public int getClassCode();

	public $implCommaIJavaOptAtomType$ getPKey();
	public void setPKey($implCommaIJavaOptAtomType$ requiredId);
	public short getRequiredId();
	public void setRequiredId( short value );
	public int getRequiredRevision();
	public void setRequiredRevision( int value );

	public IGiKbTool getRequiredLookupTool0();

	public void setRequiredLookupTool0(short argToolId0);

	public void setRequiredLookupTool0(IGiKbTool argObj);

	public void setRequiredLookupTool0(IGiKbProtTool argObj);

	public void setRequiredLookupTool0(IGiKbPubTool argObj);

	public IGiKbTool getOptionalLookupTool1();

	public void setOptionalLookupTool1(Short argToolId1);

	public void setOptionalLookupTool1(IGiKbTool argObj);

	public void setOptionalLookupTool1(IGiKbProtTool argObj);

	public void setOptionalLookupTool1(IGiKbPubTool argObj);

	public IGiKbTool getOptionalLookupTool2();

	public void setOptionalLookupTool2(Short argToolId2);

	public void setOptionalLookupTool2(IGiKbTool argObj);

	public void setOptionalLookupTool2(IGiKbProtTool argObj);

	public void setOptionalLookupTool2(IGiKbPubTool argObj);

	public IGiKbTool getOptionalLookupTool3();

	public void setOptionalLookupTool3(Short argToolId3);

	public void setOptionalLookupTool3(IGiKbTool argObj);

	public void setOptionalLookupTool3(IGiKbProtTool argObj);

	public void setOptionalLookupTool3(IGiKbPubTool argObj);

	public IGiKbTool getOptionalLookupTool4();

	public void setOptionalLookupTool4(Short argToolId4);

	public void setOptionalLookupTool4(IGiKbTool argObj);

	public void setOptionalLookupTool4(IGiKbProtTool argObj);

	public void setOptionalLookupTool4(IGiKbPubTool argObj);

	public IGiKbTool getOptionalLookupTool5();

	public void setOptionalLookupTool5(Short argToolId5);

	public void setOptionalLookupTool5(IGiKbTool argObj);

	public void setOptionalLookupTool5(IGiKbProtTool argObj);

	public void setOptionalLookupTool5(IGiKbPubTool argObj);

	public IGiKbTool getOptionalLookupTool6();

	public void setOptionalLookupTool6(Short argToolId6);

	public void setOptionalLookupTool6(IGiKbTool argObj);

	public void setOptionalLookupTool6(IGiKbProtTool argObj);

	public void setOptionalLookupTool6(IGiKbPubTool argObj);

	public IGiKbTool getOptionalLookupTool7();

	public void setOptionalLookupTool7(Short argToolId7);

	public void setOptionalLookupTool7(IGiKbTool argObj);

	public void setOptionalLookupTool7(IGiKbProtTool argObj);

	public void setOptionalLookupTool7(IGiKbPubTool argObj);

	public String getRequiredName();
	public void setRequiredName( String value );
	public String getOptionalDescr();
	public void setOptionalDescr( String value );
	public String getOptionalRevisionString();
	public void setOptionalRevisionString( String value );
	public boolean getRequiredIsSupported();
	public void setRequiredIsSupported( boolean value );
	public boolean getRequiredGenerate();
	public void setRequiredGenerate( boolean value );
	public short getRequiredToolId0();
	public void setRequiredToolId0( short value );
	public Short getOptionalToolId1();
	public void setOptionalToolId1( Short value );
	public Short getOptionalToolId2();
	public void setOptionalToolId2( Short value );
	public Short getOptionalToolId3();
	public void setOptionalToolId3( Short value );
	public Short getOptionalToolId4();
	public void setOptionalToolId4( Short value );
	public Short getOptionalToolId5();
	public void setOptionalToolId5( Short value );
	public Short getOptionalToolId6();
	public void setOptionalToolId6( Short value );
	public Short getOptionalToolId7();
	public void setOptionalToolId7( Short value );
	public boolean equals( Object obj );

	public int hashCode();

	public int compareTo( Object obj );

	public void set( IGiKbToolSet src );

	public void setToolSet( IGiKbToolSet src );

	public void set( IGiKbToolSetH src );

	public void setToolSet( IGiKbToolSetH src );

	public void set( IGiKbProtToolSet src );

	public void setToolSet( IGiKbProtToolSet src );

	public void set( IGiKbProtToolSetH src );

	public void setToolSet( IGiKbProtToolSetH src );

	public void set( IGiKbPubToolSet src );

	public void setToolSet( IGiKbPubToolSet src );

	public void set( IGiKbPubToolSetH src );

	public void setToolSet( IGiKbPubToolSetH src );

	public String getXmlAttrFragment();

	public String toString();
}
