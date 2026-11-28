
// Description: Java 25 Factory service implementation for Int64Def buffers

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
 *	Java 25 Factory service implementation for Int64Def buffers.
 */
@Service("busmodel11BuffInt64DefFactoryService")
public class BusModelBuffInt64DefFactoryService
	implements IBusModelInt64DefFactory
{
	public BusModelBuffInt64DefFactoryService() {
	}

	@Override
	public IBusModelInt64Def newRec() {
		IBusModelInt64Def rec =
			new BusModelBuffInt64Def();
		return( rec );
	}

	public BusModelBuffInt64Def ensureRec(IBusModelInt64Def rec) {
		if( rec == null ) {
			return( null );
		}
		else if (rec instanceof BusModelBuffInt64Def) {
			return ((BusModelBuffInt64Def)rec);
		}
		else {	
			switch (rec.getClassCode()) {
				case IBusModelInt64Def.CLASS_CODE: {
					BusModelBuffInt64Def mapped = new BusModelBuffInt64Def();
					mapped.set(rec);
					return(mapped); }
				case IBusModelInt64Type.CLASS_CODE: {
					BusModelBuffInt64Type mapped = new BusModelBuffInt64Type();
					mapped.set((IBusModelInt64Type)rec);
					return(mapped); }
				case IBusModelId64Gen.CLASS_CODE: {
					BusModelBuffId64Gen mapped = new BusModelBuffId64Gen();
					mapped.set((IBusModelId64Gen)rec);
					return(mapped); }
				case IBusModelInt64Col.CLASS_CODE: {
					BusModelBuffInt64Col mapped = new BusModelBuffInt64Col();
					mapped.set((IBusModelInt64Col)rec);
					return(mapped); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureRec",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of BusModelInt64Def",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of BusModelInt64Def");
			}
		}
	}

	@Override
	public IBusModelInt64DefH newHRec() {
		IBusModelInt64DefH hrec =
			new BusModelBuffInt64DefH();
		return( hrec );
	}

	public BusModelBuffInt64DefH ensureHRec(IBusModelInt64DefH hrec) {
		if( hrec == null ) {
			return( null );
		}
		else if (hrec instanceof BusModelBuffInt64DefH) {
			return ((BusModelBuffInt64DefH)hrec);
		}
		else {	
			switch (hrec.getClassCode()) {
				case IBusModelInt64Def.CLASS_CODE: {
					BusModelBuffInt64DefH mapped = new BusModelBuffInt64DefH();
					mapped.set(hrec);
					return(mapped); }
				case IBusModelInt64Type.CLASS_CODE: {
					BusModelBuffInt64TypeH mapped = new BusModelBuffInt64TypeH();
					mapped.set((IBusModelInt64TypeH)hrec);
					return(mapped); }
				case IBusModelId64Gen.CLASS_CODE: {
					BusModelBuffId64GenH mapped = new BusModelBuffId64GenH();
					mapped.set((IBusModelId64GenH)hrec);
					return(mapped); }
				case IBusModelInt64Col.CLASS_CODE: {
					BusModelBuffInt64ColH mapped = new BusModelBuffInt64ColH();
					mapped.set((IBusModelInt64ColH)hrec);
					return(mapped); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureHRec",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of BusModelInt64Def",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of BusModelInt64Def");
			}
		}
	}
}
