
// Description: Java 25 Factory service implementation for DbKeyHash384Def buffers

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
 *	Java 25 Factory service implementation for DbKeyHash384Def buffers.
 */
@Service("busmodel11BuffDbKeyHash384DefFactoryService")
public class BusModelBuffDbKeyHash384DefFactoryService
	implements IBusModelDbKeyHash384DefFactory
{
	public BusModelBuffDbKeyHash384DefFactoryService() {
	}

	@Override
	public IBusModelDbKeyHash384Def newRec() {
		IBusModelDbKeyHash384Def rec =
			new BusModelBuffDbKeyHash384Def();
		return( rec );
	}

	public BusModelBuffDbKeyHash384Def ensureRec(IBusModelDbKeyHash384Def rec) {
		if( rec == null ) {
			return( null );
		}
		else if (rec instanceof BusModelBuffDbKeyHash384Def) {
			return ((BusModelBuffDbKeyHash384Def)rec);
		}
		else {	
			switch (rec.getClassCode()) {
				case IBusModelDbKeyHash384Def.CLASS_CODE: {
					BusModelBuffDbKeyHash384Def mapped = new BusModelBuffDbKeyHash384Def();
					mapped.set(rec);
					return(mapped); }
				case IBusModelDbKeyHash384Col.CLASS_CODE: {
					BusModelBuffDbKeyHash384Col mapped = new BusModelBuffDbKeyHash384Col();
					mapped.set((IBusModelDbKeyHash384Col)rec);
					return(mapped); }
				case IBusModelDbKeyHash384Type.CLASS_CODE: {
					BusModelBuffDbKeyHash384Type mapped = new BusModelBuffDbKeyHash384Type();
					mapped.set((IBusModelDbKeyHash384Type)rec);
					return(mapped); }
				case IBusModelDbKeyHash384Gen.CLASS_CODE: {
					BusModelBuffDbKeyHash384Gen mapped = new BusModelBuffDbKeyHash384Gen();
					mapped.set((IBusModelDbKeyHash384Gen)rec);
					return(mapped); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureRec",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of BusModelDbKeyHash384Def",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of BusModelDbKeyHash384Def");
			}
		}
	}

	@Override
	public IBusModelDbKeyHash384DefH newHRec() {
		IBusModelDbKeyHash384DefH hrec =
			new BusModelBuffDbKeyHash384DefH();
		return( hrec );
	}

	public BusModelBuffDbKeyHash384DefH ensureHRec(IBusModelDbKeyHash384DefH hrec) {
		if( hrec == null ) {
			return( null );
		}
		else if (hrec instanceof BusModelBuffDbKeyHash384DefH) {
			return ((BusModelBuffDbKeyHash384DefH)hrec);
		}
		else {	
			switch (hrec.getClassCode()) {
				case IBusModelDbKeyHash384Def.CLASS_CODE: {
					BusModelBuffDbKeyHash384DefH mapped = new BusModelBuffDbKeyHash384DefH();
					mapped.set(hrec);
					return(mapped); }
				case IBusModelDbKeyHash384Col.CLASS_CODE: {
					BusModelBuffDbKeyHash384ColH mapped = new BusModelBuffDbKeyHash384ColH();
					mapped.set((IBusModelDbKeyHash384ColH)hrec);
					return(mapped); }
				case IBusModelDbKeyHash384Type.CLASS_CODE: {
					BusModelBuffDbKeyHash384TypeH mapped = new BusModelBuffDbKeyHash384TypeH();
					mapped.set((IBusModelDbKeyHash384TypeH)hrec);
					return(mapped); }
				case IBusModelDbKeyHash384Gen.CLASS_CODE: {
					BusModelBuffDbKeyHash384GenH mapped = new BusModelBuffDbKeyHash384GenH();
					mapped.set((IBusModelDbKeyHash384GenH)hrec);
					return(mapped); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureHRec",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of BusModelDbKeyHash384Def",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of BusModelDbKeyHash384Def");
			}
		}
	}
}
