
// Description: Java 25 Factory service implementation for DbKeyHash128Def buffers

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
 *	Java 25 Factory service implementation for DbKeyHash128Def buffers.
 */
@Service("busmodel11BuffDbKeyHash128DefFactoryService")
public class BusModelBuffDbKeyHash128DefFactoryService
	implements IBusModelDbKeyHash128DefFactory
{
	public BusModelBuffDbKeyHash128DefFactoryService() {
	}

	@Override
	public IBusModelDbKeyHash128Def newRec() {
		IBusModelDbKeyHash128Def rec =
			new BusModelBuffDbKeyHash128Def();
		return( rec );
	}

	public BusModelBuffDbKeyHash128Def ensureRec(IBusModelDbKeyHash128Def rec) {
		if( rec == null ) {
			return( null );
		}
		else if (rec instanceof BusModelBuffDbKeyHash128Def) {
			return ((BusModelBuffDbKeyHash128Def)rec);
		}
		else {	
			switch (rec.getClassCode()) {
				case IBusModelDbKeyHash128Def.CLASS_CODE: {
					BusModelBuffDbKeyHash128Def mapped = new BusModelBuffDbKeyHash128Def();
					mapped.set(rec);
					return(mapped); }
				case IBusModelDbKeyHash128Col.CLASS_CODE: {
					BusModelBuffDbKeyHash128Col mapped = new BusModelBuffDbKeyHash128Col();
					mapped.set((IBusModelDbKeyHash128Col)rec);
					return(mapped); }
				case IBusModelDbKeyHash128Type.CLASS_CODE: {
					BusModelBuffDbKeyHash128Type mapped = new BusModelBuffDbKeyHash128Type();
					mapped.set((IBusModelDbKeyHash128Type)rec);
					return(mapped); }
				case IBusModelDbKeyHash128Gen.CLASS_CODE: {
					BusModelBuffDbKeyHash128Gen mapped = new BusModelBuffDbKeyHash128Gen();
					mapped.set((IBusModelDbKeyHash128Gen)rec);
					return(mapped); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureRec",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of BusModelDbKeyHash128Def",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of BusModelDbKeyHash128Def");
			}
		}
	}

	@Override
	public IBusModelDbKeyHash128DefH newHRec() {
		IBusModelDbKeyHash128DefH hrec =
			new BusModelBuffDbKeyHash128DefH();
		return( hrec );
	}

	public BusModelBuffDbKeyHash128DefH ensureHRec(IBusModelDbKeyHash128DefH hrec) {
		if( hrec == null ) {
			return( null );
		}
		else if (hrec instanceof BusModelBuffDbKeyHash128DefH) {
			return ((BusModelBuffDbKeyHash128DefH)hrec);
		}
		else {	
			switch (hrec.getClassCode()) {
				case IBusModelDbKeyHash128Def.CLASS_CODE: {
					BusModelBuffDbKeyHash128DefH mapped = new BusModelBuffDbKeyHash128DefH();
					mapped.set(hrec);
					return(mapped); }
				case IBusModelDbKeyHash128Col.CLASS_CODE: {
					BusModelBuffDbKeyHash128ColH mapped = new BusModelBuffDbKeyHash128ColH();
					mapped.set((IBusModelDbKeyHash128ColH)hrec);
					return(mapped); }
				case IBusModelDbKeyHash128Type.CLASS_CODE: {
					BusModelBuffDbKeyHash128TypeH mapped = new BusModelBuffDbKeyHash128TypeH();
					mapped.set((IBusModelDbKeyHash128TypeH)hrec);
					return(mapped); }
				case IBusModelDbKeyHash128Gen.CLASS_CODE: {
					BusModelBuffDbKeyHash128GenH mapped = new BusModelBuffDbKeyHash128GenH();
					mapped.set((IBusModelDbKeyHash128GenH)hrec);
					return(mapped); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureHRec",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of BusModelDbKeyHash128Def",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of BusModelDbKeyHash128Def");
			}
		}
	}
}
