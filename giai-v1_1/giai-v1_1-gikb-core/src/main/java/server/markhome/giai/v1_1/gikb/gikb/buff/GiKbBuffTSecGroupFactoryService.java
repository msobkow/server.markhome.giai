
// Description: Java 25 Factory service implementation for TSecGroup buffers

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
 *	Java 25 Factory service implementation for TSecGroup buffers.
 */
@Service("gikb11BuffTSecGroupFactoryService")
public class GiKbBuffTSecGroupFactoryService
	implements IGiKbTSecGroupFactory
{
	public GiKbBuffTSecGroupFactoryService() {
	}

    @Override
    public IGiKbTSecGroupPKey newPKey() {
        IGiKbTSecGroupPKey pkey =
            new GiKbBuffTSecGroupPKey();
        return( pkey );
    }

	public GiKbBuffTSecGroupPKey ensurePKey(IGiKbTSecGroupPKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbBuffTSecGroupPKey) {
			return( (GiKbBuffTSecGroupPKey)key );
		}
		else {
			GiKbBuffTSecGroupPKey mapped = new GiKbBuffTSecGroupPKey();
			mapped.setRequiredTenantId( key.getRequiredTenantId() );
			mapped.setRequiredTSecGroupId( key.getRequiredTSecGroupId() );
			return( mapped );
		}
	}

	@Override
	public IGiKbTSecGroupHPKey newHPKey() {
		IGiKbTSecGroupHPKey hpkey =
			new GiKbBuffTSecGroupHPKey();
		return( hpkey );
	}

	public GiKbBuffTSecGroupHPKey ensureHPKey(IGiKbTSecGroupHPKey key) {
		if (key == null) {
			return( null );
		}
		else if( key instanceof GiKbBuffTSecGroupHPKey) {
			return( (GiKbBuffTSecGroupHPKey)key );
		}
		else {
			GiKbBuffTSecGroupHPKey mapped = new GiKbBuffTSecGroupHPKey();
			mapped.setAuditClusterId(key.getAuditClusterId());
			mapped.setAuditActionId(key.getAuditActionId());
			mapped.setAuditSessionId(key.getAuditSessionId());
			mapped.setAuditStamp(key.getAuditStamp());
			mapped.setRequiredTenantId( key.getRequiredTenantId() );
			mapped.setRequiredTSecGroupId( key.getRequiredTSecGroupId() );
			return( mapped );
		}
	}

	@Override
	public IGiKbTSecGroupByTenantIdxKey newByTenantIdxKey() {
		IGiKbTSecGroupByTenantIdxKey key =
			new GiKbBuffTSecGroupByTenantIdxKey();
		return( key );
	}

	public GiKbBuffTSecGroupByTenantIdxKey ensureByTenantIdxKey(IGiKbTSecGroupByTenantIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbBuffTSecGroupByTenantIdxKey) {
			return( (GiKbBuffTSecGroupByTenantIdxKey)key );
		}
		else {
			GiKbBuffTSecGroupByTenantIdxKey mapped = new GiKbBuffTSecGroupByTenantIdxKey();
			mapped.setRequiredTenantId( key.getRequiredTenantId() );
			return( mapped );
		}
	}

	@Override
	public IGiKbTSecGroupByTenantVisIdxKey newByTenantVisIdxKey() {
		IGiKbTSecGroupByTenantVisIdxKey key =
			new GiKbBuffTSecGroupByTenantVisIdxKey();
		return( key );
	}

	public GiKbBuffTSecGroupByTenantVisIdxKey ensureByTenantVisIdxKey(IGiKbTSecGroupByTenantVisIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbBuffTSecGroupByTenantVisIdxKey) {
			return( (GiKbBuffTSecGroupByTenantVisIdxKey)key );
		}
		else {
			GiKbBuffTSecGroupByTenantVisIdxKey mapped = new GiKbBuffTSecGroupByTenantVisIdxKey();
			mapped.setRequiredTenantId( key.getRequiredTenantId() );
			mapped.setRequiredIsVisible( key.getRequiredIsVisible() );
			return( mapped );
		}
	}

	@Override
	public IGiKbTSecGroupByUNameIdxKey newByUNameIdxKey() {
		IGiKbTSecGroupByUNameIdxKey key =
			new GiKbBuffTSecGroupByUNameIdxKey();
		return( key );
	}

	public GiKbBuffTSecGroupByUNameIdxKey ensureByUNameIdxKey(IGiKbTSecGroupByUNameIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbBuffTSecGroupByUNameIdxKey) {
			return( (GiKbBuffTSecGroupByUNameIdxKey)key );
		}
		else {
			GiKbBuffTSecGroupByUNameIdxKey mapped = new GiKbBuffTSecGroupByUNameIdxKey();
			mapped.setRequiredTenantId( key.getRequiredTenantId() );
			mapped.setRequiredName( key.getRequiredName() );
			return( mapped );
		}
	}

	@Override
	public IGiKbTSecGroup newRec() {
		IGiKbTSecGroup rec =
			new GiKbBuffTSecGroup();
		return( rec );
	}

	public GiKbBuffTSecGroup ensureRec(IGiKbTSecGroup rec) {
		if( rec == null ) {
			return( null );
		}
		else if (rec instanceof GiKbBuffTSecGroup) {
			return ((GiKbBuffTSecGroup)rec);
		}
		else {	
			switch (rec.getClassCode()) {
				case IGiKbTSecGroup.CLASS_CODE: {
					GiKbBuffTSecGroup mapped = new GiKbBuffTSecGroup();
					mapped.set(rec);
					return(mapped); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureRec",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of GiKbTSecGroup",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of GiKbTSecGroup");
			}
		}
	}

	@Override
	public IGiKbTSecGroupH newHRec() {
		IGiKbTSecGroupH hrec =
			new GiKbBuffTSecGroupH();
		return( hrec );
	}

	public GiKbBuffTSecGroupH ensureHRec(IGiKbTSecGroupH hrec) {
		if( hrec == null ) {
			return( null );
		}
		else if (hrec instanceof GiKbBuffTSecGroupH) {
			return ((GiKbBuffTSecGroupH)hrec);
		}
		else {	
			switch (hrec.getClassCode()) {
				case IGiKbTSecGroup.CLASS_CODE: {
					GiKbBuffTSecGroupH mapped = new GiKbBuffTSecGroupH();
					mapped.set(hrec);
					return(mapped); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureHRec",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of GiKbTSecGroup",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of GiKbTSecGroup");
			}
		}
	}
}
