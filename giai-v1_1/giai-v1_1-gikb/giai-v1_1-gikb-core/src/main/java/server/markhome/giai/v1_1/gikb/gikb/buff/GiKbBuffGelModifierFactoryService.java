
// Description: Java 25 Factory service implementation for GelModifier buffers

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
 *	Java 25 Factory service implementation for GelModifier buffers.
 */
@Service("gikb11BuffGelModifierFactoryService")
public class GiKbBuffGelModifierFactoryService
	implements IGiKbGelModifierFactory
{
	public GiKbBuffGelModifierFactoryService() {
	}

	@Override
	public IGiKbGelModifierByRemainderIdxKey newByRemainderIdxKey() {
		IGiKbGelModifierByRemainderIdxKey key =
			new GiKbBuffGelModifierByRemainderIdxKey();
		return( key );
	}

	public GiKbBuffGelModifierByRemainderIdxKey ensureByRemainderIdxKey(IGiKbGelModifierByRemainderIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbBuffGelModifierByRemainderIdxKey) {
			return( (GiKbBuffGelModifierByRemainderIdxKey)key );
		}
		else {
			GiKbBuffGelModifierByRemainderIdxKey mapped = new GiKbBuffGelModifierByRemainderIdxKey();
			mapped.setOptionalRemainderTenantId( key.getOptionalRemainderTenantId() );
			mapped.setRequiredRemainderGelCacheId( key.getRequiredRemainderGelCacheId() );
			mapped.setOptionalRemainderInstId( key.getOptionalRemainderInstId() );
			return( mapped );
		}
	}

	@Override
	public IGiKbGelModifier newRec() {
		IGiKbGelModifier rec =
			new GiKbBuffGelModifier();
		return( rec );
	}

	public GiKbBuffGelModifier ensureRec(IGiKbGelModifier rec) {
		if( rec == null ) {
			return( null );
		}
		else if (rec instanceof GiKbBuffGelModifier) {
			return ((GiKbBuffGelModifier)rec);
		}
		else {	
			switch (rec.getClassCode()) {
				case IGiKbGelModifier.CLASS_CODE: {
					GiKbBuffGelModifier mapped = new GiKbBuffGelModifier();
					mapped.set(rec);
					return(mapped); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureRec",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of GiKbGelModifier",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of GiKbGelModifier");
			}
		}
	}

	@Override
	public IGiKbGelModifierH newHRec() {
		IGiKbGelModifierH hrec =
			new GiKbBuffGelModifierH();
		return( hrec );
	}

	public GiKbBuffGelModifierH ensureHRec(IGiKbGelModifierH hrec) {
		if( hrec == null ) {
			return( null );
		}
		else if (hrec instanceof GiKbBuffGelModifierH) {
			return ((GiKbBuffGelModifierH)hrec);
		}
		else {	
			switch (hrec.getClassCode()) {
				case IGiKbGelModifier.CLASS_CODE: {
					GiKbBuffGelModifierH mapped = new GiKbBuffGelModifierH();
					mapped.set(hrec);
					return(mapped); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureHRec",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of GiKbGelModifier",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of GiKbGelModifier");
			}
		}
	}
}
