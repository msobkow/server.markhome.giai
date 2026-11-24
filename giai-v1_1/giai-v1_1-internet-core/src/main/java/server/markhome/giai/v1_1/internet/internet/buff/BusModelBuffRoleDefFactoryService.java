
// Description: Java 25 Factory service implementation for RoleDef buffers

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
 *	Java 25 Factory service implementation for RoleDef buffers.
 */
@Service("busmodel11BuffRoleDefFactoryService")
public class BusModelBuffRoleDefFactoryService
	implements IBusModelRoleDefFactory
{
	public BusModelBuffRoleDefFactoryService() {
	}

	@Override
	public IBusModelRoleDefHPKey newHPKey() {
		IBusModelRoleDefHPKey hpkey =
			new BusModelBuffRoleDefHPKey();
		return( hpkey );
	}

	public BusModelBuffRoleDefHPKey ensureHPKey(IBusModelRoleDefHPKey key) {
		if (key == null) {
			return( null );
		}
		else if( key instanceof BusModelBuffRoleDefHPKey) {
			return( (BusModelBuffRoleDefHPKey)key );
		}
		else {
			BusModelBuffRoleDefHPKey mapped = new BusModelBuffRoleDefHPKey();
			mapped.setAuditClusterId(key.getAuditClusterId());
			mapped.setAuditActionId(key.getAuditActionId());
			mapped.setAuditSessionId(key.getAuditSessionId());
			mapped.setAuditStamp(key.getAuditStamp());
			mapped.setRequiredId( key.getRequiredId() );
			return( mapped );
		}
	}

	@Override
	public IBusModelRoleDefByUNameIdxKey newByUNameIdxKey() {
		IBusModelRoleDefByUNameIdxKey key =
			new BusModelBuffRoleDefByUNameIdxKey();
		return( key );
	}

	public BusModelBuffRoleDefByUNameIdxKey ensureByUNameIdxKey(IBusModelRoleDefByUNameIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof BusModelBuffRoleDefByUNameIdxKey) {
			return( (BusModelBuffRoleDefByUNameIdxKey)key );
		}
		else {
			BusModelBuffRoleDefByUNameIdxKey mapped = new BusModelBuffRoleDefByUNameIdxKey();
			mapped.setRequiredScopeId( key.getRequiredScopeId() );
			mapped.setRequiredName( key.getRequiredName() );
			return( mapped );
		}
	}

	@Override
	public IBusModelRoleDefByScopeIdxKey newByScopeIdxKey() {
		IBusModelRoleDefByScopeIdxKey key =
			new BusModelBuffRoleDefByScopeIdxKey();
		return( key );
	}

	public BusModelBuffRoleDefByScopeIdxKey ensureByScopeIdxKey(IBusModelRoleDefByScopeIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof BusModelBuffRoleDefByScopeIdxKey) {
			return( (BusModelBuffRoleDefByScopeIdxKey)key );
		}
		else {
			BusModelBuffRoleDefByScopeIdxKey mapped = new BusModelBuffRoleDefByScopeIdxKey();
			mapped.setRequiredScopeId( key.getRequiredScopeId() );
			return( mapped );
		}
	}

	@Override
	public IBusModelRoleDefByDefSchemaIdxKey newByDefSchemaIdxKey() {
		IBusModelRoleDefByDefSchemaIdxKey key =
			new BusModelBuffRoleDefByDefSchemaIdxKey();
		return( key );
	}

	public BusModelBuffRoleDefByDefSchemaIdxKey ensureByDefSchemaIdxKey(IBusModelRoleDefByDefSchemaIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof BusModelBuffRoleDefByDefSchemaIdxKey) {
			return( (BusModelBuffRoleDefByDefSchemaIdxKey)key );
		}
		else {
			BusModelBuffRoleDefByDefSchemaIdxKey mapped = new BusModelBuffRoleDefByDefSchemaIdxKey();
			mapped.setOptionalDefSchemaId( key.getOptionalDefSchemaId() );
			return( mapped );
		}
	}

	@Override
	public IBusModelRoleDefByUDefIdxKey newByUDefIdxKey() {
		IBusModelRoleDefByUDefIdxKey key =
			new BusModelBuffRoleDefByUDefIdxKey();
		return( key );
	}

	public BusModelBuffRoleDefByUDefIdxKey ensureByUDefIdxKey(IBusModelRoleDefByUDefIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof BusModelBuffRoleDefByUDefIdxKey) {
			return( (BusModelBuffRoleDefByUDefIdxKey)key );
		}
		else {
			BusModelBuffRoleDefByUDefIdxKey mapped = new BusModelBuffRoleDefByUDefIdxKey();
			mapped.setRequiredScopeId( key.getRequiredScopeId() );
			mapped.setOptionalDefSchemaId( key.getOptionalDefSchemaId() );
			mapped.setRequiredName( key.getRequiredName() );
			return( mapped );
		}
	}

	@Override
	public IBusModelRoleDef newRec() {
		IBusModelRoleDef rec =
			new BusModelBuffRoleDef();
		return( rec );
	}

	public BusModelBuffRoleDef ensureRec(IBusModelRoleDef rec) {
		if( rec == null ) {
			return( null );
		}
		else if (rec instanceof BusModelBuffRoleDef) {
			return ((BusModelBuffRoleDef)rec);
		}
		else {	
			switch (rec.getClassCode()) {
				case IBusModelRoleDef.CLASS_CODE: {
					BusModelBuffRoleDef mapped = new BusModelBuffRoleDef();
					mapped.set(rec);
					return(mapped); }
				case IBusModelSchemaRole.CLASS_CODE: {
					BusModelBuffSchemaRole mapped = new BusModelBuffSchemaRole();
					mapped.set((IBusModelSchemaRole)rec);
					return(mapped); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureRec",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of BusModelRoleDef",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of BusModelRoleDef");
			}
		}
	}

	@Override
	public IBusModelRoleDefH newHRec() {
		IBusModelRoleDefH hrec =
			new BusModelBuffRoleDefH();
		return( hrec );
	}

	public BusModelBuffRoleDefH ensureHRec(IBusModelRoleDefH hrec) {
		if( hrec == null ) {
			return( null );
		}
		else if (hrec instanceof BusModelBuffRoleDefH) {
			return ((BusModelBuffRoleDefH)hrec);
		}
		else {	
			switch (hrec.getClassCode()) {
				case IBusModelRoleDef.CLASS_CODE: {
					BusModelBuffRoleDefH mapped = new BusModelBuffRoleDefH();
					mapped.set(hrec);
					return(mapped); }
				case IBusModelSchemaRole.CLASS_CODE: {
					BusModelBuffSchemaRoleH mapped = new BusModelBuffSchemaRoleH();
					mapped.set((IBusModelSchemaRoleH)hrec);
					return(mapped); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureHRec",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of BusModelRoleDef",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of BusModelRoleDef");
			}
		}
	}
}
