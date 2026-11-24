
// Description: Java 25 Factory service implementation for SecUser buffers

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
 *	Java 25 Factory service implementation for SecUser buffers.
 */
@Service("gikb11BuffSecUserFactoryService")
public class GiKbBuffSecUserFactoryService
	implements IGiKbSecUserFactory
{
	public GiKbBuffSecUserFactoryService() {
	}

	@Override
	public IGiKbSecUserHPKey newHPKey() {
		IGiKbSecUserHPKey hpkey =
			new GiKbBuffSecUserHPKey();
		return( hpkey );
	}

	public GiKbBuffSecUserHPKey ensureHPKey(IGiKbSecUserHPKey key) {
		if (key == null) {
			return( null );
		}
		else if( key instanceof GiKbBuffSecUserHPKey) {
			return( (GiKbBuffSecUserHPKey)key );
		}
		else {
			GiKbBuffSecUserHPKey mapped = new GiKbBuffSecUserHPKey();
			mapped.setAuditClusterId(key.getAuditClusterId());
			mapped.setAuditActionId(key.getAuditActionId());
			mapped.setAuditSessionId(key.getAuditSessionId());
			mapped.setAuditStamp(key.getAuditStamp());
			mapped.setRequiredSecUserId( key.getRequiredSecUserId() );
			return( mapped );
		}
	}

	@Override
	public IGiKbSecUserByULoginIdxKey newByULoginIdxKey() {
		IGiKbSecUserByULoginIdxKey key =
			new GiKbBuffSecUserByULoginIdxKey();
		return( key );
	}

	public GiKbBuffSecUserByULoginIdxKey ensureByULoginIdxKey(IGiKbSecUserByULoginIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbBuffSecUserByULoginIdxKey) {
			return( (GiKbBuffSecUserByULoginIdxKey)key );
		}
		else {
			GiKbBuffSecUserByULoginIdxKey mapped = new GiKbBuffSecUserByULoginIdxKey();
			mapped.setRequiredLoginId( key.getRequiredLoginId() );
			return( mapped );
		}
	}

	@Override
	public IGiKbSecUserByEMConfIdxKey newByEMConfIdxKey() {
		IGiKbSecUserByEMConfIdxKey key =
			new GiKbBuffSecUserByEMConfIdxKey();
		return( key );
	}

	public GiKbBuffSecUserByEMConfIdxKey ensureByEMConfIdxKey(IGiKbSecUserByEMConfIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbBuffSecUserByEMConfIdxKey) {
			return( (GiKbBuffSecUserByEMConfIdxKey)key );
		}
		else {
			GiKbBuffSecUserByEMConfIdxKey mapped = new GiKbBuffSecUserByEMConfIdxKey();
			mapped.setOptionalEMailConfirmUuid( key.getOptionalEMailConfirmUuid() );
			return( mapped );
		}
	}

	@Override
	public IGiKbSecUserByPwdResetIdxKey newByPwdResetIdxKey() {
		IGiKbSecUserByPwdResetIdxKey key =
			new GiKbBuffSecUserByPwdResetIdxKey();
		return( key );
	}

	public GiKbBuffSecUserByPwdResetIdxKey ensureByPwdResetIdxKey(IGiKbSecUserByPwdResetIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbBuffSecUserByPwdResetIdxKey) {
			return( (GiKbBuffSecUserByPwdResetIdxKey)key );
		}
		else {
			GiKbBuffSecUserByPwdResetIdxKey mapped = new GiKbBuffSecUserByPwdResetIdxKey();
			mapped.setOptionalPasswordResetUuid( key.getOptionalPasswordResetUuid() );
			return( mapped );
		}
	}

	@Override
	public IGiKbSecUserByDefDevIdxKey newByDefDevIdxKey() {
		IGiKbSecUserByDefDevIdxKey key =
			new GiKbBuffSecUserByDefDevIdxKey();
		return( key );
	}

	public GiKbBuffSecUserByDefDevIdxKey ensureByDefDevIdxKey(IGiKbSecUserByDefDevIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbBuffSecUserByDefDevIdxKey) {
			return( (GiKbBuffSecUserByDefDevIdxKey)key );
		}
		else {
			GiKbBuffSecUserByDefDevIdxKey mapped = new GiKbBuffSecUserByDefDevIdxKey();
			mapped.setOptionalDfltDevUserId( key.getOptionalDfltDevUserId() );
			mapped.setOptionalDfltDevName( key.getOptionalDfltDevName() );
			return( mapped );
		}
	}

	@Override
	public IGiKbSecUser newRec() {
		IGiKbSecUser rec =
			new GiKbBuffSecUser();
		return( rec );
	}

	public GiKbBuffSecUser ensureRec(IGiKbSecUser rec) {
		if( rec == null ) {
			return( null );
		}
		else if (rec instanceof GiKbBuffSecUser) {
			return ((GiKbBuffSecUser)rec);
		}
		else {	
			switch (rec.getClassCode()) {
				case IGiKbSecUser.CLASS_CODE: {
					GiKbBuffSecUser mapped = new GiKbBuffSecUser();
					mapped.set(rec);
					return(mapped); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureRec",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of GiKbSecUser",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of GiKbSecUser");
			}
		}
	}

	@Override
	public IGiKbSecUserH newHRec() {
		IGiKbSecUserH hrec =
			new GiKbBuffSecUserH();
		return( hrec );
	}

	public GiKbBuffSecUserH ensureHRec(IGiKbSecUserH hrec) {
		if( hrec == null ) {
			return( null );
		}
		else if (hrec instanceof GiKbBuffSecUserH) {
			return ((GiKbBuffSecUserH)hrec);
		}
		else {	
			switch (hrec.getClassCode()) {
				case IGiKbSecUser.CLASS_CODE: {
					GiKbBuffSecUserH mapped = new GiKbBuffSecUserH();
					mapped.set(hrec);
					return(mapped); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureHRec",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of GiKbSecUser",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of GiKbSecUser");
			}
		}
	}
}
