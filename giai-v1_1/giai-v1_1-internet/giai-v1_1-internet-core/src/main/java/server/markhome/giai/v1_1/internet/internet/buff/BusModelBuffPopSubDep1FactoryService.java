
// Description: Java 25 Factory service implementation for PopSubDep1 buffers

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
 *	Java 25 Factory service implementation for PopSubDep1 buffers.
 */
@Service("busmodel11BuffPopSubDep1FactoryService")
public class BusModelBuffPopSubDep1FactoryService
	implements IBusModelPopSubDep1Factory
{
	public BusModelBuffPopSubDep1FactoryService() {
	}

	@Override
	public IBusModelPopSubDep1ByPopTopDepIdxKey newByPopTopDepIdxKey() {
		IBusModelPopSubDep1ByPopTopDepIdxKey key =
			new BusModelBuffPopSubDep1ByPopTopDepIdxKey();
		return( key );
	}

	public BusModelBuffPopSubDep1ByPopTopDepIdxKey ensureByPopTopDepIdxKey(IBusModelPopSubDep1ByPopTopDepIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof BusModelBuffPopSubDep1ByPopTopDepIdxKey) {
			return( (BusModelBuffPopSubDep1ByPopTopDepIdxKey)key );
		}
		else {
			BusModelBuffPopSubDep1ByPopTopDepIdxKey mapped = new BusModelBuffPopSubDep1ByPopTopDepIdxKey();
			mapped.setRequiredPopTopDepId( key.getRequiredPopTopDepId() );
			return( mapped );
		}
	}

	@Override
	public IBusModelPopSubDep1ByUNameIdxKey newByUNameIdxKey() {
		IBusModelPopSubDep1ByUNameIdxKey key =
			new BusModelBuffPopSubDep1ByUNameIdxKey();
		return( key );
	}

	public BusModelBuffPopSubDep1ByUNameIdxKey ensureByUNameIdxKey(IBusModelPopSubDep1ByUNameIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof BusModelBuffPopSubDep1ByUNameIdxKey) {
			return( (BusModelBuffPopSubDep1ByUNameIdxKey)key );
		}
		else {
			BusModelBuffPopSubDep1ByUNameIdxKey mapped = new BusModelBuffPopSubDep1ByUNameIdxKey();
			mapped.setRequiredPopTopDepId( key.getRequiredPopTopDepId() );
			mapped.setRequiredName( key.getRequiredName() );
			return( mapped );
		}
	}

	@Override
	public IBusModelPopSubDep1 newRec() {
		IBusModelPopSubDep1 rec =
			new BusModelBuffPopSubDep1();
		return( rec );
	}

	public BusModelBuffPopSubDep1 ensureRec(IBusModelPopSubDep1 rec) {
		if( rec == null ) {
			return( null );
		}
		else if (rec instanceof BusModelBuffPopSubDep1) {
			return ((BusModelBuffPopSubDep1)rec);
		}
		else {	
			switch (rec.getClassCode()) {
				case IBusModelPopSubDep1.CLASS_CODE: {
					BusModelBuffPopSubDep1 mapped = new BusModelBuffPopSubDep1();
					mapped.set(rec);
					return(mapped); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureRec",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of BusModelPopSubDep1",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of BusModelPopSubDep1");
			}
		}
	}

	@Override
	public IBusModelPopSubDep1H newHRec() {
		IBusModelPopSubDep1H hrec =
			new BusModelBuffPopSubDep1H();
		return( hrec );
	}

	public BusModelBuffPopSubDep1H ensureHRec(IBusModelPopSubDep1H hrec) {
		if( hrec == null ) {
			return( null );
		}
		else if (hrec instanceof BusModelBuffPopSubDep1H) {
			return ((BusModelBuffPopSubDep1H)hrec);
		}
		else {	
			switch (hrec.getClassCode()) {
				case IBusModelPopSubDep1.CLASS_CODE: {
					BusModelBuffPopSubDep1H mapped = new BusModelBuffPopSubDep1H();
					mapped.set(hrec);
					return(mapped); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureHRec",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of BusModelPopSubDep1",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of BusModelPopSubDep1");
			}
		}
	}
}
