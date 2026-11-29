
// Description: Java 25 Factory service implementation for DelSubDep2 buffers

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
 *	Java 25 Factory service implementation for DelSubDep2 buffers.
 */
@Service("busmodel11BuffDelSubDep2FactoryService")
public class BusModelBuffDelSubDep2FactoryService
	implements IBusModelDelSubDep2Factory
{
	public BusModelBuffDelSubDep2FactoryService() {
	}

	@Override
	public IBusModelDelSubDep2ByContDelDep1IdxKey newByContDelDep1IdxKey() {
		IBusModelDelSubDep2ByContDelDep1IdxKey key =
			new BusModelBuffDelSubDep2ByContDelDep1IdxKey();
		return( key );
	}

	public BusModelBuffDelSubDep2ByContDelDep1IdxKey ensureByContDelDep1IdxKey(IBusModelDelSubDep2ByContDelDep1IdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof BusModelBuffDelSubDep2ByContDelDep1IdxKey) {
			return( (BusModelBuffDelSubDep2ByContDelDep1IdxKey)key );
		}
		else {
			BusModelBuffDelSubDep2ByContDelDep1IdxKey mapped = new BusModelBuffDelSubDep2ByContDelDep1IdxKey();
			mapped.setRequiredDelSubDep1Id( key.getRequiredDelSubDep1Id() );
			return( mapped );
		}
	}

	@Override
	public IBusModelDelSubDep2ByUNameIdxKey newByUNameIdxKey() {
		IBusModelDelSubDep2ByUNameIdxKey key =
			new BusModelBuffDelSubDep2ByUNameIdxKey();
		return( key );
	}

	public BusModelBuffDelSubDep2ByUNameIdxKey ensureByUNameIdxKey(IBusModelDelSubDep2ByUNameIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof BusModelBuffDelSubDep2ByUNameIdxKey) {
			return( (BusModelBuffDelSubDep2ByUNameIdxKey)key );
		}
		else {
			BusModelBuffDelSubDep2ByUNameIdxKey mapped = new BusModelBuffDelSubDep2ByUNameIdxKey();
			mapped.setRequiredDelSubDep1Id( key.getRequiredDelSubDep1Id() );
			mapped.setRequiredName( key.getRequiredName() );
			return( mapped );
		}
	}

	@Override
	public IBusModelDelSubDep2 newRec() {
		IBusModelDelSubDep2 rec =
			new BusModelBuffDelSubDep2();
		return( rec );
	}

	public BusModelBuffDelSubDep2 ensureRec(IBusModelDelSubDep2 rec) {
		if( rec == null ) {
			return( null );
		}
		else if (rec instanceof BusModelBuffDelSubDep2) {
			return ((BusModelBuffDelSubDep2)rec);
		}
		else {	
			switch (rec.getClassCode()) {
				case IBusModelDelSubDep2.CLASS_CODE: {
					BusModelBuffDelSubDep2 mapped = new BusModelBuffDelSubDep2();
					mapped.set(rec);
					return(mapped); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureRec",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of BusModelDelSubDep2",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of BusModelDelSubDep2");
			}
		}
	}

	@Override
	public IBusModelDelSubDep2H newHRec() {
		IBusModelDelSubDep2H hrec =
			new BusModelBuffDelSubDep2H();
		return( hrec );
	}

	public BusModelBuffDelSubDep2H ensureHRec(IBusModelDelSubDep2H hrec) {
		if( hrec == null ) {
			return( null );
		}
		else if (hrec instanceof BusModelBuffDelSubDep2H) {
			return ((BusModelBuffDelSubDep2H)hrec);
		}
		else {	
			switch (hrec.getClassCode()) {
				case IBusModelDelSubDep2.CLASS_CODE: {
					BusModelBuffDelSubDep2H mapped = new BusModelBuffDelSubDep2H();
					mapped.set(hrec);
					return(mapped); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureHRec",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of BusModelDelSubDep2",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of BusModelDelSubDep2");
			}
		}
	}
}
