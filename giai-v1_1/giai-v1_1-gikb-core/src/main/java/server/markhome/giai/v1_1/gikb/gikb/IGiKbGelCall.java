// Description: Java 25 interface for a GelCall record declementation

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
 *	IGiKbGelCall persistence instances have CodeVis Public, meaning that any user interface or referencing schema can access it.
 */
public interface IGiKbGelCall
	extends IGiKbGelInstruction
{
	public static final long SEQINSTTENANTID_MIN_VALUE = 0L;
	public static final long SEQINSTGELCACHEID_MIN_VALUE = 0L;
	public static final long SEQINSTID_MIN_VALUE = 0L;
	public static final long CALLINSTTENANTID_MIN_VALUE = 0L;
	public static final long CALLINSTGELCACHEID_MIN_VALUE = 0L;
	public static final long CALLINSTID_MIN_VALUE = 0L;
	public static final long PREVINSTTENANTID_MIN_VALUE = 0L;
	public static final long PREVINSTGELCACHEID_MIN_VALUE = 0L;
	public static final long PREVINSTGELINSTID_MIN_VALUE = 0L;
	public static final long NEXTINSTTENANTID_MIN_VALUE = 0L;
	public static final long NEXTINSTGELCACHEID_MIN_VALUE = 0L;
	public static final long NEXTINSTGELINSTID_MIN_VALUE = 0L;
	public static final long SEQINSTTENANTID_INIT_VALUE = 0L;
	public static final long SEQINSTGELCACHEID_INIT_VALUE = 0L;
	public static final long SEQINSTID_INIT_VALUE = 0L;
	public static final long CALLINSTTENANTID_INIT_VALUE = 0L;
	public static final long CALLINSTGELCACHEID_INIT_VALUE = 0L;
	public static final long CALLINSTID_INIT_VALUE = 0L;
	public static final long PREVINSTTENANTID_INIT_VALUE = 0L;
	public static final long PREVINSTGELCACHEID_INIT_VALUE = 0L;
	public static final long PREVINSTGELINSTID_INIT_VALUE = 0L;
	public static final long NEXTINSTTENANTID_INIT_VALUE = 0L;
	public static final long NEXTINSTGELCACHEID_INIT_VALUE = 0L;
	public static final long NEXTINSTGELINSTID_INIT_VALUE = 0L;
	public final static int CLASS_CODE = 0xa91c;
	public final static String S_CLASS_CODE = "a91c";

	public IGiKbGelSequence getOptionalParentSeqInst();

	public void setOptionalParentSeqInst(Long argSeqInstTenantId,
		Long argSeqInstGelCacheId,
		Long argSeqInstId);

	public void setOptionalParentSeqInst(IGiKbGelSequence argObj);

	public void setOptionalParentSeqInst(IGiKbProtGelSequence argObj);

	public void setOptionalParentSeqInst(IGiKbPubGelSequence argObj);

	public IGiKbGelInstruction getOptionalLookupCallInst();

	public void setOptionalLookupCallInst(Long argCallInstTenantId,
		Long argCallInstGelCacheId,
		Long argCallInstId);

	public void setOptionalLookupCallInst(IGiKbGelInstruction argObj);

	public void setOptionalLookupCallInst(IGiKbProtGelInstruction argObj);

	public void setOptionalLookupCallInst(IGiKbPubGelInstruction argObj);

	public IGiKbGelCall getOptionalLookupPrevInst();

	public void setOptionalLookupPrevInst(Long argPrevInstTenantId,
		Long argPrevInstGelCacheId,
		Long argPrevInstGelInstId);

	public void setOptionalLookupPrevInst(IGiKbGelCall argObj);

	public void setOptionalLookupPrevInst(IGiKbProtGelCall argObj);

	public void setOptionalLookupPrevInst(IGiKbPubGelCall argObj);

	public IGiKbGelCall getOptionalLookupNextInst();

	public void setOptionalLookupNextInst(Long argNextInstTenantId,
		Long argNextInstGelCacheId,
		Long argNextInstGelInstId);

	public void setOptionalLookupNextInst(IGiKbGelCall argObj);

	public void setOptionalLookupNextInst(IGiKbProtGelCall argObj);

	public void setOptionalLookupNextInst(IGiKbPubGelCall argObj);

	public Long getOptionalSeqInstTenantId();
	public void setOptionalSeqInstTenantId( Long value );
	public Long getOptionalSeqInstGelCacheId();
	public void setOptionalSeqInstGelCacheId( Long value );
	public Long getOptionalSeqInstId();
	public void setOptionalSeqInstId( Long value );
	public Long getOptionalCallInstTenantId();
	public void setOptionalCallInstTenantId( Long value );
	public Long getOptionalCallInstGelCacheId();
	public void setOptionalCallInstGelCacheId( Long value );
	public Long getOptionalCallInstId();
	public void setOptionalCallInstId( Long value );
	public Long getOptionalPrevInstTenantId();
	public void setOptionalPrevInstTenantId( Long value );
	public Long getOptionalPrevInstGelCacheId();
	public void setOptionalPrevInstGelCacheId( Long value );
	public Long getOptionalPrevInstGelInstId();
	public void setOptionalPrevInstGelInstId( Long value );
	public Long getOptionalNextInstTenantId();
	public void setOptionalNextInstTenantId( Long value );
	public Long getOptionalNextInstGelCacheId();
	public void setOptionalNextInstGelCacheId( Long value );
	public Long getOptionalNextInstGelInstId();
	public void setOptionalNextInstGelInstId( Long value );
	public boolean equals( Object obj );

	public int hashCode();

	public int compareTo( Object obj );

	public void set( IGiKbGelInstruction src );

	public void setGelCall( IGiKbGelCall src );

	public void set( IGiKbGelInstructionH src );

	public void setGelCall( IGiKbGelCallH src );

	public void set( IGiKbProtGelInstruction src );

	public void setGelCall( IGiKbProtGelCall src );

	public void set( IGiKbProtGelInstructionH src );

	public void setGelCall( IGiKbProtGelCallH src );

	public void set( IGiKbPubGelInstruction src );

	public void setGelCall( IGiKbPubGelCall src );

	public void set( IGiKbPubGelInstructionH src );

	public void setGelCall( IGiKbPubGelCallH src );

	public String getXmlAttrFragment();

	public String toString();
}
