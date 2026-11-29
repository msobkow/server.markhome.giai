
// Description: Java 25 Factory service implementation for Int16Def buffers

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
 *	Java 25 Factory service implementation for Int16Def buffers.
 */
@Service("busmodel11BuffInt16DefFactoryService")
public class BusModelBuffInt16DefFactoryService
	implements IBusModelInt16DefFactory
{
	public BusModelBuffInt16DefFactoryService() {
	}

	@Override
	public IBusModelInt16Def newRec() {
		IBusModelInt16Def rec =
			new BusModelBuffInt16Def();
		return( rec );
	}

	public BusModelBuffInt16Def ensureRec(IBusModelInt16Def rec) {
		if( rec == null ) {
			return( null );
		}
		else if (rec instanceof BusModelBuffInt16Def) {
			return ((BusModelBuffInt16Def)rec);
		}
		else {	
			switch (rec.getClassCode()) {
				case IBusModelInt16Def.CLASS_CODE: {
					BusModelBuffInt16Def mapped = new BusModelBuffInt16Def();
					mapped.set(rec);
					return(mapped); }
				case IBusModelInt16Type.CLASS_CODE: {
					BusModelBuffInt16Type mapped = new BusModelBuffInt16Type();
					mapped.set((IBusModelInt16Type)rec);
					return(mapped); }
				case IBusModelId16Gen.CLASS_CODE: {
					BusModelBuffId16Gen mapped = new BusModelBuffId16Gen();
					mapped.set((IBusModelId16Gen)rec);
					return(mapped); }
				case IBusModelEnumDef.CLASS_CODE: {
					BusModelBuffEnumDef mapped = new BusModelBuffEnumDef();
					mapped.set((IBusModelEnumDef)rec);
					return(mapped); }
				case IBusModelEnumType.CLASS_CODE: {
					BusModelBuffEnumType mapped = new BusModelBuffEnumType();
					mapped.set((IBusModelEnumType)rec);
					return(mapped); }
				case IBusModelInt16Col.CLASS_CODE: {
					BusModelBuffInt16Col mapped = new BusModelBuffInt16Col();
					mapped.set((IBusModelInt16Col)rec);
					return(mapped); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureRec",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of BusModelInt16Def",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of BusModelInt16Def");
			}
		}
	}

	@Override
	public IBusModelInt16DefH newHRec() {
		IBusModelInt16DefH hrec =
			new BusModelBuffInt16DefH();
		return( hrec );
	}

	public BusModelBuffInt16DefH ensureHRec(IBusModelInt16DefH hrec) {
		if( hrec == null ) {
			return( null );
		}
		else if (hrec instanceof BusModelBuffInt16DefH) {
			return ((BusModelBuffInt16DefH)hrec);
		}
		else {	
			switch (hrec.getClassCode()) {
				case IBusModelInt16Def.CLASS_CODE: {
					BusModelBuffInt16DefH mapped = new BusModelBuffInt16DefH();
					mapped.set(hrec);
					return(mapped); }
				case IBusModelInt16Type.CLASS_CODE: {
					BusModelBuffInt16TypeH mapped = new BusModelBuffInt16TypeH();
					mapped.set((IBusModelInt16TypeH)hrec);
					return(mapped); }
				case IBusModelId16Gen.CLASS_CODE: {
					BusModelBuffId16GenH mapped = new BusModelBuffId16GenH();
					mapped.set((IBusModelId16GenH)hrec);
					return(mapped); }
				case IBusModelEnumDef.CLASS_CODE: {
					BusModelBuffEnumDefH mapped = new BusModelBuffEnumDefH();
					mapped.set((IBusModelEnumDefH)hrec);
					return(mapped); }
				case IBusModelEnumType.CLASS_CODE: {
					BusModelBuffEnumTypeH mapped = new BusModelBuffEnumTypeH();
					mapped.set((IBusModelEnumTypeH)hrec);
					return(mapped); }
				case IBusModelInt16Col.CLASS_CODE: {
					BusModelBuffInt16ColH mapped = new BusModelBuffInt16ColH();
					mapped.set((IBusModelInt16ColH)hrec);
					return(mapped); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureHRec",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of BusModelInt16Def",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of BusModelInt16Def");
			}
		}
	}
}
