
// Description: Java 25 Factory service implementation for Uuid6Def buffers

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
 *	Java 25 Factory service implementation for Uuid6Def buffers.
 */
@Service("busmodel11BuffUuid6DefFactoryService")
public class BusModelBuffUuid6DefFactoryService
	implements IBusModelUuid6DefFactory
{
	public BusModelBuffUuid6DefFactoryService() {
	}

	@Override
	public IBusModelUuid6Def newRec() {
		IBusModelUuid6Def rec =
			new BusModelBuffUuid6Def();
		return( rec );
	}

	public BusModelBuffUuid6Def ensureRec(IBusModelUuid6Def rec) {
		if( rec == null ) {
			return( null );
		}
		else if (rec instanceof BusModelBuffUuid6Def) {
			return ((BusModelBuffUuid6Def)rec);
		}
		else {	
			switch (rec.getClassCode()) {
				case IBusModelUuid6Def.CLASS_CODE: {
					BusModelBuffUuid6Def mapped = new BusModelBuffUuid6Def();
					mapped.set(rec);
					return(mapped); }
				case IBusModelUuid6Type.CLASS_CODE: {
					BusModelBuffUuid6Type mapped = new BusModelBuffUuid6Type();
					mapped.set((IBusModelUuid6Type)rec);
					return(mapped); }
				case IBusModelUuid6Gen.CLASS_CODE: {
					BusModelBuffUuid6Gen mapped = new BusModelBuffUuid6Gen();
					mapped.set((IBusModelUuid6Gen)rec);
					return(mapped); }
				case IBusModelUuid6Col.CLASS_CODE: {
					BusModelBuffUuid6Col mapped = new BusModelBuffUuid6Col();
					mapped.set((IBusModelUuid6Col)rec);
					return(mapped); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureRec",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of BusModelUuid6Def",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of BusModelUuid6Def");
			}
		}
	}

	@Override
	public IBusModelUuid6DefH newHRec() {
		IBusModelUuid6DefH hrec =
			new BusModelBuffUuid6DefH();
		return( hrec );
	}

	public BusModelBuffUuid6DefH ensureHRec(IBusModelUuid6DefH hrec) {
		if( hrec == null ) {
			return( null );
		}
		else if (hrec instanceof BusModelBuffUuid6DefH) {
			return ((BusModelBuffUuid6DefH)hrec);
		}
		else {	
			switch (hrec.getClassCode()) {
				case IBusModelUuid6Def.CLASS_CODE: {
					BusModelBuffUuid6DefH mapped = new BusModelBuffUuid6DefH();
					mapped.set(hrec);
					return(mapped); }
				case IBusModelUuid6Type.CLASS_CODE: {
					BusModelBuffUuid6TypeH mapped = new BusModelBuffUuid6TypeH();
					mapped.set((IBusModelUuid6TypeH)hrec);
					return(mapped); }
				case IBusModelUuid6Gen.CLASS_CODE: {
					BusModelBuffUuid6GenH mapped = new BusModelBuffUuid6GenH();
					mapped.set((IBusModelUuid6GenH)hrec);
					return(mapped); }
				case IBusModelUuid6Col.CLASS_CODE: {
					BusModelBuffUuid6ColH mapped = new BusModelBuffUuid6ColH();
					mapped.set((IBusModelUuid6ColH)hrec);
					return(mapped); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureHRec",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of BusModelUuid6Def",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of BusModelUuid6Def");
			}
		}
	}
}
