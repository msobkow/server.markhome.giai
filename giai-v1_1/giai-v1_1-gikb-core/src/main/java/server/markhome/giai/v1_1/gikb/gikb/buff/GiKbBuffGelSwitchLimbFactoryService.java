
// Description: Java 25 Factory service implementation for GelSwitchLimb buffers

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

package server.markhome.giai.v1_1.gikb.gikb.buff;

import java.lang.reflect.*;
import java.net.*;
import java.rmi.*;
import java.sql.*;
import java.text.*;
import java.time.*;
import java.util.*;
import org.apache.commons.codec.binaryCFCore64;
import org.apache.commons.text.StringEscapeUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import server.markhome.cf.*;
import server.markhome.cf.dbutil.*;
import server.markhome.cf.CFXmlUtil;
import server.markhome.giai.v1_1.gikb.gikbpub.*;
import server.markhome.giai.v1_1.gikb.gikbpubobj.*;
import server.markhome.giai.v1_1.gikb.gikbprot.*;
import server.markhome.giai.v1_1.gikb.gikbprotobj.*;
import server.markhome.giai.v1_1.gikb.gikb.*;
import server.markhome.giai.v1_1.gikb.gikbobj.*;

/*
 *	Java 25 Factory service implementation for GelSwitchLimb buffers.
 */
@Service("gikb11BuffGelSwitchLimbFactoryService")
public class GiKbBuffGelSwitchLimbFactoryService
	implements IGiKbGelSwitchLimbFactory
{
	public GiKbBuffGelSwitchLimbFactoryService() {
	}

    @Override
    public IGiKbGelSwitchLimbPKey newPKey() {
        IGiKbGelSwitchLimbPKey pkey =
            new GiKbBuffGelSwitchLimbPKey();
        return( pkey );
    }

	public GiKbBuffGelSwitchLimbPKey ensurePKey(IGiKbGelSwitchLimbPKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbBuffGelSwitchLimbPKey) {
			return( (GiKbBuffGelSwitchLimbPKey)key );
		}
		else {
			GiKbBuffGelSwitchLimbPKey mapped = new GiKbBuffGelSwitchLimbPKey();
			mapped.setRequiredTenantId( key.getRequiredTenantId() );
			mapped.setRequiredGelCacheId( key.getRequiredGelCacheId() );
			mapped.setRequiredGelInstId( key.getRequiredGelInstId() );
			mapped.setRequiredLimbName( key.getRequiredLimbName() );
			return( mapped );
		}
	}

	@Override
	public IGiKbGelSwitchLimbHPKey newHPKey() {
		IGiKbGelSwitchLimbHPKey hpkey =
			new GiKbBuffGelSwitchLimbHPKey();
		return( hpkey );
	}

	public GiKbBuffGelSwitchLimbHPKey ensureHPKey(IGiKbGelSwitchLimbHPKey key) {
		if (key == null) {
			return( null );
		}
		else if( key instanceof GiKbBuffGelSwitchLimbHPKey) {
			return( (GiKbBuffGelSwitchLimbHPKey)key );
		}
		else {
			GiKbBuffGelSwitchLimbHPKey mapped = new GiKbBuffGelSwitchLimbHPKey();
			mapped.setAuditClusterId(key.getAuditClusterId());
			mapped.setAuditActionId(key.getAuditActionId());
			mapped.setAuditSessionId(key.getAuditSessionId());
			mapped.setAuditStamp(key.getAuditStamp());
			mapped.setRequiredTenantId( key.getRequiredTenantId() );
			mapped.setRequiredGelCacheId( key.getRequiredGelCacheId() );
			mapped.setRequiredGelInstId( key.getRequiredGelInstId() );
			mapped.setRequiredLimbName( key.getRequiredLimbName() );
			return( mapped );
		}
	}

	@Override
	public IGiKbGelSwitchLimbByTenantIdxKey newByTenantIdxKey() {
		IGiKbGelSwitchLimbByTenantIdxKey key =
			new GiKbBuffGelSwitchLimbByTenantIdxKey();
		return( key );
	}

	public GiKbBuffGelSwitchLimbByTenantIdxKey ensureByTenantIdxKey(IGiKbGelSwitchLimbByTenantIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbBuffGelSwitchLimbByTenantIdxKey) {
			return( (GiKbBuffGelSwitchLimbByTenantIdxKey)key );
		}
		else {
			GiKbBuffGelSwitchLimbByTenantIdxKey mapped = new GiKbBuffGelSwitchLimbByTenantIdxKey();
			mapped.setRequiredTenantId( key.getRequiredTenantId() );
			return( mapped );
		}
	}

	@Override
	public IGiKbGelSwitchLimbBySwitchIdxKey newBySwitchIdxKey() {
		IGiKbGelSwitchLimbBySwitchIdxKey key =
			new GiKbBuffGelSwitchLimbBySwitchIdxKey();
		return( key );
	}

	public GiKbBuffGelSwitchLimbBySwitchIdxKey ensureBySwitchIdxKey(IGiKbGelSwitchLimbBySwitchIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbBuffGelSwitchLimbBySwitchIdxKey) {
			return( (GiKbBuffGelSwitchLimbBySwitchIdxKey)key );
		}
		else {
			GiKbBuffGelSwitchLimbBySwitchIdxKey mapped = new GiKbBuffGelSwitchLimbBySwitchIdxKey();
			mapped.setRequiredTenantId( key.getRequiredTenantId() );
			mapped.setRequiredGelCacheId( key.getRequiredGelCacheId() );
			mapped.setRequiredGelInstId( key.getRequiredGelInstId() );
			return( mapped );
		}
	}

	@Override
	public IGiKbGelSwitchLimb newRec() {
		IGiKbGelSwitchLimb rec =
			new GiKbBuffGelSwitchLimb();
		return( rec );
	}

	public GiKbBuffGelSwitchLimb ensureRec(IGiKbGelSwitchLimb rec) {
		if( rec == null ) {
			return( null );
		}
		else if (rec instanceof GiKbBuffGelSwitchLimb) {
			return ((GiKbBuffGelSwitchLimb)rec);
		}
		else {	
			switch (rec.getClassCode()) {
				case IGiKbGelSwitchLimb.CLASS_CODE: {
					GiKbBuffGelSwitchLimb mapped = new GiKbBuffGelSwitchLimb();
					mapped.set(rec);
					return(mapped); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureRec",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of GiKbGelSwitchLimb",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of GiKbGelSwitchLimb");
			}
		}
	}

	@Override
	public IGiKbGelSwitchLimbH newHRec() {
		IGiKbGelSwitchLimbH hrec =
			new GiKbBuffGelSwitchLimbH();
		return( hrec );
	}

	public GiKbBuffGelSwitchLimbH ensureHRec(IGiKbGelSwitchLimbH hrec) {
		if( hrec == null ) {
			return( null );
		}
		else if (hrec instanceof GiKbBuffGelSwitchLimbH) {
			return ((GiKbBuffGelSwitchLimbH)hrec);
		}
		else {	
			switch (hrec.getClassCode()) {
				case IGiKbGelSwitchLimb.CLASS_CODE: {
					GiKbBuffGelSwitchLimbH mapped = new GiKbBuffGelSwitchLimbH();
					mapped.set(hrec);
					return(mapped); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureHRec",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of GiKbGelSwitchLimb",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of GiKbGelSwitchLimb");
			}
		}
	}
}
