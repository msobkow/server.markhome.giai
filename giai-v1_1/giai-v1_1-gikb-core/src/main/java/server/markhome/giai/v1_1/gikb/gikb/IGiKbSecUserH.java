// Description: Java 25 interface for a SecUser history object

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
 *	IGiKbSecUserH provides access to history records matching the GiKbSecUser object change history.
 */
public interface IGiKbSecUserH
{
	public int getClassCode();

	public CFDbKeyHash256 getCreatedByUserId();
	public void setCreatedByUserId( CFDbKeyHash256 value );
	public LocalDateTime getCreatedAt();
	public void setCreatedAt( LocalDateTime value );
	public CFDbKeyHash256 getUpdatedByUserId();
	public void setUpdatedByUserId( CFDbKeyHash256 value );
	public LocalDateTime getUpdatedAt();
	public void setUpdatedAt( LocalDateTime value );

	public IGiKbSecUserHPKey getPKey();
	public void setPKey( IGiKbSecUserHPKey pkey );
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

	public UUID getRequiredSecUserId();
	public void setRequiredSecUserId( UUID requiredSecUserId );

	public String getRequiredLoginId();
	public void setRequiredLoginId( String value );
	public String getRequiredEMailAddress();
	public void setRequiredEMailAddress( String value );
	public UUID getOptionalEMailConfirmUuid();
	public void setOptionalEMailConfirmUuid( UUID value );
	public UUID getOptionalDfltDevUserId();
	public void setOptionalDfltDevUserId( UUID value );
	public String getOptionalDfltDevName();
	public void setOptionalDfltDevName( String value );
	public String getRequiredPasswordHash();
	public void setRequiredPasswordHash( String value );
	public UUID getOptionalPasswordResetUuid();
	public void setOptionalPasswordResetUuid( UUID value );
	@Override
	public boolean equals( Object obj );

	@Override
	public int hashCode();

	//@Override
	public int compareTo( Object obj );

	public void set( IGiKbSecUser src );
	public void set( IGiKbSecUserH src );
	public void setSecUser( IGiKbSecUser src );
	public void setSecUser( IGiKbSecUserH src );
	public String getXmlAttrFragment();

	@Override
	public String toString();
}
