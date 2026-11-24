
// Description: Java 25 Factory service implementation for Tool buffers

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
 *	Java 25 Factory service implementation for Tool buffers.
 */
@Service("gikb11BuffToolFactoryService")
public class GiKbBuffToolFactoryService
	implements IGiKbToolFactory
{
	public GiKbBuffToolFactoryService() {
	}

	@Override
	public IGiKbToolHPKey newHPKey() {
		IGiKbToolHPKey hpkey =
			new GiKbBuffToolHPKey();
		return( hpkey );
	}

	public GiKbBuffToolHPKey ensureHPKey(IGiKbToolHPKey key) {
		if (key == null) {
			return( null );
		}
		else if( key instanceof GiKbBuffToolHPKey) {
			return( (GiKbBuffToolHPKey)key );
		}
		else {
			GiKbBuffToolHPKey mapped = new GiKbBuffToolHPKey();
			mapped.setAuditClusterId(key.getAuditClusterId());
			mapped.setAuditActionId(key.getAuditActionId());
			mapped.setAuditSessionId(key.getAuditSessionId());
			mapped.setAuditStamp(key.getAuditStamp());
			mapped.setRequiredId( key.getRequiredId() );
			return( mapped );
		}
	}

	@Override
	public IGiKbToolByNameIdxKey newByNameIdxKey() {
		IGiKbToolByNameIdxKey key =
			new GiKbBuffToolByNameIdxKey();
		return( key );
	}

	public GiKbBuffToolByNameIdxKey ensureByNameIdxKey(IGiKbToolByNameIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbBuffToolByNameIdxKey) {
			return( (GiKbBuffToolByNameIdxKey)key );
		}
		else {
			GiKbBuffToolByNameIdxKey mapped = new GiKbBuffToolByNameIdxKey();
			mapped.setRequiredName( key.getRequiredName() );
			return( mapped );
		}
	}

	@Override
	public IGiKbToolByReplacesIdxKey newByReplacesIdxKey() {
		IGiKbToolByReplacesIdxKey key =
			new GiKbBuffToolByReplacesIdxKey();
		return( key );
	}

	public GiKbBuffToolByReplacesIdxKey ensureByReplacesIdxKey(IGiKbToolByReplacesIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbBuffToolByReplacesIdxKey) {
			return( (GiKbBuffToolByReplacesIdxKey)key );
		}
		else {
			GiKbBuffToolByReplacesIdxKey mapped = new GiKbBuffToolByReplacesIdxKey();
			mapped.setOptionalReplacesId( key.getOptionalReplacesId() );
			return( mapped );
		}
	}

	@Override
	public IGiKbTool newRec() {
		IGiKbTool rec =
			new GiKbBuffTool();
		return( rec );
	}

	public GiKbBuffTool ensureRec(IGiKbTool rec) {
		if( rec == null ) {
			return( null );
		}
		else if (rec instanceof GiKbBuffTool) {
			return ((GiKbBuffTool)rec);
		}
		else {	
			switch (rec.getClassCode()) {
				case IGiKbTool.CLASS_CODE: {
					GiKbBuffTool mapped = new GiKbBuffTool();
					mapped.set(rec);
					return(mapped); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureRec",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of GiKbTool",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of GiKbTool");
			}
		}
	}

	@Override
	public IGiKbToolH newHRec() {
		IGiKbToolH hrec =
			new GiKbBuffToolH();
		return( hrec );
	}

	public GiKbBuffToolH ensureHRec(IGiKbToolH hrec) {
		if( hrec == null ) {
			return( null );
		}
		else if (hrec instanceof GiKbBuffToolH) {
			return ((GiKbBuffToolH)hrec);
		}
		else {	
			switch (hrec.getClassCode()) {
				case IGiKbTool.CLASS_CODE: {
					GiKbBuffToolH mapped = new GiKbBuffToolH();
					mapped.set(hrec);
					return(mapped); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureHRec",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of GiKbTool",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of GiKbTool");
			}
		}
	}
}
