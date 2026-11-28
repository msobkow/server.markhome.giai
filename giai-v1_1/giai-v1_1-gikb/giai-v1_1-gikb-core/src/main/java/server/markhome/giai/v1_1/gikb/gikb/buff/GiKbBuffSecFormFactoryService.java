
// Description: Java 25 Factory service implementation for SecForm buffers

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
 *	Java 25 Factory service implementation for SecForm buffers.
 */
@Service("gikb11BuffSecFormFactoryService")
public class GiKbBuffSecFormFactoryService
	implements IGiKbSecFormFactory
{
	public GiKbBuffSecFormFactoryService() {
	}

    @Override
    public IGiKbSecFormPKey newPKey() {
        IGiKbSecFormPKey pkey =
            new GiKbBuffSecFormPKey();
        return( pkey );
    }

	public GiKbBuffSecFormPKey ensurePKey(IGiKbSecFormPKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbBuffSecFormPKey) {
			return( (GiKbBuffSecFormPKey)key );
		}
		else {
			GiKbBuffSecFormPKey mapped = new GiKbBuffSecFormPKey();
			mapped.setRequiredClusterId( key.getRequiredClusterId() );
			mapped.setRequiredSecFormId( key.getRequiredSecFormId() );
			return( mapped );
		}
	}

	@Override
	public IGiKbSecFormHPKey newHPKey() {
		IGiKbSecFormHPKey hpkey =
			new GiKbBuffSecFormHPKey();
		return( hpkey );
	}

	public GiKbBuffSecFormHPKey ensureHPKey(IGiKbSecFormHPKey key) {
		if (key == null) {
			return( null );
		}
		else if( key instanceof GiKbBuffSecFormHPKey) {
			return( (GiKbBuffSecFormHPKey)key );
		}
		else {
			GiKbBuffSecFormHPKey mapped = new GiKbBuffSecFormHPKey();
			mapped.setAuditClusterId(key.getAuditClusterId());
			mapped.setAuditActionId(key.getAuditActionId());
			mapped.setAuditSessionId(key.getAuditSessionId());
			mapped.setAuditStamp(key.getAuditStamp());
			mapped.setRequiredClusterId( key.getRequiredClusterId() );
			mapped.setRequiredSecFormId( key.getRequiredSecFormId() );
			return( mapped );
		}
	}

	@Override
	public IGiKbSecFormByClusterIdxKey newByClusterIdxKey() {
		IGiKbSecFormByClusterIdxKey key =
			new GiKbBuffSecFormByClusterIdxKey();
		return( key );
	}

	public GiKbBuffSecFormByClusterIdxKey ensureByClusterIdxKey(IGiKbSecFormByClusterIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbBuffSecFormByClusterIdxKey) {
			return( (GiKbBuffSecFormByClusterIdxKey)key );
		}
		else {
			GiKbBuffSecFormByClusterIdxKey mapped = new GiKbBuffSecFormByClusterIdxKey();
			mapped.setRequiredClusterId( key.getRequiredClusterId() );
			return( mapped );
		}
	}

	@Override
	public IGiKbSecFormBySecAppIdxKey newBySecAppIdxKey() {
		IGiKbSecFormBySecAppIdxKey key =
			new GiKbBuffSecFormBySecAppIdxKey();
		return( key );
	}

	public GiKbBuffSecFormBySecAppIdxKey ensureBySecAppIdxKey(IGiKbSecFormBySecAppIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbBuffSecFormBySecAppIdxKey) {
			return( (GiKbBuffSecFormBySecAppIdxKey)key );
		}
		else {
			GiKbBuffSecFormBySecAppIdxKey mapped = new GiKbBuffSecFormBySecAppIdxKey();
			mapped.setRequiredClusterId( key.getRequiredClusterId() );
			mapped.setRequiredSecAppId( key.getRequiredSecAppId() );
			return( mapped );
		}
	}

	@Override
	public IGiKbSecFormByUJEEServletIdxKey newByUJEEServletIdxKey() {
		IGiKbSecFormByUJEEServletIdxKey key =
			new GiKbBuffSecFormByUJEEServletIdxKey();
		return( key );
	}

	public GiKbBuffSecFormByUJEEServletIdxKey ensureByUJEEServletIdxKey(IGiKbSecFormByUJEEServletIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbBuffSecFormByUJEEServletIdxKey) {
			return( (GiKbBuffSecFormByUJEEServletIdxKey)key );
		}
		else {
			GiKbBuffSecFormByUJEEServletIdxKey mapped = new GiKbBuffSecFormByUJEEServletIdxKey();
			mapped.setRequiredClusterId( key.getRequiredClusterId() );
			mapped.setRequiredSecAppId( key.getRequiredSecAppId() );
			mapped.setRequiredJEEServletMapName( key.getRequiredJEEServletMapName() );
			return( mapped );
		}
	}

	@Override
	public IGiKbSecForm newRec() {
		IGiKbSecForm rec =
			new GiKbBuffSecForm();
		return( rec );
	}

	public GiKbBuffSecForm ensureRec(IGiKbSecForm rec) {
		if( rec == null ) {
			return( null );
		}
		else if (rec instanceof GiKbBuffSecForm) {
			return ((GiKbBuffSecForm)rec);
		}
		else {	
			switch (rec.getClassCode()) {
				case IGiKbSecForm.CLASS_CODE: {
					GiKbBuffSecForm mapped = new GiKbBuffSecForm();
					mapped.set(rec);
					return(mapped); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureRec",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of GiKbSecForm",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of GiKbSecForm");
			}
		}
	}

	@Override
	public IGiKbSecFormH newHRec() {
		IGiKbSecFormH hrec =
			new GiKbBuffSecFormH();
		return( hrec );
	}

	public GiKbBuffSecFormH ensureHRec(IGiKbSecFormH hrec) {
		if( hrec == null ) {
			return( null );
		}
		else if (hrec instanceof GiKbBuffSecFormH) {
			return ((GiKbBuffSecFormH)hrec);
		}
		else {	
			switch (hrec.getClassCode()) {
				case IGiKbSecForm.CLASS_CODE: {
					GiKbBuffSecFormH mapped = new GiKbBuffSecFormH();
					mapped.set(hrec);
					return(mapped); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureHRec",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of GiKbSecForm",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of GiKbSecForm");
			}
		}
	}
}
