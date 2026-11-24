// Description: Java 25 interface for a GelSwitch record declementation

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
 *	IGiKbGelSwitch persistence instances have CodeVis Public, meaning that any user interface or referencing schema can access it.
 */
public interface IGiKbGelSwitch
	extends IGiKbGelInstruction
{
	public static final String VALUEEXPANSION_INIT_VALUE = new String( "" );
	public static final String NILEXPANSION_INIT_VALUE = new String( "" );
	public static final String EMPTYEXPANSION_INIT_VALUE = new String( "" );
	public static final String DEFAULTEXPANSION_INIT_VALUE = new String( "" );
	public final static int CLASS_CODE = 0xa91e;
	public final static String S_CLASS_CODE = "a91e";

	public List<IGiKbGelSwitchLimb> getOptionalChildrenSwitchLimb();

	public String getRequiredValueExpansion();
	public void setRequiredValueExpansion( String value );
	public String getOptionalNilExpansion();
	public void setOptionalNilExpansion( String value );
	public String getOptionalEmptyExpansion();
	public void setOptionalEmptyExpansion( String value );
	public String getRequiredDefaultExpansion();
	public void setRequiredDefaultExpansion( String value );
	public boolean equals( Object obj );

	public int hashCode();

	public int compareTo( Object obj );

	public void set( IGiKbGelInstruction src );

	public void setGelSwitch( IGiKbGelSwitch src );

	public void set( IGiKbGelInstructionH src );

	public void setGelSwitch( IGiKbGelSwitchH src );

	public void set( IGiKbProtGelInstruction src );

	public void setGelSwitch( IGiKbProtGelSwitch src );

	public void set( IGiKbProtGelInstructionH src );

	public void setGelSwitch( IGiKbProtGelSwitchH src );

	public void set( IGiKbPubGelInstruction src );

	public void setGelSwitch( IGiKbPubGelSwitch src );

	public void set( IGiKbPubGelInstructionH src );

	public void setGelSwitch( IGiKbPubGelSwitchH src );

	public String getXmlAttrFragment();

	public String toString();
}
