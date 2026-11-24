// Description: Java 25 interface for a GelSequence record declementation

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
 *	IGiKbGelSequence persistence instances have CodeVis Public, meaning that any user interface or referencing schema can access it.
 */
public interface IGiKbGelSequence
	extends IGiKbGelInstruction
{
	public static final long FIRSTINSTTENANTID_MIN_VALUE = 0L;
	public static final long FIRSTINSTGELCACHEID_MIN_VALUE = 0L;
	public static final long FIRSTINSTID_MIN_VALUE = 0L;
	public static final long LASTINSTTENANTID_MIN_VALUE = 0L;
	public static final long LASTINSTGELCACHEID_MIN_VALUE = 0L;
	public static final long LASTINSTID_MIN_VALUE = 0L;
	public static final long FIRSTINSTTENANTID_INIT_VALUE = 0L;
	public static final long FIRSTINSTGELCACHEID_INIT_VALUE = 0L;
	public static final long FIRSTINSTID_INIT_VALUE = 0L;
	public static final long LASTINSTTENANTID_INIT_VALUE = 0L;
	public static final long LASTINSTGELCACHEID_INIT_VALUE = 0L;
	public static final long LASTINSTID_INIT_VALUE = 0L;
	public final static int CLASS_CODE = 0xa91d;
	public final static String S_CLASS_CODE = "a91d";

	public IGiKbGelCall getOptionalLookupFirstInst();

	public void setOptionalLookupFirstInst(Long argFirstInstTenantId,
		Long argFirstInstGelCacheId,
		Long argFirstInstId);

	public void setOptionalLookupFirstInst(IGiKbGelCall argObj);

	public void setOptionalLookupFirstInst(IGiKbProtGelCall argObj);

	public void setOptionalLookupFirstInst(IGiKbPubGelCall argObj);

	public IGiKbGelCall getOptionalLookupLastInst();

	public void setOptionalLookupLastInst(Long argLastInstTenantId,
		Long argLastInstGelCacheId,
		Long argLastInstId);

	public void setOptionalLookupLastInst(IGiKbGelCall argObj);

	public void setOptionalLookupLastInst(IGiKbProtGelCall argObj);

	public void setOptionalLookupLastInst(IGiKbPubGelCall argObj);

	public List<IGiKbGelCall> getOptionalChildrenCalls();

	public Long getOptionalFirstInstTenantId();
	public void setOptionalFirstInstTenantId( Long value );
	public Long getOptionalFirstInstGelCacheId();
	public void setOptionalFirstInstGelCacheId( Long value );
	public Long getOptionalFirstInstId();
	public void setOptionalFirstInstId( Long value );
	public Long getOptionalLastInstTenantId();
	public void setOptionalLastInstTenantId( Long value );
	public Long getOptionalLastInstGelCacheId();
	public void setOptionalLastInstGelCacheId( Long value );
	public Long getOptionalLastInstId();
	public void setOptionalLastInstId( Long value );
	public boolean equals( Object obj );

	public int hashCode();

	public int compareTo( Object obj );

	public void set( IGiKbGelInstruction src );

	public void setGelSequence( IGiKbGelSequence src );

	public void set( IGiKbGelInstructionH src );

	public void setGelSequence( IGiKbGelSequenceH src );

	public void set( IGiKbProtGelInstruction src );

	public void setGelSequence( IGiKbProtGelSequence src );

	public void set( IGiKbProtGelInstructionH src );

	public void setGelSequence( IGiKbProtGelSequenceH src );

	public void set( IGiKbPubGelInstruction src );

	public void setGelSequence( IGiKbPubGelSequence src );

	public void set( IGiKbPubGelInstructionH src );

	public void setGelSequence( IGiKbPubGelSequenceH src );

	public String getXmlAttrFragment();

	public String toString();
}
