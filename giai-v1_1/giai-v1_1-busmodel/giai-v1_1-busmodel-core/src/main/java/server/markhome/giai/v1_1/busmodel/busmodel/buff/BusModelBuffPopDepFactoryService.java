
// Description: Java 25 Factory service implementation for PopDep buffers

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
 *	Java 25 Factory service implementation for PopDep buffers.
 */
@Service("busmodel11BuffPopDepFactoryService")
public class BusModelBuffPopDepFactoryService
	implements IBusModelPopDepFactory
{
	public BusModelBuffPopDepFactoryService() {
	}

	@Override
	public IBusModelPopDepByRelationIdxKey newByRelationIdxKey() {
		IBusModelPopDepByRelationIdxKey key =
			new BusModelBuffPopDepByRelationIdxKey();
		return( key );
	}

	public BusModelBuffPopDepByRelationIdxKey ensureByRelationIdxKey(IBusModelPopDepByRelationIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof BusModelBuffPopDepByRelationIdxKey) {
			return( (BusModelBuffPopDepByRelationIdxKey)key );
		}
		else {
			BusModelBuffPopDepByRelationIdxKey mapped = new BusModelBuffPopDepByRelationIdxKey();
			mapped.setRequiredRelationId( key.getRequiredRelationId() );
			return( mapped );
		}
	}

	@Override
	public IBusModelPopDepByDefSchemaIdxKey newByDefSchemaIdxKey() {
		IBusModelPopDepByDefSchemaIdxKey key =
			new BusModelBuffPopDepByDefSchemaIdxKey();
		return( key );
	}

	public BusModelBuffPopDepByDefSchemaIdxKey ensureByDefSchemaIdxKey(IBusModelPopDepByDefSchemaIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof BusModelBuffPopDepByDefSchemaIdxKey) {
			return( (BusModelBuffPopDepByDefSchemaIdxKey)key );
		}
		else {
			BusModelBuffPopDepByDefSchemaIdxKey mapped = new BusModelBuffPopDepByDefSchemaIdxKey();
			mapped.setOptionalDefSchemaId( key.getOptionalDefSchemaId() );
			return( mapped );
		}
	}

	@Override
	public IBusModelPopDep newRec() {
		IBusModelPopDep rec =
			new BusModelBuffPopDep();
		return( rec );
	}

	public BusModelBuffPopDep ensureRec(IBusModelPopDep rec) {
		if( rec == null ) {
			return( null );
		}
		else if (rec instanceof BusModelBuffPopDep) {
			return ((BusModelBuffPopDep)rec);
		}
		else {	
			switch (rec.getClassCode()) {
				case IBusModelPopDep.CLASS_CODE: {
					BusModelBuffPopDep mapped = new BusModelBuffPopDep();
					mapped.set(rec);
					return(mapped); }
				case IBusModelPopSubDep1.CLASS_CODE: {
					BusModelBuffPopSubDep1 mapped = new BusModelBuffPopSubDep1();
					mapped.set((IBusModelPopSubDep1)rec);
					return(mapped); }
				case IBusModelPopSubDep2.CLASS_CODE: {
					BusModelBuffPopSubDep2 mapped = new BusModelBuffPopSubDep2();
					mapped.set((IBusModelPopSubDep2)rec);
					return(mapped); }
				case IBusModelPopSubDep3.CLASS_CODE: {
					BusModelBuffPopSubDep3 mapped = new BusModelBuffPopSubDep3();
					mapped.set((IBusModelPopSubDep3)rec);
					return(mapped); }
				case IBusModelPopTopDep.CLASS_CODE: {
					BusModelBuffPopTopDep mapped = new BusModelBuffPopTopDep();
					mapped.set((IBusModelPopTopDep)rec);
					return(mapped); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureRec",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of BusModelPopDep",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of BusModelPopDep");
			}
		}
	}

	@Override
	public IBusModelPopDepH newHRec() {
		IBusModelPopDepH hrec =
			new BusModelBuffPopDepH();
		return( hrec );
	}

	public BusModelBuffPopDepH ensureHRec(IBusModelPopDepH hrec) {
		if( hrec == null ) {
			return( null );
		}
		else if (hrec instanceof BusModelBuffPopDepH) {
			return ((BusModelBuffPopDepH)hrec);
		}
		else {	
			switch (hrec.getClassCode()) {
				case IBusModelPopDep.CLASS_CODE: {
					BusModelBuffPopDepH mapped = new BusModelBuffPopDepH();
					mapped.set(hrec);
					return(mapped); }
				case IBusModelPopSubDep1.CLASS_CODE: {
					BusModelBuffPopSubDep1H mapped = new BusModelBuffPopSubDep1H();
					mapped.set((IBusModelPopSubDep1H)hrec);
					return(mapped); }
				case IBusModelPopSubDep2.CLASS_CODE: {
					BusModelBuffPopSubDep2H mapped = new BusModelBuffPopSubDep2H();
					mapped.set((IBusModelPopSubDep2H)hrec);
					return(mapped); }
				case IBusModelPopSubDep3.CLASS_CODE: {
					BusModelBuffPopSubDep3H mapped = new BusModelBuffPopSubDep3H();
					mapped.set((IBusModelPopSubDep3H)hrec);
					return(mapped); }
				case IBusModelPopTopDep.CLASS_CODE: {
					BusModelBuffPopTopDepH mapped = new BusModelBuffPopTopDepH();
					mapped.set((IBusModelPopTopDepH)hrec);
					return(mapped); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureHRec",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of BusModelPopDep",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of BusModelPopDep");
			}
		}
	}
}
