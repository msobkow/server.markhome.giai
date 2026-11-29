
// Description: Java 25 Factory service implementation for DelDep buffers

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
 *	Java 25 Factory service implementation for DelDep buffers.
 */
@Service("busmodel11BuffDelDepFactoryService")
public class BusModelBuffDelDepFactoryService
	implements IBusModelDelDepFactory
{
	public BusModelBuffDelDepFactoryService() {
	}

	@Override
	public IBusModelDelDepByDefSchemaIdxKey newByDefSchemaIdxKey() {
		IBusModelDelDepByDefSchemaIdxKey key =
			new BusModelBuffDelDepByDefSchemaIdxKey();
		return( key );
	}

	public BusModelBuffDelDepByDefSchemaIdxKey ensureByDefSchemaIdxKey(IBusModelDelDepByDefSchemaIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof BusModelBuffDelDepByDefSchemaIdxKey) {
			return( (BusModelBuffDelDepByDefSchemaIdxKey)key );
		}
		else {
			BusModelBuffDelDepByDefSchemaIdxKey mapped = new BusModelBuffDelDepByDefSchemaIdxKey();
			mapped.setOptionalDefSchemaId( key.getOptionalDefSchemaId() );
			return( mapped );
		}
	}

	@Override
	public IBusModelDelDepByDelDepIdxKey newByDelDepIdxKey() {
		IBusModelDelDepByDelDepIdxKey key =
			new BusModelBuffDelDepByDelDepIdxKey();
		return( key );
	}

	public BusModelBuffDelDepByDelDepIdxKey ensureByDelDepIdxKey(IBusModelDelDepByDelDepIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof BusModelBuffDelDepByDelDepIdxKey) {
			return( (BusModelBuffDelDepByDelDepIdxKey)key );
		}
		else {
			BusModelBuffDelDepByDelDepIdxKey mapped = new BusModelBuffDelDepByDelDepIdxKey();
			mapped.setRequiredRelationId( key.getRequiredRelationId() );
			return( mapped );
		}
	}

	@Override
	public IBusModelDelDep newRec() {
		IBusModelDelDep rec =
			new BusModelBuffDelDep();
		return( rec );
	}

	public BusModelBuffDelDep ensureRec(IBusModelDelDep rec) {
		if( rec == null ) {
			return( null );
		}
		else if (rec instanceof BusModelBuffDelDep) {
			return ((BusModelBuffDelDep)rec);
		}
		else {	
			switch (rec.getClassCode()) {
				case IBusModelDelDep.CLASS_CODE: {
					BusModelBuffDelDep mapped = new BusModelBuffDelDep();
					mapped.set(rec);
					return(mapped); }
				case IBusModelDelSubDep1.CLASS_CODE: {
					BusModelBuffDelSubDep1 mapped = new BusModelBuffDelSubDep1();
					mapped.set((IBusModelDelSubDep1)rec);
					return(mapped); }
				case IBusModelDelSubDep2.CLASS_CODE: {
					BusModelBuffDelSubDep2 mapped = new BusModelBuffDelSubDep2();
					mapped.set((IBusModelDelSubDep2)rec);
					return(mapped); }
				case IBusModelDelSubDep3.CLASS_CODE: {
					BusModelBuffDelSubDep3 mapped = new BusModelBuffDelSubDep3();
					mapped.set((IBusModelDelSubDep3)rec);
					return(mapped); }
				case IBusModelDelTopDep.CLASS_CODE: {
					BusModelBuffDelTopDep mapped = new BusModelBuffDelTopDep();
					mapped.set((IBusModelDelTopDep)rec);
					return(mapped); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureRec",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of BusModelDelDep",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of BusModelDelDep");
			}
		}
	}

	@Override
	public IBusModelDelDepH newHRec() {
		IBusModelDelDepH hrec =
			new BusModelBuffDelDepH();
		return( hrec );
	}

	public BusModelBuffDelDepH ensureHRec(IBusModelDelDepH hrec) {
		if( hrec == null ) {
			return( null );
		}
		else if (hrec instanceof BusModelBuffDelDepH) {
			return ((BusModelBuffDelDepH)hrec);
		}
		else {	
			switch (hrec.getClassCode()) {
				case IBusModelDelDep.CLASS_CODE: {
					BusModelBuffDelDepH mapped = new BusModelBuffDelDepH();
					mapped.set(hrec);
					return(mapped); }
				case IBusModelDelSubDep1.CLASS_CODE: {
					BusModelBuffDelSubDep1H mapped = new BusModelBuffDelSubDep1H();
					mapped.set((IBusModelDelSubDep1H)hrec);
					return(mapped); }
				case IBusModelDelSubDep2.CLASS_CODE: {
					BusModelBuffDelSubDep2H mapped = new BusModelBuffDelSubDep2H();
					mapped.set((IBusModelDelSubDep2H)hrec);
					return(mapped); }
				case IBusModelDelSubDep3.CLASS_CODE: {
					BusModelBuffDelSubDep3H mapped = new BusModelBuffDelSubDep3H();
					mapped.set((IBusModelDelSubDep3H)hrec);
					return(mapped); }
				case IBusModelDelTopDep.CLASS_CODE: {
					BusModelBuffDelTopDepH mapped = new BusModelBuffDelTopDepH();
					mapped.set((IBusModelDelTopDepH)hrec);
					return(mapped); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureHRec",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of BusModelDelDep",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of BusModelDelDep");
			}
		}
	}
}
