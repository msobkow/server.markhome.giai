
// Description: Java 25 Factory service implementation for GelIterator buffers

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
 *	Java 25 Factory service implementation for GelIterator buffers.
 */
@Service("gikb11BuffGelIteratorFactoryService")
public class GiKbBuffGelIteratorFactoryService
	implements IGiKbGelIteratorFactory
{
	public GiKbBuffGelIteratorFactoryService() {
	}

	@Override
	public IGiKbGelIteratorByBeforeIdxKey newByBeforeIdxKey() {
		IGiKbGelIteratorByBeforeIdxKey key =
			new GiKbBuffGelIteratorByBeforeIdxKey();
		return( key );
	}

	public GiKbBuffGelIteratorByBeforeIdxKey ensureByBeforeIdxKey(IGiKbGelIteratorByBeforeIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbBuffGelIteratorByBeforeIdxKey) {
			return( (GiKbBuffGelIteratorByBeforeIdxKey)key );
		}
		else {
			GiKbBuffGelIteratorByBeforeIdxKey mapped = new GiKbBuffGelIteratorByBeforeIdxKey();
			mapped.setOptionalExpandBefore( key.getOptionalExpandBefore() );
			return( mapped );
		}
	}

	@Override
	public IGiKbGelIteratorByFirstIdxKey newByFirstIdxKey() {
		IGiKbGelIteratorByFirstIdxKey key =
			new GiKbBuffGelIteratorByFirstIdxKey();
		return( key );
	}

	public GiKbBuffGelIteratorByFirstIdxKey ensureByFirstIdxKey(IGiKbGelIteratorByFirstIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbBuffGelIteratorByFirstIdxKey) {
			return( (GiKbBuffGelIteratorByFirstIdxKey)key );
		}
		else {
			GiKbBuffGelIteratorByFirstIdxKey mapped = new GiKbBuffGelIteratorByFirstIdxKey();
			mapped.setOptionalExpandFirst( key.getOptionalExpandFirst() );
			return( mapped );
		}
	}

	@Override
	public IGiKbGelIteratorByEachIdxKey newByEachIdxKey() {
		IGiKbGelIteratorByEachIdxKey key =
			new GiKbBuffGelIteratorByEachIdxKey();
		return( key );
	}

	public GiKbBuffGelIteratorByEachIdxKey ensureByEachIdxKey(IGiKbGelIteratorByEachIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbBuffGelIteratorByEachIdxKey) {
			return( (GiKbBuffGelIteratorByEachIdxKey)key );
		}
		else {
			GiKbBuffGelIteratorByEachIdxKey mapped = new GiKbBuffGelIteratorByEachIdxKey();
			mapped.setRequiredExpandEach( key.getRequiredExpandEach() );
			return( mapped );
		}
	}

	@Override
	public IGiKbGelIteratorByLastIdxKey newByLastIdxKey() {
		IGiKbGelIteratorByLastIdxKey key =
			new GiKbBuffGelIteratorByLastIdxKey();
		return( key );
	}

	public GiKbBuffGelIteratorByLastIdxKey ensureByLastIdxKey(IGiKbGelIteratorByLastIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbBuffGelIteratorByLastIdxKey) {
			return( (GiKbBuffGelIteratorByLastIdxKey)key );
		}
		else {
			GiKbBuffGelIteratorByLastIdxKey mapped = new GiKbBuffGelIteratorByLastIdxKey();
			mapped.setOptionalExpandLast( key.getOptionalExpandLast() );
			return( mapped );
		}
	}

	@Override
	public IGiKbGelIteratorByLoneIdxKey newByLoneIdxKey() {
		IGiKbGelIteratorByLoneIdxKey key =
			new GiKbBuffGelIteratorByLoneIdxKey();
		return( key );
	}

	public GiKbBuffGelIteratorByLoneIdxKey ensureByLoneIdxKey(IGiKbGelIteratorByLoneIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbBuffGelIteratorByLoneIdxKey) {
			return( (GiKbBuffGelIteratorByLoneIdxKey)key );
		}
		else {
			GiKbBuffGelIteratorByLoneIdxKey mapped = new GiKbBuffGelIteratorByLoneIdxKey();
			mapped.setOptionalExpandLone( key.getOptionalExpandLone() );
			return( mapped );
		}
	}

	@Override
	public IGiKbGelIteratorByEmptyIdxKey newByEmptyIdxKey() {
		IGiKbGelIteratorByEmptyIdxKey key =
			new GiKbBuffGelIteratorByEmptyIdxKey();
		return( key );
	}

	public GiKbBuffGelIteratorByEmptyIdxKey ensureByEmptyIdxKey(IGiKbGelIteratorByEmptyIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbBuffGelIteratorByEmptyIdxKey) {
			return( (GiKbBuffGelIteratorByEmptyIdxKey)key );
		}
		else {
			GiKbBuffGelIteratorByEmptyIdxKey mapped = new GiKbBuffGelIteratorByEmptyIdxKey();
			mapped.setOptionalExpandEmpty( key.getOptionalExpandEmpty() );
			return( mapped );
		}
	}

	@Override
	public IGiKbGelIterator newRec() {
		IGiKbGelIterator rec =
			new GiKbBuffGelIterator();
		return( rec );
	}

	public GiKbBuffGelIterator ensureRec(IGiKbGelIterator rec) {
		if( rec == null ) {
			return( null );
		}
		else if (rec instanceof GiKbBuffGelIterator) {
			return ((GiKbBuffGelIterator)rec);
		}
		else {	
			switch (rec.getClassCode()) {
				case IGiKbGelIterator.CLASS_CODE: {
					GiKbBuffGelIterator mapped = new GiKbBuffGelIterator();
					mapped.set(rec);
					return(mapped); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureRec",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of GiKbGelIterator",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of GiKbGelIterator");
			}
		}
	}

	@Override
	public IGiKbGelIteratorH newHRec() {
		IGiKbGelIteratorH hrec =
			new GiKbBuffGelIteratorH();
		return( hrec );
	}

	public GiKbBuffGelIteratorH ensureHRec(IGiKbGelIteratorH hrec) {
		if( hrec == null ) {
			return( null );
		}
		else if (hrec instanceof GiKbBuffGelIteratorH) {
			return ((GiKbBuffGelIteratorH)hrec);
		}
		else {	
			switch (hrec.getClassCode()) {
				case IGiKbGelIterator.CLASS_CODE: {
					GiKbBuffGelIteratorH mapped = new GiKbBuffGelIteratorH();
					mapped.set(hrec);
					return(mapped); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureHRec",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of GiKbGelIterator",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of GiKbGelIterator");
			}
		}
	}
}
