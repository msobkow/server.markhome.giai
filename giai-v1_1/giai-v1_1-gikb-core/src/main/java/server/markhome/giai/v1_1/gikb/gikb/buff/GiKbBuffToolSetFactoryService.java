
// Description: Java 25 Factory service implementation for ToolSet buffers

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
 *	Java 25 Factory service implementation for ToolSet buffers.
 */
@Service("gikb11BuffToolSetFactoryService")
public class GiKbBuffToolSetFactoryService
	implements IGiKbToolSetFactory
{
	public GiKbBuffToolSetFactoryService() {
	}

	@Override
	public IGiKbToolSetHPKey newHPKey() {
		IGiKbToolSetHPKey hpkey =
			new GiKbBuffToolSetHPKey();
		return( hpkey );
	}

	public GiKbBuffToolSetHPKey ensureHPKey(IGiKbToolSetHPKey key) {
		if (key == null) {
			return( null );
		}
		else if( key instanceof GiKbBuffToolSetHPKey) {
			return( (GiKbBuffToolSetHPKey)key );
		}
		else {
			GiKbBuffToolSetHPKey mapped = new GiKbBuffToolSetHPKey();
			mapped.setAuditClusterId(key.getAuditClusterId());
			mapped.setAuditActionId(key.getAuditActionId());
			mapped.setAuditSessionId(key.getAuditSessionId());
			mapped.setAuditStamp(key.getAuditStamp());
			mapped.setRequiredId( key.getRequiredId() );
			return( mapped );
		}
	}

	@Override
	public IGiKbToolSetByNameIdxKey newByNameIdxKey() {
		IGiKbToolSetByNameIdxKey key =
			new GiKbBuffToolSetByNameIdxKey();
		return( key );
	}

	public GiKbBuffToolSetByNameIdxKey ensureByNameIdxKey(IGiKbToolSetByNameIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbBuffToolSetByNameIdxKey) {
			return( (GiKbBuffToolSetByNameIdxKey)key );
		}
		else {
			GiKbBuffToolSetByNameIdxKey mapped = new GiKbBuffToolSetByNameIdxKey();
			mapped.setRequiredName( key.getRequiredName() );
			return( mapped );
		}
	}

	@Override
	public IGiKbToolSetByTool0IdxKey newByTool0IdxKey() {
		IGiKbToolSetByTool0IdxKey key =
			new GiKbBuffToolSetByTool0IdxKey();
		return( key );
	}

	public GiKbBuffToolSetByTool0IdxKey ensureByTool0IdxKey(IGiKbToolSetByTool0IdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbBuffToolSetByTool0IdxKey) {
			return( (GiKbBuffToolSetByTool0IdxKey)key );
		}
		else {
			GiKbBuffToolSetByTool0IdxKey mapped = new GiKbBuffToolSetByTool0IdxKey();
			mapped.setRequiredToolId0( key.getRequiredToolId0() );
			return( mapped );
		}
	}

	@Override
	public IGiKbToolSetByTool1IdxKey newByTool1IdxKey() {
		IGiKbToolSetByTool1IdxKey key =
			new GiKbBuffToolSetByTool1IdxKey();
		return( key );
	}

	public GiKbBuffToolSetByTool1IdxKey ensureByTool1IdxKey(IGiKbToolSetByTool1IdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbBuffToolSetByTool1IdxKey) {
			return( (GiKbBuffToolSetByTool1IdxKey)key );
		}
		else {
			GiKbBuffToolSetByTool1IdxKey mapped = new GiKbBuffToolSetByTool1IdxKey();
			mapped.setOptionalToolId1( key.getOptionalToolId1() );
			return( mapped );
		}
	}

	@Override
	public IGiKbToolSetByTool2IdxKey newByTool2IdxKey() {
		IGiKbToolSetByTool2IdxKey key =
			new GiKbBuffToolSetByTool2IdxKey();
		return( key );
	}

	public GiKbBuffToolSetByTool2IdxKey ensureByTool2IdxKey(IGiKbToolSetByTool2IdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbBuffToolSetByTool2IdxKey) {
			return( (GiKbBuffToolSetByTool2IdxKey)key );
		}
		else {
			GiKbBuffToolSetByTool2IdxKey mapped = new GiKbBuffToolSetByTool2IdxKey();
			mapped.setOptionalToolId2( key.getOptionalToolId2() );
			return( mapped );
		}
	}

	@Override
	public IGiKbToolSetByTool3IdxKey newByTool3IdxKey() {
		IGiKbToolSetByTool3IdxKey key =
			new GiKbBuffToolSetByTool3IdxKey();
		return( key );
	}

	public GiKbBuffToolSetByTool3IdxKey ensureByTool3IdxKey(IGiKbToolSetByTool3IdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbBuffToolSetByTool3IdxKey) {
			return( (GiKbBuffToolSetByTool3IdxKey)key );
		}
		else {
			GiKbBuffToolSetByTool3IdxKey mapped = new GiKbBuffToolSetByTool3IdxKey();
			mapped.setOptionalToolId3( key.getOptionalToolId3() );
			return( mapped );
		}
	}

	@Override
	public IGiKbToolSetByTool4IdxKey newByTool4IdxKey() {
		IGiKbToolSetByTool4IdxKey key =
			new GiKbBuffToolSetByTool4IdxKey();
		return( key );
	}

	public GiKbBuffToolSetByTool4IdxKey ensureByTool4IdxKey(IGiKbToolSetByTool4IdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbBuffToolSetByTool4IdxKey) {
			return( (GiKbBuffToolSetByTool4IdxKey)key );
		}
		else {
			GiKbBuffToolSetByTool4IdxKey mapped = new GiKbBuffToolSetByTool4IdxKey();
			mapped.setOptionalToolId4( key.getOptionalToolId4() );
			return( mapped );
		}
	}

	@Override
	public IGiKbToolSetByTool5IdxKey newByTool5IdxKey() {
		IGiKbToolSetByTool5IdxKey key =
			new GiKbBuffToolSetByTool5IdxKey();
		return( key );
	}

	public GiKbBuffToolSetByTool5IdxKey ensureByTool5IdxKey(IGiKbToolSetByTool5IdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbBuffToolSetByTool5IdxKey) {
			return( (GiKbBuffToolSetByTool5IdxKey)key );
		}
		else {
			GiKbBuffToolSetByTool5IdxKey mapped = new GiKbBuffToolSetByTool5IdxKey();
			mapped.setOptionalToolId5( key.getOptionalToolId5() );
			return( mapped );
		}
	}

	@Override
	public IGiKbToolSetByTool6IdxKey newByTool6IdxKey() {
		IGiKbToolSetByTool6IdxKey key =
			new GiKbBuffToolSetByTool6IdxKey();
		return( key );
	}

	public GiKbBuffToolSetByTool6IdxKey ensureByTool6IdxKey(IGiKbToolSetByTool6IdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbBuffToolSetByTool6IdxKey) {
			return( (GiKbBuffToolSetByTool6IdxKey)key );
		}
		else {
			GiKbBuffToolSetByTool6IdxKey mapped = new GiKbBuffToolSetByTool6IdxKey();
			mapped.setOptionalToolId6( key.getOptionalToolId6() );
			return( mapped );
		}
	}

	@Override
	public IGiKbToolSetByTool7IdxKey newByTool7IdxKey() {
		IGiKbToolSetByTool7IdxKey key =
			new GiKbBuffToolSetByTool7IdxKey();
		return( key );
	}

	public GiKbBuffToolSetByTool7IdxKey ensureByTool7IdxKey(IGiKbToolSetByTool7IdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbBuffToolSetByTool7IdxKey) {
			return( (GiKbBuffToolSetByTool7IdxKey)key );
		}
		else {
			GiKbBuffToolSetByTool7IdxKey mapped = new GiKbBuffToolSetByTool7IdxKey();
			mapped.setOptionalToolId7( key.getOptionalToolId7() );
			return( mapped );
		}
	}

	@Override
	public IGiKbToolSet newRec() {
		IGiKbToolSet rec =
			new GiKbBuffToolSet();
		return( rec );
	}

	public GiKbBuffToolSet ensureRec(IGiKbToolSet rec) {
		if( rec == null ) {
			return( null );
		}
		else if (rec instanceof GiKbBuffToolSet) {
			return ((GiKbBuffToolSet)rec);
		}
		else {	
			switch (rec.getClassCode()) {
				case IGiKbToolSet.CLASS_CODE: {
					GiKbBuffToolSet mapped = new GiKbBuffToolSet();
					mapped.set(rec);
					return(mapped); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureRec",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of GiKbToolSet",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of GiKbToolSet");
			}
		}
	}

	@Override
	public IGiKbToolSetH newHRec() {
		IGiKbToolSetH hrec =
			new GiKbBuffToolSetH();
		return( hrec );
	}

	public GiKbBuffToolSetH ensureHRec(IGiKbToolSetH hrec) {
		if( hrec == null ) {
			return( null );
		}
		else if (hrec instanceof GiKbBuffToolSetH) {
			return ((GiKbBuffToolSetH)hrec);
		}
		else {	
			switch (hrec.getClassCode()) {
				case IGiKbToolSet.CLASS_CODE: {
					GiKbBuffToolSetH mapped = new GiKbBuffToolSetH();
					mapped.set(hrec);
					return(mapped); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureHRec",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of GiKbToolSet",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of GiKbToolSet");
			}
		}
	}
}
