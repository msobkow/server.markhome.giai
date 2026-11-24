// Description: Java 25 interface for a GelCall history object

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
import server.markhome.giai.v1_1.gikb.gikbpub.*;
import server.markhome.giai.v1_1.gikb.gikbpubobj.*;
import server.markhome.giai.v1_1.gikb.gikbprot.*;
import server.markhome.giai.v1_1.gikb.gikbprotobj.*;

/**
 *	IGiKbGelCallH provides access to history records matching the GiKbGelCall object change history.
 */
public interface IGiKbGelCallH extends IGiKbGelInstructionH
{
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
	@Override
	public boolean equals( Object obj );

	@Override
	public int hashCode();

	//@Override
	public int compareTo( Object obj );

	public void setGelCall( IGiKbGelCall src );
	public void setGelCall( IGiKbGelCallH src );}
