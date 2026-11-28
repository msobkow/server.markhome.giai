
// Description: Java 25 Factory service implementation for Int32Type buffers

/*
 *	server.markhome.giai.BusModel
 *
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow
 *	
 *	Guided Intelligence Architecture Implementation BusModel - Business Application Model
 *	
 *	Copyright 2016-2027 Mark Stephen Sobkow
 *	
 *	This file is part of the Yorkton Code Fractal Business Model.
 *	
 *	Guided Intelligence Architecture Implementation BusModel - Business Application Model
 *	is available under dual commercial license from Mark Stephen Sobkow, or under the terms
 *	of the GNU General Public License, Version 3 or later with classpath exception.
 *	
 *	Guided Intelligence Architecture Implementation BusModel - Business Application Model is
 *	free software: you can redistribute it and/or modify it under the terms of the GNU General
 *	Public License as published by the Free Software Foundation, either version 3 of the License, or
 *	(at your option) any later version.
 *	
 *	Guided Intelligence Architecture Implementation BusModel - Business Application Model is
 *	distributed in the hope that it will be useful, but WITHOUT ANY WARRANTY; without even
 *	the implied warranty of MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE express or
 *	implied unless required by Canadian Software Standards or International Law and Treaties.
 *	
 *	You should have received a copy of the GNU General Public License along with
 *	Guided Intelligence Architecture Implementation BusModel - Business Application Model.
 *	If not, see https://www.gnu.org/licenses/.
 *	
 *	If you wish to modify and use this code without publishing your changes, or integrate
 *	it with proprietary code, please contact Mark Stephen Sobkow for a commercial license
 *	at mark.sobkow@gmail.com
 *	
 */

package server.markhome.giai.v1_1.internet.internet.buff;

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
import server.markhome.giai.v1_1.secure.securepub.*;
import server.markhome.giai.v1_1.internet.internetpub.*;
import server.markhome.giai.v1_1.busmodel.busmodelpub.*;
import server.markhome.giai.v1_1.secure.securepubobj.*;
import server.markhome.giai.v1_1.internet.internetpubobj.*;
import server.markhome.giai.v1_1.busmodel.busmodelpubobj.*;
import server.markhome.giai.v1_1.busmodel.busmodelprot.*;
import server.markhome.giai.v1_1.busmodel.busmodelprotobj.*;
import server.markhome.giai.v1_1.busmodel.busmodel.*;
import server.markhome.giai.v1_1.busmodel.busmodelobj.*;

/*
 *	Java 25 Factory service implementation for Int32Type buffers.
 */
@Service("busmodel11BuffInt32TypeFactoryService")
public class BusModelBuffInt32TypeFactoryService
	implements IBusModelInt32TypeFactory
{
	public BusModelBuffInt32TypeFactoryService() {
	}

	@Override
	public IBusModelInt32TypeBySchemaIdxKey newBySchemaIdxKey() {
		IBusModelInt32TypeBySchemaIdxKey key =
			new BusModelBuffInt32TypeBySchemaIdxKey();
		return( key );
	}

	public BusModelBuffInt32TypeBySchemaIdxKey ensureBySchemaIdxKey(IBusModelInt32TypeBySchemaIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof BusModelBuffInt32TypeBySchemaIdxKey) {
			return( (BusModelBuffInt32TypeBySchemaIdxKey)key );
		}
		else {
			BusModelBuffInt32TypeBySchemaIdxKey mapped = new BusModelBuffInt32TypeBySchemaIdxKey();
			mapped.setRequiredSchemaDefId( key.getRequiredSchemaDefId() );
			return( mapped );
		}
	}

	@Override
	public IBusModelInt32Type newRec() {
		IBusModelInt32Type rec =
			new BusModelBuffInt32Type();
		return( rec );
	}

	public BusModelBuffInt32Type ensureRec(IBusModelInt32Type rec) {
		if( rec == null ) {
			return( null );
		}
		else if (rec instanceof BusModelBuffInt32Type) {
			return ((BusModelBuffInt32Type)rec);
		}
		else {	
			switch (rec.getClassCode()) {
				case IBusModelInt32Type.CLASS_CODE: {
					BusModelBuffInt32Type mapped = new BusModelBuffInt32Type();
					mapped.set(rec);
					return(mapped); }
				case IBusModelId32Gen.CLASS_CODE: {
					BusModelBuffId32Gen mapped = new BusModelBuffId32Gen();
					mapped.set((IBusModelId32Gen)rec);
					return(mapped); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureRec",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of BusModelInt32Type",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of BusModelInt32Type");
			}
		}
	}

	@Override
	public IBusModelInt32TypeH newHRec() {
		IBusModelInt32TypeH hrec =
			new BusModelBuffInt32TypeH();
		return( hrec );
	}

	public BusModelBuffInt32TypeH ensureHRec(IBusModelInt32TypeH hrec) {
		if( hrec == null ) {
			return( null );
		}
		else if (hrec instanceof BusModelBuffInt32TypeH) {
			return ((BusModelBuffInt32TypeH)hrec);
		}
		else {	
			switch (hrec.getClassCode()) {
				case IBusModelInt32Type.CLASS_CODE: {
					BusModelBuffInt32TypeH mapped = new BusModelBuffInt32TypeH();
					mapped.set(hrec);
					return(mapped); }
				case IBusModelId32Gen.CLASS_CODE: {
					BusModelBuffId32GenH mapped = new BusModelBuffId32GenH();
					mapped.set((IBusModelId32GenH)hrec);
					return(mapped); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureHRec",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of BusModelInt32Type",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of BusModelInt32Type");
			}
		}
	}
}
