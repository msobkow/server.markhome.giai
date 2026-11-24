// Description: Java 25 protlic interface for a ToolSet history object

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

package server.markhome.giai.v1_1.gikb.gikbprot;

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
import server.markhome.giai.v1_1.gikb.gikbprotobj.*;

/**
 *	IGiKbProtToolSetH provides access to protlic history records matching the GiKbProtToolSet object change history.
 */
public interface IGiKbProtToolSetH
{
	public int getClassCode();

	public IGiKbProtToolSetHPKey getProtPKey();
	public void setProtPKey( IGiKbProtToolSetHPKey pkey );
	public CFDbKeyHash256 getAuditClusterId();
	public void setAuditClusterId(CFDbKeyHash256 auditClusterId);
	public LocalDateTime getAuditStamp();
	public void setAuditStamp(LocalDateTime auditStamp);
	public short getAuditActionId();
	public void setAuditActionId(short auditActionId);
	public int getRequiredRevision();
	public void setRequiredRevision(int revision);
	public CFDbKeyHash256 getAuditSessionId();
	public void setAuditSessionId(CFDbKeyHash256 auditSessionId);

	public short getRequiredId();
	public void setRequiredId( short requiredId );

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
	@Override
	public boolean equals( Object obj );

	@Override
	public int hashCode();

	//@Override
	public int compareTo( Object obj );

	public void set( IGiKbProtToolSet src );
	public void set( IGiKbProtToolSetH src );
	public void setToolSet( IGiKbProtToolSet src );
	public void setToolSet( IGiKbProtToolSetH src );
	public String getXmlAttrFragment();

	@Override
	public String toString();
}
