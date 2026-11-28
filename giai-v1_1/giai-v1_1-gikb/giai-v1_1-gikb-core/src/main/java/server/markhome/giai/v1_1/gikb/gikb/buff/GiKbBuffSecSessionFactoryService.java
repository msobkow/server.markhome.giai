
// Description: Java 25 Factory service implementation for SecSession buffers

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
 *	Java 25 Factory service implementation for SecSession buffers.
 */
@Service("gikb11BuffSecSessionFactoryService")
public class GiKbBuffSecSessionFactoryService
	implements IGiKbSecSessionFactory
{
	public GiKbBuffSecSessionFactoryService() {
	}

	@Override
	public IGiKbSecSessionHPKey newHPKey() {
		IGiKbSecSessionHPKey hpkey =
			new GiKbBuffSecSessionHPKey();
		return( hpkey );
	}

	public GiKbBuffSecSessionHPKey ensureHPKey(IGiKbSecSessionHPKey key) {
		if (key == null) {
			return( null );
		}
		else if( key instanceof GiKbBuffSecSessionHPKey) {
			return( (GiKbBuffSecSessionHPKey)key );
		}
		else {
			GiKbBuffSecSessionHPKey mapped = new GiKbBuffSecSessionHPKey();
			mapped.setAuditClusterId(key.getAuditClusterId());
			mapped.setAuditActionId(key.getAuditActionId());
			mapped.setAuditSessionId(key.getAuditSessionId());
			mapped.setAuditStamp(key.getAuditStamp());
			mapped.setRequiredSecSessionId( key.getRequiredSecSessionId() );
			return( mapped );
		}
	}

	@Override
	public IGiKbSecSessionBySecUserIdxKey newBySecUserIdxKey() {
		IGiKbSecSessionBySecUserIdxKey key =
			new GiKbBuffSecSessionBySecUserIdxKey();
		return( key );
	}

	public GiKbBuffSecSessionBySecUserIdxKey ensureBySecUserIdxKey(IGiKbSecSessionBySecUserIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbBuffSecSessionBySecUserIdxKey) {
			return( (GiKbBuffSecSessionBySecUserIdxKey)key );
		}
		else {
			GiKbBuffSecSessionBySecUserIdxKey mapped = new GiKbBuffSecSessionBySecUserIdxKey();
			mapped.setRequiredSecUserId( key.getRequiredSecUserId() );
			return( mapped );
		}
	}

	@Override
	public IGiKbSecSessionBySecDevIdxKey newBySecDevIdxKey() {
		IGiKbSecSessionBySecDevIdxKey key =
			new GiKbBuffSecSessionBySecDevIdxKey();
		return( key );
	}

	public GiKbBuffSecSessionBySecDevIdxKey ensureBySecDevIdxKey(IGiKbSecSessionBySecDevIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbBuffSecSessionBySecDevIdxKey) {
			return( (GiKbBuffSecSessionBySecDevIdxKey)key );
		}
		else {
			GiKbBuffSecSessionBySecDevIdxKey mapped = new GiKbBuffSecSessionBySecDevIdxKey();
			mapped.setRequiredSecUserId( key.getRequiredSecUserId() );
			mapped.setOptionalSecDevName( key.getOptionalSecDevName() );
			return( mapped );
		}
	}

	@Override
	public IGiKbSecSessionByStartIdxKey newByStartIdxKey() {
		IGiKbSecSessionByStartIdxKey key =
			new GiKbBuffSecSessionByStartIdxKey();
		return( key );
	}

	public GiKbBuffSecSessionByStartIdxKey ensureByStartIdxKey(IGiKbSecSessionByStartIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbBuffSecSessionByStartIdxKey) {
			return( (GiKbBuffSecSessionByStartIdxKey)key );
		}
		else {
			GiKbBuffSecSessionByStartIdxKey mapped = new GiKbBuffSecSessionByStartIdxKey();
			mapped.setRequiredSecUserId( key.getRequiredSecUserId() );
			mapped.setRequiredStart( key.getRequiredStart() );
			return( mapped );
		}
	}

	@Override
	public IGiKbSecSessionByFinishIdxKey newByFinishIdxKey() {
		IGiKbSecSessionByFinishIdxKey key =
			new GiKbBuffSecSessionByFinishIdxKey();
		return( key );
	}

	public GiKbBuffSecSessionByFinishIdxKey ensureByFinishIdxKey(IGiKbSecSessionByFinishIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbBuffSecSessionByFinishIdxKey) {
			return( (GiKbBuffSecSessionByFinishIdxKey)key );
		}
		else {
			GiKbBuffSecSessionByFinishIdxKey mapped = new GiKbBuffSecSessionByFinishIdxKey();
			mapped.setRequiredSecUserId( key.getRequiredSecUserId() );
			mapped.setOptionalFinish( key.getOptionalFinish() );
			return( mapped );
		}
	}

	@Override
	public IGiKbSecSessionBySecProxyIdxKey newBySecProxyIdxKey() {
		IGiKbSecSessionBySecProxyIdxKey key =
			new GiKbBuffSecSessionBySecProxyIdxKey();
		return( key );
	}

	public GiKbBuffSecSessionBySecProxyIdxKey ensureBySecProxyIdxKey(IGiKbSecSessionBySecProxyIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbBuffSecSessionBySecProxyIdxKey) {
			return( (GiKbBuffSecSessionBySecProxyIdxKey)key );
		}
		else {
			GiKbBuffSecSessionBySecProxyIdxKey mapped = new GiKbBuffSecSessionBySecProxyIdxKey();
			mapped.setOptionalSecProxyId( key.getOptionalSecProxyId() );
			return( mapped );
		}
	}

	@Override
	public IGiKbSecSession newRec() {
		IGiKbSecSession rec =
			new GiKbBuffSecSession();
		return( rec );
	}

	public GiKbBuffSecSession ensureRec(IGiKbSecSession rec) {
		if( rec == null ) {
			return( null );
		}
		else if (rec instanceof GiKbBuffSecSession) {
			return ((GiKbBuffSecSession)rec);
		}
		else {	
			switch (rec.getClassCode()) {
				case IGiKbSecSession.CLASS_CODE: {
					GiKbBuffSecSession mapped = new GiKbBuffSecSession();
					mapped.set(rec);
					return(mapped); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureRec",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of GiKbSecSession",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of GiKbSecSession");
			}
		}
	}

	@Override
	public IGiKbSecSessionH newHRec() {
		IGiKbSecSessionH hrec =
			new GiKbBuffSecSessionH();
		return( hrec );
	}

	public GiKbBuffSecSessionH ensureHRec(IGiKbSecSessionH hrec) {
		if( hrec == null ) {
			return( null );
		}
		else if (hrec instanceof GiKbBuffSecSessionH) {
			return ((GiKbBuffSecSessionH)hrec);
		}
		else {	
			switch (hrec.getClassCode()) {
				case IGiKbSecSession.CLASS_CODE: {
					GiKbBuffSecSessionH mapped = new GiKbBuffSecSessionH();
					mapped.set(hrec);
					return(mapped); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureHRec",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of GiKbSecSession",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of GiKbSecSession");
			}
		}
	}
}
