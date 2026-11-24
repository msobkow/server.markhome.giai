
// Description: Java 25 Factory service implementation for SecGroup buffers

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
 *	Java 25 Factory service implementation for SecGroup buffers.
 */
@Service("gikb11BuffSecGroupFactoryService")
public class GiKbBuffSecGroupFactoryService
	implements IGiKbSecGroupFactory
{
	public GiKbBuffSecGroupFactoryService() {
	}

    @Override
    public IGiKbSecGroupPKey newPKey() {
        IGiKbSecGroupPKey pkey =
            new GiKbBuffSecGroupPKey();
        return( pkey );
    }

	public GiKbBuffSecGroupPKey ensurePKey(IGiKbSecGroupPKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbBuffSecGroupPKey) {
			return( (GiKbBuffSecGroupPKey)key );
		}
		else {
			GiKbBuffSecGroupPKey mapped = new GiKbBuffSecGroupPKey();
			mapped.setRequiredClusterId( key.getRequiredClusterId() );
			mapped.setRequiredSecGroupId( key.getRequiredSecGroupId() );
			return( mapped );
		}
	}

	@Override
	public IGiKbSecGroupHPKey newHPKey() {
		IGiKbSecGroupHPKey hpkey =
			new GiKbBuffSecGroupHPKey();
		return( hpkey );
	}

	public GiKbBuffSecGroupHPKey ensureHPKey(IGiKbSecGroupHPKey key) {
		if (key == null) {
			return( null );
		}
		else if( key instanceof GiKbBuffSecGroupHPKey) {
			return( (GiKbBuffSecGroupHPKey)key );
		}
		else {
			GiKbBuffSecGroupHPKey mapped = new GiKbBuffSecGroupHPKey();
			mapped.setAuditClusterId(key.getAuditClusterId());
			mapped.setAuditActionId(key.getAuditActionId());
			mapped.setAuditSessionId(key.getAuditSessionId());
			mapped.setAuditStamp(key.getAuditStamp());
			mapped.setRequiredClusterId( key.getRequiredClusterId() );
			mapped.setRequiredSecGroupId( key.getRequiredSecGroupId() );
			return( mapped );
		}
	}

	@Override
	public IGiKbSecGroupByClusterIdxKey newByClusterIdxKey() {
		IGiKbSecGroupByClusterIdxKey key =
			new GiKbBuffSecGroupByClusterIdxKey();
		return( key );
	}

	public GiKbBuffSecGroupByClusterIdxKey ensureByClusterIdxKey(IGiKbSecGroupByClusterIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbBuffSecGroupByClusterIdxKey) {
			return( (GiKbBuffSecGroupByClusterIdxKey)key );
		}
		else {
			GiKbBuffSecGroupByClusterIdxKey mapped = new GiKbBuffSecGroupByClusterIdxKey();
			mapped.setRequiredClusterId( key.getRequiredClusterId() );
			return( mapped );
		}
	}

	@Override
	public IGiKbSecGroupByClusterVisIdxKey newByClusterVisIdxKey() {
		IGiKbSecGroupByClusterVisIdxKey key =
			new GiKbBuffSecGroupByClusterVisIdxKey();
		return( key );
	}

	public GiKbBuffSecGroupByClusterVisIdxKey ensureByClusterVisIdxKey(IGiKbSecGroupByClusterVisIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbBuffSecGroupByClusterVisIdxKey) {
			return( (GiKbBuffSecGroupByClusterVisIdxKey)key );
		}
		else {
			GiKbBuffSecGroupByClusterVisIdxKey mapped = new GiKbBuffSecGroupByClusterVisIdxKey();
			mapped.setRequiredClusterId( key.getRequiredClusterId() );
			mapped.setRequiredIsVisible( key.getRequiredIsVisible() );
			return( mapped );
		}
	}

	@Override
	public IGiKbSecGroupByUNameIdxKey newByUNameIdxKey() {
		IGiKbSecGroupByUNameIdxKey key =
			new GiKbBuffSecGroupByUNameIdxKey();
		return( key );
	}

	public GiKbBuffSecGroupByUNameIdxKey ensureByUNameIdxKey(IGiKbSecGroupByUNameIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbBuffSecGroupByUNameIdxKey) {
			return( (GiKbBuffSecGroupByUNameIdxKey)key );
		}
		else {
			GiKbBuffSecGroupByUNameIdxKey mapped = new GiKbBuffSecGroupByUNameIdxKey();
			mapped.setRequiredClusterId( key.getRequiredClusterId() );
			mapped.setRequiredName( key.getRequiredName() );
			return( mapped );
		}
	}

	@Override
	public IGiKbSecGroup newRec() {
		IGiKbSecGroup rec =
			new GiKbBuffSecGroup();
		return( rec );
	}

	public GiKbBuffSecGroup ensureRec(IGiKbSecGroup rec) {
		if( rec == null ) {
			return( null );
		}
		else if (rec instanceof GiKbBuffSecGroup) {
			return ((GiKbBuffSecGroup)rec);
		}
		else {	
			switch (rec.getClassCode()) {
				case IGiKbSecGroup.CLASS_CODE: {
					GiKbBuffSecGroup mapped = new GiKbBuffSecGroup();
					mapped.set(rec);
					return(mapped); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureRec",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of GiKbSecGroup",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of GiKbSecGroup");
			}
		}
	}

	@Override
	public IGiKbSecGroupH newHRec() {
		IGiKbSecGroupH hrec =
			new GiKbBuffSecGroupH();
		return( hrec );
	}

	public GiKbBuffSecGroupH ensureHRec(IGiKbSecGroupH hrec) {
		if( hrec == null ) {
			return( null );
		}
		else if (hrec instanceof GiKbBuffSecGroupH) {
			return ((GiKbBuffSecGroupH)hrec);
		}
		else {	
			switch (hrec.getClassCode()) {
				case IGiKbSecGroup.CLASS_CODE: {
					GiKbBuffSecGroupH mapped = new GiKbBuffSecGroupH();
					mapped.set(hrec);
					return(mapped); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureHRec",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of GiKbSecGroup",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of GiKbSecGroup");
			}
		}
	}
}
