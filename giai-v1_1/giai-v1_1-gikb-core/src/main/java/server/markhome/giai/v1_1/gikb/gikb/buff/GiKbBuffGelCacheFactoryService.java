
// Description: Java 25 Factory service implementation for GelCache buffers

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
 *	Java 25 Factory service implementation for GelCache buffers.
 */
@Service("gikb11BuffGelCacheFactoryService")
public class GiKbBuffGelCacheFactoryService
	implements IGiKbGelCacheFactory
{
	public GiKbBuffGelCacheFactoryService() {
	}

    @Override
    public IGiKbGelCachePKey newPKey() {
        IGiKbGelCachePKey pkey =
            new GiKbBuffGelCachePKey();
        return( pkey );
    }

	public GiKbBuffGelCachePKey ensurePKey(IGiKbGelCachePKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbBuffGelCachePKey) {
			return( (GiKbBuffGelCachePKey)key );
		}
		else {
			GiKbBuffGelCachePKey mapped = new GiKbBuffGelCachePKey();
			mapped.setRequiredTenantId( key.getRequiredTenantId() );
			mapped.setRequiredGelCacheId( key.getRequiredGelCacheId() );
			return( mapped );
		}
	}

	@Override
	public IGiKbGelCacheHPKey newHPKey() {
		IGiKbGelCacheHPKey hpkey =
			new GiKbBuffGelCacheHPKey();
		return( hpkey );
	}

	public GiKbBuffGelCacheHPKey ensureHPKey(IGiKbGelCacheHPKey key) {
		if (key == null) {
			return( null );
		}
		else if( key instanceof GiKbBuffGelCacheHPKey) {
			return( (GiKbBuffGelCacheHPKey)key );
		}
		else {
			GiKbBuffGelCacheHPKey mapped = new GiKbBuffGelCacheHPKey();
			mapped.setAuditClusterId(key.getAuditClusterId());
			mapped.setAuditActionId(key.getAuditActionId());
			mapped.setAuditSessionId(key.getAuditSessionId());
			mapped.setAuditStamp(key.getAuditStamp());
			mapped.setRequiredTenantId( key.getRequiredTenantId() );
			mapped.setRequiredGelCacheId( key.getRequiredGelCacheId() );
			return( mapped );
		}
	}

	@Override
	public IGiKbGelCacheByTenantIdxKey newByTenantIdxKey() {
		IGiKbGelCacheByTenantIdxKey key =
			new GiKbBuffGelCacheByTenantIdxKey();
		return( key );
	}

	public GiKbBuffGelCacheByTenantIdxKey ensureByTenantIdxKey(IGiKbGelCacheByTenantIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbBuffGelCacheByTenantIdxKey) {
			return( (GiKbBuffGelCacheByTenantIdxKey)key );
		}
		else {
			GiKbBuffGelCacheByTenantIdxKey mapped = new GiKbBuffGelCacheByTenantIdxKey();
			mapped.setRequiredTenantId( key.getRequiredTenantId() );
			return( mapped );
		}
	}

	@Override
	public IGiKbGelCacheByAltIdxKey newByAltIdxKey() {
		IGiKbGelCacheByAltIdxKey key =
			new GiKbBuffGelCacheByAltIdxKey();
		return( key );
	}

	public GiKbBuffGelCacheByAltIdxKey ensureByAltIdxKey(IGiKbGelCacheByAltIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbBuffGelCacheByAltIdxKey) {
			return( (GiKbBuffGelCacheByAltIdxKey)key );
		}
		else {
			GiKbBuffGelCacheByAltIdxKey mapped = new GiKbBuffGelCacheByAltIdxKey();
			mapped.setRequiredTenantId( key.getRequiredTenantId() );
			mapped.setRequiredCacheName( key.getRequiredCacheName() );
			return( mapped );
		}
	}

	@Override
	public IGiKbGelCache newRec() {
		IGiKbGelCache rec =
			new GiKbBuffGelCache();
		return( rec );
	}

	public GiKbBuffGelCache ensureRec(IGiKbGelCache rec) {
		if( rec == null ) {
			return( null );
		}
		else if (rec instanceof GiKbBuffGelCache) {
			return ((GiKbBuffGelCache)rec);
		}
		else {	
			switch (rec.getClassCode()) {
				case IGiKbGelCache.CLASS_CODE: {
					GiKbBuffGelCache mapped = new GiKbBuffGelCache();
					mapped.set(rec);
					return(mapped); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureRec",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of GiKbGelCache",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of GiKbGelCache");
			}
		}
	}

	@Override
	public IGiKbGelCacheH newHRec() {
		IGiKbGelCacheH hrec =
			new GiKbBuffGelCacheH();
		return( hrec );
	}

	public GiKbBuffGelCacheH ensureHRec(IGiKbGelCacheH hrec) {
		if( hrec == null ) {
			return( null );
		}
		else if (hrec instanceof GiKbBuffGelCacheH) {
			return ((GiKbBuffGelCacheH)hrec);
		}
		else {	
			switch (hrec.getClassCode()) {
				case IGiKbGelCache.CLASS_CODE: {
					GiKbBuffGelCacheH mapped = new GiKbBuffGelCacheH();
					mapped.set(hrec);
					return(mapped); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureHRec",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of GiKbGelCache",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of GiKbGelCache");
			}
		}
	}
}
