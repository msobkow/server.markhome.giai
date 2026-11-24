
// Description: Java 25 Factory service implementation for SchemaRole buffers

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
 *	Java 25 Factory service implementation for SchemaRole buffers.
 */
@Service("busmodel11BuffSchemaRoleFactoryService")
public class BusModelBuffSchemaRoleFactoryService
	implements IBusModelSchemaRoleFactory
{
	public BusModelBuffSchemaRoleFactoryService() {
	}

	@Override
	public IBusModelSchemaRoleBySchemaIdxKey newBySchemaIdxKey() {
		IBusModelSchemaRoleBySchemaIdxKey key =
			new BusModelBuffSchemaRoleBySchemaIdxKey();
		return( key );
	}

	public BusModelBuffSchemaRoleBySchemaIdxKey ensureBySchemaIdxKey(IBusModelSchemaRoleBySchemaIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof BusModelBuffSchemaRoleBySchemaIdxKey) {
			return( (BusModelBuffSchemaRoleBySchemaIdxKey)key );
		}
		else {
			BusModelBuffSchemaRoleBySchemaIdxKey mapped = new BusModelBuffSchemaRoleBySchemaIdxKey();
			mapped.setRequiredSchemaDefId( key.getRequiredSchemaDefId() );
			return( mapped );
		}
	}

	@Override
	public IBusModelSchemaRoleByRoleScopeIdxKey newByRoleScopeIdxKey() {
		IBusModelSchemaRoleByRoleScopeIdxKey key =
			new BusModelBuffSchemaRoleByRoleScopeIdxKey();
		return( key );
	}

	public BusModelBuffSchemaRoleByRoleScopeIdxKey ensureByRoleScopeIdxKey(IBusModelSchemaRoleByRoleScopeIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof BusModelBuffSchemaRoleByRoleScopeIdxKey) {
			return( (BusModelBuffSchemaRoleByRoleScopeIdxKey)key );
		}
		else {
			BusModelBuffSchemaRoleByRoleScopeIdxKey mapped = new BusModelBuffSchemaRoleByRoleScopeIdxKey();
			mapped.setRequiredRoleScope( key.getRequiredRoleScope() );
			return( mapped );
		}
	}

	@Override
	public IBusModelSchemaRoleBySchRoleScpIdxKey newBySchRoleScpIdxKey() {
		IBusModelSchemaRoleBySchRoleScpIdxKey key =
			new BusModelBuffSchemaRoleBySchRoleScpIdxKey();
		return( key );
	}

	public BusModelBuffSchemaRoleBySchRoleScpIdxKey ensureBySchRoleScpIdxKey(IBusModelSchemaRoleBySchRoleScpIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof BusModelBuffSchemaRoleBySchRoleScpIdxKey) {
			return( (BusModelBuffSchemaRoleBySchRoleScpIdxKey)key );
		}
		else {
			BusModelBuffSchemaRoleBySchRoleScpIdxKey mapped = new BusModelBuffSchemaRoleBySchRoleScpIdxKey();
			mapped.setRequiredSchemaDefId( key.getRequiredSchemaDefId() );
			mapped.setRequiredRoleScope( key.getRequiredRoleScope() );
			return( mapped );
		}
	}

	@Override
	public IBusModelSchemaRole newRec() {
		IBusModelSchemaRole rec =
			new BusModelBuffSchemaRole();
		return( rec );
	}

	public BusModelBuffSchemaRole ensureRec(IBusModelSchemaRole rec) {
		if( rec == null ) {
			return( null );
		}
		else if (rec instanceof BusModelBuffSchemaRole) {
			return ((BusModelBuffSchemaRole)rec);
		}
		else {	
			switch (rec.getClassCode()) {
				case IBusModelSchemaRole.CLASS_CODE: {
					BusModelBuffSchemaRole mapped = new BusModelBuffSchemaRole();
					mapped.set(rec);
					return(mapped); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureRec",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of BusModelSchemaRole",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of BusModelSchemaRole");
			}
		}
	}

	@Override
	public IBusModelSchemaRoleH newHRec() {
		IBusModelSchemaRoleH hrec =
			new BusModelBuffSchemaRoleH();
		return( hrec );
	}

	public BusModelBuffSchemaRoleH ensureHRec(IBusModelSchemaRoleH hrec) {
		if( hrec == null ) {
			return( null );
		}
		else if (hrec instanceof BusModelBuffSchemaRoleH) {
			return ((BusModelBuffSchemaRoleH)hrec);
		}
		else {	
			switch (hrec.getClassCode()) {
				case IBusModelSchemaRole.CLASS_CODE: {
					BusModelBuffSchemaRoleH mapped = new BusModelBuffSchemaRoleH();
					mapped.set(hrec);
					return(mapped); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureHRec",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of BusModelSchemaRole",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of BusModelSchemaRole");
			}
		}
	}
}
