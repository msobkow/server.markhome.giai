
// Description: Java 25 Factory service implementation for Int64Type buffers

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
 *	Java 25 Factory service implementation for Int64Type buffers.
 */
@Service("busmodel11BuffInt64TypeFactoryService")
public class BusModelBuffInt64TypeFactoryService
	implements IBusModelInt64TypeFactory
{
	public BusModelBuffInt64TypeFactoryService() {
	}

	@Override
	public IBusModelInt64TypeBySchemaIdxKey newBySchemaIdxKey() {
		IBusModelInt64TypeBySchemaIdxKey key =
			new BusModelBuffInt64TypeBySchemaIdxKey();
		return( key );
	}

	public BusModelBuffInt64TypeBySchemaIdxKey ensureBySchemaIdxKey(IBusModelInt64TypeBySchemaIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof BusModelBuffInt64TypeBySchemaIdxKey) {
			return( (BusModelBuffInt64TypeBySchemaIdxKey)key );
		}
		else {
			BusModelBuffInt64TypeBySchemaIdxKey mapped = new BusModelBuffInt64TypeBySchemaIdxKey();
			mapped.setRequiredSchemaDefId( key.getRequiredSchemaDefId() );
			return( mapped );
		}
	}

	@Override
	public IBusModelInt64Type newRec() {
		IBusModelInt64Type rec =
			new BusModelBuffInt64Type();
		return( rec );
	}

	public BusModelBuffInt64Type ensureRec(IBusModelInt64Type rec) {
		if( rec == null ) {
			return( null );
		}
		else if (rec instanceof BusModelBuffInt64Type) {
			return ((BusModelBuffInt64Type)rec);
		}
		else {	
			switch (rec.getClassCode()) {
				case IBusModelInt64Type.CLASS_CODE: {
					BusModelBuffInt64Type mapped = new BusModelBuffInt64Type();
					mapped.set(rec);
					return(mapped); }
				case IBusModelId64Gen.CLASS_CODE: {
					BusModelBuffId64Gen mapped = new BusModelBuffId64Gen();
					mapped.set((IBusModelId64Gen)rec);
					return(mapped); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureRec",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of BusModelInt64Type",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of BusModelInt64Type");
			}
		}
	}

	@Override
	public IBusModelInt64TypeH newHRec() {
		IBusModelInt64TypeH hrec =
			new BusModelBuffInt64TypeH();
		return( hrec );
	}

	public BusModelBuffInt64TypeH ensureHRec(IBusModelInt64TypeH hrec) {
		if( hrec == null ) {
			return( null );
		}
		else if (hrec instanceof BusModelBuffInt64TypeH) {
			return ((BusModelBuffInt64TypeH)hrec);
		}
		else {	
			switch (hrec.getClassCode()) {
				case IBusModelInt64Type.CLASS_CODE: {
					BusModelBuffInt64TypeH mapped = new BusModelBuffInt64TypeH();
					mapped.set(hrec);
					return(mapped); }
				case IBusModelId64Gen.CLASS_CODE: {
					BusModelBuffId64GenH mapped = new BusModelBuffId64GenH();
					mapped.set((IBusModelId64GenH)hrec);
					return(mapped); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureHRec",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of BusModelInt64Type",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of BusModelInt64Type");
			}
		}
	}
}
