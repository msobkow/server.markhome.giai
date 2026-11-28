
// Description: Java 25 Factory service implementation for Param buffers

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
 *	Java 25 Factory service implementation for Param buffers.
 */
@Service("busmodel11BuffParamFactoryService")
public class BusModelBuffParamFactoryService
	implements IBusModelParamFactory
{
	public BusModelBuffParamFactoryService() {
	}

	@Override
	public IBusModelParamHPKey newHPKey() {
		IBusModelParamHPKey hpkey =
			new BusModelBuffParamHPKey();
		return( hpkey );
	}

	public BusModelBuffParamHPKey ensureHPKey(IBusModelParamHPKey key) {
		if (key == null) {
			return( null );
		}
		else if( key instanceof BusModelBuffParamHPKey) {
			return( (BusModelBuffParamHPKey)key );
		}
		else {
			BusModelBuffParamHPKey mapped = new BusModelBuffParamHPKey();
			mapped.setAuditClusterId(key.getAuditClusterId());
			mapped.setAuditActionId(key.getAuditActionId());
			mapped.setAuditSessionId(key.getAuditSessionId());
			mapped.setAuditStamp(key.getAuditStamp());
			mapped.setRequiredId( key.getRequiredId() );
			return( mapped );
		}
	}

	@Override
	public IBusModelParamByUNameIdxKey newByUNameIdxKey() {
		IBusModelParamByUNameIdxKey key =
			new BusModelBuffParamByUNameIdxKey();
		return( key );
	}

	public BusModelBuffParamByUNameIdxKey ensureByUNameIdxKey(IBusModelParamByUNameIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof BusModelBuffParamByUNameIdxKey) {
			return( (BusModelBuffParamByUNameIdxKey)key );
		}
		else {
			BusModelBuffParamByUNameIdxKey mapped = new BusModelBuffParamByUNameIdxKey();
			mapped.setRequiredServerMethodId( key.getRequiredServerMethodId() );
			mapped.setRequiredName( key.getRequiredName() );
			return( mapped );
		}
	}

	@Override
	public IBusModelParamByServerMethodIdxKey newByServerMethodIdxKey() {
		IBusModelParamByServerMethodIdxKey key =
			new BusModelBuffParamByServerMethodIdxKey();
		return( key );
	}

	public BusModelBuffParamByServerMethodIdxKey ensureByServerMethodIdxKey(IBusModelParamByServerMethodIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof BusModelBuffParamByServerMethodIdxKey) {
			return( (BusModelBuffParamByServerMethodIdxKey)key );
		}
		else {
			BusModelBuffParamByServerMethodIdxKey mapped = new BusModelBuffParamByServerMethodIdxKey();
			mapped.setRequiredServerMethodId( key.getRequiredServerMethodId() );
			return( mapped );
		}
	}

	@Override
	public IBusModelParamByDefSchemaIdxKey newByDefSchemaIdxKey() {
		IBusModelParamByDefSchemaIdxKey key =
			new BusModelBuffParamByDefSchemaIdxKey();
		return( key );
	}

	public BusModelBuffParamByDefSchemaIdxKey ensureByDefSchemaIdxKey(IBusModelParamByDefSchemaIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof BusModelBuffParamByDefSchemaIdxKey) {
			return( (BusModelBuffParamByDefSchemaIdxKey)key );
		}
		else {
			BusModelBuffParamByDefSchemaIdxKey mapped = new BusModelBuffParamByDefSchemaIdxKey();
			mapped.setOptionalDefSchemaId( key.getOptionalDefSchemaId() );
			return( mapped );
		}
	}

	@Override
	public IBusModelParamByServerTypeIdxKey newByServerTypeIdxKey() {
		IBusModelParamByServerTypeIdxKey key =
			new BusModelBuffParamByServerTypeIdxKey();
		return( key );
	}

	public BusModelBuffParamByServerTypeIdxKey ensureByServerTypeIdxKey(IBusModelParamByServerTypeIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof BusModelBuffParamByServerTypeIdxKey) {
			return( (BusModelBuffParamByServerTypeIdxKey)key );
		}
		else {
			BusModelBuffParamByServerTypeIdxKey mapped = new BusModelBuffParamByServerTypeIdxKey();
			mapped.setOptionalTypeId( key.getOptionalTypeId() );
			return( mapped );
		}
	}

	@Override
	public IBusModelParamByPrevIdxKey newByPrevIdxKey() {
		IBusModelParamByPrevIdxKey key =
			new BusModelBuffParamByPrevIdxKey();
		return( key );
	}

	public BusModelBuffParamByPrevIdxKey ensureByPrevIdxKey(IBusModelParamByPrevIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof BusModelBuffParamByPrevIdxKey) {
			return( (BusModelBuffParamByPrevIdxKey)key );
		}
		else {
			BusModelBuffParamByPrevIdxKey mapped = new BusModelBuffParamByPrevIdxKey();
			mapped.setOptionalPrevId( key.getOptionalPrevId() );
			return( mapped );
		}
	}

	@Override
	public IBusModelParamByNextIdxKey newByNextIdxKey() {
		IBusModelParamByNextIdxKey key =
			new BusModelBuffParamByNextIdxKey();
		return( key );
	}

	public BusModelBuffParamByNextIdxKey ensureByNextIdxKey(IBusModelParamByNextIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof BusModelBuffParamByNextIdxKey) {
			return( (BusModelBuffParamByNextIdxKey)key );
		}
		else {
			BusModelBuffParamByNextIdxKey mapped = new BusModelBuffParamByNextIdxKey();
			mapped.setOptionalNextId( key.getOptionalNextId() );
			return( mapped );
		}
	}

	@Override
	public IBusModelParamByContPrevIdxKey newByContPrevIdxKey() {
		IBusModelParamByContPrevIdxKey key =
			new BusModelBuffParamByContPrevIdxKey();
		return( key );
	}

	public BusModelBuffParamByContPrevIdxKey ensureByContPrevIdxKey(IBusModelParamByContPrevIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof BusModelBuffParamByContPrevIdxKey) {
			return( (BusModelBuffParamByContPrevIdxKey)key );
		}
		else {
			BusModelBuffParamByContPrevIdxKey mapped = new BusModelBuffParamByContPrevIdxKey();
			mapped.setRequiredServerMethodId( key.getRequiredServerMethodId() );
			mapped.setOptionalPrevId( key.getOptionalPrevId() );
			return( mapped );
		}
	}

	@Override
	public IBusModelParamByContNextIdxKey newByContNextIdxKey() {
		IBusModelParamByContNextIdxKey key =
			new BusModelBuffParamByContNextIdxKey();
		return( key );
	}

	public BusModelBuffParamByContNextIdxKey ensureByContNextIdxKey(IBusModelParamByContNextIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof BusModelBuffParamByContNextIdxKey) {
			return( (BusModelBuffParamByContNextIdxKey)key );
		}
		else {
			BusModelBuffParamByContNextIdxKey mapped = new BusModelBuffParamByContNextIdxKey();
			mapped.setRequiredServerMethodId( key.getRequiredServerMethodId() );
			mapped.setOptionalNextId( key.getOptionalNextId() );
			return( mapped );
		}
	}

	@Override
	public IBusModelParam newRec() {
		IBusModelParam rec =
			new BusModelBuffParam();
		return( rec );
	}

	public BusModelBuffParam ensureRec(IBusModelParam rec) {
		if( rec == null ) {
			return( null );
		}
		else if (rec instanceof BusModelBuffParam) {
			return ((BusModelBuffParam)rec);
		}
		else {	
			switch (rec.getClassCode()) {
				case IBusModelParam.CLASS_CODE: {
					BusModelBuffParam mapped = new BusModelBuffParam();
					mapped.set(rec);
					return(mapped); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureRec",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of BusModelParam",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of BusModelParam");
			}
		}
	}

	@Override
	public IBusModelParamH newHRec() {
		IBusModelParamH hrec =
			new BusModelBuffParamH();
		return( hrec );
	}

	public BusModelBuffParamH ensureHRec(IBusModelParamH hrec) {
		if( hrec == null ) {
			return( null );
		}
		else if (hrec instanceof BusModelBuffParamH) {
			return ((BusModelBuffParamH)hrec);
		}
		else {	
			switch (hrec.getClassCode()) {
				case IBusModelParam.CLASS_CODE: {
					BusModelBuffParamH mapped = new BusModelBuffParamH();
					mapped.set(hrec);
					return(mapped); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureHRec",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of BusModelParam",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of BusModelParam");
			}
		}
	}
}
