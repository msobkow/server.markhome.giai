
// Description: Java 25 Factory service implementation for DefClass buffers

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
 *	Java 25 Factory service implementation for DefClass buffers.
 */
@Service("gikb11BuffDefClassFactoryService")
public class GiKbBuffDefClassFactoryService
	implements IGiKbDefClassFactory
{
	public GiKbBuffDefClassFactoryService() {
	}

	@Override
	public IGiKbDefClassHPKey newHPKey() {
		IGiKbDefClassHPKey hpkey =
			new GiKbBuffDefClassHPKey();
		return( hpkey );
	}

	public GiKbBuffDefClassHPKey ensureHPKey(IGiKbDefClassHPKey key) {
		if (key == null) {
			return( null );
		}
		else if( key instanceof GiKbBuffDefClassHPKey) {
			return( (GiKbBuffDefClassHPKey)key );
		}
		else {
			GiKbBuffDefClassHPKey mapped = new GiKbBuffDefClassHPKey();
			mapped.setAuditClusterId(key.getAuditClusterId());
			mapped.setAuditActionId(key.getAuditActionId());
			mapped.setAuditSessionId(key.getAuditSessionId());
			mapped.setAuditStamp(key.getAuditStamp());
			mapped.setRequiredId( key.getRequiredId() );
			return( mapped );
		}
	}

	@Override
	public IGiKbDefClassByNameIdxKey newByNameIdxKey() {
		IGiKbDefClassByNameIdxKey key =
			new GiKbBuffDefClassByNameIdxKey();
		return( key );
	}

	public GiKbBuffDefClassByNameIdxKey ensureByNameIdxKey(IGiKbDefClassByNameIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbBuffDefClassByNameIdxKey) {
			return( (GiKbBuffDefClassByNameIdxKey)key );
		}
		else {
			GiKbBuffDefClassByNameIdxKey mapped = new GiKbBuffDefClassByNameIdxKey();
			mapped.setRequiredName( key.getRequiredName() );
			return( mapped );
		}
	}

	@Override
	public IGiKbDefClassByBaseIdxKey newByBaseIdxKey() {
		IGiKbDefClassByBaseIdxKey key =
			new GiKbBuffDefClassByBaseIdxKey();
		return( key );
	}

	public GiKbBuffDefClassByBaseIdxKey ensureByBaseIdxKey(IGiKbDefClassByBaseIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbBuffDefClassByBaseIdxKey) {
			return( (GiKbBuffDefClassByBaseIdxKey)key );
		}
		else {
			GiKbBuffDefClassByBaseIdxKey mapped = new GiKbBuffDefClassByBaseIdxKey();
			mapped.setOptionalBaseId( key.getOptionalBaseId() );
			return( mapped );
		}
	}

	@Override
	public IGiKbDefClass newRec() {
		IGiKbDefClass rec =
			new GiKbBuffDefClass();
		return( rec );
	}

	public GiKbBuffDefClass ensureRec(IGiKbDefClass rec) {
		if( rec == null ) {
			return( null );
		}
		else if (rec instanceof GiKbBuffDefClass) {
			return ((GiKbBuffDefClass)rec);
		}
		else {	
			switch (rec.getClassCode()) {
				case IGiKbDefClass.CLASS_CODE: {
					GiKbBuffDefClass mapped = new GiKbBuffDefClass();
					mapped.set(rec);
					return(mapped); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureRec",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of GiKbDefClass",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of GiKbDefClass");
			}
		}
	}

	@Override
	public IGiKbDefClassH newHRec() {
		IGiKbDefClassH hrec =
			new GiKbBuffDefClassH();
		return( hrec );
	}

	public GiKbBuffDefClassH ensureHRec(IGiKbDefClassH hrec) {
		if( hrec == null ) {
			return( null );
		}
		else if (hrec instanceof GiKbBuffDefClassH) {
			return ((GiKbBuffDefClassH)hrec);
		}
		else {	
			switch (hrec.getClassCode()) {
				case IGiKbDefClass.CLASS_CODE: {
					GiKbBuffDefClassH mapped = new GiKbBuffDefClassH();
					mapped.set(hrec);
					return(mapped); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureHRec",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of GiKbDefClass",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of GiKbDefClass");
			}
		}
	}
}
