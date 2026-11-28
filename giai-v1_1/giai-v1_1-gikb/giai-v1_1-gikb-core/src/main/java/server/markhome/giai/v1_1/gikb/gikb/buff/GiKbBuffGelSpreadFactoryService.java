
// Description: Java 25 Factory service implementation for GelSpread buffers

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
 *	Java 25 Factory service implementation for GelSpread buffers.
 */
@Service("gikb11BuffGelSpreadFactoryService")
public class GiKbBuffGelSpreadFactoryService
	implements IGiKbGelSpreadFactory
{
	public GiKbBuffGelSpreadFactoryService() {
	}

	@Override
	public IGiKbGelSpreadByBetweenIdxKey newByBetweenIdxKey() {
		IGiKbGelSpreadByBetweenIdxKey key =
			new GiKbBuffGelSpreadByBetweenIdxKey();
		return( key );
	}

	public GiKbBuffGelSpreadByBetweenIdxKey ensureByBetweenIdxKey(IGiKbGelSpreadByBetweenIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbBuffGelSpreadByBetweenIdxKey) {
			return( (GiKbBuffGelSpreadByBetweenIdxKey)key );
		}
		else {
			GiKbBuffGelSpreadByBetweenIdxKey mapped = new GiKbBuffGelSpreadByBetweenIdxKey();
			mapped.setOptionalExpandBetween( key.getOptionalExpandBetween() );
			return( mapped );
		}
	}

	@Override
	public IGiKbGelSpreadByBeforeIdxKey newByBeforeIdxKey() {
		IGiKbGelSpreadByBeforeIdxKey key =
			new GiKbBuffGelSpreadByBeforeIdxKey();
		return( key );
	}

	public GiKbBuffGelSpreadByBeforeIdxKey ensureByBeforeIdxKey(IGiKbGelSpreadByBeforeIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbBuffGelSpreadByBeforeIdxKey) {
			return( (GiKbBuffGelSpreadByBeforeIdxKey)key );
		}
		else {
			GiKbBuffGelSpreadByBeforeIdxKey mapped = new GiKbBuffGelSpreadByBeforeIdxKey();
			mapped.setOptionalExpandBefore( key.getOptionalExpandBefore() );
			return( mapped );
		}
	}

	@Override
	public IGiKbGelSpreadByFirstIdxKey newByFirstIdxKey() {
		IGiKbGelSpreadByFirstIdxKey key =
			new GiKbBuffGelSpreadByFirstIdxKey();
		return( key );
	}

	public GiKbBuffGelSpreadByFirstIdxKey ensureByFirstIdxKey(IGiKbGelSpreadByFirstIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbBuffGelSpreadByFirstIdxKey) {
			return( (GiKbBuffGelSpreadByFirstIdxKey)key );
		}
		else {
			GiKbBuffGelSpreadByFirstIdxKey mapped = new GiKbBuffGelSpreadByFirstIdxKey();
			mapped.setOptionalExpandFirst( key.getOptionalExpandFirst() );
			return( mapped );
		}
	}

	@Override
	public IGiKbGelSpreadByEachIdxKey newByEachIdxKey() {
		IGiKbGelSpreadByEachIdxKey key =
			new GiKbBuffGelSpreadByEachIdxKey();
		return( key );
	}

	public GiKbBuffGelSpreadByEachIdxKey ensureByEachIdxKey(IGiKbGelSpreadByEachIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbBuffGelSpreadByEachIdxKey) {
			return( (GiKbBuffGelSpreadByEachIdxKey)key );
		}
		else {
			GiKbBuffGelSpreadByEachIdxKey mapped = new GiKbBuffGelSpreadByEachIdxKey();
			mapped.setRequiredExpandEach( key.getRequiredExpandEach() );
			return( mapped );
		}
	}

	@Override
	public IGiKbGelSpreadByLastIdxKey newByLastIdxKey() {
		IGiKbGelSpreadByLastIdxKey key =
			new GiKbBuffGelSpreadByLastIdxKey();
		return( key );
	}

	public GiKbBuffGelSpreadByLastIdxKey ensureByLastIdxKey(IGiKbGelSpreadByLastIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbBuffGelSpreadByLastIdxKey) {
			return( (GiKbBuffGelSpreadByLastIdxKey)key );
		}
		else {
			GiKbBuffGelSpreadByLastIdxKey mapped = new GiKbBuffGelSpreadByLastIdxKey();
			mapped.setOptionalExpandLast( key.getOptionalExpandLast() );
			return( mapped );
		}
	}

	@Override
	public IGiKbGelSpreadByLoneIdxKey newByLoneIdxKey() {
		IGiKbGelSpreadByLoneIdxKey key =
			new GiKbBuffGelSpreadByLoneIdxKey();
		return( key );
	}

	public GiKbBuffGelSpreadByLoneIdxKey ensureByLoneIdxKey(IGiKbGelSpreadByLoneIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbBuffGelSpreadByLoneIdxKey) {
			return( (GiKbBuffGelSpreadByLoneIdxKey)key );
		}
		else {
			GiKbBuffGelSpreadByLoneIdxKey mapped = new GiKbBuffGelSpreadByLoneIdxKey();
			mapped.setOptionalExpandLone( key.getOptionalExpandLone() );
			return( mapped );
		}
	}

	@Override
	public IGiKbGelSpreadByEmptyIdxKey newByEmptyIdxKey() {
		IGiKbGelSpreadByEmptyIdxKey key =
			new GiKbBuffGelSpreadByEmptyIdxKey();
		return( key );
	}

	public GiKbBuffGelSpreadByEmptyIdxKey ensureByEmptyIdxKey(IGiKbGelSpreadByEmptyIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbBuffGelSpreadByEmptyIdxKey) {
			return( (GiKbBuffGelSpreadByEmptyIdxKey)key );
		}
		else {
			GiKbBuffGelSpreadByEmptyIdxKey mapped = new GiKbBuffGelSpreadByEmptyIdxKey();
			mapped.setOptionalExpandEmpty( key.getOptionalExpandEmpty() );
			return( mapped );
		}
	}

	@Override
	public IGiKbGelSpread newRec() {
		IGiKbGelSpread rec =
			new GiKbBuffGelSpread();
		return( rec );
	}

	public GiKbBuffGelSpread ensureRec(IGiKbGelSpread rec) {
		if( rec == null ) {
			return( null );
		}
		else if (rec instanceof GiKbBuffGelSpread) {
			return ((GiKbBuffGelSpread)rec);
		}
		else {	
			switch (rec.getClassCode()) {
				case IGiKbGelSpread.CLASS_CODE: {
					GiKbBuffGelSpread mapped = new GiKbBuffGelSpread();
					mapped.set(rec);
					return(mapped); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureRec",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of GiKbGelSpread",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of GiKbGelSpread");
			}
		}
	}

	@Override
	public IGiKbGelSpreadH newHRec() {
		IGiKbGelSpreadH hrec =
			new GiKbBuffGelSpreadH();
		return( hrec );
	}

	public GiKbBuffGelSpreadH ensureHRec(IGiKbGelSpreadH hrec) {
		if( hrec == null ) {
			return( null );
		}
		else if (hrec instanceof GiKbBuffGelSpreadH) {
			return ((GiKbBuffGelSpreadH)hrec);
		}
		else {	
			switch (hrec.getClassCode()) {
				case IGiKbGelSpread.CLASS_CODE: {
					GiKbBuffGelSpreadH mapped = new GiKbBuffGelSpreadH();
					mapped.set(hrec);
					return(mapped); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureHRec",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of GiKbGelSpread",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of GiKbGelSpread");
			}
		}
	}
}
