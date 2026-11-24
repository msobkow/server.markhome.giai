
// Description: Java 25 Factory service implementation for GelCall buffers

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
 *	Java 25 Factory service implementation for GelCall buffers.
 */
@Service("gikb11BuffGelCallFactoryService")
public class GiKbBuffGelCallFactoryService
	implements IGiKbGelCallFactory
{
	public GiKbBuffGelCallFactoryService() {
	}

	@Override
	public IGiKbGelCallByCacheIdxKey newByCacheIdxKey() {
		IGiKbGelCallByCacheIdxKey key =
			new GiKbBuffGelCallByCacheIdxKey();
		return( key );
	}

	public GiKbBuffGelCallByCacheIdxKey ensureByCacheIdxKey(IGiKbGelCallByCacheIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbBuffGelCallByCacheIdxKey) {
			return( (GiKbBuffGelCallByCacheIdxKey)key );
		}
		else {
			GiKbBuffGelCallByCacheIdxKey mapped = new GiKbBuffGelCallByCacheIdxKey();
			mapped.setRequiredTenantId( key.getRequiredTenantId() );
			mapped.setRequiredGelCacheId( key.getRequiredGelCacheId() );
			return( mapped );
		}
	}

	@Override
	public IGiKbGelCallBySeqIdxKey newBySeqIdxKey() {
		IGiKbGelCallBySeqIdxKey key =
			new GiKbBuffGelCallBySeqIdxKey();
		return( key );
	}

	public GiKbBuffGelCallBySeqIdxKey ensureBySeqIdxKey(IGiKbGelCallBySeqIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbBuffGelCallBySeqIdxKey) {
			return( (GiKbBuffGelCallBySeqIdxKey)key );
		}
		else {
			GiKbBuffGelCallBySeqIdxKey mapped = new GiKbBuffGelCallBySeqIdxKey();
			mapped.setOptionalSeqInstTenantId( key.getOptionalSeqInstTenantId() );
			mapped.setOptionalSeqInstGelCacheId( key.getOptionalSeqInstGelCacheId() );
			mapped.setOptionalSeqInstId( key.getOptionalSeqInstId() );
			return( mapped );
		}
	}

	@Override
	public IGiKbGelCallByCallInstIdxKey newByCallInstIdxKey() {
		IGiKbGelCallByCallInstIdxKey key =
			new GiKbBuffGelCallByCallInstIdxKey();
		return( key );
	}

	public GiKbBuffGelCallByCallInstIdxKey ensureByCallInstIdxKey(IGiKbGelCallByCallInstIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbBuffGelCallByCallInstIdxKey) {
			return( (GiKbBuffGelCallByCallInstIdxKey)key );
		}
		else {
			GiKbBuffGelCallByCallInstIdxKey mapped = new GiKbBuffGelCallByCallInstIdxKey();
			mapped.setOptionalCallInstTenantId( key.getOptionalCallInstTenantId() );
			mapped.setOptionalCallInstGelCacheId( key.getOptionalCallInstGelCacheId() );
			mapped.setOptionalCallInstId( key.getOptionalCallInstId() );
			return( mapped );
		}
	}

	@Override
	public IGiKbGelCallByPrevInstIdxKey newByPrevInstIdxKey() {
		IGiKbGelCallByPrevInstIdxKey key =
			new GiKbBuffGelCallByPrevInstIdxKey();
		return( key );
	}

	public GiKbBuffGelCallByPrevInstIdxKey ensureByPrevInstIdxKey(IGiKbGelCallByPrevInstIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbBuffGelCallByPrevInstIdxKey) {
			return( (GiKbBuffGelCallByPrevInstIdxKey)key );
		}
		else {
			GiKbBuffGelCallByPrevInstIdxKey mapped = new GiKbBuffGelCallByPrevInstIdxKey();
			mapped.setOptionalPrevInstTenantId( key.getOptionalPrevInstTenantId() );
			mapped.setOptionalPrevInstGelCacheId( key.getOptionalPrevInstGelCacheId() );
			mapped.setOptionalPrevInstGelInstId( key.getOptionalPrevInstGelInstId() );
			return( mapped );
		}
	}

	@Override
	public IGiKbGelCallByNextInstIdxKey newByNextInstIdxKey() {
		IGiKbGelCallByNextInstIdxKey key =
			new GiKbBuffGelCallByNextInstIdxKey();
		return( key );
	}

	public GiKbBuffGelCallByNextInstIdxKey ensureByNextInstIdxKey(IGiKbGelCallByNextInstIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbBuffGelCallByNextInstIdxKey) {
			return( (GiKbBuffGelCallByNextInstIdxKey)key );
		}
		else {
			GiKbBuffGelCallByNextInstIdxKey mapped = new GiKbBuffGelCallByNextInstIdxKey();
			mapped.setOptionalNextInstTenantId( key.getOptionalNextInstTenantId() );
			mapped.setOptionalNextInstGelCacheId( key.getOptionalNextInstGelCacheId() );
			mapped.setOptionalNextInstGelInstId( key.getOptionalNextInstGelInstId() );
			return( mapped );
		}
	}

	@Override
	public IGiKbGelCall newRec() {
		IGiKbGelCall rec =
			new GiKbBuffGelCall();
		return( rec );
	}

	public GiKbBuffGelCall ensureRec(IGiKbGelCall rec) {
		if( rec == null ) {
			return( null );
		}
		else if (rec instanceof GiKbBuffGelCall) {
			return ((GiKbBuffGelCall)rec);
		}
		else {	
			switch (rec.getClassCode()) {
				case IGiKbGelCall.CLASS_CODE: {
					GiKbBuffGelCall mapped = new GiKbBuffGelCall();
					mapped.set(rec);
					return(mapped); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureRec",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of GiKbGelCall",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of GiKbGelCall");
			}
		}
	}

	@Override
	public IGiKbGelCallH newHRec() {
		IGiKbGelCallH hrec =
			new GiKbBuffGelCallH();
		return( hrec );
	}

	public GiKbBuffGelCallH ensureHRec(IGiKbGelCallH hrec) {
		if( hrec == null ) {
			return( null );
		}
		else if (hrec instanceof GiKbBuffGelCallH) {
			return ((GiKbBuffGelCallH)hrec);
		}
		else {	
			switch (hrec.getClassCode()) {
				case IGiKbGelCall.CLASS_CODE: {
					GiKbBuffGelCallH mapped = new GiKbBuffGelCallH();
					mapped.set(hrec);
					return(mapped); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureHRec",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of GiKbGelCall",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of GiKbGelCall");
			}
		}
	}
}
