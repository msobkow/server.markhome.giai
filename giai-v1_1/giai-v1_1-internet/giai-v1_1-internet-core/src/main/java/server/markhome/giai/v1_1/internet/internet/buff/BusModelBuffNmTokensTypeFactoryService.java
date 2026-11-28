
// Description: Java 25 Factory service implementation for NmTokensType buffers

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
 *	Java 25 Factory service implementation for NmTokensType buffers.
 */
@Service("busmodel11BuffNmTokensTypeFactoryService")
public class BusModelBuffNmTokensTypeFactoryService
	implements IBusModelNmTokensTypeFactory
{
	public BusModelBuffNmTokensTypeFactoryService() {
	}

	@Override
	public IBusModelNmTokensTypeBySchemaIdxKey newBySchemaIdxKey() {
		IBusModelNmTokensTypeBySchemaIdxKey key =
			new BusModelBuffNmTokensTypeBySchemaIdxKey();
		return( key );
	}

	public BusModelBuffNmTokensTypeBySchemaIdxKey ensureBySchemaIdxKey(IBusModelNmTokensTypeBySchemaIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof BusModelBuffNmTokensTypeBySchemaIdxKey) {
			return( (BusModelBuffNmTokensTypeBySchemaIdxKey)key );
		}
		else {
			BusModelBuffNmTokensTypeBySchemaIdxKey mapped = new BusModelBuffNmTokensTypeBySchemaIdxKey();
			mapped.setRequiredSchemaDefId( key.getRequiredSchemaDefId() );
			return( mapped );
		}
	}

	@Override
	public IBusModelNmTokensType newRec() {
		IBusModelNmTokensType rec =
			new BusModelBuffNmTokensType();
		return( rec );
	}

	public BusModelBuffNmTokensType ensureRec(IBusModelNmTokensType rec) {
		if( rec == null ) {
			return( null );
		}
		else if (rec instanceof BusModelBuffNmTokensType) {
			return ((BusModelBuffNmTokensType)rec);
		}
		else {	
			switch (rec.getClassCode()) {
				case IBusModelNmTokensType.CLASS_CODE: {
					BusModelBuffNmTokensType mapped = new BusModelBuffNmTokensType();
					mapped.set(rec);
					return(mapped); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureRec",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of BusModelNmTokensType",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of BusModelNmTokensType");
			}
		}
	}

	@Override
	public IBusModelNmTokensTypeH newHRec() {
		IBusModelNmTokensTypeH hrec =
			new BusModelBuffNmTokensTypeH();
		return( hrec );
	}

	public BusModelBuffNmTokensTypeH ensureHRec(IBusModelNmTokensTypeH hrec) {
		if( hrec == null ) {
			return( null );
		}
		else if (hrec instanceof BusModelBuffNmTokensTypeH) {
			return ((BusModelBuffNmTokensTypeH)hrec);
		}
		else {	
			switch (hrec.getClassCode()) {
				case IBusModelNmTokensType.CLASS_CODE: {
					BusModelBuffNmTokensTypeH mapped = new BusModelBuffNmTokensTypeH();
					mapped.set(hrec);
					return(mapped); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureHRec",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of BusModelNmTokensType",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of BusModelNmTokensType");
			}
		}
	}
}
