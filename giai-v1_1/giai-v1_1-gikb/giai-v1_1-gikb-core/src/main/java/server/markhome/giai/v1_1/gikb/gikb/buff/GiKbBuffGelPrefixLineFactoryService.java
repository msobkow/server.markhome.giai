
// Description: Java 25 Factory service implementation for GelPrefixLine buffers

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
 *	Java 25 Factory service implementation for GelPrefixLine buffers.
 */
@Service("gikb11BuffGelPrefixLineFactoryService")
public class GiKbBuffGelPrefixLineFactoryService
	implements IGiKbGelPrefixLineFactory
{
	public GiKbBuffGelPrefixLineFactoryService() {
	}

	@Override
	public IGiKbGelPrefixLineByRemainderIdxKey newByRemainderIdxKey() {
		IGiKbGelPrefixLineByRemainderIdxKey key =
			new GiKbBuffGelPrefixLineByRemainderIdxKey();
		return( key );
	}

	public GiKbBuffGelPrefixLineByRemainderIdxKey ensureByRemainderIdxKey(IGiKbGelPrefixLineByRemainderIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbBuffGelPrefixLineByRemainderIdxKey) {
			return( (GiKbBuffGelPrefixLineByRemainderIdxKey)key );
		}
		else {
			GiKbBuffGelPrefixLineByRemainderIdxKey mapped = new GiKbBuffGelPrefixLineByRemainderIdxKey();
			mapped.setOptionalRemainderTenantId( key.getOptionalRemainderTenantId() );
			mapped.setRequiredRemainderGelCacheId( key.getRequiredRemainderGelCacheId() );
			mapped.setOptionalRemainderInstId( key.getOptionalRemainderInstId() );
			return( mapped );
		}
	}

	@Override
	public IGiKbGelPrefixLine newRec() {
		IGiKbGelPrefixLine rec =
			new GiKbBuffGelPrefixLine();
		return( rec );
	}

	public GiKbBuffGelPrefixLine ensureRec(IGiKbGelPrefixLine rec) {
		if( rec == null ) {
			return( null );
		}
		else if (rec instanceof GiKbBuffGelPrefixLine) {
			return ((GiKbBuffGelPrefixLine)rec);
		}
		else {	
			switch (rec.getClassCode()) {
				case IGiKbGelPrefixLine.CLASS_CODE: {
					GiKbBuffGelPrefixLine mapped = new GiKbBuffGelPrefixLine();
					mapped.set(rec);
					return(mapped); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureRec",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of GiKbGelPrefixLine",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of GiKbGelPrefixLine");
			}
		}
	}

	@Override
	public IGiKbGelPrefixLineH newHRec() {
		IGiKbGelPrefixLineH hrec =
			new GiKbBuffGelPrefixLineH();
		return( hrec );
	}

	public GiKbBuffGelPrefixLineH ensureHRec(IGiKbGelPrefixLineH hrec) {
		if( hrec == null ) {
			return( null );
		}
		else if (hrec instanceof GiKbBuffGelPrefixLineH) {
			return ((GiKbBuffGelPrefixLineH)hrec);
		}
		else {	
			switch (hrec.getClassCode()) {
				case IGiKbGelPrefixLine.CLASS_CODE: {
					GiKbBuffGelPrefixLineH mapped = new GiKbBuffGelPrefixLineH();
					mapped.set(hrec);
					return(mapped); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureHRec",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of GiKbGelPrefixLine",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of GiKbGelPrefixLine");
			}
		}
	}
}
