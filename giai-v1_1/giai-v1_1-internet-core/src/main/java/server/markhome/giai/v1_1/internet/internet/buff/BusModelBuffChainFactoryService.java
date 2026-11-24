
// Description: Java 25 Factory service implementation for Chain buffers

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
 *	Java 25 Factory service implementation for Chain buffers.
 */
@Service("busmodel11BuffChainFactoryService")
public class BusModelBuffChainFactoryService
	implements IBusModelChainFactory
{
	public BusModelBuffChainFactoryService() {
	}

	@Override
	public IBusModelChainHPKey newHPKey() {
		IBusModelChainHPKey hpkey =
			new BusModelBuffChainHPKey();
		return( hpkey );
	}

	public BusModelBuffChainHPKey ensureHPKey(IBusModelChainHPKey key) {
		if (key == null) {
			return( null );
		}
		else if( key instanceof BusModelBuffChainHPKey) {
			return( (BusModelBuffChainHPKey)key );
		}
		else {
			BusModelBuffChainHPKey mapped = new BusModelBuffChainHPKey();
			mapped.setAuditClusterId(key.getAuditClusterId());
			mapped.setAuditActionId(key.getAuditActionId());
			mapped.setAuditSessionId(key.getAuditSessionId());
			mapped.setAuditStamp(key.getAuditStamp());
			mapped.setRequiredId( key.getRequiredId() );
			return( mapped );
		}
	}

	@Override
	public IBusModelChainByChainTableIdxKey newByChainTableIdxKey() {
		IBusModelChainByChainTableIdxKey key =
			new BusModelBuffChainByChainTableIdxKey();
		return( key );
	}

	public BusModelBuffChainByChainTableIdxKey ensureByChainTableIdxKey(IBusModelChainByChainTableIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof BusModelBuffChainByChainTableIdxKey) {
			return( (BusModelBuffChainByChainTableIdxKey)key );
		}
		else {
			BusModelBuffChainByChainTableIdxKey mapped = new BusModelBuffChainByChainTableIdxKey();
			mapped.setRequiredTableId( key.getRequiredTableId() );
			return( mapped );
		}
	}

	@Override
	public IBusModelChainByDefSchemaIdxKey newByDefSchemaIdxKey() {
		IBusModelChainByDefSchemaIdxKey key =
			new BusModelBuffChainByDefSchemaIdxKey();
		return( key );
	}

	public BusModelBuffChainByDefSchemaIdxKey ensureByDefSchemaIdxKey(IBusModelChainByDefSchemaIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof BusModelBuffChainByDefSchemaIdxKey) {
			return( (BusModelBuffChainByDefSchemaIdxKey)key );
		}
		else {
			BusModelBuffChainByDefSchemaIdxKey mapped = new BusModelBuffChainByDefSchemaIdxKey();
			mapped.setOptionalDefSchemaId( key.getOptionalDefSchemaId() );
			return( mapped );
		}
	}

	@Override
	public IBusModelChainByUNameIdxKey newByUNameIdxKey() {
		IBusModelChainByUNameIdxKey key =
			new BusModelBuffChainByUNameIdxKey();
		return( key );
	}

	public BusModelBuffChainByUNameIdxKey ensureByUNameIdxKey(IBusModelChainByUNameIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof BusModelBuffChainByUNameIdxKey) {
			return( (BusModelBuffChainByUNameIdxKey)key );
		}
		else {
			BusModelBuffChainByUNameIdxKey mapped = new BusModelBuffChainByUNameIdxKey();
			mapped.setRequiredTableId( key.getRequiredTableId() );
			mapped.setRequiredName( key.getRequiredName() );
			return( mapped );
		}
	}

	@Override
	public IBusModelChainByPrevRelIdxKey newByPrevRelIdxKey() {
		IBusModelChainByPrevRelIdxKey key =
			new BusModelBuffChainByPrevRelIdxKey();
		return( key );
	}

	public BusModelBuffChainByPrevRelIdxKey ensureByPrevRelIdxKey(IBusModelChainByPrevRelIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof BusModelBuffChainByPrevRelIdxKey) {
			return( (BusModelBuffChainByPrevRelIdxKey)key );
		}
		else {
			BusModelBuffChainByPrevRelIdxKey mapped = new BusModelBuffChainByPrevRelIdxKey();
			mapped.setRequiredPrevRelationId( key.getRequiredPrevRelationId() );
			return( mapped );
		}
	}

	@Override
	public IBusModelChainByNextRelIdxKey newByNextRelIdxKey() {
		IBusModelChainByNextRelIdxKey key =
			new BusModelBuffChainByNextRelIdxKey();
		return( key );
	}

	public BusModelBuffChainByNextRelIdxKey ensureByNextRelIdxKey(IBusModelChainByNextRelIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof BusModelBuffChainByNextRelIdxKey) {
			return( (BusModelBuffChainByNextRelIdxKey)key );
		}
		else {
			BusModelBuffChainByNextRelIdxKey mapped = new BusModelBuffChainByNextRelIdxKey();
			mapped.setRequiredNextRelationId( key.getRequiredNextRelationId() );
			return( mapped );
		}
	}

	@Override
	public IBusModelChain newRec() {
		IBusModelChain rec =
			new BusModelBuffChain();
		return( rec );
	}

	public BusModelBuffChain ensureRec(IBusModelChain rec) {
		if( rec == null ) {
			return( null );
		}
		else if (rec instanceof BusModelBuffChain) {
			return ((BusModelBuffChain)rec);
		}
		else {	
			switch (rec.getClassCode()) {
				case IBusModelChain.CLASS_CODE: {
					BusModelBuffChain mapped = new BusModelBuffChain();
					mapped.set(rec);
					return(mapped); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureRec",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of BusModelChain",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of BusModelChain");
			}
		}
	}

	@Override
	public IBusModelChainH newHRec() {
		IBusModelChainH hrec =
			new BusModelBuffChainH();
		return( hrec );
	}

	public BusModelBuffChainH ensureHRec(IBusModelChainH hrec) {
		if( hrec == null ) {
			return( null );
		}
		else if (hrec instanceof BusModelBuffChainH) {
			return ((BusModelBuffChainH)hrec);
		}
		else {	
			switch (hrec.getClassCode()) {
				case IBusModelChain.CLASS_CODE: {
					BusModelBuffChainH mapped = new BusModelBuffChainH();
					mapped.set(hrec);
					return(mapped); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureHRec",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of BusModelChain",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of BusModelChain");
			}
		}
	}
}
