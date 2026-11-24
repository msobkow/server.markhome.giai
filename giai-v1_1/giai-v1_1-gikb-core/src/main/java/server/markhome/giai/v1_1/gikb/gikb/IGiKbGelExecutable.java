// Description: Java 25 interface for a GelExecutable record declementation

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
 *	IGiKbGelExecutable persistence instances have CodeVis Public, meaning that any user interface or referencing schema can access it.
 */
public interface IGiKbGelExecutable
	extends IGiKbGelSequence
{
	public static final long GENITEMID_MIN_VALUE = 0L;
	public static final long GENITEMID_MAX_VALUE = 2147483647L;
	public static final long GENITEMID_INIT_VALUE = 0L;
	public final static int CLASS_CODE = 0xa92e;
	public final static String S_CLASS_CODE = "a92e";

	public long getRequiredGenItemId();
	public void setRequiredGenItemId( long value );
	public boolean equals( Object obj );

	public int hashCode();

	public int compareTo( Object obj );

	public void set( IGiKbGelInstruction src );

	public void setGelExecutable( IGiKbGelExecutable src );

	public void set( IGiKbGelInstructionH src );

	public void setGelExecutable( IGiKbGelExecutableH src );

	public void set( IGiKbProtGelInstruction src );

	public void setGelExecutable( IGiKbProtGelExecutable src );

	public void set( IGiKbProtGelInstructionH src );

	public void setGelExecutable( IGiKbProtGelExecutableH src );

	public void set( IGiKbPubGelInstruction src );

	public void setGelExecutable( IGiKbPubGelExecutable src );

	public void set( IGiKbPubGelInstructionH src );

	public void setGelExecutable( IGiKbPubGelExecutableH src );

	public String getXmlAttrFragment();

	public String toString();
}
