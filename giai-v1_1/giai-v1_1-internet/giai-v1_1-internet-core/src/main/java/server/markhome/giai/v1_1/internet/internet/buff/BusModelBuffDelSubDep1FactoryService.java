
// Description: Java 25 Factory service implementation for DelSubDep1 buffers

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
 *	Java 25 Factory service implementation for DelSubDep1 buffers.
 */
@Service("busmodel11BuffDelSubDep1FactoryService")
public class BusModelBuffDelSubDep1FactoryService
	implements IBusModelDelSubDep1Factory
{
	public BusModelBuffDelSubDep1FactoryService() {
	}

	@Override
	public IBusModelDelSubDep1ByDelTopDepIdxKey newByDelTopDepIdxKey() {
		IBusModelDelSubDep1ByDelTopDepIdxKey key =
			new BusModelBuffDelSubDep1ByDelTopDepIdxKey();
		return( key );
	}

	public BusModelBuffDelSubDep1ByDelTopDepIdxKey ensureByDelTopDepIdxKey(IBusModelDelSubDep1ByDelTopDepIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof BusModelBuffDelSubDep1ByDelTopDepIdxKey) {
			return( (BusModelBuffDelSubDep1ByDelTopDepIdxKey)key );
		}
		else {
			BusModelBuffDelSubDep1ByDelTopDepIdxKey mapped = new BusModelBuffDelSubDep1ByDelTopDepIdxKey();
			mapped.setRequiredDelTopDepId( key.getRequiredDelTopDepId() );
			return( mapped );
		}
	}

	@Override
	public IBusModelDelSubDep1ByUNameIdxKey newByUNameIdxKey() {
		IBusModelDelSubDep1ByUNameIdxKey key =
			new BusModelBuffDelSubDep1ByUNameIdxKey();
		return( key );
	}

	public BusModelBuffDelSubDep1ByUNameIdxKey ensureByUNameIdxKey(IBusModelDelSubDep1ByUNameIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof BusModelBuffDelSubDep1ByUNameIdxKey) {
			return( (BusModelBuffDelSubDep1ByUNameIdxKey)key );
		}
		else {
			BusModelBuffDelSubDep1ByUNameIdxKey mapped = new BusModelBuffDelSubDep1ByUNameIdxKey();
			mapped.setRequiredDelTopDepId( key.getRequiredDelTopDepId() );
			mapped.setRequiredName( key.getRequiredName() );
			return( mapped );
		}
	}

	@Override
	public IBusModelDelSubDep1 newRec() {
		IBusModelDelSubDep1 rec =
			new BusModelBuffDelSubDep1();
		return( rec );
	}

	public BusModelBuffDelSubDep1 ensureRec(IBusModelDelSubDep1 rec) {
		if( rec == null ) {
			return( null );
		}
		else if (rec instanceof BusModelBuffDelSubDep1) {
			return ((BusModelBuffDelSubDep1)rec);
		}
		else {	
			switch (rec.getClassCode()) {
				case IBusModelDelSubDep1.CLASS_CODE: {
					BusModelBuffDelSubDep1 mapped = new BusModelBuffDelSubDep1();
					mapped.set(rec);
					return(mapped); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureRec",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of BusModelDelSubDep1",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of BusModelDelSubDep1");
			}
		}
	}

	@Override
	public IBusModelDelSubDep1H newHRec() {
		IBusModelDelSubDep1H hrec =
			new BusModelBuffDelSubDep1H();
		return( hrec );
	}

	public BusModelBuffDelSubDep1H ensureHRec(IBusModelDelSubDep1H hrec) {
		if( hrec == null ) {
			return( null );
		}
		else if (hrec instanceof BusModelBuffDelSubDep1H) {
			return ((BusModelBuffDelSubDep1H)hrec);
		}
		else {	
			switch (hrec.getClassCode()) {
				case IBusModelDelSubDep1.CLASS_CODE: {
					BusModelBuffDelSubDep1H mapped = new BusModelBuffDelSubDep1H();
					mapped.set(hrec);
					return(mapped); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureHRec",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of BusModelDelSubDep1",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of BusModelDelSubDep1");
			}
		}
	}
}
