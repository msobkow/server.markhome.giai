
// Description: Java 25 Factory service implementation for DelTopDep buffers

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
 *	Java 25 Factory service implementation for DelTopDep buffers.
 */
@Service("busmodel11BuffDelTopDepFactoryService")
public class BusModelBuffDelTopDepFactoryService
	implements IBusModelDelTopDepFactory
{
	public BusModelBuffDelTopDepFactoryService() {
	}

	@Override
	public IBusModelDelTopDepByDelTopDepTblIdxKey newByDelTopDepTblIdxKey() {
		IBusModelDelTopDepByDelTopDepTblIdxKey key =
			new BusModelBuffDelTopDepByDelTopDepTblIdxKey();
		return( key );
	}

	public BusModelBuffDelTopDepByDelTopDepTblIdxKey ensureByDelTopDepTblIdxKey(IBusModelDelTopDepByDelTopDepTblIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof BusModelBuffDelTopDepByDelTopDepTblIdxKey) {
			return( (BusModelBuffDelTopDepByDelTopDepTblIdxKey)key );
		}
		else {
			BusModelBuffDelTopDepByDelTopDepTblIdxKey mapped = new BusModelBuffDelTopDepByDelTopDepTblIdxKey();
			mapped.setRequiredTableId( key.getRequiredTableId() );
			return( mapped );
		}
	}

	@Override
	public IBusModelDelTopDepByUNameIdxKey newByUNameIdxKey() {
		IBusModelDelTopDepByUNameIdxKey key =
			new BusModelBuffDelTopDepByUNameIdxKey();
		return( key );
	}

	public BusModelBuffDelTopDepByUNameIdxKey ensureByUNameIdxKey(IBusModelDelTopDepByUNameIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof BusModelBuffDelTopDepByUNameIdxKey) {
			return( (BusModelBuffDelTopDepByUNameIdxKey)key );
		}
		else {
			BusModelBuffDelTopDepByUNameIdxKey mapped = new BusModelBuffDelTopDepByUNameIdxKey();
			mapped.setRequiredTableId( key.getRequiredTableId() );
			mapped.setRequiredName( key.getRequiredName() );
			return( mapped );
		}
	}

	@Override
	public IBusModelDelTopDepByPrevIdxKey newByPrevIdxKey() {
		IBusModelDelTopDepByPrevIdxKey key =
			new BusModelBuffDelTopDepByPrevIdxKey();
		return( key );
	}

	public BusModelBuffDelTopDepByPrevIdxKey ensureByPrevIdxKey(IBusModelDelTopDepByPrevIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof BusModelBuffDelTopDepByPrevIdxKey) {
			return( (BusModelBuffDelTopDepByPrevIdxKey)key );
		}
		else {
			BusModelBuffDelTopDepByPrevIdxKey mapped = new BusModelBuffDelTopDepByPrevIdxKey();
			mapped.setOptionalPrevId( key.getOptionalPrevId() );
			return( mapped );
		}
	}

	@Override
	public IBusModelDelTopDepByNextIdxKey newByNextIdxKey() {
		IBusModelDelTopDepByNextIdxKey key =
			new BusModelBuffDelTopDepByNextIdxKey();
		return( key );
	}

	public BusModelBuffDelTopDepByNextIdxKey ensureByNextIdxKey(IBusModelDelTopDepByNextIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof BusModelBuffDelTopDepByNextIdxKey) {
			return( (BusModelBuffDelTopDepByNextIdxKey)key );
		}
		else {
			BusModelBuffDelTopDepByNextIdxKey mapped = new BusModelBuffDelTopDepByNextIdxKey();
			mapped.setOptionalNextId( key.getOptionalNextId() );
			return( mapped );
		}
	}

	@Override
	public IBusModelDelTopDep newRec() {
		IBusModelDelTopDep rec =
			new BusModelBuffDelTopDep();
		return( rec );
	}

	public BusModelBuffDelTopDep ensureRec(IBusModelDelTopDep rec) {
		if( rec == null ) {
			return( null );
		}
		else if (rec instanceof BusModelBuffDelTopDep) {
			return ((BusModelBuffDelTopDep)rec);
		}
		else {	
			switch (rec.getClassCode()) {
				case IBusModelDelTopDep.CLASS_CODE: {
					BusModelBuffDelTopDep mapped = new BusModelBuffDelTopDep();
					mapped.set(rec);
					return(mapped); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureRec",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of BusModelDelTopDep",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of BusModelDelTopDep");
			}
		}
	}

	@Override
	public IBusModelDelTopDepH newHRec() {
		IBusModelDelTopDepH hrec =
			new BusModelBuffDelTopDepH();
		return( hrec );
	}

	public BusModelBuffDelTopDepH ensureHRec(IBusModelDelTopDepH hrec) {
		if( hrec == null ) {
			return( null );
		}
		else if (hrec instanceof BusModelBuffDelTopDepH) {
			return ((BusModelBuffDelTopDepH)hrec);
		}
		else {	
			switch (hrec.getClassCode()) {
				case IBusModelDelTopDep.CLASS_CODE: {
					BusModelBuffDelTopDepH mapped = new BusModelBuffDelTopDepH();
					mapped.set(hrec);
					return(mapped); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureHRec",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of BusModelDelTopDep",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of BusModelDelTopDep");
			}
		}
	}
}
