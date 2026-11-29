
// Description: Java 25 Factory service implementation for UInt64Def buffers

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

package server.markhome.giai.v1_1.busmodel.busmodel.buff;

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
 *	Java 25 Factory service implementation for UInt64Def buffers.
 */
@Service("busmodel11BuffUInt64DefFactoryService")
public class BusModelBuffUInt64DefFactoryService
	implements IBusModelUInt64DefFactory
{
	public BusModelBuffUInt64DefFactoryService() {
	}

	@Override
	public IBusModelUInt64Def newRec() {
		IBusModelUInt64Def rec =
			new BusModelBuffUInt64Def();
		return( rec );
	}

	public BusModelBuffUInt64Def ensureRec(IBusModelUInt64Def rec) {
		if( rec == null ) {
			return( null );
		}
		else if (rec instanceof BusModelBuffUInt64Def) {
			return ((BusModelBuffUInt64Def)rec);
		}
		else {	
			switch (rec.getClassCode()) {
				case IBusModelUInt64Def.CLASS_CODE: {
					BusModelBuffUInt64Def mapped = new BusModelBuffUInt64Def();
					mapped.set(rec);
					return(mapped); }
				case IBusModelUInt64Type.CLASS_CODE: {
					BusModelBuffUInt64Type mapped = new BusModelBuffUInt64Type();
					mapped.set((IBusModelUInt64Type)rec);
					return(mapped); }
				case IBusModelUInt64Col.CLASS_CODE: {
					BusModelBuffUInt64Col mapped = new BusModelBuffUInt64Col();
					mapped.set((IBusModelUInt64Col)rec);
					return(mapped); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureRec",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of BusModelUInt64Def",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of BusModelUInt64Def");
			}
		}
	}

	@Override
	public IBusModelUInt64DefH newHRec() {
		IBusModelUInt64DefH hrec =
			new BusModelBuffUInt64DefH();
		return( hrec );
	}

	public BusModelBuffUInt64DefH ensureHRec(IBusModelUInt64DefH hrec) {
		if( hrec == null ) {
			return( null );
		}
		else if (hrec instanceof BusModelBuffUInt64DefH) {
			return ((BusModelBuffUInt64DefH)hrec);
		}
		else {	
			switch (hrec.getClassCode()) {
				case IBusModelUInt64Def.CLASS_CODE: {
					BusModelBuffUInt64DefH mapped = new BusModelBuffUInt64DefH();
					mapped.set(hrec);
					return(mapped); }
				case IBusModelUInt64Type.CLASS_CODE: {
					BusModelBuffUInt64TypeH mapped = new BusModelBuffUInt64TypeH();
					mapped.set((IBusModelUInt64TypeH)hrec);
					return(mapped); }
				case IBusModelUInt64Col.CLASS_CODE: {
					BusModelBuffUInt64ColH mapped = new BusModelBuffUInt64ColH();
					mapped.set((IBusModelUInt64ColH)hrec);
					return(mapped); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureHRec",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of BusModelUInt64Def",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of BusModelUInt64Def");
			}
		}
	}
}
