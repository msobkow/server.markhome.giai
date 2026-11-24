
// Description: Java 25 Factory service implementation for IndexCol buffers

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
 *	Java 25 Factory service implementation for IndexCol buffers.
 */
@Service("busmodel11BuffIndexColFactoryService")
public class BusModelBuffIndexColFactoryService
	implements IBusModelIndexColFactory
{
	public BusModelBuffIndexColFactoryService() {
	}

	@Override
	public IBusModelIndexColHPKey newHPKey() {
		IBusModelIndexColHPKey hpkey =
			new BusModelBuffIndexColHPKey();
		return( hpkey );
	}

	public BusModelBuffIndexColHPKey ensureHPKey(IBusModelIndexColHPKey key) {
		if (key == null) {
			return( null );
		}
		else if( key instanceof BusModelBuffIndexColHPKey) {
			return( (BusModelBuffIndexColHPKey)key );
		}
		else {
			BusModelBuffIndexColHPKey mapped = new BusModelBuffIndexColHPKey();
			mapped.setAuditClusterId(key.getAuditClusterId());
			mapped.setAuditActionId(key.getAuditActionId());
			mapped.setAuditSessionId(key.getAuditSessionId());
			mapped.setAuditStamp(key.getAuditStamp());
			mapped.setRequiredId( key.getRequiredId() );
			return( mapped );
		}
	}

	@Override
	public IBusModelIndexColByUNameIdxKey newByUNameIdxKey() {
		IBusModelIndexColByUNameIdxKey key =
			new BusModelBuffIndexColByUNameIdxKey();
		return( key );
	}

	public BusModelBuffIndexColByUNameIdxKey ensureByUNameIdxKey(IBusModelIndexColByUNameIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof BusModelBuffIndexColByUNameIdxKey) {
			return( (BusModelBuffIndexColByUNameIdxKey)key );
		}
		else {
			BusModelBuffIndexColByUNameIdxKey mapped = new BusModelBuffIndexColByUNameIdxKey();
			mapped.setRequiredIndexId( key.getRequiredIndexId() );
			mapped.setRequiredName( key.getRequiredName() );
			return( mapped );
		}
	}

	@Override
	public IBusModelIndexColByIndexIdxKey newByIndexIdxKey() {
		IBusModelIndexColByIndexIdxKey key =
			new BusModelBuffIndexColByIndexIdxKey();
		return( key );
	}

	public BusModelBuffIndexColByIndexIdxKey ensureByIndexIdxKey(IBusModelIndexColByIndexIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof BusModelBuffIndexColByIndexIdxKey) {
			return( (BusModelBuffIndexColByIndexIdxKey)key );
		}
		else {
			BusModelBuffIndexColByIndexIdxKey mapped = new BusModelBuffIndexColByIndexIdxKey();
			mapped.setRequiredIndexId( key.getRequiredIndexId() );
			return( mapped );
		}
	}

	@Override
	public IBusModelIndexColByDefSchemaIdxKey newByDefSchemaIdxKey() {
		IBusModelIndexColByDefSchemaIdxKey key =
			new BusModelBuffIndexColByDefSchemaIdxKey();
		return( key );
	}

	public BusModelBuffIndexColByDefSchemaIdxKey ensureByDefSchemaIdxKey(IBusModelIndexColByDefSchemaIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof BusModelBuffIndexColByDefSchemaIdxKey) {
			return( (BusModelBuffIndexColByDefSchemaIdxKey)key );
		}
		else {
			BusModelBuffIndexColByDefSchemaIdxKey mapped = new BusModelBuffIndexColByDefSchemaIdxKey();
			mapped.setOptionalDefSchemaId( key.getOptionalDefSchemaId() );
			return( mapped );
		}
	}

	@Override
	public IBusModelIndexColByColIdxKey newByColIdxKey() {
		IBusModelIndexColByColIdxKey key =
			new BusModelBuffIndexColByColIdxKey();
		return( key );
	}

	public BusModelBuffIndexColByColIdxKey ensureByColIdxKey(IBusModelIndexColByColIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof BusModelBuffIndexColByColIdxKey) {
			return( (BusModelBuffIndexColByColIdxKey)key );
		}
		else {
			BusModelBuffIndexColByColIdxKey mapped = new BusModelBuffIndexColByColIdxKey();
			mapped.setRequiredColumnId( key.getRequiredColumnId() );
			return( mapped );
		}
	}

	@Override
	public IBusModelIndexColByPrevIdxKey newByPrevIdxKey() {
		IBusModelIndexColByPrevIdxKey key =
			new BusModelBuffIndexColByPrevIdxKey();
		return( key );
	}

	public BusModelBuffIndexColByPrevIdxKey ensureByPrevIdxKey(IBusModelIndexColByPrevIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof BusModelBuffIndexColByPrevIdxKey) {
			return( (BusModelBuffIndexColByPrevIdxKey)key );
		}
		else {
			BusModelBuffIndexColByPrevIdxKey mapped = new BusModelBuffIndexColByPrevIdxKey();
			mapped.setOptionalPrevId( key.getOptionalPrevId() );
			return( mapped );
		}
	}

	@Override
	public IBusModelIndexColByNextIdxKey newByNextIdxKey() {
		IBusModelIndexColByNextIdxKey key =
			new BusModelBuffIndexColByNextIdxKey();
		return( key );
	}

	public BusModelBuffIndexColByNextIdxKey ensureByNextIdxKey(IBusModelIndexColByNextIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof BusModelBuffIndexColByNextIdxKey) {
			return( (BusModelBuffIndexColByNextIdxKey)key );
		}
		else {
			BusModelBuffIndexColByNextIdxKey mapped = new BusModelBuffIndexColByNextIdxKey();
			mapped.setOptionalNextId( key.getOptionalNextId() );
			return( mapped );
		}
	}

	@Override
	public IBusModelIndexColByIdxPrevIdxKey newByIdxPrevIdxKey() {
		IBusModelIndexColByIdxPrevIdxKey key =
			new BusModelBuffIndexColByIdxPrevIdxKey();
		return( key );
	}

	public BusModelBuffIndexColByIdxPrevIdxKey ensureByIdxPrevIdxKey(IBusModelIndexColByIdxPrevIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof BusModelBuffIndexColByIdxPrevIdxKey) {
			return( (BusModelBuffIndexColByIdxPrevIdxKey)key );
		}
		else {
			BusModelBuffIndexColByIdxPrevIdxKey mapped = new BusModelBuffIndexColByIdxPrevIdxKey();
			mapped.setRequiredIndexId( key.getRequiredIndexId() );
			mapped.setOptionalPrevId( key.getOptionalPrevId() );
			return( mapped );
		}
	}

	@Override
	public IBusModelIndexColByIdxNextIdxKey newByIdxNextIdxKey() {
		IBusModelIndexColByIdxNextIdxKey key =
			new BusModelBuffIndexColByIdxNextIdxKey();
		return( key );
	}

	public BusModelBuffIndexColByIdxNextIdxKey ensureByIdxNextIdxKey(IBusModelIndexColByIdxNextIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof BusModelBuffIndexColByIdxNextIdxKey) {
			return( (BusModelBuffIndexColByIdxNextIdxKey)key );
		}
		else {
			BusModelBuffIndexColByIdxNextIdxKey mapped = new BusModelBuffIndexColByIdxNextIdxKey();
			mapped.setRequiredIndexId( key.getRequiredIndexId() );
			mapped.setOptionalNextId( key.getOptionalNextId() );
			return( mapped );
		}
	}

	@Override
	public IBusModelIndexCol newRec() {
		IBusModelIndexCol rec =
			new BusModelBuffIndexCol();
		return( rec );
	}

	public BusModelBuffIndexCol ensureRec(IBusModelIndexCol rec) {
		if( rec == null ) {
			return( null );
		}
		else if (rec instanceof BusModelBuffIndexCol) {
			return ((BusModelBuffIndexCol)rec);
		}
		else {	
			switch (rec.getClassCode()) {
				case IBusModelIndexCol.CLASS_CODE: {
					BusModelBuffIndexCol mapped = new BusModelBuffIndexCol();
					mapped.set(rec);
					return(mapped); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureRec",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of BusModelIndexCol",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of BusModelIndexCol");
			}
		}
	}

	@Override
	public IBusModelIndexColH newHRec() {
		IBusModelIndexColH hrec =
			new BusModelBuffIndexColH();
		return( hrec );
	}

	public BusModelBuffIndexColH ensureHRec(IBusModelIndexColH hrec) {
		if( hrec == null ) {
			return( null );
		}
		else if (hrec instanceof BusModelBuffIndexColH) {
			return ((BusModelBuffIndexColH)hrec);
		}
		else {	
			switch (hrec.getClassCode()) {
				case IBusModelIndexCol.CLASS_CODE: {
					BusModelBuffIndexColH mapped = new BusModelBuffIndexColH();
					mapped.set(hrec);
					return(mapped); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureHRec",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of BusModelIndexCol",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of BusModelIndexCol");
			}
		}
	}
}
