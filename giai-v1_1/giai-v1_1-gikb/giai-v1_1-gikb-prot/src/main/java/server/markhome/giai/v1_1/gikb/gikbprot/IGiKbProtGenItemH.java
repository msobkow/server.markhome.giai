// Description: Java 25 protlic interface for a GenItem history object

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
 *	IGiKbProtGenItemH provides access to protlic history records matching the GiKbProtGenItem object change history.
 */
public interface IGiKbProtGenItemH
{
	public int getClassCode();

	public IGiKbProtGenItemHPKey getProtPKey();
	public void setProtPKey( IGiKbProtGenItemHPKey pkey );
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

	public long getRequiredTenantId();
	public void setRequiredTenantId( long requiredTenantId );

	public long getRequiredCartridgeId();
	public void setRequiredCartridgeId( long requiredCartridgeId );

	public long getRequiredItemId();
	public void setRequiredItemId( long requiredItemId );

	public short getRequiredRuleTypeId();
	public void setRequiredRuleTypeId( short value );
	public String getRequiredName();
	public void setRequiredName( String value );
	public short getRequiredToolSetId();
	public void setRequiredToolSetId( short value );
	public Short getOptionalScopeDefId();
	public void setOptionalScopeDefId( Short value );
	public short getRequiredGenDefId();
	public void setRequiredGenDefId( short value );
	public Long getOptionalGelExecutableTenantId();
	public void setOptionalGelExecutableTenantId( Long value );
	public Long getOptionalGelExecutableGelCacheId();
	public void setOptionalGelExecutableGelCacheId( Long value );
	public Long getOptionalGelExecutableId();
	public void setOptionalGelExecutableId( Long value );
	public Long getOptionalProbeTenantId();
	public void setOptionalProbeTenantId( Long value );
	public Long getOptionalProbeCartridgeId();
	public void setOptionalProbeCartridgeId( Long value );
	public Long getOptionalProbeGenItemId();
	public void setOptionalProbeGenItemId( Long value );
	@Override
	public boolean equals( Object obj );

	@Override
	public int hashCode();

	//@Override
	public int compareTo( Object obj );

	public void set( IGiKbProtGenItem src );
	public void set( IGiKbProtGenItemH src );
	public void setGenItem( IGiKbProtGenItem src );
	public void setGenItem( IGiKbProtGenItemH src );
	public String getXmlAttrFragment();

	@Override
	public String toString();
}
