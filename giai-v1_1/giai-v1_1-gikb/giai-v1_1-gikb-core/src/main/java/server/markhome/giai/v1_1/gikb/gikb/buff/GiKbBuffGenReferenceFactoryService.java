
// Description: Java 25 Factory service implementation for GenReference buffers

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
 *	Java 25 Factory service implementation for GenReference buffers.
 */
@Service("gikb11BuffGenReferenceFactoryService")
public class GiKbBuffGenReferenceFactoryService
	implements IGiKbGenReferenceFactory
{
	public GiKbBuffGenReferenceFactoryService() {
	}

	@Override
	public IGiKbGenReference newRec() {
		IGiKbGenReference rec =
			new GiKbBuffGenReference();
		return( rec );
	}

	public GiKbBuffGenReference ensureRec(IGiKbGenReference rec) {
		if( rec == null ) {
			return( null );
		}
		else if (rec instanceof GiKbBuffGenReference) {
			return ((GiKbBuffGenReference)rec);
		}
		else {	
			switch (rec.getClassCode()) {
				case IGiKbGenReference.CLASS_CODE: {
					GiKbBuffGenReference mapped = new GiKbBuffGenReference();
					mapped.set(rec);
					return(mapped); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureRec",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of GiKbGenReference",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of GiKbGenReference");
			}
		}
	}

	@Override
	public IGiKbGenReferenceH newHRec() {
		IGiKbGenReferenceH hrec =
			new GiKbBuffGenReferenceH();
		return( hrec );
	}

	public GiKbBuffGenReferenceH ensureHRec(IGiKbGenReferenceH hrec) {
		if( hrec == null ) {
			return( null );
		}
		else if (hrec instanceof GiKbBuffGenReferenceH) {
			return ((GiKbBuffGenReferenceH)hrec);
		}
		else {	
			switch (hrec.getClassCode()) {
				case IGiKbGenReference.CLASS_CODE: {
					GiKbBuffGenReferenceH mapped = new GiKbBuffGenReferenceH();
					mapped.set(hrec);
					return(mapped); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureHRec",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of GiKbGenReference",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of GiKbGenReference");
			}
		}
	}
}
