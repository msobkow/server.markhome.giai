
// Description: Java 25 Factory service implementation for PopSubDep3 buffers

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
 *	Java 25 Factory service implementation for PopSubDep3 buffers.
 */
@Service("busmodel11BuffPopSubDep3FactoryService")
public class BusModelBuffPopSubDep3FactoryService
	implements IBusModelPopSubDep3Factory
{
	public BusModelBuffPopSubDep3FactoryService() {
	}

	@Override
	public IBusModelPopSubDep3ByPopSubDep2IdxKey newByPopSubDep2IdxKey() {
		IBusModelPopSubDep3ByPopSubDep2IdxKey key =
			new BusModelBuffPopSubDep3ByPopSubDep2IdxKey();
		return( key );
	}

	public BusModelBuffPopSubDep3ByPopSubDep2IdxKey ensureByPopSubDep2IdxKey(IBusModelPopSubDep3ByPopSubDep2IdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof BusModelBuffPopSubDep3ByPopSubDep2IdxKey) {
			return( (BusModelBuffPopSubDep3ByPopSubDep2IdxKey)key );
		}
		else {
			BusModelBuffPopSubDep3ByPopSubDep2IdxKey mapped = new BusModelBuffPopSubDep3ByPopSubDep2IdxKey();
			mapped.setRequiredPopSubDep2Id( key.getRequiredPopSubDep2Id() );
			return( mapped );
		}
	}

	@Override
	public IBusModelPopSubDep3ByUNameIdxKey newByUNameIdxKey() {
		IBusModelPopSubDep3ByUNameIdxKey key =
			new BusModelBuffPopSubDep3ByUNameIdxKey();
		return( key );
	}

	public BusModelBuffPopSubDep3ByUNameIdxKey ensureByUNameIdxKey(IBusModelPopSubDep3ByUNameIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof BusModelBuffPopSubDep3ByUNameIdxKey) {
			return( (BusModelBuffPopSubDep3ByUNameIdxKey)key );
		}
		else {
			BusModelBuffPopSubDep3ByUNameIdxKey mapped = new BusModelBuffPopSubDep3ByUNameIdxKey();
			mapped.setRequiredPopSubDep2Id( key.getRequiredPopSubDep2Id() );
			mapped.setRequiredName( key.getRequiredName() );
			return( mapped );
		}
	}

	@Override
	public IBusModelPopSubDep3 newRec() {
		IBusModelPopSubDep3 rec =
			new BusModelBuffPopSubDep3();
		return( rec );
	}

	public BusModelBuffPopSubDep3 ensureRec(IBusModelPopSubDep3 rec) {
		if( rec == null ) {
			return( null );
		}
		else if (rec instanceof BusModelBuffPopSubDep3) {
			return ((BusModelBuffPopSubDep3)rec);
		}
		else {	
			switch (rec.getClassCode()) {
				case IBusModelPopSubDep3.CLASS_CODE: {
					BusModelBuffPopSubDep3 mapped = new BusModelBuffPopSubDep3();
					mapped.set(rec);
					return(mapped); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureRec",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of BusModelPopSubDep3",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of BusModelPopSubDep3");
			}
		}
	}

	@Override
	public IBusModelPopSubDep3H newHRec() {
		IBusModelPopSubDep3H hrec =
			new BusModelBuffPopSubDep3H();
		return( hrec );
	}

	public BusModelBuffPopSubDep3H ensureHRec(IBusModelPopSubDep3H hrec) {
		if( hrec == null ) {
			return( null );
		}
		else if (hrec instanceof BusModelBuffPopSubDep3H) {
			return ((BusModelBuffPopSubDep3H)hrec);
		}
		else {	
			switch (hrec.getClassCode()) {
				case IBusModelPopSubDep3.CLASS_CODE: {
					BusModelBuffPopSubDep3H mapped = new BusModelBuffPopSubDep3H();
					mapped.set(hrec);
					return(mapped); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureHRec",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of BusModelPopSubDep3",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of BusModelPopSubDep3");
			}
		}
	}
}
