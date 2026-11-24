
// Description: Java 25 Factory service implementation for SecGroupForm buffers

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
 *	Java 25 Factory service implementation for SecGroupForm buffers.
 */
@Service("gikb11BuffSecGroupFormFactoryService")
public class GiKbBuffSecGroupFormFactoryService
	implements IGiKbSecGroupFormFactory
{
	public GiKbBuffSecGroupFormFactoryService() {
	}

    @Override
    public IGiKbSecGroupFormPKey newPKey() {
        IGiKbSecGroupFormPKey pkey =
            new GiKbBuffSecGroupFormPKey();
        return( pkey );
    }

	public GiKbBuffSecGroupFormPKey ensurePKey(IGiKbSecGroupFormPKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbBuffSecGroupFormPKey) {
			return( (GiKbBuffSecGroupFormPKey)key );
		}
		else {
			GiKbBuffSecGroupFormPKey mapped = new GiKbBuffSecGroupFormPKey();
			mapped.setRequiredClusterId( key.getRequiredClusterId() );
			mapped.setRequiredSecGroupFormId( key.getRequiredSecGroupFormId() );
			return( mapped );
		}
	}

	@Override
	public IGiKbSecGroupFormHPKey newHPKey() {
		IGiKbSecGroupFormHPKey hpkey =
			new GiKbBuffSecGroupFormHPKey();
		return( hpkey );
	}

	public GiKbBuffSecGroupFormHPKey ensureHPKey(IGiKbSecGroupFormHPKey key) {
		if (key == null) {
			return( null );
		}
		else if( key instanceof GiKbBuffSecGroupFormHPKey) {
			return( (GiKbBuffSecGroupFormHPKey)key );
		}
		else {
			GiKbBuffSecGroupFormHPKey mapped = new GiKbBuffSecGroupFormHPKey();
			mapped.setAuditClusterId(key.getAuditClusterId());
			mapped.setAuditActionId(key.getAuditActionId());
			mapped.setAuditSessionId(key.getAuditSessionId());
			mapped.setAuditStamp(key.getAuditStamp());
			mapped.setRequiredClusterId( key.getRequiredClusterId() );
			mapped.setRequiredSecGroupFormId( key.getRequiredSecGroupFormId() );
			return( mapped );
		}
	}

	@Override
	public IGiKbSecGroupFormByClusterIdxKey newByClusterIdxKey() {
		IGiKbSecGroupFormByClusterIdxKey key =
			new GiKbBuffSecGroupFormByClusterIdxKey();
		return( key );
	}

	public GiKbBuffSecGroupFormByClusterIdxKey ensureByClusterIdxKey(IGiKbSecGroupFormByClusterIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbBuffSecGroupFormByClusterIdxKey) {
			return( (GiKbBuffSecGroupFormByClusterIdxKey)key );
		}
		else {
			GiKbBuffSecGroupFormByClusterIdxKey mapped = new GiKbBuffSecGroupFormByClusterIdxKey();
			mapped.setRequiredClusterId( key.getRequiredClusterId() );
			return( mapped );
		}
	}

	@Override
	public IGiKbSecGroupFormByGroupIdxKey newByGroupIdxKey() {
		IGiKbSecGroupFormByGroupIdxKey key =
			new GiKbBuffSecGroupFormByGroupIdxKey();
		return( key );
	}

	public GiKbBuffSecGroupFormByGroupIdxKey ensureByGroupIdxKey(IGiKbSecGroupFormByGroupIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbBuffSecGroupFormByGroupIdxKey) {
			return( (GiKbBuffSecGroupFormByGroupIdxKey)key );
		}
		else {
			GiKbBuffSecGroupFormByGroupIdxKey mapped = new GiKbBuffSecGroupFormByGroupIdxKey();
			mapped.setRequiredClusterId( key.getRequiredClusterId() );
			mapped.setRequiredSecGroupId( key.getRequiredSecGroupId() );
			return( mapped );
		}
	}

	@Override
	public IGiKbSecGroupFormByAppIdxKey newByAppIdxKey() {
		IGiKbSecGroupFormByAppIdxKey key =
			new GiKbBuffSecGroupFormByAppIdxKey();
		return( key );
	}

	public GiKbBuffSecGroupFormByAppIdxKey ensureByAppIdxKey(IGiKbSecGroupFormByAppIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbBuffSecGroupFormByAppIdxKey) {
			return( (GiKbBuffSecGroupFormByAppIdxKey)key );
		}
		else {
			GiKbBuffSecGroupFormByAppIdxKey mapped = new GiKbBuffSecGroupFormByAppIdxKey();
			mapped.setRequiredClusterId( key.getRequiredClusterId() );
			mapped.setRequiredSecAppId( key.getRequiredSecAppId() );
			return( mapped );
		}
	}

	@Override
	public IGiKbSecGroupFormByFormIdxKey newByFormIdxKey() {
		IGiKbSecGroupFormByFormIdxKey key =
			new GiKbBuffSecGroupFormByFormIdxKey();
		return( key );
	}

	public GiKbBuffSecGroupFormByFormIdxKey ensureByFormIdxKey(IGiKbSecGroupFormByFormIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbBuffSecGroupFormByFormIdxKey) {
			return( (GiKbBuffSecGroupFormByFormIdxKey)key );
		}
		else {
			GiKbBuffSecGroupFormByFormIdxKey mapped = new GiKbBuffSecGroupFormByFormIdxKey();
			mapped.setRequiredClusterId( key.getRequiredClusterId() );
			mapped.setRequiredSecFormId( key.getRequiredSecFormId() );
			return( mapped );
		}
	}

	@Override
	public IGiKbSecGroupFormByUFormIdxKey newByUFormIdxKey() {
		IGiKbSecGroupFormByUFormIdxKey key =
			new GiKbBuffSecGroupFormByUFormIdxKey();
		return( key );
	}

	public GiKbBuffSecGroupFormByUFormIdxKey ensureByUFormIdxKey(IGiKbSecGroupFormByUFormIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbBuffSecGroupFormByUFormIdxKey) {
			return( (GiKbBuffSecGroupFormByUFormIdxKey)key );
		}
		else {
			GiKbBuffSecGroupFormByUFormIdxKey mapped = new GiKbBuffSecGroupFormByUFormIdxKey();
			mapped.setRequiredClusterId( key.getRequiredClusterId() );
			mapped.setRequiredSecGroupId( key.getRequiredSecGroupId() );
			mapped.setRequiredSecFormId( key.getRequiredSecFormId() );
			return( mapped );
		}
	}

	@Override
	public IGiKbSecGroupForm newRec() {
		IGiKbSecGroupForm rec =
			new GiKbBuffSecGroupForm();
		return( rec );
	}

	public GiKbBuffSecGroupForm ensureRec(IGiKbSecGroupForm rec) {
		if( rec == null ) {
			return( null );
		}
		else if (rec instanceof GiKbBuffSecGroupForm) {
			return ((GiKbBuffSecGroupForm)rec);
		}
		else {	
			switch (rec.getClassCode()) {
				case IGiKbSecGroupForm.CLASS_CODE: {
					GiKbBuffSecGroupForm mapped = new GiKbBuffSecGroupForm();
					mapped.set(rec);
					return(mapped); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureRec",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of GiKbSecGroupForm",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of GiKbSecGroupForm");
			}
		}
	}

	@Override
	public IGiKbSecGroupFormH newHRec() {
		IGiKbSecGroupFormH hrec =
			new GiKbBuffSecGroupFormH();
		return( hrec );
	}

	public GiKbBuffSecGroupFormH ensureHRec(IGiKbSecGroupFormH hrec) {
		if( hrec == null ) {
			return( null );
		}
		else if (hrec instanceof GiKbBuffSecGroupFormH) {
			return ((GiKbBuffSecGroupFormH)hrec);
		}
		else {	
			switch (hrec.getClassCode()) {
				case IGiKbSecGroupForm.CLASS_CODE: {
					GiKbBuffSecGroupFormH mapped = new GiKbBuffSecGroupFormH();
					mapped.set(hrec);
					return(mapped); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureHRec",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of GiKbSecGroupForm",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of GiKbSecGroupForm");
			}
		}
	}
}
