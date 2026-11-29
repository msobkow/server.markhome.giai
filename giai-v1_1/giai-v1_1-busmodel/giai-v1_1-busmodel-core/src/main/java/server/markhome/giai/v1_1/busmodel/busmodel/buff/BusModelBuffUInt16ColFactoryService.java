
// Description: Java 25 Factory service implementation for UInt16Col buffers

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
 *	Java 25 Factory service implementation for UInt16Col buffers.
 */
@Service("busmodel11BuffUInt16ColFactoryService")
public class BusModelBuffUInt16ColFactoryService
	implements IBusModelUInt16ColFactory
{
	public BusModelBuffUInt16ColFactoryService() {
	}

	@Override
	public IBusModelUInt16ColByTableIdxKey newByTableIdxKey() {
		IBusModelUInt16ColByTableIdxKey key =
			new BusModelBuffUInt16ColByTableIdxKey();
		return( key );
	}

	public BusModelBuffUInt16ColByTableIdxKey ensureByTableIdxKey(IBusModelUInt16ColByTableIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof BusModelBuffUInt16ColByTableIdxKey) {
			return( (BusModelBuffUInt16ColByTableIdxKey)key );
		}
		else {
			BusModelBuffUInt16ColByTableIdxKey mapped = new BusModelBuffUInt16ColByTableIdxKey();
			mapped.setRequiredTableId( key.getRequiredTableId() );
			return( mapped );
		}
	}

	@Override
	public IBusModelUInt16Col newRec() {
		IBusModelUInt16Col rec =
			new BusModelBuffUInt16Col();
		return( rec );
	}

	public BusModelBuffUInt16Col ensureRec(IBusModelUInt16Col rec) {
		if( rec == null ) {
			return( null );
		}
		else if (rec instanceof BusModelBuffUInt16Col) {
			return ((BusModelBuffUInt16Col)rec);
		}
		else {	
			switch (rec.getClassCode()) {
				case IBusModelUInt16Col.CLASS_CODE: {
					BusModelBuffUInt16Col mapped = new BusModelBuffUInt16Col();
					mapped.set(rec);
					return(mapped); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureRec",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of BusModelUInt16Col",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of BusModelUInt16Col");
			}
		}
	}

	@Override
	public IBusModelUInt16ColH newHRec() {
		IBusModelUInt16ColH hrec =
			new BusModelBuffUInt16ColH();
		return( hrec );
	}

	public BusModelBuffUInt16ColH ensureHRec(IBusModelUInt16ColH hrec) {
		if( hrec == null ) {
			return( null );
		}
		else if (hrec instanceof BusModelBuffUInt16ColH) {
			return ((BusModelBuffUInt16ColH)hrec);
		}
		else {	
			switch (hrec.getClassCode()) {
				case IBusModelUInt16Col.CLASS_CODE: {
					BusModelBuffUInt16ColH mapped = new BusModelBuffUInt16ColH();
					mapped.set(hrec);
					return(mapped); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureHRec",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of BusModelUInt16Col",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of BusModelUInt16Col");
			}
		}
	}
}
