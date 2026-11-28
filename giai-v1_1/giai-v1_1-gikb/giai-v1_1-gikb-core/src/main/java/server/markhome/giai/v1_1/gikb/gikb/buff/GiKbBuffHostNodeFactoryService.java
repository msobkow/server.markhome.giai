
// Description: Java 25 Factory service implementation for HostNode buffers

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
 *	Java 25 Factory service implementation for HostNode buffers.
 */
@Service("gikb11BuffHostNodeFactoryService")
public class GiKbBuffHostNodeFactoryService
	implements IGiKbHostNodeFactory
{
	public GiKbBuffHostNodeFactoryService() {
	}

    @Override
    public IGiKbHostNodePKey newPKey() {
        IGiKbHostNodePKey pkey =
            new GiKbBuffHostNodePKey();
        return( pkey );
    }

	public GiKbBuffHostNodePKey ensurePKey(IGiKbHostNodePKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbBuffHostNodePKey) {
			return( (GiKbBuffHostNodePKey)key );
		}
		else {
			GiKbBuffHostNodePKey mapped = new GiKbBuffHostNodePKey();
			mapped.setRequiredClusterId( key.getRequiredClusterId() );
			mapped.setRequiredHostNodeId( key.getRequiredHostNodeId() );
			return( mapped );
		}
	}

	@Override
	public IGiKbHostNodeHPKey newHPKey() {
		IGiKbHostNodeHPKey hpkey =
			new GiKbBuffHostNodeHPKey();
		return( hpkey );
	}

	public GiKbBuffHostNodeHPKey ensureHPKey(IGiKbHostNodeHPKey key) {
		if (key == null) {
			return( null );
		}
		else if( key instanceof GiKbBuffHostNodeHPKey) {
			return( (GiKbBuffHostNodeHPKey)key );
		}
		else {
			GiKbBuffHostNodeHPKey mapped = new GiKbBuffHostNodeHPKey();
			mapped.setAuditClusterId(key.getAuditClusterId());
			mapped.setAuditActionId(key.getAuditActionId());
			mapped.setAuditSessionId(key.getAuditSessionId());
			mapped.setAuditStamp(key.getAuditStamp());
			mapped.setRequiredClusterId( key.getRequiredClusterId() );
			mapped.setRequiredHostNodeId( key.getRequiredHostNodeId() );
			return( mapped );
		}
	}

	@Override
	public IGiKbHostNodeByClusterIdxKey newByClusterIdxKey() {
		IGiKbHostNodeByClusterIdxKey key =
			new GiKbBuffHostNodeByClusterIdxKey();
		return( key );
	}

	public GiKbBuffHostNodeByClusterIdxKey ensureByClusterIdxKey(IGiKbHostNodeByClusterIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbBuffHostNodeByClusterIdxKey) {
			return( (GiKbBuffHostNodeByClusterIdxKey)key );
		}
		else {
			GiKbBuffHostNodeByClusterIdxKey mapped = new GiKbBuffHostNodeByClusterIdxKey();
			mapped.setRequiredClusterId( key.getRequiredClusterId() );
			return( mapped );
		}
	}

	@Override
	public IGiKbHostNodeByUDescrIdxKey newByUDescrIdxKey() {
		IGiKbHostNodeByUDescrIdxKey key =
			new GiKbBuffHostNodeByUDescrIdxKey();
		return( key );
	}

	public GiKbBuffHostNodeByUDescrIdxKey ensureByUDescrIdxKey(IGiKbHostNodeByUDescrIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbBuffHostNodeByUDescrIdxKey) {
			return( (GiKbBuffHostNodeByUDescrIdxKey)key );
		}
		else {
			GiKbBuffHostNodeByUDescrIdxKey mapped = new GiKbBuffHostNodeByUDescrIdxKey();
			mapped.setRequiredClusterId( key.getRequiredClusterId() );
			mapped.setRequiredDescription( key.getRequiredDescription() );
			return( mapped );
		}
	}

	@Override
	public IGiKbHostNodeByHostNameIdxKey newByHostNameIdxKey() {
		IGiKbHostNodeByHostNameIdxKey key =
			new GiKbBuffHostNodeByHostNameIdxKey();
		return( key );
	}

	public GiKbBuffHostNodeByHostNameIdxKey ensureByHostNameIdxKey(IGiKbHostNodeByHostNameIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbBuffHostNodeByHostNameIdxKey) {
			return( (GiKbBuffHostNodeByHostNameIdxKey)key );
		}
		else {
			GiKbBuffHostNodeByHostNameIdxKey mapped = new GiKbBuffHostNodeByHostNameIdxKey();
			mapped.setRequiredClusterId( key.getRequiredClusterId() );
			mapped.setRequiredHostName( key.getRequiredHostName() );
			return( mapped );
		}
	}

	@Override
	public IGiKbHostNode newRec() {
		IGiKbHostNode rec =
			new GiKbBuffHostNode();
		return( rec );
	}

	public GiKbBuffHostNode ensureRec(IGiKbHostNode rec) {
		if( rec == null ) {
			return( null );
		}
		else if (rec instanceof GiKbBuffHostNode) {
			return ((GiKbBuffHostNode)rec);
		}
		else {	
			switch (rec.getClassCode()) {
				case IGiKbHostNode.CLASS_CODE: {
					GiKbBuffHostNode mapped = new GiKbBuffHostNode();
					mapped.set(rec);
					return(mapped); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureRec",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of GiKbHostNode",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of GiKbHostNode");
			}
		}
	}

	@Override
	public IGiKbHostNodeH newHRec() {
		IGiKbHostNodeH hrec =
			new GiKbBuffHostNodeH();
		return( hrec );
	}

	public GiKbBuffHostNodeH ensureHRec(IGiKbHostNodeH hrec) {
		if( hrec == null ) {
			return( null );
		}
		else if (hrec instanceof GiKbBuffHostNodeH) {
			return ((GiKbBuffHostNodeH)hrec);
		}
		else {	
			switch (hrec.getClassCode()) {
				case IGiKbHostNode.CLASS_CODE: {
					GiKbBuffHostNodeH mapped = new GiKbBuffHostNodeH();
					mapped.set(hrec);
					return(mapped); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureHRec",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of GiKbHostNode",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of GiKbHostNode");
			}
		}
	}
}
